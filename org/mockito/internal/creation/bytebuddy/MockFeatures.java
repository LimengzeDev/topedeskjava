package org.mockito.internal.creation.bytebuddy;

import java.util.Collections;
import java.util.Set;
import org.mockito.mock.SerializableMode;
import org.mockito.stubbing.Answer;

class MockFeatures<T> {
   final Answer defaultAnswer;
   final Set<Class<?>> interfaces;
   final Class<T> mockedType;
   final SerializableMode serializableMode;
   final boolean stripAnnotations;

   private MockFeatures(Class<T> var1, Set<Class<?>> var2, SerializableMode var3, boolean var4, Answer var5) {
      this.mockedType = var1;
      this.interfaces = Collections.unmodifiableSet(var2);
      this.serializableMode = var3;
      this.stripAnnotations = var4;
      this.defaultAnswer = var5;
   }

   public static <T> MockFeatures<T> withMockFeatures(Class<T> var0, Set<Class<?>> var1, SerializableMode var2, boolean var3, Answer var4) {
      return new MockFeatures(var0, var1, var2, var3, var4);
   }
}
