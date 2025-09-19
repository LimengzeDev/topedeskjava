package org.mp4parser.aspectj.runtime.reflect;

import java.lang.reflect.Field;
import org.mp4parser.aspectj.lang.reflect.FieldSignature;

public class FieldSignatureImpl extends MemberSignatureImpl implements FieldSignature {
   private Field field;
   Class fieldType;

   FieldSignatureImpl(int var1, String var2, Class var3, Class var4) {
      super(var1, var2, var3);
      this.fieldType = var4;
   }

   FieldSignatureImpl(String var1) {
      super(var1);
   }

   protected String createToString(StringMaker var1) {
      StringBuffer var2 = new StringBuffer();
      var2.append(var1.makeModifiersString(this.getModifiers()));
      if (var1.includeArgs) {
         var2.append(var1.makeTypeName(this.getFieldType()));
      }

      if (var1.includeArgs) {
         var2.append(" ");
      }

      var2.append(var1.makePrimaryTypeName(this.getDeclaringType(), this.getDeclaringTypeName()));
      var2.append(".");
      var2.append(this.getName());
      return var2.toString();
   }

   public Field getField() {
      if (this.field == null) {
         try {
            this.field = this.getDeclaringType().getDeclaredField(this.getName());
         } catch (Exception var2) {
         }
      }

      return this.field;
   }

   public Class getFieldType() {
      if (this.fieldType == null) {
         this.fieldType = this.extractType(3);
      }

      return this.fieldType;
   }
}
