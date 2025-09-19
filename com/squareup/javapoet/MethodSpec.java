package com.squareup.javapoet;

import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.ExecutableType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.type.TypeVariable;
import javax.lang.model.util.Types;

public final class MethodSpec {
   static final String CONSTRUCTOR = "<init>";
   public final List<AnnotationSpec> annotations;
   public final CodeBlock code;
   public final CodeBlock defaultValue;
   public final List<TypeName> exceptions;
   public final CodeBlock javadoc;
   public final Set<Modifier> modifiers;
   public final String name;
   public final List<ParameterSpec> parameters;
   public final TypeName returnType;
   public final List<TypeVariableName> typeVariables;
   public final boolean varargs;

   private MethodSpec(Builder var1) {
      CodeBlock var3 = var1.code.build();
      boolean var2;
      if (!var3.isEmpty() && var1.modifiers.contains(Modifier.ABSTRACT)) {
         var2 = false;
      } else {
         var2 = true;
      }

      Util.checkArgument(var2, "abstract method %s cannot have code", var1.name);
      if (var1.varargs && !this.lastParameterIsArray(var1.parameters)) {
         var2 = false;
      } else {
         var2 = true;
      }

      Util.checkArgument(var2, "last parameter of varargs method %s must be an array", var1.name);
      this.name = (String)Util.checkNotNull(var1.name, "name == null");
      this.javadoc = var1.javadoc.build();
      this.annotations = Util.immutableList(var1.annotations);
      this.modifiers = Util.immutableSet(var1.modifiers);
      this.typeVariables = Util.immutableList(var1.typeVariables);
      this.returnType = var1.returnType;
      this.parameters = Util.immutableList(var1.parameters);
      this.varargs = var1.varargs;
      this.exceptions = Util.immutableList(var1.exceptions);
      this.defaultValue = var1.defaultValue;
      this.code = var3;
   }

   // $FF: synthetic method
   MethodSpec(Builder var1, Object var2) {
      this(var1);
   }

   public static Builder constructorBuilder() {
      return new Builder("<init>");
   }

   private boolean lastParameterIsArray(List<ParameterSpec> var1) {
      boolean var3 = var1.isEmpty();
      boolean var2 = true;
      if (var3 || TypeName.arrayComponent(((ParameterSpec)var1.get(var1.size() - 1)).type) == null) {
         var2 = false;
      }

      return var2;
   }

   public static Builder methodBuilder(String var0) {
      return new Builder(var0);
   }

