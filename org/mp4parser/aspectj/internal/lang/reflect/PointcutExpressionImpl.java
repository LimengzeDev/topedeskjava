package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.PointcutExpression;

public class PointcutExpressionImpl implements PointcutExpression {
   private String expression;

   public PointcutExpressionImpl(String var1) {
      this.expression = var1;
   }

   public String asString() {
      return this.expression;
   }

   public String toString() {
      return this.asString();
   }
}
