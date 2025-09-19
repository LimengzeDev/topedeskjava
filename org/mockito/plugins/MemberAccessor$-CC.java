package org.mockito.plugins;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

// $FF: synthetic class
public final class MemberAccessor$-CC {
   public static Object $default$newInstance(MemberAccessor var0, Constructor var1, MemberAccessor.OnConstruction var2, Object... var3) throws InstantiationException, InvocationTargetException, IllegalAccessException {
      return var2.invoke(new MemberAccessor$$ExternalSyntheticLambda0(var0, var1, var3));
   }

   // $FF: synthetic method
   public static Object lambda$newInstance$0(MemberAccessor var0, Constructor var1, Object[] var2) throws InstantiationException, InvocationTargetException, IllegalAccessException {
      return var0.newInstance(var1, var2);
   }
}
