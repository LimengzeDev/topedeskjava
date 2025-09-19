package org.mp4parser.aspectj.internal.lang.reflect;

import java.util.StringTokenizer;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.DeclarePrecedence;
import org.mp4parser.aspectj.lang.reflect.TypePattern;

public class DeclarePrecedenceImpl implements DeclarePrecedence {
   private AjType<?> declaringType;
   private TypePattern[] precedenceList;
   private String precedenceString;

   public DeclarePrecedenceImpl(String var1, AjType var2) {
      this.declaringType = var2;
      this.precedenceString = var1;
      String var5 = var1;
      if (var1.startsWith("(")) {
         var5 = var1.substring(1, var1.length() - 1);
      }

      StringTokenizer var4 = new StringTokenizer(var5, ",");
      this.precedenceList = new TypePattern[var4.countTokens()];
      int var3 = 0;

      while(true) {
         TypePattern[] var6 = this.precedenceList;
         if (var3 >= var6.length) {
            return;
         }

         var6[var3] = new TypePatternImpl(var4.nextToken().trim());
         ++var3;
      }
   }

   public AjType getDeclaringType() {
      return this.declaringType;
   }

   public TypePattern[] getPrecedenceOrder() {
      return this.precedenceList;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("declare precedence : ");
      var1.append(this.precedenceString);
      return var1.toString();
   }
}
