package org.mockito.internal.util.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.bytebuddy.ClassFileVersion;
import org.mockito.plugins.MemberAccessor;

public class ModuleMemberAccessor implements MemberAccessor {
   private final MemberAccessor delegate;

   public ModuleMemberAccessor() {
      boolean var3 = false;

      ReflectionMemberAccessor var5;
      label24:
      try {
         var3 = true;
         MemberAccessor var1 = delegate();
         var3 = false;
      } finally {
         if (var3) {
            var5 = new ReflectionMemberAccessor();
            break label24;
         }
      }

      this.delegate = var5;
   }

   private static MemberAccessor delegate() {
      return (MemberAccessor)(ClassFileVersion.ofThisVm().isAtLeast(ClassFileVersion.JAVA_V9) ? new InstrumentationMemberAccessor() : new ReflectionMemberAccessor());
   }

   public Object get(Field var1, Object var2) throws IllegalAccessException {
      return this.delegate.get(var1, var2);
   }

   public Object invoke(Method var1, Object var2, Object... var3) throws InvocationTargetException, IllegalAccessException {
      return this.delegate.invoke(var1, var2, var3);
   }

   public Object newInstance(Constructor<?> var1, MemberAccessor.OnConstruction var2, Object... var3) throws InstantiationException, InvocationTargetException, IllegalAccessException {
      return this.delegate.newInstance(var1, var2, var3);
   }

   public Object newInstance(Constructor<?> var1, Object... var2) throws InstantiationException, InvocationTargetException, IllegalAccessException {
      return this.delegate.newInstance(var1, var2);
   }

   public void set(Field var1, Object var2, Object var3) throws IllegalAccessException {
      this.delegate.set(var1, var2, var3);
   }
}
