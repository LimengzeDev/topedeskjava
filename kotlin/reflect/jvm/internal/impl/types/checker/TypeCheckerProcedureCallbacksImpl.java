package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

class TypeCheckerProcedureCallbacksImpl implements TypeCheckingProcedureCallbacks {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[3];
      switch (var0) {
         case 1:
         case 4:
            var1[0] = "b";
            break;
         case 2:
         case 7:
            var1[0] = "typeCheckingProcedure";
            break;
         case 3:
         default:
            var1[0] = "a";
            break;
         case 5:
         case 10:
            var1[0] = "subtype";
            break;
         case 6:
         case 11:
            var1[0] = "supertype";
            break;
         case 8:
            var1[0] = "type";
            break;
         case 9:
            var1[0] = "typeProjection";
      }

      var1[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
      switch (var0) {
         case 3:
         case 4:
            var1[2] = "assertEqualTypeConstructors";
            break;
         case 5:
         case 6:
         case 7:
            var1[2] = "assertSubtype";
            break;
         case 8:
         case 9:
            var1[2] = "capture";
            break;
         case 10:
         case 11:
            var1[2] = "noCorrespondingSupertype";
            break;
         default:
            var1[2] = "assertEqualTypes";
      }

      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   public boolean assertEqualTypeConstructors(TypeConstructor var1, TypeConstructor var2) {
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      return var1.equals(var2);
   }
}
