package io.netty.util;

import java.util.Arrays;

@Deprecated
public class ResourceLeakException extends RuntimeException {
   private static final long serialVersionUID = 7186453858343358280L;
   private final StackTraceElement[] cachedStackTrace = this.getStackTrace();

   public ResourceLeakException() {
   }

   public ResourceLeakException(String var1) {
      super(var1);
   }

   public ResourceLeakException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public ResourceLeakException(Throwable var1) {
      super(var1);
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof ResourceLeakException)) {
         return false;
      } else {
         return var1 == this ? true : Arrays.equals(this.cachedStackTrace, ((ResourceLeakException)var1).cachedStackTrace);
      }
   }

   public int hashCode() {
      StackTraceElement[] var4 = this.cachedStackTrace;
      int var3 = var4.length;
      int var1 = 0;

      int var2;
      for(var2 = 0; var1 < var3; ++var1) {
         var2 = var2 * 31 + var4[var1].hashCode();
      }

      return var2;
   }
}
