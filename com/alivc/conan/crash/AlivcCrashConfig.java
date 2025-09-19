package com.alivc.conan.crash;

public class AlivcCrashConfig {
   private long a;
   private long b;
   private String c;
   private String d;
   private String e;

   public long getAlivcLogId() {
      return this.b;
   }

   public String getCrashFileSavePath() {
      return this.c;
   }

   public String getCrashFilter() {
      return this.e;
   }

   public String getCrashTraceId() {
      return this.d;
   }

   public long getEventReportId() {
      return this.a;
   }

   public void setAlivcLogId(long var1) {
      this.b = var1;
   }

   public void setCrashFileSavePath(String var1) {
      this.c = var1;
   }

   public void setCrashFilter(String var1) {
      this.e = var1;
   }

   public void setCrashTraceId(String var1) {
      this.d = var1;
   }

   public void setEventReportId(long var1) {
      this.a = var1;
   }
}
