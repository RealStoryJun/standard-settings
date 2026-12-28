package local.ink.settings;
import android.view.View;
import android.graphics.*;

// Apply the cutoff after the platform has rasterized glyphs and rounded edges.
final class Mono {
 static void apply(View v){
  Paint paint=new Paint();
  float scale=512f, bias=-127.5f*scale;
  paint.setColorFilter(new ColorMatrixColorFilter(new float[]{
    scale,0,0,0,bias,
    scale,0,0,0,bias,
    scale,0,0,0,bias,
    0,0,0,1,0
  }));
  v.setLayerType(View.LAYER_TYPE_HARDWARE,paint);
 }
}
