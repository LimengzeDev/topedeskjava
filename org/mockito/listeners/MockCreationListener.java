package org.mockito.listeners;

import org.mockito.mock.MockCreationSettings;

public interface MockCreationListener extends MockitoListener {
   void onMockCreated(Object var1, MockCreationSettings var2);

   void onStaticMockCreated(Class<?> var1, MockCreationSettings var2);
}
