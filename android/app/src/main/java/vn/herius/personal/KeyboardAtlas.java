package vn.herius.personal;
import android.content.Context;import android.graphics.*;import android.graphics.drawable.*;
final class KeyboardAtlas{
 static Bitmap atlas;static Bitmap[] keys=new Bitmap[2];
 static synchronized Drawable key(Context c,int color,boolean special){int n=special?1:0;try{if(atlas==null){try(java.io.InputStream in=c.getAssets().open("ui/keyboard.png")){atlas=BitmapFactory.decodeStream(in);}}if(keys[n]==null)keys[n]=Bitmap.createBitmap(atlas,n*128,0,128,96);BitmapDrawable d=new BitmapDrawable(c.getResources(),keys[n]);d.setGravity(android.view.Gravity.FILL);d.setColorFilter(new PorterDuffColorFilter(color,PorterDuff.Mode.SCREEN));return d;}catch(Exception e){return new ColorDrawable(0xff202a40);}}
}