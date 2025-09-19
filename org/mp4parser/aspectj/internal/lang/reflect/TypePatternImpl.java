package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.TypePattern;

public class TypePatternImpl implements TypePattern {
   private String typePattern;

   public TypePatternImpl(String var1) {
      this.typePattern = var1;
   }

   public String asString() {
      return this.typePattern;
   }

   public String toString() {
      return this.asString();
   }
}
