package net.bytebuddy.dynamic.scaffold;

import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.jar.asm.ClassReader;
import net.bytebuddy.jar.asm.ClassWriter;
import net.bytebuddy.pool.TypePool;

public interface ClassWriterStrategy {
   ClassWriter resolve(int var1, TypePool var2);

   ClassWriter resolve(int var1, TypePool var2, ClassReader var3);

   public static enum Default implements ClassWriterStrategy {
      private static final Default[] $VALUES;
      CONSTANT_POOL_DISCARDING,
      CONSTANT_POOL_RETAINING;

      static {
         Default var0 = new Default("CONSTANT_POOL_RETAINING", 0) {
            public ClassWriter resolve(int var1, TypePool var2, ClassReader var3) {
               return new FrameComputingClassWriter(var3, var1, var2);
            }
         };
         CONSTANT_POOL_RETAINING = var0;
         Default var1 = new Default("CONSTANT_POOL_DISCARDING", 1) {
            public ClassWriter resolve(int var1, TypePool var2, ClassReader var3) {
               return this.resolve(var1, var2);
            }
         };
         CONSTANT_POOL_DISCARDING = var1;
         $VALUES = new Default[]{var0, var1};
      }

      private Default() {
      }

      // $FF: synthetic method
      Default(Object var3) {
         this();
      }

      public ClassWriter resolve(int var1, TypePool var2) {
         return new FrameComputingClassWriter(var1, var2);
      }
   }

   public static class FrameComputingClassWriter extends ClassWriter {
      private final TypePool typePool;

      public FrameComputingClassWriter(int var1, TypePool var2) {
         super(var1);
         this.typePool = var2;
      }

      public FrameComputingClassWriter(ClassReader var1, int var2, TypePool var3) {
         super(var1, var2);
         this.typePool = var3;
      }

      protected String getCommonSuperClass(String var1, String var2) {
         TypeDescription var4 = this.typePool.describe(var1.replace('/', '.')).resolve();
         TypeDescription var3 = this.typePool.describe(var2.replace('/', '.')).resolve();
         if (var4.isAssignableFrom(var3)) {
            return var4.getInternalName();
         } else if (var4.isAssignableTo(var3)) {
            return var3.getInternalName();
         } else if (!var4.isInterface() && !var3.isInterface()) {
            TypeDescription var6;
            do {
               TypeDescription.Generic var5 = var4.getSuperClass();
               if (var5 == null) {
                  return TypeDescription.ForLoadedType.of(Object.class).getInternalName();
               }

               var6 = var5.asErasure();
               var4 = var6;
            } while(!var6.isAssignableFrom(var3));

            return var6.getInternalName();
         } else {
            return TypeDescription.ForLoadedType.of(Object.class).getInternalName();
         }
      }
   }
}
