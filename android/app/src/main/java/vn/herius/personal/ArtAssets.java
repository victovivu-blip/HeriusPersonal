package vn.herius.personal;
import android.content.Context;import android.graphics.*;
final class ArtAssets {
 static final android.util.LruCache<Integer,Bitmap> cache=new android.util.LruCache<Integer,Bitmap>(16*1024*1024){protected int sizeOf(Integer k,Bitmap b){return b.getAllocationByteCount();}};
 static final Boolean[] premium=new Boolean[10];
 static synchronized boolean hasPremium(Context c,int n){if(n<0||n>=10)return false;if(premium[n]==null){try(java.io.InputStream in=c.getAssets().open("atelier/premium/"+n+".webp")){premium[n]=true;}catch(java.io.IOException e){premium[n]=false;}}return premium[n];}
 static Bitmap load(Context ctx,int n,int sample){for(String path:new String[]{"atelier/premium/"+n+".webp","atelier/"+n+".png"}){try(java.io.InputStream in=ctx.getAssets().open(path)){BitmapFactory.Options options=new BitmapFactory.Options();options.inSampleSize=sample;Bitmap b=BitmapFactory.decodeStream(in,null,options);if(b!=null)return b;}catch(java.io.IOException ignored){}}return null;}
 static float clamp(double v,float min,float max){return Double.isFinite(v)?(float)Math.max(min,Math.min(max,v)):(min+max)/2;}
 static RectF crop(int w,int h,float bw,float bh,double fx,double fy){float x=(w-bw)*clamp(fx,0,1),y=(h-bh)*clamp(fy,0,1);return new RectF(x,y,x+bw,y+bh);}
 static void draw(Context ctx,Canvas c,int w,int h,int n,int tint,double focusX,double focusY,double zoom){if(n<0||n>9)return;int sample=Math.max(w,h)>900?1:2;int key=n*4+sample;Bitmap b=cache.get(key);if(b==null){b=load(ctx,n,sample);if(b!=null)cache.put(key,b);}if(b==null)return;float s=Math.max(w/(float)b.getWidth(),h/(float)b.getHeight())*clamp(zoom,1,3);float bw=b.getWidth()*s,bh=b.getHeight()*s;Paint p=new Paint(Paint.FILTER_BITMAP_FLAG);c.drawBitmap(b,null,crop(w,h,bw,bh,focusX,focusY),p);p.setColor((tint & 0x00ffffff)|0x22000000);c.drawRect(0,0,w,h,p);}
}