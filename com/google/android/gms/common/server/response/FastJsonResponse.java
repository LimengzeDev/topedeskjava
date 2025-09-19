package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class FastJsonResponse {
   private final <I, O> void zaa(Field<I, O> var1, I var2) {
      String var4 = var1.zapv;
      var2 = var1.convert(var2);
      switch (var1.zapt) {
         case 0:
            if (zaa(var4, var2)) {
               this.setIntegerInternal(var1, var4, (Integer)var2);
            }
            break;
         case 1:
            this.zaa(var1, var4, (BigInteger)var2);
            return;
         case 2:
            if (zaa(var4, var2)) {
               this.setLongInternal(var1, var4, (Long)var2);
               return;
            }
            break;
         case 3:
         default:
            int var3 = var1.zapt;
            StringBuilder var5 = new StringBuilder(44);
            var5.append("Unsupported type for conversion: ");
            var5.append(var3);
            throw new IllegalStateException(var5.toString());
         case 4:
            if (zaa(var4, var2)) {
               this.zaa(var1, var4, (Double)var2);
               return;
            }
            break;
         case 5:
            this.zaa(var1, var4, (BigDecimal)var2);
            return;
         case 6:
            if (zaa(var4, var2)) {
               this.setBooleanInternal(var1, var4, (Boolean)var2);
               return;
            }
            break;
         case 7:
            this.setStringInternal(var1, var4, (String)var2);
            return;
         case 8:
         case 9:
            if (zaa(var4, var2)) {
               this.setDecodedBytesInternal(var1, var4, (byte[])var2);
               return;
            }
      }

   }

   private static void zaa(StringBuilder var0, Field var1, Object var2) {
      if (var1.zapr == 11) {
         var0.append(((FastJsonResponse)var1.zapx.cast(var2)).toString());
      } else if (var1.zapr == 7) {
         var0.append("\"");
         var0.append(JsonUtils.escapeString((String)var2));
         var0.append("\"");
      } else {
         var0.append(var2);
      }
   }

   private static <O> boolean zaa(String var0, O var1) {
      if (var1 == null) {
         if (Log.isLoggable("FastJsonResponse", 6)) {
            StringBuilder var2 = new StringBuilder(String.valueOf(var0).length() + 58);
            var2.append("Output field (");
            var2.append(var0);
            var2.append(") has a null value, but expected a primitive");
            Log.e("FastJsonResponse", var2.toString());
         }

         return false;
      } else {
         return true;
      }
   }

   protected static <O, I> I zab(Field<I, O> var0, Object var1) {
      return var0.zaqa != null ? var0.convertBack(var1) : var1;
   }

   public <T extends FastJsonResponse> void addConcreteTypeArrayInternal(Field<?, ?> var1, String var2, ArrayList<T> var3) {
      throw new UnsupportedOperationException("Concrete type array not supported");
   }

   public <T extends FastJsonResponse> void addConcreteTypeInternal(Field<?, ?> var1, String var2, T var3) {
      throw new UnsupportedOperationException("Concrete type not supported");
   }

   public abstract Map<String, Field<?, ?>> getFieldMappings();

   protected Object getFieldValue(Field var1) {
      String var5 = var1.zapv;
      if (var1.zapx != null) {
         boolean var4;
         if (this.getValueObject(var1.zapv) == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkState(var4, "Concrete field shouldn't be value object: %s", var1.zapv);
         var4 = var1.zapu;

         try {
            char var2 = Character.toUpperCase(var5.charAt(0));
            String var7 = var5.substring(1);
            int var3 = String.valueOf(var7).length();
            StringBuilder var9 = new StringBuilder(var3 + 4);
            var9.append("get");
            var9.append(var2);
            var9.append(var7);
            var7 = var9.toString();
            Object var8 = this.getClass().getMethod(var7).invoke(this);
            return var8;
         } catch (Exception var6) {
            throw new RuntimeException(var6);
         }
      } else {
         return this.getValueObject(var1.zapv);
      }
   }

   protected abstract Object getValueObject(String var1);

   protected boolean isFieldSet(Field var1) {
      if (var1.zapt == 11) {
         String var2;
         if (var1.zapu) {
            var2 = var1.zapv;
            throw new UnsupportedOperationException("Concrete type arrays not supported");
         } else {
            var2 = var1.zapv;
            throw new UnsupportedOperationException("Concrete types not supported");
         }
      } else {
         return this.isPrimitiveFieldSet(var1.zapv);
      }
   }

   protected abstract boolean isPrimitiveFieldSet(String var1);

   protected void setBooleanInternal(Field<?, ?> var1, String var2, boolean var3) {
      throw new UnsupportedOperationException("Boolean not supported");
   }

   protected void setDecodedBytesInternal(Field<?, ?> var1, String var2, byte[] var3) {
      throw new UnsupportedOperationException("byte[] not supported");
   }

   protected void setIntegerInternal(Field<?, ?> var1, String var2, int var3) {
      throw new UnsupportedOperationException("Integer not supported");
   }

   protected void setLongInternal(Field<?, ?> var1, String var2, long var3) {
      throw new UnsupportedOperationException("Long not supported");
   }

   protected void setStringInternal(Field<?, ?> var1, String var2, String var3) {
      throw new UnsupportedOperationException("String not supported");
   }

   protected void setStringsInternal(Field<?, ?> var1, String var2, ArrayList<String> var3) {
      throw new UnsupportedOperationException("String list not supported");
   }

   public String toString() {
      Map var3 = this.getFieldMappings();
      StringBuilder var4 = new StringBuilder(100);
      Iterator var5 = var3.keySet().iterator();

      while(true) {
         while(true) {
            Field var6;
            String var7;
            do {
               if (!var5.hasNext()) {
                  if (var4.length() > 0) {
                     var4.append("}");
                  } else {
                     var4.append("{}");
                  }

                  return var4.toString();
               }

               var7 = (String)var5.next();
               var6 = (Field)var3.get(var7);
            } while(!this.isFieldSet(var6));

            Object var8 = zab(var6, this.getFieldValue(var6));
            if (var4.length() == 0) {
               var4.append("{");
            } else {
               var4.append(",");
            }

            var4.append("\"");
            var4.append(var7);
            var4.append("\":");
            if (var8 == null) {
               var4.append("null");
            } else {
               int var1;
               int var2;
               ArrayList var10;
               switch (var6.zapt) {
                  case 8:
                     var4.append("\"");
                     var4.append(Base64Utils.encode((byte[])var8));
                     var4.append("\"");
                     continue;
                  case 9:
                     var4.append("\"");
                     var4.append(Base64Utils.encodeUrlSafe((byte[])var8));
                     var4.append("\"");
                     continue;
                  case 10:
                     MapUtils.writeStringMapToJson(var4, (HashMap)var8);
                     continue;
                  default:
                     if (!var6.zaps) {
                        zaa(var4, var6, var8);
                        continue;
                     }

                     var10 = (ArrayList)var8;
                     var4.append("[");
                     var1 = 0;
                     var2 = var10.size();
               }

               for(; var1 < var2; ++var1) {
                  if (var1 > 0) {
                     var4.append(",");
                  }

                  Object var9 = var10.get(var1);
                  if (var9 != null) {
                     zaa(var4, var6, var9);
                  }
               }

               var4.append("]");
            }
         }
      }
   }

   public final <O> void zaa(Field<Double, O> var1, double var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zaa(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<Float, O> var1, float var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zaa(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<Integer, O> var1, int var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.setIntegerInternal(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<Long, O> var1, long var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.setLongInternal(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<String, O> var1, String var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.setStringInternal(var1, var1.zapv, var2);
      }
   }

   protected void zaa(Field<?, ?> var1, String var2, double var3) {
      throw new UnsupportedOperationException("Double not supported");
   }

   protected void zaa(Field<?, ?> var1, String var2, float var3) {
      throw new UnsupportedOperationException("Float not supported");
   }

   protected void zaa(Field<?, ?> var1, String var2, BigDecimal var3) {
      throw new UnsupportedOperationException("BigDecimal not supported");
   }

   protected void zaa(Field<?, ?> var1, String var2, BigInteger var3) {
      throw new UnsupportedOperationException("BigInteger not supported");
   }

   protected void zaa(Field<?, ?> var1, String var2, ArrayList<Integer> var3) {
      throw new UnsupportedOperationException("Integer list not supported");
   }

   protected void zaa(Field<?, ?> var1, String var2, Map<String, String> var3) {
      throw new UnsupportedOperationException("String map not supported");
   }

   public final <O> void zaa(Field<BigDecimal, O> var1, BigDecimal var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zaa(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<BigInteger, O> var1, BigInteger var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zaa(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<ArrayList<Integer>, O> var1, ArrayList<Integer> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zaa(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<Map<String, String>, O> var1, Map<String, String> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zaa(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<Boolean, O> var1, boolean var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.setBooleanInternal(var1, var1.zapv, var2);
      }
   }

   public final <O> void zaa(Field<byte[], O> var1, byte[] var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.setDecodedBytesInternal(var1, var1.zapv, var2);
      }
   }

   protected void zab(Field<?, ?> var1, String var2, ArrayList<BigInteger> var3) {
      throw new UnsupportedOperationException("BigInteger list not supported");
   }

   public final <O> void zab(Field<ArrayList<BigInteger>, O> var1, ArrayList<BigInteger> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zab(var1, var1.zapv, var2);
      }
   }

   protected void zac(Field<?, ?> var1, String var2, ArrayList<Long> var3) {
      throw new UnsupportedOperationException("Long list not supported");
   }

   public final <O> void zac(Field<ArrayList<Long>, O> var1, ArrayList<Long> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zac(var1, var1.zapv, var2);
      }
   }

   protected void zad(Field<?, ?> var1, String var2, ArrayList<Float> var3) {
      throw new UnsupportedOperationException("Float list not supported");
   }

   public final <O> void zad(Field<ArrayList<Float>, O> var1, ArrayList<Float> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zad(var1, var1.zapv, var2);
      }
   }

   protected void zae(Field<?, ?> var1, String var2, ArrayList<Double> var3) {
      throw new UnsupportedOperationException("Double list not supported");
   }

   public final <O> void zae(Field<ArrayList<Double>, O> var1, ArrayList<Double> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zae(var1, var1.zapv, var2);
      }
   }

   protected void zaf(Field<?, ?> var1, String var2, ArrayList<BigDecimal> var3) {
      throw new UnsupportedOperationException("BigDecimal list not supported");
   }

   public final <O> void zaf(Field<ArrayList<BigDecimal>, O> var1, ArrayList<BigDecimal> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zaf(var1, var1.zapv, var2);
      }
   }

   protected void zag(Field<?, ?> var1, String var2, ArrayList<Boolean> var3) {
      throw new UnsupportedOperationException("Boolean list not supported");
   }

   public final <O> void zag(Field<ArrayList<Boolean>, O> var1, ArrayList<Boolean> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.zag(var1, var1.zapv, var2);
      }
   }

   public final <O> void zah(Field<ArrayList<String>, O> var1, ArrayList<String> var2) {
      if (var1.zaqa != null) {
         this.zaa((Field)var1, (Object)var2);
      } else {
         this.setStringsInternal(var1, var1.zapv, var2);
      }
   }

   public static class Field<I, O> extends AbstractSafeParcelable {
      public static final zai CREATOR = new zai();
      private final int zalf;
      protected final int zapr;
      protected final boolean zaps;
      protected final int zapt;
      protected final boolean zapu;
      protected final String zapv;
      protected final int zapw;
      protected final Class<? extends FastJsonResponse> zapx;
      private final String zapy;
      private zak zapz;
      private FieldConverter<I, O> zaqa;

      Field(int var1, int var2, boolean var3, int var4, boolean var5, String var6, int var7, String var8, com.google.android.gms.common.server.converter.zaa var9) {
         this.zalf = var1;
         this.zapr = var2;
         this.zaps = var3;
         this.zapt = var4;
         this.zapu = var5;
         this.zapv = var6;
         this.zapw = var7;
         if (var8 == null) {
            this.zapx = null;
            this.zapy = null;
         } else {
            this.zapx = SafeParcelResponse.class;
            this.zapy = var8;
         }

         if (var9 == null) {
            this.zaqa = null;
         } else {
            this.zaqa = var9.zaci();
         }
      }

      private Field(int var1, boolean var2, int var3, boolean var4, String var5, int var6, Class<? extends FastJsonResponse> var7, FieldConverter<I, O> var8) {
         this.zalf = 1;
         this.zapr = var1;
         this.zaps = var2;
         this.zapt = var3;
         this.zapu = var4;
         this.zapv = var5;
         this.zapw = var6;
         this.zapx = var7;
         if (var7 == null) {
            this.zapy = null;
         } else {
            this.zapy = var7.getCanonicalName();
         }

         this.zaqa = var8;
      }

      public static Field<byte[], byte[]> forBase64(String var0, int var1) {
         return new Field(8, false, 8, false, var0, var1, (Class)null, (FieldConverter)null);
      }

      public static Field<Boolean, Boolean> forBoolean(String var0, int var1) {
         return new Field(6, false, 6, false, var0, var1, (Class)null, (FieldConverter)null);
      }

      public static <T extends FastJsonResponse> Field<T, T> forConcreteType(String var0, int var1, Class<T> var2) {
         return new Field(11, false, 11, false, var0, var1, var2, (FieldConverter)null);
      }

      public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> forConcreteTypeArray(String var0, int var1, Class<T> var2) {
         return new Field(11, true, 11, true, var0, var1, var2, (FieldConverter)null);
      }

      public static Field<Double, Double> forDouble(String var0, int var1) {
         return new Field(4, false, 4, false, var0, var1, (Class)null, (FieldConverter)null);
      }

      public static Field<Float, Float> forFloat(String var0, int var1) {
         return new Field(3, false, 3, false, var0, var1, (Class)null, (FieldConverter)null);
      }

      public static Field<Integer, Integer> forInteger(String var0, int var1) {
         return new Field(0, false, 0, false, var0, var1, (Class)null, (FieldConverter)null);
      }

      public static Field<Long, Long> forLong(String var0, int var1) {
         return new Field(2, false, 2, false, var0, var1, (Class)null, (FieldConverter)null);
      }

      public static Field<String, String> forString(String var0, int var1) {
         return new Field(7, false, 7, false, var0, var1, (Class)null, (FieldConverter)null);
      }

      public static Field<ArrayList<String>, ArrayList<String>> forStrings(String var0, int var1) {
         return new Field(7, true, 7, true, var0, var1, (Class)null, (FieldConverter)null);
      }

      public static Field withConverter(String var0, int var1, FieldConverter<?, ?> var2, boolean var3) {
         return new Field(var2.zacj(), var3, var2.zack(), false, var0, var1, (Class)null, var2);
      }

      private final String zacm() {
         String var2 = this.zapy;
         String var1 = var2;
         if (var2 == null) {
            var1 = null;
         }

         return var1;
      }

      private final com.google.android.gms.common.server.converter.zaa zaco() {
         FieldConverter var1 = this.zaqa;
         return var1 == null ? null : com.google.android.gms.common.server.converter.zaa.zaa(var1);
      }

      public final O convert(I var1) {
         return this.zaqa.convert(var1);
      }

      public final I convertBack(O var1) {
         return this.zaqa.convertBack(var1);
      }

      public int getSafeParcelableFieldId() {
         return this.zapw;
      }

      public String toString() {
         Objects.ToStringHelper var1 = Objects.toStringHelper(this).add("versionCode", this.zalf).add("typeIn", this.zapr).add("typeInArray", this.zaps).add("typeOut", this.zapt).add("typeOutArray", this.zapu).add("outputFieldName", this.zapv).add("safeParcelFieldId", this.zapw).add("concreteTypeName", this.zacm());
         Class var2 = this.zapx;
         if (var2 != null) {
            var1.add("concreteType.class", var2.getCanonicalName());
         }

         FieldConverter var3 = this.zaqa;
         if (var3 != null) {
            var1.add("converterName", var3.getClass().getCanonicalName());
         }

         return var1.toString();
      }

      public void writeToParcel(Parcel var1, int var2) {
         int var3 = SafeParcelWriter.beginObjectHeader(var1);
         SafeParcelWriter.writeInt(var1, 1, this.zalf);
         SafeParcelWriter.writeInt(var1, 2, this.zapr);
         SafeParcelWriter.writeBoolean(var1, 3, this.zaps);
         SafeParcelWriter.writeInt(var1, 4, this.zapt);
         SafeParcelWriter.writeBoolean(var1, 5, this.zapu);
         SafeParcelWriter.writeString(var1, 6, this.zapv, false);
         SafeParcelWriter.writeInt(var1, 7, this.getSafeParcelableFieldId());
         SafeParcelWriter.writeString(var1, 8, this.zacm(), false);
         SafeParcelWriter.writeParcelable(var1, 9, this.zaco(), var2, false);
         SafeParcelWriter.finishObjectHeader(var1, var3);
      }

      public final void zaa(zak var1) {
         this.zapz = var1;
      }

      public final Field<I, O> zacl() {
         return new Field(this.zalf, this.zapr, this.zaps, this.zapt, this.zapu, this.zapv, this.zapw, this.zapy, this.zaco());
      }

      public final boolean zacn() {
         return this.zaqa != null;
      }

      public final FastJsonResponse zacp() throws InstantiationException, IllegalAccessException {
         Class var1 = this.zapx;
         if (var1 == SafeParcelResponse.class) {
            Preconditions.checkNotNull(this.zapz, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.zapz, this.zapy);
         } else {
            return (FastJsonResponse)var1.newInstance();
         }
      }

      public final Map<String, Field<?, ?>> zacq() {
         Preconditions.checkNotNull(this.zapy);
         Preconditions.checkNotNull(this.zapz);
         return this.zapz.zai(this.zapy);
      }
   }

   public interface FieldConverter<I, O> {
      O convert(I var1);

      I convertBack(O var1);

      int zacj();

      int zack();
   }
}
