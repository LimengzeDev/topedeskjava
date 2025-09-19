package org.mp4parser.aspectj.lang.reflect;

import java.lang.annotation.Annotation;

public interface DeclareAnnotation {
   Annotation getAnnotation();

   String getAnnotationAsText();

   AjType<?> getDeclaringType();

   Kind getKind();

   SignaturePattern getSignaturePattern();

   TypePattern getTypePattern();

   public static enum Kind {
      private static final Kind[] $VALUES;
      Constructor,
      Field,
      Method,
      Type;

      static {
         Kind var1 = new Kind("Field", 0);
         Field = var1;
         Kind var0 = new Kind("Method", 1);
         Method = var0;
         Kind var2 = new Kind("Constructor", 2);
         Constructor = var2;
         Kind var3 = new Kind("Type", 3);
         Type = var3;
         $VALUES = new Kind[]{var1, var0, var2, var3};
      }
   }
}
