package com.bumptech.glide.disklrucache;

import android.os.StrictMode;
import android.os.Build.VERSION;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class DiskLruCache implements Closeable {
   static final long ANY_SEQUENCE_NUMBER = -1L;
   private static final String CLEAN = "CLEAN";
   private static final String DIRTY = "DIRTY";
   static final String JOURNAL_FILE = "journal";
   static final String JOURNAL_FILE_BACKUP = "journal.bkp";
   static final String JOURNAL_FILE_TEMP = "journal.tmp";
   static final String MAGIC = "libcore.io.DiskLruCache";
   private static final String READ = "READ";
   private static final String REMOVE = "REMOVE";
   static final String VERSION_1 = "1";
   private final int appVersion;
   private final Callable<Void> cleanupCallable;
   private final File directory;
   final ThreadPoolExecutor executorService;
   private final File journalFile;
   private final File journalFileBackup;
   private final File journalFileTmp;
   private Writer journalWriter;
   private final LinkedHashMap<String, Entry> lruEntries = new LinkedHashMap(0, 0.75F, true);
   private long maxSize;
   private long nextSequenceNumber = 0L;
   private int redundantOpCount;
   private long size = 0L;
   private final int valueCount;

   private DiskLruCache(File var1, int var2, int var3, long var4) {
      this.executorService = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DiskLruCacheThreadFactory());
      this.cleanupCallable = new Callable<Void>(this) {
         final DiskLruCache this$0;

         {
            this.this$0 = var1;
         }

         public Void call() throws Exception {
            DiskLruCache var2 = this.this$0;
            synchronized(var2){}

            Throwable var10000;
            boolean var10001;
            label197: {
               try {
                  if (this.this$0.journalWriter == null) {
                     return null;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label197;
               }

               try {
                  this.this$0.trimToSize();
                  if (this.this$0.journalRebuildRequired()) {
                     this.this$0.rebuildJournal();
                     this.this$0.redundantOpCount = 0;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label197;
               }

               label187:
               try {
                  return null;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label187;
               }
            }

            while(true) {
               Throwable var1 = var10000;

               try {
                  throw var1;
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  continue;
               }
            }
         }
      };
      this.directory = var1;
      this.appVersion = var2;
      this.journalFile = new File(var1, "journal");
      this.journalFileTmp = new File(var1, "journal.tmp");
      this.journalFileBackup = new File(var1, "journal.bkp");
      this.valueCount = var3;
      this.maxSize = var4;
   }

   private void checkNotClosed() {
      if (this.journalWriter == null) {
         throw new IllegalStateException("cache is closed");
      }
   }

   private static void closeWriter(Writer var0) throws IOException {
      if (VERSION.SDK_INT < 26) {
         var0.close();
      } else {
         StrictMode.ThreadPolicy var1 = StrictMode.getThreadPolicy();
         StrictMode.setThreadPolicy((new StrictMode.ThreadPolicy.Builder(var1)).permitUnbufferedIo().build());

         try {
            var0.close();
         } finally {
            StrictMode.setThreadPolicy(var1);
         }

      }
   }

   private void completeEdit(Editor var1, boolean var2) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label1853: {
         IllegalStateException var194;
         Entry var10;
         boolean var10001;
         label1848: {
            try {
               var10 = var1.entry;
               if (var10.currentEditor == var1) {
                  break label1848;
               }
            } catch (Throwable var193) {
               var10000 = var193;
               var10001 = false;
               break label1853;
            }

            try {
               var194 = new IllegalStateException();
               throw var194;
            } catch (Throwable var187) {
               var10000 = var187;
               var10001 = false;
               break label1853;
            }
         }

         int var4;
         label1860: {
            byte var5 = 0;
            int var3 = var5;
            if (var2) {
               label1859: {
                  var3 = var5;

                  try {
                     if (var10.readable) {
                        break label1859;
                     }
                  } catch (Throwable var191) {
                     var10000 = var191;
                     var10001 = false;
                     break label1853;
                  }

                  var4 = 0;

                  while(true) {
                     var3 = var5;

                     try {
                        if (var4 >= this.valueCount) {
                           break;
                        }

                        if (!var1.written[var4]) {
                           break label1860;
                        }

                        if (!var10.getDirtyFile(var4).exists()) {
                           var1.abort();
                           return;
                        }
                     } catch (Throwable var192) {
                        var10000 = var192;
                        var10001 = false;
                        break label1853;
                     }

                     ++var4;
                  }
               }
            }

            while(true) {
               long var6;
               File var11;
               label1866: {
                  try {
                     if (var3 < this.valueCount) {
                        var11 = var10.getDirtyFile(var3);
                        break label1866;
                     }
                  } catch (Throwable var190) {
                     var10000 = var190;
                     var10001 = false;
                     break label1853;
                  }

                  label1801: {
                     label1800: {
                        try {
                           ++this.redundantOpCount;
                           var10.currentEditor = null;
                           if (var10.readable | var2) {
                              var10.readable = true;
                              this.journalWriter.append("CLEAN");
                              this.journalWriter.append(' ');
                              this.journalWriter.append(var10.key);
                              this.journalWriter.append(var10.getLengths());
                              this.journalWriter.append('\n');
                              break label1800;
                           }
                        } catch (Throwable var186) {
                           var10000 = var186;
                           var10001 = false;
                           break label1853;
                        }

                        try {
                           this.lruEntries.remove(var10.key);
                           this.journalWriter.append("REMOVE");
                           this.journalWriter.append(' ');
                           this.journalWriter.append(var10.key);
                           this.journalWriter.append('\n');
                           break label1801;
                        } catch (Throwable var184) {
                           var10000 = var184;
                           var10001 = false;
                           break label1853;
                        }
                     }

                     if (var2) {
                        try {
                           var6 = (long)(this.nextSequenceNumber++);
                           var10.sequenceNumber = var6;
                        } catch (Throwable var185) {
                           var10000 = var185;
                           var10001 = false;
                           break label1853;
                        }
                     }
                  }

                  try {
                     flushWriter(this.journalWriter);
                     if (this.size <= this.maxSize && !this.journalRebuildRequired()) {
                        return;
                     }
                  } catch (Throwable var183) {
                     var10000 = var183;
                     var10001 = false;
                     break label1853;
                  }

                  try {
                     this.executorService.submit(this.cleanupCallable);
                  } catch (Throwable var182) {
                     var10000 = var182;
                     var10001 = false;
                     break label1853;
                  }

                  return;
               }

               if (var2) {
                  try {
                     if (var11.exists()) {
                        File var195 = var10.getCleanFile(var3);
                        var11.renameTo(var195);
                        long var8 = var10.lengths[var3];
                        var6 = var195.length();
                        var10.lengths[var3] = var6;
                        this.size = this.size - var8 + var6;
                     }
                  } catch (Throwable var188) {
                     var10000 = var188;
                     var10001 = false;
                     break label1853;
                  }
               } else {
                  try {
                     deleteIfExists(var11);
                  } catch (Throwable var189) {
                     var10000 = var189;
                     var10001 = false;
                     break label1853;
                  }
               }

               ++var3;
            }
         }

         label1778:
         try {
            var1.abort();
            StringBuilder var197 = new StringBuilder();
            var197.append("Newly created entry didn't create value for index ");
            var197.append(var4);
            var194 = new IllegalStateException(var197.toString());
            throw var194;
         } catch (Throwable var181) {
            var10000 = var181;
            var10001 = false;
            break label1778;
         }
      }

      Throwable var196 = var10000;
      throw var196;
   }

   private static void deleteIfExists(File var0) throws IOException {
      if (var0.exists() && !var0.delete()) {
         throw new IOException();
      }
   }

   private Editor edit(String var1, long var2) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label339: {
         Entry var6;
         boolean var10001;
         try {
            this.checkNotClosed();
            var6 = (Entry)this.lruEntries.get(var1);
         } catch (Throwable var37) {
            var10000 = var37;
            var10001 = false;
            break label339;
         }

         if (var2 != -1L) {
            if (var6 == null) {
               return null;
            }

            long var4;
            try {
               var4 = var6.sequenceNumber;
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label339;
            }

            if (var4 != var2) {
               return null;
            }
         }

         Editor var7;
         if (var6 == null) {
            try {
               var6 = new Entry(this, var1);
               this.lruEntries.put(var1, var6);
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label339;
            }
         } else {
            try {
               var7 = var6.currentEditor;
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label339;
            }

            if (var7 != null) {
               return null;
            }
         }

         try {
            var7 = new Editor(this, var6);
            var6.currentEditor = var7;
            this.journalWriter.append("DIRTY");
            this.journalWriter.append(' ');
            this.journalWriter.append(var1);
            this.journalWriter.append('\n');
            flushWriter(this.journalWriter);
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label339;
         }

         return var7;
      }

      Throwable var38 = var10000;
      throw var38;
   }

   private static void flushWriter(Writer var0) throws IOException {
      if (VERSION.SDK_INT < 26) {
         var0.flush();
      } else {
         StrictMode.ThreadPolicy var1 = StrictMode.getThreadPolicy();
         StrictMode.setThreadPolicy((new StrictMode.ThreadPolicy.Builder(var1)).permitUnbufferedIo().build());

         try {
            var0.flush();
         } finally {
            StrictMode.setThreadPolicy(var1);
         }

      }
   }

   private static String inputStreamToString(InputStream var0) throws IOException {
      return Util.readFully(new InputStreamReader(var0, Util.UTF_8));
   }

   private boolean journalRebuildRequired() {
      int var1 = this.redundantOpCount;
      boolean var2;
      if (var1 >= 2000 && var1 >= this.lruEntries.size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static DiskLruCache open(File var0, int var1, int var2, long var3) throws IOException {
      if (var3 <= 0L) {
         throw new IllegalArgumentException("maxSize <= 0");
      } else if (var2 > 0) {
         File var6 = new File(var0, "journal.bkp");
         if (var6.exists()) {
            File var5 = new File(var0, "journal");
            if (var5.exists()) {
               var6.delete();
            } else {
               renameTo(var6, var5, false);
            }
         }

         DiskLruCache var8 = new DiskLruCache(var0, var1, var2, var3);
         if (var8.journalFile.exists()) {
            try {
               var8.readJournal();
               var8.processJournal();
               return var8;
            } catch (IOException var9) {
               PrintStream var7 = System.out;
               StringBuilder var11 = new StringBuilder();
               var11.append("DiskLruCache ");
               var11.append(var0);
               var11.append(" is corrupt: ");
               var11.append(var9.getMessage());
               var11.append(", removing");
               var7.println(var11.toString());
               var8.delete();
            }
         }

         var0.mkdirs();
         DiskLruCache var10 = new DiskLruCache(var0, var1, var2, var3);
         var10.rebuildJournal();
         return var10;
      } else {
         throw new IllegalArgumentException("valueCount <= 0");
      }
   }

   private void processJournal() throws IOException {
      deleteIfExists(this.journalFileTmp);
      Iterator var5 = this.lruEntries.values().iterator();

      while(true) {
         while(var5.hasNext()) {
            Entry var3 = (Entry)var5.next();
            Editor var4 = var3.currentEditor;
            byte var2 = 0;
            int var1 = 0;
            if (var4 == null) {
               while(var1 < this.valueCount) {
                  this.size += var3.lengths[var1];
                  ++var1;
               }
            } else {
               var3.currentEditor = null;

               for(var1 = var2; var1 < this.valueCount; ++var1) {
                  deleteIfExists(var3.getCleanFile(var1));
                  deleteIfExists(var3.getDirtyFile(var1));
               }

               var5.remove();
            }
         }

         return;
      }
   }

   private void readJournal() throws IOException {
      // $FF: Couldn't be decompiled
   }

   private void readJournalLine(String var1) throws IOException {
      int var4 = var1.indexOf(32);
      StringBuilder var5;
      if (var4 != -1) {
         int var2 = var4 + 1;
         int var3 = var1.indexOf(32, var2);
         String var9;
         if (var3 == -1) {
            String var6 = var1.substring(var2);
            var9 = var6;
            if (var4 == 6) {
               var9 = var6;
               if (var1.startsWith("REMOVE")) {
                  this.lruEntries.remove(var6);
                  return;
               }
            }
         } else {
            var9 = var1.substring(var2, var3);
         }

         Entry var7 = (Entry)this.lruEntries.get(var9);
         Entry var10 = var7;
         if (var7 == null) {
            var10 = new Entry(this, var9);
            this.lruEntries.put(var9, var10);
         }

         if (var3 != -1 && var4 == 5 && var1.startsWith("CLEAN")) {
            String[] var8 = var1.substring(var3 + 1).split(" ");
            var10.readable = true;
            var10.currentEditor = null;
            var10.setLengths(var8);
         } else if (var3 == -1 && var4 == 5 && var1.startsWith("DIRTY")) {
            var10.currentEditor = new Editor(this, var10);
         } else if (var3 != -1 || var4 != 4 || !var1.startsWith("READ")) {
            var5 = new StringBuilder();
            var5.append("unexpected journal line: ");
            var5.append(var1);
            throw new IOException(var5.toString());
         }

      } else {
         var5 = new StringBuilder();
         var5.append("unexpected journal line: ");
         var5.append(var1);
         throw new IOException(var5.toString());
      }
   }

   private void rebuildJournal() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label820: {
         Writer var1;
         boolean var10001;
         try {
            var1 = this.journalWriter;
         } catch (Throwable var94) {
            var10000 = var94;
            var10001 = false;
            break label820;
         }

         if (var1 != null) {
            try {
               closeWriter(var1);
            } catch (Throwable var93) {
               var10000 = var93;
               var10001 = false;
               break label820;
            }
         }

         FileOutputStream var3;
         BufferedWriter var95;
         try {
            var3 = new FileOutputStream(this.journalFileTmp);
            OutputStreamWriter var2 = new OutputStreamWriter(var3, Util.US_ASCII);
            var95 = new BufferedWriter(var2);
         } catch (Throwable var92) {
            var10000 = var92;
            var10001 = false;
            break label820;
         }

         label821: {
            label803: {
               Iterator var98;
               try {
                  var95.write("libcore.io.DiskLruCache");
                  var95.write("\n");
                  var95.write("1");
                  var95.write("\n");
                  var95.write(Integer.toString(this.appVersion));
                  var95.write("\n");
                  var95.write(Integer.toString(this.valueCount));
                  var95.write("\n");
                  var95.write("\n");
                  var98 = this.lruEntries.values().iterator();
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label803;
               }

               label800:
               while(true) {
                  StringBuilder var4;
                  Entry var101;
                  while(true) {
                     try {
                        if (!var98.hasNext()) {
                           break label821;
                        }

                        var101 = (Entry)var98.next();
                        if (var101.currentEditor == null) {
                           break;
                        }

                        var4 = new StringBuilder();
                        var4.append("DIRTY ");
                        var4.append(var101.key);
                        var4.append('\n');
                        var95.write(var4.toString());
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break label800;
                     }
                  }

                  try {
                     var4 = new StringBuilder();
                     var4.append("CLEAN ");
                     var4.append(var101.key);
                     var4.append(var101.getLengths());
                     var4.append('\n');
                     var95.write(var4.toString());
                  } catch (Throwable var89) {
                     var10000 = var89;
                     var10001 = false;
                     break;
                  }
               }
            }

            Throwable var99 = var10000;

            try {
               closeWriter(var95);
               throw var99;
            } catch (Throwable var86) {
               var10000 = var86;
               var10001 = false;
               break label820;
            }
         }

         try {
            closeWriter(var95);
            if (this.journalFile.exists()) {
               renameTo(this.journalFile, this.journalFileBackup, true);
            }
         } catch (Throwable var88) {
            var10000 = var88;
            var10001 = false;
            break label820;
         }

         label782:
         try {
            renameTo(this.journalFileTmp, this.journalFile, false);
            this.journalFileBackup.delete();
            var3 = new FileOutputStream(this.journalFile, true);
            OutputStreamWriter var97 = new OutputStreamWriter(var3, Util.US_ASCII);
            BufferedWriter var100 = new BufferedWriter(var97);
            this.journalWriter = var100;
            return;
         } catch (Throwable var87) {
            var10000 = var87;
            var10001 = false;
            break label782;
         }
      }

      Throwable var96 = var10000;
      throw var96;
   }

   private static void renameTo(File var0, File var1, boolean var2) throws IOException {
      if (var2) {
         deleteIfExists(var1);
      }

      if (!var0.renameTo(var1)) {
         throw new IOException();
      }
   }

   private void trimToSize() throws IOException {
      while(this.size > this.maxSize) {
         this.remove((String)((Map.Entry)this.lruEntries.entrySet().iterator().next()).getKey());
      }

   }

   public void close() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label229: {
         Writer var1;
         boolean var10001;
         try {
            var1 = this.journalWriter;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label229;
         }

         if (var1 == null) {
            return;
         }

         Iterator var24;
         try {
            ArrayList var23 = new ArrayList(this.lruEntries.values());
            var24 = var23.iterator();
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label229;
         }

         while(true) {
            try {
               if (!var24.hasNext()) {
                  break;
               }

               Entry var2 = (Entry)var24.next();
               if (var2.currentEditor != null) {
                  var2.currentEditor.abort();
               }
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label229;
            }
         }

         try {
            this.trimToSize();
            closeWriter(this.journalWriter);
            this.journalWriter = null;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label229;
         }

         return;
      }

      Throwable var25 = var10000;
      throw var25;
   }

   public void delete() throws IOException {
      this.close();
      Util.deleteContents(this.directory);
   }

   public Editor edit(String var1) throws IOException {
      return this.edit(var1, -1L);
   }

   public void flush() throws IOException {
      synchronized(this){}

      try {
         this.checkNotClosed();
         this.trimToSize();
         flushWriter(this.journalWriter);
      } finally {
         ;
      }

   }

   public Value get(String var1) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label475: {
         Entry var5;
         boolean var10001;
         try {
            this.checkNotClosed();
            var5 = (Entry)this.lruEntries.get(var1);
         } catch (Throwable var48) {
            var10000 = var48;
            var10001 = false;
            break label475;
         }

         if (var5 == null) {
            return null;
         }

         boolean var4;
         try {
            var4 = var5.readable;
         } catch (Throwable var47) {
            var10000 = var47;
            var10001 = false;
            break label475;
         }

         if (!var4) {
            return null;
         }

         int var3;
         File[] var6;
         try {
            var6 = var5.cleanFiles;
            var3 = var6.length;
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label475;
         }

         for(int var2 = 0; var2 < var3; ++var2) {
            try {
               var4 = var6[var2].exists();
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label475;
            }

            if (!var4) {
               return null;
            }
         }

         try {
            ++this.redundantOpCount;
            this.journalWriter.append("READ");
            this.journalWriter.append(' ');
            this.journalWriter.append(var1);
            this.journalWriter.append('\n');
            if (this.journalRebuildRequired()) {
               this.executorService.submit(this.cleanupCallable);
            }
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label475;
         }

         Value var50;
         try {
            var50 = new Value(this, var1, var5.sequenceNumber, var5.cleanFiles, var5.lengths);
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label475;
         }

         return var50;
      }

      Throwable var49 = var10000;
      throw var49;
   }

   public File getDirectory() {
      return this.directory;
   }

   public long getMaxSize() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.maxSize;
      } finally {
         ;
      }

      return var1;
   }

   public boolean isClosed() {
      synchronized(this){}
      boolean var4 = false;

      Writer var2;
      try {
         var4 = true;
         var2 = this.journalWriter;
         var4 = false;
      } finally {
         if (var4) {
            ;
         }
      }

      boolean var1;
      if (var2 == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean remove(String var1) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label488: {
         Entry var4;
         boolean var10001;
         try {
            this.checkNotClosed();
            var4 = (Entry)this.lruEntries.get(var1);
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label488;
         }

         int var2 = 0;
         if (var4 == null) {
            return false;
         }

         try {
            if (var4.currentEditor != null) {
               return false;
            }
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label488;
         }

         File var3;
         label489: {
            while(true) {
               try {
                  if (var2 >= this.valueCount) {
                     break;
                  }

                  var3 = var4.getCleanFile(var2);
                  if (var3.exists() && !var3.delete()) {
                     break label489;
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label488;
               }

               try {
                  this.size -= var4.lengths[var2];
                  var4.lengths[var2] = 0L;
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label488;
               }

               ++var2;
            }

            try {
               ++this.redundantOpCount;
               this.journalWriter.append("REMOVE");
               this.journalWriter.append(' ');
               this.journalWriter.append(var1);
               this.journalWriter.append('\n');
               this.lruEntries.remove(var1);
               if (this.journalRebuildRequired()) {
                  this.executorService.submit(this.cleanupCallable);
               }
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label488;
            }

            return true;
         }

         label453:
         try {
            StringBuilder var49 = new StringBuilder();
            var49.append("failed to delete ");
            var49.append(var3);
            IOException var47 = new IOException(var49.toString());
            throw var47;
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            break label453;
         }
      }

      Throwable var48 = var10000;
      throw var48;
   }

   public void setMaxSize(long var1) {
      synchronized(this){}

      try {
         this.maxSize = var1;
         this.executorService.submit(this.cleanupCallable);
      } finally {
         ;
      }

   }

   public long size() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.size;
      } finally {
         ;
      }

      return var1;
   }

   private static final class DiskLruCacheThreadFactory implements ThreadFactory {
      private DiskLruCacheThreadFactory() {
      }

      // $FF: synthetic method
      DiskLruCacheThreadFactory(Object var1) {
         this();
      }

      public Thread newThread(Runnable var1) {
         synchronized(this){}

         Thread var2;
         try {
            var2 = new Thread(var1, "glide-disk-lru-cache-thread");
            var2.setPriority(1);
         } finally {
            ;
         }

         return var2;
      }
   }

   public final class Editor {
      private boolean committed;
      private final Entry entry;
      final DiskLruCache this$0;
      private final boolean[] written;

      private Editor(DiskLruCache var1, Entry var2) {
         this.this$0 = var1;
         this.entry = var2;
         boolean[] var3;
         if (var2.readable) {
            var3 = null;
         } else {
            var3 = new boolean[var1.valueCount];
         }

         this.written = var3;
      }

      // $FF: synthetic method
      Editor(DiskLruCache var1, Entry var2, Object var3) {
         this(var1, var2);
      }

      private InputStream newInputStream(int param1) throws IOException {
         // $FF: Couldn't be decompiled
      }

      public void abort() throws IOException {
         this.this$0.completeEdit(this, false);
      }

      public void abortUnlessCommitted() {
         if (!this.committed) {
            try {
               this.abort();
            } catch (IOException var2) {
            }
         }

      }

      public void commit() throws IOException {
         this.this$0.completeEdit(this, true);
         this.committed = true;
      }

      public File getFile(int var1) throws IOException {
         DiskLruCache var2 = this.this$0;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label207: {
            label206: {
               try {
                  if (this.entry.currentEditor == this) {
                     if (!this.entry.readable) {
                        this.written[var1] = true;
                     }
                     break label206;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label207;
               }

               try {
                  IllegalStateException var3 = new IllegalStateException();
                  throw var3;
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label207;
               }
            }

            label197:
            try {
               File var25 = this.entry.getDirtyFile(var1);
               this.this$0.directory.mkdirs();
               return var25;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label197;
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               continue;
            }
         }
      }

      public String getString(int var1) throws IOException {
         InputStream var2 = this.newInputStream(var1);
         String var3;
         if (var2 != null) {
            var3 = DiskLruCache.inputStreamToString(var2);
         } else {
            var3 = null;
         }

         return var3;
      }

      public void set(int var1, String var2) throws IOException {
         Object var3 = null;
         boolean var10 = false;

         OutputStreamWriter var4;
         try {
            var10 = true;
            FileOutputStream var5 = new FileOutputStream(this.getFile(var1));
            var4 = new OutputStreamWriter(var5, Util.UTF_8);
            var10 = false;
         } finally {
            if (var10) {
               Util.closeQuietly((Closeable)var3);
            }
         }

         try {
            var4.write(var2);
         } finally {
            ;
         }

         Util.closeQuietly(var4);
      }
   }

   private final class Entry {
      File[] cleanFiles;
      private Editor currentEditor;
      File[] dirtyFiles;
      private final String key;
      private final long[] lengths;
      private boolean readable;
      private long sequenceNumber;
      final DiskLruCache this$0;

      private Entry(DiskLruCache var1, String var2) {
         this.this$0 = var1;
         this.key = var2;
         this.lengths = new long[var1.valueCount];
         this.cleanFiles = new File[var1.valueCount];
         this.dirtyFiles = new File[var1.valueCount];
         StringBuilder var5 = new StringBuilder(var2);
         var5.append('.');
         int var4 = var5.length();

         for(int var3 = 0; var3 < var1.valueCount; ++var3) {
            var5.append(var3);
            this.cleanFiles[var3] = new File(var1.directory, var5.toString());
            var5.append(".tmp");
            this.dirtyFiles[var3] = new File(var1.directory, var5.toString());
            var5.setLength(var4);
         }

      }

      // $FF: synthetic method
      Entry(DiskLruCache var1, String var2, Object var3) {
         this(var1, var2);
      }

      private IOException invalidLengths(String[] var1) throws IOException {
         StringBuilder var2 = new StringBuilder();
         var2.append("unexpected journal line: ");
         var2.append(Arrays.toString(var1));
         throw new IOException(var2.toString());
      }

      private void setLengths(String[] var1) throws IOException {
         if (var1.length != this.this$0.valueCount) {
            throw this.invalidLengths(var1);
         } else {
            int var2 = 0;

            while(true) {
               try {
                  if (var2 >= var1.length) {
                     return;
                  }

                  this.lengths[var2] = Long.parseLong(var1[var2]);
               } catch (NumberFormatException var4) {
                  throw this.invalidLengths(var1);
               }

               ++var2;
            }
         }
      }

      public File getCleanFile(int var1) {
         return this.cleanFiles[var1];
      }

      public File getDirtyFile(int var1) {
         return this.dirtyFiles[var1];
      }

      public String getLengths() throws IOException {
         StringBuilder var6 = new StringBuilder();
         long[] var5 = this.lengths;
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            long var3 = var5[var1];
            var6.append(' ');
            var6.append(var3);
         }

         return var6.toString();
      }
   }

   public final class Value {
      private final File[] files;
      private final String key;
      private final long[] lengths;
      private final long sequenceNumber;
      final DiskLruCache this$0;

      private Value(DiskLruCache var1, String var2, long var3, File[] var5, long[] var6) {
         this.this$0 = var1;
         this.key = var2;
         this.sequenceNumber = var3;
         this.files = var5;
         this.lengths = var6;
      }

      // $FF: synthetic method
      Value(DiskLruCache var1, String var2, long var3, File[] var5, long[] var6, Object var7) {
         this(var1, var2, var3, var5, var6);
      }

      public Editor edit() throws IOException {
         return this.this$0.edit(this.key, this.sequenceNumber);
      }

      public File getFile(int var1) {
         return this.files[var1];
      }

      public long getLength(int var1) {
         return this.lengths[var1];
      }

      public String getString(int var1) throws IOException {
         return DiskLruCache.inputStreamToString(new FileInputStream(this.files[var1]));
      }
   }
}
