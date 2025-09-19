package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
   public abstract int getEventType();

   public abstract long getTimeMillis();

   public String toString() {
      long var4 = this.getTimeMillis();
      int var1 = this.getEventType();
      long var2 = this.zzu();
      String var7 = this.zzv();
      StringBuilder var6 = new StringBuilder(String.valueOf(var7).length() + 53);
      var6.append(var4);
      var6.append("\t");
      var6.append(var1);
      var6.append("\t");
      var6.append(var2);
      var6.append(var7);
      return var6.toString();
   }

   public abstract long zzu();

   public abstract String zzv();

   public interface Types {
      int EVENT_TYPE_ACQUIRE_WAKE_LOCK = 7;
      int EVENT_TYPE_RELEASE_WAKE_LOCK = 8;
   }
}
