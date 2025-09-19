package org.mockito;

import java.util.List;
import org.mockito.internal.matchers.CapturingMatcher;
import org.mockito.internal.util.Primitives;

public class ArgumentCaptor<T> {
   private final CapturingMatcher<T> capturingMatcher;
   private final Class<? extends T> clazz;

   private ArgumentCaptor(Class<? extends T> var1) {
      this.clazz = var1;
      this.capturingMatcher = new CapturingMatcher(var1);
   }

   public static <U, S extends U> ArgumentCaptor<U> forClass(Class<S> var0) {
      return new ArgumentCaptor(var0);
   }

   public T capture() {
      Mockito.argThat(this.capturingMatcher);
      return Primitives.defaultValue(this.clazz);
   }

   public List<T> getAllValues() {
      return this.capturingMatcher.getAllValues();
   }

   public T getValue() {
      return this.capturingMatcher.getLastValue();
   }
}
