package io.netty.util;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class ResourceLeakDetector<T> {
   private static final Level DEFAULT_LEVEL;
   static final int DEFAULT_SAMPLING_INTERVAL = 128;
   private static final int DEFAULT_TARGET_RECORDS = 4;
   private static final String PROP_LEVEL = "io.netty.leakDetection.level";
   private static final String PROP_LEVEL_OLD = "io.netty.leakDetectionLevel";
   private static final String PROP_TARGET_RECORDS = "io.netty.leakDetection.targetRecords";
   private static final int TARGET_RECORDS;
   private static final AtomicReference<String[]> excludedMethods;
   private static Level level;
   private static final InternalLogger logger;
   private final ConcurrentMap<DefaultResourceLeak<?>, LeakEntry> allLeaks;
   private final ReferenceQueue<Object> refQueue;
   private final ConcurrentMap<String, Boolean> reportedLeaks;
   private final String resourceType;
   private final int samplingInterval;

   static {
      Level var2 = ResourceLeakDetector.Level.SIMPLE;
      DEFAULT_LEVEL = var2;
      InternalLogger var3 = InternalLoggerFactory.getInstance(ResourceLeakDetector.class);
      logger = var3;
      String var4 = SystemPropertyUtil.get("io.netty.noResourceLeakDetection");
      boolean var1 = false;
      if (var4 != null) {
         var1 = SystemPropertyUtil.getBoolean("io.netty.noResourceLeakDetection", false);
         var3.debug("-Dio.netty.noResourceLeakDetection: {}", (Object)var1);
         var3.warn("-Dio.netty.noResourceLeakDetection is deprecated. Use '-D{}={}' instead.", "io.netty.leakDetection.level", var2.name().toLowerCase());
      }

      if (var1) {
         var2 = ResourceLeakDetector.Level.DISABLED;
      }

      var2 = ResourceLeakDetector.Level.parseLevel(SystemPropertyUtil.get("io.netty.leakDetection.level", SystemPropertyUtil.get("io.netty.leakDetectionLevel", var2.name())));
      int var0 = SystemPropertyUtil.getInt("io.netty.leakDetection.targetRecords", 4);
      TARGET_RECORDS = var0;
      level = var2;
      if (var3.isDebugEnabled()) {
         var3.debug("-D{}: {}", "io.netty.leakDetection.level", var2.name().toLowerCase());
         var3.debug("-D{}: {}", "io.netty.leakDetection.targetRecords", var0);
      }

      excludedMethods = new AtomicReference(EmptyArrays.EMPTY_STRINGS);
   }

   @Deprecated
   public ResourceLeakDetector(Class<?> var1) {
      this(StringUtil.simpleClassName(var1));
   }

   public ResourceLeakDetector(Class<?> var1, int var2) {
      this(StringUtil.simpleClassName(var1), var2, Long.MAX_VALUE);
   }

   @Deprecated
   public ResourceLeakDetector(Class<?> var1, int var2, long var3) {
      this(var1, var2);
   }

   @Deprecated
   public ResourceLeakDetector(String var1) {
      this((String)var1, 128, Long.MAX_VALUE);
   }

   @Deprecated
   public ResourceLeakDetector(String var1, int var2, long var3) {
      this.allLeaks = PlatformDependent.newConcurrentHashMap();
      this.refQueue = new ReferenceQueue();
      this.reportedLeaks = PlatformDependent.newConcurrentHashMap();
      Objects.requireNonNull(var1, "resourceType");
      this.resourceType = var1;
      this.samplingInterval = var2;
   }

   public static void addExclusions(Class var0, String... var1) {
      HashSet var5 = new HashSet(Arrays.asList(var1));
      Method[] var6 = var0.getDeclaredMethods();
      int var3 = var6.length;

      int var2;
      for(var2 = 0; var2 < var3 && (!var5.remove(var6[var2].getName()) || !var5.isEmpty()); ++var2) {
      }

      if (!var5.isEmpty()) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Can't find '");
         var7.append(var5);
         var7.append("' in ");
         var7.append(var0.getName());
         throw new IllegalArgumentException(var7.toString());
      } else {
         String[] var8;
         String[] var9;
         do {
            var9 = (String[])excludedMethods.get();
            var8 = (String[])Arrays.copyOf(var9, var9.length + var1.length * 2);

            for(var2 = 0; var2 < var1.length; ++var2) {
               var3 = var9.length;
               int var4 = var2 * 2;
               var8[var3 + var4] = var0.getName();
               var8[var9.length + var4 + 1] = var1[var2];
            }
         } while(!excludedMethods.compareAndSet(var9, var8));

      }
   }

   private void clearRefQueue() {
      while(true) {
         DefaultResourceLeak var1 = (DefaultResourceLeak)this.refQueue.poll();
         if (var1 == null) {
            return;
         }

         var1.dispose();
      }
   }

   public static Level getLevel() {
      return level;
   }

   public static boolean isEnabled() {
      boolean var0;
      if (getLevel().ordinal() > ResourceLeakDetector.Level.DISABLED.ordinal()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private void reportLeak() {
      if (!logger.isErrorEnabled()) {
         this.clearRefQueue();
      } else {
         while(true) {
            DefaultResourceLeak var1 = (DefaultResourceLeak)this.refQueue.poll();
            if (var1 == null) {
               return;
            }

            if (var1.dispose()) {
               String var2 = var1.toString();
               if (this.reportedLeaks.putIfAbsent(var2, Boolean.TRUE) == null) {
                  if (var2.isEmpty()) {
                     this.reportUntracedLeak(this.resourceType);
                  } else {
                     this.reportTracedLeak(this.resourceType, var2);
                  }
               }
            }
         }
      }
   }

   @Deprecated
   public static void setEnabled(boolean var0) {
      Level var1;
      if (var0) {
         var1 = ResourceLeakDetector.Level.SIMPLE;
      } else {
         var1 = ResourceLeakDetector.Level.DISABLED;
      }

      setLevel(var1);
   }

   public static void setLevel(Level var0) {
      Objects.requireNonNull(var0, "level");
      level = var0;
   }

   private DefaultResourceLeak track0(T var1) {
      Level var2 = level;
      if (var2 == ResourceLeakDetector.Level.DISABLED) {
         return null;
      } else if (var2.ordinal() < ResourceLeakDetector.Level.PARANOID.ordinal()) {
         if (PlatformDependent.threadLocalRandom().nextInt(this.samplingInterval) == 0) {
            this.reportLeak();
            return new DefaultResourceLeak(var1, this.refQueue, this.allLeaks);
         } else {
            return null;
         }
      } else {
         this.reportLeak();
         return new DefaultResourceLeak(var1, this.refQueue, this.allLeaks);
      }
   }

   @Deprecated
   public final ResourceLeak open(T var1) {
      return this.track0(var1);
   }

   @Deprecated
   protected void reportInstancesLeak(String var1) {
   }

   protected void reportTracedLeak(String var1, String var2) {
      logger.error("LEAK: {}.release() was not called before it's garbage-collected. See http://netty.io/wiki/reference-counted-objects.html for more information.{}", var1, var2);
   }

   protected void reportUntracedLeak(String var1) {
      logger.error("LEAK: {}.release() was not called before it's garbage-collected. Enable advanced leak reporting to find out where the leak occurred. To enable advanced leak reporting, specify the JVM option '-D{}={}' or call {}.setLevel() See http://netty.io/wiki/reference-counted-objects.html for more information.", var1, "io.netty.leakDetection.level", ResourceLeakDetector.Level.ADVANCED.name().toLowerCase(), StringUtil.simpleClassName((Object)this));
   }

   public final ResourceLeakTracker<T> track(T var1) {
      return this.track0(var1);
   }

   private static final class DefaultResourceLeak<T> extends WeakReference<Object> implements ResourceLeakTracker<T>, ResourceLeak {
      static final boolean $assertionsDisabled = false;
      private static final AtomicIntegerFieldUpdater<DefaultResourceLeak<?>> droppedRecordsUpdater;
      private static final AtomicReferenceFieldUpdater<DefaultResourceLeak<?>, Record> headUpdater;
      private final ConcurrentMap<DefaultResourceLeak<?>, LeakEntry> allLeaks;
      private volatile int droppedRecords;
      private volatile Record head;
      private final int trackedHash;

      static {
         Class var0 = DefaultResourceLeak.class;
         headUpdater = AtomicReferenceFieldUpdater.newUpdater(var0, Record.class, "head");
         droppedRecordsUpdater = AtomicIntegerFieldUpdater.newUpdater(var0, "droppedRecords");
      }

      DefaultResourceLeak(Object var1, ReferenceQueue<Object> var2, ConcurrentMap<DefaultResourceLeak<?>, LeakEntry> var3) {
         super(var1, var2);
         this.trackedHash = System.identityHashCode(var1);
         var3.put(this, ResourceLeakDetector.LeakEntry.INSTANCE);
         headUpdater.set(this, new Record(ResourceLeakDetector.Record.BOTTOM));
         this.allLeaks = var3;
      }

      private void record0(Object var1) {
         if (ResourceLeakDetector.TARGET_RECORDS > 0) {
            while(true) {
               AtomicReferenceFieldUpdater var8 = headUpdater;
               Record var7 = (Record)var8.get(this);
               if (var7 == null) {
                  return;
               }

               int var3 = var7.pos;
               boolean var2 = true;
               int var5 = var3 + 1;
               int var4 = ResourceLeakDetector.TARGET_RECORDS;
               boolean var10 = false;
               Record var6;
               if (var5 >= var4) {
                  var3 = Math.min(var5 - ResourceLeakDetector.TARGET_RECORDS, 30);
                  if (PlatformDependent.threadLocalRandom().nextInt(1 << var3) == 0) {
                     var2 = false;
                  }

                  if (var2) {
                     var6 = var7.next;
                  } else {
                     var6 = var7;
                  }
               } else {
                  var6 = var7;
                  var2 = var10;
               }

               Record var9 = new Record;
               if (var1 != null) {
                  var9.<init>(var6, var1);
               } else {
                  var9.<init>(var6);
               }

               if (ExternalSyntheticBackportWithForwarding0.m(var8, this, var7, var9)) {
                  if (var2) {
                     droppedRecordsUpdater.incrementAndGet(this);
                  }
                  break;
               }
            }
         }

      }

      public boolean close() {
         if (this.allLeaks.remove(this, ResourceLeakDetector.LeakEntry.INSTANCE)) {
            this.clear();
            headUpdater.set(this, (Object)null);
            return true;
         } else {
            return false;
         }
      }

      public boolean close(T var1) {
         boolean var2;
         if (this.close() && var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      boolean dispose() {
         this.clear();
         return this.allLeaks.remove(this, ResourceLeakDetector.LeakEntry.INSTANCE);
      }

      public void record() {
         this.record0((Object)null);
      }

      public void record(Object var1) {
         this.record0(var1);
      }

      public String toString() {
         Record var5 = (Record)headUpdater.getAndSet(this, (Object)null);
         if (var5 == null) {
            return "";
         } else {
            int var3 = droppedRecordsUpdater.get(this);
            int var2 = 0;
            int var4 = var5.pos;
            int var1 = 1;
            ++var4;
            StringBuilder var6 = new StringBuilder(var4 * 2048);
            var6.append(StringUtil.NEWLINE);
            var6.append("Recent access records: ");
            var6.append(StringUtil.NEWLINE);

            for(HashSet var7 = new HashSet(var4); var5 != ResourceLeakDetector.Record.BOTTOM; var5 = var5.next) {
               String var8 = var5.toString();
               if (var7.add(var8)) {
                  if (var5.next == ResourceLeakDetector.Record.BOTTOM) {
                     var6.append("Created at:");
                     var6.append(StringUtil.NEWLINE);
                     var6.append(var8);
                  } else {
                     var6.append('#');
                     var6.append(var1);
                     var6.append(':');
                     var6.append(StringUtil.NEWLINE);
                     var6.append(var8);
                     ++var1;
                  }
               } else {
                  ++var2;
               }
            }

            if (var2 > 0) {
               var6.append(": ");
               var6.append(var3);
               var6.append(" leak records were discarded because they were duplicates");
               var6.append(StringUtil.NEWLINE);
            }

            if (var3 > 0) {
               var6.append(": ");
               var6.append(var3);
               var6.append(" leak records were discarded because the leak record count is targeted to ");
               var6.append(ResourceLeakDetector.TARGET_RECORDS);
               var6.append(". Use system property ");
               var6.append("io.netty.leakDetection.targetRecords");
               var6.append(" to increase the limit.");
               var6.append(StringUtil.NEWLINE);
            }

            var6.setLength(var6.length() - StringUtil.NEWLINE.length());
            return var6.toString();
         }
      }
   }

   private static final class LeakEntry {
      private static final int HASH;
      static final LeakEntry INSTANCE;

      static {
         LeakEntry var0 = new LeakEntry();
         INSTANCE = var0;
         HASH = System.identityHashCode(var0);
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 == this) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public int hashCode() {
         return HASH;
      }
   }

   public static enum Level {
      private static final Level[] $VALUES;
      ADVANCED,
      DISABLED,
      PARANOID,
      SIMPLE;

      static {
         Level var1 = new Level("DISABLED", 0);
         DISABLED = var1;
         Level var3 = new Level("SIMPLE", 1);
         SIMPLE = var3;
         Level var2 = new Level("ADVANCED", 2);
         ADVANCED = var2;
         Level var0 = new Level("PARANOID", 3);
         PARANOID = var0;
         $VALUES = new Level[]{var1, var3, var2, var0};
      }

      static Level parseLevel(String var0) {
         String var3 = var0.trim();
         Level[] var5 = values();
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Level var4 = var5[var1];
            if (var3.equalsIgnoreCase(var4.name()) || var3.equals(String.valueOf(var4.ordinal()))) {
               return var4;
            }
         }

         return ResourceLeakDetector.DEFAULT_LEVEL;
      }
   }

   private static final class Record extends Throwable {
      private static final Record BOTTOM = new Record();
      private static final long serialVersionUID = 6065153674892850720L;
      private final String hintString;
      private final Record next;
      private final int pos;

      private Record() {
         this.hintString = null;
         this.next = null;
         this.pos = -1;
      }

      Record(Record var1) {
         this.hintString = null;
         this.next = var1;
         this.pos = var1.pos + 1;
      }

      Record(Record var1, Object var2) {
         String var3;
         if (var2 instanceof ResourceLeakHint) {
            var3 = ((ResourceLeakHint)var2).toHintString();
         } else {
            var3 = var2.toString();
         }

         this.hintString = var3;
         this.next = var1;
         this.pos = var1.pos + 1;
      }

      public String toString() {
         StringBuilder var6 = new StringBuilder(2048);
         if (this.hintString != null) {
            var6.append("\tHint: ");
            var6.append(this.hintString);
            var6.append(StringUtil.NEWLINE);
         }

         StackTraceElement[] var3 = this.getStackTrace();

         label30:
         for(int var1 = 3; var1 < var3.length; ++var1) {
            StackTraceElement var5 = var3[var1];
            String[] var4 = (String[])ResourceLeakDetector.excludedMethods.get();

            for(int var2 = 0; var2 < var4.length; var2 += 2) {
               if (var4[var2].equals(var5.getClassName()) && var4[var2 + 1].equals(var5.getMethodName())) {
                  continue label30;
               }
            }

            var6.append('\t');
            var6.append(var5.toString());
            var6.append(StringUtil.NEWLINE);
         }

         return var6.toString();
      }
   }
}
