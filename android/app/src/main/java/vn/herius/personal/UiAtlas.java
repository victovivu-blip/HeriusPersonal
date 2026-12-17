package vn.herius.personal;
import android.content.Context;import android.graphics.*;
final class UiAtlas{
 static Bitmap atlas;static final Bitmap[] icons=new Bitmap[6];
 static synchronized Bitmap icon(Context c,int n){if(n<0||n>=6)return null;if(icons[n]!=null)return icons[n];try{if(atlas==null){try(java.io.InputStream in=c.getAssets().open("ui/atlas.png")){atlas=BitmapFactory.decodeStream(in);}}if(atlas!=null)icons[n]=Bitmap.createBitmap(atlas,n*128,0,128,128);return icons[n];}catch(Exception e){return null;}}
}