package com.orhanobut.logger;

public class PrettyFormatStrategy implements FormatStrategy {
   private static final String BOTTOM_BORDER = "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────";
   private static final char BOTTOM_LEFT_CORNER = '└';
   private static final int CHUNK_SIZE = 4000;
   private static final String DOUBLE_DIVIDER = "────────────────────────────────────────────────────────";
   private static final char HORIZONTAL_LINE = '│';
   private static final String MIDDLE_BORDER = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";
   private static final char MIDDLE_CORNER = '├';
   private static final int MIN_STACK_OFFSET = 5;
   private static final String SINGLE_DIVIDER = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";
   private static final String TOP_BORDER = "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────";
   private static final char TOP_LEFT_CORNER = '┌';
   private final LogStrategy logStrategy;
   private final int methodCount;
   private final int methodOffset;
   private final boolean showThreadInfo;
   private final String tag;

   private PrettyFormatStrategy(Builder var1) {
      Utils.checkNotNull(var1);
      this.methodCount = var1.methodCount;
      this.methodOffset = var1.methodOffset;
      this.showThreadInfo = var1.showThreadInfo;
      this.logStrategy = var1.logStrategy;
      this.tag = var1.tag;
   }

   // $FF: synthetic method
   PrettyFormatStrategy(Builder var1, Object var2) {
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

   private String getSimpleClassName(String var1) {
      Utils.checkNotNull(var1);
      return var1.substring(var1.lastIndexOf(".") + 1);
   }

   private int getStackOffset(StackTraceElement[] var1) {
      Utils.checkNotNull(var1);

      for(int var2 = 5; var2 < var1.length; ++var2) {
         String var3 = var1[var2].getClassName();
         if (!var3.equals(LoggerPrinter.class.getName()) && !var3.equals(Logger.class.getName())) {
            return var2 - 1;
         }
      }

      return -1;
   }

   private void logBottomBorder(int var1, String var2) {
      this.logChunk(var1, var2, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
   }

   private void logChunk(int var1, String var2, String var3) {
      Utils.checkNotNull(var3);
      this.logStrategy.log(var1, var2, var3);
   }

   private void logContent(int var1, String var2, String var3) {
      Utils.checkNotNull(var3);
      String[] var6 = var3.split(System.getProperty("line.separator"));
      int var5 = var6.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         var3 = var6[var4];
         StringBuilder var7 = new StringBuilder();
         var7.append("│ ");
         var7.append(var3);
         this.logChunk(var1, var2, var7.toString());
      }

   }

   private void logDivider(int var1, String var2) {
      this.logChunk(var1, var2, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
   }

   private void logHeaderContent(int var1, String var2, int var3) {
      StackTraceElement[] var7 = Thread.currentThread().getStackTrace();
      if (this.showThreadInfo) {
         StringBuilder var6 = new StringBuilder();
         var6.append("│ Thread: ");
         var6.append(Thread.currentThread().getName());
         this.logChunk(var1, var2, var6.toString());
         this.logDivider(var1, var2);
      }

      int var5 = this.getStackOffset(var7) + this.methodOffset;
      int var4 = var3;
      if (var3 + var5 > var7.length) {
         var4 = var7.length - var5 - 1;
      }

      for(String var10 = ""; var4 > 0; --var4) {
         var3 = var4 + var5;
         if (var3 < var7.length) {
            StringBuilder var8 = new StringBuilder();
            var8.append('│');
            var8.append(' ');
            var8.append(var10);
            var8.append(this.getSimpleClassName(var7[var3].getClassName()));
            var8.append(".");
            var8.append(var7[var3].getMethodName());
            var8.append(" ");
            var8.append(" (");
            var8.append(var7[var3].getFileName());
            var8.append(":");
            var8.append(var7[var3].getLineNumber());
            var8.append(")");
            StringBuilder var9 = new StringBuilder();
            var9.append(var10);
            var9.append("   ");
            var10 = var9.toString();
            this.logChunk(var1, var2, var8.toString());
         }
      }

   }

   private void logTopBorder(int var1, String var2) {
      this.logChunk(var1, var2, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
   }

   public static Builder newBuilder() {
      return new Builder();
   }

   public void log(int var1, String var2, String var3) {
      Utils.checkNotNull(var3);
      String var6 = this.formatTag(var2);
      this.logTopBorder(var1, var6);
      this.logHeaderContent(var1, var6, this.methodCount);
      byte[] var7 = var3.getBytes();
      int var5 = var7.length;
      if (var5 <= 4000) {
         if (this.methodCount > 0) {
            this.logDivider(var1, var6);
         }

         this.logContent(var1, var6, var3);
         this.logBottomBorder(var1, var6);
      } else {
         if (this.methodCount > 0) {
            this.logDivider(var1, var6);
         }

         for(int var4 = 0; var4 < var5; var4 += 4000) {
            this.logContent(var1, var6, new String(var7, var4, Math.min(var5 - var4, 4000)));
         }

         this.logBottomBorder(var1, var6);
      }
   }

   public static class Builder {
      LogStrategy logStrategy;
      int methodCount;
      int methodOffset;
      boolean showThreadInfo;
      String tag;

      private Builder() {
         this.methodCount = 2;
         this.methodOffset = 0;
         this.showThreadInfo = true;
         this.tag = "PRETTY_LOGGER";
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      public PrettyFormatStrategy build() {
         if (this.logStrategy == null) {
            this.logStrategy = new LogcatLogStrategy();
         }

         return new PrettyFormatStrategy(this);
      }

      public Builder logStrategy(LogStrategy var1) {
         this.logStrategy = var1;
         return this;
      }

      public Builder methodCount(int var1) {
         this.methodCount = var1;
         return this;
      }

      public Builder methodOffset(int var1) {
         this.methodOffset = var1;
         return this;
      }

      public Builder showThreadInfo(boolean var1) {
         this.showThreadInfo = var1;
         return this;
      }

      public Builder tag(String var1) {
         this.tag = var1;
         return this;
      }
   }
}
