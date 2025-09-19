package kotlin.reflect.jvm.internal.impl.platform;

public abstract class SimplePlatform {
   private final String platformName;
   private final TargetPlatformVersion targetPlatformVersion;

   public String getTargetName() {
      return this.getTargetPlatformVersion().getDescription();
   }

   public TargetPlatformVersion getTargetPlatformVersion() {
      return this.targetPlatformVersion;
   }

   public String toString() {
      String var2 = this.getTargetName();
      boolean var1;
      if (((CharSequence)var2).length() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.platformName);
         var3.append(" (");
         var3.append(var2);
         var3.append(')');
         var2 = var3.toString();
      } else {
         var2 = this.platformName;
      }

      return var2;
   }
}
