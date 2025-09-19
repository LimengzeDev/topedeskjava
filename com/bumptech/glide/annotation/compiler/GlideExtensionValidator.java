package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideOption;
import com.bumptech.glide.annotation.GlideType;
import com.google.common.base.Function;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableSet;
import com.squareup.javapoet.ClassName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.processing.Messager;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import javax.tools.Diagnostic;
import javax.tools.Diagnostic.Kind;

final class GlideExtensionValidator {
   private final ProcessingEnvironment processingEnvironment;
   private final ProcessorUtil processorUtil;

   GlideExtensionValidator(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processingEnvironment = var1;
      this.processorUtil = var2;
   }

   private static List<String> getComparableParameterNames(ExecutableElement var0, boolean var1) {
      List var2 = var0.getParameters();
      List var3 = var2;
      if (var1) {
         var3 = var2.subList(1, var2.size());
      }

      ArrayList var5 = new ArrayList(var3.size());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         var5.add(((VariableElement)var4.next()).asType().toString());
      }

      return var5;
   }

   private static String getEnclosingClassName(Element var0) {
      return var0.getEnclosingElement().toString();
   }

   private String getGlideTypeValue(ExecutableElement var1) {
      return (String)this.processorUtil.findClassValuesFromAnnotationOnClassAsNames(var1, GlideType.class).iterator().next();
   }

   private static String getName(Element var0) {
      return var0.toString();
   }

   private static String getQualifiedMethodName(ExecutableElement var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(getEnclosingClassName(var0));
      var1.append("#");
      var1.append(getName(var0));
      return var1.toString();
   }

   private static boolean isBaseRequestOptions(TypeMirror var0) {
      return var0.toString().equals("com.bumptech.glide.request.BaseRequestOptions<?>");
   }

   private boolean isMethodInBaseRequestOptions(ExecutableElement var1) {
      TypeElement var3 = this.processingEnvironment.getElementUtils().getTypeElement("com.bumptech.glide.request.BaseRequestOptions");
      List var2 = getComparableParameterNames(var1, true);
      String var5 = var1.getSimpleName().toString();
      Iterator var6 = var3.getEnclosedElements().iterator();

      while(var6.hasNext()) {
         Element var4 = (Element)var6.next();
         if (var4.getKind() == ElementKind.METHOD) {
            ExecutableElement var7 = (ExecutableElement)var4;
            if (var5.equals(var7.getSimpleName().toString()) && getComparableParameterNames(var7, false).equals(var2)) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean isRequestBuilder(TypeMirror var1) {
      return this.processingEnvironment.getTypeUtils().erasure(var1).toString().equals("com.bumptech.glide.RequestBuilder");
   }

   private boolean typeMatchesExpected(TypeMirror var1, ExecutableElement var2) {
      if (!(var1 instanceof DeclaredType)) {
         return false;
      } else {
         List var3 = ((DeclaredType)var1).getTypeArguments();
         if (var3.size() != 1) {
            return false;
         } else {
            var1 = (TypeMirror)var3.get(0);
            String var4 = this.getGlideTypeValue(var2);
            return var1.toString().equals(var4);
         }
      }
   }

   private void validateAnnotatedNonNull(ExecutableElement var1) {
      ImmutableSet var4 = FluentIterable.from(var1.getAnnotationMirrors()).transform(new Function<AnnotationMirror, String>(this) {
         final GlideExtensionValidator this$0;

         {
            this.this$0 = var1;
         }

         public String apply(AnnotationMirror var1) {
            return var1.getAnnotationType().asElement().toString();
         }
      }).toSet();
      Iterator var3 = ProcessorUtil.nonNulls().iterator();

      boolean var2;
      while(true) {
         if (var3.hasNext()) {
            if (!var4.contains(((ClassName)var3.next()).reflectionName())) {
               continue;
            }

            var2 = false;
            break;
         }

         var2 = true;
         break;
      }

      if (var2) {
         Messager var7 = this.processingEnvironment.getMessager();
         Diagnostic.Kind var5 = Kind.WARNING;
         StringBuilder var6 = new StringBuilder();
         var6.append(getQualifiedMethodName(var1));
         var6.append(" is missing the ");
         var6.append(this.processorUtil.nonNull().reflectionName());
         var6.append(" annotation, please add it to ensure that your extension methods are always returning non-null values");
         var7.printMessage(var5, var6.toString());
      }

   }

   private static void validateExtensionConstructor(Element var0) {
      StringBuilder var1;
      if (var0.getModifiers().contains(Modifier.PRIVATE)) {
         if (!((ExecutableElement)var0).getParameters().isEmpty()) {
            var1 = new StringBuilder();
            var1.append("RequestOptionsExtensions must be public, with private constructors and only static methods. Found parameters in the constructor of: ");
            var1.append(getEnclosingClassName(var0));
            throw new IllegalArgumentException(var1.toString());
         }
      } else {
         var1 = new StringBuilder();
         var1.append("RequestOptionsExtensions must be public, with private constructors and only static methods. Found a non-private constructor in: ");
         var1.append(getEnclosingClassName(var0));
         throw new IllegalArgumentException(var1.toString());
      }
   }

   private void validateGlideOption(ExecutableElement var1) {
      this.validateGlideOptionAnnotations(var1);
      validateGlideOptionParameters(var1);
      TypeMirror var2 = var1.getReturnType();
      if (isBaseRequestOptions(var2)) {
         this.validateGlideOptionOverride(var1);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("@GlideOption methods should return a BaseRequestOptions<?> object, but ");
         var3.append(getQualifiedMethodName(var1));
         var3.append(" returns ");
         var3.append(var2);
         var3.append(". If you're using old style @GlideOption methods, your method may have a void return type, but doing so is deprecated and support will be removed in a future version");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   private void validateGlideOptionAnnotations(ExecutableElement var1) {
      this.validateAnnotatedNonNull(var1);
   }

   private void validateGlideOptionOverride(ExecutableElement var1) {
      int var2 = this.processorUtil.getOverrideType(var1);
      boolean var3 = this.isMethodInBaseRequestOptions(var1);
      StringBuilder var4;
      if (var3 && var2 == 0) {
         var4 = new StringBuilder();
         var4.append("Accidentally attempting to override a method in BaseRequestOptions. Add an 'override' value in the @GlideOption annotation if this is intentional. Offending method: ");
         var4.append(getQualifiedMethodName(var1));
         throw new IllegalArgumentException(var4.toString());
      } else if (!var3 && var2 != 0) {
         var4 = new StringBuilder();
         var4.append("Requested to override an existing method in BaseRequestOptions, but no such method was found. Offending method: ");
         var4.append(getQualifiedMethodName(var1));
         throw new IllegalArgumentException(var4.toString());
      }
   }

   private static void validateGlideOptionParameters(ExecutableElement var0) {
      StringBuilder var1;
      if (!var0.getParameters().isEmpty()) {
         TypeMirror var2 = ((VariableElement)var0.getParameters().get(0)).asType();
         if (!isBaseRequestOptions(var2)) {
            var1 = new StringBuilder();
            var1.append("@GlideOption methods must take a BaseRequestOptions<?> object as their first parameter, but the first parameter in ");
            var1.append(getQualifiedMethodName(var0));
            var1.append(" is ");
            var1.append(var2);
            throw new IllegalArgumentException(var1.toString());
         }
      } else {
         var1 = new StringBuilder();
         var1.append("@GlideOption methods must take a BaseRequestOptions<?> object as their first parameter, but ");
         var1.append(getQualifiedMethodName(var0));
         var1.append(" has none");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   private void validateGlideType(ExecutableElement var1) {
      TypeMirror var2 = var1.getReturnType();
      this.validateGlideTypeAnnotations(var1);
      if (this.isRequestBuilder(var2) && this.typeMatchesExpected(var2, var1)) {
         validateGlideTypeParameters(var1);
      } else {
         String var3 = this.getGlideTypeValue(var1);
         StringBuilder var4 = new StringBuilder();
         var4.append("@GlideType methods should return a RequestBuilder<");
         var4.append(var3);
         var4.append("> object, but ");
         var4.append(getQualifiedMethodName(var1));
         var4.append(" returns: ");
         var4.append(var2);
         var4.append(". If you're using old style @GlideType methods, your method may have a void return type, but doing so is deprecated and support will be removed in a future version");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   private void validateGlideTypeAnnotations(ExecutableElement var1) {
      this.validateAnnotatedNonNull(var1);
   }

   private static void validateGlideTypeParameters(ExecutableElement var0) {
      if (var0.getParameters().size() == 1) {
         TypeMirror var3 = ((VariableElement)var0.getParameters().get(0)).asType();
         if (!var3.toString().startsWith("com.bumptech.glide.RequestBuilder")) {
            StringBuilder var2 = new StringBuilder();
            var2.append("@GlideType methods must take a RequestBuilder object as their first and only parameter, but given: ");
            var2.append(var3);
            var2.append(" for: ");
            var2.append(getQualifiedMethodName(var0));
            throw new IllegalArgumentException(var2.toString());
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("@GlideType methods must take a RequestBuilder object as their first and only parameter, but given multiple for: ");
         var1.append(getQualifiedMethodName(var0));
         throw new IllegalArgumentException(var1.toString());
      }
   }

   void validateExtension(TypeElement var1) {
      if (var1.getModifiers().contains(Modifier.PUBLIC)) {
         Iterator var3 = var1.getEnclosedElements().iterator();

         while(var3.hasNext()) {
            Element var4 = (Element)var3.next();
            if (var4.getKind() == ElementKind.CONSTRUCTOR) {
               validateExtensionConstructor(var4);
            } else if (var4.getKind() == ElementKind.METHOD) {
               ExecutableElement var5 = (ExecutableElement)var4;
               if (var5.getAnnotation(GlideOption.class) != null) {
                  this.validateGlideOption(var5);
               } else if (var5.getAnnotation(GlideType.class) != null) {
                  this.validateGlideType(var5);
               }
            }
         }

      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("RequestOptionsExtensions must be public, including: ");
         var2.append(getName(var1));
         throw new IllegalArgumentException(var2.toString());
      }
   }
}
