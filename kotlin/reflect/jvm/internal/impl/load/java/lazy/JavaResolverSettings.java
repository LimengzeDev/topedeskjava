package kotlin.reflect.jvm.internal.impl.load.java.lazy;

public interface JavaResolverSettings {
   Companion Companion = JavaResolverSettings.Companion.$$INSTANCE;

   boolean getCorrectNullabilityForNotNullTypeParameter();

   boolean getIgnoreNullabilityForErasedValueParameters();

   boolean getTypeEnhancementImprovementsInStrictMode();

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();

      private Companion() {
      }
   }

   public static final class Default implements JavaResolverSettings {
      public static final Default INSTANCE = new Default();

      private Default() {
      }

      public boolean getCorrectNullabilityForNotNullTypeParameter() {
         return false;
      }

      public boolean getIgnoreNullabilityForErasedValueParameters() {
         return false;
      }

      public boolean getTypeEnhancementImprovementsInStrictMode() {
         return false;
      }
   }
}
