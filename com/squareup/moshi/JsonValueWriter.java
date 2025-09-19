package com.squareup.moshi;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import okio.BufferedSource;

final class JsonValueWriter extends JsonWriter {
   @Nullable
   private String deferredName;
   Object[] stack = new Object[32];

   JsonValueWriter() {
      this.pushScope(6);
   }

   private JsonValueWriter add(@Nullable Object var1) {
      int var2 = this.peekScope();
      if (this.stackSize == 1) {
         if (var2 != 6) {
            throw new IllegalStateException("JSON must have only one top-level value.");
         }

         this.scopes[this.stackSize - 1] = 7;
         this.stack[this.stackSize - 1] = var1;
      } else if (var2 == 3 && this.deferredName != null) {
         if (var1 != null || this.serializeNulls) {
            Object var4 = ((Map)this.stack[this.stackSize - 1]).put(this.deferredName, var1);
            if (var4 != null) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Map key '");
               var3.append(this.deferredName);
               var3.append("' has multiple values at path ");
               var3.append(this.getPath());
               var3.append(": ");
               var3.append(var4);
               var3.append(" and ");
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            }
         }

         this.deferredName = null;
      } else {
         if (var2 != 1) {
            throw new IllegalStateException("Nesting problem.");
         }

         ((List)this.stack[this.stackSize - 1]).add(var1);
      }

