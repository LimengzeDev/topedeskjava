package com.orhanobut.logger;

public class DiskLogAdapter implements LogAdapter {
   private final FormatStrategy formatStrategy;

   public DiskLogAdapter() {
      this.formatStrategy = CsvFormatStrategy.newBuilder().build();
   }

   public DiskLogAdapter(FormatStrategy var1) {
      this.formatStrategy = (FormatStrategy)Utils.checkNotNull(var1);
   }

   public boolean isLoggable(int var1, String var2) {
      return true;
   }

   public void log(int var1, String var2, String var3) {
      this.formatStrategy.log(var1, var2, var3);
   }
}
