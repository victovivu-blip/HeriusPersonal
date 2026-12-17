package vn.herius.personal;
import android.content.Context;import android.graphics.*;
final class LayerAtlas{
 static Bitmap atlas;static final Bitmap[] tiles=new Bitmap[12];
 static synchronized Bitmap icon(Context c,int n){n=Math.max(0,Math.min(11,n));try{if(atlas==null)try(java.io.InputStream in=c.getAssets().open("ui/layers.png")){atlas=BitmapFactory.decodeStream(in);}if(tiles[n]==null)tiles[n]=Bitmap.createBitmap(atlas,n%6*96,n/6*96,96,96);return tiles[n];}catch(Exception e){return ToolAtlas.icon(c,19);}}
}