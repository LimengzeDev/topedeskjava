package net.bytebuddy.asm;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.ConstantDynamic;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.RecordComponentVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.jar.asm.TypePath;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class TypeReferenceAdjustment extends AsmVisitorWrapper.AbstractBase {
   private final ElementMatcher.Junction<? super TypeDescription> filter;
   private final boolean strict;

   protected TypeReferenceAdjustment(boolean var1, ElementMatcher.Junction<? super TypeDescription> var2) {
      this.strict = var1;
      this.filter = var2;
   }

   public static TypeReferenceAdjustment relaxed() {
      return new TypeReferenceAdjustment(false, ElementMatchers.none());
   }

   public static TypeReferenceAdjustment strict() {
      return new TypeReferenceAdjustment(true, ElementMatchers.none());
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         boolean var2 = this.strict;
         TypeReferenceAdjustment var3 = (TypeReferenceAdjustment)var1;
         if (var2 != var3.strict) {
            return false;
         } else {
            return this.filter.equals(var3.filter);
         }
      }
   }

   public TypeReferenceAdjustment filter(ElementMatcher<? super TypeDescription> var1) {
      return new TypeReferenceAdjustment(this.strict, this.filter.or(var1));
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.strict) * 31 + this.filter.hashCode();
   }

   public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
      return new TypeReferenceClassVisitor(var2, this.strict, this.filter, var4);
   }

   protected static class TypeReferenceClassVisitor extends ClassVisitor {
      @AlwaysNull
      private static final AnnotationVisitor IGNORE_ANNOTATION;
      @AlwaysNull
      private static final FieldVisitor IGNORE_FIELD;
      @AlwaysNull
      private static final MethodVisitor IGNORE_METHOD;
      private final ElementMatcher<? super TypeDescription> filter;
      private final Set<String> observedTypes;
      private final boolean strict;
      private final TypePool typePool;
      private final Set<String> visitedInnerTypes;

      protected TypeReferenceClassVisitor(ClassVisitor var1, boolean var2, ElementMatcher<? super TypeDescription> var3, TypePool var4) {
         super(OpenedClassReader.ASM_API, var1);
         this.typePool = var4;
         this.strict = var2;
         this.filter = var3;
         this.observedTypes = new HashSet();
         this.visitedInnerTypes = new HashSet();
      }

      private void observeInternalName(String var1) {
         int var2 = var1.lastIndexOf(91);
         String var3 = var1;
         if (var2 != -1) {
            var3 = var1.substring(var2 + 2, var1.length() - 1);
         }

         this.observedTypes.add(var3);
      }

      protected void resolve(Object var1) {
         if (var1 instanceof Type) {
            this.resolve((Type)var1);
         } else if (var1 instanceof Handle) {
            this.resolve((Handle)var1);
         } else if (var1 instanceof ConstantDynamic) {
            this.resolve((ConstantDynamic)var1);
         }

      }

      protected void resolve(ConstantDynamic var1) {
         Type var5 = Type.getType(var1.getDescriptor());
         this.resolve(var5.getReturnType());
         Type[] var6 = var5.getArgumentTypes();
         int var4 = var6.length;
         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < var4; ++var2) {
            this.resolve(var6[var2]);
         }

         this.resolve(var1.getBootstrapMethod());

         for(var2 = var3; var2 < var1.getBootstrapMethodArgumentCount(); ++var2) {
            this.resolve(var1.getBootstrapMethodArgument(var2));
         }

      }

      protected void resolve(Handle var1) {
         this.observedTypes.add(var1.getOwner());
         Type var4 = Type.getType(var1.getDesc());
         this.resolve(var4.getReturnType());
         Type[] var5 = var4.getArgumentTypes();
         int var3 = var5.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            this.resolve(var5[var2]);
         }

      }

      protected void resolve(Type var1) {
         Type var4 = var1;
         if (var1.getSort() == 11) {
            this.resolve(var1.getReturnType());
            Type[] var5 = var1.getArgumentTypes();
            int var3 = var5.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               this.resolve(var5[var2]);
            }
         } else {
            while(true) {
               if (var4.getSort() != 9) {
                  if (var4.getSort() == 10) {
                     this.observedTypes.add(var4.getInternalName());
                  }
                  break;
               }

               var4 = var4.getElementType();
            }
         }

      }

      public void visit(int var1, int var2, String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String[] var6) {
         if (var5 != null) {
            this.observedTypes.add(var5);
         }

         if (var6 != null) {
            this.observedTypes.addAll(Arrays.asList(var6));
         }

         super.visit(var1, var2, var3, var4, var5, var6);
      }

      @MaybeNull
      public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
         this.observedTypes.add(Type.getType(var1).getInternalName());
         AnnotationVisitor var3 = super.visitAnnotation(var1, var2);
         return (AnnotationVisitor)(var3 != null ? new TypeReferenceAnnotationVisitor(this, var3) : IGNORE_ANNOTATION);
      }

      public void visitEnd() {
         Iterator var5 = this.observedTypes.iterator();

         label78:
         while(true) {
            TypeDescription var9;
            label54:
            do {
               String var2;
               do {
                  do {
                     if (!var5.hasNext()) {
                        super.visitEnd();
                        return;
                     }

                     var2 = (String)var5.next();
                  } while(!this.visitedInnerTypes.add(var2));

                  TypePool.Resolution var3 = this.typePool.describe(var2.replace('/', '.'));
                  if (var3.isResolved()) {
                     var9 = var3.resolve();
                     continue label54;
                  }
               } while(!this.strict);

               StringBuilder var11 = new StringBuilder();
               var11.append("Could not locate type for: ");
               var11.append(var2.replace('/', '.'));
               throw new IllegalStateException(var11.toString());
            } while(this.filter.matches(var9));

            while(true) {
               label74:
               while(true) {
                  if (var9 == null || !var9.isNestedClass()) {
                     continue label78;
                  }

                  String var6 = var9.getInternalName();
                  boolean var1 = var9.isMemberType();
                  String var4 = null;
                  String var12;
                  if (var1) {
                     var12 = var9.getDeclaringType().getInternalName();
                  } else {
                     var12 = null;
                  }

                  if (!var9.isAnonymousType()) {
                     var4 = var9.getSimpleName();
                  }

                  super.visitInnerClass(var6, var12, var4, var9.getModifiers());

                  TypeDescription var13;
                  do {
                     label70: {
                        RuntimeException var10000;
                        label82: {
                           boolean var10001;
                           try {
                              var13 = var9.getEnclosingType();
                           } catch (RuntimeException var8) {
                              var10000 = var8;
                              var10001 = false;
                              break label82;
                           }

                           var9 = var13;
                           if (var13 == null) {
                              continue label74;
                           }

                           try {
                              var1 = this.visitedInnerTypes.add(var13.getInternalName());
                              break label70;
                           } catch (RuntimeException var7) {
                              var10000 = var7;
                              var10001 = false;
                           }
                        }

                        RuntimeException var10 = var10000;
                        if (this.strict) {
                           throw var10;
                        }
                        continue label78;
                     }

                     var9 = var13;
                  } while(!var1);

                  var9 = var13;
               }
            }
         }
      }

      @MaybeNull
      public FieldVisitor visitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
         FieldVisitor var6 = super.visitField(var1, var2, var3, var4, var5);
         if (var6 != null) {
            this.resolve(Type.getType(var3));
            return new TypeReferenceFieldVisitor(this, var6);
         } else {
            return IGNORE_FIELD;
         }
      }

      public void visitInnerClass(String var1, String var2, String var3, int var4) {
         this.visitedInnerTypes.add(var1);
         super.visitInnerClass(var1, var2, var3, var4);
      }

      @MaybeNull
      public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
         MethodVisitor var6 = super.visitMethod(var1, var2, var3, var4, var5);
         if (var6 != null) {
            this.resolve(Type.getType(var3));
            if (var5 != null) {
               this.observedTypes.addAll(Arrays.asList(var5));
            }

            return new TypeReferenceMethodVisitor(this, var6);
         } else {
            return IGNORE_METHOD;
         }
      }

      public void visitNestHost(String var1) {
         this.observedTypes.add(var1);
         super.visitNestHost(var1);
      }

      public void visitNestMember(String var1) {
         this.observedTypes.add(var1);
         super.visitNestMember(var1);
      }

      public void visitOuterClass(String var1, String var2, String var3) {
         this.observedTypes.add(var1);
         super.visitOuterClass(var1, var2, var3);
      }

      @MaybeNull
      public RecordComponentVisitor visitRecordComponent(String var1, String var2, @MaybeNull String var3) {
         this.observedTypes.add(Type.getType(var2).getInternalName());
         return super.visitRecordComponent(var1, var2, var3);
      }

      @MaybeNull
      public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
         this.observedTypes.add(Type.getType(var3).getInternalName());
         AnnotationVisitor var5 = super.visitTypeAnnotation(var1, var2, var3, var4);
         return (AnnotationVisitor)(var5 != null ? new TypeReferenceAnnotationVisitor(this, var5) : IGNORE_ANNOTATION);
      }

      protected class TypeReferenceAnnotationVisitor extends AnnotationVisitor {
         final TypeReferenceClassVisitor this$0;

         protected TypeReferenceAnnotationVisitor(TypeReferenceClassVisitor var1, AnnotationVisitor var2) {
            super(OpenedClassReader.ASM_API, var2);
            this.this$0 = var1;
         }

         public void visit(String var1, Object var2) {
            this.this$0.resolve(var2);
            super.visit(var1, var2);
         }

         @MaybeNull
         public AnnotationVisitor visitAnnotation(String var1, String var2) {
            this.this$0.observedTypes.add(Type.getType(var2).getInternalName());
            AnnotationVisitor var3 = super.visitAnnotation(var1, var2);
            return (AnnotationVisitor)(var3 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var3) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         @MaybeNull
         public AnnotationVisitor visitArray(String var1) {
            AnnotationVisitor var2 = super.visitArray(var1);
            return (AnnotationVisitor)(var2 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var2) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         public void visitEnum(String var1, String var2, String var3) {
            this.this$0.observedTypes.add(Type.getType(var2).getInternalName());
            super.visitEnum(var1, var2, var3);
         }
      }

      protected class TypeReferenceFieldVisitor extends FieldVisitor {
         final TypeReferenceClassVisitor this$0;

         protected TypeReferenceFieldVisitor(TypeReferenceClassVisitor var1, FieldVisitor var2) {
            super(OpenedClassReader.ASM_API, var2);
            this.this$0 = var1;
         }

         @MaybeNull
         public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
            this.this$0.observedTypes.add(Type.getType(var1).getInternalName());
            AnnotationVisitor var3 = super.visitAnnotation(var1, var2);
            return (AnnotationVisitor)(var3 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var3) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }
      }

      protected class TypeReferenceMethodVisitor extends MethodVisitor {
         final TypeReferenceClassVisitor this$0;

         protected TypeReferenceMethodVisitor(TypeReferenceClassVisitor var1, MethodVisitor var2) {
            super(OpenedClassReader.ASM_API, var2);
            this.this$0 = var1;
         }

         @MaybeNull
         public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
            this.this$0.observedTypes.add(Type.getType(var1).getInternalName());
            AnnotationVisitor var3 = super.visitAnnotation(var1, var2);
            return (AnnotationVisitor)(var3 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var3) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         @MaybeNull
         public AnnotationVisitor visitAnnotationDefault() {
            AnnotationVisitor var1 = super.visitAnnotationDefault();
            return (AnnotationVisitor)(var1 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var1) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         public void visitFieldInsn(int var1, String var2, String var3, String var4) {
            this.this$0.observeInternalName(var2);
            this.this$0.resolve(Type.getType(var4));
            super.visitFieldInsn(var1, var2, var3, var4);
         }

         @MaybeNull
         public AnnotationVisitor visitInsnAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
            this.this$0.observedTypes.add(Type.getType(var3).getInternalName());
            AnnotationVisitor var5 = super.visitInsnAnnotation(var1, var2, var3, var4);
            return (AnnotationVisitor)(var5 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var5) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         public void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
            this.this$0.resolve(Type.getType(var2));
            this.this$0.resolve(var3);
            int var6 = var4.length;

            for(int var5 = 0; var5 < var6; ++var5) {
               Object var7 = var4[var5];
               this.this$0.resolve(var7);
            }

            super.visitInvokeDynamicInsn(var1, var2, var3, var4);
         }

         public void visitLdcInsn(Object var1) {
            this.this$0.resolve(var1);
            super.visitLdcInsn(var1);
         }

         @MaybeNull
         public AnnotationVisitor visitLocalVariableAnnotation(int var1, @MaybeNull TypePath var2, Label[] var3, Label[] var4, int[] var5, String var6, boolean var7) {
            this.this$0.observedTypes.add(Type.getType(var6).getInternalName());
            AnnotationVisitor var8 = super.visitLocalVariableAnnotation(var1, var2, var3, var4, var5, var6, var7);
            return (AnnotationVisitor)(var8 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var8) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
            this.this$0.observeInternalName(var2);
            this.this$0.resolve(Type.getType(var4));
            super.visitMethodInsn(var1, var2, var3, var4, var5);
         }

         public void visitMultiANewArrayInsn(String var1, int var2) {
            this.this$0.resolve(Type.getType(var1));
            super.visitMultiANewArrayInsn(var1, var2);
         }

         @MaybeNull
         public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
            this.this$0.observedTypes.add(Type.getType(var2).getInternalName());
            AnnotationVisitor var4 = super.visitParameterAnnotation(var1, var2, var3);
            return (AnnotationVisitor)(var4 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var4) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         @MaybeNull
         public AnnotationVisitor visitTryCatchAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
            this.this$0.observedTypes.add(Type.getType(var3).getInternalName());
            AnnotationVisitor var5 = super.visitTryCatchAnnotation(var1, var2, var3, var4);
            return (AnnotationVisitor)(var5 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var5) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         public void visitTryCatchBlock(Label var1, Label var2, Label var3, @MaybeNull String var4) {
            if (var4 != null) {
               this.this$0.observedTypes.add(var4);
            }

            super.visitTryCatchBlock(var1, var2, var3, var4);
         }

         @MaybeNull
         public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
            this.this$0.observedTypes.add(Type.getType(var3).getInternalName());
            AnnotationVisitor var5 = super.visitTypeAnnotation(var1, var2, var3, var4);
            return (AnnotationVisitor)(var5 != null ? this.this$0.new TypeReferenceAnnotationVisitor(this.this$0, var5) : TypeReferenceAdjustment.TypeReferenceClassVisitor.IGNORE_ANNOTATION);
         }

         public void visitTypeInsn(int var1, String var2) {
            this.this$0.observeInternalName(var2);
            super.visitTypeInsn(var1, var2);
         }
      }
   }
}
