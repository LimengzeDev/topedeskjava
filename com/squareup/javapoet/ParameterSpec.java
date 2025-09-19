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
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.VariableElement;

public final class ParameterSpec {
   public final List<AnnotationSpec> annotations;
   public final Set<Modifier> modifiers;
   public final String name;
   public final TypeName type;

   private ParameterSpec(Builder var1) {
      this.name = (String)Util.checkNotNull(var1.name, "name == null");
      this.annotations = Util.immutableList(var1.annotations);
      this.modifiers = Util.immutableSet(var1.modifiers);
      this.type = (TypeName)Util.checkNotNull(var1.type, "type == null");
   }

   // $FF: synthetic method
   ParameterSpec(Builder var1, Object var2) {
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

   public static ParameterSpec get(VariableElement var0) {
      return builder(TypeName.get(var0.asType()), var0.getSimpleName().toString()).addModifiers((Iterable)var0.getModifiers()).build();
   }

   static List<ParameterSpec> parametersOf(ExecutableElement var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.getParameters().iterator();

      while(var2.hasNext()) {
         var1.add(get((VariableElement)var2.next()));
      }

      return var1;
   }

   void emit(CodeWriter var1, boolean var2) throws IOException {
      var1.emitAnnotations(this.annotations, true);
      var1.emitModifiers(this.modifiers);
      if (var2) {
         var1.emit("$T... $L", TypeName.arrayComponent(this.type), this.name);
      } else {
         var1.emit("$T $L", this.type, this.name);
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

   public Builder toBuilder() {
      return this.toBuilder(this.type, this.name);
   }

   Builder toBuilder(TypeName var1, String var2) {
      Builder var3 = new Builder(var1, var2);
      var3.annotations.addAll(this.annotations);
      var3.modifiers.addAll(this.modifiers);
      return var3;
   }

   public String toString() {
      StringWriter var1 = new StringWriter();

      try {
         CodeWriter var2 = new CodeWriter(var1);
         this.emit(var2, false);
         String var4 = var1.toString();
         return var4;
      } catch (IOException var3) {
         throw new AssertionError();
      }
   }

   public static final class Builder {
      private final List<AnnotationSpec> annotations;
      private final List<Modifier> modifiers;
      private final String name;
      private final TypeName type;

      private Builder(TypeName var1, String var2) {
         this.annotations = new ArrayList();
         this.modifiers = new ArrayList();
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
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            AnnotationSpec var4 = (AnnotationSpec)var3.next();
            this.annotations.add(var4);
         }

         return this;
      }

      public Builder addModifiers(Iterable<Modifier> var1) {
         Util.checkNotNull(var1, "modifiers == null");
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            Modifier var3 = (Modifier)var2.next();
            this.modifiers.add(var3);
         }

         return this;
      }

      public Builder addModifiers(Modifier... var1) {
         Collections.addAll(this.modifiers, var1);
         return this;
      }

      public ParameterSpec build() {
         return new ParameterSpec(this);
      }
   }
}
