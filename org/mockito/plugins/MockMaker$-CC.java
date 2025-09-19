package org.mockito.plugins;

import java.util.Optional;
import java.util.function.Function;
import org.mockito.MockedConstruction;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.util.StringUtil;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;

// $FF: synthetic class
public final class MockMaker$-CC {
   public static void $default$clearAllCaches(MockMaker var0) {
   }

   public static MockMaker.ConstructionMockControl $default$createConstructionMock(MockMaker var0, Class var1, Function var2, Function var3, MockedConstruction.MockInitializer var4) {
      String var5 = var0.getClass().getSimpleName();
      StringBuilder var6 = new StringBuilder();
      var6.append("The used MockMaker ");
      var6.append(var5);
      var6.append(" does not support the creation of construction mocks");
      throw new MockitoException(StringUtil.join(var6.toString(), "", "Mockito's inline mock maker supports construction mocks based on the Instrumentation API.", "You can simply enable this mock mode, by placing the 'mockito-inline' artifact where you are currently using 'mockito-core'.", "Note that Mockito's inline mock maker is not supported on Android."));
   }

   public static Optional $default$createSpy(MockMaker var0, MockCreationSettings var1, MockHandler var2, Object var3) {
      return Optional.empty();
   }

   public static MockMaker.StaticMockControl $default$createStaticMock(MockMaker var0, Class var1, MockCreationSettings var2, MockHandler var3) {
      String var5 = var0.getClass().getSimpleName();
      StringBuilder var4 = new StringBuilder();
      var4.append("The used MockMaker ");
      var4.append(var5);
      var4.append(" does not support the creation of static mocks");
      throw new MockitoException(StringUtil.join(var4.toString(), "", "Mockito's inline mock maker supports static mocks based on the Instrumentation API.", "You can simply enable this mock mode, by placing the 'mockito-inline' artifact where you are currently using 'mockito-core'.", "Note that Mockito's inline mock maker is not supported on Android."));
   }
}