   public static Builder overriding(ExecutableElement var0) {
      Util.checkNotNull(var0, "method == null");
      Set var2 = var0.getModifiers();
      if (!var2.contains(Modifier.PRIVATE) && !var2.contains(Modifier.FINAL) && !var2.contains(Modifier.STATIC)) {
         Builder var1 = methodBuilder(var0.getSimpleName().toString());
         var1.addAnnotation(Override.class);
         LinkedHashSet var5 = new LinkedHashSet(var2);
         var5.remove(Modifier.ABSTRACT);
         var5.remove(Util.DEFAULT);
         var1.addModifiers((Iterable)var5);
         Iterator var6 = var0.getTypeParameters().iterator();

         while(var6.hasNext()) {
            var1.addTypeVariable(TypeVariableName.get((TypeVariable)((TypeParameterElement)var6.next()).asType()));
         }

         var1.returns(TypeName.get(var0.getReturnType()));
         var1.addParameters(ParameterSpec.parametersOf(var0));
         var1.varargs(var0.isVarArgs());
         Iterator var4 = var0.getThrownTypes().iterator();

         while(var4.hasNext()) {
            var1.addException(TypeName.get((TypeMirror)var4.next()));
         }

         return var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("cannot override method with modifiers: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static Builder overriding(ExecutableElement var0, DeclaredType var1, Types var2) {
      ExecutableType var8 = (ExecutableType)var2.asMemberOf(var1, var0);
      List var7 = var8.getParameterTypes();
      TypeMirror var9 = var8.getReturnType();
      Builder var6 = overriding(var0);
      var6.returns(TypeName.get(var9));
      int var4 = var6.parameters.size();

      for(int var3 = 0; var3 < var4; ++var3) {
         ParameterSpec var5 = (ParameterSpec)var6.parameters.get(var3);
         TypeName var10 = TypeName.get((TypeMirror)var7.get(var3));
         var6.parameters.set(var3, var5.toBuilder(var10, var5.name).build());
      }

      return var6;
   }

   void emit(CodeWriter var1, String var2, Set<Modifier> var3) throws IOException {
      var1.emitJavadoc(this.javadoc);
      var1.emitAnnotations(this.annotations, false);
      var1.emitModifiers(this.modifiers, var3);
      if (!this.typeVariables.isEmpty()) {
         var1.emitTypeVariables(this.typeVariables);
         var1.emit(" ");
      }

      if (this.isConstructor()) {
         var1.emit("$L(", var2);
      } else {
         var1.emit("$T $L(", this.returnType, this.name);
      }

      Iterator var9 = this.parameters.iterator();

      boolean var4;
      for(var4 = true; var9.hasNext(); var4 = false) {
         ParameterSpec var6 = (ParameterSpec)var9.next();
         if (!var4) {
            var1.emit(",").emitWrappingSpace();
         }

         boolean var5;
         if (!var9.hasNext() && this.varargs) {
            var5 = true;
         } else {
            var5 = false;
         }

         var6.emit(var1, var5);
      }

      var1.emit(")");
      CodeBlock var7 = this.defaultValue;
      if (var7 != null && !var7.isEmpty()) {
         var1.emit(" default ");
         var1.emit(this.defaultValue);
      }

      if (!this.exceptions.isEmpty()) {
         var1.emitWrappingSpace().emit("throws");
         Iterator var8 = this.exceptions.iterator();

         for(var4 = true; var8.hasNext(); var4 = false) {
            TypeName var10 = (TypeName)var8.next();
            if (!var4) {
               var1.emit(",");
            }

            var1.emitWrappingSpace().emit("$T", var10);
         }
      }

      if (this.hasModifier(Modifier.ABSTRACT)) {
         var1.emit(";\n");
      } else if (this.hasModifier(Modifier.NATIVE)) {
         var1.emit(this.code);
         var1.emit(";\n");
      } else {
         var1.emit(" {\n");
         var1.indent();
         var1.emit(this.code);
         var1.unindent();
         var1.emit("}\n");
      }

   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() != var1.getClass() ? false : this.toString().equals(var1.toString());
      }
   }

   public boolean hasModifier(Modifier var1) {
      return this.modifiers.contains(var1);
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public boolean isConstructor() {
      return this.name.equals("<init>");
   }

   public Builder toBuilder() {
      Builder var1 = new Builder(this.name);
      var1.javadoc.add(this.javadoc);
      var1.annotations.addAll(this.annotations);
      var1.modifiers.addAll(this.modifiers);
      var1.typeVariables.addAll(this.typeVariables);
      var1.returnType = this.returnType;
      var1.parameters.addAll(this.parameters);
      var1.exceptions.addAll(this.exceptions);
      var1.code.add(this.code);
      var1.varargs = this.varargs;
      var1.defaultValue = this.defaultValue;
      return var1;
   }

   public String toString() {
      StringWriter var1 = new StringWriter();

      try {
         CodeWriter var2 = new CodeWriter(var1);
         this.emit(var2, "Constructor", Collections.emptySet());
         String var4 = var1.toString();
         return var4;
      } catch (IOException var3) {
         throw new AssertionError();
      }
   }

   public static final class Builder {
      private final List<AnnotationSpec> annotations;
      private final CodeBlock.Builder code;
      private CodeBlock defaultValue;
      private final Set<TypeName> exceptions;
      private final CodeBlock.Builder javadoc;
      private final List<Modifier> modifiers;
      private final String name;
      private final List<ParameterSpec> parameters;
      private TypeName returnType;
      private List<TypeVariableName> typeVariables;
      private boolean varargs;

      private Builder(String var1) {
         this.javadoc = CodeBlock.builder();
         this.annotations = new ArrayList();
         this.modifiers = new ArrayList();
         this.typeVariables = new ArrayList();
         this.parameters = new ArrayList();
         this.exceptions = new LinkedHashSet();
         this.code = CodeBlock.builder();
         Util.checkNotNull(var1, "name == null");
         boolean var2;
         if (!var1.equals("<init>") && !SourceVersion.isName(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         Util.checkArgument(var2, "not a valid name: %s", var1);
         this.name = var1;
         TypeName var3;
         if (var1.equals("<init>")) {
            var3 = null;
         } else {
            var3 = TypeName.VOID;
         }

         this.returnType = var3;
      }

      // $FF: synthetic method
      Builder(String var1, Object var2) {
         this(var1);
      }

      public Builder addAnnotation(AnnotationSpec var1) {
         this.annotations.add(var1);
         return this;
      }

      public Builder addAnnotation(ClassName var1) {
         this.annotations.add(AnnotationSpec.builder(var1).build());
         return this;
      }

      public Builder addAnnotation(Class<?> var1) {
         return this.addAnnotation(ClassName.get(var1));
      }

      public Builder addAnnotations(Iterable<AnnotationSpec> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "annotationSpecs == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            AnnotationSpec var4 = (AnnotationSpec)var3.next();
            this.annotations.add(var4);
         }

         return this;
      }

      public Builder addCode(CodeBlock var1) {
         this.code.add(var1);
         return this;
      }

      public Builder addCode(String var1, Object... var2) {
         this.code.add(var1, var2);
         return this;
      }

      public Builder addComment(String var1, Object... var2) {
         CodeBlock.Builder var3 = this.code;
         StringBuilder var4 = new StringBuilder();
         var4.append("// ");
         var4.append(var1);
         var4.append("\n");
         var3.add(var4.toString(), var2);
         return this;
      }

      public Builder addException(TypeName var1) {
         this.exceptions.add(var1);
         return this;
      }

      public Builder addException(Type var1) {
         return this.addException(TypeName.get(var1));
      }

      public Builder addExceptions(Iterable<? extends TypeName> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "exceptions == null");
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            TypeName var3 = (TypeName)var4.next();
            this.exceptions.add(var3);
         }

         return this;
      }

      public Builder addJavadoc(CodeBlock var1) {
         this.javadoc.add(var1);
         return this;
      }

      public Builder addJavadoc(String var1, Object... var2) {
         this.javadoc.add(var1, var2);
         return this;
      }

      public Builder addModifiers(Iterable<Modifier> var1) {
         Util.checkNotNull(var1, "modifiers == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            Modifier var2 = (Modifier)var3.next();
            this.modifiers.add(var2);
         }

         return this;
      }

      public Builder addModifiers(Modifier... var1) {
         Util.checkNotNull(var1, "modifiers == null");
         Collections.addAll(this.modifiers, var1);
         return this;
      }

      public Builder addNamedCode(String var1, Map<String, ?> var2) {
         this.code.addNamed(var1, var2);
         return this;
      }

      public Builder addParameter(ParameterSpec var1) {
         this.parameters.add(var1);
         return this;
      }

      public Builder addParameter(TypeName var1, String var2, Modifier... var3) {
         return this.addParameter(ParameterSpec.builder(var1, var2, var3).build());
      }

      public Builder addParameter(Type var1, String var2, Modifier... var3) {
         return this.addParameter(TypeName.get(var1), var2, var3);
      }

      public Builder addParameters(Iterable<ParameterSpec> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "parameterSpecs == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            ParameterSpec var4 = (ParameterSpec)var3.next();
            this.parameters.add(var4);
         }

         return this;
      }

      public Builder addStatement(String var1, Object... var2) {
         this.code.addStatement(var1, var2);
         return this;
      }

      public Builder addTypeVariable(TypeVariableName var1) {
         this.typeVariables.add(var1);
         return this;
      }

      public Builder addTypeVariables(Iterable<TypeVariableName> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "typeVariables == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            TypeVariableName var4 = (TypeVariableName)var3.next();
            this.typeVariables.add(var4);
         }

         return this;
      }

