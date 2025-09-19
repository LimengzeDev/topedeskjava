package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.InterTypeDeclaration;

public class InterTypeDeclarationImpl implements InterTypeDeclaration {
   private AjType<?> declaringType;
   private int modifiers;
   private AjType<?> targetType;
   protected String targetTypeName;

   public InterTypeDeclarationImpl(AjType<?> var1, String var2, int var3) {
      this.declaringType = var1;
      this.targetTypeName = var2;
      this.modifiers = var3;

      try {
         this.targetType = (AjType)StringToType.stringToType(var2, var1.getJavaClass());
      } catch (ClassNotFoundException var4) {
      }

   }

   public InterTypeDeclarationImpl(AjType<?> var1, AjType<?> var2, int var3) {
      this.declaringType = var1;
      this.targetType = var2;
      this.targetTypeName = var2.getName();
      this.modifiers = var3;
   }

   public AjType<?> getDeclaringType() {
      return this.declaringType;
   }

   public int getModifiers() {
      return this.modifiers;
   }

   public AjType<?> getTargetType() throws ClassNotFoundException {
      AjType var1 = this.targetType;
      if (var1 != null) {
         return var1;
      } else {
         throw new ClassNotFoundException(this.targetTypeName);
      }
   }
}
