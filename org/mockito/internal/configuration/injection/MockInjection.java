package org.mockito.internal.configuration.injection;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.mockito.internal.util.Checks;
import org.mockito.internal.util.collections.Sets;

public final class MockInjection {
   private MockInjection() {
   }

   public static OngoingMockInjection onField(Field var0, Object var1) {
      return new OngoingMockInjection(var0, var1, (MockInjection$OngoingMockInjection-IA)null);
   }

   public static OngoingMockInjection onFields(Set<Field> var0, Object var1) {
      return new OngoingMockInjection(var0, var1, (MockInjection$OngoingMockInjection-IA)null);
   }

   public static class OngoingMockInjection {
      private final Object fieldOwner;
      private final Set<Field> fields;
      private final MockInjectionStrategy injectionStrategies;
      private final Set<Object> mocks;
      private final MockInjectionStrategy postInjectionStrategies;

      private OngoingMockInjection(Field var1, Object var2) {
         this(Collections.singleton(var1), var2);
      }

      // $FF: synthetic method
      OngoingMockInjection(Field var1, Object var2, MockInjection$OngoingMockInjection-IA var3) {
         this(var1, var2);
      }

      private OngoingMockInjection(Set<Field> var1, Object var2) {
         HashSet var3 = new HashSet();
         this.fields = var3;
         this.mocks = Sets.newMockSafeHashSet();
         this.injectionStrategies = MockInjectionStrategy.nop();
         this.postInjectionStrategies = MockInjectionStrategy.nop();
         this.fieldOwner = Checks.checkNotNull(var2, "fieldOwner");
         var3.addAll((Collection)Checks.checkItemsNotNull(var1, "fields"));
      }

      // $FF: synthetic method
      OngoingMockInjection(Set var1, Object var2, MockInjection$OngoingMockInjection-IA var3) {
         this(var1, var2);
      }

      public void apply() {
         Iterator var2 = this.fields.iterator();

         while(var2.hasNext()) {
            Field var1 = (Field)var2.next();
            this.injectionStrategies.process(var1, this.fieldOwner, this.mocks);
            this.postInjectionStrategies.process(var1, this.fieldOwner, this.mocks);
         }

      }

      public OngoingMockInjection handleSpyAnnotation() {
         this.postInjectionStrategies.thenTry(new SpyOnInjectedFieldsHandler());
         return this;
      }

      public OngoingMockInjection tryConstructorInjection() {
         this.injectionStrategies.thenTry(new ConstructorInjection());
         return this;
      }

      public OngoingMockInjection tryPropertyOrFieldInjection() {
         this.injectionStrategies.thenTry(new PropertyAndSetterInjection());
         return this;
      }

      public OngoingMockInjection withMocks(Set<Object> var1) {
         this.mocks.addAll((Collection)Checks.checkNotNull(var1, "mocks"));
         return this;
      }
   }
}
