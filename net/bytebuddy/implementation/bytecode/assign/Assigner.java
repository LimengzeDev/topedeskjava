package net.bytebuddy.implementation.bytecode.assign;

import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.primitive.PrimitiveTypeAwareAssigner;
import net.bytebuddy.implementation.bytecode.assign.primitive.VoidAwareAssigner;
import net.bytebuddy.implementation.bytecode.assign.reference.GenericTypeAwareAssigner;
import net.bytebuddy.implementation.bytecode.assign.reference.ReferenceTypeAwareAssigner;

public interface Assigner {
   Assigner DEFAULT = new VoidAwareAssigner(new PrimitiveTypeAwareAssigner(ReferenceTypeAwareAssigner.INSTANCE));
   Assigner GENERICS_AWARE = new VoidAwareAssigner(new PrimitiveTypeAwareAssigner(GenericTypeAwareAssigner.INSTANCE));

   StackManipulation assign(TypeDescription.Generic var1, TypeDescription.Generic var2, Typing var3);

   public static enum EqualTypesOnly implements Assigner {
      private static final EqualTypesOnly[] $VALUES;
      ERASURE,
      GENERIC;

      static {
         EqualTypesOnly var0 = new EqualTypesOnly("GENERIC", 0) {
            public StackManipulation assign(TypeDescription.Generic var1, TypeDescription.Generic var2, Typing var3) {
               Object var4;
               if (var1.equals(var2)) {
                  var4 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var4 = StackManipulation.Illegal.INSTANCE;
               }

               return (StackManipulation)var4;
            }
         };
         GENERIC = var0;
         EqualTypesOnly var1 = new EqualTypesOnly("ERASURE", 1) {
            public StackManipulation assign(TypeDescription.Generic var1, TypeDescription.Generic var2, Typing var3) {
               Object var4;
               if (var1.asErasure().equals(var2.asErasure())) {
                  var4 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var4 = StackManipulation.Illegal.INSTANCE;
               }

               return (StackManipulation)var4;
            }
         };
         ERASURE = var1;
         $VALUES = new EqualTypesOnly[]{var0, var1};
      }

      private EqualTypesOnly() {
      }

      // $FF: synthetic method
      EqualTypesOnly(Object var3) {
         this();
      }
   }

   public static enum Refusing implements Assigner {
      private static final Refusing[] $VALUES;
      INSTANCE;

      static {
         Refusing var0 = new Refusing("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Refusing[]{var0};
      }

      public StackManipulation assign(TypeDescription.Generic var1, TypeDescription.Generic var2, Typing var3) {
         return StackManipulation.Illegal.INSTANCE;
      }
   }

   public static enum Typing {
      private static final Typing[] $VALUES;
      DYNAMIC,
      STATIC;

      private final boolean dynamic;

      static {
         Typing var0 = new Typing("STATIC", 0, false);
         STATIC = var0;
         Typing var1 = new Typing("DYNAMIC", 1, true);
         DYNAMIC = var1;
         $VALUES = new Typing[]{var0, var1};
      }

      private Typing(boolean var3) {
         this.dynamic = var3;
      }

      public static Typing of(boolean var0) {
         Typing var1;
         if (var0) {
            var1 = DYNAMIC;
         } else {
            var1 = STATIC;
         }

         return var1;
      }

      public boolean isDynamic() {
         return this.dynamic;
      }
   }
}
