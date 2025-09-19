package net.bytebuddy.dynamic.loading;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.util.jar.Attributes.Name;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface PackageDefinitionStrategy {
   Definition define(ClassLoader var1, String var2, String var3);

   public interface Definition {
      @MaybeNull
      String getImplementationTitle();

      @MaybeNull
      String getImplementationVendor();

      @MaybeNull
      String getImplementationVersion();

      @MaybeNull
      URL getSealBase();

      @MaybeNull
      String getSpecificationTitle();

      @MaybeNull
      String getSpecificationVendor();

      @MaybeNull
      String getSpecificationVersion();

      boolean isCompatibleTo(Package var1);

      boolean isDefined();

      public static class Simple implements Definition {
         @MaybeNull
         private final String implementationTitle;
         @MaybeNull
         private final String implementationVendor;
         @MaybeNull
         private final String implementationVersion;
         @MaybeNull
         protected final URL sealBase;
         @MaybeNull
         private final String specificationTitle;
         @MaybeNull
         private final String specificationVendor;
         @MaybeNull
         private final String specificationVersion;

         public Simple(@MaybeNull String var1, @MaybeNull String var2, @MaybeNull String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String var6, @MaybeNull URL var7) {
            this.specificationTitle = var1;
            this.specificationVersion = var2;
            this.specificationVendor = var3;
            this.implementationTitle = var4;
            this.implementationVersion = var5;
            this.implementationVendor = var6;
            this.sealBase = var7;
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (var1 != null && this.getClass() == var1.getClass()) {
               label83: {
                  Simple var4 = (Simple)var1;
                  String var3 = this.specificationTitle;
                  if (var3 != null) {
                     if (!var3.equals(var4.specificationTitle)) {
                        break label83;
                     }
                  } else if (var4.specificationTitle != null) {
                     break label83;
                  }

                  var3 = this.specificationVersion;
                  if (var3 != null) {
                     if (!var3.equals(var4.specificationVersion)) {
                        break label83;
                     }
                  } else if (var4.specificationVersion != null) {
                     break label83;
                  }

                  var3 = this.specificationVendor;
                  if (var3 != null) {
                     if (!var3.equals(var4.specificationVendor)) {
                        break label83;
                     }
                  } else if (var4.specificationVendor != null) {
                     break label83;
                  }

                  var3 = this.implementationTitle;
                  if (var3 != null) {
                     if (!var3.equals(var4.implementationTitle)) {
                        break label83;
                     }
                  } else if (var4.implementationTitle != null) {
                     break label83;
                  }

                  var3 = this.implementationVersion;
                  if (var3 != null) {
                     if (!var3.equals(var4.implementationVersion)) {
                        break label83;
                     }
                  } else if (var4.implementationVersion != null) {
                     break label83;
                  }

                  var3 = this.implementationVendor;
                  if (var3 != null) {
                     if (!var3.equals(var4.implementationVendor)) {
                        break label83;
                     }
                  } else if (var4.implementationVendor != null) {
                     break label83;
                  }

                  URL var5 = this.sealBase;
                  if (var5 != null) {
                     if (var5.equals(var4.sealBase)) {
                        return var2;
                     }
                  } else if (var4.sealBase == null) {
                     return var2;
                  }
               }

               var2 = false;
               return var2;
            } else {
               return false;
            }
         }

         @MaybeNull
         public String getImplementationTitle() {
            return this.implementationTitle;
         }

         @MaybeNull
         public String getImplementationVendor() {
            return this.implementationVendor;
         }

         @MaybeNull
         public String getImplementationVersion() {
            return this.implementationVersion;
         }

         @MaybeNull
         public URL getSealBase() {
            return this.sealBase;
         }

         @MaybeNull
         public String getSpecificationTitle() {
            return this.specificationTitle;
         }

         @MaybeNull
         public String getSpecificationVendor() {
            return this.specificationVendor;
         }

         @MaybeNull
         public String getSpecificationVersion() {
            return this.specificationVersion;
         }

         public int hashCode() {
            String var8 = this.specificationTitle;
            int var7 = 0;
            int var1;
            if (var8 != null) {
               var1 = var8.hashCode();
            } else {
               var1 = 0;
            }

            var8 = this.specificationVersion;
            int var2;
            if (var8 != null) {
               var2 = var8.hashCode();
            } else {
               var2 = 0;
            }

            var8 = this.specificationVendor;
            int var3;
            if (var8 != null) {
               var3 = var8.hashCode();
            } else {
               var3 = 0;
            }

            var8 = this.implementationTitle;
            int var4;
            if (var8 != null) {
               var4 = var8.hashCode();
            } else {
               var4 = 0;
            }

            var8 = this.implementationVersion;
            int var5;
            if (var8 != null) {
               var5 = var8.hashCode();
            } else {
               var5 = 0;
            }

            var8 = this.implementationVendor;
            int var6;
            if (var8 != null) {
               var6 = var8.hashCode();
            } else {
               var6 = 0;
            }

            URL var9 = this.sealBase;
            if (var9 != null) {
               var7 = var9.hashCode();
            }

            return (((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7;
         }

         public boolean isCompatibleTo(Package var1) {
            URL var2 = this.sealBase;
            return var2 == null ? var1.isSealed() ^ true : var1.isSealed(var2);
         }

         public boolean isDefined() {
            return true;
         }
      }

      public static enum Trivial implements Definition {
         private static final Trivial[] $VALUES;
         INSTANCE;

         @AlwaysNull
         private static final URL NOT_SEALED;
         @AlwaysNull
         private static final String NO_VALUE;

         static {
            Trivial var0 = new Trivial("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Trivial[]{var0};
            NO_VALUE = null;
            NOT_SEALED = null;
         }

         @MaybeNull
         public String getImplementationTitle() {
            return NO_VALUE;
         }

         public String getImplementationVendor() {
            return NO_VALUE;
         }

         @MaybeNull
         public String getImplementationVersion() {
            return NO_VALUE;
         }

         @MaybeNull
         public URL getSealBase() {
            return NOT_SEALED;
         }

         @MaybeNull
         public String getSpecificationTitle() {
            return NO_VALUE;
         }

         @MaybeNull
         public String getSpecificationVendor() {
            return NO_VALUE;
         }

         @MaybeNull
         public String getSpecificationVersion() {
            return NO_VALUE;
         }

         public boolean isCompatibleTo(Package var1) {
            return true;
         }

         public boolean isDefined() {
            return true;
         }
      }

      public static enum Undefined implements Definition {
         private static final Undefined[] $VALUES;
         INSTANCE;

         static {
            Undefined var0 = new Undefined("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Undefined[]{var0};
         }

         public String getImplementationTitle() {
            throw new IllegalStateException("Cannot read property of undefined package");
         }

         public String getImplementationVendor() {
            throw new IllegalStateException("Cannot read property of undefined package");
         }

         public String getImplementationVersion() {
            throw new IllegalStateException("Cannot read property of undefined package");
         }

         public URL getSealBase() {
            throw new IllegalStateException("Cannot read property of undefined package");
         }

         public String getSpecificationTitle() {
            throw new IllegalStateException("Cannot read property of undefined package");
         }

         public String getSpecificationVendor() {
            throw new IllegalStateException("Cannot read property of undefined package");
         }

         public String getSpecificationVersion() {
            throw new IllegalStateException("Cannot read property of undefined package");
         }

         public boolean isCompatibleTo(Package var1) {
            throw new IllegalStateException("Cannot check compatibility to undefined package");
         }

         public boolean isDefined() {
            return false;
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ManifestReading implements PackageDefinitionStrategy {
      private static final Attributes.Name[] ATTRIBUTE_NAMES;
      @AlwaysNull
      private static final URL NOT_SEALED;
      private final SealBaseLocator sealBaseLocator;

      static {
         ATTRIBUTE_NAMES = new Attributes.Name[]{Name.SPECIFICATION_TITLE, Name.SPECIFICATION_VERSION, Name.SPECIFICATION_VENDOR, Name.IMPLEMENTATION_TITLE, Name.IMPLEMENTATION_VERSION, Name.IMPLEMENTATION_VENDOR, Name.SEALED};
      }

      public ManifestReading() {
         this(new SealBaseLocator.ForTypeResourceUrl());
      }

      public ManifestReading(SealBaseLocator var1) {
         this.sealBaseLocator = var1;
      }

      public Definition define(ClassLoader var1, String var2, String var3) {
         InputStream var7 = var1.getResourceAsStream("META-INF/MANIFEST.MF");
         if (var7 != null) {
            IOException var157;
            label1223: {
               boolean var10001;
               Definition.Simple var149;
               label1227: {
                  Throwable var10000;
                  label1233: {
                     HashMap var8;
                     Attributes var9;
                     Manifest var12;
                     try {
                        var12 = new Manifest(var7);
                        var8 = new HashMap();
                        var9 = var12.getMainAttributes();
                     } catch (Throwable var145) {
                        var10000 = var145;
                        var10001 = false;
                        break label1233;
                     }

                     byte var5 = 0;
                     int var4;
                     int var6;
                     if (var9 != null) {
                        Attributes.Name[] var10;
                        try {
                           var10 = ATTRIBUTE_NAMES;
                           var6 = var10.length;
                        } catch (Throwable var144) {
                           var10000 = var144;
                           var10001 = false;
                           break label1233;
                        }

                        for(var4 = 0; var4 < var6; ++var4) {
                           Attributes.Name var11 = var10[var4];

                           try {
                              var8.put(var11, var9.getValue(var11));
                           } catch (Throwable var143) {
                              var10000 = var143;
                              var10001 = false;
                              break label1233;
                           }
                        }
                     }

                     Attributes var153;
                     try {
                        var153 = var12.getAttributes(var2.replace('.', '/').concat("/"));
                     } catch (Throwable var142) {
                        var10000 = var142;
                        var10001 = false;
                        break label1233;
                     }

                     String var155;
                     if (var153 != null) {
                        Attributes.Name[] var151;
                        try {
                           var151 = ATTRIBUTE_NAMES;
                           var6 = var151.length;
                        } catch (Throwable var141) {
                           var10000 = var141;
                           var10001 = false;
                           break label1233;
                        }

                        for(var4 = var5; var4 < var6; ++var4) {
                           Attributes.Name var148 = var151[var4];

                           try {
                              var155 = var153.getValue(var148);
                           } catch (Throwable var140) {
                              var10000 = var140;
                              var10001 = false;
                              break label1233;
                           }

                           if (var155 != null) {
                              try {
                                 var8.put(var148, var155);
                              } catch (Throwable var139) {
                                 var10000 = var139;
                                 var10001 = false;
                                 break label1233;
                              }
                           }
                        }
                     }

                     String var13;
                     URL var146;
                     String var152;
                     String var154;
                     String var156;
                     label1184: {
                        try {
                           var154 = (String)var8.get(Name.SPECIFICATION_TITLE);
                           var155 = (String)var8.get(Name.SPECIFICATION_VERSION);
                           var13 = (String)var8.get(Name.SPECIFICATION_VENDOR);
                           var156 = (String)var8.get(Name.IMPLEMENTATION_TITLE);
                           var2 = (String)var8.get(Name.IMPLEMENTATION_VERSION);
                           var152 = (String)var8.get(Name.IMPLEMENTATION_VENDOR);
                           if (Boolean.parseBoolean((String)var8.get(Name.SEALED))) {
                              var146 = this.sealBaseLocator.findSealBase(var1, var3);
                              break label1184;
                           }
                        } catch (Throwable var138) {
                           var10000 = var138;
                           var10001 = false;
                           break label1233;
                        }

                        try {
                           var146 = NOT_SEALED;
                        } catch (Throwable var137) {
                           var10000 = var137;
                           var10001 = false;
                           break label1233;
                        }
                     }

                     label1175:
                     try {
                        var149 = new Definition.Simple(var154, var155, var13, var156, var2, var152, var146);
                        break label1227;
                     } catch (Throwable var136) {
                        var10000 = var136;
                        var10001 = false;
                        break label1175;
                     }
                  }

                  Throwable var147 = var10000;

                  try {
                     var7.close();
                     throw var147;
                  } catch (IOException var134) {
                     var157 = var134;
                     var10001 = false;
                     break label1223;
                  }
               }

               try {
                  var7.close();
                  return var149;
               } catch (IOException var135) {
                  var157 = var135;
                  var10001 = false;
               }
            }

            IOException var150 = var157;
            throw new IllegalStateException("Error while reading manifest file", var150);
         } else {
            return PackageDefinitionStrategy.Definition.Trivial.INSTANCE;
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.sealBaseLocator.equals(((ManifestReading)var1).sealBaseLocator);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.sealBaseLocator.hashCode();
      }

      public interface SealBaseLocator {
         @MaybeNull
         URL findSealBase(ClassLoader var1, String var2);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForFixedValue implements SealBaseLocator {
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final URL sealBase;

            public ForFixedValue(@MaybeNull URL var1) {
               this.sealBase = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               boolean var2 = true;
               if (this == var1) {
                  return true;
               } else if (var1 != null && this.getClass() == var1.getClass()) {
                  ForFixedValue var3 = (ForFixedValue)var1;
                  URL var4 = this.sealBase;
                  URL var5 = var3.sealBase;
                  if (var4 == null) {
                     if (var5 != null) {
                        var2 = false;
                     }
                  } else {
                     var2 = var4.equals(var5);
                  }

                  return var2;
               } else {
                  return false;
               }
            }

            @MaybeNull
            public URL findSealBase(ClassLoader var1, String var2) {
               return this.sealBase;
            }

            public int hashCode() {
               URL var2 = this.sealBase;
               int var1;
               if (var2 == null) {
                  var1 = 17;
               } else {
                  var1 = var2.hashCode();
               }

               return var1;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForTypeResourceUrl implements SealBaseLocator {
            private static final String CLASS_FILE_EXTENSION = ".class";
            private static final int EXCLUDE_INITIAL_SLASH = 1;
            private static final String FILE_SYSTEM = "file";
            private static final String JAR_FILE = "jar";
            private static final String RUNTIME_IMAGE = "jrt";
            private final SealBaseLocator fallback;

            public ForTypeResourceUrl() {
               this(PackageDefinitionStrategy.ManifestReading.SealBaseLocator.NonSealing.INSTANCE);
            }

            public ForTypeResourceUrl(SealBaseLocator var1) {
               this.fallback = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.fallback.equals(((ForTypeResourceUrl)var1).fallback);
               }
            }

            @MaybeNull
            public URL findSealBase(ClassLoader var1, String var2) {
               StringBuilder var12;
               URL var13;
               MalformedURLException var10000;
               label51: {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(var2.replace('.', '/'));
                  var4.append(".class");
                  var13 = var1.getResource(var4.toString());
                  if (var13 != null) {
                     boolean var10001;
                     try {
                        if (var13.getProtocol().equals("jar")) {
                           return URI.create(var13.getPath().substring(0, var13.getPath().indexOf(33))).toURL();
                        }
                     } catch (MalformedURLException var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label51;
                     }

                     try {
                        if (var13.getProtocol().equals("file")) {
                           return var13;
                        }
                     } catch (MalformedURLException var6) {
                        var10000 = var6;
                        var10001 = false;
                        break label51;
                     }

                     int var3;
                     String var9;
                     try {
                        if (!var13.getProtocol().equals("jrt")) {
                           return this.fallback.findSealBase(var1, var2);
                        }

                        var9 = var13.getPath();
                        var3 = var9.indexOf(47, 1);
                     } catch (MalformedURLException var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label51;
                     }

                     URL var10;
                     if (var3 == -1) {
                        var10 = var13;
                     } else {
                        try {
                           var12 = new StringBuilder();
                           var12.append("jrt:");
                           var12.append(var9.substring(0, var3));
                           var10 = URI.create(var12.toString()).toURL();
                        } catch (MalformedURLException var5) {
                           var10000 = var5;
                           var10001 = false;
                           break label51;
                        }
                     }

                     return var10;
                  }

                  return this.fallback.findSealBase(var1, var2);
               }

               MalformedURLException var11 = var10000;
               var12 = new StringBuilder();
               var12.append("Unexpected URL: ");
               var12.append(var13);
               throw new IllegalStateException(var12.toString(), var11);
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.fallback.hashCode();
            }
         }

         public static enum NonSealing implements SealBaseLocator {
            private static final NonSealing[] $VALUES;
            INSTANCE;

            static {
               NonSealing var0 = new NonSealing("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NonSealing[]{var0};
            }

            @MaybeNull
            public URL findSealBase(ClassLoader var1, String var2) {
               return PackageDefinitionStrategy.ManifestReading.NOT_SEALED;
            }
         }
      }
   }

   public static enum NoOp implements PackageDefinitionStrategy {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public Definition define(ClassLoader var1, String var2, String var3) {
         return PackageDefinitionStrategy.Definition.Undefined.INSTANCE;
      }
   }

   public static enum Trivial implements PackageDefinitionStrategy {
      private static final Trivial[] $VALUES;
      INSTANCE;

      static {
         Trivial var0 = new Trivial("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Trivial[]{var0};
      }

      public Definition define(ClassLoader var1, String var2, String var3) {
         return PackageDefinitionStrategy.Definition.Trivial.INSTANCE;
      }
   }
}
