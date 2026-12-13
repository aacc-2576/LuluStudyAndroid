package com.lulu.study;
import android.app.*;import android.content.*;import android.content.pm.ServiceInfo;import android.os.*;
public class FocusService extends Service {
 static final String START="lulu.START",STOP="lulu.STOP",CHANNEL="lulu_focus";static final int ID=42;
 public void onCreate(){super.onCreate();if(Build.VERSION.SDK_INT>=26){NotificationManager n=getSystemService(NotificationManager.class);n.createNotificationChannel(new NotificationChannel(CHANNEL,"学习专注",NotificationManager.IMPORTANCE_LOW));}}
 public int onStartCommand(Intent i,int f,int id){if(i==null||STOP.equals(i.getAction())){stopForeground(true);stopSelf();return START_NOT_STICKY;}
 String subject=i.getStringExtra("subject");long at=i.getLongExtra("startedAt",System.currentTimeMillis());Intent open=new Intent(this,MainActivity.class);PendingIntent pi=PendingIntent.getActivity(this,0,open,PendingIntent.FLAG_UPDATE_CURRENT|(Build.VERSION.SDK_INT>=23?PendingIntent.FLAG_IMMUTABLE:0));
 Notification.Builder b=Build.VERSION.SDK_INT>=26?new Notification.Builder(this,CHANNEL):new Notification.Builder(this);
 Notification n=b.setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle("噜噜学习小站 · 正在专注").setContentText(subject==null?"专注计时进行中":subject).setContentIntent(pi).setOngoing(true).setOnlyAlertOnce(true).setWhen(at).setUsesChronometer(true).build();
 if(Build.VERSION.SDK_INT>=34)startForeground(ID,n,ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);else startForeground(ID,n);return START_STICKY;}
 public IBinder onBind(Intent i){return null;}
}
