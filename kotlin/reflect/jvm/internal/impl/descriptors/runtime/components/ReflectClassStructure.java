package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

final class ReflectClassStructure {
   public static final ReflectClassStructure INSTANCE = new ReflectClassStructure();

   private ReflectClassStructure() {
   }

   private final ClassLiteralValue classLiteralValue(Class<?> var1) {
      int var2 = 0;

      while(var1.isArray()) {
         ++var2;
         var1 = var1.getComponentType();
         Intrinsics.checkNotNullExpressionValue(var1, "currentClass.componentType");
      }

      ClassId var5;
      if (var1.isPrimitive()) {
         if (Intrinsics.areEqual(var1, Void.TYPE)) {
            var5 = ClassId.topLevel(StandardNames.FqNames.unit.toSafe());
            Intrinsics.checkNotNullExpressionValue(var5, "topLevel(StandardNames.FqNames.unit.toSafe())");
            return new ClassLiteralValue(var5, var2);
         } else {
            PrimitiveType var6 = JvmPrimitiveType.get(var1.getName()).getPrimitiveType();
            Intrinsics.checkNotNullExpressionValue(var6, "get(currentClass.name).primitiveType");
            if (var2 > 0) {
               var5 = ClassId.topLevel(var6.getArrayTypeFqName());
               Intrinsics.checkNotNullExpressionValue(var5, "topLevel(primitiveType.arrayTypeFqName)");
               return new ClassLiteralValue(var5, var2 - 1);
            } else {
               var5 = ClassId.topLevel(var6.getTypeFqName());
               Intrinsics.checkNotNullExpressionValue(var5, "topLevel(primitiveType.typeFqName)");
               return new ClassLiteralValue(var5, var2);
            }
         }
      } else {
         var5 = ReflectClassUtilKt.getClassId(var1);
         JavaToKotlinClassMap var3 = JavaToKotlinClassMap.INSTANCE;
         FqName var4 = var5.asSingleFqName();
         Intrinsics.checkNotNullExpressionValue(var4, "javaClassId.asSingleFqName()");
         ClassId var7 = var3.mapJavaToKotlin(var4);
         if (var7 != null) {
            var5 = var7;
         }

         return new ClassLiteralValue(var5, var2);
      }
   }

