package org.eclipse.paho.client.mqttv3.internal;

import java.io.File;
import java.io.RandomAccessFile;

public class FileLock {
   private RandomAccessFile file;
   private Object fileLock;
   private File lockFile;

   public FileLock(File var1, String var2) throws Exception {
      this.lockFile = new File(var1, var2);
      if (ExceptionHelper.isClassAvailable("java.nio.channels.FileLock")) {
         try {
            RandomAccessFile var6 = new RandomAccessFile(this.lockFile, "rw");
            this.file = var6;
            Object var7 = var6.getClass().getMethod("getChannel").invoke(this.file);
            this.fileLock = var7.getClass().getMethod("tryLock").invoke(var7);
         } catch (NoSuchMethodException var3) {
            this.fileLock = null;
         } catch (IllegalArgumentException var4) {
            this.fileLock = null;
         } catch (IllegalAccessException var5) {
            this.fileLock = null;
         }

         if (this.fileLock == null) {
            this.release();
            throw new Exception("Problem obtaining file lock");
         }
      }

   }

   public void release() {
      // $FF: Couldn't be decompiled
   }
}
