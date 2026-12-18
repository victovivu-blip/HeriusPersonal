from PIL import Image, ImageDraw, ImageFilter
import math, random
from pathlib import Path
out=Path(__file__).resolve().parents[1]/"app/src/main/assets/atelier"
out.mkdir(parents=True,exist_ok=True)
W,H=1080,1440
palettes=[((12,21,46),(117,106,145)),((5,25,48),(32,117,135)),((12,38,35),(110,144,117)),((18,12,48),(113,48,112))]
palettes += [((40,15,35),(166,83,108)),((24,30,48),(145,119,83)),((30,38,40),(135,151,148)),((12,34,58),(79,151,169)),((45,24,45),(160,113,153)),((45,18,18),(174,101,43))]
for n,(top,bottom) in enumerate(palettes):
 rng=random.Random(1900+n)
 im=Image.new("RGB",(W,H)); pix=im.load()
 for y in range(H):
  t=y/H
  for x in range(W):
   glow=max(0,1-math.hypot((x-W*.73)/W,(y-H*.23)/H)*2)
   grain=rng.randrange(-3,4)
   pix[x,y]=tuple(max(0,min(255,int(a*(1-t)+b*t+glow*32+grain))) for a,b in zip(top,bottom))
 d=ImageDraw.Draw(im)
 for i in range(240):
  x=rng.randrange(W);y=rng.randrange(H//2);r=rng.choice([1,1,2,3])
  d.ellipse((x-r,y-r,x+r,y+r),fill=(180,190,205))
 if n!=2:
  x,y,r=790,330,115
  d.ellipse((x-r,y-r,x+r,y+r),fill=(239,218,181))
 for j in range(6):
  pts=[(0,H)]
  for x in range(0,W+1,12):
   y=H*(.48+j*.085)+math.sin(x/145+j*1.7)*65+math.sin(x/49+j)*19
   pts.append((x,int(y)))
  pts.extend([(W,H)])
  col=tuple(int(a*(.72-j*.08)+b*(.28+j*.08)) for a,b in zip(bottom,top))
  d.polygon(pts,fill=col)
 im.save(out/f"{n}.png",optimize=True)

ui=out.parent/"ui"
ui.mkdir(exist_ok=True)
atlas=Image.new("RGBA",(768,128))
for n in range(6):
 tile=Image.new("RGBA",(128,128)); d=ImageDraw.Draw(tile)
 d.rounded_rectangle((5,5,123,123),radius=30,fill=(22,36,57),outline=(185,153,102),width=2)
 for y in range(15,113):
  t=(y-15)/98
  d.line((25,y,103,y),fill=(int(48-20*t),int(68-24*t),int(94-25*t),255))
 gold=(242,216,163); white=(229,238,247)
 if n==0:
  for x in (35,67):
   for y in (35,67): d.rounded_rectangle((x,y,x+26,y+26),6,outline=gold,width=4)
 elif n==1:
  d.rounded_rectangle((30,30,98,98),9,outline=gold,width=4);d.ellipse((73,39,86,52),fill=gold);d.line([(34,85),(53,58),(69,77),(82,64),(94,85)],fill=white,width=4)
 elif n==2:
  d.rounded_rectangle((25,39,103,89),9,outline=gold,width=4)
  for y in (50,62,74):
   for x in range(35,96,12):d.rounded_rectangle((x,y,x+7,y+7),2,fill=white)
 elif n==3:
  d.rounded_rectangle((32,35,96,98),8,outline=gold,width=4);d.line((32,53,96,53),fill=gold,width=4);d.line((48,28,48,44),fill=white,width=5);d.line((80,28,80,44),fill=white,width=5)
  for x in (46,62,78):
   for y in (65,81):d.ellipse((x,y,x+6,y+6),fill=white)
 elif n==4:
  d.ellipse((40,30,79,69),fill=gold);d.rounded_rectangle((32,64,97,91),13,fill=white);d.ellipse((48,49,83,84),fill=white)
 else:
  d.ellipse((49,28,79,58),outline=gold,width=4);d.arc((31,57,97,110),180,360,fill=white,width=5)
 atlas.alpha_composite(tile,(n*128,0))
atlas.save(ui/"atlas.png")

keyboard=Image.new("RGBA",(256,96))
for n in range(2):
 tile=Image.new("RGBA",(128,96)); mask=Image.new("L",(128,96)); md=ImageDraw.Draw(mask);md.rounded_rectangle((2,2,125,92),radius=17,fill=255)
 d=ImageDraw.Draw(tile)
 for y in range(96):
  t=y/95; v=int((42 if n==0 else 60)*(1-t)+13*t)
  d.line((0,y,127,y),fill=(v,v+5,v+12,255))
 tile.putalpha(mask);d=ImageDraw.Draw(tile);d.rounded_rectangle((2,2,125,92),17,outline=(140,151,169,220),width=2);d.line((20,7,108,7),fill=(190,200,215,160),width=2)
 keyboard.alpha_composite(tile,(n*128,0))
keyboard.save(ui/"keyboard.png")

clock=Image.new("RGBA",(1024,512))
for n in range(4):
 tile=Image.new("RGBA",(256,256));d=ImageDraw.Draw(tile);gold=[(225,193,132),(155,211,235),(52,65,78),(255,219,143)][n];light=[(239,235,221),(223,245,255),(36,45,58),(255,239,195)][n]
 for r in range(123,0,-1):
  v=int(20+25*(1-r/123));col=[(v,v+7,v+17,255),(v,v+25,v+42,255),(235,231,219,255),(v+28,v+13,v,255)][n];d.ellipse((128-r,128-r,128+r,128+r),fill=col)
 d.ellipse((6,6,250,250),outline=gold,width=9 if n==3 else 4);d.ellipse((15,15,241,241),outline=gold if n==1 else (115,128,147),width=4 if n==1 else 2)
 if n==2:
  d.rounded_rectangle((8,8,248,248),32,fill=(235,231,219),outline=gold,width=5)
 for i in range(60):
  angle=i*math.pi/30;r=105 if i%5==0 else 112
  d.line((128+math.sin(angle)*r,128-math.cos(angle)*r,128+math.sin(angle)*117,128-math.cos(angle)*117),fill=gold if i%5==0 else light,width=4 if i%5==0 else 1)
 for i in range(12):
  angle=i*math.pi/6;d.ellipse((125+math.sin(angle)*91,125-math.cos(angle)*91,131+math.sin(angle)*91,131-math.cos(angle)*91),fill=light)
 clock.alpha_composite(tile,(n*256,0))
for n in range(2):
 tile=Image.new("RGBA",(256,256));d=ImageDraw.Draw(tile);length=66 if n==0 else 96;w=7 if n==0 else 4;d.polygon([(128,128-length),(128+w,128),(128,143),(128-w,128)],fill=(245,218,162) if n==0 else (232,240,250));clock.alpha_composite(tile,(n*256,256))
tile=Image.new("RGBA",(256,256));d=ImageDraw.Draw(tile);d.ellipse((120,120,136,136),fill=(220,187,122),outline=(255,245,220),width=2);clock.alpha_composite(tile,(512,256));clock.save(ui/"clock.png")

# Dedicated tool glyphs, rasterized at build time.
from PIL import ImageFont
font=ImageFont.truetype("/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf",44)
glyphs=["↶","↷","×","▣","⟳","◐","⊕","◈","Aa","▧","↓","↑","+","◷","☀","▦","⌨","≋","▤","☷","⇄","✓","⇧","◒"]
tools=Image.new("RGBA",(576,384))
for n,g in enumerate(glyphs):
 tile=Image.new("RGBA",(96,96));d=ImageDraw.Draw(tile);d.rounded_rectangle((3,3,92,92),20,fill=(30,44,65),outline=(158,135,94),width=2);d.text((48,47),g,font=font,anchor="mm",fill=(242,218,174));tools.alpha_composite(tile,((n%6)*96,(n//6)*96))
tools.save(ui/"tools.png")

# Layer-specific artwork, supersampled for clean edges.
layers=Image.new("RGBA",(576,192))
for n in range(12):
 tile=Image.new("RGBA",(192,192));d=ImageDraw.Draw(tile)
 d.rounded_rectangle((6,6,186,186),40,fill=(25,39,60),outline=(157,135,98),width=3)
 g=(242,211,154);w=(222,236,248);b=(108,166,205)
 def line(points,color=g,width=7):d.line(points,fill=color,width=width,joint="curve")
 def rect(box,r=12,color=g):d.rounded_rectangle(box,r,outline=color,width=6)
 if n==0:
  rect((30,55,162,137));d.text((96,96),"12:30",font=ImageFont.truetype("/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf",35),anchor="mm",fill=w)
 elif n in (1,9):
  rect((38,45,154,151));line([(38,72),(154,72)]);line([(65,34),(65,57)]);line([(127,34),(127,57)])
  if n==1:
   for x in (64,96,128):
    for y in (94,123):d.ellipse((x-5,y-5,x+5,y+5),fill=w)
  else:d.polygon([(96,83),(111,103),(134,106),(117,122),(120,143),(96,132),(72,143),(75,122),(58,106),(81,103)],fill=g)
 elif n==2:
  d.ellipse((43,38,148,151),fill=g);d.ellipse((78,25,163,125),fill=(25,39,60));d.ellipse((131,45,140,54),fill=w)
 elif n==3:
  line([(45,55),(147,55)]);line([(96,55),(96,145)]);line([(75,145),(117,145)])
 elif n in (4,10):
  d.ellipse((42,42,150,150),outline=g,width=7);line([(96,62),(96,96),(126,111)],w);d.ellipse((91,91,101,101),fill=g)
  if n==10:line([(79,30),(113,30)]);line([(96,30),(96,42)])
 elif n==5:
  rect((35,40,157,151));d.ellipse((112,55,135,78),fill=g);line([(42,137),(77,91),(105,122),(124,103),(151,137)],w)
 elif n==6:
  d.ellipse((35,35,108,108),outline=g,width=7);rect((83,83,156,156),8,w)
 elif n==7:
  rect((32,62,148,130));d.rounded_rectangle((150,82,161,110),4,fill=g);d.rounded_rectangle((44,74,116,118),6,fill=b)
 elif n==8:
  d.ellipse((40,36,107,103),fill=g);d.ellipse((66,77,130,139),fill=w);d.ellipse((105,91,153,139),fill=w);d.rounded_rectangle((43,111,153,139),14,fill=w)
 else:
  d.polygon([(48,146),(80,66),(128,114)],fill=g);line([(104,63),(122,41)],w);line([(133,82),(155,72)],b);d.ellipse((139,38,149,48),fill=g)
 layers.alpha_composite(tile.resize((96,96),Image.Resampling.LANCZOS),((n%6)*96,(n//6)*96))
layers.save(ui/"layers.png")

motifs=Image.new("RGBA",(1024,256))
for n in range(4):
 tile=Image.new("RGBA",(512,512));d=ImageDraw.Draw(tile);gold=(246,215,161,180);white=(225,240,255,155)
 if n==0:
  d.ellipse((345,48,435,138),fill=gold)
  d.line([(0,470),(105,305),(172,390),(270,240),(400,430),(512,330)],fill=gold,width=5,joint="curve")
 elif n==1:
  for x,y in [(70,90),(440,100),(80,420),(430,410)]:
   for j in range(5):
    a=j*math.tau/5;cx=x+math.cos(a)*20;cy=y+math.sin(a)*20;d.ellipse((cx-14,cy-14,cx+14,cy+14),outline=gold,width=3)
   d.ellipse((x-5,y-5,x+5,y+5),fill=white)
 elif n==2:
  rng=random.Random(42)
  for j in range(45):
   x=rng.randrange(15,497);y=rng.randrange(15,497);r=rng.randrange(2,8);d.line((x-r,y,x+r,y),fill=white,width=2);d.line((x,y-r,x,y+r),fill=white,width=2)
 else:
  for j in range(5):
   pts=[(x,390+j*20+math.sin(x/65+j*.45)*32) for x in range(513)]
   d.line(pts,fill=gold,width=3)
 motifs.alpha_composite(tile.resize((256,256),Image.Resampling.LANCZOS),(n*256,0))
motifs.save(ui/"motifs.png")
