package com.orhanobut.logger;

import android.os.Environment;
import android.os.HandlerThread;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CsvFormatStrategy implements FormatStrategy {
   private static final String NEW_LINE = System.getProperty("line.separator");
   private static final String NEW_LINE_REPLACEMENT = " <br> ";
   private static final String SEPARATOR = ",";
   private final Date date;
   private final SimpleDateFormat dateFormat;
   private final LogStrategy logStrategy;
   private final String tag;

   private CsvFormatStrategy(Builder var1) {
      Utils.checkNotNull(var1);
      this.date = var1.date;
      this.dateFormat = var1.dateFormat;
      this.logStrategy = var1.logStrategy;
      this.tag = var1.tag;
   }

   // $FF: synthetic method
   CsvFormatStrategy(Builder var1, Object var2) {
      this(var1);
   }

   private String formatTag(String var1) {
      if (!Utils.isEmpty(var1) && !Utils.equals(this.tag, var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.tag);
         var2.append("-");
         var2.append(var1);
         return var2.toString();
      } else {
         return this.tag;
      }
   }

   public static Builder newBuilder() {
      return new Builder();
   }

   public void log(int var1, String var2, String var3) {
      Utils.checkNotNull(var3);
      String var5 = this.formatTag(var2);
      this.date.setTime(System.currentTimeMillis());
      StringBuilder var4 = new StringBuilder();
      var4.append(Long.toString(this.date.getTime()));
      var4.append(",");
      var4.append(this.dateFormat.format(this.date));
      var4.append(",");
      var4.append(Utils.logLevel(var1));
      var4.append(",");
      var4.append(var5);
      String var6 = NEW_LINE;
      var2 = var3;
      if (var3.contains(var6)) {
         var2 = var3.replaceAll(var6, " <br> ");
      }

      var4.append(",");
      var4.append(var2);
      var4.append(var6);
      this.logStrategy.log(var1, var5, var4.toString());
   }

   public static final class Builder {
      private static final int MAX_BYTES = 512000;
      Date date;
      SimpleDateFormat dateFormat;
      LogStrategy logStrategy;
      String tag;

      private Builder() {
         this.tag = "PRETTY_LOGGER";
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      public CsvFormatStrategy build() {
         if (this.date == null) {
            this.date = new Date();
         }

         if (this.dateFormat == null) {
            this.dateFormat = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss.SSS", Locale.UK);
         }

         if (this.logStrategy == null) {
            String var2 = Environment.getExternalStorageDirectory().getAbsolutePath();
            StringBuilder var1 = new StringBuilder();
            var1.append(var2);
            var1.append(File.separatorChar);
            var1.append("logger");
            String var3 = var1.toString();
            StringBuilder var4 = new StringBuilder();
            var4.append("AndroidFileLogger.");
            var4.append(var3);
            HandlerThread var5 = new HandlerThread(var4.toString());
            var5.start();
            this.logStrategy = new DiskLogStrategy(new DiskLogStrategy.WriteHandler(var5.getLooper(), var3, 512000));
         }

         return new CsvFormatStrategy(this);
      }

      public Builder date(Date var1) {
         this.date = var1;
         return this;
      }

      public Builder dateFormat(SimpleDateFormat var1) {
         this.dateFormat = var1;
         return this;
      }

      public Builder logStrategy(LogStrategy var1) {
         this.logStrategy = var1;
         return this;
      }

      public Builder tag(String var1) {
         this.tag = var1;
         return this;
      }
   }
}
