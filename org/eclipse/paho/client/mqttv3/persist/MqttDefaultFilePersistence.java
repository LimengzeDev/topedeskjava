package org.eclipse.paho.client.mqttv3.persist;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.internal.FileLock;
import org.eclipse.paho.client.mqttv3.internal.MqttPersistentData;

public class MqttDefaultFilePersistence implements MqttClientPersistence {
   private static FilenameFilter FILENAME_FILTER;
   private static final String LOCK_FILENAME = ".lck";
   private static final String MESSAGE_BACKUP_FILE_EXTENSION = ".bup";
   private static final String MESSAGE_FILE_EXTENSION = ".msg";
   private File clientDir;
   private File dataDir;
   private FileLock fileLock;

   public MqttDefaultFilePersistence() {
      this(System.getProperty("user.dir"));
   }

   public MqttDefaultFilePersistence(String var1) {
      this.clientDir = null;
      this.fileLock = null;
      this.dataDir = new File(var1);
   }

   private void checkIsOpen() throws MqttPersistenceException {
      if (this.clientDir == null) {
         throw new MqttPersistenceException();
      }
   }

   private static FilenameFilter getFilenameFilter() {
      if (FILENAME_FILTER == null) {
         FILENAME_FILTER = new PersistanceFileNameFilter(".msg");
      }

      return FILENAME_FILTER;
   }

   private File[] getFiles() throws MqttPersistenceException {
      this.checkIsOpen();
      File[] var1 = this.clientDir.listFiles(getFilenameFilter());
      if (var1 != null) {
         return var1;
      } else {
         throw new MqttPersistenceException();
      }
   }

   private boolean isSafeChar(char var1) {
      return Character.isJavaIdentifierPart(var1) || var1 == '-';
   }

   private void restoreBackups(File var1) throws MqttPersistenceException {
      File[] var3 = var1.listFiles(new PersistanceFileFilter(".bup"));
      if (var3 != null) {
         for(int var2 = 0; var2 < var3.length; ++var2) {
            File var4 = new File(var1, var3[var2].getName().substring(0, var3[var2].getName().length() - 4));
            if (!var3[var2].renameTo(var4)) {
               var4.delete();
               var3[var2].renameTo(var4);
            }
         }

      } else {
         throw new MqttPersistenceException();
      }
   }

   public void clear() throws MqttPersistenceException {
      this.checkIsOpen();
      File[] var2 = this.getFiles();

      for(int var1 = 0; var1 < var2.length; ++var1) {
         var2[var1].delete();
      }

      this.clientDir.delete();
   }

   public void close() throws MqttPersistenceException {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label265: {
         FileLock var1;
         try {
            var1 = this.fileLock;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label265;
         }

         if (var1 != null) {
            try {
               var1.release();
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label265;
            }
         }

         try {
            if (this.getFiles().length == 0) {
               this.clientDir.delete();
            }
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label265;
         }

         label251:
         try {
            this.clientDir = null;
            return;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            break label251;
         }
      }

      while(true) {
         Throwable var32 = var10000;

         try {
            throw var32;
         } catch (Throwable var27) {
            var10000 = var27;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean containsKey(String var1) throws MqttPersistenceException {
      this.checkIsOpen();
      File var2 = this.clientDir;
      StringBuilder var3 = new StringBuilder(String.valueOf(var1));
      var3.append(".msg");
      return (new File(var2, var3.toString())).exists();
   }

   public MqttPersistable get(String var1) throws MqttPersistenceException {
      this.checkIsOpen();

      IOException var10000;
      label37: {
         int var3;
         byte[] var12;
         FileInputStream var13;
         boolean var10001;
         try {
            File var6 = this.clientDir;
            StringBuilder var7 = new StringBuilder(String.valueOf(var1));
            var7.append(".msg");
            File var5 = new File(var6, var7.toString());
            var13 = new FileInputStream(var5);
            var3 = var13.available();
            var12 = new byte[var3];
         } catch (IOException var10) {
            var10000 = var10;
            var10001 = false;
            break label37;
         }

         int var4;
         for(int var2 = 0; var2 < var3; var2 += var4) {
            try {
               var4 = var13.read(var12, var2, var3 - var2);
            } catch (IOException var9) {
               var10000 = var9;
               var10001 = false;
               break label37;
            }
         }

         try {
            var13.close();
            return new MqttPersistentData(var1, var12, 0, var3, (byte[])null, 0, 0);
         } catch (IOException var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      IOException var11 = var10000;
      throw new MqttPersistenceException(var11);
   }

   public Enumeration keys() throws MqttPersistenceException {
      this.checkIsOpen();
      File[] var4 = this.getFiles();
      Vector var2 = new Vector(var4.length);

      for(int var1 = 0; var1 < var4.length; ++var1) {
         String var3 = var4[var1].getName();
         var2.addElement(var3.substring(0, var3.length() - 4));
      }

      return var2.elements();
   }

   public void open(String param1, String param2) throws MqttPersistenceException {
      // $FF: Couldn't be decompiled
   }

   public void put(String var1, MqttPersistable var2) throws MqttPersistenceException {
      this.checkIsOpen();
      File var3 = this.clientDir;
      StringBuilder var4 = new StringBuilder(String.valueOf(var1));
      var4.append(".msg");
      var3 = new File(var3, var4.toString());
      File var12 = this.clientDir;
      StringBuilder var9 = new StringBuilder(String.valueOf(var1));
      var9.append(".msg");
      var9.append(".bup");
      File var10 = new File(var12, var9.toString());
      if (var3.exists() && !var3.renameTo(var10)) {
         var10.delete();
         var3.renameTo(var10);
      }

      try {
         FileOutputStream var13 = new FileOutputStream(var3);
         var13.write(var2.getHeaderBytes(), var2.getHeaderOffset(), var2.getHeaderLength());
         if (var2.getPayloadBytes() != null) {
            var13.write(var2.getPayloadBytes(), var2.getPayloadOffset(), var2.getPayloadLength());
         }

         var13.getFD().sync();
         var13.close();
         if (var10.exists()) {
            var10.delete();
         }
      } catch (IOException var7) {
         MqttPersistenceException var11 = new MqttPersistenceException(var7);
         throw var11;
      } finally {
         if (var10.exists() && !var10.renameTo(var3)) {
            var3.delete();
            var10.renameTo(var3);
         }

      }

   }

   public void remove(String var1) throws MqttPersistenceException {
      this.checkIsOpen();
      File var2 = this.clientDir;
      StringBuilder var3 = new StringBuilder(String.valueOf(var1));
      var3.append(".msg");
      File var4 = new File(var2, var3.toString());
      if (var4.exists()) {
         var4.delete();
      }

   }
}
