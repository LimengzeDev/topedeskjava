package org.mockito.internal.util;

import java.util.Collection;
import java.util.Iterator;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.mock.SerializableMode;
import org.mockito.plugins.MockMaker;

public class MockCreationValidator {
   public void validateConstructorUse(boolean var1, SerializableMode var2) {
      if (var1 && var2 == SerializableMode.ACROSS_CLASSLOADERS) {
         throw Reporter.usingConstructorWithFancySerializable(var2);
      }
   }

   public void validateDelegatedInstance(Class<?> var1, Object var2) {
      if (var1 != null && var2 != null) {
         if (var2.getClass().isAssignableFrom(var1)) {
            throw Reporter.mockedTypeIsInconsistentWithDelegatedInstanceType(var1, var2);
         }
      }
   }

   public void validateExtraInterfaces(Class<?> var1, Collection<Class<?>> var2) {
      if (var2 != null) {
         Iterator var3 = var2.iterator();

         do {
            if (!var3.hasNext()) {
               return;
            }
         } while(var1 != (Class)var3.next());

         throw Reporter.extraInterfacesCannotContainMockedType(var1);
      }
   }

   public void validateMockedType(Class<?> var1, Object var2) {
      if (var1 != null && var2 != null) {
         if (!var1.equals(var2.getClass())) {
            throw Reporter.mockedTypeIsInconsistentWithSpiedInstanceType(var1, var2);
         }
      }
   }

   public void validateType(Class<?> var1, String var2) {
      MockMaker.TypeMockability var3 = MockUtil.typeMockabilityOf(var1, var2);
      if (!var3.mockable()) {
         throw Reporter.cannotMockClass(var1, var3.nonMockableReason());
      }
   }
}
