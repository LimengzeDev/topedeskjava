package com.arthenica.ffmpegkit;

public class Log {
   private final Level level;
   private final String message;
   private final long sessionId;

   public Log(long var1, Level var3, String var4) {
      this.sessionId = var1;
      this.level = var3;
      this.message = var4;
   }

   public Level getLevel() {
      return this.level;
   }

   public String getMessage() {
      return this.message;
   }

   public long getSessionId() {
      return this.sessionId;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Log{");
      var1.append("sessionId=");
      var1.append(this.sessionId);
      var1.append(", level=");
      var1.append(this.level);
      var1.append(", message=");
      var1.append("'");
      var1.append(this.message);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
