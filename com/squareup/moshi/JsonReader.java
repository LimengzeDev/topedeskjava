package com.squareup.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import okio.BufferedSource;

public abstract class JsonReader implements Closeable {
   boolean failOnUnknown;
   boolean lenient;
   int[] pathIndices;
   String[] pathNames;
   int[] scopes;
   int stackSize;

   JsonReader() {
      this.scopes = new int[32];
      this.pathNames = new String[32];
      this.pathIndices = new int[32];
   }

   JsonReader(JsonReader var1) {
      this.stackSize = var1.stackSize;
      this.scopes = (int[])var1.scopes.clone();
      this.pathNames = (String[])var1.pathNames.clone();
      this.pathIndices = (int[])var1.pathIndices.clone();
      this.lenient = var1.lenient;
      this.failOnUnknown = var1.failOnUnknown;
   }

   @CheckReturnValue
   public static JsonReader of(BufferedSource var0) {
      return new JsonUtf8Reader(var0);
   }

   public abstract void beginArray() throws IOException;

   public abstract void beginObject() throws IOException;

   public abstract void endArray() throws IOException;

   public abstract void endObject() throws IOException;

   @CheckReturnValue
   public final boolean failOnUnknown() {
      return this.failOnUnknown;
   }

   @CheckReturnValue
   public final String getPath() {
      return JsonScope.getPath(this.stackSize, this.scopes, this.pathNames, this.pathIndices);
   }

   @CheckReturnValue
   public abstract boolean hasNext() throws IOException;

   @CheckReturnValue
   public final boolean isLenient() {
      return this.lenient;
   }

   public abstract boolean nextBoolean() throws IOException;

   public abstract double nextDouble() throws IOException;

   public abstract int nextInt() throws IOException;

   public abstract long nextLong() throws IOException;

   @CheckReturnValue
   public abstract String nextName() throws IOException;

   @Nullable
   public abstract <T> T nextNull() throws IOException;

   public abstract String nextString() throws IOException;

   @CheckReturnValue
   public abstract Token peek() throws IOException;

   @CheckReturnValue
   public abstract JsonReader peekJson();

   abstract void promoteNameToValue() throws IOException;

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

   @Nullable
   public final Object readJsonValue() throws IOException {
      switch (null.$SwitchMap$com$squareup$moshi$JsonReader$Token[this.peek().ordinal()]) {
         case 1:
            ArrayList var5 = new ArrayList();
            this.beginArray();

            while(this.hasNext()) {
               var5.add(this.readJsonValue());
            }

            this.endArray();
            return var5;
         case 2:
            LinkedHashTreeMap var4 = new LinkedHashTreeMap();
            this.beginObject();

            Object var1;
            String var2;
            Object var3;
            do {
               if (!this.hasNext()) {
                  this.endObject();
                  return var4;
               }

               var2 = this.nextName();
               var1 = this.readJsonValue();
               var3 = var4.put(var2, var1);
            } while(var3 == null);

            StringBuilder var7 = new StringBuilder();
            var7.append("Map key '");
            var7.append(var2);
            var7.append("' has multiple values at path ");
            var7.append(this.getPath());
            var7.append(": ");
            var7.append(var3);
            var7.append(" and ");
            var7.append(var1);
            throw new JsonDataException(var7.toString());
         case 3:
            return this.nextString();
         case 4:
            return this.nextDouble();
         case 5:
            return this.nextBoolean();
         case 6:
            return this.nextNull();
         default:
            StringBuilder var6 = new StringBuilder();
            var6.append("Expected a value but was ");
            var6.append(this.peek());
            var6.append(" at path ");
            var6.append(this.getPath());
            throw new IllegalStateException(var6.toString());
      }
   }

   @CheckReturnValue
   public abstract int selectName(Options var1) throws IOException;

   @CheckReturnValue
   public abstract int selectString(Options var1) throws IOException;

   public final void setFailOnUnknown(boolean var1) {
      this.failOnUnknown = var1;
   }

   public final void setLenient(boolean var1) {
      this.lenient = var1;
   }

   public abstract void skipName() throws IOException;

   public abstract void skipValue() throws IOException;

   final JsonEncodingException syntaxError(String var1) throws JsonEncodingException {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append(" at path ");
      var2.append(this.getPath());
      throw new JsonEncodingException(var2.toString());
   }

   final JsonDataException typeMismatch(@Nullable Object var1, Object var2) {
      if (var1 == null) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Expected ");
         var4.append(var2);
         var4.append(" but was null at path ");
         var4.append(this.getPath());
         return new JsonDataException(var4.toString());
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Expected ");
         var3.append(var2);
         var3.append(" but was ");
         var3.append(var1);
         var3.append(", a ");
         var3.append(var1.getClass().getName());
         var3.append(", at path ");
         var3.append(this.getPath());
         return new JsonDataException(var3.toString());
      }
   }

   public static final class Options {
      final okio.Options doubleQuoteSuffix;
      final String[] strings;

      private Options(String[] var1, okio.Options var2) {
         this.strings = var1;
         this.doubleQuoteSuffix = var2;
      }

      @CheckReturnValue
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
         Token var6 = new Token("BEGIN_ARRAY", 0);
         BEGIN_ARRAY = var6;
         Token var2 = new Token("END_ARRAY", 1);
         END_ARRAY = var2;
         Token var5 = new Token("BEGIN_OBJECT", 2);
         BEGIN_OBJECT = var5;
         Token var7 = new Token("END_OBJECT", 3);
         END_OBJECT = var7;
         Token var0 = new Token("NAME", 4);
         NAME = var0;
         Token var3 = new Token("STRING", 5);
         STRING = var3;
         Token var8 = new Token("NUMBER", 6);
         NUMBER = var8;
         Token var9 = new Token("BOOLEAN", 7);
         BOOLEAN = var9;
         Token var4 = new Token("NULL", 8);
         NULL = var4;
         Token var1 = new Token("END_DOCUMENT", 9);
         END_DOCUMENT = var1;
         $VALUES = new Token[]{var6, var2, var5, var7, var0, var3, var8, var9, var4, var1};
      }
   }
}
