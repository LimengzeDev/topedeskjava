package org.mockito.internal.creation.bytebuddy;

import java.lang.reflect.Method;
import org.mockito.exceptions.base.MockitoException;

class TypeSupport {
   static final TypeSupport INSTANCE;
   private final Method isSealed;

   static {
      Method var0;
      try {
         var0 = Class.class.getMethod("isSealed");
      } catch (NoSuchMethodException var1) {
         var0 = null;
      }

      INSTANCE = new TypeSupport(var0);
   }

   private TypeSupport(Method var1) {
      this.isSealed = var1;
   }

   boolean isSealed(Class<?> var1) {
      Method var3 = this.isSealed;
      if (var3 == null) {
         return false;
      } else {
         try {
            boolean var2 = (Boolean)var3.invoke(var1);
            return var2;
         } catch (Throwable var6) {
            Method var7 = this.isSealed;
            StringBuilder var8 = new StringBuilder();
            var8.append("Failed to check if type is sealed using handle ");
            var8.append(var7);
            throw new MockitoException(var8.toString(), var6);
         }
      }
   }
}
