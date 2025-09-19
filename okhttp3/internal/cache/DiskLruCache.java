package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.io.FileSystem;
import okio.BufferedSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

@Metadata(
   d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010)\n\u0002\b\u0007*\u0001\u0014\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0004[\\]^B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u000209H\u0016J!\u0010;\u001a\u0002092\n\u0010<\u001a\u00060=R\u00020\u00002\u0006\u0010>\u001a\u00020\u0010H\u0000¢\u0006\u0002\b?J\u0006\u0010@\u001a\u000209J \u0010A\u001a\b\u0018\u00010=R\u00020\u00002\u0006\u0010B\u001a\u00020(2\b\b\u0002\u0010C\u001a\u00020\u000bH\u0007J\u0006\u0010D\u001a\u000209J\b\u0010E\u001a\u000209H\u0016J\u0017\u0010F\u001a\b\u0018\u00010GR\u00020\u00002\u0006\u0010B\u001a\u00020(H\u0086\u0002J\u0006\u0010H\u001a\u000209J\u0006\u0010I\u001a\u00020\u0010J\b\u0010J\u001a\u00020\u0010H\u0002J\b\u0010K\u001a\u00020%H\u0002J\b\u0010L\u001a\u000209H\u0002J\b\u0010M\u001a\u000209H\u0002J\u0010\u0010N\u001a\u0002092\u0006\u0010O\u001a\u00020(H\u0002J\r\u0010P\u001a\u000209H\u0000¢\u0006\u0002\bQJ\u000e\u0010R\u001a\u00020\u00102\u0006\u0010B\u001a\u00020(J\u0019\u0010S\u001a\u00020\u00102\n\u0010T\u001a\u00060)R\u00020\u0000H\u0000¢\u0006\u0002\bUJ\b\u0010V\u001a\u00020\u0010H\u0002J\u0006\u00105\u001a\u00020\u000bJ\u0010\u0010W\u001a\f\u0012\b\u0012\u00060GR\u00020\u00000XJ\u0006\u0010Y\u001a\u000209J\u0010\u0010Z\u001a\u0002092\u0006\u0010B\u001a\u00020(H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\b\u0012\u00060)R\u00020\u00000'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R&\u0010\n\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006_"},
   d2 = {"Lokhttp3/internal/cache/DiskLruCache;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "fileSystem", "Lokhttp3/internal/io/FileSystem;", "directory", "Ljava/io/File;", "appVersion", "", "valueCount", "maxSize", "", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "(Lokhttp3/internal/io/FileSystem;Ljava/io/File;IIJLokhttp3/internal/concurrent/TaskRunner;)V", "civilizedFileSystem", "", "cleanupQueue", "Lokhttp3/internal/concurrent/TaskQueue;", "cleanupTask", "okhttp3/internal/cache/DiskLruCache$cleanupTask$1", "Lokhttp3/internal/cache/DiskLruCache$cleanupTask$1;", "closed", "getClosed$okhttp", "()Z", "setClosed$okhttp", "(Z)V", "getDirectory", "()Ljava/io/File;", "getFileSystem$okhttp", "()Lokhttp3/internal/io/FileSystem;", "hasJournalErrors", "initialized", "journalFile", "journalFileBackup", "journalFileTmp", "journalWriter", "Lokio/BufferedSink;", "lruEntries", "Ljava/util/LinkedHashMap;", "", "Lokhttp3/internal/cache/DiskLruCache$Entry;", "getLruEntries$okhttp", "()Ljava/util/LinkedHashMap;", "value", "getMaxSize", "()J", "setMaxSize", "(J)V", "mostRecentRebuildFailed", "mostRecentTrimFailed", "nextSequenceNumber", "redundantOpCount", "size", "getValueCount$okhttp", "()I", "checkNotClosed", "", "close", "completeEdit", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "success", "completeEdit$okhttp", "delete", "edit", "key", "expectedSequenceNumber", "evictAll", "flush", "get", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "initialize", "isClosed", "journalRebuildRequired", "newJournalWriter", "processJournal", "readJournal", "readJournalLine", "line", "rebuildJournal", "rebuildJournal$okhttp", "remove", "removeEntry", "entry", "removeEntry$okhttp", "removeOldestEntry", "snapshots", "", "trimToSize", "validateKey", "Companion", "Editor", "Entry", "Snapshot", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DiskLruCache implements Closeable, Flushable {
   public static final long ANY_SEQUENCE_NUMBER = -1L;
   public static final String CLEAN = "CLEAN";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String DIRTY = "DIRTY";
   public static final String JOURNAL_FILE = "journal";
   public static final String JOURNAL_FILE_BACKUP = "journal.bkp";
   public static final String JOURNAL_FILE_TEMP = "journal.tmp";
   public static final Regex LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");
   public static final String MAGIC = "libcore.io.DiskLruCache";
   public static final String READ = "READ";
   public static final String REMOVE = "REMOVE";
   public static final String VERSION_1 = "1";
   private final int appVersion;
   private boolean civilizedFileSystem;
   private final TaskQueue cleanupQueue;
   private final <undefinedtype> cleanupTask;
   private boolean closed;
   private final File directory;
   private final FileSystem fileSystem;
   private boolean hasJournalErrors;
   private boolean initialized;
   private final File journalFile;
   private final File journalFileBackup;
   private final File journalFileTmp;
   private BufferedSink journalWriter;
   private final LinkedHashMap<String, Entry> lruEntries;
   private long maxSize;
   private boolean mostRecentRebuildFailed;
   private boolean mostRecentTrimFailed;
   private long nextSequenceNumber;
   private int redundantOpCount;
   private long size;
   private final int valueCount;

   public DiskLruCache(FileSystem var1, File var2, int var3, int var4, long var5, TaskRunner var7) {
      Intrinsics.checkNotNullParameter(var1, "fileSystem");
      Intrinsics.checkNotNullParameter(var2, "directory");
      Intrinsics.checkNotNullParameter(var7, "taskRunner");
      super();
      this.fileSystem = var1;
      this.directory = var2;
      this.appVersion = var3;
      this.valueCount = var4;
      this.maxSize = var5;
      boolean var8 = false;
      this.lruEntries = new LinkedHashMap(0, 0.75F, true);
      this.cleanupQueue = var7.newQueue();
      this.cleanupTask = new Task(this, Intrinsics.stringPlus(Util.okHttpName, " Cache")) {
         final DiskLruCache this$0;

         {
            this.this$0 = var1;
         }

         public long runOnce() {
            // $FF: Couldn't be decompiled
         }
      };
      boolean var9;
      if (var5 > 0L) {
         var9 = true;
      } else {
         var9 = false;
      }

      if (var9) {
         var9 = var8;
         if (var4 > 0) {
            var9 = true;
         }

         if (var9) {
            this.journalFile = new File(var2, JOURNAL_FILE);
            this.journalFileTmp = new File(var2, JOURNAL_FILE_TEMP);
            this.journalFileBackup = new File(var2, JOURNAL_FILE_BACKUP);
         } else {
            throw new IllegalArgumentException("valueCount <= 0".toString());
         }
      } else {
         throw new IllegalArgumentException("maxSize <= 0".toString());
      }
   }

   // $FF: synthetic method
   public static final boolean access$getInitialized$p(DiskLruCache var0) {
      return var0.initialized;
   }

   // $FF: synthetic method
   public static final boolean access$journalRebuildRequired(DiskLruCache var0) {
      return var0.journalRebuildRequired();
   }

   // $FF: synthetic method
   public static final void access$setJournalWriter$p(DiskLruCache var0, BufferedSink var1) {
      var0.journalWriter = var1;
   }

   // $FF: synthetic method
   public static final void access$setMostRecentRebuildFailed$p(DiskLruCache var0, boolean var1) {
      var0.mostRecentRebuildFailed = var1;
   }

   // $FF: synthetic method
   public static final void access$setMostRecentTrimFailed$p(DiskLruCache var0, boolean var1) {
      var0.mostRecentTrimFailed = var1;
   }

   // $FF: synthetic method
   public static final void access$setRedundantOpCount$p(DiskLruCache var0, int var1) {
      var0.redundantOpCount = var1;
   }

   private final void checkNotClosed() {
      synchronized(this){}

      Throwable var10000;
      label72: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.closed;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label72;
         }

         if (var1 ^ true) {
            return;
         }

         label63:
         try {
            IllegalStateException var9 = new IllegalStateException("cache is closed".toString());
            throw var9;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label63;
         }
      }

      Throwable var2 = var10000;
      throw var2;
   }

   // $FF: synthetic method
   public static Editor edit$default(DiskLruCache var0, String var1, long var2, int var4, Object var5) throws IOException {
      if ((var4 & 2) != 0) {
         var2 = ANY_SEQUENCE_NUMBER;
      }

      return var0.edit(var1, var2);
   }

   private final boolean journalRebuildRequired() {
      int var1 = this.redundantOpCount;
      boolean var2;
      if (var1 >= 2000 && var1 >= this.lruEntries.size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final BufferedSink newJournalWriter() throws FileNotFoundException {
      return Okio.buffer((Sink)(new FaultHidingSink(this.fileSystem.appendingSink(this.journalFile), (Function1)(new Function1<IOException, Unit>(this) {
         final DiskLruCache this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(IOException var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            DiskLruCache var2 = this.this$0;
            if (Util.assertionsEnabled && !Thread.holdsLock(var2)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Thread ");
               var3.append(Thread.currentThread().getName());
               var3.append(" MUST hold lock on ");
               var3.append(var2);
               throw new AssertionError(var3.toString());
            } else {
               this.this$0.hasJournalErrors = true;
            }
         }
      }))));
   }

   private final void processJournal() throws IOException {
      this.fileSystem.delete(this.journalFileTmp);
      Iterator var4 = this.lruEntries.values().iterator();

      while(true) {
         while(var4.hasNext()) {
            Object var5 = var4.next();
            Intrinsics.checkNotNullExpressionValue(var5, "i.next()");
            Entry var6 = (Entry)var5;
            Editor var7 = var6.getCurrentEditor$okhttp();
            int var1 = 0;
            int var2 = 0;
            if (var7 == null) {
               int var3 = this.valueCount;

               for(var1 = var2; var1 < var3; ++var1) {
                  this.size += var6.getLengths$okhttp()[var1];
               }
            } else {
               var6.setCurrentEditor$okhttp((Editor)null);

               for(var2 = this.valueCount; var1 < var2; ++var1) {
                  this.fileSystem.delete((File)var6.getCleanFiles$okhttp().get(var1));
                  this.fileSystem.delete((File)var6.getDirtyFiles$okhttp().get(var1));
               }

               var4.remove();
            }
         }

         return;
      }
   }

   private final void readJournal() throws IOException {
      // $FF: Couldn't be decompiled
   }

   private final void readJournalLine(String var1) throws IOException {
      CharSequence var5 = (CharSequence)var1;
      int var4 = StringsKt.indexOf$default(var5, ' ', 0, false, 6, (Object)null);
      if (var4 != -1) {
         int var3 = var4 + 1;
         int var2 = StringsKt.indexOf$default(var5, ' ', var3, false, 4, (Object)null);
         String var6;
         String var9;
         if (var2 == -1) {
            var9 = var1.substring(var3);
            Intrinsics.checkNotNullExpressionValue(var9, "this as java.lang.String).substring(startIndex)");
            String var7 = REMOVE;
            var6 = var9;
            if (var4 == var7.length()) {
               var6 = var9;
               if (StringsKt.startsWith$default(var1, var7, false, 2, (Object)null)) {
                  this.lruEntries.remove(var9);
                  return;
               }
            }
         } else {
            var6 = var1.substring(var3, var2);
            Intrinsics.checkNotNullExpressionValue(var6, "this as java.lang.String…ing(startIndex, endIndex)");
         }

         Entry var11 = (Entry)this.lruEntries.get(var6);
         Entry var10 = var11;
         if (var11 == null) {
            var10 = new Entry(this, var6);
            ((Map)this.lruEntries).put(var6, var10);
         }

         if (var2 != -1) {
            var6 = CLEAN;
            if (var4 == var6.length() && StringsKt.startsWith$default(var1, var6, false, 2, (Object)null)) {
               var1 = var1.substring(var2 + 1);
               Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
               List var8 = StringsKt.split$default((CharSequence)var1, new char[]{' '}, false, 0, 6, (Object)null);
               var10.setReadable$okhttp(true);
               var10.setCurrentEditor$okhttp((Editor)null);
               var10.setLengths$okhttp(var8);
               return;
            }
         }

         if (var2 == -1) {
            var6 = DIRTY;
            if (var4 == var6.length() && StringsKt.startsWith$default(var1, var6, false, 2, (Object)null)) {
               var10.setCurrentEditor$okhttp(new Editor(this, var10));
               return;
            }
         }

         if (var2 == -1) {
            var9 = READ;
            if (var4 == var9.length() && StringsKt.startsWith$default(var1, var9, false, 2, (Object)null)) {
               return;
            }
         }

         throw new IOException(Intrinsics.stringPlus("unexpected journal line: ", var1));
      } else {
         throw new IOException(Intrinsics.stringPlus("unexpected journal line: ", var1));
      }
   }

   private final boolean removeOldestEntry() {
      Iterator var2 = this.lruEntries.values().iterator();

      Entry var1;
      do {
         if (!var2.hasNext()) {
            return false;
         }

         var1 = (Entry)var2.next();
      } while(var1.getZombie$okhttp());

      Intrinsics.checkNotNullExpressionValue(var1, "toEvict");
      this.removeEntry$okhttp(var1);
      return true;
   }

   private final void validateKey(String var1) {
      if (!LEGAL_KEY_PATTERN.matches((CharSequence)var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("keys must match regex [a-z0-9_-]{1,120}: \"");
         var2.append(var1);
         var2.append('"');
         throw new IllegalArgumentException(var2.toString().toString());
      }
   }

   public void close() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label857: {
         boolean var10001;
         label861: {
            try {
               if (this.initialized && !this.closed) {
                  break label861;
               }
            } catch (Throwable var95) {
               var10000 = var95;
               var10001 = false;
               break label857;
            }

            try {
               this.closed = true;
            } catch (Throwable var94) {
               var10000 = var94;
               var10001 = false;
               break label857;
            }

            return;
         }

         Collection var4;
         try {
            var4 = this.lruEntries.values();
            Intrinsics.checkNotNullExpressionValue(var4, "lruEntries.values");
         } catch (Throwable var93) {
            var10000 = var93;
            var10001 = false;
            break label857;
         }

         int var1 = 0;

         Object[] var96;
         try {
            var96 = var4.toArray(new Entry[0]);
         } catch (Throwable var92) {
            var10000 = var92;
            var10001 = false;
            break label857;
         }

         if (var96 != null) {
            label859: {
               Entry[] var97;
               int var3;
               try {
                  var97 = (Entry[])var96;
                  var3 = var97.length;
               } catch (Throwable var89) {
                  var10000 = var89;
                  var10001 = false;
                  break label859;
               }

               while(var1 < var3) {
                  Entry var5 = var97[var1];
                  int var2 = var1 + 1;
                  var1 = var2;

                  Editor var100;
                  try {
                     if (var5.getCurrentEditor$okhttp() == null) {
                        continue;
                     }

                     var100 = var5.getCurrentEditor$okhttp();
                  } catch (Throwable var90) {
                     var10000 = var90;
                     var10001 = false;
                     break label859;
                  }

                  if (var100 == null) {
                     var1 = var2;
                  } else {
                     try {
                        var100.detach$okhttp();
                     } catch (Throwable var88) {
                        var10000 = var88;
                        var10001 = false;
                        break label859;
                     }

                     var1 = var2;
                  }
               }

               try {
                  this.trimToSize();
                  BufferedSink var98 = this.journalWriter;
                  Intrinsics.checkNotNull(var98);
                  var98.close();
                  this.journalWriter = null;
                  this.closed = true;
               } catch (Throwable var87) {
                  var10000 = var87;
                  var10001 = false;
                  break label859;
               }

               return;
            }
         } else {
            label832:
            try {
               NullPointerException var101 = new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               throw var101;
            } catch (Throwable var91) {
               var10000 = var91;
               var10001 = false;
               break label832;
            }
         }
      }

      Throwable var99 = var10000;
      throw var99;
   }

   public final void completeEdit$okhttp(Editor var1, boolean var2) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label2818: {
         boolean var10001;
         IllegalStateException var318;
         label2841: {
            Entry var10;
            try {
               Intrinsics.checkNotNullParameter(var1, "editor");
               var10 = var1.getEntry$okhttp();
               if (!Intrinsics.areEqual(var10.getCurrentEditor$okhttp(), var1)) {
                  break label2841;
               }
            } catch (Throwable var317) {
               var10000 = var317;
               var10001 = false;
               break label2818;
            }

            byte var4 = 0;
            int var3;
            int var5;
            if (var2) {
               label2829: {
                  try {
                     if (var10.getReadable$okhttp()) {
                        break label2829;
                     }

                     var5 = this.valueCount;
                  } catch (Throwable var315) {
                     var10000 = var315;
                     var10001 = false;
                     break label2818;
                  }

                  for(var3 = 0; var3 < var5; ++var3) {
                     boolean[] var11;
                     try {
                        var11 = var1.getWritten$okhttp();
                        Intrinsics.checkNotNull(var11);
                     } catch (Throwable var312) {
                        var10000 = var312;
                        var10001 = false;
                        break label2818;
                     }

                     if (!var11[var3]) {
                        try {
                           var1.abort();
                           var318 = new IllegalStateException(Intrinsics.stringPlus("Newly created entry didn't create value for index ", var3));
                           throw var318;
                        } catch (Throwable var301) {
                           var10000 = var301;
                           var10001 = false;
                           break label2818;
                        }
                     }

                     try {
                        if (!this.fileSystem.exists((File)var10.getDirtyFiles$okhttp().get(var3))) {
                           var1.abort();
                           return;
                        }
                     } catch (Throwable var316) {
                        var10000 = var316;
                        var10001 = false;
                        break label2818;
                     }
                  }
               }
            }

            try {
               var5 = this.valueCount;
            } catch (Throwable var311) {
               var10000 = var311;
               var10001 = false;
               break label2818;
            }

            long var6;
            for(var3 = var4; var3 < var5; ++var3) {
               File var319;
               try {
                  var319 = (File)var10.getDirtyFiles$okhttp().get(var3);
               } catch (Throwable var310) {
                  var10000 = var310;
                  var10001 = false;
                  break label2818;
               }

               if (var2) {
                  try {
                     if (!var10.getZombie$okhttp()) {
                        if (this.fileSystem.exists(var319)) {
                           File var322 = (File)var10.getCleanFiles$okhttp().get(var3);
                           this.fileSystem.rename(var319, var322);
                           long var8 = var10.getLengths$okhttp()[var3];
                           var6 = this.fileSystem.size(var322);
                           var10.getLengths$okhttp()[var3] = var6;
                           this.size = this.size - var8 + var6;
                        }
                        continue;
                     }
                  } catch (Throwable var314) {
                     var10000 = var314;
                     var10001 = false;
                     break label2818;
                  }
               }

               try {
                  this.fileSystem.delete(var319);
               } catch (Throwable var309) {
                  var10000 = var309;
                  var10001 = false;
                  break label2818;
               }
            }

            try {
               var10.setCurrentEditor$okhttp((Editor)null);
               if (var10.getZombie$okhttp()) {
                  this.removeEntry$okhttp(var10);
                  return;
               }
            } catch (Throwable var313) {
               var10000 = var313;
               var10001 = false;
               break label2818;
            }

            BufferedSink var320;
            label2828: {
               label2759: {
                  try {
                     ++this.redundantOpCount;
                     var320 = this.journalWriter;
                     Intrinsics.checkNotNull(var320);
                     if (var10.getReadable$okhttp()) {
                        break label2759;
                     }
                  } catch (Throwable var307) {
                     var10000 = var307;
                     var10001 = false;
                     break label2818;
                  }

                  if (!var2) {
                     try {
                        this.getLruEntries$okhttp().remove(var10.getKey$okhttp());
                        var320.writeUtf8(REMOVE).writeByte(32);
                        var320.writeUtf8(var10.getKey$okhttp());
                        var320.writeByte(10);
                        break label2828;
                     } catch (Throwable var306) {
                        var10000 = var306;
                        var10001 = false;
                        break label2818;
                     }
                  }
               }

               try {
                  var10.setReadable$okhttp(true);
                  var320.writeUtf8(CLEAN).writeByte(32);
                  var320.writeUtf8(var10.getKey$okhttp());
                  var10.writeLengths$okhttp(var320);
                  var320.writeByte(10);
               } catch (Throwable var305) {
                  var10000 = var305;
                  var10001 = false;
                  break label2818;
               }

               if (var2) {
                  try {
                     var6 = (long)(this.nextSequenceNumber++);
                     var10.setSequenceNumber$okhttp(var6);
                  } catch (Throwable var304) {
                     var10000 = var304;
                     var10001 = false;
                     break label2818;
                  }
               }
            }

            try {
               var320.flush();
               if (this.size <= this.maxSize && !this.journalRebuildRequired()) {
                  return;
               }
            } catch (Throwable var303) {
               var10000 = var303;
               var10001 = false;
               break label2818;
            }

            try {
               TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, (Object)null);
            } catch (Throwable var302) {
               var10000 = var302;
               var10001 = false;
               break label2818;
            }

            return;
         }

         label2763:
         try {
            var318 = new IllegalStateException("Check failed.".toString());
            throw var318;
         } catch (Throwable var308) {
            var10000 = var308;
            var10001 = false;
            break label2763;
         }
      }

      Throwable var321 = var10000;
      throw var321;
   }

   public final void delete() throws IOException {
      this.close();
      this.fileSystem.deleteContents(this.directory);
   }

   public final Editor edit(String var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "key");
      return edit$default(this, var1, 0L, 2, (Object)null);
   }

   public final Editor edit(String var1, long var2) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label978: {
         Entry var9;
         boolean var10001;
         label979: {
            try {
               Intrinsics.checkNotNullParameter(var1, "key");
               this.initialize();
               this.checkNotClosed();
               this.validateKey(var1);
               var9 = (Entry)this.lruEntries.get(var1);
               if (var2 == ANY_SEQUENCE_NUMBER) {
                  break label979;
               }
            } catch (Throwable var99) {
               var10000 = var99;
               var10001 = false;
               break label978;
            }

            if (var9 == null) {
               return null;
            }

            long var5;
            try {
               var5 = var9.getSequenceNumber$okhttp();
            } catch (Throwable var98) {
               var10000 = var98;
               var10001 = false;
               break label978;
            }

            if (var5 != var2) {
               return null;
            }
         }

         Editor var8;
         if (var9 == null) {
            var8 = null;
         } else {
            try {
               var8 = var9.getCurrentEditor$okhttp();
            } catch (Throwable var97) {
               var10000 = var97;
               var10001 = false;
               break label978;
            }
         }

         if (var8 != null) {
            return null;
         }

         if (var9 != null) {
            int var4;
            try {
               var4 = var9.getLockingSourceCount$okhttp();
            } catch (Throwable var96) {
               var10000 = var96;
               var10001 = false;
               break label978;
            }

            if (var4 != 0) {
               return null;
            }
         }

         label981: {
            try {
               if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
                  break label981;
               }
            } catch (Throwable var95) {
               var10000 = var95;
               var10001 = false;
               break label978;
            }

            try {
               TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, (Object)null);
            } catch (Throwable var94) {
               var10000 = var94;
               var10001 = false;
               break label978;
            }

            return null;
         }

         boolean var7;
         try {
            BufferedSink var102 = this.journalWriter;
            Intrinsics.checkNotNull(var102);
            var102.writeUtf8(DIRTY).writeByte(32).writeUtf8(var1).writeByte(10);
            var102.flush();
            var7 = this.hasJournalErrors;
         } catch (Throwable var93) {
            var10000 = var93;
            var10001 = false;
            break label978;
         }

         if (var7) {
            return null;
         }

         Entry var103 = var9;
         if (var9 == null) {
            try {
               var103 = new Entry(this, var1);
               ((Map)this.lruEntries).put(var1, var103);
            } catch (Throwable var92) {
               var10000 = var92;
               var10001 = false;
               break label978;
            }
         }

         Editor var101;
         try {
            var101 = new Editor(this, var103);
            var103.setCurrentEditor$okhttp(var101);
         } catch (Throwable var91) {
            var10000 = var91;
            var10001 = false;
            break label978;
         }

         return var101;
      }

      Throwable var100 = var10000;
      throw var100;
   }

   public final void evictAll() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label284: {
         Object[] var35;
         boolean var10001;
         try {
            this.initialize();
            Collection var3 = this.lruEntries.values();
            Intrinsics.checkNotNullExpressionValue(var3, "lruEntries.values");
            var35 = var3.toArray(new Entry[0]);
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label284;
         }

         if (var35 != null) {
            label288: {
               int var2;
               Entry[] var36;
               try {
                  var36 = (Entry[])var35;
                  var2 = var36.length;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label288;
               }

               int var1 = 0;

               while(var1 < var2) {
                  Entry var4 = var36[var1];
                  ++var1;

                  try {
                     Intrinsics.checkNotNullExpressionValue(var4, "entry");
                     this.removeEntry$okhttp(var4);
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label288;
                  }
               }

               try {
                  this.mostRecentTrimFailed = false;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label288;
               }

               return;
            }
         } else {
            label280:
            try {
               NullPointerException var38 = new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               throw var38;
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label280;
            }
         }
      }

      Throwable var37 = var10000;
      throw var37;
   }

   public void flush() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.initialized;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         if (!var1) {
            return;
         }

         try {
            this.checkNotClosed();
            this.trimToSize();
            BufferedSink var9 = this.journalWriter;
            Intrinsics.checkNotNull(var9);
            var9.flush();
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         return;
      }

      Throwable var2 = var10000;
      throw var2;
   }

   public final Snapshot get(String var1) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label156: {
         boolean var10001;
         Entry var2;
         try {
            Intrinsics.checkNotNullParameter(var1, "key");
            this.initialize();
            this.checkNotClosed();
            this.validateKey(var1);
            var2 = (Entry)this.lruEntries.get(var1);
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label156;
         }

         if (var2 == null) {
            return null;
         }

         Snapshot var3;
         try {
            var3 = var2.snapshot$okhttp();
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label156;
         }

         if (var3 == null) {
            return null;
         }

         try {
            ++this.redundantOpCount;
            BufferedSink var17 = this.journalWriter;
            Intrinsics.checkNotNull(var17);
            var17.writeUtf8(READ).writeByte(32).writeUtf8(var1).writeByte(10);
            if (this.journalRebuildRequired()) {
               TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, (Object)null);
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label156;
         }

         return var3;
      }

      Throwable var16 = var10000;
      throw var16;
   }

   public final boolean getClosed$okhttp() {
      return this.closed;
   }

   public final File getDirectory() {
      return this.directory;
   }

   public final FileSystem getFileSystem$okhttp() {
      return this.fileSystem;
   }

   public final LinkedHashMap<String, Entry> getLruEntries$okhttp() {
      return this.lruEntries;
   }

   public final long getMaxSize() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.maxSize;
      } finally {
         ;
      }

      return var1;
   }

   public final int getValueCount$okhttp() {
      return this.valueCount;
   }

   public final void initialize() throws IOException {
      // $FF: Couldn't be decompiled
   }

   public final boolean isClosed() {
      synchronized(this){}

      boolean var1;
      try {
         var1 = this.closed;
      } finally {
         ;
      }

      return var1;
   }

   public final void rebuildJournal$okhttp() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label1106: {
         BufferedSink var1;
         boolean var10001;
         try {
            var1 = this.journalWriter;
         } catch (Throwable var136) {
            var10000 = var136;
            var10001 = false;
            break label1106;
         }

         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var135) {
               var10000 = var135;
               var10001 = false;
               break label1106;
            }
         }

         Closeable var137;
         try {
            var137 = (Closeable)Okio.buffer(this.fileSystem.sink(this.journalFileTmp));
         } catch (Throwable var134) {
            var10000 = var134;
            var10001 = false;
            break label1106;
         }

         label1107: {
            label1089: {
               BufferedSink var3;
               Iterator var4;
               try {
                  var3 = (BufferedSink)var137;
                  var3.writeUtf8(MAGIC).writeByte(10);
                  var3.writeUtf8(VERSION_1).writeByte(10);
                  var3.writeDecimalLong((long)this.appVersion).writeByte(10);
                  var3.writeDecimalLong((long)this.getValueCount$okhttp()).writeByte(10);
                  var3.writeByte(10);
                  var4 = this.getLruEntries$okhttp().values().iterator();
               } catch (Throwable var132) {
                  var10000 = var132;
                  var10001 = false;
                  break label1089;
               }

               label1088:
               while(true) {
                  Entry var139;
                  while(true) {
                     try {
                        if (var4.hasNext()) {
                           var139 = (Entry)var4.next();
                           if (var139.getCurrentEditor$okhttp() == null) {
                              break;
                           }

                           var3.writeUtf8(DIRTY).writeByte(32);
                           var3.writeUtf8(var139.getKey$okhttp());
                           var3.writeByte(10);
                           continue;
                        }
                     } catch (Throwable var133) {
                        var10000 = var133;
                        var10001 = false;
                        break label1088;
                     }

                     try {
                        Unit var2 = Unit.INSTANCE;
                        break label1107;
                     } catch (Throwable var130) {
                        var10000 = var130;
                        var10001 = false;
                        break label1088;
                     }
                  }

                  try {
                     var3.writeUtf8(CLEAN).writeByte(32);
                     var3.writeUtf8(var139.getKey$okhttp());
                     var139.writeLengths$okhttp(var3);
                     var3.writeByte(10);
                  } catch (Throwable var131) {
                     var10000 = var131;
                     var10001 = false;
                     break;
                  }
               }
            }

            Throwable var140 = var10000;

            try {
               throw var140;
            } finally {
               try {
                  CloseableKt.closeFinally(var137, var140);
               } catch (Throwable var126) {
                  var10000 = var126;
                  var10001 = false;
                  break label1106;
               }
            }
         }

         try {
            CloseableKt.closeFinally(var137, (Throwable)null);
            if (this.fileSystem.exists(this.journalFile)) {
               this.fileSystem.rename(this.journalFile, this.journalFileBackup);
            }
         } catch (Throwable var129) {
            var10000 = var129;
            var10001 = false;
            break label1106;
         }

         label1064:
         try {
            this.fileSystem.rename(this.journalFileTmp, this.journalFile);
            this.fileSystem.delete(this.journalFileBackup);
            this.journalWriter = this.newJournalWriter();
            this.hasJournalErrors = false;
            this.mostRecentRebuildFailed = false;
            return;
         } catch (Throwable var128) {
            var10000 = var128;
            var10001 = false;
            break label1064;
         }
      }

      Throwable var138 = var10000;
      throw var138;
   }

   public final boolean remove(String var1) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label140: {
         boolean var10001;
         Entry var15;
         try {
            Intrinsics.checkNotNullParameter(var1, "key");
            this.initialize();
            this.checkNotClosed();
            this.validateKey(var1);
            var15 = (Entry)this.lruEntries.get(var1);
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label140;
         }

         if (var15 == null) {
            return false;
         }

         boolean var2;
         try {
            var2 = this.removeEntry$okhttp(var15);
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label140;
         }

         if (var2) {
            try {
               if (this.size <= this.maxSize) {
                  this.mostRecentTrimFailed = false;
               }
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label140;
            }
         }

         return var2;
      }

      Throwable var16 = var10000;
      throw var16;
   }

   public final boolean removeEntry$okhttp(Entry var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "entry");
      BufferedSink var4;
      if (!this.civilizedFileSystem) {
         if (var1.getLockingSourceCount$okhttp() > 0) {
            var4 = this.journalWriter;
            if (var4 != null) {
               var4.writeUtf8(DIRTY);
               var4.writeByte(32);
               var4.writeUtf8(var1.getKey$okhttp());
               var4.writeByte(10);
               var4.flush();
            }
         }

         if (var1.getLockingSourceCount$okhttp() > 0 || var1.getCurrentEditor$okhttp() != null) {
            var1.setZombie$okhttp(true);
            return true;
         }
      }

      Editor var5 = var1.getCurrentEditor$okhttp();
      if (var5 != null) {
         var5.detach$okhttp();
      }

      int var2 = 0;

      for(int var3 = this.valueCount; var2 < var3; ++var2) {
         this.fileSystem.delete((File)var1.getCleanFiles$okhttp().get(var2));
         this.size -= var1.getLengths$okhttp()[var2];
         var1.getLengths$okhttp()[var2] = 0L;
      }

      ++this.redundantOpCount;
      var4 = this.journalWriter;
      if (var4 != null) {
         var4.writeUtf8(REMOVE);
         var4.writeByte(32);
         var4.writeUtf8(var1.getKey$okhttp());
         var4.writeByte(10);
      }

      this.lruEntries.remove(var1.getKey$okhttp());
      if (this.journalRebuildRequired()) {
         TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, (Object)null);
      }

      return true;
   }

   public final void setClosed$okhttp(boolean var1) {
      this.closed = var1;
   }

   public final void setMaxSize(long var1) {
      synchronized(this){}

      try {
         this.maxSize = var1;
         if (this.initialized) {
            TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, (Object)null);
         }
      } finally {
         ;
      }

   }

   public final long size() throws IOException {
      synchronized(this){}

      long var1;
      try {
         this.initialize();
         var1 = this.size;
      } finally {
         ;
      }

      return var1;
   }

   public final Iterator<Snapshot> snapshots() throws IOException {
      synchronized(this){}

      Iterator var1;
      try {
         this.initialize();
         var1 = new Iterator<Snapshot>(this) {
            private final Iterator<Entry> delegate;
            private Snapshot nextSnapshot;
            private Snapshot removeSnapshot;
            final DiskLruCache this$0;

            {
               this.this$0 = var1;
               Iterator var2 = (new ArrayList(var1.getLruEntries$okhttp().values())).iterator();
               Intrinsics.checkNotNullExpressionValue(var2, "ArrayList(lruEntries.values).iterator()");
               this.delegate = var2;
            }

            public boolean hasNext() {
               if (this.nextSnapshot != null) {
                  return true;
               } else {
                  DiskLruCache var3 = this.this$0;
                  synchronized(var3){}

                  Throwable var10000;
                  label342: {
                     boolean var1;
                     boolean var10001;
                     try {
                        var1 = var3.getClosed$okhttp();
                     } catch (Throwable var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label342;
                     }

                     if (var1) {
                        return false;
                     }

                     while(true) {
                        Entry var2;
                        try {
                           if (!this.delegate.hasNext()) {
                              break;
                           }

                           var2 = (Entry)this.delegate.next();
                        } catch (Throwable var32) {
                           var10000 = var32;
                           var10001 = false;
                           break label342;
                        }

                        Snapshot var34;
                        if (var2 == null) {
                           var34 = null;
                        } else {
                           try {
                              var34 = var2.snapshot$okhttp();
                           } catch (Throwable var31) {
                              var10000 = var31;
                              var10001 = false;
                              break label342;
                           }
                        }

                        if (var34 != null) {
                           try {
                              this.nextSnapshot = var34;
                           } catch (Throwable var29) {
                              var10000 = var29;
                              var10001 = false;
                              break label342;
                           }

                           return true;
                        }
                     }

                     try {
                        Unit var36 = Unit.INSTANCE;
                     } catch (Throwable var30) {
                        var10000 = var30;
                        var10001 = false;
                        break label342;
                     }

                     return false;
                  }

                  Throwable var35 = var10000;
                  throw var35;
               }
            }

            public Snapshot next() {
               if (this.hasNext()) {
                  Snapshot var1 = this.nextSnapshot;
                  this.removeSnapshot = var1;
                  this.nextSnapshot = null;
                  Intrinsics.checkNotNull(var1);
                  return var1;
               } else {
                  throw new NoSuchElementException();
               }
            }

            public void remove() {
               Snapshot var1 = this.removeSnapshot;
               if (var1 != null) {
                  try {
                     this.this$0.remove(var1.key());
                  } catch (IOException var4) {
                  } finally {
                     this.removeSnapshot = null;
                  }

               } else {
                  throw new IllegalStateException("remove() before next()".toString());
               }
            }
         };
         var1 = (Iterator)var1;
      } finally {
         ;
      }

      return var1;
   }

   public final void trimToSize() throws IOException {
      while(true) {
         if (this.size > this.maxSize) {
            if (this.removeOldestEntry()) {
               continue;
            }

            return;
         }

         this.mostRecentTrimFailed = false;
         return;
      }
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lokhttp3/internal/cache/DiskLruCache$Companion;", "", "()V", "ANY_SEQUENCE_NUMBER", "", "CLEAN", "", "DIRTY", "JOURNAL_FILE", "JOURNAL_FILE_BACKUP", "JOURNAL_FILE_TEMP", "LEGAL_KEY_PATTERN", "Lkotlin/text/Regex;", "MAGIC", "READ", "REMOVE", "VERSION_1", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   @Metadata(
      d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\r\u0010\u0011\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u00060\u0003R\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"},
      d2 = {"Lokhttp3/internal/cache/DiskLruCache$Editor;", "", "entry", "Lokhttp3/internal/cache/DiskLruCache$Entry;", "Lokhttp3/internal/cache/DiskLruCache;", "(Lokhttp3/internal/cache/DiskLruCache;Lokhttp3/internal/cache/DiskLruCache$Entry;)V", "done", "", "getEntry$okhttp", "()Lokhttp3/internal/cache/DiskLruCache$Entry;", "written", "", "getWritten$okhttp", "()[Z", "abort", "", "commit", "detach", "detach$okhttp", "newSink", "Lokio/Sink;", "index", "", "newSource", "Lokio/Source;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class Editor {
      private boolean done;
      private final Entry entry;
      final DiskLruCache this$0;
      private final boolean[] written;

      public Editor(DiskLruCache var1, Entry var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "entry");
         this.this$0 = var1;
         super();
         this.entry = var2;
         boolean[] var3;
         if (var2.getReadable$okhttp()) {
            var3 = null;
         } else {
            var3 = new boolean[var1.getValueCount$okhttp()];
         }

         this.written = var3;
      }

      public final void abort() throws IOException {
         DiskLruCache var1 = this.this$0;
         synchronized(var1){}

         try {
            if (!(this.done ^ true)) {
               IllegalStateException var5 = new IllegalStateException("Check failed.".toString());
               throw var5;
            }

            if (Intrinsics.areEqual(this.getEntry$okhttp().getCurrentEditor$okhttp(), this)) {
               var1.completeEdit$okhttp(this, false);
            }

            this.done = true;
            Unit var2 = Unit.INSTANCE;
         } finally {
            ;
         }

      }

      public final void commit() throws IOException {
         DiskLruCache var1 = this.this$0;
         synchronized(var1){}

         try {
            if (!(this.done ^ true)) {
               IllegalStateException var5 = new IllegalStateException("Check failed.".toString());
               throw var5;
            }

            if (Intrinsics.areEqual(this.getEntry$okhttp().getCurrentEditor$okhttp(), this)) {
               var1.completeEdit$okhttp(this, true);
            }

            this.done = true;
            Unit var2 = Unit.INSTANCE;
         } finally {
            ;
         }

      }

      public final void detach$okhttp() {
         if (Intrinsics.areEqual(this.entry.getCurrentEditor$okhttp(), this)) {
            if (this.this$0.civilizedFileSystem) {
               this.this$0.completeEdit$okhttp(this, false);
            } else {
               this.entry.setZombie$okhttp(true);
            }
         }

      }

      public final Entry getEntry$okhttp() {
         return this.entry;
      }

      public final boolean[] getWritten$okhttp() {
         return this.written;
      }

      public final Sink newSink(int param1) {
         // $FF: Couldn't be decompiled
      }

      public final Source newSource(int param1) {
         // $FF: Couldn't be decompiled
      }
   }

   @Metadata(
      d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000301H\u0002J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001aH\u0002J\u001b\u00105\u001a\u0002062\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000301H\u0000¢\u0006\u0002\b7J\u0013\u00108\u001a\b\u0018\u000109R\u00020\fH\u0000¢\u0006\u0002\b:J\u0015\u0010;\u001a\u0002062\u0006\u0010<\u001a\u00020=H\u0000¢\u0006\u0002\b>R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0018\u00010\u000bR\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020 X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$¨\u0006?"},
      d2 = {"Lokhttp3/internal/cache/DiskLruCache$Entry;", "", "key", "", "(Lokhttp3/internal/cache/DiskLruCache;Ljava/lang/String;)V", "cleanFiles", "", "Ljava/io/File;", "getCleanFiles$okhttp", "()Ljava/util/List;", "currentEditor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "getCurrentEditor$okhttp", "()Lokhttp3/internal/cache/DiskLruCache$Editor;", "setCurrentEditor$okhttp", "(Lokhttp3/internal/cache/DiskLruCache$Editor;)V", "dirtyFiles", "getDirtyFiles$okhttp", "getKey$okhttp", "()Ljava/lang/String;", "lengths", "", "getLengths$okhttp", "()[J", "lockingSourceCount", "", "getLockingSourceCount$okhttp", "()I", "setLockingSourceCount$okhttp", "(I)V", "readable", "", "getReadable$okhttp", "()Z", "setReadable$okhttp", "(Z)V", "sequenceNumber", "", "getSequenceNumber$okhttp", "()J", "setSequenceNumber$okhttp", "(J)V", "zombie", "getZombie$okhttp", "setZombie$okhttp", "invalidLengths", "", "strings", "", "newSource", "Lokio/Source;", "index", "setLengths", "", "setLengths$okhttp", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "snapshot$okhttp", "writeLengths", "writer", "Lokio/BufferedSink;", "writeLengths$okhttp", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class Entry {
      private final List<File> cleanFiles;
      private Editor currentEditor;
      private final List<File> dirtyFiles;
      private final String key;
      private final long[] lengths;
      private int lockingSourceCount;
      private boolean readable;
      private long sequenceNumber;
      final DiskLruCache this$0;
      private boolean zombie;

      public Entry(DiskLruCache var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "key");
         this.this$0 = var1;
         super();
         this.key = var2;
         this.lengths = new long[var1.getValueCount$okhttp()];
         this.cleanFiles = (List)(new ArrayList());
         this.dirtyFiles = (List)(new ArrayList());
         StringBuilder var6 = new StringBuilder(var2);
         var6.append('.');
         int var5 = var6.length();
         int var4 = var1.getValueCount$okhttp();

         for(int var3 = 0; var3 < var4; ++var3) {
            var6.append(var3);
            ((Collection)this.cleanFiles).add(new File(this.this$0.getDirectory(), var6.toString()));
            var6.append(".tmp");
            ((Collection)this.dirtyFiles).add(new File(this.this$0.getDirectory(), var6.toString()));
            var6.setLength(var5);
         }

      }

      private final Void invalidLengths(List<String> var1) throws IOException {
         throw new IOException(Intrinsics.stringPlus("unexpected journal line: ", var1));
      }

      private final Source newSource(int var1) {
         Source var2 = this.this$0.getFileSystem$okhttp().source((File)this.cleanFiles.get(var1));
         if (this.this$0.civilizedFileSystem) {
            return var2;
         } else {
            ++this.lockingSourceCount;
            return (Source)(new ForwardingSource(var2, this.this$0, this) {
               final Source $fileSource;
               private boolean closed;
               final DiskLruCache this$0;
               final Entry this$1;

               {
                  this.$fileSource = var1;
                  this.this$0 = var2;
                  this.this$1 = var3;
               }

               public void close() {
                  super.close();
                  if (!this.closed) {
                     this.closed = true;
                     DiskLruCache var1 = this.this$0;
                     Entry var2 = this.this$1;
                     synchronized(var1){}

                     try {
                        var2.setLockingSourceCount$okhttp(var2.getLockingSourceCount$okhttp() - 1);
                        if (var2.getLockingSourceCount$okhttp() == 0 && var2.getZombie$okhttp()) {
                           var1.removeEntry$okhttp(var2);
                        }

                        Unit var5 = Unit.INSTANCE;
                     } finally {
                        ;
                     }
                  }

               }
            });
         }
      }

      public final List<File> getCleanFiles$okhttp() {
         return this.cleanFiles;
      }

      public final Editor getCurrentEditor$okhttp() {
         return this.currentEditor;
      }

      public final List<File> getDirtyFiles$okhttp() {
         return this.dirtyFiles;
      }

      public final String getKey$okhttp() {
         return this.key;
      }

      public final long[] getLengths$okhttp() {
         return this.lengths;
      }

      public final int getLockingSourceCount$okhttp() {
         return this.lockingSourceCount;
      }

      public final boolean getReadable$okhttp() {
         return this.readable;
      }

      public final long getSequenceNumber$okhttp() {
         return this.sequenceNumber;
      }

      public final boolean getZombie$okhttp() {
         return this.zombie;
      }

      public final void setCurrentEditor$okhttp(Editor var1) {
         this.currentEditor = var1;
      }

      public final void setLengths$okhttp(List<String> var1) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "strings");
         if (var1.size() == this.this$0.getValueCount$okhttp()) {
            int var2 = 0;

            label27: {
               boolean var10001;
               int var3;
               try {
                  var3 = var1.size();
               } catch (NumberFormatException var6) {
                  var10001 = false;
                  break label27;
               }

               while(true) {
                  if (var2 >= var3) {
                     return;
                  }

                  try {
                     this.lengths[var2] = Long.parseLong((String)var1.get(var2));
                  } catch (NumberFormatException var5) {
                     var10001 = false;
                     break;
                  }

                  ++var2;
               }
            }

            this.invalidLengths(var1);
            throw new KotlinNothingValueException();
         } else {
            this.invalidLengths(var1);
            throw new KotlinNothingValueException();
         }
      }

      public final void setLockingSourceCount$okhttp(int var1) {
         this.lockingSourceCount = var1;
      }

      public final void setReadable$okhttp(boolean var1) {
         this.readable = var1;
      }

      public final void setSequenceNumber$okhttp(long var1) {
         this.sequenceNumber = var1;
      }

      public final void setZombie$okhttp(boolean var1) {
         this.zombie = var1;
      }

      public final Snapshot snapshot$okhttp() {
         DiskLruCache var3 = this.this$0;
         if (Util.assertionsEnabled && !Thread.holdsLock(var3)) {
            StringBuilder var12 = new StringBuilder();
            var12.append("Thread ");
            var12.append(Thread.currentThread().getName());
            var12.append(" MUST hold lock on ");
            var12.append(var3);
            throw new AssertionError(var12.toString());
         } else if (!this.readable) {
            return null;
         } else if (this.this$0.civilizedFileSystem || this.currentEditor == null && !this.zombie) {
            List var9 = (List)(new ArrayList());
            long[] var4 = (long[])this.lengths.clone();
            int var1 = 0;

            label56: {
               boolean var10001;
               int var2;
               try {
                  var2 = this.this$0.getValueCount$okhttp();
               } catch (FileNotFoundException var8) {
                  var10001 = false;
                  break label56;
               }

               while(true) {
                  if (var1 >= var2) {
                     try {
                        Snapshot var11 = this.this$0.new Snapshot(this.this$0, this.key, this.sequenceNumber, var9, var4);
                        return var11;
                     } catch (FileNotFoundException var6) {
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     ((Collection)var9).add(this.newSource(var1));
                  } catch (FileNotFoundException var7) {
                     var10001 = false;
                     break;
                  }

                  ++var1;
               }
            }

            Iterator var10 = var9.iterator();

            while(var10.hasNext()) {
               Util.closeQuietly((Closeable)((Source)var10.next()));
            }

            try {
               this.this$0.removeEntry$okhttp(this);
            } catch (IOException var5) {
            }

            return null;
         } else {
            return null;
         }
      }

      public final void writeLengths$okhttp(BufferedSink var1) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "writer");
         long[] var6 = this.lengths;
         int var3 = var6.length;
         int var2 = 0;

         while(var2 < var3) {
            long var4 = var6[var2];
            ++var2;
            var1.writeByte(32).writeDecimalLong(var4);
         }

      }
   }

   @Metadata(
      d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\f\u0010\u000e\u001a\b\u0018\u00010\u000fR\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"},
      d2 = {"Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Ljava/io/Closeable;", "key", "", "sequenceNumber", "", "sources", "", "Lokio/Source;", "lengths", "", "(Lokhttp3/internal/cache/DiskLruCache;Ljava/lang/String;JLjava/util/List;[J)V", "close", "", "edit", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "getLength", "index", "", "getSource", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class Snapshot implements Closeable {
      private final String key;
      private final long[] lengths;
      private final long sequenceNumber;
      private final List<Source> sources;
      final DiskLruCache this$0;

      public Snapshot(DiskLruCache var1, String var2, long var3, List var5, long[] var6) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "key");
         Intrinsics.checkNotNullParameter(var5, "sources");
         Intrinsics.checkNotNullParameter(var6, "lengths");
         this.this$0 = var1;
         super();
         this.key = var2;
         this.sequenceNumber = var3;
         this.sources = var5;
         this.lengths = var6;
      }

      public void close() {
         Iterator var1 = this.sources.iterator();

         while(var1.hasNext()) {
            Util.closeQuietly((Closeable)((Source)var1.next()));
         }

      }

      public final Editor edit() throws IOException {
         return this.this$0.edit(this.key, this.sequenceNumber);
      }

      public final long getLength(int var1) {
         return this.lengths[var1];
      }

      public final Source getSource(int var1) {
         return (Source)this.sources.get(var1);
      }

      public final String key() {
         return this.key;
      }
   }
}
