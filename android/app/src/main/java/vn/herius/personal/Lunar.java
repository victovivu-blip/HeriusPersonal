package vn.herius.personal;
import java.time.*;
import static java.lang.Math.*;
public class Lunar {
 static int jd(LocalDate d){return (int)(d.toEpochDay()+2440588);}
 static int moon(int k){double t=k/1236.85,t2=t*t,t3=t2*t,r=PI/180;double j=2415020.75933+29.53058868*k+.0001178*t2-.000000155*t3+.00033*sin((166.56+132.87*t-.009173*t2)*r);double m=(359.2242+29.10535608*k-.0000333*t2-.00000347*t3)*r,p=(306.0253+385.81691806*k+.0107306*t2+.00001236*t3)*r,f=(21.2964+390.67050646*k-.0016528*t2-.00000239*t3)*r;double c=(.1734-.000393*t)*sin(m)+.0021*sin(2*m)-.4068*sin(p)+.0161*sin(2*p)-.0004*sin(3*p)+.0104*sin(2*f)-.0051*sin(m+p)-.0074*sin(m-p)+.0004*sin(2*f+m)-.0004*sin(2*f-m)-.0006*sin(2*f+p)+.001*sin(2*f-p)+.0005*sin(2*p+m);double dt=t< -11?.001+.000839*t+.0002261*t2-.00000845*t3-.000000081*t*t3:-.000278+.000265*t+.000262*t2;return (int)floor(j+c-dt+.5+7.0/24);}
 static int sun(int d){double t=(d-.5-7.0/24-2451545)/36525,r=PI/180,m=(357.52910+35999.05030*t-.0001559*t*t-.00000048*t*t*t)*r,l=280.46645+36000.76983*t+.0003032*t*t+(1.914600-.004817*t-.000014*t*t)*sin(m)+(.019993-.000101*t)*sin(2*m)+.000290*sin(3*m);return (int)floor((l-360*floor(l/360))/30);}
 static int m11(int y){int k=(int)floor((jd(LocalDate.of(y,12,31))-2415021)/29.530588853),n=moon(k);return sun(n)>=9?moon(k-1):n;}
 static int leap(int a){int k=(int)floor(.5+(a-2415021.076998695)/29.530588853),i=1,arc=sun(moon(k+i));while(i<14){i++;int next=sun(moon(k+i));if(next==arc)break;arc=next;}return i-1;}
 public static int[] parts(LocalDate d){int y=d.getYear(),n=jd(d),k=(int)floor((n-2415021.076998695)/29.530588853),s=moon(k+1);if(s>n)s=moon(k);int a=m11(y),b=a,ly=y;if(a>=s)a=m11(y-1);else{b=m11(y+1);ly=y+1;}int diff=(s-a)/29,m=diff+11,l=0;if(b-a>365){int off=leap(a);if(diff>=off){m=diff+10;l=diff==off?1:0;}}if(m>12)m-=12;if(m>=11&&diff<4)ly--;return new int[]{n-s+1,m,ly,l};}
}