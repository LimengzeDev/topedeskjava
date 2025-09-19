package androidx.work.impl.foreground;

import androidx.work.ForegroundInfo;

public interface ForegroundProcessor {
   void startForeground(String var1, ForegroundInfo var2);

   void stopForeground(String var1);
}
