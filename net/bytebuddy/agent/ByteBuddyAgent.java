package net.bytebuddy.agent;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.CodeSource;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import java.util.jar.Attributes.Name;
import net.bytebuddy.agent.utility.nullability.AlwaysNull;
import net.bytebuddy.agent.utility.nullability.MaybeNull;

public class ByteBuddyAgent {
   private static final String AGENT_CLASS_PROPERTY = "Agent-Class";
   private static final String ATTACHER_FILE_NAME = "byteBuddyAttacher";
   private static final AttachmentTypeEvaluator ATTACHMENT_TYPE_EVALUATOR;
   @AlwaysNull
   private static final ClassLoader BOOTSTRAP_CLASS_LOADER;
   private static final int BUFFER_SIZE = 8192;
   @AlwaysNull
   private static final File CANNOT_SELF_RESOLVE;
   private static final String CAN_REDEFINE_CLASSES_PROPERTY = "Can-Redefine-Classes";
   private static final String CAN_RETRANSFORM_CLASSES_PROPERTY = "Can-Retransform-Classes";
   private static final String CAN_SET_NATIVE_METHOD_PREFIX = "Can-Set-Native-Method-Prefix";
   private static final String CLASS_FILE_EXTENSION = ".class";
   private static final String CLASS_PATH_ARGUMENT = "-cp";
   private static final int END_OF_FILE = -1;
   private static final String FILE_PROTOCOL = "file";
   private static final String INSTRUMENTATION_METHOD = "getInstrumentation";
   private static final String JAR_FILE_EXTENSION = ".jar";
   private static final String JAVA_HOME = "java.home";
   public static final String LATENT_RESOLVE = "net.bytebuddy.agent.latent";
   private static final String MANIFEST_VERSION_VALUE = "1.0";
   private static final String OS_NAME = "os.name";
   private static final int START_INDEX = 0;
   private static final int SUCCESSFUL_ATTACH = 0;
   @AlwaysNull
   private static final Instrumentation UNAVAILABLE;
   @AlwaysNull
   private static final String WITHOUT_ARGUMENT;

   static {
      ATTACHMENT_TYPE_EVALUATOR = (AttachmentTypeEvaluator)doPrivileged(ByteBuddyAgent.AttachmentTypeEvaluator.InstallationAction.INSTANCE);
   }

   private ByteBuddyAgent() {
      throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
   }

   public static void attach(File var0, String var1) {
      attach(var0, var1, WITHOUT_ARGUMENT);
   }

   public static void attach(File var0, String var1, @MaybeNull String var2) {
      attach(var0, var1, var2, ByteBuddyAgent.AttachmentProvider.DEFAULT);
   }

   public static void attach(File var0, String var1, @MaybeNull String var2, AttachmentProvider var3) {
      install(var3, var1, var2, new AgentProvider.ForExistingAgent(var0), false);
   }

   public static void attach(File var0, String var1, AttachmentProvider var2) {
      attach(var0, var1, WITHOUT_ARGUMENT, var2);
   }

   public static void attach(File var0, ProcessProvider var1) {
      attach(var0, var1, WITHOUT_ARGUMENT);
   }

   public static void attach(File var0, ProcessProvider var1, @MaybeNull String var2) {
      attach(var0, var1, var2, ByteBuddyAgent.AttachmentProvider.DEFAULT);
   }

   public static void attach(File var0, ProcessProvider var1, @MaybeNull String var2, AttachmentProvider var3) {
      install(var3, var1.resolve(), var2, new AgentProvider.ForExistingAgent(var0), false);
   }

   public static void attach(File var0, ProcessProvider var1, AttachmentProvider var2) {
      attach(var0, var1, WITHOUT_ARGUMENT, var2);
   }

   public static void attachNative(File var0, String var1) {
      attachNative(var0, var1, WITHOUT_ARGUMENT);
   }

   public static void attachNative(File var0, String var1, @MaybeNull String var2) {
      attachNative(var0, var1, var2, ByteBuddyAgent.AttachmentProvider.DEFAULT);
   }

   public static void attachNative(File var0, String var1, @MaybeNull String var2, AttachmentProvider var3) {
      install(var3, var1, var2, new AgentProvider.ForExistingAgent(var0), true);
   }

   public static void attachNative(File var0, String var1, AttachmentProvider var2) {
      attachNative(var0, var1, WITHOUT_ARGUMENT, var2);
   }

   public static void attachNative(File var0, ProcessProvider var1) {
      attachNative(var0, var1, WITHOUT_ARGUMENT);
   }

   public static void attachNative(File var0, ProcessProvider var1, @MaybeNull String var2) {
      attachNative(var0, var1, var2, ByteBuddyAgent.AttachmentProvider.DEFAULT);
   }

   public static void attachNative(File var0, ProcessProvider var1, @MaybeNull String var2, AttachmentProvider var3) {
      install(var3, var1.resolve(), var2, new AgentProvider.ForExistingAgent(var0), true);
   }

   public static void attachNative(File var0, ProcessProvider var1, AttachmentProvider var2) {
      attachNative(var0, var1, WITHOUT_ARGUMENT, var2);
   }

