package com.squareup.moshi;

import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import okio.BufferedSink;
import okio.BufferedSource;

final class JsonUtf8Writer extends JsonWriter {
   private static final String[] REPLACEMENT_CHARS = new String[128];
   private String deferredName;
   private String separator = ":";
   private final BufferedSink sink;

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

   JsonUtf8Writer(BufferedSink var1) {
      Objects.requireNonNull(var1, "sink == null");
      this.sink = var1;
      this.pushScope(6);
   }

   private void beforeName() throws IOException {
      int var1 = this.peekScope();
      if (var1 == 5) {
         this.sink.writeByte(44);
      } else if (var1 != 3) {
         throw new IllegalStateException("Nesting problem.");
      }

      this.newline();
      this.replaceTop(4);
   }

   private void beforeValue() throws IOException {
      int var1 = this.peekScope();
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 4) {
               if (var1 != 6) {
                  if (var1 != 7) {
                     throw new IllegalStateException("Nesting problem.");
                  }

                  if (!this.lenient) {
                     throw new IllegalStateException("JSON must have only one top-level value.");
                  }
               }

               this.replaceTop(7);
            } else {
               this.sink.writeUtf8(this.separator);
               this.replaceTop(5);
            }
         } else {
            this.sink.writeByte(44);
            this.newline();
         }
      } else {
         this.replaceTop(2);
         this.newline();
      }

   }

   private JsonWriter close(int var1, int var2, String var3) throws IOException {
      int var4 = this.peekScope();
      if (var4 != var2 && var4 != var1) {
         throw new IllegalStateException("Nesting problem.");
      } else if (this.deferredName == null) {
         if (this.stackSize == ~this.flattenStackSize) {
            this.flattenStackSize = ~this.flattenStackSize;
            return this;
         } else {
            --this.stackSize;
            this.pathNames[this.stackSize] = null;
            int[] var5 = this.pathIndices;
            var1 = this.stackSize - 1;
            int var10002 = var5[var1]++;
            if (var4 == var2) {
               this.newline();
            }

            this.sink.writeUtf8(var3);
            return this;
         }
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("Dangling name: ");
         var6.append(this.deferredName);
         throw new IllegalStateException(var6.toString());
      }
   }

   private void newline() throws IOException {
      if (this.indent != null) {
         this.sink.writeByte(10);
         int var2 = this.stackSize;

         for(int var1 = 1; var1 < var2; ++var1) {
            this.sink.writeUtf8(this.indent);
         }

      }
   }

   private JsonWriter open(int var1, int var2, String var3) throws IOException {
      if (this.stackSize != this.flattenStackSize || this.scopes[this.stackSize - 1] != var1 && this.scopes[this.stackSize - 1] != var2) {
         this.beforeValue();
         this.checkStack();
         this.pushScope(var1);
         this.pathIndices[this.stackSize - 1] = 0;
         this.sink.writeUtf8(var3);
         return this;
      } else {
         this.flattenStackSize = ~this.flattenStackSize;
         return this;
      }
   }

   static void string(BufferedSink var0, String var1) throws IOException {
      String[] var9 = REPLACEMENT_CHARS;
      var0.writeByte(34);
      int var5 = var1.length();
      int var2 = 0;

      int var3;
      int var4;
      for(var4 = 0; var2 < var5; var4 = var3) {
         label37: {
            char var6 = var1.charAt(var2);
            String var7;
            if (var6 < 128) {
               String var8 = var9[var6];
               var7 = var8;
               if (var8 == null) {
                  var3 = var4;
                  break label37;
               }
            } else if (var6 == 8232) {
               var7 = "\\u2028";
            } else {
               var3 = var4;
               if (var6 != 8233) {
                  break label37;
               }

               var7 = "\\u2029";
            }

            if (var4 < var2) {
               var0.writeUtf8(var1, var4, var2);
            }

            var0.writeUtf8(var7);
            var3 = var2 + 1;
         }

         ++var2;
      }

      if (var4 < var5) {
         var0.writeUtf8(var1, var4, var5);
      }

      var0.writeByte(34);
   }

   private void writeDeferredName() throws IOException {
      if (this.deferredName != null) {
         this.beforeName();
         string(this.sink, this.deferredName);
         this.deferredName = null;
      }

   }

   public JsonWriter beginArray() throws IOException {
      if (!this.promoteValueToName) {
         this.writeDeferredName();
         return this.open(1, 2, "[");
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Array cannot be used as a map key in JSON at path ");
         var1.append(this.getPath());
         throw new IllegalStateException(var1.toString());
      }
   }

   public JsonWriter beginObject() throws IOException {
      if (!this.promoteValueToName) {
         this.writeDeferredName();
         return this.open(3, 5, "{");
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Object cannot be used as a map key in JSON at path ");
         var1.append(this.getPath());
         throw new IllegalStateException(var1.toString());
      }
   }

   public void close() throws IOException {
      this.sink.close();
      int var1 = this.stackSize;
      if (var1 > 1 || var1 == 1 && this.scopes[var1 - 1] != 7) {
         throw new IOException("Incomplete document");
      } else {
         this.stackSize = 0;
      }
   }

   public JsonWriter endArray() throws IOException {
      return this.close(1, 2, "]");
   }

   public JsonWriter endObject() throws IOException {
      this.promoteValueToName = false;
      return this.close(3, 5, "}");
   }

   public void flush() throws IOException {
      if (this.stackSize != 0) {
         this.sink.flush();
      } else {
         throw new IllegalStateException("JsonWriter is closed.");
      }
   }

   public JsonWriter name(String var1) throws IOException {
      Objects.requireNonNull(var1, "name == null");
      if (this.stackSize == 0) {
         throw new IllegalStateException("JsonWriter is closed.");
      } else {
         int var2 = this.peekScope();
         if ((var2 == 3 || var2 == 5) && this.deferredName == null) {
            this.deferredName = var1;
            this.pathNames[this.stackSize - 1] = var1;
            this.promoteValueToName = false;
            return this;
         } else {
            throw new IllegalStateException("Nesting problem.");
         }
      }
   }

   public JsonWriter nullValue() throws IOException {
      if (!this.promoteValueToName) {
         if (this.deferredName != null) {
            if (!this.serializeNulls) {
               this.deferredName = null;
               return this;
            }

            this.writeDeferredName();
         }

         this.beforeValue();
         this.sink.writeUtf8("null");
         int[] var3 = this.pathIndices;
         int var1 = this.stackSize - 1;
         int var10002 = var3[var1]++;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("null cannot be used as a map key in JSON at path ");
         var2.append(this.getPath());
         throw new IllegalStateException(var2.toString());
      }
   }

   public void setIndent(String var1) {
      super.setIndent(var1);
      if (!var1.isEmpty()) {
         var1 = ": ";
      } else {
         var1 = ":";
      }

      this.separator = var1;
   }

   public JsonWriter value(double var1) throws IOException {
      if (this.lenient || !Double.isNaN(var1) && !Double.isInfinite(var1)) {
         if (this.promoteValueToName) {
            return this.name(Double.toString(var1));
         } else {
            this.writeDeferredName();
            this.beforeValue();
            this.sink.writeUtf8(Double.toString(var1));
            int[] var5 = this.pathIndices;
            int var3 = this.stackSize - 1;
            int var10002 = var5[var3]++;
            return this;
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Numeric values must be finite, but was ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public JsonWriter value(long var1) throws IOException {
      if (this.promoteValueToName) {
         return this.name(Long.toString(var1));
      } else {
         this.writeDeferredName();
         this.beforeValue();
         this.sink.writeUtf8(Long.toString(var1));
         int[] var4 = this.pathIndices;
         int var3 = this.stackSize - 1;
         int var10002 = var4[var3]++;
         return this;
      }
   }

   public JsonWriter value(Boolean var1) throws IOException {
      return var1 == null ? this.nullValue() : this.value(var1);
   }

   public JsonWriter value(@Nullable Number var1) throws IOException {
      if (var1 == null) {
         return this.nullValue();
      } else {
         String var3 = var1.toString();
         if (!this.lenient && (var3.equals("-Infinity") || var3.equals("Infinity") || var3.equals("NaN"))) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Numeric values must be finite, but was ");
            var5.append(var1);
            throw new IllegalArgumentException(var5.toString());
         } else if (this.promoteValueToName) {
            return this.name(var3);
         } else {
            this.writeDeferredName();
            this.beforeValue();
            this.sink.writeUtf8(var3);
            int[] var4 = this.pathIndices;
            int var2 = this.stackSize - 1;
            int var10002 = var4[var2]++;
            return this;
         }
      }
   }

   public JsonWriter value(String var1) throws IOException {
      if (var1 == null) {
         return this.nullValue();
      } else if (this.promoteValueToName) {
         return this.name(var1);
      } else {
         this.writeDeferredName();
         this.beforeValue();
         string(this.sink, var1);
         int[] var3 = this.pathIndices;
         int var2 = this.stackSize - 1;
         int var10002 = var3[var2]++;
         return this;
      }
   }

   public JsonWriter value(BufferedSource var1) throws IOException {
      if (!this.promoteValueToName) {
         this.writeDeferredName();
         this.beforeValue();
         this.sink.writeAll(var1);
         int[] var4 = this.pathIndices;
         int var2 = this.stackSize - 1;
         int var10002 = var4[var2]++;
         return this;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("BufferedSource cannot be used as a map key in JSON at path ");
         var3.append(this.getPath());
         throw new IllegalStateException(var3.toString());
      }
   }

   public JsonWriter value(boolean var1) throws IOException {
      if (!this.promoteValueToName) {
         this.writeDeferredName();
         this.beforeValue();
         BufferedSink var4 = this.sink;
         String var5;
         if (var1) {
            var5 = "true";
         } else {
            var5 = "false";
         }

         var4.writeUtf8(var5);
         int[] var6 = this.pathIndices;
         int var2 = this.stackSize - 1;
         int var10002 = var6[var2]++;
         return this;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Boolean cannot be used as a map key in JSON at path ");
         var3.append(this.getPath());
         throw new IllegalStateException(var3.toString());
      }
   }
}
