package net.bytebuddy.implementation.bind;

import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum ArgumentTypeResolver implements MethodDelegationBinder.AmbiguityResolver {
   private static final ArgumentTypeResolver[] $VALUES;
   INSTANCE;

   static {
      ArgumentTypeResolver var0 = new ArgumentTypeResolver("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new ArgumentTypeResolver[]{var0};
   }

   private static MethodDelegationBinder.AmbiguityResolver.Resolution resolveByScore(int var0) {
      if (var0 == 0) {
         return MethodDelegationBinder.AmbiguityResolver.Resolution.AMBIGUOUS;
      } else {
         return var0 > 0 ? MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT : MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT;
      }
   }

   private static MethodDelegationBinder.AmbiguityResolver.Resolution resolveRivalBinding(TypeDescription var0, int var1, MethodDelegationBinder.MethodBinding var2, int var3, MethodDelegationBinder.MethodBinding var4) {
      TypeDescription var6 = ((ParameterDescription)var2.getTarget().getParameters().get(var1)).getType().asErasure();
      TypeDescription var7 = ((ParameterDescription)var4.getTarget().getParameters().get(var3)).getType().asErasure();
      if (!var6.equals(var7)) {
         if (var6.isPrimitive() && var7.isPrimitive()) {
            return ArgumentTypeResolver.PrimitiveTypePrecedence.forPrimitive(var6).resolve(ArgumentTypeResolver.PrimitiveTypePrecedence.forPrimitive(var7));
         } else {
            MethodDelegationBinder.AmbiguityResolver.Resolution var5;
            if (var6.isPrimitive()) {
               if (var0.isPrimitive()) {
                  var5 = MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT;
               } else {
                  var5 = MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT;
               }

               return var5;
            } else if (var7.isPrimitive()) {
               if (var0.isPrimitive()) {
                  var5 = MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT;
               } else {
                  var5 = MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT;
               }

               return var5;
            } else if (var6.isAssignableFrom(var7)) {
               return MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT;
            } else {
               return var7.isAssignableFrom(var6) ? MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT : MethodDelegationBinder.AmbiguityResolver.Resolution.AMBIGUOUS;
            }
         }
      } else {
         return MethodDelegationBinder.AmbiguityResolver.Resolution.UNKNOWN;
      }
   }

   public MethodDelegationBinder.AmbiguityResolver.Resolution resolve(MethodDescription var1, MethodDelegationBinder.MethodBinding var2, MethodDelegationBinder.MethodBinding var3) {
      MethodDelegationBinder.AmbiguityResolver.Resolution var9 = MethodDelegationBinder.AmbiguityResolver.Resolution.UNKNOWN;
      ParameterList var10 = var1.getParameters();
      int var6 = 0;
      int var5 = 0;
      int var4 = 0;

      int var8;
      MethodDelegationBinder.AmbiguityResolver.Resolution var13;
      for(var13 = var9; var6 < var10.size(); var4 = var8) {
         ParameterIndexToken var11 = new ParameterIndexToken(var6);
         Integer var15 = var2.getTargetParameterIndex(var11);
         Integer var12 = var3.getTargetParameterIndex(var11);
         int var7;
         if (var15 != null && var12 != null) {
            var9 = var13.merge(resolveRivalBinding(((ParameterDescription)var10.get(var6)).getType().asErasure(), var15, var2, var12, var3));
            var7 = var5;
            var8 = var4;
         } else if (var15 != null) {
            var7 = var5 + 1;
            var9 = var13;
            var8 = var4;
         } else {
            var9 = var13;
            var7 = var5;
            var8 = var4;
            if (var12 != null) {
               var8 = var4 + 1;
               var7 = var5;
               var9 = var13;
            }
         }

         ++var6;
         var13 = var9;
         var5 = var7;
      }

      MethodDelegationBinder.AmbiguityResolver.Resolution var14 = var13;
      if (var13 == MethodDelegationBinder.AmbiguityResolver.Resolution.UNKNOWN) {
         var14 = resolveByScore(var5 - var4);
      }

      return var14;
   }

   public static class ParameterIndexToken {
      private final int parameterIndex;

      public ParameterIndexToken(int var1) {
         this.parameterIndex = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            ParameterIndexToken var3 = (ParameterIndexToken)var1;
            if (this.parameterIndex != var3.parameterIndex) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.parameterIndex;
      }
   }

   protected static enum PrimitiveTypePrecedence {
      private static final PrimitiveTypePrecedence[] $VALUES;
      BOOLEAN,
      BYTE,
      CHARACTER,
      DOUBLE,
      FLOAT,
      INTEGER,
      LONG,
      SHORT;

      private final int score;

      static {
         PrimitiveTypePrecedence var0 = new PrimitiveTypePrecedence("BOOLEAN", 0, 0);
         BOOLEAN = var0;
         PrimitiveTypePrecedence var2 = new PrimitiveTypePrecedence("BYTE", 1, 1);
         BYTE = var2;
         PrimitiveTypePrecedence var1 = new PrimitiveTypePrecedence("SHORT", 2, 2);
         SHORT = var1;
         PrimitiveTypePrecedence var6 = new PrimitiveTypePrecedence("INTEGER", 3, 3);
         INTEGER = var6;
         PrimitiveTypePrecedence var3 = new PrimitiveTypePrecedence("CHARACTER", 4, 4);
         CHARACTER = var3;
         PrimitiveTypePrecedence var5 = new PrimitiveTypePrecedence("LONG", 5, 5);
         LONG = var5;
         PrimitiveTypePrecedence var7 = new PrimitiveTypePrecedence("FLOAT", 6, 6);
         FLOAT = var7;
         PrimitiveTypePrecedence var4 = new PrimitiveTypePrecedence("DOUBLE", 7, 7);
         DOUBLE = var4;
         $VALUES = new PrimitiveTypePrecedence[]{var0, var2, var1, var6, var3, var5, var7, var4};
      }

      private PrimitiveTypePrecedence(int var3) {
         this.score = var3;
      }

      public static PrimitiveTypePrecedence forPrimitive(TypeDescription var0) {
         if (var0.represents(Boolean.TYPE)) {
            return BOOLEAN;
         } else if (var0.represents(Byte.TYPE)) {
            return BYTE;
         } else if (var0.represents(Short.TYPE)) {
            return SHORT;
         } else if (var0.represents(Integer.TYPE)) {
            return INTEGER;
         } else if (var0.represents(Character.TYPE)) {
            return CHARACTER;
         } else if (var0.represents(Long.TYPE)) {
            return LONG;
         } else if (var0.represents(Float.TYPE)) {
            return FLOAT;
         } else if (var0.represents(Double.TYPE)) {
            return DOUBLE;
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Not a non-void, primitive type ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public MethodDelegationBinder.AmbiguityResolver.Resolution resolve(PrimitiveTypePrecedence var1) {
         int var3 = this.score;
         int var2 = var1.score;
         if (var3 - var2 == 0) {
            return MethodDelegationBinder.AmbiguityResolver.Resolution.UNKNOWN;
         } else {
            return var3 - var2 > 0 ? MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT : MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT;
         }
      }
   }
}
