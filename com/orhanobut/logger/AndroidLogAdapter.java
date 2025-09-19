package com.orhanobut.logger;

public class AndroidLogAdapter implements LogAdapter {
   private final FormatStrategy formatStrategy;

   public AndroidLogAdapter() {
      this.formatStrategy = PrettyFormatStrategy.newBuilder().build();
   }

   public AndroidLogAdapter(FormatStrategy var1) {
      this.formatStrategy = (FormatStrategy)Utils.checkNotNull(var1);
   }

   public boolean isLoggable(int var1, String var2) {
      return true;
   }

   public void log(int var1, String var2, String var3) {
      this.formatStrategy.log(var1, var2, var3);
   }
}
