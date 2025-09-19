package org.mockito.internal.util.reflection;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.util.Checks;
import org.mockito.plugins.MemberAccessor;

public class InstanceField {
   private final Field field;
   private FieldReader fieldReader;
   private final Object instance;

   public InstanceField(Field var1, Object var2) {
      this.field = (Field)Checks.checkNotNull(var1, "field");
      this.instance = Checks.checkNotNull(var2, "instance");
   }

   private FieldReader reader() {
      if (this.fieldReader == null) {
         this.fieldReader = new FieldReader(this.instance, this.field);
      }

      return this.fieldReader;
   }

   public <A extends Annotation> A annotation(Class<A> var1) {
      return this.field.getAnnotation(var1);
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         InstanceField var3 = (InstanceField)var1;
         if (!this.field.equals(var3.field) || !this.instance.equals(var3.instance)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return this.field.hashCode() * 31 + this.instance.hashCode();
   }

   public boolean isAnnotatedBy(Class<? extends Annotation> var1) {
      return this.field.isAnnotationPresent(var1);
   }

   public boolean isNull() {
      return this.reader().isNull();
   }

   public boolean isSynthetic() {
      return this.field.isSynthetic();
   }

   public Field jdkField() {
      return this.field;
   }

   public String name() {
      return this.field.getName();
   }

   public Object read() {
      return this.reader().read();
   }

   public void set(Object var1) {
      MemberAccessor var2 = Plugins.getMemberAccessor();

      try {
         var2.set(this.field, this.instance, var1);
      } catch (IllegalAccessException var4) {
         Field var3 = this.field;
         StringBuilder var5 = new StringBuilder();
         var5.append("Access to ");
         var5.append(var3);
         var5.append(" was denied");
         throw new MockitoException(var5.toString(), var4);
      }
   }

   public String toString() {
      return this.name();
   }
}
