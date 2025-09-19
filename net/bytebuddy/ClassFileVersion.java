package net.bytebuddy;

import java.io.IOException;
import java.io.Serializable;
import java.security.AccessController;
import java.security.PrivilegedAction;
import net.bytebuddy.build.AccessControllerPlugin.Enhance;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeDescription.ForLoadedType;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.ClassFileLocator.ForClassLoader;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.MaybeNull;

public class ClassFileVersion implements Comparable<ClassFileVersion>, Serializable {
   private static final boolean ACCESS_CONTROLLER;
   protected static final int BASE_VERSION = 44;
   public static final ClassFileVersion JAVA_V1;
   public static final ClassFileVersion JAVA_V10;
   public static final ClassFileVersion JAVA_V11;
   public static final ClassFileVersion JAVA_V12;
   public static final ClassFileVersion JAVA_V13;
   public static final ClassFileVersion JAVA_V14;
   public static final ClassFileVersion JAVA_V15;
   public static final ClassFileVersion JAVA_V16;
   public static final ClassFileVersion JAVA_V17;
   public static final ClassFileVersion JAVA_V18;
   public static final ClassFileVersion JAVA_V19;
   public static final ClassFileVersion JAVA_V2;
   public static final ClassFileVersion JAVA_V20;
   public static final ClassFileVersion JAVA_V21;
   public static final ClassFileVersion JAVA_V3;
   public static final ClassFileVersion JAVA_V4;
   public static final ClassFileVersion JAVA_V5;
   public static final ClassFileVersion JAVA_V6;
   public static final ClassFileVersion JAVA_V7;
   public static final ClassFileVersion JAVA_V8;
   public static final ClassFileVersion JAVA_V9;
   private static final VersionLocator VERSION_LOCATOR;
   private static final long serialVersionUID = 1L;
   private final int versionNumber;

   static {
      boolean var0 = false;

      label16: {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
            break label16;
         } catch (ClassNotFoundException var2) {
         } catch (SecurityException var3) {
            var0 = true;
         }

         ACCESS_CONTROLLER = var0;
      }

