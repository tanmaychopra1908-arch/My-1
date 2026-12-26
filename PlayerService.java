package com.jarvis.player;
import android.app.*; import android.content.*; import android.media.MediaPlayer; import android.net.Uri; import android.os.IBinder;
public class PlayerService extends Service {
 static MediaPlayer player;
 public void onCreate(){super.onCreate(); if(android.os.Build.VERSION.SDK_INT>=26) ((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(new NotificationChannel("music","Music playback",NotificationManager.IMPORTANCE_LOW));}
 public int onStartCommand(Intent i,int f,int id){
  String action=i.getAction(); if("pause".equals(action)){if(player!=null&&player.isPlaying())player.pause(); stopForeground(true); stopSelf(); return START_NOT_STICKY;}
  if("resume".equals(action)){if(player!=null){notifyUser("JARVIS Music");player.start();} return START_NOT_STICKY;}
  String uri=i.getStringExtra("uri"); if(uri!=null){try{notifyUser(i.getStringExtra("title"));if(player!=null)player.release(); player=MediaPlayer.create(this,Uri.parse(uri)); if(player!=null)player.start();}catch(Exception e){stopForeground(true);stopSelf();}} return START_NOT_STICKY;
 }
 void notifyUser(String title){Intent open=new Intent(this,MainActivity.class); PendingIntent pi=PendingIntent.getActivity(this,0,open,PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT); Notification n=new Notification.Builder(this,"music").setSmallIcon(android.R.drawable.ic_media_play).setContentTitle(title==null?"JARVIS Music":title).setContentText("Music is playing").setContentIntent(pi).setOngoing(true).build();startForeground(1,n);}
 public IBinder onBind(Intent i){return null;}
}