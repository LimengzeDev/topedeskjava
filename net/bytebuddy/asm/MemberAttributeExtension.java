package net.bytebuddy.asm;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.FieldAttributeAppender;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public abstract class MemberAttributeExtension<T> {
   protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
   protected final T attributeAppenderFactory;

   protected MemberAttributeExtension(AnnotationValueFilter.Factory var1, T var2) {
      this.annotationValueFilterFactory = var1;
      this.attributeAppenderFactory = var2;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         AnnotationValueFilter.Factory var2 = this.annotationValueFilterFactory;
         MemberAttributeExtension var3 = (MemberAttributeExtension)var1;
         if (!var2.equals(var3.annotationValueFilterFactory)) {
            return false;
         } else {
            return this.attributeAppenderFactory.equals(var3.attributeAppenderFactory);
         }
      }
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.attributeAppenderFactory.hashCode();
   }

   public static class ForField extends MemberAttributeExtension<FieldAttributeAppender.Factory> implements AsmVisitorWrapper.ForDeclaredFields.FieldVisitorWrapper {
      public ForField() {
         this(AnnotationValueFilter.Default.APPEND_DEFAULTS);
      }

      public ForField(AnnotationValueFilter.Factory var1) {
         this(var1, FieldAttributeAppender.NoOp.INSTANCE);
      }

      protected ForField(AnnotationValueFilter.Factory var1, FieldAttributeAppender.Factory var2) {
         super(var1, var2);
      }

      public ForField annotate(Collection<? extends AnnotationDescription> var1) {
         return this.attribute(new FieldAttributeAppender.Explicit(new ArrayList(var1)));
      }

      public ForField annotate(List<? extends Annotation> var1) {
         return this.annotate((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
      }

      public ForField annotate(Annotation... var1) {
         return this.annotate(Arrays.asList(var1));
      }

      public ForField annotate(AnnotationDescription... var1) {
         return this.annotate((Collection)Arrays.asList(var1));
      }

      public ForField attribute(FieldAttributeAppender.Factory var1) {
         return new ForField(this.annotationValueFilterFactory, new FieldAttributeAppender.Factory.Compound(new FieldAttributeAppender.Factory[]{(FieldAttributeAppender.Factory)this.attributeAppenderFactory, var1}));
      }

      public AsmVisitorWrapper on(ElementMatcher<? super FieldDescription.InDefinedShape> var1) {
         return (new AsmVisitorWrapper.ForDeclaredFields()).field(var1, this);
      }

      public FieldVisitor wrap(TypeDescription var1, FieldDescription.InDefinedShape var2, FieldVisitor var3) {
         return new FieldAttributeVisitor(var3, var2, ((FieldAttributeAppender.Factory)this.attributeAppenderFactory).make(var1), this.annotationValueFilterFactory.on((FieldDescription)var2));
      }

      private static class FieldAttributeVisitor extends FieldVisitor {
         private final AnnotationValueFilter annotationValueFilter;
         private final FieldAttributeAppender fieldAttributeAppender;
         private final FieldDescription fieldDescription;

         private FieldAttributeVisitor(FieldVisitor var1, FieldDescription var2, FieldAttributeAppender var3, AnnotationValueFilter var4) {
            super(OpenedClassReader.ASM_API, var1);
            this.fieldDescription = var2;
            this.fieldAttributeAppender = var3;
            this.annotationValueFilter = var4;
         }

         // $FF: synthetic method
         FieldAttributeVisitor(FieldVisitor var1, FieldDescription var2, FieldAttributeAppender var3, AnnotationValueFilter var4, Object var5) {
            this(var1, var2, var3, var4);
         }

         public void visitEnd() {
            this.fieldAttributeAppender.apply(this.fv, this.fieldDescription, this.annotationValueFilter);
            super.visitEnd();
         }
      }
   }

   public static class ForMethod extends MemberAttributeExtension<MethodAttributeAppender.Factory> implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper {
      public ForMethod() {
         this(AnnotationValueFilter.Default.APPEND_DEFAULTS);
      }

      public ForMethod(AnnotationValueFilter.Factory var1) {
         this(var1, MethodAttributeAppender.NoOp.INSTANCE);
      }

      protected ForMethod(AnnotationValueFilter.Factory var1, MethodAttributeAppender.Factory var2) {
         super(var1, var2);
      }

      public ForMethod annotateMethod(Collection<? extends AnnotationDescription> var1) {
         return this.attribute(new MethodAttributeAppender.Explicit(new ArrayList(var1)));
      }

      public ForMethod annotateMethod(List<? extends Annotation> var1) {
         return this.annotateMethod((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
      }

      public ForMethod annotateMethod(Annotation... var1) {
         return this.annotateMethod(Arrays.asList(var1));
      }

      public ForMethod annotateMethod(AnnotationDescription... var1) {
         return this.annotateMethod((Collection)Arrays.asList(var1));
      }

      public ForMethod annotateParameter(int var1, Collection<? extends AnnotationDescription> var2) {
         if (var1 >= 0) {
            return this.attribute(new MethodAttributeAppender.Explicit(var1, new ArrayList(var2)));
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Parameter index cannot be negative: ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }
      }

      public ForMethod annotateParameter(int var1, List<? extends Annotation> var2) {
         return this.annotateParameter(var1, (Collection)(new AnnotationList.ForLoadedAnnotations(var2)));
      }

      public ForMethod annotateParameter(int var1, Annotation... var2) {
         return this.annotateParameter(var1, Arrays.asList(var2));
      }

      public ForMethod annotateParameter(int var1, AnnotationDescription... var2) {
         return this.annotateParameter(var1, (Collection)Arrays.asList(var2));
      }

      public ForMethod attribute(MethodAttributeAppender.Factory var1) {
         return new ForMethod(this.annotationValueFilterFactory, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[]{(MethodAttributeAppender.Factory)this.attributeAppenderFactory, var1}));
      }

      public AsmVisitorWrapper on(ElementMatcher<? super MethodDescription> var1) {
         return (new AsmVisitorWrapper.ForDeclaredMethods()).invokable(var1, this);
      }

      public MethodVisitor wrap(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, TypePool var5, int var6, int var7) {
         return new AttributeAppendingMethodVisitor(var3, var2, ((MethodAttributeAppender.Factory)this.attributeAppenderFactory).make(var1), this.annotationValueFilterFactory.on(var2));
      }

      private static class AttributeAppendingMethodVisitor extends MethodVisitor {
         private final AnnotationValueFilter annotationValueFilter;
         private boolean applicable;
         private final MethodAttributeAppender methodAttributeAppender;
         private final MethodDescription methodDescription;

         private AttributeAppendingMethodVisitor(MethodVisitor var1, MethodDescription var2, MethodAttributeAppender var3, AnnotationValueFilter var4) {
            super(OpenedClassReader.ASM_API, var1);
            this.methodDescription = var2;
            this.methodAttributeAppender = var3;
            this.annotationValueFilter = var4;
            this.applicable = true;
         }

         // $FF: synthetic method
         AttributeAppendingMethodVisitor(MethodVisitor var1, MethodDescription var2, MethodAttributeAppender var3, AnnotationValueFilter var4, Object var5) {
            this(var1, var2, var3, var4);
         }

         public void visitCode() {
            if (this.applicable) {
               this.methodAttributeAppender.apply(this.mv, this.methodDescription, this.annotationValueFilter);
               this.applicable = false;
            }

            super.visitCode();
         }

         public void visitEnd() {
            if (this.applicable) {
               this.methodAttributeAppender.apply(this.mv, this.methodDescription, this.annotationValueFilter);
               this.applicable = false;
            }

            super.visitEnd();
         }
      }
   }
}
