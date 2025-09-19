package net.bytebuddy.utility;

import java.security.AccessController;
import java.security.PrivilegedAction;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.jar.asm.ClassReader;
import net.bytebuddy.utility.privilege.GetSystemPropertyAction;

public class OpenedClassReader {
   private static final boolean ACCESS_CONTROLLER;
   public static final int ASM_API;
   public static final boolean EXPERIMENTAL;
   public static final String EXPERIMENTAL_PROPERTY = "net.bytebuddy.experimental";

   static {
      boolean var0 = false;

      try {
         Class.forName("java.security.AccessController", false, (ClassLoader)null);
         ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
      } catch (ClassNotFoundException var3) {
         ACCESS_CONTROLLER = false;
      } catch (SecurityException var4) {
         ACCESS_CONTROLLER = true;
      }

      label21: {
         boolean var1;
         try {
            GetSystemPropertyAction var2 = new GetSystemPropertyAction("net.bytebuddy.experimental");
            var1 = Boolean.parseBoolean((String)doPrivileged(var2));
         } catch (Exception var5) {
            break label21;
         }

         var0 = var1;
      }

      EXPERIMENTAL = var0;
      ASM_API = 589824;
   }

   private OpenedClassReader() {
      throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static ClassReader of(byte[] var0) {
      ClassFileVersion var1 = ClassFileVersion.ofClassFile(var0);
      ClassFileVersion var2 = ClassFileVersion.latest();
      if (var1.isGreaterThan(var2)) {
         if (EXPERIMENTAL) {
            var0[6] = (byte)(var2.getMajorVersion() >>> 8);
            var0[7] = (byte)var2.getMajorVersion();
            ClassReader var4 = new ClassReader(var0);
            var0[6] = (byte)(var1.getMajorVersion() >>> 8);
            var0[7] = (byte)var1.getMajorVersion();
            return var4;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1);
            var3.append(" is not supported by the current version of Byte Buddy which officially supports ");
            var3.append(var2);
            var3.append(" - update Byte Buddy or set ");
            var3.append("net.bytebuddy.experimental");
            var3.append(" as a VM property");
            throw new IllegalArgumentException(var3.toString());
         }
      } else {
         return new ClassReader(var0);
      }
   }
}
