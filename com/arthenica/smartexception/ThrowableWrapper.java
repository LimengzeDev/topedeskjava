package com.arthenica.smartexception;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Set;

public class ThrowableWrapper {
   private final ThrowableWrapper cause;
   private final String className;
   private final String message;
   private final StackTraceElementWrapper[] stackTrace;
   private final ThrowableWrapper[] suppressed;

   public ThrowableWrapper(String var1, ThrowableWrapper var2, String var3, ThrowableWrapper[] var4, StackTraceElementWrapper[] var5) {
      this.message = var1;
      this.cause = var2;
      this.className = var3;
      this.suppressed = var4;
      this.stackTrace = var5;
   }

   public ThrowableWrapper(Throwable var1) {
      this(var1, Collections.newSetFromMap(new IdentityHashMap()));
   }

   public ThrowableWrapper(Throwable var1, Set<Throwable> var2) {
      var2.add(var1);
      this.message = var1.getMessage();
      if (var1.getCause() != null && !var2.contains(var1.getCause())) {
         this.cause = new ThrowableWrapper(var1.getCause(), var2);
      } else {
         this.cause = null;
      }

      this.className = var1.getClass().getName();
      Throwable[] var6 = var1.getSuppressed();
      LinkedList var7 = new LinkedList();
      int var5 = var6.length;
      byte var4 = 0;

      int var3;
      for(var3 = 0; var3 < var5; ++var3) {
         if (!var2.contains(var6[var3])) {
            var7.add(new ThrowableWrapper(var6[var3], var2));
         }
      }

      this.suppressed = (ThrowableWrapper[])var7.toArray(new ThrowableWrapper[0]);
      StackTraceElement[] var8 = var1.getStackTrace();
      this.stackTrace = new StackTraceElementWrapper[var8.length];
      var5 = var8.length;

      for(var3 = var4; var3 < var5; ++var3) {
         this.stackTrace[var3] = new StackTraceElementWrapper(var8[var3]);
      }

   }

   public ThrowableWrapper getCause() {
      return this.cause;
   }

   public String getClassName() {
      return this.className;
   }

   public String getMessage() {
      return this.message;
   }

   public StackTraceElementWrapper[] getStackTrace() {
      return this.stackTrace;
   }

   public ThrowableWrapper[] getSuppressed() {
      return this.suppressed;
   }
}
