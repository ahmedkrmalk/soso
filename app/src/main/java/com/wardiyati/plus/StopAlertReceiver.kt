package com.wardiyati.plus
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
/** Fired by the "إيقاف التنبيه" action button inside a notification. Stops everything ringing. */
class StopAlertReceiver: BroadcastReceiver(){
  override fun onReceive(c:Context, intent:Intent?){
    try{ c.getSystemService(NotificationManager::class.java).cancelAll() }catch(_:Exception){}
    try{ c.stopService(Intent(c, AlertForegroundService::class.java)) }catch(_:Exception){}
    try{ c.sendBroadcast(Intent("com.wardiyati.plus.STOP_ALARM_ACTIVITY")) }catch(_:Exception){}
  }
}
