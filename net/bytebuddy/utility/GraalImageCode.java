package net.bytebuddy.utility;

import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.privilege.GetSystemPropertyAction;

public enum GraalImageCode {
   private static final GraalImageCode[] $VALUES;
   private static final boolean ACCESS_CONTROLLER;
   AGENT,
   BUILD,
   NONE,
   RUNTIME,
   UNKNOWN;

   @MaybeNull
   private static GraalImageCode current;
   private final boolean defined;
   private final boolean nativeImageExecution;

   static {
      try {
         Class.forName("java.security.AccessController", false, (ClassLoader)null);
         ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
      } catch (ClassNotFoundException var5) {
         ACCESS_CONTROLLER = false;
      } catch (SecurityException var6) {
         ACCESS_CONTROLLER = true;
      }

      GraalImageCode var2 = new GraalImageCode("AGENT", 0, true, false);
      AGENT = var2;
      GraalImageCode var0 = new GraalImageCode("BUILD", 1, true, false);
      BUILD = var0;
      GraalImageCode var3 = new GraalImageCode("RUNTIME", 2, true, true);
      RUNTIME = var3;
      GraalImageCode var1 = new GraalImageCode("UNKNOWN", 3, false, false);
      UNKNOWN = var1;
      GraalImageCode var4 = new GraalImageCode("NONE", 4, false, false);
      NONE = var4;
      $VALUES = new GraalImageCode[]{var2, var0, var3, var1, var4};
   }

   private GraalImageCode(boolean var3, boolean var4) {
      this.defined = var3;
      this.nativeImageExecution = var4;
   }

   @AccessControllerPlugin.Enhance
   @MaybeNull
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static GraalImageCode getCurrent() {
      GraalImageCode var1 = current;
      GraalImageCode var0 = var1;
      if (var1 == null) {
         String var2 = (String)doPrivileged(new GetSystemPropertyAction("org.graalvm.nativeimage.imagecode"));
         if (var2 == null) {
            var2 = (String)doPrivileged(new GetSystemPropertyAction("java.vm.vendor"));
            if (var2 != null && var2.toLowerCase(Locale.US).contains("graalvm")) {
               var0 = (GraalImageCode)doPrivileged(GraalImageCode.ImageCodeContextAction.INSTANCE);
            } else {
               var0 = NONE;
            }
         } else if (var2.equalsIgnoreCase("agent")) {
            var0 = AGENT;
         } else if (var2.equalsIgnoreCase("runtime")) {
            var0 = RUNTIME;
         } else if (var2.equalsIgnoreCase("buildtime")) {
            var0 = BUILD;
         } else {
            var0 = UNKNOWN;
         }

         current = var0;
      }

      return var0;
   }

   public boolean isDefined() {
      return this.defined;
   }

   public boolean isNativeImageExecution() {
      return this.nativeImageExecution;
   }

   public <T> T[] sorted(T[] var1, Comparator<? super T> var2) {
      if (this.defined) {
         Arrays.sort(var1, var2);
      }

      return var1;
   }

   protected static enum ImageCodeContextAction implements PrivilegedAction<GraalImageCode> {
      private static final ImageCodeContextAction[] $VALUES;
      INSTANCE;

      static {
         ImageCodeContextAction var0 = new ImageCodeContextAction("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new ImageCodeContextAction[]{var0};
      }

      public GraalImageCode run() {
         try {
            Method var1 = Class.forName("java.lang.management.ManagementFactory").getMethod("getRuntimeMXBean");
            Iterator var4 = ((List)var1.getReturnType().getMethod("getInputArguments").invoke(var1.invoke((Object)null))).iterator();

            while(var4.hasNext()) {
               if (((String)var4.next()).startsWith("-agentlib:native-image-agent")) {
                  GraalImageCode var5 = GraalImageCode.AGENT;
                  return var5;
               }
            }
         } finally {
            return GraalImageCode.NONE;
         }

         return GraalImageCode.NONE;
      }
   }
}
