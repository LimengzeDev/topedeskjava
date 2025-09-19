package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\u0006\u0010\u001d\u001a\u00020\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"},
   d2 = {"Lcom/squareup/kotlinpoet/LineWrapper;", "Ljava/io/Closeable;", "out", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "indent", "", "columnLimit", "", "(Ljava/lang/Appendable;Ljava/lang/String;I)V", "closed", "", "hasPendingSegments", "getHasPendingSegments", "()Z", "indentLevel", "linePrefix", "segments", "", "append", "", "s", "appendNonWrapping", "close", "emitCurrentLine", "emitSegmentRange", "startIndex", "endIndex", "foldUnsafeBreaks", "newline", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LineWrapper implements Closeable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final char[] SPECIAL_CHARACTERS;
   private static final Regex UNSAFE_LINE_START = new Regex("\\s*[-+].*");
   private boolean closed;
   private final int columnLimit;
   private final String indent;
   private int indentLevel;
   private String linePrefix;
   private final Appendable out;
   private final List<String> segments;

   static {
      char[] var0 = " \n·".toCharArray();
      Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String).toCharArray()");
      SPECIAL_CHARACTERS = var0;
   }

   public LineWrapper(Appendable var1, String var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "out");
      Intrinsics.checkNotNullParameter(var2, "indent");
      super();
      this.out = var1;
      this.indent = var2;
      this.columnLimit = var3;
      this.segments = CollectionsKt.mutableListOf(new String[]{""});
      this.indentLevel = -1;
      this.linePrefix = "";
   }

   // $FF: synthetic method
   public static void append$default(LineWrapper var0, String var1, int var2, String var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = -1;
      }

      if ((var4 & 4) != 0) {
         var3 = "";
      }

      var0.append(var1, var2, var3);
   }

   private final void emitCurrentLine() {
      this.foldUnsafeBreaks();
      List var7 = this.segments;
      int var3 = 0;
      int var2 = ((String)var7.get(0)).length();
      int var6 = this.segments.size();

      int var4;
      for(int var1 = 1; var1 < var6; var3 = var4) {
         String var8 = (String)this.segments.get(var1);
         int var5 = var2 + 1 + var8.length();
         var2 = var5;
         var4 = var3;
         if (var5 > this.columnLimit) {
            this.emitSegmentRange(var3, var1);
            var2 = var8.length() + this.indent.length() * this.indentLevel;
            var4 = var1;
         }

         ++var1;
      }

      this.emitSegmentRange(var3, this.segments.size());
      this.segments.clear();
      ((Collection)this.segments).add("");
   }

   private final void emitSegmentRange(int var1, int var2) {
      if (var1 > 0) {
         this.out.append((CharSequence)"\n");
         int var3 = 0;

         for(int var4 = this.indentLevel; var3 < var4; ++var3) {
            this.out.append((CharSequence)this.indent);
         }

         this.out.append((CharSequence)this.linePrefix);
      }

      this.out.append((CharSequence)this.segments.get(var1));

      while(true) {
         ++var1;
         if (var1 >= var2) {
            return;
         }

         this.out.append((CharSequence)" ");
         this.out.append((CharSequence)this.segments.get(var1));
      }
   }

   private final void foldUnsafeBreaks() {
      int var1 = 1;

      while(var1 < this.segments.size()) {
         String var3 = (String)this.segments.get(var1);
         if (UNSAFE_LINE_START.matches((CharSequence)var3)) {
            List var5 = this.segments;
            int var2 = var1 - 1;
            StringBuilder var4 = new StringBuilder();
            var4.append((String)this.segments.get(var2));
            var4.append(' ');
            var4.append((String)this.segments.get(var1));
            var5.set(var2, var4.toString());
            this.segments.remove(var1);
            if (var1 > 1) {
               --var1;
            }
         } else {
            ++var1;
         }
      }

   }

   public final void append(String var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "s");
      Intrinsics.checkNotNullParameter(var3, "linePrefix");
      if (!(this.closed ^ true)) {
         throw new IllegalStateException("closed".toString());
      } else {
         int var4 = 0;

         while(true) {
            while(true) {
               if (var4 >= var1.length()) {
                  return;
               }

               int var5 = var1.charAt(var4);
               if (var5 == 32) {
                  this.indentLevel = var2;
                  this.linePrefix = var3;
                  ((Collection)this.segments).add("");
                  break;
               }

               if (var5 == 10) {
                  this.newline();
                  break;
               }

               List var8;
               if (var5 == 183) {
                  var8 = this.segments;
                  var5 = var8.size() - 1;
                  StringBuilder var10 = new StringBuilder();
                  var10.append((String)var8.get(var5));
                  var10.append(' ');
                  var8.set(var5, var10.toString());
                  break;
               }

               int var6 = StringsKt.indexOfAny$default((CharSequence)var1, SPECIAL_CHARACTERS, var4, false, 4, (Object)null);
               var5 = var6;
               if (var6 == -1) {
                  var5 = var1.length();
               }

               var8 = this.segments;
               var6 = var8.size() - 1;
               StringBuilder var9 = new StringBuilder();
               var9.append((String)var8.get(var6));
               String var7 = var1.substring(var4, var5);
               Intrinsics.checkNotNullExpressionValue(var7, "this as java.lang.String…ing(startIndex, endIndex)");
               var9.append(var7);
               var8.set(var6, var9.toString());
               var4 = var5;
            }

            ++var4;
         }
      }
   }

   public final void appendNonWrapping(String var1) {
      Intrinsics.checkNotNullParameter(var1, "s");
      if (this.closed ^ true) {
         if (StringsKt.contains$default((CharSequence)var1, (CharSequence)"\n", false, 2, (Object)null) ^ true) {
            List var4 = this.segments;
            int var2 = var4.size() - 1;
            StringBuilder var3 = new StringBuilder();
            var3.append((String)var4.get(var2));
            var3.append(var1);
            var4.set(var2, var3.toString());
         } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
         }
      } else {
         throw new IllegalStateException("closed".toString());
      }
   }

   public void close() {
      this.emitCurrentLine();
      this.closed = true;
   }

   public final boolean getHasPendingSegments() {
      int var1 = this.segments.size();
      boolean var2 = false;
      if (var1 == 1) {
         boolean var3;
         if (((CharSequence)this.segments.get(0)).length() > 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            return var2;
         }
      }

      var2 = true;
      return var2;
   }

   public final void newline() {
      if (this.closed ^ true) {
         this.emitCurrentLine();
         this.out.append((CharSequence)"\n");
         this.indentLevel = -1;
      } else {
         throw new IllegalStateException("closed".toString());
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"},
      d2 = {"Lcom/squareup/kotlinpoet/LineWrapper$Companion;", "", "()V", "SPECIAL_CHARACTERS", "", "UNSAFE_LINE_START", "Lkotlin/text/Regex;", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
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
}
