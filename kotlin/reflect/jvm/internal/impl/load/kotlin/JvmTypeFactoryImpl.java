package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt;

final class JvmTypeFactoryImpl implements JvmTypeFactory<JvmType> {
   public static final JvmTypeFactoryImpl INSTANCE = new JvmTypeFactoryImpl();

   private JvmTypeFactoryImpl() {
   }

   public JvmType boxType(JvmType var1) {
      Intrinsics.checkNotNullParameter(var1, "possiblyPrimitiveType");
      JvmType var2 = var1;
      if (var1 instanceof JvmType.Primitive) {
         JvmType.Primitive var3 = (JvmType.Primitive)var1;
         var2 = var1;
         if (var3.getJvmPrimitiveType() != null) {
            String var4 = JvmClassName.byFqNameWithoutInnerClasses(var3.getJvmPrimitiveType().getWrapperFqName()).getInternalName();
            Intrinsics.checkNotNullExpressionValue(var4, "byFqNameWithoutInnerClas…apperFqName).internalName");
            var2 = (JvmType)this.createObjectType(var4);
         }
      }

      return var2;
   }

   public JvmType createFromString(String var1) {
      Intrinsics.checkNotNullParameter(var1, "representation");
      CharSequence var7 = (CharSequence)var1;
      var7.length();
      char var5 = var1.charAt(0);
      JvmPrimitiveType[] var8 = JvmPrimitiveType.values();
      int var4 = var8.length;
      int var2 = 0;

      JvmPrimitiveType var6;
      while(true) {
         if (var2 >= var4) {
            var6 = null;
            break;
         }

         var6 = var8[var2];
         boolean var3;
         if (var6.getDesc().charAt(0) == var5) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            break;
         }

         ++var2;
      }

      if (var6 != null) {
         return (JvmType)(new JvmType.Primitive(var6));
      } else {
         JvmType var9;
         if (var5 == 'V') {
            var9 = (JvmType)(new JvmType.Primitive((JvmPrimitiveType)null));
         } else if (var5 == '[') {
            var1 = var1.substring(1);
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
            var9 = (JvmType)(new JvmType.Array(this.createFromString(var1)));
         } else {
            if (var5 == 'L') {
               StringsKt.endsWith$default(var7, ';', false, 2, (Object)null);
            }

            var1 = var1.substring(1, var1.length() - 1);
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
            var9 = (JvmType)(new JvmType.Object(var1));
         }

         return var9;
      }
   }

   public JvmType.Object createObjectType(String var1) {
      Intrinsics.checkNotNullParameter(var1, "internalName");
      return new JvmType.Object(var1);
   }

   public JvmType createPrimitiveType(PrimitiveType var1) {
      Intrinsics.checkNotNullParameter(var1, "primitiveType");
      JvmType var2;
      switch (JvmTypeFactoryImpl.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()]) {
         case 1:
            var2 = (JvmType)JvmType.Companion.getBOOLEAN$descriptors_jvm();
            break;
         case 2:
            var2 = (JvmType)JvmType.Companion.getCHAR$descriptors_jvm();
            break;
         case 3:
            var2 = (JvmType)JvmType.Companion.getBYTE$descriptors_jvm();
            break;
         case 4:
            var2 = (JvmType)JvmType.Companion.getSHORT$descriptors_jvm();
            break;
         case 5:
            var2 = (JvmType)JvmType.Companion.getINT$descriptors_jvm();
            break;
         case 6:
            var2 = (JvmType)JvmType.Companion.getFLOAT$descriptors_jvm();
            break;
         case 7:
            var2 = (JvmType)JvmType.Companion.getLONG$descriptors_jvm();
            break;
         case 8:
            var2 = (JvmType)JvmType.Companion.getDOUBLE$descriptors_jvm();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var2;
   }

   public JvmType getJavaLangClassType() {
      return (JvmType)this.createObjectType("java/lang/Class");
   }

   public String toString(JvmType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      StringBuilder var2;
      String var3;
      if (var1 instanceof JvmType.Array) {
         var2 = new StringBuilder();
         var2.append('[');
         var2.append(this.toString(((JvmType.Array)var1).getElementType()));
         var3 = var2.toString();
      } else if (var1 instanceof JvmType.Primitive) {
         JvmPrimitiveType var4 = ((JvmType.Primitive)var1).getJvmPrimitiveType();
         if (var4 != null) {
            String var5 = var4.getDesc();
            var3 = var5;
            if (var5 != null) {
               return var3;
            }
         }

         var3 = "V";
      } else {
         if (!(var1 instanceof JvmType.Object)) {
            throw new NoWhenBranchMatchedException();
         }

         var2 = new StringBuilder();
         var2.append('L');
         var2.append(((JvmType.Object)var1).getInternalName());
         var2.append(';');
         var3 = var2.toString();
      }

      return var3;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[PrimitiveType.values().length];
         var0[PrimitiveType.BOOLEAN.ordinal()] = 1;
         var0[PrimitiveType.CHAR.ordinal()] = 2;
         var0[PrimitiveType.BYTE.ordinal()] = 3;
         var0[PrimitiveType.SHORT.ordinal()] = 4;
         var0[PrimitiveType.INT.ordinal()] = 5;
         var0[PrimitiveType.FLOAT.ordinal()] = 6;
         var0[PrimitiveType.LONG.ordinal()] = 7;
         var0[PrimitiveType.DOUBLE.ordinal()] = 8;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
