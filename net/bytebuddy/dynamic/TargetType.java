package net.bytebuddy.dynamic;

import net.bytebuddy.description.type.TypeDescription;

public final class TargetType {
   public static final TypeDescription DESCRIPTION = TypeDescription.ForLoadedType.of(TargetType.class);

   private TargetType() {
      throw new UnsupportedOperationException("This class only serves as a marker type and should not be instantiated");
   }

   public static TypeDescription resolve(TypeDescription var0, TypeDescription var1) {
      int var2 = 0;

      TypeDescription var3;
      for(var3 = var0; var3.isArray(); ++var2) {
         var3 = var3.getComponentType();
      }

      if (var3.represents(TargetType.class)) {
         var0 = TypeDescription.ArrayProjection.of(var1, var2);
      }

      return var0;
   }
}