   @MaybeNull
   private static Instrumentation doGetInstrumentation() {
      try {
         Class var3 = Class.forName(Installer.class.getName(), true, ClassLoader.getSystemClassLoader());

         try {
            Class var1 = Class.forName("java.lang.Module");
            Method var2 = Class.class.getMethod("getModule");
            Object var0 = var2.invoke(ByteBuddyAgent.class);
            Object var7 = var2.invoke(var3);
            if (!(Boolean)var1.getMethod("canRead", var1).invoke(var0, var7)) {
               var1.getMethod("addReads", var1).invoke(var0, var7);
            }
         } catch (ClassNotFoundException var4) {
         }

         Instrumentation var6 = (Instrumentation)Class.forName(Installer.class.getName(), true, ClassLoader.getSystemClassLoader()).getMethod("getInstrumentation").invoke((Object)null);
         return var6;
      } catch (Exception var5) {
         return UNAVAILABLE;
      }
   }

   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      try {
         Object var1 = Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedAction.class).invoke((Object)null, var0);
         return var1;
      } catch (ClassNotFoundException var2) {
         return var0.run();
      } catch (InvocationTargetException var3) {
         throw new IllegalStateException("Failed to invoke access controller", var3.getTargetException());
      } catch (IllegalAccessException var4) {
         throw new IllegalStateException("Failed to access access controller", var4);
      } catch (NoSuchMethodException var5) {
         throw new IllegalStateException("Failed to resolve well-known access controller method", var5);
      }
   }

   public static Instrumentation getInstrumentation() {
      Instrumentation var0 = doGetInstrumentation();
      if (var0 != null) {
         return var0;
      } else {
         throw new IllegalStateException("The Byte Buddy agent is not initialized or unavailable");
      }
   }

   public static Instrumentation install() {
      return install(ByteBuddyAgent.AttachmentProvider.DEFAULT);
   }

   public static Instrumentation install(AttachmentProvider var0) {
      return install(var0, ByteBuddyAgent.ProcessProvider.ForCurrentVm.INSTANCE);
   }

   public static Instrumentation install(AttachmentProvider var0, ProcessProvider var1) {
      Class var2 = ByteBuddyAgent.class;
      synchronized(var2){}

      Throwable var10000;
      label78: {
         boolean var10001;
         Instrumentation var3;
         try {
            var3 = doGetInstrumentation();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label78;
         }

         if (var3 != null) {
            return var3;
         }

         Instrumentation var11;
         try {
            install(var0, var1.resolve(), WITHOUT_ARGUMENT, ByteBuddyAgent.AgentProvider.ForByteBuddyAgent.INSTANCE, false);
            var11 = getInstrumentation();
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         return var11;
      }

      Throwable var10 = var10000;
      throw var10;
   }

   public static Instrumentation install(ProcessProvider var0) {
      return install(ByteBuddyAgent.AttachmentProvider.DEFAULT, var0);
   }

   private static void install(AttachmentProvider var0, String var1, @MaybeNull String var2, AgentProvider var3, boolean var4) {
      AttachmentProvider.Accessor var5 = var0.attempt();
      if (!var5.isAvailable()) {
         throw new IllegalStateException("No compatible attachment provider is available");
      } else {
         try {
            if (var5.isExternalAttachmentRequired() && ATTACHMENT_TYPE_EVALUATOR.requiresExternalAttachment(var1)) {
               installExternal(var5.getExternalAttachment(), var1, var3.resolve(), var4, var2);
            } else {
               Attacher.install(var5.getVirtualMachineType(), var1, var3.resolve().getAbsolutePath(), var4, var2);
            }

         } catch (RuntimeException var6) {
            throw var6;
         } catch (Exception var7) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Error during attachment using: ");
            var8.append(var0);
            throw new IllegalStateException(var8.toString(), var7);
         }
      }
   }

   private static void installExternal(AttachmentProvider.Accessor.ExternalAttachment var0, String var1, File var2, boolean var3, @MaybeNull String var4) throws Exception {
      File var6;
      Throwable var10000;
      Throwable var3922;
      label29971: {
         String var9 = "";
         File var10 = trySelfResolve();
         File var7 = null;
         File var8 = null;
         FileOutputStream var11 = null;
         int var5;
         boolean var10001;
         IllegalStateException var3926;
         StringBuilder var3932;
         if (var10 == null) {
            var6 = var8;

            StringBuilder var3927;
            try {
               var3927 = new StringBuilder;
            } catch (Throwable var3910) {
               var10000 = var3910;
               var10001 = false;
               break label29971;
            }

            var6 = var8;

            try {
               var3927.<init>();
            } catch (Throwable var3909) {
               var10000 = var3909;
               var10001 = false;
               break label29971;
            }

            var6 = var8;

            try {
               var3927.append('/');
            } catch (Throwable var3908) {
               var10000 = var3908;
               var10001 = false;
               break label29971;
            }

            var6 = var8;

            try {
               var3927.append(Attacher.class.getName().replace('.', '/'));
            } catch (Throwable var3907) {
               var10000 = var3907;
               var10001 = false;
               break label29971;
            }

            var6 = var8;

            try {
               var3927.append(".class");
            } catch (Throwable var3906) {
               var10000 = var3906;
               var10001 = false;
               break label29971;
            }

            var6 = var8;

            InputStream var12;
            try {
               var12 = Attacher.class.getResourceAsStream(var3927.toString());
            } catch (Throwable var3905) {
               var10000 = var3905;
               var10001 = false;
               break label29971;
            }

            if (var12 == null) {
               var6 = var8;

               try {
                  var3926 = new IllegalStateException;
               } catch (Throwable var3865) {
                  var10000 = var3865;
                  var10001 = false;
                  break label29971;
               }

               var6 = var8;

               try {
                  var3926.<init>("Cannot locate class file for Byte Buddy installation process");
               } catch (Throwable var3864) {
                  var10000 = var3864;
                  var10001 = false;
                  break label29971;
               }

               var6 = var8;

               try {
                  throw var3926;
               } catch (Throwable var3863) {
                  var10000 = var3863;
                  var10001 = false;
                  break label29971;
               }
            }

            var8 = var11;

            label29964: {
               label29965: {
                  try {
                     var7 = File.createTempFile("byteBuddyAttacher", ".jar");
                  } catch (Throwable var3921) {
                     var10000 = var3921;
                     var10001 = false;
                     break label29965;
                  }

                  var8 = var7;

                  JarOutputStream var3928;
                  try {
                     var3928 = new JarOutputStream;
                  } catch (Throwable var3920) {
                     var10000 = var3920;
                     var10001 = false;
                     break label29965;
                  }

                  var8 = var7;

                  try {
                     var11 = new FileOutputStream;
                  } catch (Throwable var3919) {
                     var10000 = var3919;
                     var10001 = false;
                     break label29965;
                  }

                  var8 = var7;

                  try {
                     var11.<init>(var7);
                  } catch (Throwable var3918) {
                     var10000 = var3918;
                     var10001 = false;
                     break label29965;
                  }

                  var8 = var7;

                  try {
                     var3928.<init>(var11);
                  } catch (Throwable var3917) {
                     var10000 = var3917;
                     var10001 = false;
                     break label29965;
                  }

                  label29966: {
                     label29932: {
                        byte[] var3930;
                        try {
                           var3932 = new StringBuilder();
                           var3932.append(Attacher.class.getName().replace('.', '/'));
                           var3932.append(".class");
                           JarEntry var3929 = new JarEntry(var3932.toString());
                           var3928.putNextEntry(var3929);
                           var3930 = new byte[8192];
                        } catch (Throwable var3916) {
                           var10000 = var3916;
                           var10001 = false;
                           break label29932;
                        }

                        while(true) {
                           try {
                              var5 = var12.read(var3930);
                           } catch (Throwable var3914) {
                              var10000 = var3914;
                              var10001 = false;
                              break;
                           }

                           if (var5 == -1) {
                              try {
                                 var3928.closeEntry();
                                 break label29966;
                              } catch (Throwable var3913) {
                                 var10000 = var3913;
                                 var10001 = false;
                                 break;
                              }
                           }

                           try {
                              var3928.write(var3930, 0, var5);
                           } catch (Throwable var3915) {
                              var10000 = var3915;
                              var10001 = false;
                              break;
                           }
                        }
                     }

                     var3922 = var10000;
                     var8 = var7;

                     try {
                        var3928.close();
                     } catch (Throwable var3911) {
                        var10000 = var3911;
                        var10001 = false;
                        break label29965;
                     }

                     var8 = var7;

                     try {
                        throw var3922;
                     } catch (Throwable var3862) {
                        var10000 = var3862;
                        var10001 = false;
                        break label29965;
                     }
                  }

                  var8 = var7;

                  label29917:
                  try {
                     var3928.close();
                     break label29964;
                  } catch (Throwable var3912) {
                     var10000 = var3912;
                     var10001 = false;
                     break label29917;
                  }
               }

               var3922 = var10000;
               var6 = var8;

               try {
                  var12.close();
               } catch (Throwable var3861) {
                  var10000 = var3861;
                  var10001 = false;
                  break label29971;
               }

               var6 = var8;

               try {
                  throw var3922;
               } catch (Throwable var3860) {
                  var10000 = var3860;
                  var10001 = false;
                  break label29971;
               }
            }

            var6 = var7;

            try {
               var12.close();
            } catch (Throwable var3904) {
               var10000 = var3904;
               var10001 = false;
               break label29971;
            }
         }

         var6 = var7;

         try {
            var3932 = new StringBuilder;
         } catch (Throwable var3903) {
            var10000 = var3903;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3932.<init>();
         } catch (Throwable var3902) {
            var10000 = var3902;
            var10001 = false;
            break label29971;
         }

         var8 = var10;
         if (var10 == null) {
            var8 = var7;
         }

         var6 = var7;

         try {
            var3932.append(var8.getCanonicalPath());
         } catch (Throwable var3901) {
            var10000 = var3901;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         Iterator var3935;
         try {
            var3935 = var0.getClassPath().iterator();
         } catch (Throwable var3899) {
            var10000 = var3899;
            var10001 = false;
            break label29971;
         }

         while(true) {
            var6 = var7;

            try {
               if (!var3935.hasNext()) {
                  break;
               }
            } catch (Throwable var3900) {
               var10000 = var3900;
               var10001 = false;
               break label29971;
            }

            var6 = var7;

            try {
               var10 = (File)var3935.next();
            } catch (Throwable var3898) {
               var10000 = var3898;
               var10001 = false;
               break label29971;
            }

            var6 = var7;

            try {
               var3932.append(File.pathSeparatorChar);
            } catch (Throwable var3897) {
               var10000 = var3897;
               var10001 = false;
               break label29971;
            }

            var6 = var7;

            try {
               var3932.append(var10.getCanonicalPath());
            } catch (Throwable var3896) {
               var10000 = var3896;
               var10001 = false;
               break label29971;
            }
         }

         var6 = var7;

         ProcessBuilder var3931;
         try {
            var3931 = new ProcessBuilder;
         } catch (Throwable var3895) {
            var10000 = var3895;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         StringBuilder var3933;
         try {
            var3933 = new StringBuilder;
         } catch (Throwable var3894) {
            var10000 = var3894;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933.<init>();
         } catch (Throwable var3893) {
            var10000 = var3893;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933.append(System.getProperty("java.home"));
         } catch (Throwable var3892) {
            var10000 = var3892;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933.append(File.separatorChar);
         } catch (Throwable var3891) {
            var10000 = var3891;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933.append("bin");
         } catch (Throwable var3890) {
            var10000 = var3890;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933.append(File.separatorChar);
         } catch (Throwable var3889) {
            var10000 = var3889;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         String var3937;
         label29821: {
            label29820: {
               try {
                  if (System.getProperty("os.name", "").toLowerCase(Locale.US).contains("windows")) {
                     break label29820;
                  }
               } catch (Throwable var3888) {
                  var10000 = var3888;
                  var10001 = false;
                  break label29971;
               }

               var3937 = "java";
               break label29821;
            }

            var3937 = "java.exe";
         }

         var6 = var7;

         try {
            var3933.append(var3937);
         } catch (Throwable var3887) {
            var10000 = var3887;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3937 = var3933.toString();
         } catch (Throwable var3886) {
            var10000 = var3886;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933 = new StringBuilder;
         } catch (Throwable var3885) {
            var10000 = var3885;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933.<init>();
         } catch (Throwable var3884) {
            var10000 = var3884;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933.append("-Dnet.bytebuddy.agent.attacher.dump=");
         } catch (Throwable var3883) {
            var10000 = var3883;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3933.append(System.getProperty("net.bytebuddy.agent.attacher.dump", ""));
         } catch (Throwable var3882) {
            var10000 = var3882;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         String var3936;
         try {
            var3936 = var3933.toString();
         } catch (Throwable var3881) {
            var10000 = var3881;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         String var3934;
         try {
            var3934 = var3932.toString();
         } catch (Throwable var3880) {
            var10000 = var3880;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         String var13;
         try {
            var13 = Attacher.class.getName();
         } catch (Throwable var3879) {
            var10000 = var3879;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         String var14;
         try {
            var14 = var0.getVirtualMachineType();
         } catch (Throwable var3878) {
            var10000 = var3878;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         String var15;
         try {
            var15 = var2.getAbsolutePath();
         } catch (Throwable var3877) {
            var10000 = var3877;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         String var3925;
         try {
            var3925 = Boolean.toString(var3);
         } catch (Throwable var3876) {
            var10000 = var3876;
            var10001 = false;
            break label29971;
         }

         String var3923;
         if (var4 == null) {
            var3923 = var9;
         } else {
            var6 = var7;

            StringBuilder var3924;
            try {
               var3924 = new StringBuilder;
            } catch (Throwable var3875) {
               var10000 = var3875;
               var10001 = false;
               break label29971;
            }

            var6 = var7;

            try {
               var3924.<init>();
            } catch (Throwable var3874) {
               var10000 = var3874;
               var10001 = false;
               break label29971;
            }

            var6 = var7;

            try {
               var3924.append("=");
            } catch (Throwable var3873) {
               var10000 = var3873;
               var10001 = false;
               break label29971;
            }

            var6 = var7;

            try {
               var3924.append(var4);
            } catch (Throwable var3872) {
               var10000 = var3872;
               var10001 = false;
               break label29971;
            }

            var6 = var7;

            try {
               var3923 = var3924.toString();
            } catch (Throwable var3871) {
               var10000 = var3871;
               var10001 = false;
               break label29971;
            }
         }

         var6 = var7;

         try {
            var3931.<init>(new String[]{var3937, var3936, "-cp", var3934, var13, var14, var1, var15, var3925, var3923});
         } catch (Throwable var3870) {
            var10000 = var3870;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var5 = var3931.start().waitFor();
         } catch (Throwable var3869) {
            var10000 = var3869;
            var10001 = false;
            break label29971;
         }

         if (var5 == 0) {
            if (var7 != null && !var7.delete()) {
               var7.deleteOnExit();
            }

            return;
         }

         var6 = var7;

         try {
            var3926 = new IllegalStateException;
         } catch (Throwable var3868) {
            var10000 = var3868;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         try {
            var3926.<init>("Could not self-attach to current VM using external process");
         } catch (Throwable var3867) {
            var10000 = var3867;
            var10001 = false;
            break label29971;
         }

         var6 = var7;

         label29730:
         try {
            throw var3926;
         } catch (Throwable var3866) {
            var10000 = var3866;
            var10001 = false;
            break label29730;
         }
      }

      var3922 = var10000;
      if (var6 != null && !var6.delete()) {
         var6.deleteOnExit();
      }

      throw var3922;
   }

   @MaybeNull
   private static File trySelfResolve() {
      // $FF: Couldn't be decompiled
   }

   protected interface AgentProvider {
      File resolve() throws IOException;

      public static enum ForByteBuddyAgent implements AgentProvider {
         private static final ForByteBuddyAgent[] $VALUES;
         private static final String AGENT_FILE_NAME = "byteBuddyAgent";
         INSTANCE;

         static {
            ForByteBuddyAgent var0 = new ForByteBuddyAgent("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForByteBuddyAgent[]{var0};
         }

         private static File createJarFile() throws IOException {
            StringBuilder var1 = new StringBuilder();
            var1.append('/');
            var1.append(Installer.class.getName().replace('.', '/'));
            var1.append(".class");
            InputStream var62 = Installer.class.getResourceAsStream(var1.toString());
            if (var62 != null) {
               File var2;
               label450: {
                  Throwable var10000;
                  Throwable var63;
                  label454: {
                     JarOutputStream var68;
                     boolean var10001;
                     try {
                        var2 = File.createTempFile("byteBuddyAgent", ".jar");
                        var2.deleteOnExit();
                        Manifest var3 = new Manifest();
                        var3.getMainAttributes().put(Name.MANIFEST_VERSION, "1.0");
                        Attributes var5 = var3.getMainAttributes();
                        Attributes.Name var4 = new Attributes.Name("Agent-Class");
                        var5.put(var4, Installer.class.getName());
                        Attributes var66 = var3.getMainAttributes();
                        Attributes.Name var67 = new Attributes.Name("Can-Redefine-Classes");
                        var66.put(var67, Boolean.TRUE.toString());
                        var5 = var3.getMainAttributes();
                        var4 = new Attributes.Name("Can-Retransform-Classes");
                        var5.put(var4, Boolean.TRUE.toString());
                        var5 = var3.getMainAttributes();
                        var4 = new Attributes.Name("Can-Set-Native-Method-Prefix");
                        var5.put(var4, Boolean.TRUE.toString());
                        FileOutputStream var69 = new FileOutputStream(var2);
                        var68 = new JarOutputStream(var69, var3);
                     } catch (Throwable var61) {
                        var10000 = var61;
                        var10001 = false;
                        break label454;
                     }

                     label455: {
                        label444: {
                           byte[] var65;
                           try {
                              StringBuilder var70 = new StringBuilder();
                              var70.append(Installer.class.getName().replace('.', '/'));
                              var70.append(".class");
                              JarEntry var64 = new JarEntry(var70.toString());
                              var68.putNextEntry(var64);
                              var65 = new byte[8192];
                           } catch (Throwable var60) {
                              var10000 = var60;
                              var10001 = false;
                              break label444;
                           }

                           while(true) {
                              int var0;
                              try {
                                 var0 = var62.read(var65);
                              } catch (Throwable var58) {
                                 var10000 = var58;
                                 var10001 = false;
                                 break;
                              }

                              if (var0 == -1) {
                                 try {
                                    var68.closeEntry();
                                    break label455;
                                 } catch (Throwable var57) {
                                    var10000 = var57;
                                    var10001 = false;
                                    break;
                                 }
                              }

                              try {
                                 var68.write(var65, 0, var0);
                              } catch (Throwable var59) {
                                 var10000 = var59;
                                 var10001 = false;
                                 break;
                              }
                           }
                        }

                        var63 = var10000;

                        try {
                           var68.close();
                           throw var63;
                        } catch (Throwable var55) {
                           var10000 = var55;
                           var10001 = false;
                           break label454;
                        }
                     }

                     label430:
                     try {
                        var68.close();
                        break label450;
                     } catch (Throwable var56) {
                        var10000 = var56;
                        var10001 = false;
                        break label430;
                     }
                  }

                  var63 = var10000;
                  var62.close();
                  throw var63;
               }

               var62.close();
               return var2;
            } else {
               throw new IllegalStateException("Cannot locate class file for Byte Buddy installer");
            }
         }

         @MaybeNull
         private static File trySelfResolve() throws IOException {
            ProtectionDomain var1 = Installer.class.getProtectionDomain();
            if (Boolean.getBoolean("net.bytebuddy.agent.latent")) {
               return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
            } else if (var1 == null) {
               return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
            } else {
               CodeSource var53 = var1.getCodeSource();
               if (var53 == null) {
                  return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
               } else {
                  URL var2 = var53.getLocation();
                  if (!var2.getProtocol().equals("file")) {
                     return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                  } else {
                     File var54;
                     try {
                        var54 = new File(var2.toURI());
                     } catch (URISyntaxException var46) {
                        var54 = new File(var2.getPath());
                     }

                     if (var54.isFile() && var54.canRead()) {
                        JarInputStream var55 = new JarInputStream(new FileInputStream(var54));

                        Throwable var10000;
                        label617: {
                           Manifest var3;
                           boolean var10001;
                           try {
                              var3 = var55.getManifest();
                           } catch (Throwable var52) {
                              var10000 = var52;
                              var10001 = false;
                              break label617;
                           }

                           if (var3 == null) {
                              label592: {
                                 try {
                                    var54 = ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                                 } catch (Throwable var47) {
                                    var10000 = var47;
                                    var10001 = false;
                                    break label592;
                                 }

                                 var55.close();
                                 return var54;
                              }
                           } else {
                              label613: {
                                 Attributes var57;
                                 try {
                                    var57 = var3.getMainAttributes();
                                 } catch (Throwable var51) {
                                    var10000 = var51;
                                    var10001 = false;
                                    break label613;
                                 }

                                 if (var57 == null) {
                                    label595: {
                                       try {
                                          var54 = ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                                       } catch (Throwable var48) {
                                          var10000 = var48;
                                          var10001 = false;
                                          break label595;
                                       }

                                       var55.close();
                                       return var54;
                                    }
                                 } else {
                                    label632: {
                                       label608: {
                                          boolean var0;
                                          try {
                                             if (!Installer.class.getName().equals(var57.getValue("Agent-Class")) || !Boolean.parseBoolean(var57.getValue("Can-Redefine-Classes")) || !Boolean.parseBoolean(var57.getValue("Can-Retransform-Classes"))) {
                                                break label608;
                                             }

                                             var0 = Boolean.parseBoolean(var57.getValue("Can-Set-Native-Method-Prefix"));
                                          } catch (Throwable var50) {
                                             var10000 = var50;
                                             var10001 = false;
                                             break label632;
                                          }

                                          if (var0) {
                                             var55.close();
                                             return var54;
                                          }
                                       }

                                       try {
                                          var54 = ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                                       } catch (Throwable var49) {
                                          var10000 = var49;
                                          var10001 = false;
                                          break label632;
                                       }

                                       var55.close();
                                       return var54;
                                    }
                                 }
                              }
                           }
                        }

                        Throwable var56 = var10000;
                        var55.close();
                        throw var56;
                     } else {
                        return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                     }
                  }
               }
            }
         }

         public File resolve() throws IOException {
            // $FF: Couldn't be decompiled
         }
      }

      public static class ForExistingAgent implements AgentProvider {
         private final File agent;

         protected ForExistingAgent(File var1) {
            this.agent = var1;
         }

         public File resolve() {
            return this.agent;
         }
      }
   }

   public interface AttachmentProvider {
      AttachmentProvider DEFAULT = new Compound(new AttachmentProvider[]{ByteBuddyAgent.AttachmentProvider.ForModularizedVm.INSTANCE, ByteBuddyAgent.AttachmentProvider.ForJ9Vm.INSTANCE, ByteBuddyAgent.AttachmentProvider.ForStandardToolsJarVm.JVM_ROOT, ByteBuddyAgent.AttachmentProvider.ForStandardToolsJarVm.JDK_ROOT, ByteBuddyAgent.AttachmentProvider.ForStandardToolsJarVm.MACINTOSH, ByteBuddyAgent.AttachmentProvider.ForUserDefinedToolsJar.INSTANCE, ByteBuddyAgent.AttachmentProvider.ForEmulatedAttachment.INSTANCE});

      Accessor attempt();

      public interface Accessor {
         String VIRTUAL_MACHINE_TYPE_NAME = "com.sun.tools.attach.VirtualMachine";
         String VIRTUAL_MACHINE_TYPE_NAME_J9 = "com.ibm.tools.attach.VirtualMachine";

         ExternalAttachment getExternalAttachment();

         Class<?> getVirtualMachineType();

         boolean isAvailable();

         boolean isExternalAttachmentRequired();

         public static class ExternalAttachment {
            private final List<File> classPath;
            private final String virtualMachineType;

            public ExternalAttachment(String var1, List<File> var2) {
               this.virtualMachineType = var1;
               this.classPath = var2;
            }

            public List<File> getClassPath() {
               return this.classPath;
            }

            public String getVirtualMachineType() {
               return this.virtualMachineType;
            }
         }

         public abstract static class Simple implements Accessor {
            protected final Class<?> virtualMachineType;

            protected Simple(Class<?> var1) {
               this.virtualMachineType = var1;
            }

            public static Accessor of(@MaybeNull ClassLoader var0, File... var1) {
               try {
                  WithExternalAttachment var3 = new WithExternalAttachment(Class.forName("com.sun.tools.attach.VirtualMachine", false, var0), Arrays.asList(var1));
                  return var3;
               } catch (ClassNotFoundException var2) {
                  return ByteBuddyAgent.AttachmentProvider.Accessor.Unavailable.INSTANCE;
               }
            }

            public static Accessor ofJ9() {
               try {
                  WithExternalAttachment var0 = new WithExternalAttachment(ClassLoader.getSystemClassLoader().loadClass("com.ibm.tools.attach.VirtualMachine"), Collections.emptyList());
                  return var0;
               } catch (ClassNotFoundException var1) {
                  return ByteBuddyAgent.AttachmentProvider.Accessor.Unavailable.INSTANCE;
               }
            }

            public Class<?> getVirtualMachineType() {
               return this.virtualMachineType;
            }

            public boolean isAvailable() {
               return true;
            }

            protected static class WithDirectAttachment extends Simple {
               public WithDirectAttachment(Class<?> var1) {
                  super(var1);
               }

               public ExternalAttachment getExternalAttachment() {
                  throw new IllegalStateException("Cannot apply external attachment");
               }

               public boolean isExternalAttachmentRequired() {
                  return false;
               }
            }

            protected static class WithExternalAttachment extends Simple {
               private final List<File> classPath;

               public WithExternalAttachment(Class<?> var1, List<File> var2) {
                  super(var1);
                  this.classPath = var2;
               }

               public ExternalAttachment getExternalAttachment() {
                  return new ExternalAttachment(this.virtualMachineType.getName(), this.classPath);
               }

               public boolean isExternalAttachmentRequired() {
                  return true;
               }
            }
         }

         public static enum Unavailable implements Accessor {
            private static final Unavailable[] $VALUES;
            INSTANCE;

            static {
               Unavailable var0 = new Unavailable("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Unavailable[]{var0};
            }

            public ExternalAttachment getExternalAttachment() {
               throw new IllegalStateException("Cannot read the virtual machine type for an unavailable accessor");
            }

            public Class<?> getVirtualMachineType() {
               throw new IllegalStateException("Cannot read the virtual machine type for an unavailable accessor");
            }

            public boolean isAvailable() {
               return false;
            }

            public boolean isExternalAttachmentRequired() {
               throw new IllegalStateException("Cannot read the virtual machine type for an unavailable accessor");
            }
         }
      }

      public static class Compound implements AttachmentProvider {
         private final List<AttachmentProvider> attachmentProviders;

         public Compound(List<? extends AttachmentProvider> var1) {
            this.attachmentProviders = new ArrayList();
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               AttachmentProvider var2 = (AttachmentProvider)var3.next();
               if (var2 instanceof Compound) {
                  this.attachmentProviders.addAll(((Compound)var2).attachmentProviders);
               } else {
                  this.attachmentProviders.add(var2);
               }
            }

         }

         public Compound(AttachmentProvider... var1) {
            this(Arrays.asList(var1));
         }

         public Accessor attempt() {
            Iterator var1 = this.attachmentProviders.iterator();

            Accessor var2;
            do {
               if (!var1.hasNext()) {
                  return ByteBuddyAgent.AttachmentProvider.Accessor.Unavailable.INSTANCE;
               }

               var2 = ((AttachmentProvider)var1.next()).attempt();
            } while(!var2.isAvailable());

            return var2;
         }
      }

      public static enum ForEmulatedAttachment implements AttachmentProvider {
         private static final ForEmulatedAttachment[] $VALUES;
         INSTANCE;

         static {
            ForEmulatedAttachment var0 = new ForEmulatedAttachment("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForEmulatedAttachment[]{var0};
         }

         public Accessor attempt() {
            try {
               Accessor.Simple.WithDirectAttachment var1 = new Accessor.Simple.WithDirectAttachment((Class)ByteBuddyAgent.doPrivileged(VirtualMachine.Resolver.INSTANCE));
               return var1;
            } finally {
               ;
            }
         }
      }

      public static enum ForJ9Vm implements AttachmentProvider {
         private static final ForJ9Vm[] $VALUES;
         INSTANCE;

         static {
            ForJ9Vm var0 = new ForJ9Vm("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForJ9Vm[]{var0};
         }

         public Accessor attempt() {
            return ByteBuddyAgent.AttachmentProvider.Accessor.Simple.ofJ9();
         }
      }

      public static enum ForModularizedVm implements AttachmentProvider {
         private static final ForModularizedVm[] $VALUES;
         INSTANCE;

         static {
            ForModularizedVm var0 = new ForModularizedVm("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForModularizedVm[]{var0};
         }

         public Accessor attempt() {
            return ByteBuddyAgent.AttachmentProvider.Accessor.Simple.of(ClassLoader.getSystemClassLoader());
         }
      }

      public static enum ForStandardToolsJarVm implements AttachmentProvider {
         private static final ForStandardToolsJarVm[] $VALUES;
         private static final String JAVA_HOME_PROPERTY = "java.home";
         JDK_ROOT,
         JVM_ROOT,
         MACINTOSH;

         private final String toolsJarPath;

         static {
            ForStandardToolsJarVm var0 = new ForStandardToolsJarVm("JVM_ROOT", 0, "../lib/tools.jar");
            JVM_ROOT = var0;
            ForStandardToolsJarVm var1 = new ForStandardToolsJarVm("JDK_ROOT", 1, "lib/tools.jar");
            JDK_ROOT = var1;
            ForStandardToolsJarVm var2 = new ForStandardToolsJarVm("MACINTOSH", 2, "../Classes/classes.jar");
            MACINTOSH = var2;
            $VALUES = new ForStandardToolsJarVm[]{var0, var1, var2};
         }

         private ForStandardToolsJarVm(String var3) {
            this.toolsJarPath = var3;
         }

         public Accessor attempt() {
            File var2 = new File(System.getProperty("java.home"), this.toolsJarPath);

            try {
               Object var6;
               if (var2.isFile() && var2.canRead()) {
                  URL var7 = var2.toURI().toURL();
                  ClassLoader var4 = ByteBuddyAgent.BOOTSTRAP_CLASS_LOADER;
                  URLClassLoader var3 = new URLClassLoader(new URL[]{var7}, var4);
                  var6 = ByteBuddyAgent.AttachmentProvider.Accessor.Simple.of(var3, var2);
               } else {
                  var6 = ByteBuddyAgent.AttachmentProvider.Accessor.Unavailable.INSTANCE;
               }

               return (Accessor)var6;
            } catch (MalformedURLException var5) {
               StringBuilder var1 = new StringBuilder();
               var1.append("Could not represent ");
               var1.append(var2);
               var1.append(" as URL");
               throw new IllegalStateException(var1.toString());
            }
         }
      }

      public static enum ForUserDefinedToolsJar implements AttachmentProvider {
         private static final ForUserDefinedToolsJar[] $VALUES;
         INSTANCE;

         public static final String PROPERTY = "net.bytebuddy.agent.toolsjar";

         static {
            ForUserDefinedToolsJar var0 = new ForUserDefinedToolsJar("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForUserDefinedToolsJar[]{var0};
         }

         public Accessor attempt() {
            String var1 = System.getProperty("net.bytebuddy.agent.toolsjar");
            if (var1 == null) {
               return ByteBuddyAgent.AttachmentProvider.Accessor.Unavailable.INSTANCE;
            } else {
               File var6 = new File(var1);

               try {
                  URL var4 = var6.toURI().toURL();
                  ClassLoader var7 = ByteBuddyAgent.BOOTSTRAP_CLASS_LOADER;
                  URLClassLoader var3 = new URLClassLoader(new URL[]{var4}, var7);
                  Accessor var8 = ByteBuddyAgent.AttachmentProvider.Accessor.Simple.of(var3, var6);
                  return var8;
               } catch (MalformedURLException var5) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Could not represent ");
                  var2.append(var6);
                  var2.append(" as URL");
                  throw new IllegalStateException(var2.toString());
               }
            }
         }
      }
   }

   protected interface AttachmentTypeEvaluator {
      boolean requiresExternalAttachment(String var1);

      public static enum Disabled implements AttachmentTypeEvaluator {
         private static final Disabled[] $VALUES;
         INSTANCE;

         static {
            Disabled var0 = new Disabled("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Disabled[]{var0};
         }

         public boolean requiresExternalAttachment(String var1) {
            return false;
         }
      }

      public static class ForJava9CapableVm implements AttachmentTypeEvaluator {
         private final Method current;
         private final Method pid;

         protected ForJava9CapableVm(Method var1, Method var2) {
            this.current = var1;
            this.pid = var2;
         }

         public boolean requiresExternalAttachment(String var1) {
            try {
               boolean var2 = this.pid.invoke(this.current.invoke((Object)null)).toString().equals(var1);
               return var2;
            } catch (IllegalAccessException var3) {
               throw new IllegalStateException("Cannot access Java 9 process API", var3);
            } catch (InvocationTargetException var4) {
               throw new IllegalStateException("Error when accessing Java 9 process API", var4.getTargetException());
            }
         }
      }

      public static enum InstallationAction implements PrivilegedAction<AttachmentTypeEvaluator> {
         private static final InstallationAction[] $VALUES;
         INSTANCE;

         private static final String JDK_ALLOW_SELF_ATTACH = "jdk.attach.allowAttachSelf";

         static {
            InstallationAction var0 = new InstallationAction("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new InstallationAction[]{var0};
         }

         public AttachmentTypeEvaluator run() {
            try {
               if (Boolean.getBoolean("jdk.attach.allowAttachSelf")) {
                  return ByteBuddyAgent.AttachmentTypeEvaluator.Disabled.INSTANCE;
               } else {
                  ForJava9CapableVm var1 = new ForJava9CapableVm(Class.forName("java.lang.ProcessHandle").getMethod("current"), Class.forName("java.lang.ProcessHandle").getMethod("pid"));
                  return var1;
               }
            } catch (Exception var2) {
               return ByteBuddyAgent.AttachmentTypeEvaluator.Disabled.INSTANCE;
            }
         }
      }
   }

   public interface ProcessProvider {
      String resolve();

      public static enum ForCurrentVm implements ProcessProvider {
         private static final ForCurrentVm[] $VALUES;
         INSTANCE;

         private final ProcessProvider dispatcher = ByteBuddyAgent.ProcessProvider.ForCurrentVm.ForJava9CapableVm.make();

         static {
            ForCurrentVm var0 = new ForCurrentVm("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForCurrentVm[]{var0};
         }

         public String resolve() {
            return this.dispatcher.resolve();
         }

         protected static class ForJava9CapableVm implements ProcessProvider {
            private final Method current;
            private final Method pid;

            protected ForJava9CapableVm(Method var1, Method var2) {
               this.current = var1;
               this.pid = var2;
            }

            public static ProcessProvider make() {
               try {
                  ForJava9CapableVm var0 = new ForJava9CapableVm(Class.forName("java.lang.ProcessHandle").getMethod("current"), Class.forName("java.lang.ProcessHandle").getMethod("pid"));
                  return var0;
               } catch (Exception var1) {
                  return ByteBuddyAgent.ProcessProvider.ForCurrentVm.ForLegacyVm.INSTANCE;
               }
            }

            public String resolve() {
               try {
                  String var1 = this.pid.invoke(this.current.invoke((Object)null)).toString();
                  return var1;
               } catch (IllegalAccessException var2) {
                  throw new IllegalStateException("Cannot access Java 9 process API", var2);
               } catch (InvocationTargetException var3) {
                  throw new IllegalStateException("Error when accessing Java 9 process API", var3.getTargetException());
               }
            }
         }

         protected static enum ForLegacyVm implements ProcessProvider {
            private static final ForLegacyVm[] $VALUES;
            INSTANCE;

            static {
               ForLegacyVm var0 = new ForLegacyVm("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForLegacyVm[]{var0};
            }

            public String resolve() {
               String var4;
               try {
                  Method var2 = Class.forName("java.lang.management.ManagementFactory").getMethod("getRuntimeMXBean");
                  var4 = (String)var2.getReturnType().getMethod("getName").invoke(var2.invoke((Object)null));
               } catch (Exception var3) {
                  throw new IllegalStateException("Failed to access VM name via management factory", var3);
               }

               int var1 = var4.indexOf(64);
               if (var1 != -1) {
                  return var4.substring(0, var1);
               } else {
                  throw new IllegalStateException("Cannot extract process id from runtime management bean");
               }
            }
         }
      }
   }
}
