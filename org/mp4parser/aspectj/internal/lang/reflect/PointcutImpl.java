package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.reflect.Method;
import java.util.StringTokenizer;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;
import org.mp4parser.aspectj.lang.reflect.Pointcut;
import org.mp4parser.aspectj.lang.reflect.PointcutExpression;

public class PointcutImpl implements Pointcut {
   private final Method baseMethod;
   private final AjType declaringType;
   private final String name;
   private String[] parameterNames = new String[0];
   private final PointcutExpression pc;

   protected PointcutImpl(String var1, String var2, Method var3, AjType var4, String var5) {
      this.name = var1;
      this.pc = new PointcutExpressionImpl(var2);
      this.baseMethod = var3;
      this.declaringType = var4;
      this.parameterNames = this.splitOnComma(var5);
   }

   private String[] splitOnComma(String var1) {
      StringTokenizer var5 = new StringTokenizer(var1, ",");
      int var3 = var5.countTokens();
      String[] var4 = new String[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2] = var5.nextToken().trim();
      }

      return var4;
   }

   public AjType getDeclaringType() {
      return this.declaringType;
   }

   public int getModifiers() {
      return this.baseMethod.getModifiers();
   }

   public String getName() {
      return this.name;
   }

   public String[] getParameterNames() {
      return this.parameterNames;
   }

   public AjType<?>[] getParameterTypes() {
      Class[] var4 = this.baseMethod.getParameterTypes();
      int var2 = var4.length;
      AjType[] var3 = new AjType[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = AjTypeSystem.getAjType(var4[var1]);
      }

      return var3;
   }

   public PointcutExpression getPointcutExpression() {
      return this.pc;
   }

   public String toString() {
      StringBuffer var5 = new StringBuffer();
      var5.append(this.getName());
      var5.append("(");
      AjType[] var3 = this.getParameterTypes();
      int var1 = 0;

      while(var1 < var3.length) {
         var5.append(var3[var1].getName());
         String[] var4 = this.parameterNames;
         if (var4 != null && var4[var1] != null) {
            var5.append(" ");
            var5.append(this.parameterNames[var1]);
         }

         int var2 = var1 + 1;
         var1 = var2;
         if (var2 < var3.length) {
            var5.append(",");
            var1 = var2;
         }
      }

      var5.append(") : ");
      var5.append(this.getPointcutExpression().asString());
      return var5.toString();
   }
}
