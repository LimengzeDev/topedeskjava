package com.squareup.moshi;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import okio.BufferedSink;
import okio.BufferedSource;

public abstract class JsonWriter implements Closeable, Flushable {
   int flattenStackSize = -1;
   String indent;
   boolean lenient;
   int[] pathIndices = new int[32];
   String[] pathNames = new String[32];
   boolean promoteValueToName;
   int[] scopes = new int[32];
   boolean serializeNulls;
   int stackSize = 0;

   JsonWriter() {
   }

   @CheckReturnValue
   public static JsonWriter of(BufferedSink var0) {
      return new JsonUtf8Writer(var0);
   }

   public abstract JsonWriter beginArray() throws IOException;

   @CheckReturnValue
   public final int beginFlatten() {
      int var1 = this.peekScope();
      if (var1 != 5 && var1 != 3 && var1 != 2 && var1 != 1) {
         throw new IllegalStateException("Nesting problem.");
      } else {
         var1 = this.flattenStackSize;
         this.flattenStackSize = this.stackSize;
         return var1;
      }
   }

   public abstract JsonWriter beginObject() throws IOException;

   final boolean checkStack() {
      int var1 = this.stackSize;
      int[] var2 = this.scopes;
      if (var1 != var2.length) {
         return false;
      } else if (var1 != 256) {
         this.scopes = Arrays.copyOf(var2, var2.length * 2);
         String[] var4 = this.pathNames;
         this.pathNames = (String[])Arrays.copyOf(var4, var4.length * 2);
         var2 = this.pathIndices;
         this.pathIndices = Arrays.copyOf(var2, var2.length * 2);
         if (this instanceof JsonValueWriter) {
            JsonValueWriter var5 = (JsonValueWriter)this;
            var5.stack = Arrays.copyOf(var5.stack, var5.stack.length * 2);
         }

         return true;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Nesting too deep at ");
         var3.append(this.getPath());
         var3.append(": circular reference?");
         throw new JsonDataException(var3.toString());
      }
   }

   public abstract JsonWriter endArray() throws IOException;

   public final void endFlatten(int var1) {
      this.flattenStackSize = var1;
   }

   public abstract JsonWriter endObject() throws IOException;

   @CheckReturnValue
   public final String getIndent() {
      String var1 = this.indent;
      if (var1 == null) {
         var1 = "";
      }

      return var1;
   }

   @CheckReturnValue
   public final String getPath() {
      return JsonScope.getPath(this.stackSize, this.scopes, this.pathNames, this.pathIndices);
   }

   @CheckReturnValue
   public final boolean getSerializeNulls() {
      return this.serializeNulls;
   }

   @CheckReturnValue
   public final boolean isLenient() {
      return this.lenient;
   }

   public abstract JsonWriter name(String var1) throws IOException;

   public abstract JsonWriter nullValue() throws IOException;

   final int peekScope() {
      int var1 = this.stackSize;
      if (var1 != 0) {
         return this.scopes[var1 - 1];
      } else {
         throw new IllegalStateException("JsonWriter is closed.");
      }
   }

   final void promoteValueToName() throws IOException {
      int var1 = this.peekScope();
      if (var1 != 5 && var1 != 3) {
         throw new IllegalStateException("Nesting problem.");
      } else {
         this.promoteValueToName = true;
      }
   }

   final void pushScope(int var1) {
      int[] var3 = this.scopes;
      int var2 = this.stackSize++;
      var3[var2] = var1;
   }

   final void replaceTop(int var1) {
      this.scopes[this.stackSize - 1] = var1;
   }

   public void setIndent(String var1) {
      if (var1.isEmpty()) {
         var1 = null;
      }

      this.indent = var1;
   }

   public final void setLenient(boolean var1) {
      this.lenient = var1;
   }

   public final void setSerializeNulls(boolean var1) {
      this.serializeNulls = var1;
   }

   public abstract JsonWriter value(double var1) throws IOException;

   public abstract JsonWriter value(long var1) throws IOException;

   public abstract JsonWriter value(@Nullable Boolean var1) throws IOException;

   public abstract JsonWriter value(@Nullable Number var1) throws IOException;

   public abstract JsonWriter value(@Nullable String var1) throws IOException;

   public abstract JsonWriter value(BufferedSource var1) throws IOException;

   public abstract JsonWriter value(boolean var1) throws IOException;
}
