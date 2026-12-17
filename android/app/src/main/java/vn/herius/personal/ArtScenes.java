package vn.herius.personal;
import android.graphics.*;
final class ArtScenes {
 static void draw(Canvas c,int w,int h,int family,int variant,int color){
 if(w<=0||h<=0)return;float u=Math.min(w,h);Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);java.util.Random r=new java.util.Random(family*100L+variant);
 switch(family){
 case 1: // layered ocean
 for(int j=0;j<7;j++){Path q=new Path();q.moveTo(0,h);q.lineTo(0,h*(.35f+j*.08f));for(int i=0;i<=32;i++){float x=w*i/32f;q.lineTo(x,h*(.35f+j*.08f)+(float)Math.sin(i*.35+j+variant*.2)*u*.07f);}q.lineTo(w,h);q.close();p.setColor(Color.argb(120+j*15,18+j*5,90-j*7,112-j*8));c.drawPath(q,p);}break;
 case 2: // botanical
 for(int j=0;j<8;j++){float x=w*(.48f+r.nextFloat()*.52f),y=h*r.nextFloat();c.save();c.rotate(r.nextInt(180),x,y);p.setColor(0x9975b79b);c.drawOval(x-u*.07f,y-u*.19f,x+u*.07f,y+u*.19f,p);p.setColor(0x99e2d8a5);p.setStrokeWidth(u*.004f);c.drawLine(x,y-u*.17f,x,y+u*.17f,p);c.restore();}break;
 case 3: // orbital
 for(int i=0;i<90;i++){p.setColor(0x99ffffff);c.drawCircle(r.nextFloat()*w,r.nextFloat()*h,u*(.001f+r.nextFloat()*.003f),p);}p.setShader(new RadialGradient(w*.76f,h*.42f,u*.32f,new int[]{0xffe9c3a1,color,0xff17213a},null,Shader.TileMode.CLAMP));c.drawCircle(w*.76f,h*.42f,u*.30f,p);p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setColor(0x99ead9b9);p.setStrokeWidth(u*.008f);c.save();c.rotate(-25,w*.76f,h*.42f);c.drawOval(w*.76f-u*.43f,h*.42f-u*.09f,w*.76f+u*.43f,h*.42f+u*.09f,p);c.restore();p.setStyle(Paint.Style.FILL);break;
 case 4: // floral
 for(int j=0;j<5;j++){float x=w*(.5f+r.nextFloat()*.5f),y=h*r.nextFloat(),s=u*(.07f+r.nextFloat()*.10f);for(int k=0;k<8;k++){c.save();c.rotate(k*45,x,y);p.setShader(new LinearGradient(x,y,x+s,y+s,0xfff1b7b9,0x668a456d,Shader.TileMode.CLAMP));c.drawOval(x-s*.35f,y-s*1.6f,x+s*.35f,y,p);c.restore();}p.setShader(null);p.setColor(0xffe9cb8a);c.drawCircle(x,y,s*.3f,p);}break;
 case 5: // architectural geometry
 for(int i=0;i<7;i++){float x=w*(.42f+i*.08f),y=h*(.10f+i*.06f);p.setColor(0x332b1725);c.drawRoundRect(x+u*.02f,y+u*.03f,x+u*.23f,h+u*.03f,u*.08f,u*.08f,p);p.setShader(new LinearGradient(x,y,x+u*.2f,h,0x99ffe1ae,0x225d3840,Shader.TileMode.CLAMP));c.drawRoundRect(x,y,x+u*.20f,h,u*.08f,u*.08f,p);p.setShader(null);}break;
 case 6: // ink mountains
 for(int j=0;j<5;j++){Path q=new Path();q.moveTo(0,h);for(int i=0;i<=20;i++){float x=w*i/20f;q.lineTo(x,h*(.38f+j*.12f)+(float)Math.sin(i*.65+j+variant)*u*.16f);}q.lineTo(w,h);q.close();p.setColor(Color.argb(65+j*35,28+j*7,42+j*5,49+j*4));c.drawPath(q,p);}p.setColor(0xffd88c72);c.drawCircle(w*.78f,h*.18f,u*.09f,p);break;
 case 7: // glass
 for(int i=0;i<8;i++){float x=r.nextFloat()*w,y=r.nextFloat()*h,s=u*(.12f+r.nextFloat()*.25f);p.setShader(new RadialGradient(x,y,s,new int[]{0x66ffffff,0x1144ccff,0x00ffffff},null,Shader.TileMode.CLAMP));c.drawCircle(x,y,s,p);}p.setShader(null);break;
 case 8: // silk
 for(int j=0;j<12;j++){Path q=new Path();q.moveTo(0,h*.2f+j*u*.06f);q.cubicTo(w*.35f,-h*.2f+j*u*.07f,w*.65f,h*1.2f+j*u*.02f,w,h*.25f+j*u*.06f);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(u*.025f);p.setColor(0x44f6d7ac);c.drawPath(q,p);}p.setStyle(Paint.Style.FILL);break;
 default: // lanterns
 for(int i=0;i<6;i++){float x=w*(.5f+r.nextFloat()*.5f),y=h*(.12f+r.nextFloat()*.55f),s=u*.09f;p.setColor(0x99f9d6a0);p.setStrokeWidth(u*.003f);c.drawLine(x,0,x,y,p);p.setShader(new RadialGradient(x,y,s*2,new int[]{0x99ffbe65,0x00ffbe65},null,Shader.TileMode.CLAMP));c.drawCircle(x,y,s*2,p);p.setShader(null);p.setColor(0xffc66b43);c.drawOval(x-s,y-s*1.3f,x+s,y+s*1.3f,p);}break;
 }p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(1,u*.003f));p.setColor(0x55f5dfb2);c.drawRoundRect(u*.025f,u*.025f,w-u*.025f,h-u*.025f,u*.04f,u*.04f,p);
 }
}