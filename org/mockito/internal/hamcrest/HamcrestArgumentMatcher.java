package org.mockito.internal.hamcrest;

import java.util.Objects;
import org.hamcrest.Matcher;
import org.hamcrest.StringDescription;
import org.mockito.ArgumentMatcher;

public class HamcrestArgumentMatcher<T> implements ArgumentMatcher<T> {
   private final Matcher<T> matcher;
   private final Class<?> type;

   private HamcrestArgumentMatcher(Class<?> var1, Matcher<T> var2) {
      Objects.requireNonNull(var1, "type");
      Class var3 = (Class)var1;
      this.type = var1;
      Objects.requireNonNull(var2, "matcher");
      Matcher var4 = (Matcher)var2;
      this.matcher = var2;
   }

   public HamcrestArgumentMatcher(Matcher<T> var1) {
      this(Void.class, var1);
   }

   public HamcrestArgumentMatcher(Matcher<T> var1, Class<T> var2) {
      this(var2, var1);
   }

   public boolean matches(Object var1) {
      return this.matcher.matches(var1);
   }

   public String toString() {
      return StringDescription.toString(this.matcher);
   }

   public Class<?> type() {
      return this.type;
   }
}