      public Builder beginControlFlow(String var1, Object... var2) {
         this.code.beginControlFlow(var1, var2);
         return this;
      }

      public MethodSpec build() {
         return new MethodSpec(this);
      }

      public Builder defaultValue(CodeBlock var1) {
         boolean var2;
         if (this.defaultValue == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkState(var2, "defaultValue was already set");
         this.defaultValue = (CodeBlock)Util.checkNotNull(var1, "codeBlock == null");
         return this;
      }

      public Builder defaultValue(String var1, Object... var2) {
         return this.defaultValue(CodeBlock.of(var1, var2));
      }

      public Builder endControlFlow() {
         this.code.endControlFlow();
         return this;
      }

      public Builder endControlFlow(String var1, Object... var2) {
         this.code.endControlFlow(var1, var2);
         return this;
      }

      public Builder nextControlFlow(String var1, Object... var2) {
         this.code.nextControlFlow(var1, var2);
         return this;
      }

      public Builder returns(TypeName var1) {
         Util.checkState(this.name.equals("<init>") ^ true, "constructor cannot have return type.");
         this.returnType = var1;
         return this;
      }

      public Builder returns(Type var1) {
         return this.returns(TypeName.get(var1));
      }

      public Builder varargs() {
         return this.varargs(true);
      }

      public Builder varargs(boolean var1) {
         this.varargs = var1;
         return this;
      }
   }
}
