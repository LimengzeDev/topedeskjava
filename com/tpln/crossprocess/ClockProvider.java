package com.tpln.crossprocess;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.android.deskclock.Callback;
import com.android.deskclock.provider.Alarm;
import com.android.deskclock.provider.Ringtone;
import com.tpln.core.router.provider.ConnectionCallback;
import java.util.List;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u0003H&J\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u001a\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001bH&J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH&J\u0012\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u001fH&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0007H&J\u0012\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u001fH&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u001bH&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u001fH&J\b\u0010+\u001a\u00020\u0003H&J\b\u0010,\u001a\u00020\u0003H&J\u0018\u0010-\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006."},
   d2 = {"Lcom/tpln/crossprocess/ClockProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "addAlarm", "", "alarm", "Lcom/android/deskclock/provider/Alarm;", "day", "", "bind", "context", "Landroid/content/Context;", "connection", "Lcom/tpln/core/router/provider/ConnectionCallback;", "checkVersion", "deleteAlarm", "id", "", "callback", "Lcom/android/deskclock/Callback;", "deleteAlarmByType", "type", "deleteAlarms", "getRingtone", "", "Lcom/android/deskclock/provider/Ringtone;", "ignoreScreenOffShowLearnClockDialog", "ignore", "", "isLogin", "setAppId", "appId", "", "setImei", "imei", "setSnoozeLength", "minute", "setToken", "token", "showLearnClockDialog", "show", "skipAlarm", "startPlayingRingtone", "uri", "stopPlayingRingtone", "unbind", "updateAlarm", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface ClockProvider extends IProvider {
   void addAlarm(Alarm var1, int var2);

   void bind(Context var1, ConnectionCallback var2);

   void checkVersion();

   void deleteAlarm(long var1, Callback var3);

   void deleteAlarmByType(int var1, Callback var2);

   void deleteAlarms(Callback var1);

   List<Ringtone> getRingtone();

   void ignoreScreenOffShowLearnClockDialog(boolean var1);

   void isLogin(boolean var1);

   void setAppId(String var1);

   void setImei(String var1);

   void setSnoozeLength(int var1);

   void setToken(String var1);

   void showLearnClockDialog(boolean var1);

   void skipAlarm(long var1);

   void startPlayingRingtone(String var1);

   void stopPlayingRingtone();

   void unbind();

   void updateAlarm(Alarm var1, int var2);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void addAlarm$default(ClockProvider var0, Alarm var1, int var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 2) != 0) {
               var2 = 0;
            }

            var0.addAlarm(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addAlarm");
         }
      }
   }
}
