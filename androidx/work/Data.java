package androidx.work;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class Data {
   public static final Data EMPTY = (new Builder()).build();
   public static final int MAX_DATA_BYTES = 10240;
   private static final String TAG = Logger.tagWithPrefix("Data");
   Map<String, Object> mValues;

   Data() {
   }

   public Data(Data var1) {
      this.mValues = new HashMap(var1.mValues);
   }

   Data(Map<String, ?> var1) {
      this.mValues = new HashMap(var1);
   }

   static Boolean[] convertPrimitiveBooleanArray(boolean[] var0) {
      Boolean[] var2 = new Boolean[var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2[var1] = var0[var1];
      }

      return var2;
   }

   static Byte[] convertPrimitiveByteArray(byte[] var0) {
      Byte[] var2 = new Byte[var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2[var1] = var0[var1];
      }

      return var2;
   }

   static Double[] convertPrimitiveDoubleArray(double[] var0) {
      Double[] var2 = new Double[var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2[var1] = var0[var1];
      }

      return var2;
   }

   static Float[] convertPrimitiveFloatArray(float[] var0) {
      Float[] var2 = new Float[var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2[var1] = var0[var1];
      }

      return var2;
   }

   static Integer[] convertPrimitiveIntArray(int[] var0) {
      Integer[] var2 = new Integer[var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2[var1] = var0[var1];
      }

      return var2;
   }

   static Long[] convertPrimitiveLongArray(long[] var0) {
      Long[] var2 = new Long[var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2[var1] = var0[var1];
      }

      return var2;
   }

   public static Data fromByteArray(byte[] param0) {
      // $FF: Couldn't be decompiled
   }

   public static byte[] toByteArray(Data param0) {
      // $FF: Couldn't be decompiled
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Data var6 = (Data)var1;
         Set var3 = this.mValues.keySet();
         if (!var3.equals(var6.mValues.keySet())) {
            return false;
         } else {
            Iterator var7 = var3.iterator();

            boolean var2;
            do {
               if (!var7.hasNext()) {
                  return true;
               }

               String var5 = (String)var7.next();
               Object var4 = this.mValues.get(var5);
               Object var8 = var6.mValues.get(var5);
               if (var4 != null && var8 != null) {
                  if (var4 instanceof Object[] && var8 instanceof Object[]) {
                     var2 = Arrays.deepEquals((Object[])var4, (Object[])var8);
                  } else {
                     var2 = var4.equals(var8);
                  }
               } else if (var4 == var8) {
                  var2 = true;
               } else {
                  var2 = false;
               }
            } while(var2);

            return false;
         }
      } else {
         return false;
      }
   }

   public boolean getBoolean(String var1, boolean var2) {
      Object var3 = this.mValues.get(var1);
      return var3 instanceof Boolean ? (Boolean)var3 : var2;
   }

   public boolean[] getBooleanArray(String var1) {
      Object var4 = this.mValues.get(var1);
      if (!(var4 instanceof Boolean[])) {
         return null;
      } else {
         Boolean[] var5 = (Boolean[])var4;
         boolean[] var3 = new boolean[var5.length];

         for(int var2 = 0; var2 < var5.length; ++var2) {
            var3[var2] = var5[var2];
         }

         return var3;
      }
   }

   public byte getByte(String var1, byte var2) {
      Object var3 = this.mValues.get(var1);
      return var3 instanceof Byte ? (Byte)var3 : var2;
   }

   public byte[] getByteArray(String var1) {
      Object var4 = this.mValues.get(var1);
      if (!(var4 instanceof Byte[])) {
         return null;
      } else {
         Byte[] var3 = (Byte[])var4;
         byte[] var5 = new byte[var3.length];

         for(int var2 = 0; var2 < var3.length; ++var2) {
            var5[var2] = var3[var2];
         }

         return var5;
      }
   }

   public double getDouble(String var1, double var2) {
      Object var4 = this.mValues.get(var1);
      return var4 instanceof Double ? (Double)var4 : var2;
   }

   public double[] getDoubleArray(String var1) {
      Object var4 = this.mValues.get(var1);
      if (!(var4 instanceof Double[])) {
         return null;
      } else {
         Double[] var3 = (Double[])var4;
         double[] var5 = new double[var3.length];

         for(int var2 = 0; var2 < var3.length; ++var2) {
            var5[var2] = var3[var2];
         }

         return var5;
      }
   }

   public float getFloat(String var1, float var2) {
      Object var3 = this.mValues.get(var1);
      return var3 instanceof Float ? (Float)var3 : var2;
   }

   public float[] getFloatArray(String var1) {
      Object var4 = this.mValues.get(var1);
      if (!(var4 instanceof Float[])) {
         return null;
      } else {
         Float[] var3 = (Float[])var4;
         float[] var5 = new float[var3.length];

         for(int var2 = 0; var2 < var3.length; ++var2) {
            var5[var2] = var3[var2];
         }

         return var5;
      }
   }

   public int getInt(String var1, int var2) {
      Object var3 = this.mValues.get(var1);
      return var3 instanceof Integer ? (Integer)var3 : var2;
   }

   public int[] getIntArray(String var1) {
      Object var4 = this.mValues.get(var1);
      if (!(var4 instanceof Integer[])) {
         return null;
      } else {
         Integer[] var5 = (Integer[])var4;
         int[] var3 = new int[var5.length];

         for(int var2 = 0; var2 < var5.length; ++var2) {
            var3[var2] = var5[var2];
         }

         return var3;
      }
   }

   public Map<String, Object> getKeyValueMap() {
      return Collections.unmodifiableMap(this.mValues);
   }

   public long getLong(String var1, long var2) {
      Object var4 = this.mValues.get(var1);
      return var4 instanceof Long ? (Long)var4 : var2;
   }

   public long[] getLongArray(String var1) {
      Object var4 = this.mValues.get(var1);
      if (!(var4 instanceof Long[])) {
         return null;
      } else {
         Long[] var5 = (Long[])var4;
         long[] var3 = new long[var5.length];

         for(int var2 = 0; var2 < var5.length; ++var2) {
            var3[var2] = var5[var2];
         }

         return var3;
      }
   }

   public String getString(String var1) {
      Object var2 = this.mValues.get(var1);
      return var2 instanceof String ? (String)var2 : null;
   }

   public String[] getStringArray(String var1) {
      Object var2 = this.mValues.get(var1);
      return var2 instanceof String[] ? (String[])var2 : null;
   }

   public <T> boolean hasKeyWithValueOfType(String var1, Class<T> var2) {
      Object var4 = this.mValues.get(var1);
      boolean var3;
      if (var4 != null && var2.isAssignableFrom(var4.getClass())) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public int hashCode() {
      return this.mValues.hashCode() * 31;
   }

   public int size() {
      return this.mValues.size();
   }

   public byte[] toByteArray() {
      return toByteArray(this);
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder("Data {");
      if (!this.mValues.isEmpty()) {
         for(Iterator var1 = this.mValues.keySet().iterator(); var1.hasNext(); var2.append(", ")) {
            String var3 = (String)var1.next();
            var2.append(var3);
            var2.append(" : ");
            Object var4 = this.mValues.get(var3);
            if (var4 instanceof Object[]) {
               var2.append(Arrays.toString((Object[])var4));
            } else {
               var2.append(var4);
            }
         }
      }

      var2.append("}");
      return var2.toString();
   }

   public static final class Builder {
      private Map<String, Object> mValues = new HashMap();

      public Data build() {
         Data var1 = new Data(this.mValues);
         Data.toByteArray(var1);
         return var1;
      }

      public Builder put(String var1, Object var2) {
         if (var2 == null) {
            this.mValues.put(var1, (Object)null);
         } else {
            Class var3 = var2.getClass();
            if (var3 != Boolean.class && var3 != Byte.class && var3 != Integer.class && var3 != Long.class && var3 != Float.class && var3 != Double.class && var3 != String.class && var3 != Boolean[].class && var3 != Byte[].class && var3 != Integer[].class && var3 != Long[].class && var3 != Float[].class && var3 != Double[].class && var3 != String[].class) {
               if (var3 == boolean[].class) {
                  this.mValues.put(var1, Data.convertPrimitiveBooleanArray((boolean[])var2));
               } else if (var3 == byte[].class) {
                  this.mValues.put(var1, Data.convertPrimitiveByteArray((byte[])var2));
               } else if (var3 == int[].class) {
                  this.mValues.put(var1, Data.convertPrimitiveIntArray((int[])var2));
               } else if (var3 == long[].class) {
                  this.mValues.put(var1, Data.convertPrimitiveLongArray((long[])var2));
               } else if (var3 == float[].class) {
                  this.mValues.put(var1, Data.convertPrimitiveFloatArray((float[])var2));
               } else {
                  if (var3 != double[].class) {
                     throw new IllegalArgumentException(String.format("Key %s has invalid type %s", var1, var3));
                  }

                  this.mValues.put(var1, Data.convertPrimitiveDoubleArray((double[])var2));
               }
            } else {
               this.mValues.put(var1, var2);
            }
         }

         return this;
      }

      public Builder putAll(Data var1) {
         this.putAll(var1.mValues);
         return this;
      }

      public Builder putAll(Map<String, Object> var1) {
         Iterator var3 = var1.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            this.put((String)var2.getKey(), var2.getValue());
         }

         return this;
      }

      public Builder putBoolean(String var1, boolean var2) {
         this.mValues.put(var1, var2);
         return this;
      }

      public Builder putBooleanArray(String var1, boolean[] var2) {
         this.mValues.put(var1, Data.convertPrimitiveBooleanArray(var2));
         return this;
      }

      public Builder putByte(String var1, byte var2) {
         this.mValues.put(var1, var2);
         return this;
      }

      public Builder putByteArray(String var1, byte[] var2) {
         this.mValues.put(var1, Data.convertPrimitiveByteArray(var2));
         return this;
      }

      public Builder putDouble(String var1, double var2) {
         this.mValues.put(var1, var2);
         return this;
      }

      public Builder putDoubleArray(String var1, double[] var2) {
         this.mValues.put(var1, Data.convertPrimitiveDoubleArray(var2));
         return this;
      }

      public Builder putFloat(String var1, float var2) {
         this.mValues.put(var1, var2);
         return this;
      }

      public Builder putFloatArray(String var1, float[] var2) {
         this.mValues.put(var1, Data.convertPrimitiveFloatArray(var2));
         return this;
      }

      public Builder putInt(String var1, int var2) {
         this.mValues.put(var1, var2);
         return this;
      }

      public Builder putIntArray(String var1, int[] var2) {
         this.mValues.put(var1, Data.convertPrimitiveIntArray(var2));
         return this;
      }

      public Builder putLong(String var1, long var2) {
         this.mValues.put(var1, var2);
         return this;
      }

      public Builder putLongArray(String var1, long[] var2) {
         this.mValues.put(var1, Data.convertPrimitiveLongArray(var2));
         return this;
      }

      public Builder putString(String var1, String var2) {
         this.mValues.put(var1, var2);
         return this;
      }

      public Builder putStringArray(String var1, String[] var2) {
         this.mValues.put(var1, var2);
         return this;
      }
   }
}
