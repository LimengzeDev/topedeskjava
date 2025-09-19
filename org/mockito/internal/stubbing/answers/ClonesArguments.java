package org.mockito.internal.stubbing.answers;

import java.lang.reflect.Array;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.stubbing.defaultanswers.ReturnsEmptyValues;
import org.mockito.internal.util.reflection.LenientCopyTool;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.mock.MockCreationSettings;
import org.mockito.stubbing.Answer;

public class ClonesArguments implements Answer<Object> {
   public Object answer(InvocationOnMock var1) throws Throwable {
      Object[] var6 = var1.getArguments();

      for(int var2 = 0; var2 < var6.length; ++var2) {
         Object var5 = var6[var2];
         if (var5 != null) {
            Object var7;
            if (!var5.getClass().isArray()) {
               var7 = Plugins.getInstantiatorProvider().getInstantiator((MockCreationSettings)null).newInstance(var5.getClass());
               (new LenientCopyTool()).copyToRealObject(var5, var7);
               var6[var2] = var7;
            } else {
               int var4 = Array.getLength(var5);
               var7 = Array.newInstance(var5.getClass().getComponentType(), var4);

               for(int var3 = 0; var3 < var4; ++var3) {
                  Array.set(var7, var3, Array.get(var5, var3));
               }

               var6[var2] = var7;
            }
         }
      }

      return (new ReturnsEmptyValues()).answer(var1);
   }
}
