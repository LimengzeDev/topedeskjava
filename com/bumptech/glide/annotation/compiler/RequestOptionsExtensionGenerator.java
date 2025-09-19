package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideOption;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.CodeBlock;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.TypeName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.type.TypeKind;

final class RequestOptionsExtensionGenerator {
   private TypeName containingClassName;
   private ProcessorUtil processorUtil;

   RequestOptionsExtensionGenerator(TypeName var1, ProcessorUtil var2) {
      this.containingClassName = var1;
      this.processorUtil = var2;
   }

   private MethodSpec generateMethodsForRequestOptionsExtension(ExecutableElement var1) {
      StringBuilder var11;
      if (var1.getReturnType().getKind() == TypeKind.VOID) {
         var11 = new StringBuilder();
         var11.append("The ");
         var11.append(var1.getSimpleName());
         var11.append(" method annotated with @GlideOption in the ");
         var11.append(var1.getEnclosingElement().getSimpleName());
         var11.append(" @GlideExtension is using a legacy format that is no longer supported. Please change your method definition so that your @GlideModule annotated methods return BaseRequestOptions<?> objects instead of null.");
         throw new IllegalArgumentException(var11.toString());
      } else {
         int var2 = this.processorUtil.getOverrideType(var1);
         String var3 = var1.getSimpleName().toString();
         MethodSpec.Builder var5 = MethodSpec.methodBuilder(var3).addModifiers(new Modifier[]{Modifier.PUBLIC}).addJavadoc(this.processorUtil.generateSeeMethodJavadoc(var1)).varargs(var1.isVarArgs()).returns(this.containingClassName).addAnnotation(AnnotationSpec.builder(SuppressWarnings.class).addMember("value", "$S", new Object[]{"unchecked"}).build());
         List var4 = var1.getParameters().subList(1, var1.getParameters().size());
         List var6 = this.processorUtil.getParameters(var4);
         var5.addParameters(var6);
         Iterator var12;
         if (var2 == 1) {
            var5.addJavadoc(this.processorUtil.generateSeeMethodJavadoc(this.containingClassName, var3, var4)).addAnnotation(Override.class);
            ArrayList var7 = new ArrayList();
            var7.add(var1.getSimpleName().toString());
            StringBuilder var13 = new StringBuilder();
            var11 = var13;
            if (!var6.isEmpty()) {
               var12 = var6.iterator();

               while(var12.hasNext()) {
                  ParameterSpec var8 = (ParameterSpec)var12.next();
                  var13.append("$L, ");
                  var7.add(var8.name);
               }

               var11 = new StringBuilder(var13.substring(0, var13.length() - 2));
            }

            CodeBlock.Builder var14 = CodeBlock.builder();
            StringBuilder var17 = new StringBuilder();
            var17.append("super.$N(");
            var17.append(var11);
            var17.append(")");
            var3 = var14.add(var17.toString(), var7.toArray(new Object[0])).build().toString();
         } else {
            var3 = "this";
         }

         ArrayList var15 = new ArrayList();
         StringBuilder var16 = new StringBuilder("return ($T) $T.$L($L, ");
         var15.add(this.containingClassName);
         var15.add(ClassName.get(var1.getEnclosingElement().asType()));
         var15.add(var1.getSimpleName().toString());
         var15.add(var3);
         if (!var6.isEmpty()) {
            var12 = var6.iterator();

            while(var12.hasNext()) {
               ParameterSpec var9 = (ParameterSpec)var12.next();
               var16.append("$L, ");
               var15.add(var9.name);
            }
         }

         StringBuilder var10 = new StringBuilder(var16.substring(0, var16.length() - 2));
         var10.append(")");
         var5.addStatement(var10.toString(), var15.toArray(new Object[0]));
         var5.addAnnotation(this.processorUtil.checkResult()).addAnnotation(this.processorUtil.nonNull());
         return var5.build();
      }
   }

   List<MethodSpec> generateInstanceMethodsForExtensions(Set<String> var1) {
      List var2 = this.getRequestOptionExtensionMethods(var1);
      ArrayList var3 = new ArrayList(var2.size());
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         var3.add(this.generateMethodsForRequestOptionsExtension((ExecutableElement)var4.next()));
      }

      return var3;
   }

   List<ExecutableElement> getRequestOptionExtensionMethods(Set<String> var1) {
      return this.processorUtil.findAnnotatedElementsInClasses(var1, GlideOption.class);
   }
}
