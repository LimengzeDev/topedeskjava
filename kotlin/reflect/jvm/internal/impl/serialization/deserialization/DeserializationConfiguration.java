package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

public interface DeserializationConfiguration {
   boolean getAllowUnstableDependencies();

   boolean getPreserveDeclarationsOrdering();

   boolean getReportErrorsOnPreReleaseDependencies();

   boolean getSkipMetadataVersionCheck();

   boolean getSkipPrereleaseCheck();

   boolean getTypeAliasesAllowed();

   public static final class Default implements DeserializationConfiguration {
      public static final Default INSTANCE = new Default();

      private Default() {
      }

      public boolean getAllowUnstableDependencies() {
         return DeserializationConfiguration.DefaultImpls.getAllowUnstableDependencies(this);
      }

      public boolean getPreserveDeclarationsOrdering() {
         return DeserializationConfiguration.DefaultImpls.getPreserveDeclarationsOrdering(this);
      }

      public boolean getReportErrorsOnPreReleaseDependencies() {
         return DeserializationConfiguration.DefaultImpls.getReportErrorsOnPreReleaseDependencies(this);
      }

      public boolean getSkipMetadataVersionCheck() {
         return DeserializationConfiguration.DefaultImpls.getSkipMetadataVersionCheck(this);
      }

      public boolean getSkipPrereleaseCheck() {
         return DeserializationConfiguration.DefaultImpls.getSkipPrereleaseCheck(this);
      }

      public boolean getTypeAliasesAllowed() {
         return DeserializationConfiguration.DefaultImpls.getTypeAliasesAllowed(this);
      }
   }

   public static final class DefaultImpls {
      public static boolean getAllowUnstableDependencies(DeserializationConfiguration var0) {
         return false;
      }

      public static boolean getPreserveDeclarationsOrdering(DeserializationConfiguration var0) {
         return false;
      }

      public static boolean getReportErrorsOnPreReleaseDependencies(DeserializationConfiguration var0) {
         return false;
      }

      public static boolean getSkipMetadataVersionCheck(DeserializationConfiguration var0) {
         return false;
      }

      public static boolean getSkipPrereleaseCheck(DeserializationConfiguration var0) {
         return false;
      }

      public static boolean getTypeAliasesAllowed(DeserializationConfiguration var0) {
         return true;
      }
   }
}
