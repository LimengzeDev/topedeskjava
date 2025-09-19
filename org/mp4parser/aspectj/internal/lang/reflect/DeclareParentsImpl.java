package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.reflect.Type;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.DeclareParents;
import org.mp4parser.aspectj.lang.reflect.TypePattern;

public class DeclareParentsImpl implements DeclareParents {
   private AjType<?> declaringType;
   private String firstMissingTypeName;
   private boolean isExtends;
   private Type[] parents;
   private boolean parentsError = false;
   private String parentsString;
   private TypePattern targetTypesPattern;

   public DeclareParentsImpl(String var1, String var2, boolean var3, AjType<?> var4) {
      this.targetTypesPattern = new TypePatternImpl(var1);
      this.isExtends = var3;
      this.declaringType = var4;
      this.parentsString = var2;

      try {
         this.parents = StringToType.commaSeparatedListToTypeArray(var2, var4.getJavaClass());
      } catch (ClassNotFoundException var5) {
         this.parentsError = true;
         this.firstMissingTypeName = var5.getMessage();
      }

   }

   public AjType getDeclaringType() {
      return this.declaringType;
   }

   public Type[] getParentTypes() throws ClassNotFoundException {
      if (!this.parentsError) {
         return this.parents;
      } else {
         throw new ClassNotFoundException(this.firstMissingTypeName);
      }
   }

   public TypePattern getTargetTypesPattern() {
      return this.targetTypesPattern;
   }

   public boolean isExtends() {
      return this.isExtends;
   }

   public boolean isImplements() {
      return this.isExtends ^ true;
   }

   public String toString() {
      StringBuffer var2 = new StringBuffer();
      var2.append("declare parents : ");
      var2.append(this.getTargetTypesPattern().asString());
      String var1;
      if (this.isExtends()) {
         var1 = " extends ";
      } else {
         var1 = " implements ";
      }

      var2.append(var1);
      var2.append(this.parentsString);
      return var2.toString();
   }
}
