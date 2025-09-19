package com.squareup.moshi;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

final class JsonValueReader extends JsonReader {
   private static final Object JSON_READER_CLOSED = new Object();
   private Object[] stack;

   JsonValueReader(JsonValueReader var1) {
      super(var1);
      this.stack = (Object[])var1.stack.clone();

      for(int var2 = 0; var2 < this.stackSize; ++var2) {
         Object[] var3 = this.stack;
         if (var3[var2] instanceof JsonIterator) {
            var3[var2] = ((JsonIterator)var3[var2]).clone();
         }
      }

   }

   JsonValueReader(Object var1) {
      this.scopes[this.stackSize] = 7;
      Object[] var3 = new Object[32];
      this.stack = var3;
      int var2 = this.stackSize++;
      var3[var2] = var1;
   }

   private void push(Object var1) {
      Object[] var3;
      if (this.stackSize == this.stack.length) {
         if (this.stackSize == 256) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Nesting too deep at ");
            var4.append(this.getPath());
            throw new JsonDataException(var4.toString());
         }

         this.scopes = Arrays.copyOf(this.scopes, this.scopes.length * 2);
         this.pathNames = (String[])Arrays.copyOf(this.pathNames, this.pathNames.length * 2);
         this.pathIndices = Arrays.copyOf(this.pathIndices, this.pathIndices.length * 2);
         var3 = this.stack;
         this.stack = Arrays.copyOf(var3, var3.length * 2);
      }

