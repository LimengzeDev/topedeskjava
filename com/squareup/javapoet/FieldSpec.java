package com.squareup.javapoet;

import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Modifier;

public final class FieldSpec {
   public final List<AnnotationSpec> annotations;
   public final CodeBlock initializer;
   public final CodeBlock javadoc;
   public final Set<Modifier> modifiers;
   public final String name;
   public final TypeName type;

   private FieldSpec(Builder var1) {
      this.type = (TypeName)Util.checkNotNull(var1.type, "type == null");
      this.name = (String)Util.checkNotNull(var1.name, "name == null");
      this.javadoc = var1.javadoc.build();
      this.annotations = Util.immutableList(var1.annotations);
      this.modifiers = Util.immutableSet(var1.modifiers);
      CodeBlock var2;
      if (var1.initializer == null) {
         var2 = CodeBlock.builder().build();
      } else {
         var2 = var1.initializer;
      }

      this.initializer = var2;
   }

   // $FF: synthetic method
   FieldSpec(Builder var1, Object var2) {
      this(var1);
   }

   public static Builder builder(TypeName var0, String var1, Modifier... var2) {
      Util.checkNotNull(var0, "type == null");
      Util.checkArgument(SourceVersion.isName(var1), "not a valid name: %s", var1);
      return (new Builder(var0, var1)).addModifiers(var2);
   }

   public static Builder builder(Type var0, String var1, Modifier... var2) {
      return builder(TypeName.get(var0), var1, var2);
   }

   void emit(CodeWriter var1, Set<Modifier> var2) throws IOException {
      var1.emitJavadoc(this.javadoc);
      var1.emitAnnotations(this.annotations, false);
      var1.emitModifiers(this.modifiers, var2);
      var1.emit("$T $L", this.type, this.name);
      if (!this.initializer.isEmpty()) {
         var1.emit(" = ");
         var1.emit(this.initializer);
      }

      var1.emit(";\n");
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

   public Builder toBuilder() {
      TypeName var3 = this.type;
      String var2 = this.name;
      CodeBlock var1 = null;
      Builder var4 = new Builder(var3, var2);
      var4.javadoc.add(this.javadoc);
      var4.annotations.addAll(this.annotations);
      var4.modifiers.addAll(this.modifiers);
      if (!this.initializer.isEmpty()) {
         var1 = this.initializer;
      }

      var4.initializer = var1;
      return var4;
   }

   public String toString() {
      StringWriter var1 = new StringWriter();

      try {
         CodeWriter var2 = new CodeWriter(var1);
         this.emit(var2, Collections.emptySet());
         String var4 = var1.toString();
         return var4;
      } catch (IOException var3) {
         throw new AssertionError();
      }
   }

   public static final class Builder {
      private final List<AnnotationSpec> annotations;
      private CodeBlock initializer;
      private final CodeBlock.Builder javadoc;
      private final List<Modifier> modifiers;
      private final String name;
      private final TypeName type;

      private Builder(TypeName var1, String var2) {
         this.javadoc = CodeBlock.builder();
         this.annotations = new ArrayList();
         this.modifiers = new ArrayList();
         this.initializer = null;
         this.type = var1;
         this.name = var2;
      }

      // $FF: synthetic method
      Builder(TypeName var1, String var2, Object var3) {
         this(var1, var2);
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
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            AnnotationSpec var3 = (AnnotationSpec)var4.next();
            this.annotations.add(var3);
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

      public Builder addModifiers(Modifier... var1) {
         Collections.addAll(this.modifiers, var1);
         return this;
      }

      public FieldSpec build() {
         return new FieldSpec(this);
      }

      public Builder initializer(CodeBlock var1) {
         boolean var2;
         if (this.initializer == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkState(var2, "initializer was already set");
         this.initializer = (CodeBlock)Util.checkNotNull(var1, "codeBlock == null");
         return this;
      }

      public Builder initializer(String var1, Object... var2) {
         return this.initializer(CodeBlock.of(var1, var2));
      }
   }
}
