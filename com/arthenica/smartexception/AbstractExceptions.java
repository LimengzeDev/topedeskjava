package com.arthenica.smartexception;

import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public abstract class AbstractExceptions {
   public static final boolean DEFAULT_IGNORE_ALL_CAUSES = false;
   public static final int DEFAULT_MAX_DEPTH = 10;
   public static final boolean DEFAULT_PRINT_MODULE_NAME = true;
   public static final boolean DEFAULT_PRINT_PACKAGE_INFORMATION = false;
   public static final boolean DEFAULT_PRINT_SUPPRESSED_EXCEPTIONS = true;
   static final Set<String> groupPackageSet = Collections.synchronizedSet(new HashSet());
   static boolean ignoreAllCauses = false;
   static final Set<String> ignoreCausePackageSet = Collections.synchronizedSet(new HashSet());
   static final Set<String> ignorePackageSet = Collections.synchronizedSet(new HashSet());
   static boolean printModuleName = true;
   static boolean printPackageInformation = false;
   static boolean printSuppressedExceptions = true;
   static final Set<String> rootPackageSet = Collections.synchronizedSet(new HashSet());
   static StackTraceElementSerializer stackTraceElementSerializer;

   public static int appendStackTraceGroupElement(StringBuilder var0, String var1, int var2, StackTraceElement var3, boolean var4, boolean var5, String var6) {
      if (var2 > 0) {
         if (stackTraceElementSerializer == null) {
            throw new IllegalArgumentException("Stack trace element serializer not initialized.");
         }

         var0.append(var6);
         if (var2 == 1) {
            var0.append(stackTraceElementSerializer.toString(var3, var4, var5));
         } else {
            var0.append(String.format("%s%s ... %d more", stackTraceElementSerializer.getModuleName(var3), var1, var2 - 1));
            if (var5) {
               var0.append(stackTraceElementSerializer.getPackageInformation(var3));
            }
         }
      }

      return 0;
   }

   public static void clearGroupPackages() {
      groupPackageSet.clear();
   }

   public static void clearIgnorePackages() {
      ignorePackageSet.clear();
      ignoreCausePackageSet.clear();
   }

   public static void clearRootPackages() {
      rootPackageSet.clear();
   }

   public static boolean containsCause(Throwable var0, Class<?> var1) {
      return containsCause(var0, var1, (String)null);
   }

   public static boolean containsCause(Throwable var0, Class<?> var1, String var2) {
      boolean var3;
      if (searchCause(var0, var1, var2, 10) != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static boolean containsPackage(String var0, Set<String> var1) {
      boolean var2;
      if (getContainingPackage(var0, var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static String getAllMessages(Throwable var0) {
      StringBuilder var1 = new StringBuilder();
      getAllMessages(var0, var1);
      return var1.toString();
   }

   public static void getAllMessages(Throwable var0, StringBuilder var1) {
      if (var0 != null) {
         String var2 = var0.getMessage();
         if (!isEmpty(var2)) {
            if (var1.length() != 0) {
               var1.append(System.lineSeparator());
               var1.append(" - Caused by: ");
            }

            var1.append(var2);
         }

         getAllMessages(var0.getCause(), var1);
      }

   }

   public static Throwable getCause(Throwable var0) {
      return getCause(var0, 10);
   }

   public static Throwable getCause(Throwable var0, int var1) {
      if (var0 == null) {
         return null;
      } else if (var1 <= 0) {
         return var0;
      } else {
         Throwable var2 = var0.getCause();
         return var2 == null ? var0 : getCause(var2, var1 - 1);
      }
   }

   public static String getContainingPackage(String var0, Set<String> var1) {
      Iterator var3 = var1.iterator();

      String var2;
      do {
         if (!var3.hasNext()) {
            return null;
         }

         var2 = (String)var3.next();
      } while(!var0.startsWith(var2));

      return var2;
   }

   public static boolean getIgnoreAllCauses() {
      return ignoreAllCauses;
   }

   public static boolean getPrintModuleName() {
      return printModuleName;
   }

   public static boolean getPrintSuppressedExceptions() {
      return printSuppressedExceptions;
   }

   public static StackTraceElement[] getStackTrace(ThrowableWrapper var0, int var1) {
      ArrayList var3 = new ArrayList();
      if (var0 != null) {
         StackTraceElementWrapper[] var4 = var0.getStackTrace();

         for(int var2 = 0; var2 < var4.length && var2 < var1; ++var2) {
            var3.add(var4[var2].getStackTraceElement());
         }
      }

      return (StackTraceElement[])var3.toArray(new StackTraceElement[0]);
   }

   public static StackTraceElement[] getStackTrace(ThrowableWrapper var0, Set<String> var1, Set<String> var2) {
      ArrayList var6 = new ArrayList();
      ArrayList var5 = new ArrayList();
      if (var0 != null) {
         StackTraceElementWrapper[] var9 = var0.getStackTrace();
         int var4 = var9.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            StackTraceElementWrapper var7 = var9[var3];
            String var8 = var7.getStackTraceElement().getClassName();
            if (!isEmpty(var8)) {
               if (containsPackage(var8, var1)) {
                  var6.addAll(var5);
                  var6.add(var7.getStackTraceElement());
               } else if (!containsPackage(var8, var2)) {
                  var5.add(var7.getStackTraceElement());
               }
            }
         }
      }

      if (var6.isEmpty()) {
         var6.addAll(var5);
      }

      return (StackTraceElement[])var6.toArray(new StackTraceElement[0]);
   }

   public static StackTraceElementSerializer getStackTraceElementSerializer() {
      return stackTraceElementSerializer;
   }

   public static String getStackTraceString(ThrowableWrapper var0) {
      return getStackTraceString(var0, rootPackageSet, groupPackageSet, ignorePackageSet, 0, ignoreAllCauses, printPackageInformation);
   }

   public static String getStackTraceString(ThrowableWrapper var0, int var1) {
      return getStackTraceString(var0, new HashSet(), new HashSet(), new HashSet(), var1, ignoreAllCauses, printPackageInformation);
   }

   public static String getStackTraceString(ThrowableWrapper var0, int var1, boolean var2) {
      return getStackTraceString(var0, new HashSet(), new HashSet(), new HashSet(), var1, var2, printPackageInformation);
   }

   public static String getStackTraceString(ThrowableWrapper var0, int var1, boolean var2, boolean var3) {
      return getStackTraceString(var0, new HashSet(), new HashSet(), new HashSet(), var1, var2, var3);
   }

   public static String getStackTraceString(ThrowableWrapper var0, int var1, boolean var2, boolean var3, boolean var4) {
      return getStackTraceString(var0, new HashSet(), new HashSet(), new HashSet(), var1, var2, var3, printModuleName, var4);
   }

   public static String getStackTraceString(ThrowableWrapper var0, String var1) {
      return getStackTraceString(var0, Collections.singleton(var1), new HashSet(), new HashSet(), 0, ignoreAllCauses, printPackageInformation);
   }

   public static String getStackTraceString(ThrowableWrapper var0, String var1, String var2) {
      return getStackTraceString(var0, Collections.singleton(var1), Collections.singleton(var2), new HashSet(), 0, ignoreAllCauses, printPackageInformation);
   }

   public static String getStackTraceString(ThrowableWrapper var0, String var1, boolean var2, boolean var3, Set<String> var4, Set<String> var5, Set<String> var6, int var7, boolean var8, boolean var9, boolean var10, boolean var11) {
      StringBuilder var17 = new StringBuilder();
      if (var0 == null) {
         return "";
      } else {
         String var16 = var0.getClassName();
         StackTraceElement[] var15;
         if (var7 > 0) {
            var15 = getStackTrace(var0, var7);
         } else {
            var15 = getStackTrace(var0, var4, var6);
         }

         String var19 = var0.getMessage();
         String var18 = var19;
         if (isEmpty(var19)) {
            var18 = var0.getMessage();
         }

         if (var2) {
            var17.append(System.lineSeparator());
            var17.append(var1);
            var17.append("Caused by: ");
         } else if (var3) {
            var17.append(System.lineSeparator());
            var17.append(var1);
            var17.append("Suppressed: ");
         }

         var17.append(var16);
         if (!isEmpty(var18)) {
            var17.append(": ");
            var17.append(var18);
         }

         int var14 = var15.length;
         String var20 = null;
         StackTraceElement var25 = null;
         int var12 = 0;
         int var13 = 0;
         StackTraceElement[] var24 = var15;

         String var22;
         for(var22 = var20; var13 < var14; ++var13) {
            StackTraceElement var21 = var24[var13];
            var20 = getContainingPackage(var21.getClassName(), var5);
            if (var20 != null) {
               if (!var20.equals(var22)) {
                  appendStackTraceGroupElement(var17, var22, var12, var25, var10, var9, var1);
                  var17.append(System.lineSeparator());
                  var17.append(var1);
                  var17.append("\tat ");
                  var25 = var21;
                  var22 = var20;
                  var12 = 1;
               } else {
                  ++var12;
               }
            } else {
               var12 = appendStackTraceGroupElement(var17, var22, var12, var25, var10, var9, var1);
               var17.append(System.lineSeparator());
               var17.append(var1);
               var17.append("\tat ");
               if (stackTraceElementSerializer == null) {
                  throw new IllegalArgumentException("Stack trace element serializer not initialized.");
               }

               var17.append(var1);
               var17.append(stackTraceElementSerializer.toString(var21, var10, var9));
               var22 = null;
            }
         }

         appendStackTraceGroupElement(var17, var22, var12, var25, var10, var9, var1);
         ThrowableWrapper[] var27 = var0.getSuppressed();
         var19 = var16;
         StringBuilder var26 = var17;
         if (var27 != null) {
            var19 = var16;
            var26 = var17;
            if (var27.length > 0) {
               var19 = var16;
               var26 = var17;
               if (var11) {
                  var13 = var27.length;
                  var12 = 0;
                  StringBuilder var23 = var17;

                  while(true) {
                     var19 = var16;
                     var26 = var23;
                     if (var12 >= var13) {
                        break;
                     }

                     ThrowableWrapper var28 = var27[var12];
                     var17 = new StringBuilder();
                     var17.append(var1);
                     var17.append("\t");
                     var23.append(getStackTraceString(var28, var17.toString(), false, true, var4, var5, var6, var7, var8, var9, var10, var11));
                     ++var12;
                  }
               }
            }
         }

         var0 = var0.getCause();
         if (var0 != null && !containsPackage(var19, ignoreCausePackageSet) && !var8) {
            var26.append(getStackTraceString(var0, var1, true, false, var4, var5, var6, var7, var8, var9, var10, var11));
         }

         return var26.toString();
      }
   }

   public static String getStackTraceString(ThrowableWrapper var0, Set<String> var1, Set<String> var2, Set<String> var3) {
      return getStackTraceString(var0, var1, var2, var3, 0, ignoreAllCauses, printPackageInformation);
   }

   public static String getStackTraceString(ThrowableWrapper var0, Set<String> var1, Set<String> var2, Set<String> var3, int var4, boolean var5, boolean var6) {
      return getStackTraceString(var0, var1, var2, var3, var4, var5, var6, printModuleName);
   }

   public static String getStackTraceString(ThrowableWrapper var0, Set<String> var1, Set<String> var2, Set<String> var3, int var4, boolean var5, boolean var6, boolean var7) {
      return getStackTraceString(var0, false, false, var1, var2, var3, var4, var5, var6, var7, printSuppressedExceptions);
   }

   public static String getStackTraceString(ThrowableWrapper var0, Set<String> var1, Set<String> var2, Set<String> var3, int var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      return getStackTraceString(var0, false, false, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static String getStackTraceString(ThrowableWrapper var0, Set<String> var1, Set<String> var2, Set<String> var3, boolean var4) {
      return getStackTraceString(var0, var1, var2, var3, 0, var4, printPackageInformation);
   }

   public static String getStackTraceString(ThrowableWrapper var0, Set<String> var1, Set<String> var2, Set<String> var3, boolean var4, boolean var5) {
      return getStackTraceString(var0, var1, var2, var3, 0, var4, var5);
   }

   public static String getStackTraceString(ThrowableWrapper var0, Set<String> var1, Set<String> var2, Set<String> var3, boolean var4, boolean var5, boolean var6) {
      return getStackTraceString(var0, var1, var2, var3, 0, var4, var5, printModuleName, var6);
   }

   public static String getStackTraceString(ThrowableWrapper var0, boolean var1) {
      return getStackTraceString(var0, rootPackageSet, groupPackageSet, ignorePackageSet, 0, var1, printPackageInformation);
   }

   public static String getStackTraceString(ThrowableWrapper var0, boolean var1, boolean var2, Set<String> var3, Set<String> var4, Set<String> var5, int var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      return getStackTraceString(var0, "", var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static boolean isEmpty(String var0) {
      boolean var1 = true;
      if (var0 == null) {
         return true;
      } else {
         if (var0.trim().length() != 0) {
            var1 = false;
         }

         return var1;
      }
   }

   public static boolean isPrintPackageInformation() {
      return printPackageInformation;
   }

   public static String libraryName(Class<?> var0) {
      if (var0 != null) {
         boolean var10001;
         URL var10;
         try {
            java.lang.ClassLoader var3 = var0.getClassLoader();
            StringBuilder var2 = new StringBuilder();
            var2.append(var0.getName().replace('.', '/'));
            var2.append(".class");
            var10 = var3.getResource(var2.toString());
         } catch (Exception var9) {
            var10001 = false;
            return null;
         }

         if (var10 != null) {
            int var1;
            String var11;
            try {
               var11 = var10.toString();
               var1 = var11.lastIndexOf(33);
            } catch (Exception var8) {
               var10001 = false;
               return null;
            }

            if (var1 > 0) {
               String var12;
               try {
                  var12 = var11.substring(0, var1);
                  var1 = var12.lastIndexOf(47);
               } catch (Exception var7) {
                  var10001 = false;
                  return null;
               }

               var11 = var12;
               if (var1 > 0) {
                  try {
                     var11 = var12.substring(var1 + 1);
                  } catch (Exception var6) {
                     var10001 = false;
                     return null;
                  }
               }

               try {
                  var1 = var11.lastIndexOf(92);
               } catch (Exception var5) {
                  var10001 = false;
                  return null;
               }

               var12 = var11;
               if (var1 > 0) {
                  try {
                     var12 = var11.substring(var1 + 1);
                  } catch (Exception var4) {
                     var10001 = false;
                     return null;
                  }
               }

               return var12;
            }
         }
      }

      return null;
   }

   public static String packageInformation(String var0, String var1) {
      boolean var3 = true;
      boolean var2;
      if (var0 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var1 == null) {
         var3 = false;
      }

      if (!var2 && !var3) {
         return "";
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(" [");
         if (var2) {
            var4.append(var0);
         }

         if (var3) {
            if (var2) {
               if (!var0.contains(var1)) {
                  var4.append(":");
                  var4.append(var1);
               }
            } else {
               var4.append(var1);
            }
         }

         var4.append("]");
         return var4.toString();
      }
   }

   public static String packageName(String var0) {
      if (var0 == null) {
         return "";
      } else {
         int var1 = var0.lastIndexOf(".");
         return var1 >= 0 ? var0.substring(0, var1) : "";
      }
   }

   public static void registerGroupPackage(String var0) {
      groupPackageSet.add(var0);
   }

   public static void registerIgnorePackage(String var0, boolean var1) {
      ignorePackageSet.add(var0);
      if (var1) {
         ignoreCausePackageSet.add(var0);
      }

   }

   public static void registerRootPackage(String var0) {
      rootPackageSet.add(var0);
   }

   public static Throwable searchCause(Throwable var0, Class<?> var1) {
      return searchCause(var0, var1, (String)null, 10);
   }

   public static Throwable searchCause(Throwable var0, Class<?> var1, int var2) {
      if (var0 == null) {
         return null;
      } else if (var0.getClass().equals(var1)) {
         return var0;
      } else if (var2 <= 0) {
         return null;
      } else {
         var0 = var0.getCause();
         return var0 == null ? null : searchCause(var0, var1, var2 - 1);
      }
   }

   public static Throwable searchCause(Throwable var0, Class<?> var1, String var2) {
      return searchCause(var0, var1, var2, 10);
   }

   public static Throwable searchCause(Throwable var0, Class<?> var1, String var2, int var3) {
      if (var0 == null) {
         return null;
      } else {
         if (isEmpty(var2)) {
            if (var0.getClass().equals(var1)) {
               return var0;
            }
         } else if (var0.getClass().equals(var1) && getAllMessages(var0).toLowerCase().contains(var2.toLowerCase())) {
            return var0;
         }

         if (var3 <= 0) {
            return null;
         } else {
            var0 = var0.getCause();
            return var0 == null ? null : searchCause(var0, var1, var2, var3 - 1);
         }
      }
   }

   public static void setIgnoreAllCauses(boolean var0) {
      ignoreAllCauses = var0;
   }

   public static void setPrintModuleName(boolean var0) {
      printModuleName = var0;
   }

   public static void setPrintPackageInformation(boolean var0) {
      printPackageInformation = var0;
   }

   public static void setPrintSuppressedExceptions(boolean var0) {
      printSuppressedExceptions = var0;
   }

   public static void setStackTraceElementSerializer(StackTraceElementSerializer var0) {
      stackTraceElementSerializer = var0;
   }

   public static String version(PackageLoader var0, Class<?> var1, String var2) {
      boolean var10001;
      Package var3;
      try {
         var3 = var1.getPackage();
      } catch (Exception var7) {
         var10001 = false;
         return null;
      }

      if (var3 != null) {
         try {
            return var3.getImplementationVersion();
         } catch (Exception var5) {
            var10001 = false;
         }
      } else {
         Package var8;
         try {
            var8 = var0.getPackage(var1.getClassLoader(), var2);
         } catch (Exception var6) {
            var10001 = false;
            return null;
         }

         if (var8 != null) {
            try {
               String var9 = var8.getImplementationVersion();
               return var9;
            } catch (Exception var4) {
               var10001 = false;
            }
         }
      }

      return null;
   }
}
