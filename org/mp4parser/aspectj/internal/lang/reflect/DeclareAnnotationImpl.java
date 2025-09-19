package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.annotation.Annotation;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.DeclareAnnotation;
import org.mp4parser.aspectj.lang.reflect.SignaturePattern;
import org.mp4parser.aspectj.lang.reflect.TypePattern;

public class DeclareAnnotationImpl implements DeclareAnnotation {
   private String annText;
   private AjType<?> declaringType;
   private DeclareAnnotation.Kind kind;
   private SignaturePattern signaturePattern;
   private Annotation theAnnotation;
   private TypePattern typePattern;

   public DeclareAnnotationImpl(AjType<?> var1, String var2, String var3, Annotation var4, String var5) {
      this.declaringType = var1;
      if (var2.equals("at_type")) {
         this.kind = DeclareAnnotation.Kind.Type;
      } else if (var2.equals("at_field")) {
         this.kind = DeclareAnnotation.Kind.Field;
      } else if (var2.equals("at_method")) {
         this.kind = DeclareAnnotation.Kind.Method;
      } else {
         if (!var2.equals("at_constructor")) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Unknown declare annotation kind: ");
            var6.append(var2);
            throw new IllegalStateException(var6.toString());
         }

         this.kind = DeclareAnnotation.Kind.Constructor;
      }

      if (this.kind == DeclareAnnotation.Kind.Type) {
         this.typePattern = new TypePatternImpl(var3);
      } else {
         this.signaturePattern = new SignaturePatternImpl(var3);
      }

      this.theAnnotation = var4;
      this.annText = var5;
   }

   public Annotation getAnnotation() {
      return this.theAnnotation;
   }

   public String getAnnotationAsText() {
      return this.annText;
   }

   public AjType<?> getDeclaringType() {
      return this.declaringType;
   }

   public DeclareAnnotation.Kind getKind() {
      return this.kind;
   }

   public SignaturePattern getSignaturePattern() {
      return this.signaturePattern;
   }

   public TypePattern getTypePattern() {
      return this.typePattern;
   }

   public String toString() {
      StringBuffer var2 = new StringBuffer();
      var2.append("declare @");
      int var1 = null.$SwitchMap$org$aspectj$lang$reflect$DeclareAnnotation$Kind[this.getKind().ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 == 4) {
                  var2.append("constructor : ");
                  var2.append(this.getSignaturePattern().asString());
               }
            } else {
               var2.append("field : ");
               var2.append(this.getSignaturePattern().asString());
            }
         } else {
            var2.append("method : ");
            var2.append(this.getSignaturePattern().asString());
         }
      } else {
         var2.append("type : ");
         var2.append(this.getTypePattern().asString());
      }

      var2.append(" : ");
      var2.append(this.getAnnotationAsText());
      return var2.toString();
   }
}
