package net.bytebuddy.implementation.attribute;

public enum AnnotationRetention {
   private static final AnnotationRetention[] $VALUES;
   DISABLED,
   ENABLED;

   private final boolean enabled;

   static {
      AnnotationRetention var0 = new AnnotationRetention("ENABLED", 0, true);
      ENABLED = var0;
      AnnotationRetention var1 = new AnnotationRetention("DISABLED", 1, false);
      DISABLED = var1;
      $VALUES = new AnnotationRetention[]{var0, var1};
   }

   private AnnotationRetention(boolean var3) {
      this.enabled = var3;
   }

   public static AnnotationRetention of(boolean var0) {
      AnnotationRetention var1;
      if (var0) {
         var1 = ENABLED;
      } else {
         var1 = DISABLED;
      }

      return var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }
}
