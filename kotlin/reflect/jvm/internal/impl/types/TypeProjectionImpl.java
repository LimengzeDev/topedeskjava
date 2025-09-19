package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class TypeProjectionImpl extends TypeProjectionBase {
   private final Variance projection;
   private final KotlinType type;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 4 && var0 != 5) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 4 && var0 != 5) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 2:
         case 3:
            var3[0] = "type";
            break;
         case 4:
         case 5:
            var3[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
            break;
         case 6:
            var3[0] = "kotlinTypeRefiner";
            break;
         default:
            var3[0] = "projection";
      }

      if (var0 != 4) {
         if (var0 != 5) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
         } else {
            var3[1] = "getType";
         }
      } else {
         var3[1] = "getProjectionKind";
      }

      if (var0 != 3) {
         if (var0 != 4 && var0 != 5) {
            if (var0 != 6) {
               var3[2] = "<init>";
            } else {
               var3[2] = "refine";
            }
         }
      } else {
         var3[2] = "replaceType";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 4 && var0 != 5) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public TypeProjectionImpl(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      this(Variance.INVARIANT, var1);
   }

   public TypeProjectionImpl(Variance var1, KotlinType var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super();
      this.projection = var1;
      this.type = var2;
   }

   public Variance getProjectionKind() {
      Variance var1 = this.projection;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public KotlinType getType() {
      KotlinType var1 = this.type;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public boolean isStarProjection() {
      return false;
   }

   public TypeProjection refine(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return new TypeProjectionImpl(this.projection, var1.refineType(this.type));
   }
}
