package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.BufferedSink;
import okio.BufferedSource;

public abstract class JsonReader implements Closeable {
   private static final String[] REPLACEMENT_CHARS = new String[128];
   boolean failOnUnknown;
   boolean lenient;
   int[] pathIndices = new int[32];
   String[] pathNames = new String[32];
   int[] scopes = new int[32];
   int stackSize;

   static {
      for(int var0 = 0; var0 <= 31; ++var0) {
         REPLACEMENT_CHARS[var0] = String.format("\\u%04x", var0);
      }

      String[] var1 = REPLACEMENT_CHARS;
      var1[34] = "\\\"";
      var1[92] = "\\\\";
      var1[9] = "\\t";
      var1[8] = "\\b";
      var1[10] = "\\n";
      var1[13] = "\\r";
      var1[12] = "\\f";
   }

   JsonReader() {
   }

   // $FF: synthetic method
   static void access$000(BufferedSink var0, String var1) throws IOException {
      string(var0, var1);
   }

   public static JsonReader of(BufferedSource var0) {
      return new JsonUtf8Reader(var0);
   }

   private static void string(BufferedSink var0, String var1) throws IOException {
      String[] var9 = REPLACEMENT_CHARS;
      var0.writeByte(34);
      int var5 = var1.length();
      int var3 = 0;

      int var2;
      int var4;
      for(var4 = 0; var3 < var5; var4 = var2) {
         label37: {
            char var6 = var1.charAt(var3);
            String var7;
            if (var6 < 128) {
               String var8 = var9[var6];
               var7 = var8;
               if (var8 == null) {
                  var2 = var4;
                  break label37;
               }
            } else if (var6 == 8232) {
               var7 = "\\u2028";
            } else {
               var2 = var4;
               if (var6 != 8233) {
                  break label37;
               }

               var7 = "\\u2029";
            }

            if (var4 < var3) {
               var0.writeUtf8(var1, var4, var3);
            }

            var0.writeUtf8(var7);
            var2 = var3 + 1;
         }

         ++var3;
      }

      if (var4 < var5) {
         var0.writeUtf8(var1, var4, var5);
      }

      var0.writeByte(34);
   }

   public abstract void beginArray() throws IOException;

   public abstract void beginObject() throws IOException;

   public abstract void endArray() throws IOException;

   public abstract void endObject() throws IOException;

   public final String getPath() {
      return JsonScope.getPath(this.stackSize, this.scopes, this.pathNames, this.pathIndices);
   }

   public abstract boolean hasNext() throws IOException;

   public abstract boolean nextBoolean() throws IOException;

   public abstract double nextDouble() throws IOException;

   public abstract int nextInt() throws IOException;

   public abstract String nextName() throws IOException;

   public abstract String nextString() throws IOException;

   public abstract Token peek() throws IOException;

   final void pushScope(int var1) {
      int var2 = this.stackSize;
      int[] var3 = this.scopes;
      if (var2 == var3.length) {
         if (var2 == 256) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Nesting too deep at ");
            var5.append(this.getPath());
            throw new JsonDataException(var5.toString());
         }

         this.scopes = Arrays.copyOf(var3, var3.length * 2);
         String[] var4 = this.pathNames;
         this.pathNames = (String[])Arrays.copyOf(var4, var4.length * 2);
         var3 = this.pathIndices;
         this.pathIndices = Arrays.copyOf(var3, var3.length * 2);
      }

      var3 = this.scopes;
      var2 = this.stackSize++;
      var3[var2] = var1;
   }

   public abstract int selectName(Options var1) throws IOException;

   public abstract void skipName() throws IOException;

   public abstract void skipValue() throws IOException;

   final JsonEncodingException syntaxError(String var1) throws JsonEncodingException {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append(" at path ");
      var2.append(this.getPath());
      throw new JsonEncodingException(var2.toString());
   }

   public static final class Options {
      final okio.Options doubleQuoteSuffix;
      final String[] strings;

      private Options(String[] var1, okio.Options var2) {
         this.strings = var1;
         this.doubleQuoteSuffix = var2;
      }

      public static Options of(String... param0) {
         // $FF: Couldn't be decompiled
      }
   }

   public static enum Token {
      private static final Token[] $VALUES;
      BEGIN_ARRAY,
      BEGIN_OBJECT,
      BOOLEAN,
      END_ARRAY,
      END_DOCUMENT,
      END_OBJECT,
      NAME,
      NULL,
      NUMBER,
      STRING;

      static {
         Token var3 = new Token("BEGIN_ARRAY", 0);
         BEGIN_ARRAY = var3;
         Token var4 = new Token("END_ARRAY", 1);
         END_ARRAY = var4;
         Token var2 = new Token("BEGIN_OBJECT", 2);
         BEGIN_OBJECT = var2;
         Token var0 = new Token("END_OBJECT", 3);
         END_OBJECT = var0;
         Token var5 = new Token("NAME", 4);
         NAME = var5;
         Token var8 = new Token("STRING", 5);
         STRING = var8;
         Token var9 = new Token("NUMBER", 6);
         NUMBER = var9;
         Token var1 = new Token("BOOLEAN", 7);
         BOOLEAN = var1;
         Token var6 = new Token("NULL", 8);
         NULL = var6;
         Token var7 = new Token("END_DOCUMENT", 9);
         END_DOCUMENT = var7;
         $VALUES = new Token[]{var3, var4, var2, var0, var5, var8, var9, var1, var6, var7};
      }
   }
}
