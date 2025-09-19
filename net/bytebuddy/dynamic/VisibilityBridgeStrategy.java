package net.bytebuddy.dynamic;

import net.bytebuddy.description.method.MethodDescription;

public interface VisibilityBridgeStrategy {
   boolean generateVisibilityBridge(MethodDescription var1);

   public static enum Default implements VisibilityBridgeStrategy {
      private static final Default[] $VALUES;
      ALWAYS,
      NEVER,
      ON_NON_GENERIC_METHOD;

      static {
         Default var2 = new Default("ALWAYS", 0) {
            public boolean generateVisibilityBridge(MethodDescription var1) {
               return true;
            }
         };
         ALWAYS = var2;
         Default var0 = new Default("ON_NON_GENERIC_METHOD", 1) {
            public boolean generateVisibilityBridge(MethodDescription var1) {
               return var1.isGenerified() ^ true;
            }
         };
         ON_NON_GENERIC_METHOD = var0;
         Default var1 = new Default("NEVER", 2) {
            public boolean generateVisibilityBridge(MethodDescription var1) {
               return false;
            }
         };
         NEVER = var1;
         $VALUES = new Default[]{var2, var0, var1};
      }

      private Default() {
      }

      // $FF: synthetic method
      Default(Object var3) {
         this();
      }
   }
}
