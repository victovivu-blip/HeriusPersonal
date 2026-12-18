package vn.herius.personal;
import android.content.Context;import android.graphics.*;
final class ArtAssets {
 static final android.util.LruCache<Integer,Bitmap> cache=new android.util.LruCache<Integer,Bitmap>(8*1024*1024){protected int sizeOf(Integer k,Bitmap b){return b.getAllocationByteCount();}};
 static void draw(Context ctx,Canvas c,int w,int h,int n,int tint){if(n<0||n>9)return;Bitmap b=cache.get(n);if(b==null){try(java.io.InputStream in=ctx.getAssets().open("atelier/"+n+".png")){BitmapFactory.Options options=new BitmapFactory.Options();options.inSampleSize=2;b=BitmapFactory.decodeStream(in,null,options);if(b!=null)cache.put(n,b);}catch(Exception ignored){return;}}if(b==null)return;float s=Math.max(w/(float)b.getWidth(),h/(float)b.getHeight());float bw=b.getWidth()*s,bh=b.getHeight()*s;Paint p=new Paint(Paint.FILTER_BITMAP_FLAG);c.drawBitmap(b,null,new RectF((w-bw)/2,(h-bh)/2,(w+bw)/2,(h+bh)/2),p);p.setColor((tint & 0x00ffffff)|0x66000000);c.drawRect(0,0,w,h,p);}
}