      JAVA_V1 = new ClassFileVersion(196653);
      JAVA_V2 = new ClassFileVersion(46);
      JAVA_V3 = new ClassFileVersion(47);
      JAVA_V4 = new ClassFileVersion(48);
      JAVA_V5 = new ClassFileVersion(49);
      JAVA_V6 = new ClassFileVersion(50);
      JAVA_V7 = new ClassFileVersion(51);
      JAVA_V8 = new ClassFileVersion(52);
      JAVA_V9 = new ClassFileVersion(53);
      JAVA_V10 = new ClassFileVersion(54);
      JAVA_V11 = new ClassFileVersion(55);
      JAVA_V12 = new ClassFileVersion(56);
      JAVA_V13 = new ClassFileVersion(57);
      JAVA_V14 = new ClassFileVersion(58);
      JAVA_V15 = new ClassFileVersion(59);
      JAVA_V16 = new ClassFileVersion(60);
      JAVA_V17 = new ClassFileVersion(61);
      JAVA_V18 = new ClassFileVersion(62);
      JAVA_V19 = new ClassFileVersion(63);
      JAVA_V20 = new ClassFileVersion(64);
      JAVA_V21 = new ClassFileVersion(65);
      VERSION_LOCATOR = (VersionLocator)doPrivileged(ClassFileVersion.VersionLocator.Resolver.INSTANCE);
   }

   protected ClassFileVersion(int var1) {
      this.versionNumber = var1;
   }

   @Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static ClassFileVersion latest() {
      return JAVA_V21;
   }

   public static ClassFileVersion of(Class<?> var0) throws IOException {
      return of(var0, ForClassLoader.of(var0.getClassLoader()));
   }

   public static ClassFileVersion of(Class<?> var0, ClassFileLocator var1) throws IOException {
      return of(ForLoadedType.of(var0), var1);
   }

   public static ClassFileVersion of(TypeDescription var0, ClassFileLocator var1) throws IOException {
      return ofClassFile(var1.locate(var0.getName()).resolve());
   }

   public static ClassFileVersion ofClassFile(byte[] var0) {
      if (var0.length >= 7) {
         byte var1 = var0[6];
         return ofMinorMajor(var0[7] & 255 | var1 << 8);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Supplied byte array is too short to be a class file with ");
         var2.append(var0.length);
         var2.append(" byte");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static ClassFileVersion ofJavaVersion(int var0) {
      switch (var0) {
         case 1:
            return JAVA_V1;
         case 2:
            return JAVA_V2;
         case 3:
            return JAVA_V3;
         case 4:
            return JAVA_V4;
         case 5:
            return JAVA_V5;
         case 6:
            return JAVA_V6;
         case 7:
            return JAVA_V7;
         case 8:
            return JAVA_V8;
         case 9:
            return JAVA_V9;
         case 10:
            return JAVA_V10;
         case 11:
            return JAVA_V11;
         case 12:
            return JAVA_V12;
         case 13:
            return JAVA_V13;
         case 14:
            return JAVA_V14;
         case 15:
            return JAVA_V15;
         case 16:
            return JAVA_V16;
         case 17:
            return JAVA_V17;
         case 18:
            return JAVA_V18;
         case 19:
            return JAVA_V19;
         case 20:
            return JAVA_V20;
         case 21:
            return JAVA_V21;
         default:
            if (OpenedClassReader.EXPERIMENTAL && var0 > 0) {
               return new ClassFileVersion(var0 + 44);
            } else {
               StringBuilder var1 = new StringBuilder();
               var1.append("Unknown Java version: ");
               var1.append(var0);
               throw new IllegalArgumentException(var1.toString());
            }
      }
   }

   public static ClassFileVersion ofJavaVersionString(String var0) {
      if (var0.equals("1.1")) {
         return JAVA_V1;
      } else if (var0.equals("1.2")) {
         return JAVA_V2;
      } else if (var0.equals("1.3")) {
         return JAVA_V3;
      } else if (var0.equals("1.4")) {
         return JAVA_V4;
      } else if (!var0.equals("1.5") && !var0.equals("5")) {
         if (!var0.equals("1.6") && !var0.equals("6")) {
            if (!var0.equals("1.7") && !var0.equals("7")) {
               if (!var0.equals("1.8") && !var0.equals("8")) {
                  if (!var0.equals("1.9") && !var0.equals("9")) {
                     if (!var0.equals("1.10") && !var0.equals("10")) {
                        if (!var0.equals("1.11") && !var0.equals("11")) {
                           if (!var0.equals("1.12") && !var0.equals("12")) {
                              if (!var0.equals("1.13") && !var0.equals("13")) {
                                 if (!var0.equals("1.14") && !var0.equals("14")) {
                                    if (!var0.equals("1.15") && !var0.equals("15")) {
                                       if (!var0.equals("1.16") && !var0.equals("16")) {
                                          if (!var0.equals("1.17") && !var0.equals("17")) {
                                             if (!var0.equals("1.18") && !var0.equals("18")) {
                                                if (!var0.equals("1.19") && !var0.equals("19")) {
                                                   if (!var0.equals("1.20") && !var0.equals("20")) {
                                                      if (!var0.equals("1.21") && !var0.equals("21")) {
                                                         if (OpenedClassReader.EXPERIMENTAL) {
                                                            label179: {
                                                               boolean var10001;
                                                               String var2;
                                                               label184: {
                                                                  try {
                                                                     if (var0.startsWith("1.")) {
                                                                        var2 = var0.substring(2);
                                                                        break label184;
                                                                     }
                                                                  } catch (NumberFormatException var5) {
                                                                     var10001 = false;
                                                                     break label179;
                                                                  }

                                                                  var2 = var0;
                                                               }

                                                               int var1;
                                                               try {
                                                                  var1 = Integer.parseInt(var2);
                                                               } catch (NumberFormatException var4) {
                                                                  var10001 = false;
                                                                  break label179;
                                                               }

                                                               if (var1 > 0) {
                                                                  try {
                                                                     ClassFileVersion var7 = new ClassFileVersion(var1 + 44);
                                                                     return var7;
                                                                  } catch (NumberFormatException var3) {
                                                                     var10001 = false;
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         StringBuilder var6 = new StringBuilder();
                                                         var6.append("Unknown Java version string: ");
                                                         var6.append(var0);
                                                         throw new IllegalArgumentException(var6.toString());
                                                      } else {
                                                         return JAVA_V21;
                                                      }
                                                   } else {
                                                      return JAVA_V20;
                                                   }
                                                } else {
                                                   return JAVA_V19;
                                                }
                                             } else {
                                                return JAVA_V18;
                                             }
                                          } else {
                                             return JAVA_V17;
                                          }
                                       } else {
                                          return JAVA_V16;
                                       }
                                    } else {
                                       return JAVA_V15;
                                    }
                                 } else {
                                    return JAVA_V14;
                                 }
                              } else {
                                 return JAVA_V13;
                              }
                           } else {
                              return JAVA_V12;
                           }
                        } else {
                           return JAVA_V11;
                        }
                     } else {
                        return JAVA_V10;
                     }
                  } else {
                     return JAVA_V9;
                  }
               } else {
                  return JAVA_V8;
               }
            } else {
               return JAVA_V7;
            }
         } else {
            return JAVA_V6;
         }
      } else {
         return JAVA_V5;
      }
   }

   public static ClassFileVersion ofMinorMajor(int var0) {
      ClassFileVersion var1 = new ClassFileVersion(var0);
      if (var1.getMajorVersion() > 44) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Class version ");
         var2.append(var0);
         var2.append(" is not valid");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static ClassFileVersion ofThisVm() {
      return VERSION_LOCATOR.resolve();
   }

   public static ClassFileVersion ofThisVm(ClassFileVersion var0) {
      ClassFileVersion var1;
      try {
         var1 = ofThisVm();
      } catch (Exception var2) {
         return var0;
      }

      var0 = var1;
      return var0;
   }

   public ClassFileVersion asPreviewVersion() {
      return new ClassFileVersion(this.versionNumber | -65536);
   }

   public int compareTo(ClassFileVersion var1) {
      short var2;
      short var3;
      if (this.getMajorVersion() == var1.getMajorVersion()) {
         var2 = this.getMinorVersion();
         var3 = var1.getMinorVersion();
      } else {
         var2 = this.getMajorVersion();
         var3 = var1.getMajorVersion();
      }

      return Integer.signum(var2 - var3);
   }

   public boolean equals(@MaybeNull Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         if (this.versionNumber != ((ClassFileVersion)var1).versionNumber) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int getJavaVersion() {
      return this.getMajorVersion() - 44;
   }

   public short getMajorVersion() {
      return (short)(this.versionNumber & 255);
   }

   public int getMinorMajorVersion() {
      return this.versionNumber;
   }

   public short getMinorVersion() {
      return (short)(this.versionNumber >> 16);
   }

   public int hashCode() {
      return this.versionNumber;
   }

   public boolean isAtLeast(ClassFileVersion var1) {
      boolean var2;
      if (this.compareTo(var1) > -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isAtMost(ClassFileVersion var1) {
      int var2 = this.compareTo(var1);
      boolean var3 = true;
      if (var2 >= 1) {
         var3 = false;
      }

      return var3;
   }

   public boolean isGreaterThan(ClassFileVersion var1) {
      boolean var2;
      if (this.compareTo(var1) > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isLessThan(ClassFileVersion var1) {
      boolean var2;
      if (this.compareTo(var1) < 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isPreviewVersion() {
      boolean var1;
      if ((this.versionNumber & -65536) == -65536) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Java ");
      var1.append(this.getJavaVersion());
      var1.append(" (");
      var1.append(this.getMinorMajorVersion());
      var1.append(")");
      return var1.toString();
   }

   protected interface VersionLocator {
      String EARLY_ACCESS = "-ea";
      String JAVA_VERSION = "java.version";

      ClassFileVersion resolve();

      @net.bytebuddy.build.HashCodeAndEqualsPlugin.Enhance
      public static class Resolved implements VersionLocator {
         private final ClassFileVersion classFileVersion;

         protected Resolved(ClassFileVersion var1) {
            this.classFileVersion = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.classFileVersion.equals(((Resolved)var1).classFileVersion);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classFileVersion.hashCode();
         }

         public ClassFileVersion resolve() {
            return this.classFileVersion;
         }
      }

      public static enum Resolver implements PrivilegedAction<VersionLocator> {
         private static final Resolver[] $VALUES;
         INSTANCE;

         static {
            Resolver var0 = new Resolver("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Resolver[]{var0};
         }

         public VersionLocator run() {
            // $FF: Couldn't be decompiled
         }
      }

      @net.bytebuddy.build.HashCodeAndEqualsPlugin.Enhance
      public static class Unresolved implements VersionLocator {
         private final String message;

         protected Unresolved(String var1) {
            this.message = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.message.equals(((Unresolved)var1).message);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.message.hashCode();
         }

         public ClassFileVersion resolve() {
            StringBuilder var1 = new StringBuilder();
            var1.append("Failed to resolve the class file version of the current VM: ");
            var1.append(this.message);
            throw new IllegalStateException(var1.toString());
         }
      }
   }
}
