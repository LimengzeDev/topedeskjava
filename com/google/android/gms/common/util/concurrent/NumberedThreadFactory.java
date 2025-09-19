package com.google.android.gms.common.util.concurrent;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class NumberedThreadFactory implements ThreadFactory {
   private final int priority;
   private final ThreadFactory zzhr;
   private final String zzhs;
   private final AtomicInteger zzht;

   public NumberedThreadFactory(String var1) {
      this(var1, 0);
   }

   private NumberedThreadFactory(String var1, int var2) {
      this.zzht = new AtomicInteger();
      this.zzhr = Executors.defaultThreadFactory();
      this.zzhs = (String)Preconditions.checkNotNull(var1, "Name must not be null");
      this.priority = 0;
   }

   public Thread newThread(Runnable var1) {
      Thread var4 = this.zzhr.newThread(new zza(var1, 0));
      String var5 = this.zzhs;
      int var2 = this.zzht.getAndIncrement();
      StringBuilder var3 = new StringBuilder(String.valueOf(var5).length() + 13);
      var3.append(var5);
      var3.append("[");
      var3.append(var2);
      var3.append("]");
      var4.setName(var3.toString());
      return var4;
   }
}
