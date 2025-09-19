package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.Logger;
import java.util.WeakHashMap;

public class WakeLocks {
   private static final String TAG = Logger.tagWithPrefix("WakeLocks");
   private static final WeakHashMap<PowerManager.WakeLock, String> sWakeLocks = new WeakHashMap();

   private WakeLocks() {
   }

   public static void checkWakeLocks() {
      // $FF: Couldn't be decompiled
   }

   public static PowerManager.WakeLock newWakeLock(Context param0, String param1) {
      // $FF: Couldn't be decompiled
   }
}
