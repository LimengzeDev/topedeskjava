package net.bytebuddy.implementation.attribute;

import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.RecordComponentVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.jar.asm.TypePath;
import net.bytebuddy.jar.asm.TypeReference;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface AnnotationAppender {
   @AlwaysNull
   String NO_NAME;

   AnnotationAppender append(AnnotationDescription var1, AnnotationValueFilter var2);

   AnnotationAppender append(AnnotationDescription var1, AnnotationValueFilter var2, int var3, String var4);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Default implements AnnotationAppender {
      private final Target target;

      public Default(Target var1) {
         this.target = var1;
      }

      public static void apply(AnnotationVisitor var0, TypeDescription var1, @MaybeNull String var2, Object var3) {
         if (var1.isArray()) {
            var0 = var0.visitArray(var2);
            int var5 = Array.getLength(var3);
            var1 = var1.getComponentType();

            for(int var4 = 0; var4 < var5; ++var4) {
               apply(var0, var1, NO_NAME, Array.get(var3, var4));
            }

            var0.visitEnd();
         } else if (var1.isAnnotation()) {
            handle(var0.visitAnnotation(var2, var1.getDescriptor()), (AnnotationDescription)var3, AnnotationValueFilter.Default.APPEND_DEFAULTS);
         } else if (var1.isEnum()) {
            var0.visitEnum(var2, var1.getDescriptor(), ((EnumerationDescription)var3).getValue());
         } else if (var1.represents(Class.class)) {
            var0.visit(var2, Type.getType(((TypeDescription)var3).getDescriptor()));
         } else {
            var0.visit(var2, var3);
         }

      }

      private void doAppend(AnnotationDescription var1, boolean var2, AnnotationValueFilter var3) {
         AnnotationVisitor var4 = this.target.visit(var1.getAnnotationType().getDescriptor(), var2);
         if (var4 != null) {
            handle(var4, var1, var3);
         }

      }

      private void doAppend(AnnotationDescription var1, boolean var2, AnnotationValueFilter var3, int var4, String var5) {
         AnnotationVisitor var6 = this.target.visit(var1.getAnnotationType().getDescriptor(), var2, var4, var5);
         if (var6 != null) {
            handle(var6, var1, var3);
         }

      }

      private static void handle(AnnotationVisitor var0, AnnotationDescription var1, AnnotationValueFilter var2) {
         Iterator var4 = var1.getAnnotationType().getDeclaredMethods().iterator();

         while(var4.hasNext()) {
            MethodDescription.InDefinedShape var3 = (MethodDescription.InDefinedShape)var4.next();
            if (var2.isRelevant(var1, var3)) {
               apply(var0, var3.getReturnType().asErasure(), var3.getName(), var1.getValue(var3).resolve());
            }
         }

         var0.visitEnd();
      }

      public AnnotationAppender append(AnnotationDescription var1, AnnotationValueFilter var2) {
         int var3 = null.$SwitchMap$java$lang$annotation$RetentionPolicy[var1.getRetention().ordinal()];
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Unexpected retention policy: ");
                  var4.append(var1.getRetention());
                  throw new IllegalStateException(var4.toString());
               }
            } else {
               this.doAppend(var1, false, var2);
            }
         } else {
            this.doAppend(var1, true, var2);
         }

         return this;
      }

      public AnnotationAppender append(AnnotationDescription var1, AnnotationValueFilter var2, int var3, String var4) {
         int var5 = null.$SwitchMap$java$lang$annotation$RetentionPolicy[var1.getRetention().ordinal()];
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Unexpected retention policy: ");
                  var6.append(var1.getRetention());
                  throw new IllegalStateException(var6.toString());
               }
            } else {
               this.doAppend(var1, false, var2, var3, var4);
            }
         } else {
            this.doAppend(var1, true, var2, var3, var4);
         }

         return this;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.target.equals(((Default)var1).target);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.target.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForTypeAnnotations implements TypeDescription.Generic.Visitor<AnnotationAppender> {
      private static final char COMPONENT_TYPE_PATH = '[';
      private static final String EMPTY_TYPE_PATH = "";
      private static final char INDEXED_TYPE_DELIMITER = ';';
      private static final char INNER_CLASS_PATH = '.';
      private static final int SUPER_CLASS_INDEX = -1;
      public static final boolean VARIABLE_ON_INVOKEABLE = false;
      public static final boolean VARIABLE_ON_TYPE = true;
      private static final char WILDCARD_TYPE_PATH = '*';
      private final AnnotationAppender annotationAppender;
      private final AnnotationValueFilter annotationValueFilter;
      private final String typePath;
      private final int typeReference;

      protected ForTypeAnnotations(AnnotationAppender var1, AnnotationValueFilter var2, int var3, String var4) {
         this.annotationAppender = var1;
         this.annotationValueFilter = var2;
         this.typeReference = var3;
         this.typePath = var4;
      }

      protected ForTypeAnnotations(AnnotationAppender var1, AnnotationValueFilter var2, TypeReference var3) {
         this(var1, var2, var3.getValue(), "");
      }

      private AnnotationAppender apply(TypeDescription.Generic var1, String var2) {
         AnnotationAppender var3 = this.annotationAppender;
         Iterator var4 = var1.getDeclaredAnnotations().iterator();

         AnnotationAppender var5;
         for(var5 = var3; var4.hasNext(); var5 = var5.append((AnnotationDescription)var4.next(), this.annotationValueFilter, this.typeReference, var2)) {
         }

         return var5;
      }

      public static TypeDescription.Generic.Visitor<AnnotationAppender> ofExceptionType(AnnotationAppender var0, AnnotationValueFilter var1, int var2) {
         return new ForTypeAnnotations(var0, var1, TypeReference.newExceptionReference(var2));
      }

      public static TypeDescription.Generic.Visitor<AnnotationAppender> ofFieldType(AnnotationAppender var0, AnnotationValueFilter var1) {
         return new ForTypeAnnotations(var0, var1, TypeReference.newTypeReference(19));
      }

      public static TypeDescription.Generic.Visitor<AnnotationAppender> ofInterfaceType(AnnotationAppender var0, AnnotationValueFilter var1, int var2) {
         return new ForTypeAnnotations(var0, var1, TypeReference.newSuperTypeReference(var2));
      }

      public static TypeDescription.Generic.Visitor<AnnotationAppender> ofMethodParameterType(AnnotationAppender var0, AnnotationValueFilter var1, int var2) {
         return new ForTypeAnnotations(var0, var1, TypeReference.newFormalParameterReference(var2));
      }

      public static TypeDescription.Generic.Visitor<AnnotationAppender> ofMethodReturnType(AnnotationAppender var0, AnnotationValueFilter var1) {
         return new ForTypeAnnotations(var0, var1, TypeReference.newTypeReference(20));
      }

      public static TypeDescription.Generic.Visitor<AnnotationAppender> ofReceiverType(AnnotationAppender var0, AnnotationValueFilter var1) {
         return new ForTypeAnnotations(var0, var1, TypeReference.newTypeReference(21));
      }

      public static TypeDescription.Generic.Visitor<AnnotationAppender> ofSuperClass(AnnotationAppender var0, AnnotationValueFilter var1) {
         return new ForTypeAnnotations(var0, var1, TypeReference.newSuperTypeReference(-1));
      }

      public static AnnotationAppender ofTypeVariable(AnnotationAppender var0, AnnotationValueFilter var1, boolean var2, int var3, List<? extends TypeDescription.Generic> var4) {
         byte var5;
         byte var6;
         if (var2) {
            var6 = 17;
            var5 = 0;
         } else {
            var6 = 18;
            var5 = 1;
         }

         Iterator var10 = var4.subList(var3, var4.size()).iterator();

         for(int var7 = var3; var10.hasNext(); ++var7) {
            TypeDescription.Generic var9 = (TypeDescription.Generic)var10.next();
            var3 = TypeReference.newTypeParameterReference(var5, var7).getValue();

            Iterator var8;
            for(var8 = var9.getDeclaredAnnotations().iterator(); var8.hasNext(); var0 = var0.append((AnnotationDescription)var8.next(), var1, var3, "")) {
            }

            if (!((TypeDescription.Generic)var9.getUpperBounds().get(0)).getSort().isTypeVariable() && ((TypeDescription.Generic)var9.getUpperBounds().get(0)).isInterface()) {
               var3 = 1;
            } else {
               var3 = 0;
            }

            for(var8 = var9.getUpperBounds().iterator(); var8.hasNext(); ++var3) {
               var0 = (AnnotationAppender)((TypeDescription.Generic)var8.next()).accept(new ForTypeAnnotations(var0, var1, TypeReference.newTypeParameterBoundReference(var6, var7, var3)));
            }
         }

         return var0;
      }

      public static AnnotationAppender ofTypeVariable(AnnotationAppender var0, AnnotationValueFilter var1, boolean var2, List<? extends TypeDescription.Generic> var3) {
         return ofTypeVariable(var0, var1, var2, 0, var3);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            int var2 = this.typeReference;
            ForTypeAnnotations var3 = (ForTypeAnnotations)var1;
            if (var2 != var3.typeReference) {
               return false;
            } else if (!this.typePath.equals(var3.typePath)) {
               return false;
            } else if (!this.annotationAppender.equals(var3.annotationAppender)) {
               return false;
            } else {
               return this.annotationValueFilter.equals(var3.annotationValueFilter);
            }
         }
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.annotationAppender.hashCode()) * 31 + this.annotationValueFilter.hashCode()) * 31 + this.typeReference) * 31 + this.typePath.hashCode();
      }

      public AnnotationAppender onGenericArray(TypeDescription.Generic var1) {
         TypeDescription.Generic var3 = var1.getComponentType();
         AnnotationAppender var5 = this.apply(var1, this.typePath);
         AnnotationValueFilter var6 = this.annotationValueFilter;
         int var2 = this.typeReference;
         StringBuilder var4 = new StringBuilder();
         var4.append(this.typePath);
         var4.append('[');
         return (AnnotationAppender)var3.accept(new ForTypeAnnotations(var5, var6, var2, var4.toString()));
      }

      public AnnotationAppender onNonGenericType(TypeDescription.Generic var1) {
         StringBuilder var3 = new StringBuilder(this.typePath);

         int var2;
         for(var2 = 0; var2 < var1.asErasure().getInnerClassCount(); ++var2) {
            var3.append('.');
         }

         AnnotationAppender var8 = this.apply(var1, var3.toString());
         TypeDescription.Generic var4 = var1.getComponentType();
         AnnotationAppender var6 = var8;
         if (var4 != null) {
            AnnotationValueFilter var5 = this.annotationValueFilter;
            var2 = this.typeReference;
            StringBuilder var7 = new StringBuilder();
            var7.append(this.typePath);
            var7.append('[');
            var6 = (AnnotationAppender)var4.accept(new ForTypeAnnotations(var8, var5, var2, var7.toString()));
         }

         return var6;
      }

      public AnnotationAppender onParameterizedType(TypeDescription.Generic var1) {
         StringBuilder var6 = new StringBuilder(this.typePath);
         int var3 = 0;

         int var2;
         for(var2 = 0; var2 < var1.asErasure().getInnerClassCount(); ++var2) {
            var6.append('.');
         }

         AnnotationAppender var5 = this.apply(var1, var6.toString());
         TypeDescription.Generic var7 = var1.getOwnerType();
         AnnotationAppender var4 = var5;
         if (var7 != null) {
            var4 = (AnnotationAppender)var7.accept(new ForTypeAnnotations(var5, this.annotationValueFilter, this.typeReference, this.typePath));
         }

         Iterator var9 = var1.getTypeArguments().iterator();

         for(var2 = var3; var9.hasNext(); ++var2) {
            var7 = (TypeDescription.Generic)var9.next();
            AnnotationValueFilter var8 = this.annotationValueFilter;
            var3 = this.typeReference;
            StringBuilder var10 = new StringBuilder();
            var10.append(var6.toString());
            var10.append(var2);
            var10.append(';');
            var4 = (AnnotationAppender)var7.accept(new ForTypeAnnotations(var4, var8, var3, var10.toString()));
         }

         return var4;
      }

      public AnnotationAppender onTypeVariable(TypeDescription.Generic var1) {
         return this.apply(var1, this.typePath);
      }

      public AnnotationAppender onWildcard(TypeDescription.Generic var1) {
         TypeList.Generic var3 = var1.getLowerBounds();
         TypeDescription.Generic var7;
         if (var3.isEmpty()) {
            var7 = (TypeDescription.Generic)var1.getUpperBounds().getOnly();
         } else {
            var7 = (TypeDescription.Generic)var3.getOnly();
         }

         AnnotationAppender var6 = this.apply(var1, this.typePath);
         AnnotationValueFilter var4 = this.annotationValueFilter;
         int var2 = this.typeReference;
         StringBuilder var5 = new StringBuilder();
         var5.append(this.typePath);
         var5.append('*');
         return (AnnotationAppender)var7.accept(new ForTypeAnnotations(var6, var4, var2, var5.toString()));
      }
   }

   public interface Target {
      @MaybeNull
      AnnotationVisitor visit(String var1, boolean var2);

      @MaybeNull
      AnnotationVisitor visit(String var1, boolean var2, int var3, String var4);

      @HashCodeAndEqualsPlugin.Enhance
      public static class OnField implements Target {
         private final FieldVisitor fieldVisitor;

         public OnField(FieldVisitor var1) {
            this.fieldVisitor = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.fieldVisitor.equals(((OnField)var1).fieldVisitor);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldVisitor.hashCode();
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2) {
            return this.fieldVisitor.visitAnnotation(var1, var2);
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2, int var3, String var4) {
            return this.fieldVisitor.visitTypeAnnotation(var3, TypePath.fromString(var4), var1, var2);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class OnMethod implements Target {
         private final MethodVisitor methodVisitor;

         public OnMethod(MethodVisitor var1) {
            this.methodVisitor = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.methodVisitor.equals(((OnMethod)var1).methodVisitor);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.methodVisitor.hashCode();
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2) {
            return this.methodVisitor.visitAnnotation(var1, var2);
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2, int var3, String var4) {
            return this.methodVisitor.visitTypeAnnotation(var3, TypePath.fromString(var4), var1, var2);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class OnMethodParameter implements Target {
         private final MethodVisitor methodVisitor;
         private final int parameterIndex;

         public OnMethodParameter(MethodVisitor var1, int var2) {
            this.methodVisitor = var1;
            this.parameterIndex = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               int var2 = this.parameterIndex;
               OnMethodParameter var3 = (OnMethodParameter)var1;
               if (var2 != var3.parameterIndex) {
                  return false;
               } else {
                  return this.methodVisitor.equals(var3.methodVisitor);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.methodVisitor.hashCode()) * 31 + this.parameterIndex;
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2) {
            return this.methodVisitor.visitParameterAnnotation(this.parameterIndex, var1, var2);
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2, int var3, String var4) {
            return this.methodVisitor.visitTypeAnnotation(var3, TypePath.fromString(var4), var1, var2);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class OnRecordComponent implements Target {
         private final RecordComponentVisitor recordComponentVisitor;

         public OnRecordComponent(RecordComponentVisitor var1) {
            this.recordComponentVisitor = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.recordComponentVisitor.equals(((OnRecordComponent)var1).recordComponentVisitor);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.recordComponentVisitor.hashCode();
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2) {
            return this.recordComponentVisitor.visitAnnotation(var1, var2);
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2, int var3, String var4) {
            return this.recordComponentVisitor.visitTypeAnnotation(var3, TypePath.fromString(var4), var1, var2);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class OnType implements Target {
         private final ClassVisitor classVisitor;

         public OnType(ClassVisitor var1) {
            this.classVisitor = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.classVisitor.equals(((OnType)var1).classVisitor);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classVisitor.hashCode();
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2) {
            return this.classVisitor.visitAnnotation(var1, var2);
         }

         @MaybeNull
         public AnnotationVisitor visit(String var1, boolean var2, int var3, String var4) {
            return this.classVisitor.visitTypeAnnotation(var3, TypePath.fromString(var4), var1, var2);
         }
      }
   }
}