      return this;
   }

   public JsonWriter beginArray() throws IOException {
      if (!this.promoteValueToName) {
         if (this.stackSize == this.flattenStackSize && this.scopes[this.stackSize - 1] == 1) {
            this.flattenStackSize = ~this.flattenStackSize;
            return this;
         } else {
            this.checkStack();
            ArrayList var2 = new ArrayList();
            this.add(var2);
            this.stack[this.stackSize] = var2;
            this.pathIndices[this.stackSize] = 0;
            this.pushScope(1);
            return this;
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Array cannot be used as a map key in JSON at path ");
         var1.append(this.getPath());
         throw new IllegalStateException(var1.toString());
      }
   }

   public JsonWriter beginObject() throws IOException {
      if (!this.promoteValueToName) {
         if (this.stackSize == this.flattenStackSize && this.scopes[this.stackSize - 1] == 3) {
            this.flattenStackSize = ~this.flattenStackSize;
            return this;
         } else {
            this.checkStack();
            LinkedHashTreeMap var2 = new LinkedHashTreeMap();
            this.add(var2);
            this.stack[this.stackSize] = var2;
            this.pushScope(3);
            return this;
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Object cannot be used as a map key in JSON at path ");
         var1.append(this.getPath());
         throw new IllegalStateException(var1.toString());
      }
   }

   public void close() throws IOException {
      int var1 = this.stackSize;
      if (var1 > 1 || var1 == 1 && this.scopes[var1 - 1] != 7) {
         throw new IOException("Incomplete document");
      } else {
         this.stackSize = 0;
      }
   }

   public JsonWriter endArray() throws IOException {
      if (this.peekScope() == 1) {
         if (this.stackSize == ~this.flattenStackSize) {
            this.flattenStackSize = ~this.flattenStackSize;
            return this;
         } else {
            --this.stackSize;
            this.stack[this.stackSize] = null;
            int[] var2 = this.pathIndices;
            int var1 = this.stackSize - 1;
            int var10002 = var2[var1]++;
            return this;
         }
      } else {
         throw new IllegalStateException("Nesting problem.");
      }
   }

   public JsonWriter endObject() throws IOException {
      if (this.peekScope() == 3) {
         if (this.deferredName == null) {
            if (this.stackSize == ~this.flattenStackSize) {
               this.flattenStackSize = ~this.flattenStackSize;
               return this;
            } else {
               this.promoteValueToName = false;
               --this.stackSize;
               this.stack[this.stackSize] = null;
               this.pathNames[this.stackSize] = null;
               int[] var3 = this.pathIndices;
               int var1 = this.stackSize - 1;
               int var10002 = var3[var1]++;
               return this;
            }
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Dangling name: ");
            var2.append(this.deferredName);
            throw new IllegalStateException(var2.toString());
         }
      } else {
         throw new IllegalStateException("Nesting problem.");
      }
   }

   public void flush() throws IOException {
      if (this.stackSize == 0) {
         throw new IllegalStateException("JsonWriter is closed.");
      }
   }

   public JsonWriter name(String var1) throws IOException {
      Objects.requireNonNull(var1, "name == null");
      if (this.stackSize != 0) {
         if (this.peekScope() == 3 && this.deferredName == null) {
            this.deferredName = var1;
            this.pathNames[this.stackSize - 1] = var1;
            this.promoteValueToName = false;
            return this;
         } else {
            throw new IllegalStateException("Nesting problem.");
         }
      } else {
         throw new IllegalStateException("JsonWriter is closed.");
      }
   }

   public JsonWriter nullValue() throws IOException {
      if (!this.promoteValueToName) {
         this.add((Object)null);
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

   public Object root() {
      int var1 = this.stackSize;
      if (var1 > 1 || var1 == 1 && this.scopes[var1 - 1] != 7) {
         throw new IllegalStateException("Incomplete document");
      } else {
         return this.stack[0];
      }
   }

   public JsonWriter value(double var1) throws IOException {
      if (this.lenient || !Double.isNaN(var1) && var1 != Double.NEGATIVE_INFINITY && var1 != Double.POSITIVE_INFINITY) {
         if (this.promoteValueToName) {
            return this.name(Double.toString(var1));
         } else {
            this.add(var1);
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
         this.add(var1);
         int[] var4 = this.pathIndices;
         int var3 = this.stackSize - 1;
         int var10002 = var4[var3]++;
         return this;
      }
   }

   public JsonWriter value(@Nullable Boolean var1) throws IOException {
      if (!this.promoteValueToName) {
         this.add(var1);
         int[] var4 = this.pathIndices;
         int var2 = this.stackSize - 1;
         int var10002 = var4[var2]++;
         return this;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Boolean cannot be used as a map key in JSON at path ");
         var3.append(this.getPath());
         throw new IllegalStateException(var3.toString());
      }
   }

   public JsonWriter value(@Nullable Number var1) throws IOException {
      if (!(var1 instanceof Byte) && !(var1 instanceof Short) && !(var1 instanceof Integer) && !(var1 instanceof Long)) {
         if (!(var1 instanceof Float) && !(var1 instanceof Double)) {
            if (var1 == null) {
               return this.nullValue();
            } else {
               BigDecimal var3;
               if (var1 instanceof BigDecimal) {
                  var3 = (BigDecimal)var1;
               } else {
                  var3 = new BigDecimal(var1.toString());
               }

               if (this.promoteValueToName) {
                  return this.name(var3.toString());
               } else {
                  this.add(var3);
                  int[] var4 = this.pathIndices;
                  int var2 = this.stackSize - 1;
                  int var10002 = var4[var2]++;
                  return this;
               }
            }
         } else {
            return this.value(var1.doubleValue());
         }
      } else {
         return this.value(var1.longValue());
      }
   }

   public JsonWriter value(@Nullable String var1) throws IOException {
      if (this.promoteValueToName) {
         return this.name(var1);
      } else {
         this.add(var1);
         int[] var3 = this.pathIndices;
         int var2 = this.stackSize - 1;
         int var10002 = var3[var2]++;
         return this;
      }
   }

   public JsonWriter value(BufferedSource var1) throws IOException {
      if (!this.promoteValueToName) {
         Object var7 = JsonReader.of(var1).readJsonValue();
         boolean var3 = this.serializeNulls;
         this.serializeNulls = true;

         try {
            this.add(var7);
         } finally {
            this.serializeNulls = var3;
         }

         int[] var8 = this.pathIndices;
         int var2 = this.stackSize - 1;
         int var10002 = var8[var2]++;
         return this;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("BufferedSource cannot be used as a map key in JSON at path ");
         var6.append(this.getPath());
         throw new IllegalStateException(var6.toString());
      }
   }

   public JsonWriter value(boolean var1) throws IOException {
      if (!this.promoteValueToName) {
         this.add(var1);
         int[] var4 = this.pathIndices;
         int var2 = this.stackSize - 1;
         int var10002 = var4[var2]++;
         return this;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Boolean cannot be used as a map key in JSON at path ");
         var3.append(this.getPath());
         throw new IllegalStateException(var3.toString());
      }
   }
}
