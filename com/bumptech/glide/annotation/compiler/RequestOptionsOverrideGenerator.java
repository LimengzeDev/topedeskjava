package com.bumptech.glide.annotation.compiler;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.CodeBlock;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.TypeName;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;

final class RequestOptionsOverrideGenerator {
   private final TypeElement baseRequestOptionsType;
   private ProcessorUtil processorUtil;

   RequestOptionsOverrideGenerator(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processorUtil = var2;
      this.baseRequestOptionsType = var1.getElementUtils().getTypeElement("com.bumptech.glide.request.BaseRequestOptions");
   }

   private MethodSpec generateRequestOptionOverride(TypeName var1, ExecutableElement var2) {
      MethodSpec.Builder var3 = this.processorUtil.overriding(var2).returns(var1);
      var3.addCode(CodeBlock.builder().add("return ($T) super.$N(", new Object[]{var1, var2.getSimpleName()}).add(FluentIterable.from(var3.build().parameters).transform(new Function<ParameterSpec, String>(this) {
         final RequestOptionsOverrideGenerator this$0;

         {
            this.this$0 = var1;
         }

         public String apply(ParameterSpec var1) {
            return var1.name;
         }
      }).join(Joiner.on(", ")), new Object[0]).add(");\n", new Object[0]).build());
      if (var2.getSimpleName().toString().contains("transform") && var2.isVarArgs()) {
         var3.addModifiers(new Modifier[]{Modifier.FINAL}).addAnnotation(SafeVarargs.class).addAnnotation(AnnotationSpec.builder(SuppressWarnings.class).addMember("value", "$S", new Object[]{"varargs"}).build());
      }

      Iterator var4 = var2.getAnnotationMirrors().iterator();

      while(var4.hasNext()) {
         var3.addAnnotation(AnnotationSpec.get((AnnotationMirror)var4.next()));
      }

      return var3.build();
   }

   List<MethodSpec> generateInstanceMethodOverridesForRequestOptions(TypeName var1) {
      return this.generateInstanceMethodOverridesForRequestOptions(var1, Collections.emptySet());
   }

   List<MethodSpec> generateInstanceMethodOverridesForRequestOptions(TypeName var1, Set<String> var2) {
      ProcessorUtil var4 = this.processorUtil;
      TypeElement var3 = this.baseRequestOptionsType;
      return FluentIterable.from(var4.findInstanceMethodsReturning(var3, var3)).filter(new Predicate<ExecutableElement>(this, var2) {
         final RequestOptionsOverrideGenerator this$0;
         final Set val$excludedMethods;

         {
            this.this$0 = var1;
            this.val$excludedMethods = var2;
         }

         public boolean apply(ExecutableElement var1) {
            return this.val$excludedMethods.contains(var1.getSimpleName().toString()) ^ true;
         }
      }).transform(new Function<ExecutableElement, MethodSpec>(this, var1) {
         final RequestOptionsOverrideGenerator this$0;
         final TypeName val$typeToOverrideIn;

         {
            this.this$0 = var1;
            this.val$typeToOverrideIn = var2;
         }

         public MethodSpec apply(ExecutableElement var1) {
            return this.this$0.generateRequestOptionOverride(this.val$typeToOverrideIn, var1);
         }
      }).toList();
   }
}
