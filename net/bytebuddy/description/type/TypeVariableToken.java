package net.bytebuddy.description.type;

import java.util.Collections;
import java.util.List;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

public class TypeVariableToken implements ByteCodeElement.Token<TypeVariableToken> {
   private final List<? extends AnnotationDescription> annotations;
   private final List<? extends TypeDescription.Generic> bounds;
   private transient int hashCode;
   private final String symbol;

   public TypeVariableToken(String var1, List<? extends TypeDescription.Generic> var2) {
      this(var1, var2, Collections.emptyList());
   }

   public TypeVariableToken(String var1, List<? extends TypeDescription.Generic> var2, List<? extends AnnotationDescription> var3) {
      this.symbol = var1;
      this.bounds = var2;
      this.annotations = var3;
   }

   public static TypeVariableToken of(TypeDescription.Generic var0, ElementMatcher<? super TypeDescription> var1) {
      return new TypeVariableToken(var0.getSymbol(), var0.getUpperBounds().accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(var1)), var0.getDeclaredAnnotations());
   }

   public TypeVariableToken accept(TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var1) {
      return new TypeVariableToken(this.symbol, this.getBounds().accept(var1), this.annotations);
   }

   public boolean equals(@MaybeNull Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TypeVariableToken)) {
         return false;
      } else {
         TypeVariableToken var3 = (TypeVariableToken)var1;
         if (!this.symbol.equals(var3.symbol) || !this.bounds.equals(var3.bounds) || !this.annotations.equals(var3.annotations)) {
            var2 = false;
         }

         return var2;
      }
   }

   public AnnotationList getAnnotations() {
      return new AnnotationList.Explicit(this.annotations);
   }

   public TypeList.Generic getBounds() {
      return new TypeList.Generic.Explicit(this.bounds);
   }

   public String getSymbol() {
      return this.symbol;
   }

   @CachedReturnPlugin.Enhance("hashCode")
   public int hashCode() {
      int var1;
      if (this.hashCode != 0) {
         var1 = 0;
      } else {
         var1 = (this.symbol.hashCode() * 31 + this.bounds.hashCode()) * 31 + this.annotations.hashCode();
      }

      if (var1 == 0) {
         var1 = this.hashCode;
      } else {
         this.hashCode = var1;
      }

      return var1;
   }

   public String toString() {
      return this.symbol;
   }
}
