package org.mockito.internal.configuration.injection;

import java.lang.reflect.Field;
import java.util.Set;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.reflection.FieldReader;
import org.mockito.plugins.MemberAccessor;

public class SpyOnInjectedFieldsHandler extends MockInjectionStrategy {
   private final MemberAccessor accessor = Plugins.getMemberAccessor();

   protected boolean processInjection(Field var1, Object var2, Set<Object> var3) {
      FieldReader var6 = new FieldReader(var2, var1);
      if (!var6.isNull() && var1.isAnnotationPresent(Spy.class)) {
         try {
            Object var8 = var6.read();
            if (MockUtil.isMock(var8)) {
               Mockito.reset(var8);
            } else {
               var8 = Mockito.mock(var8.getClass(), Mockito.withSettings().spiedInstance(var8).defaultAnswer(Mockito.CALLS_REAL_METHODS).name(var1.getName()));
               this.accessor.set(var1, var2, var8);
            }
         } catch (Exception var4) {
            String var5 = var1.getName();
            StringBuilder var7 = new StringBuilder();
            var7.append("Problems initiating spied field ");
            var7.append(var5);
            throw new MockitoException(var7.toString(), var4);
         }
      }

      return false;
   }
}
