package net.bytebuddy.dynamic.scaffold;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface TypeInitializer extends ByteCodeAppender {
   TypeInitializer expandWith(ByteCodeAppender var1);

   boolean isDefined();

   TypeWriter.MethodPool.Record wrap(TypeWriter.MethodPool.Record var1);

   public interface Drain {
      void apply(ClassVisitor var1, TypeInitializer var2, Implementation.Context var3);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Default implements Drain {
         protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
         protected final TypeDescription instrumentedType;
         protected final TypeWriter.MethodPool methodPool;

         public Default(TypeDescription var1, TypeWriter.MethodPool var2, AnnotationValueFilter.Factory var3) {
            this.instrumentedType = var1;
            this.methodPool = var2;
            this.annotationValueFilterFactory = var3;
         }

         public void apply(ClassVisitor var1, TypeInitializer var2, Implementation.Context var3) {
            var2.wrap(this.methodPool.target(new MethodDescription.Latent.TypeInitializer(this.instrumentedType))).apply(var1, var3, this.annotationValueFilterFactory);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.instrumentedType;
               Default var3 = (Default)var1;
               if (!var2.equals(var3.instrumentedType)) {
                  return false;
               } else if (!this.methodPool.equals(var3.methodPool)) {
                  return false;
               } else {
                  return this.annotationValueFilterFactory.equals(var3.annotationValueFilterFactory);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.methodPool.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode();
         }
      }
   }

   public static enum None implements TypeInitializer {
      private static final None[] $VALUES;
      INSTANCE;

      static {
         None var0 = new None("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new None[]{var0};
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         return ByteCodeAppender.Size.ZERO;
      }

      public TypeInitializer expandWith(ByteCodeAppender var1) {
         return new Simple(var1);
      }

      public boolean isDefined() {
         return false;
      }

      public TypeWriter.MethodPool.Record wrap(TypeWriter.MethodPool.Record var1) {
         return var1;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Simple implements TypeInitializer {
      private final ByteCodeAppender byteCodeAppender;

      public Simple(ByteCodeAppender var1) {
         this.byteCodeAppender = var1;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         return this.byteCodeAppender.apply(var1, var2, var3);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.byteCodeAppender.equals(((Simple)var1).byteCodeAppender);
         }
      }

      public TypeInitializer expandWith(ByteCodeAppender var1) {
         return new Simple(new ByteCodeAppender.Compound(new ByteCodeAppender[]{this.byteCodeAppender, var1}));
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.byteCodeAppender.hashCode();
      }

      public boolean isDefined() {
         return true;
      }

      public TypeWriter.MethodPool.Record wrap(TypeWriter.MethodPool.Record var1) {
         return var1.prepend(this.byteCodeAppender);
      }
   }
}
