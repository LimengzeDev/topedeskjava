package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;
import org.mp4parser.aspectj.lang.reflect.DeclareSoft;
import org.mp4parser.aspectj.lang.reflect.PointcutExpression;

public class DeclareSoftImpl implements DeclareSoft {
   private AjType<?> declaringType;
   private AjType<?> exceptionType;
   private String missingTypeName;
   private PointcutExpression pointcut;

   public DeclareSoftImpl(AjType<?> var1, String var2, String var3) {
      this.declaringType = var1;
      this.pointcut = new PointcutExpressionImpl(var2);

      try {
         this.exceptionType = AjTypeSystem.getAjType(Class.forName(var3, false, var1.getJavaClass().getClassLoader()));
      } catch (ClassNotFoundException var4) {
         this.missingTypeName = var3;
      }

   }

   public AjType getDeclaringType() {
      return this.declaringType;
   }

   public PointcutExpression getPointcutExpression() {
      return this.pointcut;
   }

   public AjType getSoftenedExceptionType() throws ClassNotFoundException {
      if (this.missingTypeName == null) {
         return this.exceptionType;
      } else {
         throw new ClassNotFoundException(this.missingTypeName);
      }
   }

   public String toString() {
      StringBuffer var2 = new StringBuffer();
      var2.append("declare soft : ");
      String var1 = this.missingTypeName;
      if (var1 != null) {
         var2.append(this.exceptionType.getName());
      } else {
         var2.append(var1);
      }

      var2.append(" : ");
      var2.append(this.getPointcutExpression().asString());
      return var2.toString();
   }
}
