package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;
import org.mp4parser.aspectj.lang.reflect.InterTypeMethodDeclaration;

public class InterTypeMethodDeclarationImpl extends InterTypeDeclarationImpl implements InterTypeMethodDeclaration {
   private Method baseMethod;
   private AjType<?>[] exceptionTypes;
   private Type[] genericParameterTypes;
   private Type genericReturnType;
   private String name;
   private int parameterAdjustmentFactor = 1;
   private AjType<?>[] parameterTypes;
   private AjType<?> returnType;

   public InterTypeMethodDeclarationImpl(AjType<?> var1, String var2, int var3, String var4, Method var5) {
      super(var1, var2, var3);
      this.name = var4;
      this.baseMethod = var5;
   }

   public InterTypeMethodDeclarationImpl(AjType<?> var1, AjType<?> var2, Method var3, int var4) {
      super(var1, var2, var4);
      this.parameterAdjustmentFactor = 0;
      this.name = var3.getName();
      this.baseMethod = var3;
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
      int var1 = this.parameterAdjustmentFactor;

      AjType[] var3;
      for(var3 = new AjType[var2 - var1]; var1 < var4.length; ++var1) {
         if (var4[var1] instanceof Class) {
            var3[var1 - this.parameterAdjustmentFactor] = AjTypeSystem.getAjType((Class)var4[var1]);
         } else {
            var3[var1 - this.parameterAdjustmentFactor] = var4[var1];
         }
      }

      return var3;
   }

   public Type getGenericReturnType() {
      Type var2 = this.baseMethod.getGenericReturnType();
      Object var1 = var2;
      if (var2 instanceof Class) {
         var1 = AjTypeSystem.getAjType((Class)var2);
      }

      return (Type)var1;
   }

   public String getName() {
      return this.name;
   }

   public AjType<?>[] getParameterTypes() {
      Class[] var3 = this.baseMethod.getParameterTypes();
      int var2 = var3.length;
      int var1 = this.parameterAdjustmentFactor;

      AjType[] var4;
      for(var4 = new AjType[var2 - var1]; var1 < var3.length; ++var1) {
         var4[var1 - this.parameterAdjustmentFactor] = AjTypeSystem.getAjType(var3[var1]);
      }

      return var4;
   }

   public AjType<?> getReturnType() {
      return AjTypeSystem.getAjType(this.baseMethod.getReturnType());
   }

   public TypeVariable<Method>[] getTypeParameters() {
      return this.baseMethod.getTypeParameters();
   }

   public String toString() {
      StringBuffer var2 = new StringBuffer();
      var2.append(Modifier.toString(this.getModifiers()));
      var2.append(" ");
      var2.append(this.getReturnType().toString());
      var2.append(" ");
      var2.append(this.targetTypeName);
      var2.append(".");
      var2.append(this.getName());
      var2.append("(");
      AjType[] var3 = this.getParameterTypes();

      for(int var1 = 0; var1 < var3.length - 1; ++var1) {
         var2.append(var3[var1].toString());
         var2.append(", ");
      }

      if (var3.length > 0) {
         var2.append(var3[var3.length - 1].toString());
      }

      var2.append(")");
      return var2.toString();
   }
}
