from PIL import Image, ImageDraw, ImageFilter
import math, random
from pathlib import Path
out=Path(__file__).resolve().parents[1]/"app/src/main/assets/atelier"
out.mkdir(parents=True,exist_ok=True)
W,H=1080,1440
palettes=[((12,21,46),(117,106,145)),((5,25,48),(32,117,135)),((12,38,35),(110,144,117)),((18,12,48),(113,48,112))]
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
