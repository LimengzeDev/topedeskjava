package org.mockito;

@FunctionalInterface
public interface ArgumentMatcher<T> {
   boolean matches(T var1);

   Class<?> type();
}
