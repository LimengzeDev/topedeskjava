package com.orhanobut.logger;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class DiskLogStrategy implements LogStrategy {
   private final Handler handler;

   public DiskLogStrategy(Handler var1) {
      this.handler = (Handler)Utils.checkNotNull(var1);
   }

   public void log(int var1, String var2, String var3) {
      Utils.checkNotNull(var3);
      Handler var4 = this.handler;
      var4.sendMessage(var4.obtainMessage(var1, var3));
   }

   static class WriteHandler extends Handler {
      private final String folder;
      private final int maxFileSize;

      WriteHandler(Looper var1, String var2, int var3) {
         super((Looper)Utils.checkNotNull(var1));
         this.folder = (String)Utils.checkNotNull(var2);
         this.maxFileSize = var3;
      }

      private File getLogFile(String var1, String var2) {
         Utils.checkNotNull(var1);
         Utils.checkNotNull(var2);
         File var6 = new File(var1);
         if (!var6.exists()) {
            var6.mkdirs();
         }

         File var4 = null;
         File var7 = new File(var6, String.format("%s_%s.csv", var2, 0));
         int var3 = 0;

         while(true) {
            File var5 = var4;
            var4 = var7;
            if (!var7.exists()) {
               if (var5 != null) {
                  return var5.length() >= (long)this.maxFileSize ? var7 : var5;
               } else {
                  return var7;
               }
            }

            ++var3;
            var7 = new File(var6, String.format("%s_%s.csv", var2, var3));
         }
      }

      private void writeLog(FileWriter var1, String var2) throws IOException {
         Utils.checkNotNull(var1);
         Utils.checkNotNull(var2);
         var1.append(var2);
      }

      public void handleMessage(Message var1) {
         String var3 = (String)var1.obj;
         File var4 = this.getLogFile(this.folder, "logs");
         FileWriter var8 = null;

         label25: {
            FileWriter var2;
            try {
               var2 = new FileWriter(var4, true);
            } catch (IOException var7) {
               break label25;
            }

            try {
               this.writeLog(var2, var3);
               var2.flush();
               var2.close();
               return;
            } catch (IOException var6) {
               var8 = var2;
            }
         }

         if (var8 != null) {
            try {
               var8.flush();
               var8.close();
            } catch (IOException var5) {
            }
         }

      }
   }
}
