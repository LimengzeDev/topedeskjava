package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;
import org.mp4parser.aspectj.lang.reflect.InterTypeFieldDeclaration;

public class InterTypeFieldDeclarationImpl extends InterTypeDeclarationImpl implements InterTypeFieldDeclaration {
   private Type genericType;
   private String name;
   private AjType<?> type;

   public InterTypeFieldDeclarationImpl(AjType<?> var1, String var2, int var3, String var4, AjType<?> var5, Type var6) {
      super(var1, var2, var3);
      this.name = var4;
      this.type = var5;
      this.genericType = var6;
   }

   public InterTypeFieldDeclarationImpl(AjType<?> var1, AjType<?> var2, Field var3) {
      super(var1, var2, var3.getModifiers());
      this.name = var3.getName();
      this.type = AjTypeSystem.getAjType(var3.getType());
      Type var4 = var3.getGenericType();
      if (var4 instanceof Class) {
         this.genericType = AjTypeSystem.getAjType((Class)var4);
      } else {
         this.genericType = var4;
      }

   }

   public Type getGenericType() {
      return this.genericType;
   }

   public String getName() {
      return this.name;
   }

   public AjType<?> getType() {
      return this.type;
   }

   public String toString() {
      StringBuffer var1 = new StringBuffer();
      var1.append(Modifier.toString(this.getModifiers()));
      var1.append(" ");
      var1.append(this.getType().toString());
      var1.append(" ");
      var1.append(this.targetTypeName);
      var1.append(".");
      var1.append(this.getName());
      return var1.toString();
   }
}
