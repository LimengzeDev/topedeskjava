package com.google.common.base;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public enum StandardSystemProperty {
   private static final StandardSystemProperty[] $VALUES;
   FILE_SEPARATOR,
   JAVA_CLASS_PATH,
   JAVA_CLASS_VERSION,
   JAVA_COMPILER,
   JAVA_EXT_DIRS,
   JAVA_HOME,
   JAVA_IO_TMPDIR,
   JAVA_LIBRARY_PATH,
   JAVA_SPECIFICATION_NAME,
   JAVA_SPECIFICATION_VENDOR,
   JAVA_SPECIFICATION_VERSION,
   JAVA_VENDOR,
   JAVA_VENDOR_URL,
   JAVA_VERSION,
   JAVA_VM_NAME,
   JAVA_VM_SPECIFICATION_NAME,
   JAVA_VM_SPECIFICATION_VENDOR,
   JAVA_VM_SPECIFICATION_VERSION,
   JAVA_VM_VENDOR,
   JAVA_VM_VERSION,
   LINE_SEPARATOR,
   OS_ARCH,
   OS_NAME,
   OS_VERSION,
   PATH_SEPARATOR,
   USER_DIR,
   USER_HOME,
   USER_NAME;

   private final String key;

   static {
      StandardSystemProperty var8 = new StandardSystemProperty("JAVA_VERSION", 0, "java.version");
      JAVA_VERSION = var8;
      StandardSystemProperty var3 = new StandardSystemProperty("JAVA_VENDOR", 1, "java.vendor");
      JAVA_VENDOR = var3;
      StandardSystemProperty var17 = new StandardSystemProperty("JAVA_VENDOR_URL", 2, "java.vendor.url");
      JAVA_VENDOR_URL = var17;
      StandardSystemProperty var21 = new StandardSystemProperty("JAVA_HOME", 3, "java.home");
      JAVA_HOME = var21;
      StandardSystemProperty var22 = new StandardSystemProperty("JAVA_VM_SPECIFICATION_VERSION", 4, "java.vm.specification.version");
      JAVA_VM_SPECIFICATION_VERSION = var22;
      StandardSystemProperty var20 = new StandardSystemProperty("JAVA_VM_SPECIFICATION_VENDOR", 5, "java.vm.specification.vendor");
      JAVA_VM_SPECIFICATION_VENDOR = var20;
      StandardSystemProperty var5 = new StandardSystemProperty("JAVA_VM_SPECIFICATION_NAME", 6, "java.vm.specification.name");
      JAVA_VM_SPECIFICATION_NAME = var5;
      StandardSystemProperty var11 = new StandardSystemProperty("JAVA_VM_VERSION", 7, "java.vm.version");
      JAVA_VM_VERSION = var11;
      StandardSystemProperty var7 = new StandardSystemProperty("JAVA_VM_VENDOR", 8, "java.vm.vendor");
      JAVA_VM_VENDOR = var7;
      StandardSystemProperty var23 = new StandardSystemProperty("JAVA_VM_NAME", 9, "java.vm.name");
      JAVA_VM_NAME = var23;
      StandardSystemProperty var26 = new StandardSystemProperty("JAVA_SPECIFICATION_VERSION", 10, "java.specification.version");
      JAVA_SPECIFICATION_VERSION = var26;
      StandardSystemProperty var9 = new StandardSystemProperty("JAVA_SPECIFICATION_VENDOR", 11, "java.specification.vendor");
      JAVA_SPECIFICATION_VENDOR = var9;
      StandardSystemProperty var15 = new StandardSystemProperty("JAVA_SPECIFICATION_NAME", 12, "java.specification.name");
      JAVA_SPECIFICATION_NAME = var15;
      StandardSystemProperty var10 = new StandardSystemProperty("JAVA_CLASS_VERSION", 13, "java.class.version");
      JAVA_CLASS_VERSION = var10;
      StandardSystemProperty var18 = new StandardSystemProperty("JAVA_CLASS_PATH", 14, "java.class.path");
      JAVA_CLASS_PATH = var18;
      StandardSystemProperty var12 = new StandardSystemProperty("JAVA_LIBRARY_PATH", 15, "java.library.path");
      JAVA_LIBRARY_PATH = var12;
      StandardSystemProperty var1 = new StandardSystemProperty("JAVA_IO_TMPDIR", 16, "java.io.tmpdir");
      JAVA_IO_TMPDIR = var1;
      StandardSystemProperty var13 = new StandardSystemProperty("JAVA_COMPILER", 17, "java.compiler");
      JAVA_COMPILER = var13;
      StandardSystemProperty var0 = new StandardSystemProperty("JAVA_EXT_DIRS", 18, "java.ext.dirs");
      JAVA_EXT_DIRS = var0;
      StandardSystemProperty var16 = new StandardSystemProperty("OS_NAME", 19, "os.name");
      OS_NAME = var16;
      StandardSystemProperty var19 = new StandardSystemProperty("OS_ARCH", 20, "os.arch");
      OS_ARCH = var19;
      StandardSystemProperty var14 = new StandardSystemProperty("OS_VERSION", 21, "os.version");
      OS_VERSION = var14;
      StandardSystemProperty var25 = new StandardSystemProperty("FILE_SEPARATOR", 22, "file.separator");
      FILE_SEPARATOR = var25;
      StandardSystemProperty var4 = new StandardSystemProperty("PATH_SEPARATOR", 23, "path.separator");
      PATH_SEPARATOR = var4;
      StandardSystemProperty var6 = new StandardSystemProperty("LINE_SEPARATOR", 24, "line.separator");
      LINE_SEPARATOR = var6;
      StandardSystemProperty var24 = new StandardSystemProperty("USER_NAME", 25, "user.name");
      USER_NAME = var24;
      StandardSystemProperty var2 = new StandardSystemProperty("USER_HOME", 26, "user.home");
      USER_HOME = var2;
      StandardSystemProperty var27 = new StandardSystemProperty("USER_DIR", 27, "user.dir");
      USER_DIR = var27;
      $VALUES = new StandardSystemProperty[]{var8, var3, var17, var21, var22, var20, var5, var11, var7, var23, var26, var9, var15, var10, var18, var12, var1, var13, var0, var16, var19, var14, var25, var4, var6, var24, var2, var27};
   }

   private StandardSystemProperty(String var3) {
      this.key = var3;
   }

   public String key() {
      return this.key;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.key());
      var1.append("=");
      var1.append(this.value());
      return var1.toString();
   }

   @NullableDecl
   public String value() {
      return System.getProperty(this.key);
   }
}
