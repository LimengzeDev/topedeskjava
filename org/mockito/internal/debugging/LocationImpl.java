package org.mockito.internal.debugging;

import java.io.Serializable;
import java.lang.StackWalker.Option;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.exceptions.stacktrace.StackTraceCleaner;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.exceptions.stacktrace.DefaultStackTraceCleaner;
import org.mockito.invocation.Location;

class LocationImpl implements Location, Serializable {
   private static final int BUFFER_SIZE = 16;
   private static final StackTraceCleaner CLEANER;
   private static final int FRAMES_TO_SKIP;
   private static final String PREFIX = "-> at ";
   private static final StackWalker STACK_WALKER = stackWalker();
   private static final String UNEXPECTED_ERROR_SUFFIX = "\nThis is unexpected and is likely due to a change in either Java's StackWalker or Reflection APIs.\nIt's worth trying to upgrade to a newer version of Mockito, or otherwise to file a bug report.";
   private static final Predicate<StackTraceCleaner.StackFrameMetadata> cleanerIsIn;
   private static final long serialVersionUID = 2954388321980069195L;
   private static final Function<StackWalker.StackFrame, StackTraceCleaner.StackFrameMetadata> toStackFrameMetadata;
   private final StackTraceCleaner.StackFrameMetadata sfm;
   private volatile String stackTraceLine;

   static {
      StackTraceCleaner var0 = Plugins.getStackTraceCleanerProvider().getStackTraceCleaner(new DefaultStackTraceCleaner());
      CLEANER = var0;
      toStackFrameMetadata = LocationImpl$$ExternalSyntheticLambda1.INSTANCE;
      Objects.requireNonNull(var0);
      cleanerIsIn = new LocationImpl$$ExternalSyntheticLambda4(var0);
      FRAMES_TO_SKIP = framesToSkip();
   }

   LocationImpl(boolean var1) {
      this.sfm = getStackFrame(var1);
   }

   private static int framesToSkip() {
      return (Integer)stackWalk(LocationImpl$$ExternalSyntheticLambda2.INSTANCE);
   }

   private static StackTraceCleaner.StackFrameMetadata getStackFrame(boolean var0) {
      return (StackTraceCleaner.StackFrameMetadata)stackWalk(new LocationImpl$$ExternalSyntheticLambda0(var0));
   }

   // $FF: synthetic method
   static Integer lambda$framesToSkip$3(Stream var0) {
      return ((List)var0.map(toStackFrameMetadata).map(LocationImpl$$ExternalSyntheticLambda3.INSTANCE).collect(Collectors.toList())).indexOf(LocationImpl.class.getName());
   }

   // $FF: synthetic method
   static MockitoException lambda$getStackFrame$1() {
      return new MockitoException(noStackTraceFailureMessage());
   }

   // $FF: synthetic method
   static StackTraceCleaner.StackFrameMetadata lambda$getStackFrame$2(boolean var0, Stream var1) {
      var1 = var1.map(toStackFrameMetadata).skip((long)FRAMES_TO_SKIP).filter(cleanerIsIn);
      long var2;
      if (var0) {
         var2 = 1L;
      } else {
         var2 = 0L;
      }

      return (StackTraceCleaner.StackFrameMetadata)var1.skip(var2).findFirst().orElseThrow(LocationImpl$$ExternalSyntheticLambda5.INSTANCE);
   }

   // $FF: synthetic method
   static StackTraceCleaner.StackFrameMetadata lambda$static$0(StackWalker.StackFrame var0) {
      return new MetadataShim(var0, (LocationImpl$MetadataShim-IA)null);
   }

   private static String noStackTraceFailureMessage() {
      return usingDefaultStackTraceCleaner() ? "Mockito could not find the first non-Mockito stack frame.\nThis is unexpected and is likely due to a change in either Java's StackWalker or Reflection APIs.\nIt's worth trying to upgrade to a newer version of Mockito, or otherwise to file a bug report." : String.format("Mockito could not find the first non-Mockito stack frame. A custom stack frame cleaner \n(type %s) is in use and this has mostly likely filtered out all the relevant stack frames.", CLEANER.getClass().getName());
   }

   private String stackTraceLine() {
      if (this.stackTraceLine == null) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (this.stackTraceLine == null) {
                  String var1 = this.sfm.toString();
                  StringBuilder var2 = new StringBuilder();
                  var2.append("-> at ");
                  var2.append(var1);
                  this.stackTraceLine = var2.toString();
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return this.stackTraceLine;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      } else {
         return this.stackTraceLine;
      }
   }

   private static <T> T stackWalk(Function<Stream<StackWalker.StackFrame>, T> var0) {
      return STACK_WALKER.walk(var0);
   }

   private static StackWalker stackWalker() {
      return StackWalker.getInstance(Collections.singleton(Option.SHOW_REFLECT_FRAMES), 16);
   }

   private static boolean usingDefaultStackTraceCleaner() {
      return CLEANER instanceof DefaultStackTraceCleaner;
   }

   public String getSourceFile() {
      return this.sfm.getFileName();
   }

   public String toString() {
      return this.stackTraceLine();
   }

   private static final class MetadataShim implements StackTraceCleaner.StackFrameMetadata, Serializable {
      private static final long serialVersionUID = 8491903719411428648L;
      private final StackWalker.StackFrame stackFrame;

      private MetadataShim(StackWalker.StackFrame var1) {
         this.stackFrame = var1;
      }

      // $FF: synthetic method
      MetadataShim(StackWalker.StackFrame var1, LocationImpl$MetadataShim-IA var2) {
         this(var1);
      }

      private Object writeReplace() {
         return new SerializableShim(this.stackFrame.toStackTraceElement(), (LocationImpl$SerializableShim-IA)null);
      }

      public String getClassName() {
         return this.stackFrame.getClassName();
      }

      public String getFileName() {
         return this.stackFrame.getFileName();
      }

      public int getLineNumber() {
         return this.stackFrame.getLineNumber();
      }

      public String getMethodName() {
         return this.stackFrame.getMethodName();
      }

      public String toString() {
         return this.stackFrame.toString();
      }
   }

   private static final class SerializableShim implements StackTraceCleaner.StackFrameMetadata, Serializable {
      private static final long serialVersionUID = 7908320459080898690L;
      private final StackTraceElement ste;

      private SerializableShim(StackTraceElement var1) {
         this.ste = var1;
      }

      // $FF: synthetic method
      SerializableShim(StackTraceElement var1, LocationImpl$SerializableShim-IA var2) {
         this(var1);
      }

      public String getClassName() {
         return this.ste.getClassName();
      }

      public String getFileName() {
         return this.ste.getFileName();
      }

      public int getLineNumber() {
         return this.ste.getLineNumber();
      }

      public String getMethodName() {
         return this.ste.getMethodName();
      }
   }
}
