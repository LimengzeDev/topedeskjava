package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class TypeCheckingProcedure {
   static final boolean $assertionsDisabled = false;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 7 && var0 != 10) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 7 && var0 != 10) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 3:
         case 18:
         case 20:
            var3[0] = "supertype";
            break;
         case 2:
         case 17:
         case 19:
         default:
            var3[0] = "subtype";
            break;
         case 4:
            var3[0] = "typeCheckingProcedureCallbacks";
            break;
         case 5:
         case 8:
         case 23:
            var3[0] = "parameter";
            break;
         case 6:
         case 9:
            var3[0] = "argument";
            break;
         case 7:
         case 10:
            var3[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
            break;
         case 11:
            var3[0] = "type1";
            break;
         case 12:
            var3[0] = "type2";
            break;
         case 13:
            var3[0] = "typeParameter";
            break;
         case 14:
            var3[0] = "typeArgument";
            break;
         case 15:
            var3[0] = "typeParameterVariance";
            break;
         case 16:
            var3[0] = "typeArgumentVariance";
            break;
         case 21:
            var3[0] = "subtypeArgumentProjection";
            break;
         case 22:
            var3[0] = "supertypeArgumentProjection";
      }

      if (var0 != 7) {
         if (var0 != 10) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
         } else {
            var3[1] = "getInType";
         }
      } else {
         var3[1] = "getOutType";
      }

      switch (var0) {
         case 5:
         case 6:
            var3[2] = "getOutType";
         case 7:
         case 10:
            break;
         case 8:
         case 9:
            var3[2] = "getInType";
            break;
         case 11:
         case 12:
            var3[2] = "equalTypes";
            break;
         case 13:
         case 14:
         case 15:
         case 16:
            var3[2] = "getEffectiveProjectionKind";
            break;
         case 17:
         case 18:
            var3[2] = "isSubtypeOf";
            break;
         case 19:
         case 20:
            var3[2] = "checkSubtypeForTheSameConstructor";
            break;
         case 21:
         case 22:
         case 23:
            var3[2] = "capture";
            break;
         default:
            var3[2] = "findCorrespondingSupertype";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 7 && var0 != 10) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public static KotlinType findCorrespondingSupertype(KotlinType var0, KotlinType var1) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return findCorrespondingSupertype(var0, var1, new TypeCheckerProcedureCallbacksImpl());
   }

   public static KotlinType findCorrespondingSupertype(KotlinType var0, KotlinType var1, TypeCheckingProcedureCallbacks var2) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      return UtilsKt.findCorrespondingSupertype(var0, var1, var2);
   }
}