   private final void loadConstructorAnnotations(Class<?> var1, KotlinJvmBinaryClass.MemberVisitor var2) {
      Constructor[] var16 = var1.getDeclaredConstructors();
      Intrinsics.checkNotNullExpressionValue(var16, "klass.declaredConstructors");
      int var3 = var16.length;

      for(int var5 = 0; var5 < var3; ++var5) {
         Constructor var13 = var16[var5];
         Name var10 = SpecialNames.INIT;
         SignatureSerializer var11 = SignatureSerializer.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var13, "constructor");
         KotlinJvmBinaryClass.MethodAnnotationVisitor var20 = var2.visitMethod(var10, var11.constructorDesc(var13));
         if (var20 != null) {
            Annotation[] var14 = var13.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(var14, "constructor.declaredAnnotations");
            int var6 = var14.length;

            int var4;
            for(var4 = 0; var4 < var6; ++var4) {
               Annotation var18 = var14[var4];
               KotlinJvmBinaryClass.AnnotationVisitor var12 = (KotlinJvmBinaryClass.AnnotationVisitor)var20;
               Intrinsics.checkNotNullExpressionValue(var18, "annotation");
               this.processAnnotation(var12, var18);
            }

            Annotation[][] var22 = var13.getParameterAnnotations();
            Intrinsics.checkNotNullExpressionValue(var22, "parameterAnnotations");
            Object[] var24 = (Object[])var22;
            boolean var17;
            if (var24.length == 0) {
               var17 = true;
            } else {
               var17 = false;
            }

            Constructor[] var19 = var16;
            var4 = var3;
            if (var17 ^ true) {
               int var7 = var13.getParameterTypes().length - var24.length;
               int var8 = var24.length;
               var6 = 0;

               while(true) {
                  var19 = var16;
                  var4 = var3;
                  if (var6 >= var8) {
                     break;
                  }

                  Annotation[] var21 = var22[var6];
                  Intrinsics.checkNotNullExpressionValue(var21, "annotations");
                  int var9 = var21.length;

                  for(var4 = 0; var4 < var9; ++var4) {
                     Annotation var23 = var21[var4];
                     Class var25 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(var23));
                     ClassId var15 = ReflectClassUtilKt.getClassId(var25);
                     Intrinsics.checkNotNullExpressionValue(var23, "annotation");
                     KotlinJvmBinaryClass.AnnotationArgumentVisitor var26 = var20.visitParameterAnnotation(var6 + var7, var15, (SourceElement)(new ReflectAnnotationSource(var23)));
                     if (var26 != null) {
                        INSTANCE.processAnnotationArguments(var26, var23, var25);
                     }
                  }

                  ++var6;
               }
            }

            var16 = var19;
            var3 = var4;
            var20.visitEnd();
         }
      }

   }

   private final void loadFieldAnnotations(Class<?> var1, KotlinJvmBinaryClass.MemberVisitor var2) {
      Field[] var10 = var1.getDeclaredFields();
      Intrinsics.checkNotNullExpressionValue(var10, "klass.declaredFields");
      int var5 = var10.length;

      for(int var3 = 0; var3 < var5; ++var3) {
         Field var7 = var10[var3];
         Name var9 = Name.identifier(var7.getName());
         Intrinsics.checkNotNullExpressionValue(var9, "identifier(field.name)");
         SignatureSerializer var8 = SignatureSerializer.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var7, "field");
         KotlinJvmBinaryClass.AnnotationVisitor var12 = var2.visitField(var9, var8.fieldDesc(var7), (Object)null);
         if (var12 != null) {
            Annotation[] var13 = var7.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(var13, "field.declaredAnnotations");
            int var6 = var13.length;

            for(int var4 = 0; var4 < var6; ++var4) {
               Annotation var11 = var13[var4];
               Intrinsics.checkNotNullExpressionValue(var11, "annotation");
               this.processAnnotation(var12, var11);
            }

            var12.visitEnd();
         }
      }

   }

   private final void loadMethodAnnotations(Class<?> var1, KotlinJvmBinaryClass.MemberVisitor var2) {
      Method[] var15 = var1.getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(var15, "klass.declaredMethods");
      int var6 = var15.length;

      for(int var3 = 0; var3 < var6; ++var3) {
         Method var10 = var15[var3];
         Name var9 = Name.identifier(var10.getName());
         Intrinsics.checkNotNullExpressionValue(var9, "identifier(method.name)");
         SignatureSerializer var11 = SignatureSerializer.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var10, "method");
         KotlinJvmBinaryClass.MethodAnnotationVisitor var16 = var2.visitMethod(var9, var11.methodDesc(var10));
         if (var16 != null) {
            Annotation[] var13 = var10.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(var13, "method.declaredAnnotations");
            int var5 = var13.length;

            int var4;
            Annotation var12;
            for(var4 = 0; var4 < var5; ++var4) {
               var12 = var13[var4];
               KotlinJvmBinaryClass.AnnotationVisitor var18 = (KotlinJvmBinaryClass.AnnotationVisitor)var16;
               Intrinsics.checkNotNullExpressionValue(var12, "annotation");
               this.processAnnotation(var18, var12);
            }

            Annotation[][] var17 = var10.getParameterAnnotations();
            Intrinsics.checkNotNullExpressionValue(var17, "method.parameterAnnotations");
            var17 = (Annotation[][])var17;
            int var7 = ((Object[])var17).length;

            for(var4 = 0; var4 < var7; ++var4) {
               Annotation[] var19 = var17[var4];
               Intrinsics.checkNotNullExpressionValue(var19, "annotations");
               int var8 = var19.length;

               for(var5 = 0; var5 < var8; ++var5) {
                  var12 = var19[var5];
                  Class var20 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(var12));
                  ClassId var14 = ReflectClassUtilKt.getClassId(var20);
                  Intrinsics.checkNotNullExpressionValue(var12, "annotation");
                  KotlinJvmBinaryClass.AnnotationArgumentVisitor var21 = var16.visitParameterAnnotation(var4, var14, (SourceElement)(new ReflectAnnotationSource(var12)));
                  if (var21 != null) {
                     INSTANCE.processAnnotationArguments(var21, var12, var20);
                  }
               }
            }

            var16.visitEnd();
         }
      }

   }

   private final void processAnnotation(KotlinJvmBinaryClass.AnnotationVisitor var1, Annotation var2) {
      Class var3 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(var2));
      KotlinJvmBinaryClass.AnnotationArgumentVisitor var4 = var1.visitAnnotation(ReflectClassUtilKt.getClassId(var3), (SourceElement)(new ReflectAnnotationSource(var2)));
      if (var4 != null) {
         INSTANCE.processAnnotationArguments(var4, var2, var3);
      }

   }

   private final void processAnnotationArgumentValue(KotlinJvmBinaryClass.AnnotationArgumentVisitor var1, Name var2, Object var3) {
      Class var9 = var3.getClass();
      if (Intrinsics.areEqual(var9, Class.class)) {
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type java.lang.Class<*>");
         var1.visitClassLiteral(var2, this.classLiteralValue((Class)var3));
      } else if (ReflectKotlinClassKt.access$getTYPES_ELIGIBLE_FOR_SIMPLE_VISIT$p().contains(var9)) {
         var1.visit(var2, var3);
      } else if (ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(var9)) {
         if (!var9.isEnum()) {
            var9 = var9.getEnclosingClass();
         }

         Intrinsics.checkNotNullExpressionValue(var9, "if (clazz.isEnum) clazz else clazz.enclosingClass");
         ClassId var19 = ReflectClassUtilKt.getClassId(var9);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Enum<*>");
         Name var15 = Name.identifier(((Enum)var3).name());
         Intrinsics.checkNotNullExpressionValue(var15, "identifier((value as Enum<*>).name)");
         var1.visitEnum(var2, var19, var15);
      } else if (Annotation.class.isAssignableFrom(var9)) {
         Class[] var20 = var9.getInterfaces();
         Intrinsics.checkNotNullExpressionValue(var20, "clazz.interfaces");
         var9 = (Class)ArraysKt.single((Object[])var20);
         Intrinsics.checkNotNullExpressionValue(var9, "annotationClass");
         var1 = var1.visitAnnotation(var2, ReflectClassUtilKt.getClassId(var9));
         if (var1 == null) {
            return;
         }

         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Annotation");
         this.processAnnotationArguments(var1, (Annotation)var3, var9);
      } else {
         if (!var9.isArray()) {
            StringBuilder var12 = new StringBuilder();
            var12.append("Unsupported annotation argument value (");
            var12.append(var9);
            var12.append("): ");
            var12.append(var3);
            throw new UnsupportedOperationException(var12.toString());
         }

         KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor var11 = var1.visitArray(var2);
         if (var11 == null) {
            return;
         }

         Class var13 = var9.getComponentType();
         boolean var8 = var13.isEnum();
         int var5 = 0;
         byte var7 = 0;
         int var4 = 0;
         int var6 = 0;
         if (var8) {
            Intrinsics.checkNotNullExpressionValue(var13, "componentType");
            ClassId var16 = ReflectClassUtilKt.getClassId(var13);
            Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] var18 = (Object[])var3;
            var5 = var18.length;

            for(var4 = var6; var4 < var5; ++var4) {
               Object var22 = var18[var4];
               Intrinsics.checkNotNull(var22, "null cannot be cast to non-null type kotlin.Enum<*>");
               Name var23 = Name.identifier(((Enum)var22).name());
               Intrinsics.checkNotNullExpressionValue(var23, "identifier((element as Enum<*>).name)");
               var11.visitEnum(var16, var23);
            }
         } else {
            Object[] var14;
            if (Intrinsics.areEqual(var13, Class.class)) {
               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<*>");
               var14 = (Object[])var3;
               var6 = var14.length;

               for(var4 = var5; var4 < var6; ++var4) {
                  var3 = var14[var4];
                  Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type java.lang.Class<*>");
                  var11.visitClassLiteral(this.classLiteralValue((Class)var3));
               }
            } else if (Annotation.class.isAssignableFrom(var13)) {
               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<*>");
               Object[] var21 = (Object[])var3;
               var5 = var21.length;

               for(var4 = var7; var4 < var5; ++var4) {
                  Object var10 = var21[var4];
                  Intrinsics.checkNotNullExpressionValue(var13, "componentType");
                  KotlinJvmBinaryClass.AnnotationArgumentVisitor var17 = var11.visitAnnotation(ReflectClassUtilKt.getClassId(var13));
                  if (var17 != null) {
                     Intrinsics.checkNotNull(var10, "null cannot be cast to non-null type kotlin.Annotation");
                     this.processAnnotationArguments(var17, (Annotation)var10, var13);
                  }
               }
            } else {
               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<*>");
               var14 = (Object[])var3;

               for(var5 = var14.length; var4 < var5; ++var4) {
                  var11.visit(var14[var4]);
               }
            }
         }

         var11.visitEnd();
      }

   }

   private final void processAnnotationArguments(KotlinJvmBinaryClass.AnnotationArgumentVisitor var1, Annotation var2, Class<?> var3) {
      Method[] var9 = var3.getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(var9, "annotationType.declaredMethods");
      int var5 = var9.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         Method var7 = var9[var4];

         Object var6;
         try {
            var6 = var7.invoke(var2);
            Intrinsics.checkNotNull(var6);
         } catch (IllegalAccessException var8) {
            continue;
         }

         Name var10 = Name.identifier(var7.getName());
         Intrinsics.checkNotNullExpressionValue(var10, "identifier(method.name)");
         this.processAnnotationArgumentValue(var1, var10, var6);
      }

      var1.visitEnd();
   }

   public final void loadClassAnnotations(Class<?> var1, KotlinJvmBinaryClass.AnnotationVisitor var2) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      Intrinsics.checkNotNullParameter(var2, "visitor");
      Annotation[] var6 = var1.getDeclaredAnnotations();
      Intrinsics.checkNotNullExpressionValue(var6, "klass.declaredAnnotations");
      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Annotation var5 = var6[var3];
         Intrinsics.checkNotNullExpressionValue(var5, "annotation");
         this.processAnnotation(var2, var5);
      }

      var2.visitEnd();
   }

   public final void visitMembers(Class<?> var1, KotlinJvmBinaryClass.MemberVisitor var2) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      Intrinsics.checkNotNullParameter(var2, "memberVisitor");
      this.loadMethodAnnotations(var1, var2);
      this.loadConstructorAnnotations(var1, var2);
      this.loadFieldAnnotations(var1, var2);
   }
}
