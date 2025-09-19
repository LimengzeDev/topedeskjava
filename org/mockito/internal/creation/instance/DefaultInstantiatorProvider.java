package org.mockito.internal.creation.instance;

import org.mockito.creation.instance.Instantiator;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.InstantiatorProvider2;

public class DefaultInstantiatorProvider implements InstantiatorProvider2 {
   private static final Instantiator INSTANCE = new ObjenesisInstantiator();

   public Instantiator getInstantiator(MockCreationSettings<?> var1) {
      if (var1 != null && var1.getConstructorArgs() != null) {
         boolean var2;
         if (var1.getOuterClassInstance() != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return new ConstructorInstantiator(var2, var1.getConstructorArgs());
      } else {
         return INSTANCE;
      }
   }
}
