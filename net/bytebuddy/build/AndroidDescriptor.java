package net.bytebuddy.build;

import net.bytebuddy.description.type.TypeDescription;

public interface AndroidDescriptor {
   TypeScope getTypeScope(TypeDescription var1);

   public static enum Trivial implements AndroidDescriptor {
      private static final Trivial[] $VALUES;
      EXTERNAL,
      LOCAL;

      private final TypeScope typeScope;

      static {
         Trivial var1 = new Trivial("LOCAL", 0, AndroidDescriptor.TypeScope.LOCAL);
         LOCAL = var1;
         Trivial var0 = new Trivial("EXTERNAL", 1, AndroidDescriptor.TypeScope.EXTERNAL);
         EXTERNAL = var0;
         $VALUES = new Trivial[]{var1, var0};
      }

      private Trivial(TypeScope var3) {
         this.typeScope = var3;
      }

      public TypeScope getTypeScope(TypeDescription var1) {
         return this.typeScope;
      }
   }

   public static enum TypeScope {
      private static final TypeScope[] $VALUES;
      EXTERNAL,
      LOCAL;

      static {
         TypeScope var0 = new TypeScope("LOCAL", 0);
         LOCAL = var0;
         TypeScope var1 = new TypeScope("EXTERNAL", 1);
         EXTERNAL = var1;
         $VALUES = new TypeScope[]{var0, var1};
      }
   }
}
