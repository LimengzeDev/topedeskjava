package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;
import org.mp4parser.aspectj.lang.reflect.InterTypeConstructorDeclaration;

public class InterTypeConstructorDeclarationImpl extends InterTypeDeclarationImpl implements InterTypeConstructorDeclaration {
   private Method baseMethod;

   public InterTypeConstructorDeclarationImpl(AjType<?> var1, String var2, int var3, Method var4) {
      super(var1, var2, var3);
      this.baseMethod = var4;
   }

   public AjType<?>[] getExceptionTypes() {
      Class[] var3 = this.baseMethod.getExceptionTypes();
      AjType[] var2 = new AjType[var3.length];

      for(int var1 = 0; var1 < var3.length; ++var1) {
         var2[var1] = AjTypeSystem.getAjType(var3[var1]);
      }

      return var2;
   }

   public Type[] getGenericParameterTypes() {
      Type[] var4 = this.baseMethod.getGenericParameterTypes();
      int var2 = var4.length;
      int var1 = 1;

      AjType[] var3;
      for(var3 = new AjType[var2 - 1]; var1 < var4.length; ++var1) {
         if (var4[var1] instanceof Class) {
            var3[var1 - 1] = AjTypeSystem.getAjType((Class)var4[var1]);
         } else {
            var3[var1 - 1] = var4[var1];
         }
      }

      return var3;
   }

   public AjType<?>[] getParameterTypes() {
      Class[] var3 = this.baseMethod.getParameterTypes();
      int var2 = var3.length;
      int var1 = 1;

      AjType[] var4;
      for(var4 = new AjType[var2 - 1]; var1 < var3.length; ++var1) {
         var4[var1 - 1] = AjTypeSystem.getAjType(var3[var1]);
      }

      return var4;
   }

   public String toString() {
      StringBuffer var3 = new StringBuffer();
      var3.append(Modifier.toString(this.getModifiers()));
      var3.append(" ");
      var3.append(this.targetTypeName);
      var3.append(".new");
      var3.append("(");
      AjType[] var2 = this.getParameterTypes();

      for(int var1 = 0; var1 < var2.length - 1; ++var1) {
         var3.append(var2[var1].toString());
         var3.append(", ");
      }

      if (var2.length > 0) {
         var3.append(var2[var2.length - 1].toString());
      }

      var3.append(")");
      return var3.toString();
   }
}
