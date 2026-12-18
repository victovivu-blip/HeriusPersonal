package vn.herius.personal;
import android.content.Context;import android.graphics.*;
final class MotifAtlas{
 static Bitmap atlas;static final Bitmap[] tiles=new Bitmap[4];
 static synchronized void draw(Context ctx,Canvas c,int w,int h,int motif){if(motif<1||motif>4)return;int n=motif-1;try{if(atlas==null)try(java.io.InputStream in=ctx.getAssets().open("ui/motifs.png")){atlas=BitmapFactory.decodeStream(in);}if(tiles[n]==null)tiles[n]=Bitmap.createBitmap(atlas,n*256,0,256,256);Paint p=new Paint(Paint.FILTER_BITMAP_FLAG);p.setAlpha(180);c.drawBitmap(tiles[n],null,new RectF(0,0,w,h),p);}catch(Exception ignored){}}
}