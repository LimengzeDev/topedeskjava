package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.DeclareErrorOrWarning;
import org.mp4parser.aspectj.lang.reflect.PointcutExpression;

public class DeclareErrorOrWarningImpl implements DeclareErrorOrWarning {
   private AjType declaringType;
   private boolean isError;
   private String msg;
   private PointcutExpression pc;

   public DeclareErrorOrWarningImpl(String var1, String var2, boolean var3, AjType var4) {
      this.pc = new PointcutExpressionImpl(var1);
      this.msg = var2;
      this.isError = var3;
      this.declaringType = var4;
   }

   public AjType getDeclaringType() {
      return this.declaringType;
   }

   public String getMessage() {
      return this.msg;
   }

   public PointcutExpression getPointcutExpression() {
      return this.pc;
   }

   public boolean isError() {
      return this.isError;
   }

   public String toString() {
      StringBuffer var2 = new StringBuffer();
      var2.append("declare ");
      String var1;
      if (this.isError()) {
         var1 = "error : ";
      } else {
         var1 = "warning : ";
      }

      var2.append(var1);
      var2.append(this.getPointcutExpression().asString());
      var2.append(" : ");
      var2.append("\"");
      var2.append(this.getMessage());
      var2.append("\"");
      return var2.toString();
   }
}
