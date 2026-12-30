package local.ink.settings;
import android.app.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.os.*;
import android.view.*;
import android.view.inputmethod.*;
import android.widget.*;
import java.util.*;

public class Home extends Activity {
 static final String SYS="com.android.settings",PERM="com.android.permissioncontroller";
 // Each section is always a two-column grid. A wide screen can hold two
 // grids side by side without reducing the user's font or tap target size.
 LinearLayout body,pair;int slot,gutter;boolean compact,wide,stackBadge;
 static final int FILL=ViewGroup.LayoutParams.MATCH_PARENT,WRAP=ViewGroup.LayoutParams.WRAP_CONTENT;
 int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 TextView text(String s,int size,boolean bold){
  TextView t=new TextView(this);t.setText(s);t.setTextSize(size*1.25f);t.setTextColor(Color.BLACK);
  if(wide)t.setIncludeFontPadding(false);t.setGravity(Gravity.CENTER_VERTICAL);if(bold)t.setTypeface(Typeface.DEFAULT_BOLD);return t;
 }
 GradientDrawable box(int color,int stroke){
  GradientDrawable g=new GradientDrawable();g.setColor(color);g.setCornerRadius(dp(6));if(stroke>0)g.setStroke(dp(stroke*2),Color.BLACK);return g;
 }
 // Section icons are drawn with one stroke weight, independently of the
 // device's emoji font. Keep tile width available for the actual menu text.
 private enum Section { KEYBOARD, APPS, NETWORK, DISPLAY, PRIVACY }
 private static final class SectionIcon extends Drawable {
  final Section section;
  final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
  SectionIcon(Section section,int side){
   this.section=section;setBounds(0,0,side,side);
   p.setColor(Color.BLACK);p.setStyle(Paint.Style.STROKE);
   p.setStrokeWidth(1.85f);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);
  }
  @Override public void draw(Canvas c){
   Rect bounds=getBounds();c.save();
   c.translate(bounds.left,bounds.top);c.scale(bounds.width()/24f,bounds.height()/24f);
   switch(section){
    case KEYBOARD:
     c.drawRoundRect(1.5f,4,22.5f,20,2,2,p);
     for(int y=8;y<=12;y+=4)for(float x=5;x<=19;x+=3.5f)c.drawPoint(x,y,p);
     c.drawLine(8,16,16,16,p);break;
    case APPS:
     for(int y=2;y<20;y+=11)for(int x=2;x<20;x+=11)c.drawRoundRect(x,y,x+8,y+8,1.5f,1.5f,p);
     break;
    case NETWORK:
     for(float radius=5;radius<16;radius+=5)c.drawArc(12-radius,20-radius,12+radius,20+radius,226,88,false,p);
     c.drawCircle(12,20,.72f,p);break;
    case DISPLAY:
     c.drawRoundRect(1.7f,3.3f,22.3f,17,2,2,p);
     c.drawLine(12,17,12,21,p);c.drawLine(8,21,16,21,p);break;
    case PRIVACY:
     Path path=new Path();path.moveTo(12,2);path.lineTo(21,5.5f);path.lineTo(21,10);
     path.quadTo(21,18,12,22);path.quadTo(3,18,3,10);path.lineTo(3,5.5f);path.close();
     path.moveTo(8,11.5f);path.lineTo(11,14.5f);path.lineTo(16,9.5f);c.drawPath(path,p);break;
   }
   c.restore();
  }
  @Override public void setAlpha(int alpha){p.setAlpha(alpha);}
  @Override public void setColorFilter(ColorFilter filter){p.setColorFilter(filter);}
  @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
 }
 void title(String name,Section icon){
  if(slot==1)pair.addView(new Space(this),new LinearLayout.LayoutParams(0,1,1));
  slot=0;
  TextView v=text(name,19,true);
  v.setCompoundDrawables(new SectionIcon(icon,Math.round(v.getTextSize()*1.08f)),null,null,null);
  v.setCompoundDrawablePadding(dp(compact?7:10));
  v.setPadding(dp(gutter),dp(wide?9:compact?16:23),0,dp(wide?4:7));body.addView(v);
 }
 Intent find(String route){
  if(route.equals("pick"))return null;
  Intent i;
  if(route.contains("/"))i=new Intent(Intent.ACTION_MAIN).setComponent(ComponentName.unflattenFromString(route));
  else {
   String a=route.startsWith("android.")?route:"android.settings."+route;
   i=new Intent(a).setPackage((a.endsWith("MANAGE_PERMISSIONS")||a.endsWith("MANAGE_DEFAULT_APPS_SETTINGS"))?PERM:SYS);
  }
  for(ResolveInfo r:getPackageManager().queryIntentActivities(i,0)){
   ActivityInfo a=r.activityInfo;
   if(a.exported&&a.enabled&&(a.permission==null||checkSelfPermission(a.permission)==PackageManager.PERMISSION_GRANTED))
    return i.setClassName(a.packageName,a.name);
  }
  return null;
 }
 void open(String route,Intent target){
  try{
   if(route.equals("pick")){getSystemService(InputMethodManager.class).showInputMethodPicker();return;}
   // Reuse the explicit, accessible component already resolved for this tile.
   // Android enforces access at launch. Re-resolve if the package changed.
   if(target!=null){
    try{startActivity(target);return;}
    catch(ActivityNotFoundException|SecurityException stale){
     Intent replacement=find(route);
     if(replacement!=null&&!replacement.filterEquals(target)){startActivity(replacement);return;}
    }
   }
  }catch(RuntimeException e){}
  Toast.makeText(this,"이 기기에서는 이 메뉴를 직접 열 수 없습니다.",Toast.LENGTH_LONG).show();
 }
 LinearLayout makeTile(String title,String route){
  final Intent target=find(route);
  boolean main=route.equals("SETTINGS"),ok=route.equals("pick")||target!=null;
  LinearLayout tile=new LinearLayout(this);tile.setGravity(Gravity.CENTER_VERTICAL);
  tile.setPadding(dp(stackBadge?6:compact?9:18),dp(wide?6:9),dp(stackBadge?5:compact?7:16),dp(wide?6:9));
  if(!ok&&stackBadge)tile.setOrientation(LinearLayout.VERTICAL);
  tile.setMinimumHeight(dp(main&&!wide?84:70));
  String label=title;
  TextView caption=text(label,main?22:17,true), arrow=text(ok?"›":"지원 안 됨",ok?26:13,false);
  int bg=main?Color.BLACK:Color.WHITE,fg=main?Color.WHITE:Color.BLACK;
  StateListDrawable fill=new StateListDrawable();
  int[] down={android.R.attr.state_pressed};
  fill.addState(down,box(fg,1));fill.addState(new int[]{},box(bg,1));tile.setBackground(fill);
  android.content.res.ColorStateList colors=new android.content.res.ColorStateList(
    new int[][]{down,new int[]{}},new int[]{bg,fg});
  caption.setDuplicateParentStateEnabled(true);arrow.setDuplicateParentStateEnabled(true);
  caption.setTextColor(colors);arrow.setTextColor(colors);
  arrow.setPadding(dp(compact?(ok?4:0):8),0,0,0);
  caption.setBreakStrategy(android.text.Layout.BREAK_STRATEGY_BALANCED);
  if(stackBadge)caption.setHyphenationFrequency(android.text.Layout.HYPHENATION_FREQUENCY_NONE);
  if(main&&wide)tile.addView(caption);
  else if(!ok&&stackBadge)tile.addView(caption,new LinearLayout.LayoutParams(FILL,WRAP));
  else tile.addView(caption,new LinearLayout.LayoutParams(0,WRAP,1));
  tile.addView(arrow);
  tile.setContentDescription(ok?title:title+" 지원 안 됨");
  tile.setFocusable(ok);tile.setEnabled(ok);if(ok)tile.setOnClickListener(v->open(route,target));
  return tile;
 }
 void link(String title,String route){
  if(slot==0){
   pair=new LinearLayout(this);
   // Weighted child grids have no text baseline. Skip the extra measure pass.
   pair.setBaselineAligned(false);
   body.addView(pair,new LinearLayout.LayoutParams(FILL,WRAP,1));
  }
  LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,FILL,1);
  p.setMargins(dp(gutter),dp(gutter),dp(gutter),dp(gutter));
  pair.addView(makeTile(title,route),p);
  slot=1-slot;
 }
 void startGrid(LinearLayout grids,boolean second){
  body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);
  LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,FILL,1);
  if(second)p.leftMargin=dp(18);
  grids.addView(body,p);slot=0;
 }
 @Override public void onCreate(Bundle b){
  super.onCreate(b);
  ScrollView page=new ScrollView(this);page.setId(1001);page.setFillViewport(true);
  page.setVerticalScrollBarEnabled(false);page.setVerticalFadingEdgeEnabled(false);page.setOverScrollMode(View.OVER_SCROLL_NEVER);
  page.setBackgroundColor(Color.WHITE);Mono.apply(page);
  android.util.DisplayMetrics dm=getResources().getDisplayMetrics();
  arrange(page,dm.widthPixels,dm.heightPixels);
  // The e-reader may resize a live window without restarting the activity.
  page.addOnLayoutChangeListener((v,l,t,r,bottom,ol,ot,or,ob)->{
   if(r-l!=or-ol||bottom-t!=ob-ot)page.post(()->arrange(page,page.getWidth(),page.getHeight()));
  });
  setContentView(page);
 }
 private void arrange(ScrollView page,int width,int height){
  if(width<=0||height<=0)return;
  float available=width/getResources().getDisplayMetrics().density;
  float usable=available/Math.max(1f,getResources().getConfiguration().fontScale);
  boolean split=width>height&&usable>=970;
  float pane=split?usable/2:usable;
  boolean narrow=pane<720, stacked=pane<435;
  if(page.getChildCount()!=0&&wide==split&&compact==narrow&&stackBadge==stacked)return;
  page.removeAllViews();
  wide=split;compact=narrow;stackBadge=stacked;
  gutter=compact?3:5;
  LinearLayout content=new LinearLayout(this);content.setOrientation(LinearLayout.VERTICAL);
  int pad=dp(wide?12:compact?6:28);
  content.setPadding(pad,dp(wide?6:compact?10:20),pad,dp(wide?8:30));
  page.addView(content,new ScrollView.LayoutParams(FILL,WRAP));
  LinearLayout header=new LinearLayout(this);header.setGravity(Gravity.CENTER_VERTICAL);
  header.setPadding(dp(gutter),0,dp(gutter),0);
  TextView head=text(getTitle().toString(),31,true);
  LinearLayout button=makeTile("Android 전체 설정","SETTINGS");
  if(!wide){
   header.setOrientation(LinearLayout.VERTICAL);
   head.setPadding(0,0,0,dp(compact?8:14));header.addView(head);
   LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(FILL,WRAP);
   p.topMargin=p.bottomMargin=dp(gutter);header.addView(button,p);
  }else{
   header.addView(head,new LinearLayout.LayoutParams(0,WRAP,1));header.addView(button);
  }
  content.addView(header,new LinearLayout.LayoutParams(FILL,WRAP));
  LinearLayout grids=new LinearLayout(this);content.addView(grids,new LinearLayout.LayoutParams(FILL,WRAP,1));
  grids.setBaselineAligned(false);
  startGrid(grids,false);
  title("키보드와 언어",Section.KEYBOARD);
  link("키보드 관리","INPUT_METHOD_SETTINGS");link("입력기 선택","pick");
  link("마스터 키보드 · 설정 및 연습","local.ink.latin/.Setup");link("시스템 언어","LOCALE_SETTINGS");
  link("AOSP 키보드 설정","com.android.inputmethod.latin/.settings.SettingsActivity");
  link("빅미 키보드 설정","com.xrz.input/com.keanbin.pinyinime.SettingsActivity");
  link("언어 및 입력","LANGUAGE_SETTINGS");link("실물 키보드","HARD_KEYBOARD_SETTINGS");
  title("앱과 권한",Section.APPS);
  link("모든 앱","MANAGE_ALL_APPLICATIONS_SETTINGS");link("기본 앱","MANAGE_DEFAULT_APPS_SETTINGS");
  link("권한 관리자","android.intent.action.MANAGE_PERMISSIONS");link("알림 접근 허용","ACTION_NOTIFICATION_LISTENER_SETTINGS");
  link("다른 앱 위에 표시","action.MANAGE_OVERLAY_PERMISSION");link("시스템 설정 변경","action.MANAGE_WRITE_SETTINGS");
  link("사용 정보 접근","USAGE_ACCESS_SETTINGS");link("알 수 없는 앱 설치","MANAGE_UNKNOWN_APP_SOURCES");
  link("모든 파일 접근","MANAGE_ALL_FILES_ACCESS_PERMISSION");link("앱 알림","ALL_APPS_NOTIFICATION_SETTINGS");
  if(wide)startGrid(grids,true);
  title("연결",Section.NETWORK);
  link("Wi-Fi","WIFI_SETTINGS");link("블루투스","BLUETOOTH_SETTINGS");link("VPN","VPN_SETTINGS");link("데이터 사용량","DATA_USAGE_SETTINGS");
  title("화면과 기기",Section.DISPLAY);
  link("디스플레이","DISPLAY_SETTINGS");link("글자 및 화면 크기","TEXT_READING_SETTINGS");
  link("접근성","ACCESSIBILITY_SETTINGS");link("소리","SOUND_SETTINGS");
  link("저장 공간","INTERNAL_STORAGE_SETTINGS");link("배터리 사용량","android.intent.action.POWER_USAGE_SUMMARY");
  link("배터리 최적화","IGNORE_BATTERY_OPTIMIZATION_SETTINGS");link("절전 모드","BATTERY_SAVER_SETTINGS");
  title("개인정보와 시스템",Section.PRIVACY);
  link("개인정보 보호","PRIVACY_SETTINGS");link("보안","SECURITY_SETTINGS");
  link("위치","LOCATION_SOURCE_SETTINGS");link("날짜와 시간","DATE_SETTINGS");
  link("태블릿 정보","DEVICE_INFO_SETTINGS");link("개발자 옵션","APPLICATION_DEVELOPMENT_SETTINGS");

 }
}
