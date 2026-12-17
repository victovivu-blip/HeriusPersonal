package vn.herius.personal;
import android.content.*;import android.os.*;import java.time.*;import org.json.*;
final class LivingData{
 static String battery(Context c){Intent i=c.registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));if(i==null)return "Pin --";int l=i.getIntExtra("level",-1),s=i.getIntExtra("scale",100);return l<0||s<=0?"Pin --":"Pin "+Math.round(l*100f/s)+"%";}
 static String upcoming(Context c,boolean count){JSONArray a=Events.load(c);LocalDate today=LocalDate.now(Events.Z);for(int d=0;d<=366;d++)for(int j=0;j<a.length();j++){JSONObject e=a.optJSONObject(j);if(e!=null&&Events.match(e,today.plusDays(d)))return count?(d==0?"Hôm nay":d+" ngày")+" · "+e.optString("title"):e.optString("title");}return "Chưa có sự kiện";}
 static String weather(Context c){android.content.SharedPreferences p=c.getSharedPreferences("weather",0);long age=System.currentTimeMillis()-p.getLong("at",0);return p.getString("label","Chưa có thời tiết")+(age>7200000&&p.contains("at")?" · cũ":"");}
 static String label(Context c,String t){switch(t){case "battery":return battery(c);case "weather":return weather(c);case "event":return upcoming(c,false);case "countdown":return upcoming(c,true);case "festival":String h=Events.holiday(LocalDate.now(Events.Z));return h.isEmpty()?"Ngày bình an":h;default:return "";}}
}