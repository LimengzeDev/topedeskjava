package org.mockito.internal.util.reflection;

import java.lang.reflect.Field;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.plugins.MemberAccessor;

public class FieldReader {
   final MemberAccessor accessor = Plugins.getMemberAccessor();
   final Field field;
   final Object target;

   public FieldReader(Object var1, Field var2) {
      this.target = var1;
      this.field = var2;
   }

   public boolean isNull() {
      boolean var1;
      if (this.read() == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Object read() {
      try {
         Object var6 = this.accessor.get(this.field, this.target);
         return var6;
      } catch (Exception var5) {
         Field var1 = this.field;
         Object var4 = this.target;
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot read state from field: ");
         var3.append(var1);
         var3.append(", on instance: ");
         var3.append(var4);
         throw new MockitoException(var3.toString(), var5);
      }
   }
}