      var3 = this.stack;
      int var2 = this.stackSize++;
      var3[var2] = var1;
   }

   private void remove() {
      --this.stackSize;
      this.stack[this.stackSize] = null;
      this.scopes[this.stackSize] = 0;
      if (this.stackSize > 0) {
         int[] var2 = this.pathIndices;
         int var1 = this.stackSize - 1;
         int var10002 = var2[var1]++;
         Object var3 = this.stack[this.stackSize - 1];
         if (var3 instanceof Iterator) {
            Iterator var4 = (Iterator)var3;
            if (var4.hasNext()) {
               this.push(var4.next());
            }
         }
      }

   }

   @Nullable
   private <T> T require(Class<T> var1, JsonReader.Token var2) throws IOException {
      Object var3;
      if (this.stackSize != 0) {
         var3 = this.stack[this.stackSize - 1];
      } else {
         var3 = null;
      }

      if (var1.isInstance(var3)) {
         return var1.cast(var3);
      } else if (var3 == null && var2 == JsonReader.Token.NULL) {
         return null;
      } else if (var3 == JSON_READER_CLOSED) {
         throw new IllegalStateException("JsonReader is closed");
      } else {
         throw this.typeMismatch(var3, var2);
      }
   }

   private String stringKey(Map.Entry<?, ?> var1) {
      Object var2 = var1.getKey();
      if (var2 instanceof String) {
         return (String)var2;
      } else {
         throw this.typeMismatch(var2, JsonReader.Token.NAME);
      }
   }

   public void beginArray() throws IOException {
      List var1 = (List)this.require(List.class, JsonReader.Token.BEGIN_ARRAY);
      JsonIterator var2 = new JsonIterator(JsonReader.Token.END_ARRAY, var1.toArray(new Object[var1.size()]), 0);
      this.stack[this.stackSize - 1] = var2;
      this.scopes[this.stackSize - 1] = 1;
      this.pathIndices[this.stackSize - 1] = 0;
      if (var2.hasNext()) {
         this.push(var2.next());
      }

   }

   public void beginObject() throws IOException {
      Map var1 = (Map)this.require(Map.class, JsonReader.Token.BEGIN_OBJECT);
      JsonIterator var2 = new JsonIterator(JsonReader.Token.END_OBJECT, var1.entrySet().toArray(new Object[var1.size()]), 0);
      this.stack[this.stackSize - 1] = var2;
      this.scopes[this.stackSize - 1] = 3;
      if (var2.hasNext()) {
         this.push(var2.next());
      }

   }

   public void close() throws IOException {
      Arrays.fill(this.stack, 0, this.stackSize, (Object)null);
      this.stack[0] = JSON_READER_CLOSED;
      this.scopes[0] = 8;
      this.stackSize = 1;
   }

   public void endArray() throws IOException {
      JsonIterator var1 = (JsonIterator)this.require(JsonIterator.class, JsonReader.Token.END_ARRAY);
      if (var1.endToken == JsonReader.Token.END_ARRAY && !var1.hasNext()) {
         this.remove();
      } else {
         throw this.typeMismatch(var1, JsonReader.Token.END_ARRAY);
      }
   }

   public void endObject() throws IOException {
      JsonIterator var1 = (JsonIterator)this.require(JsonIterator.class, JsonReader.Token.END_OBJECT);
      if (var1.endToken == JsonReader.Token.END_OBJECT && !var1.hasNext()) {
         this.pathNames[this.stackSize - 1] = null;
         this.remove();
      } else {
         throw this.typeMismatch(var1, JsonReader.Token.END_OBJECT);
      }
   }

   public boolean hasNext() throws IOException {
      int var1 = this.stackSize;
      boolean var2 = false;
      if (var1 == 0) {
         return false;
      } else {
         Object var3 = this.stack[this.stackSize - 1];
         if (!(var3 instanceof Iterator) || ((Iterator)var3).hasNext()) {
            var2 = true;
         }

         return var2;
      }
   }

   public boolean nextBoolean() throws IOException {
      Boolean var1 = (Boolean)this.require(Boolean.class, JsonReader.Token.BOOLEAN);
      this.remove();
      return var1;
   }

   public double nextDouble() throws IOException {
      Object var3 = this.require(Object.class, JsonReader.Token.NUMBER);
      double var1;
      if (var3 instanceof Number) {
         var1 = ((Number)var3).doubleValue();
      } else {
         if (!(var3 instanceof String)) {
            throw this.typeMismatch(var3, JsonReader.Token.NUMBER);
         }

         try {
            var1 = Double.parseDouble((String)var3);
         } catch (NumberFormatException var5) {
            throw this.typeMismatch(var3, JsonReader.Token.NUMBER);
         }
      }

      if (this.lenient || !Double.isNaN(var1) && !Double.isInfinite(var1)) {
         this.remove();
         return var1;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("JSON forbids NaN and infinities: ");
         var6.append(var1);
         var6.append(" at path ");
         var6.append(this.getPath());
         throw new JsonEncodingException(var6.toString());
      }
   }

   public int nextInt() throws IOException {
      Object var2 = this.require(Object.class, JsonReader.Token.NUMBER);
      int var1;
      if (var2 instanceof Number) {
         var1 = ((Number)var2).intValue();
      } else {
         if (!(var2 instanceof String)) {
            throw this.typeMismatch(var2, JsonReader.Token.NUMBER);
         }

         try {
            var1 = Integer.parseInt((String)var2);
         } catch (NumberFormatException var5) {
            try {
               BigDecimal var3 = new BigDecimal((String)var2);
               var1 = var3.intValueExact();
            } catch (NumberFormatException var4) {
               throw this.typeMismatch(var2, JsonReader.Token.NUMBER);
            }
         }
      }

      this.remove();
      return var1;
   }

   public long nextLong() throws IOException {
      Object var3 = this.require(Object.class, JsonReader.Token.NUMBER);
      long var1;
      if (var3 instanceof Number) {
         var1 = ((Number)var3).longValue();
      } else {
         if (!(var3 instanceof String)) {
            throw this.typeMismatch(var3, JsonReader.Token.NUMBER);
         }

         try {
            var1 = Long.parseLong((String)var3);
         } catch (NumberFormatException var6) {
            try {
               BigDecimal var4 = new BigDecimal((String)var3);
               var1 = var4.longValueExact();
            } catch (NumberFormatException var5) {
               throw this.typeMismatch(var3, JsonReader.Token.NUMBER);
            }
         }
      }

      this.remove();
      return var1;
   }

   public String nextName() throws IOException {
      Map.Entry var2 = (Map.Entry)this.require(Map.Entry.class, JsonReader.Token.NAME);
      String var1 = this.stringKey(var2);
      this.stack[this.stackSize - 1] = var2.getValue();
      this.pathNames[this.stackSize - 2] = var1;
      return var1;
   }

   @Nullable
   public <T> T nextNull() throws IOException {
      this.require(Void.class, JsonReader.Token.NULL);
      this.remove();
      return null;
   }

   public String nextString() throws IOException {
      Object var1;
      if (this.stackSize != 0) {
         var1 = this.stack[this.stackSize - 1];
      } else {
         var1 = null;
      }

      if (var1 instanceof String) {
         this.remove();
         return (String)var1;
      } else if (var1 instanceof Number) {
         this.remove();
         return var1.toString();
      } else if (var1 == JSON_READER_CLOSED) {
         throw new IllegalStateException("JsonReader is closed");
      } else {
         throw this.typeMismatch(var1, JsonReader.Token.STRING);
      }
   }

   public JsonReader.Token peek() throws IOException {
      if (this.stackSize == 0) {
         return JsonReader.Token.END_DOCUMENT;
      } else {
         Object var1 = this.stack[this.stackSize - 1];
         if (var1 instanceof JsonIterator) {
            return ((JsonIterator)var1).endToken;
         } else if (var1 instanceof List) {
            return JsonReader.Token.BEGIN_ARRAY;
         } else if (var1 instanceof Map) {
            return JsonReader.Token.BEGIN_OBJECT;
         } else if (var1 instanceof Map.Entry) {
            return JsonReader.Token.NAME;
         } else if (var1 instanceof String) {
            return JsonReader.Token.STRING;
         } else if (var1 instanceof Boolean) {
            return JsonReader.Token.BOOLEAN;
         } else if (var1 instanceof Number) {
            return JsonReader.Token.NUMBER;
         } else if (var1 == null) {
            return JsonReader.Token.NULL;
         } else if (var1 == JSON_READER_CLOSED) {
            throw new IllegalStateException("JsonReader is closed");
         } else {
            throw this.typeMismatch(var1, "a JSON value");
         }
      }
   }

   public JsonReader peekJson() {
      return new JsonValueReader(this);
   }

   void promoteNameToValue() throws IOException {
      if (this.hasNext()) {
         this.push(this.nextName());
      }

   }

   public int selectName(JsonReader.Options var1) throws IOException {
      Map.Entry var5 = (Map.Entry)this.require(Map.Entry.class, JsonReader.Token.NAME);
      String var4 = this.stringKey(var5);
      int var3 = var1.strings.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (var1.strings[var2].equals(var4)) {
            this.stack[this.stackSize - 1] = var5.getValue();
            this.pathNames[this.stackSize - 2] = var4;
            return var2;
         }
      }

      return -1;
   }

   public int selectString(JsonReader.Options var1) throws IOException {
      Object var4;
      if (this.stackSize != 0) {
         var4 = this.stack[this.stackSize - 1];
      } else {
         var4 = null;
      }

      if (!(var4 instanceof String)) {
         if (var4 != JSON_READER_CLOSED) {
            return -1;
         } else {
            throw new IllegalStateException("JsonReader is closed");
         }
      } else {
         String var5 = (String)var4;
         int var2 = 0;

         for(int var3 = var1.strings.length; var2 < var3; ++var2) {
            if (var1.strings[var2].equals(var5)) {
               this.remove();
               return var2;
            }
         }

         return -1;
      }
   }

   public void skipName() throws IOException {
      if (!this.failOnUnknown) {
         Map.Entry var2 = (Map.Entry)this.require(Map.Entry.class, JsonReader.Token.NAME);
         this.stack[this.stackSize - 1] = var2.getValue();
         this.pathNames[this.stackSize - 2] = "null";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot skip unexpected ");
         var1.append(this.peek());
         var1.append(" at ");
         var1.append(this.getPath());
         throw new JsonDataException(var1.toString());
      }
   }

   public void skipValue() throws IOException {
      if (!this.failOnUnknown) {
         if (this.stackSize > 1) {
            this.pathNames[this.stackSize - 2] = "null";
         }

         Object var2;
         if (this.stackSize != 0) {
            var2 = this.stack[this.stackSize - 1];
         } else {
            var2 = null;
         }

         if (var2 instanceof Map.Entry) {
            Map.Entry var3 = (Map.Entry)this.stack[this.stackSize - 1];
            this.stack[this.stackSize - 1] = var3.getValue();
         } else if (this.stackSize > 0) {
            this.remove();
         }

      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot skip unexpected ");
         var1.append(this.peek());
         var1.append(" at ");
         var1.append(this.getPath());
         throw new JsonDataException(var1.toString());
      }
   }

   static final class JsonIterator implements Iterator<Object>, Cloneable {
      final Object[] array;
      final JsonReader.Token endToken;
      int next;

      JsonIterator(JsonReader.Token var1, Object[] var2, int var3) {
         this.endToken = var1;
         this.array = var2;
         this.next = var3;
      }

      protected JsonIterator clone() {
         return new JsonIterator(this.endToken, this.array, this.next);
      }

      public boolean hasNext() {
         boolean var1;
         if (this.next < this.array.length) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Object next() {
         Object[] var2 = this.array;
         int var1 = this.next++;
         return var2[var1];
      }

      public void remove() {
         throw new UnsupportedOperationException();
      }
   }
}
