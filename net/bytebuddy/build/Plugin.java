package net.bytebuddy.build;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionService;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.TypeResolutionStrategy;
import net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.FileSystem;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface Plugin extends ElementMatcher<TypeDescription>, Closeable {
   DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3);

   public interface Engine {
      String CLASS_FILE_EXTENSION = ".class";
      String MODULE_INFO = "module-info.class";
      String PACKAGE_INFO = "package-info.class";
      String PLUGIN_FILE = "META-INF/net.bytebuddy/build.plugins";

      Summary apply(File var1, File var2, List<? extends Factory> var3) throws IOException;

      Summary apply(File var1, File var2, Factory... var3) throws IOException;

      Summary apply(Source var1, Target var2, List<? extends Factory> var3) throws IOException;

      Summary apply(Source var1, Target var2, Factory... var3) throws IOException;

      Engine ignore(ElementMatcher<? super TypeDescription> var1);

      Engine with(ByteBuddy var1);

      Engine with(Dispatcher.Factory var1);

      Engine with(Listener var1);

      Engine with(PoolStrategy var1);

      Engine with(TypeStrategy var1);

      Engine with(ClassFileLocator var1);

      Engine withErrorHandlers(List<? extends ErrorHandler> var1);

      Engine withErrorHandlers(ErrorHandler... var1);

      Engine withParallelTransformation(int var1);

      Engine withoutErrorHandlers();

      public abstract static class AbstractBase implements Engine {
         public Summary apply(File var1, File var2, List<? extends Factory> var3) throws IOException {
            Object var4;
            if (var1.isDirectory()) {
               var4 = new Source.ForFolder(var1);
            } else {
               var4 = new Source.ForJarFile(var1);
            }

            Object var5;
            if (var2.isDirectory()) {
               var5 = new Target.ForFolder(var2);
            } else {
               var5 = new Target.ForJarFile(var2);
            }

            return this.apply((Source)var4, (Target)var5, (List)var3);
         }

         public Summary apply(File var1, File var2, Factory... var3) throws IOException {
            return this.apply(var1, var2, Arrays.asList(var3));
         }

         public Summary apply(Source var1, Target var2, Factory... var3) throws IOException {
            return this.apply((Source)var1, (Target)var2, (List)Arrays.asList(var3));
         }

         public Engine withErrorHandlers(ErrorHandler... var1) {
            return this.withErrorHandlers(Arrays.asList(var1));
         }

         public Engine withParallelTransformation(int var1) {
            if (var1 >= 1) {
               return this.with(new Dispatcher.ForParallelTransformation.WithThrowawayExecutorService.Factory(var1));
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Number of threads must be positive: ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Default extends AbstractBase {
         private final ByteBuddy byteBuddy;
         private final ClassFileLocator classFileLocator;
         private final Dispatcher.Factory dispatcherFactory;
         private final ErrorHandler errorHandler;
         private final ElementMatcher.Junction<? super TypeDescription> ignoredTypeMatcher;
         private final Listener listener;
         private final PoolStrategy poolStrategy;
         private final TypeStrategy typeStrategy;

         public Default() {
            this(new ByteBuddy());
         }

         public Default(ByteBuddy var1) {
            this(var1, Plugin.Engine.TypeStrategy.Default.REBASE);
         }

         protected Default(ByteBuddy var1, TypeStrategy var2) {
            this(var1, var2, Plugin.Engine.PoolStrategy.Default.FAST, ClassFileLocator.NoOp.INSTANCE, Plugin.Engine.Listener.NoOp.INSTANCE, new ErrorHandler.Compound(new ErrorHandler[]{Plugin.Engine.ErrorHandler.Failing.FAIL_FAST, Plugin.Engine.ErrorHandler.Enforcing.ALL_TYPES_RESOLVED, Plugin.Engine.ErrorHandler.Enforcing.NO_LIVE_INITIALIZERS}), Plugin.Engine.Dispatcher.ForSerialTransformation.Factory.INSTANCE, ElementMatchers.none());
         }

         protected Default(ByteBuddy var1, TypeStrategy var2, PoolStrategy var3, ClassFileLocator var4, Listener var5, ErrorHandler var6, Dispatcher.Factory var7, ElementMatcher.Junction<? super TypeDescription> var8) {
            this.byteBuddy = var1;
            this.typeStrategy = var2;
            this.poolStrategy = var3;
            this.classFileLocator = var4;
            this.listener = var5;
            this.errorHandler = var6;
            this.dispatcherFactory = var7;
            this.ignoredTypeMatcher = var8;
         }

         public static void main(String... var0) throws ClassNotFoundException, IOException {
            if (var0.length < 2) {
               throw new IllegalArgumentException("Expected arguments: <source> <target> [<plugin>, ...]");
            } else {
               ArrayList var1 = new ArrayList(var0.length - 2);
               Iterator var2 = Arrays.asList(var0).subList(2, var0.length).iterator();

               while(var2.hasNext()) {
                  var1.add(new Factory.UsingReflection(Class.forName((String)var2.next())));
               }

               (new Default()).apply(new File(var0[0]), new File(var0[1]), var1);
            }
         }

         public static Engine of(EntryPoint var0, ClassFileVersion var1, MethodNameTransformer var2) {
            return new Default(var0.byteBuddy(var1), new TypeStrategy.ForEntryPoint(var0, var2));
         }

         public static Set<String> scan(ClassLoader var0) throws IOException {
            HashSet var1 = new HashSet();

            BufferedReader var10;
            for(Enumeration var2 = var0.getResources("META-INF/net.bytebuddy/build.plugins"); var2.hasMoreElements(); var10.close()) {
               var10 = new BufferedReader(new InputStreamReader(((URL)var2.nextElement()).openStream(), "UTF-8"));

               while(true) {
                  Throwable var10000;
                  label108: {
                     boolean var10001;
                     String var3;
                     try {
                        var3 = var10.readLine();
                     } catch (Throwable var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label108;
                     }

                     if (var3 == null) {
                        break;
                     }

                     label95:
                     try {
                        var1.add(var3);
                        continue;
                     } catch (Throwable var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label95;
                     }
                  }

                  Throwable var11 = var10000;
                  var10.close();
                  throw var11;
               }
            }

            return var1;
         }

         public Summary apply(Source var1, Target var2, List<? extends Factory> var3) throws IOException {
            Listener.Compound var14 = new Listener.Compound(new Listener[]{this.listener, new Listener.ForErrorHandler(this.errorHandler)});
            ArrayList var16 = new ArrayList();
            LinkedHashMap var10 = new LinkedHashMap();
            ArrayList var9 = new ArrayList();
            ArrayList var5 = new ArrayList(var3.size());
            ArrayList var6 = new ArrayList();
            ArrayList var11 = new ArrayList();
            Object var13 = null;

            Throwable var1743;
            Throwable var1746;
            Throwable var1752;
            label15341: {
               ArrayList var1744;
               label15345: {
                  boolean var4;
                  Source.Origin var15;
                  Throwable var10000;
                  boolean var10001;
                  label15339: {
                     label15338: {
                        label15337: {
                           Iterator var7;
                           try {
                              var7 = var3.iterator();
                           } catch (Throwable var1741) {
                              var10000 = var1741;
                              var10001 = false;
                              break label15337;
                           }

                           while(true) {
                              try {
                                 var4 = var7.hasNext();
                              } catch (Throwable var1740) {
                                 var10000 = var1740;
                                 var10001 = false;
                                 break;
                              }

                              if (!var4) {
                                 try {
                                    var15 = var1.read();
                                    break label15339;
                                 } catch (Throwable var1738) {
                                    var10000 = var1738;
                                    var10001 = false;
                                    break;
                                 }
                              }

                              Plugin var1750;
                              try {
                                 var1750 = ((Factory)var7.next()).make();
                                 var5.add(var1750);
                                 if (var1750 instanceof WithPreprocessor) {
                                    var11.add((WithPreprocessor)var1750);
                                 }
                              } catch (Throwable var1742) {
                                 var10000 = var1742;
                                 var10001 = false;
                                 break label15338;
                              }

                              try {
                                 if (var1750 instanceof WithInitialization) {
                                    var6.add((WithInitialization)var1750);
                                 }
                              } catch (Throwable var1739) {
                                 var10000 = var1739;
                                 var10001 = false;
                                 break label15338;
                              }
                           }
                        }

                        var1746 = var10000;
                        var1744 = var5;
                        break label15345;
                     }

                     var1743 = var10000;
                     break label15341;
                  }

                  label15347: {
                     ArrayList var1748;
                     label15348: {
                        ClassFileLocator.Compound var12;
                        TypePool var17;
                        Target.Sink var1749;
                        try {
                           var12 = new ClassFileLocator.Compound(new ClassFileLocator[]{var15.getClassFileLocator(), this.classFileLocator});
                           var17 = this.poolStrategy.typePool(var12);
                           Manifest var1745 = var15.getManifest();
                           var14.onManifest(var1745);
                           var1749 = var2.write(var1745);
                        } catch (Throwable var1737) {
                           var1748 = var5;
                           var1752 = var1737;
                           break label15348;
                        }

                        label15349: {
                           Target.Sink var1757;
                           label15350: {
                              Dispatcher var1753;
                              label15310: {
                                 label15309: {
                                    Iterator var1747;
                                    try {
                                       var1747 = var6.iterator();
                                    } catch (Throwable var1735) {
                                       var10000 = var1735;
                                       var10001 = false;
                                       break label15309;
                                    }

                                    while(true) {
                                       try {
                                          if (var1747.hasNext()) {
                                             var1749.store(((WithInitialization)var1747.next()).initialize(var12));
                                             continue;
                                          }
                                       } catch (Throwable var1736) {
                                          var10000 = var1736;
                                          var10001 = false;
                                          break;
                                       }

                                       try {
                                          var1753 = this.dispatcherFactory.make(var1749, var16, var10, var9);
                                          break label15310;
                                       } catch (Throwable var1734) {
                                          var10000 = var1734;
                                          var10001 = false;
                                          break;
                                       }
                                    }
                                 }

                                 var1743 = var10000;
                                 var6 = var5;
                                 var1757 = var1749;
                                 var1746 = var1743;
                                 break label15350;
                              }

                              Dispatcher var8 = var1753;
                              var1757 = var1749;
                              var6 = var5;

                              label15351: {
                                 Target.Sink var1751;
                                 Dispatcher var1755;
                                 label15290: {
                                    label15289: {
                                       label15352: {
                                          Iterator var18;
                                          try {
                                             var18 = var15.iterator();
                                          } catch (Throwable var1733) {
                                             var10000 = var1733;
                                             var10001 = false;
                                             break label15352;
                                          }

                                          var1744 = var5;
                                          var5 = var11;
                                          ClassFileLocator.Compound var1760 = var12;

                                          label15284:
                                          while(true) {
                                             var8 = var1753;
                                             var1757 = var1749;
                                             var6 = var1744;

                                             label15354: {
                                                try {
                                                   if (!var18.hasNext()) {
                                                      break label15354;
                                                   }
                                                } catch (Throwable var1732) {
                                                   var10000 = var1732;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var8 = var1753;
                                                var1757 = var1749;
                                                var6 = var1744;

                                                Source.Element var19;
                                                try {
                                                   var19 = (Source.Element)var18.next();
                                                } catch (Throwable var1726) {
                                                   var10000 = var1726;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var8 = var1753;
                                                var1757 = var1749;
                                                var6 = var1744;

                                                label15274: {
                                                   try {
                                                      if (!Thread.interrupted()) {
                                                         break label15274;
                                                      }
                                                   } catch (Throwable var1731) {
                                                      var10000 = var1731;
                                                      var10001 = false;
                                                      break;
                                                   }

                                                   try {
                                                      Thread.currentThread().interrupt();
                                                      IllegalStateException var1754 = new IllegalStateException("Thread interrupted during plugin engine application");
                                                      throw var1754;
                                                   } catch (Throwable var1709) {
                                                      var10000 = var1709;
                                                      var10001 = false;
                                                      break label15289;
                                                   }
                                                }

                                                var8 = var1753;
                                                var1757 = var1749;
                                                var6 = var1744;

                                                String var1762;
                                                try {
                                                   var1762 = var19.getName();
                                                } catch (Throwable var1725) {
                                                   var10000 = var1725;
                                                   var10001 = false;
                                                   break;
                                                }

                                                while(true) {
                                                   var8 = var1753;
                                                   var1757 = var1749;
                                                   var6 = var1744;

                                                   try {
                                                      if (!var1762.startsWith("/")) {
                                                         break;
                                                      }
                                                   } catch (Throwable var1730) {
                                                      var10000 = var1730;
                                                      var10001 = false;
                                                      break label15284;
                                                   }

                                                   var8 = var1753;
                                                   var1757 = var1749;
                                                   var6 = var1744;

                                                   try {
                                                      var1762 = var1762.substring(1);
                                                   } catch (Throwable var1724) {
                                                      var10000 = var1724;
                                                      var10001 = false;
                                                      break label15284;
                                                   }
                                                }

                                                var8 = var1753;
                                                var1757 = var1749;
                                                var6 = var1744;

                                                label15259: {
                                                   label15356: {
                                                      try {
                                                         if (!var1762.endsWith(".class")) {
                                                            break label15356;
                                                         }
                                                      } catch (Throwable var1729) {
                                                         var10000 = var1729;
                                                         var10001 = false;
                                                         break;
                                                      }

                                                      var8 = var1753;
                                                      var1757 = var1749;
                                                      var6 = var1744;

                                                      try {
                                                         if (var1762.endsWith("package-info.class")) {
                                                            break label15356;
                                                         }
                                                      } catch (Throwable var1728) {
                                                         var10000 = var1728;
                                                         var10001 = false;
                                                         break;
                                                      }

                                                      var8 = var1753;
                                                      var1757 = var1749;
                                                      var6 = var1744;

                                                      try {
                                                         if (!var1762.equals("module-info.class")) {
                                                            break label15259;
                                                         }
                                                      } catch (Throwable var1727) {
                                                         var10000 = var1727;
                                                         var10001 = false;
                                                         break;
                                                      }
                                                   }

                                                   try {
                                                      if (!var1762.equals("META-INF/MANIFEST.MF")) {
                                                         var14.onResource(var1762);
                                                         var1749.retain(var19);
                                                      }
                                                      continue;
                                                   } catch (Throwable var1720) {
                                                      var10000 = var1720;
                                                      var10001 = false;
                                                      break label15289;
                                                   }
                                                }

                                                var8 = var1753;
                                                var1757 = var1749;
                                                var6 = var1744;

                                                Preprocessor var20;
                                                try {
                                                   var20 = new Preprocessor;
                                                } catch (Throwable var1723) {
                                                   var10000 = var1723;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var8 = var1753;
                                                var1757 = var1749;
                                                var6 = var1744;

                                                try {
                                                   var1762 = var1762.substring(0, var1762.length() - 6).replace('/', '.');
                                                } catch (Throwable var1722) {
                                                   var10000 = var1722;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var6 = var1744;

                                                try {
                                                   var20.<init>(this, var19, var1762, var1760, var17, var14, var1744, var5, null);
                                                   var4 = var5.isEmpty();
                                                } catch (Throwable var1719) {
                                                   var1755 = var1753;
                                                   var1752 = var1719;
                                                   var1751 = var1749;
                                                   var1748 = var6;
                                                   break label15290;
                                                }

                                                try {
                                                   var1753.accept(var20, var4);
                                                   continue;
                                                } catch (Throwable var1721) {
                                                   var10000 = var1721;
                                                   var10001 = false;
                                                   break label15289;
                                                }
                                             }

                                             Target.Sink var1761 = var1749;
                                             var5 = var1744;

                                             try {
                                                var1753.complete();
                                             } catch (Throwable var1718) {
                                                var10000 = var1718;
                                                var10001 = false;
                                                break label15289;
                                             }

                                             var1757 = var1749;
                                             var6 = var1744;

                                             try {
                                                var1753.close();
                                             } catch (Throwable var1717) {
                                                var10000 = var1717;
                                                var10001 = false;
                                                break label15351;
                                             }

                                             var1757 = var1749;
                                             var6 = var1744;

                                             label15357: {
                                                try {
                                                   if (var10.isEmpty()) {
                                                      break label15357;
                                                   }
                                                } catch (Throwable var1715) {
                                                   var10000 = var1715;
                                                   var10001 = false;
                                                   break label15351;
                                                }

                                                var1757 = var1749;
                                                var6 = var1744;

                                                try {
                                                   var14.onError(var10);
                                                } catch (Throwable var1714) {
                                                   var10000 = var1714;
                                                   var10001 = false;
                                                   break label15351;
                                                }
                                             }

                                             var1744 = var1744;

                                             try {
                                                var1761.close();
                                             } catch (Throwable var1712) {
                                                var10000 = var1712;
                                                var10001 = false;
                                                break label15349;
                                             }

                                             var1744 = var5;

                                             try {
                                                var15.close();
                                             } catch (Throwable var1710) {
                                                var10000 = var1710;
                                                var10001 = false;
                                                break label15347;
                                             }

                                             Iterator var1756 = var5.iterator();
                                             var1743 = null;

                                             while(var1756.hasNext()) {
                                                Plugin var1759 = (Plugin)var1756.next();

                                                try {
                                                   var1759.close();
                                                } catch (Throwable var1705) {
                                                   var1746 = var1705;

                                                   try {
                                                      var14.onError(var1759, var1746);
                                                      continue;
                                                   } catch (Throwable var1704) {
                                                      if (var1743 == null) {
                                                         var1743 = var1704;
                                                      }
                                                      continue;
                                                   }
                                                }
                                             }

                                             if (var1743 == null) {
                                                return new Summary(var16, var10, var9);
                                             }

                                             if (!(var1743 instanceof IOException)) {
                                                if (var1743 instanceof RuntimeException) {
                                                   throw (RuntimeException)var1743;
                                                }

                                                throw new IllegalStateException(var1743);
                                             }

                                             throw (IOException)var1743;
                                          }
                                       }

                                       var1752 = var10000;
                                       var1755 = var8;
                                       var1751 = var1757;
                                       var1748 = var6;
                                       break label15290;
                                    }

                                    var6 = var1744;
                                    var1751 = var1749;
                                    var1755 = var1753;
                                    var1752 = var10000;
                                    var1748 = var6;
                                 }

                                 var1757 = var1751;
                                 var6 = var1748;

                                 try {
                                    var1755.close();
                                 } catch (Throwable var1716) {
                                    var10000 = var1716;
                                    var10001 = false;
                                    break label15351;
                                 }

                                 var1757 = var1751;
                                 var6 = var1748;

                                 label15178:
                                 try {
                                    throw var1752;
                                 } catch (Throwable var1708) {
                                    var10000 = var1708;
                                    var10001 = false;
                                    break label15178;
                                 }
                              }

                              var1746 = var10000;
                           }

                           var1744 = var6;

                           try {
                              var1757.close();
                           } catch (Throwable var1713) {
                              var10000 = var1713;
                              var10001 = false;
                              break label15349;
                           }

                           var1744 = var6;

                           label15175:
                           try {
                              throw var1746;
                           } catch (Throwable var1707) {
                              var10000 = var1707;
                              var10001 = false;
                              break label15175;
                           }
                        }

                        var1752 = var10000;
                        var1748 = var1744;
                     }

                     var1744 = var1748;

                     try {
                        var15.close();
                     } catch (Throwable var1711) {
                        var10000 = var1711;
                        var10001 = false;
                        break label15347;
                     }

                     var1744 = var1748;

                     label15172:
                     try {
                        throw var1752;
                     } catch (Throwable var1706) {
                        var10000 = var1706;
                        var10001 = false;
                        break label15172;
                     }
                  }

                  var1746 = var10000;
               }

               var5 = var1744;
               var1743 = var1746;
            }

            Iterator var1758 = var5.iterator();
            var1746 = (Throwable)var13;

            while(var1758.hasNext()) {
               Plugin var1763 = (Plugin)var1758.next();

               try {
                  var1763.close();
               } catch (Throwable var1703) {
                  var1752 = var1703;

                  try {
                     var14.onError(var1763, var1752);
                     continue;
                  } catch (Throwable var1702) {
                     if (var1746 == null) {
                        var1746 = var1702;
                     }
                     continue;
                  }
               }
            }

            throw var1743;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               ByteBuddy var2 = this.byteBuddy;
               Default var3 = (Default)var1;
               if (!var2.equals(var3.byteBuddy)) {
                  return false;
               } else if (!this.typeStrategy.equals(var3.typeStrategy)) {
                  return false;
               } else if (!this.poolStrategy.equals(var3.poolStrategy)) {
                  return false;
               } else if (!this.classFileLocator.equals(var3.classFileLocator)) {
                  return false;
               } else if (!this.listener.equals(var3.listener)) {
                  return false;
               } else if (!this.errorHandler.equals(var3.errorHandler)) {
                  return false;
               } else if (!this.dispatcherFactory.equals(var3.dispatcherFactory)) {
                  return false;
               } else {
                  return this.ignoredTypeMatcher.equals(var3.ignoredTypeMatcher);
               }
            }
         }

         public int hashCode() {
            return (((((((this.getClass().hashCode() * 31 + this.byteBuddy.hashCode()) * 31 + this.typeStrategy.hashCode()) * 31 + this.poolStrategy.hashCode()) * 31 + this.classFileLocator.hashCode()) * 31 + this.listener.hashCode()) * 31 + this.errorHandler.hashCode()) * 31 + this.dispatcherFactory.hashCode()) * 31 + this.ignoredTypeMatcher.hashCode();
         }

         public Engine ignore(ElementMatcher<? super TypeDescription> var1) {
            return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher.or(var1));
         }

         public Engine with(ByteBuddy var1) {
            return new Default(var1, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
         }

         public Engine with(Dispatcher.Factory var1) {
            return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.listener, this.errorHandler, var1, this.ignoredTypeMatcher);
         }

         public Engine with(Listener var1) {
            return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, new Listener.Compound(new Listener[]{this.listener, var1}), this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
         }

         public Engine with(PoolStrategy var1) {
            return new Default(this.byteBuddy, this.typeStrategy, var1, this.classFileLocator, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
         }

         public Engine with(TypeStrategy var1) {
            return new Default(this.byteBuddy, var1, this.poolStrategy, this.classFileLocator, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
         }

         public Engine with(ClassFileLocator var1) {
            return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, new ClassFileLocator.Compound(new ClassFileLocator[]{this.classFileLocator, var1}), this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
         }

         public Engine withErrorHandlers(List<? extends ErrorHandler> var1) {
            return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.listener, new ErrorHandler.Compound(var1), this.dispatcherFactory, this.ignoredTypeMatcher);
         }

         public Engine withoutErrorHandlers() {
            return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.listener, Plugin.Engine.Listener.NoOp.INSTANCE, this.dispatcherFactory, this.ignoredTypeMatcher);
         }

         private class Preprocessor implements Callable<Callable<? extends Dispatcher.Materializable>> {
            private final ClassFileLocator classFileLocator;
            private final Source.Element element;
            private final Listener listener;
            private final List<Plugin> plugins;
            private final List<WithPreprocessor> preprocessors;
            final Default this$0;
            private final String typeName;
            private final TypePool typePool;

            private Preprocessor(Default var1, Source.Element var2, String var3, ClassFileLocator var4, TypePool var5, Listener var6, List var7, List var8) {
               this.this$0 = var1;
               this.element = var2;
               this.typeName = var3;
               this.classFileLocator = var4;
               this.typePool = var5;
               this.listener = var6;
               this.plugins = var7;
               this.preprocessors = var8;
            }

            // $FF: synthetic method
            Preprocessor(Default var1, Source.Element var2, String var3, ClassFileLocator var4, TypePool var5, Listener var6, List var7, List var8, Object var9) {
               this(var1, var2, var3, var4, var5, var6, var7, var8);
            }

            public Callable<Dispatcher.Materializable> call() throws Exception {
               this.listener.onDiscovery(this.typeName);
               TypePool.Resolution var1 = this.typePool.describe(this.typeName);
               if (var1.isResolved()) {
                  TypeDescription var23 = var1.resolve();

                  Throwable var10000;
                  label269: {
                     boolean var10001;
                     Iterator var24;
                     label262: {
                        try {
                           if (!this.this$0.ignoredTypeMatcher.matches(var23)) {
                              var24 = this.preprocessors.iterator();
                              break label262;
                           }
                        } catch (Throwable var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label269;
                        }

                        try {
                           Ignored var2 = new Ignored(this, var23);
                           return var2;
                        } catch (Throwable var20) {
                           var10000 = var20;
                           var10001 = false;
                           break label269;
                        }
                     }

                     while(true) {
                        try {
                           if (!var24.hasNext()) {
                              break;
                           }

                           ((WithPreprocessor)var24.next()).onPreprocess(var23, this.classFileLocator);
                        } catch (Throwable var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label269;
                        }
                     }

                     label245:
                     try {
                        return new Resolved(this, var23);
                     } catch (Throwable var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label245;
                     }
                  }

                  Throwable var25 = var10000;
                  this.listener.onComplete(var23);
                  if (!(var25 instanceof Exception)) {
                     if (var25 instanceof Error) {
                        throw (Error)var25;
                     } else {
                        throw new IllegalStateException(var25);
                     }
                  } else {
                     throw (Exception)var25;
                  }
               } else {
                  return new Unresolved(this);
               }
            }

            private class Ignored implements Callable<Dispatcher.Materializable> {
               final Preprocessor this$1;
               private final TypeDescription typeDescription;

               private Ignored(Preprocessor var1, TypeDescription var2) {
                  this.this$1 = var1;
                  this.typeDescription = var2;
               }

               // $FF: synthetic method
               Ignored(Preprocessor var1, TypeDescription var2, Object var3) {
                  this(var1, var2);
               }

               public Dispatcher.Materializable call() {
                  try {
                     this.this$1.listener.onIgnored(this.typeDescription, this.this$1.plugins);
                  } finally {
                     this.this$1.listener.onComplete(this.typeDescription);
                  }

                  return new Dispatcher.Materializable.ForRetainedElement(this.this$1.element);
               }
            }

            private class Resolved implements Callable<Dispatcher.Materializable> {
               final Preprocessor this$1;
               private final TypeDescription typeDescription;

               private Resolved(Preprocessor var1, TypeDescription var2) {
                  this.this$1 = var1;
                  this.typeDescription = var2;
               }

               // $FF: synthetic method
               Resolved(Preprocessor var1, TypeDescription var2, Object var3) {
                  this(var1, var2);
               }

               public Dispatcher.Materializable call() {
                  ArrayList var3 = new ArrayList();
                  ArrayList var5 = new ArrayList();
                  ArrayList var4 = new ArrayList();

                  Throwable var10000;
                  Throwable var218;
                  label1960: {
                     DynamicType.Builder var1;
                     Iterator var6;
                     boolean var10001;
                     try {
                        var1 = this.this$1.this$0.typeStrategy.builder(this.this$1.this$0.byteBuddy, this.typeDescription, this.this$1.classFileLocator);
                        var6 = this.this$1.plugins.iterator();
                     } catch (Throwable var209) {
                        var10000 = var209;
                        var10001 = false;
                        break label1960;
                     }

                     while(true) {
                        Plugin var7;
                        try {
                           if (!var6.hasNext()) {
                              break;
                           }

                           var7 = (Plugin)var6.next();
                        } catch (Throwable var211) {
                           var10000 = var211;
                           var10001 = false;
                           break label1960;
                        }

                        DynamicType.Builder var2 = var1;

                        label1962: {
                           label1963: {
                              try {
                                 if (var7.matches(this.typeDescription)) {
                                    break label1963;
                                 }
                              } catch (Throwable var217) {
                                 var10000 = var217;
                                 var10001 = false;
                                 break label1962;
                              }

                              var2 = var1;

                              try {
                                 this.this$1.listener.onIgnored(this.typeDescription, var7);
                              } catch (Throwable var216) {
                                 var10000 = var216;
                                 var10001 = false;
                                 break label1962;
                              }

                              var2 = var1;

                              try {
                                 var5.add(var7);
                                 continue;
                              } catch (Throwable var215) {
                                 var10000 = var215;
                                 var10001 = false;
                                 break label1962;
                              }
                           }

                           var2 = var1;

                           try {
                              var1 = var7.apply(var1, this.typeDescription, this.this$1.classFileLocator);
                           } catch (Throwable var214) {
                              var10000 = var214;
                              var10001 = false;
                              break label1962;
                           }

                           var2 = var1;

                           try {
                              this.this$1.listener.onTransformation(this.typeDescription, var7);
                           } catch (Throwable var213) {
                              var10000 = var213;
                              var10001 = false;
                              break label1962;
                           }

                           var2 = var1;

                           label1929:
                           try {
                              var3.add(var7);
                              continue;
                           } catch (Throwable var212) {
                              var10000 = var212;
                              var10001 = false;
                              break label1929;
                           }
                        }

                        var218 = var10000;

                        try {
                           this.this$1.listener.onError(this.typeDescription, var7, var218);
                           var4.add(var218);
                        } catch (Throwable var208) {
                           var10000 = var208;
                           var10001 = false;
                           break label1960;
                        }

                        var1 = var2;
                     }

                     label1920: {
                        Dispatcher.Materializable.ForFailedElement var219;
                        try {
                           if (var4.isEmpty()) {
                              break label1920;
                           }

                           this.this$1.listener.onError(this.typeDescription, var4);
                           var219 = new Dispatcher.Materializable.ForFailedElement(this.this$1.element, this.typeDescription, var4);
                        } catch (Throwable var210) {
                           var10000 = var210;
                           var10001 = false;
                           break label1960;
                        }

                        this.this$1.listener.onComplete(this.typeDescription);
                        return var219;
                     }

                     label1964: {
                        DynamicType.Unloaded var220;
                        Iterator var224;
                        try {
                           if (var3.isEmpty()) {
                              break label1964;
                           }

                           var220 = var1.make(TypeResolutionStrategy.Disabled.INSTANCE, this.this$1.typePool);
                           this.this$1.listener.onTransformation(this.typeDescription, (List)var3);
                           var224 = var220.getLoadedTypeInitializers().entrySet().iterator();
                        } catch (Throwable var207) {
                           var10000 = var207;
                           var10001 = false;
                           break label1960;
                        }

                        while(true) {
                           try {
                              if (!var224.hasNext()) {
                                 break;
                              }

                              Map.Entry var222 = (Map.Entry)var224.next();
                              if (((LoadedTypeInitializer)var222.getValue()).isAlive()) {
                                 this.this$1.listener.onLiveInitializer(this.typeDescription, (TypeDescription)var222.getKey());
                              }
                           } catch (Throwable var206) {
                              var10000 = var206;
                              var10001 = false;
                              break label1960;
                           }
                        }

                        Dispatcher.Materializable.ForTransformedElement var221;
                        try {
                           var221 = new Dispatcher.Materializable.ForTransformedElement(var220);
                        } catch (Throwable var204) {
                           var10000 = var204;
                           var10001 = false;
                           break label1960;
                        }

                        this.this$1.listener.onComplete(this.typeDescription);
                        return var221;
                     }

                     Dispatcher.Materializable.ForRetainedElement var223;
                     try {
                        this.this$1.listener.onIgnored(this.typeDescription, (List)var5);
                        var223 = new Dispatcher.Materializable.ForRetainedElement(this.this$1.element);
                     } catch (Throwable var205) {
                        var10000 = var205;
                        var10001 = false;
                        break label1960;
                     }

                     this.this$1.listener.onComplete(this.typeDescription);
                     return var223;
                  }

                  var218 = var10000;
                  this.this$1.listener.onComplete(this.typeDescription);
                  throw var218;
               }
            }

            private class Unresolved implements Callable<Dispatcher.Materializable> {
               final Preprocessor this$1;

               private Unresolved(Preprocessor var1) {
                  this.this$1 = var1;
               }

               // $FF: synthetic method
               Unresolved(Preprocessor var1, Object var2) {
                  this(var1);
               }

               public Dispatcher.Materializable call() {
                  this.this$1.listener.onUnresolved(this.this$1.typeName);
                  return new Dispatcher.Materializable.ForUnresolvedElement(this.this$1.element, this.this$1.typeName);
               }
            }
         }
      }

      public interface Dispatcher extends Closeable {
         void accept(Callable<? extends Callable<? extends Materializable>> var1, boolean var2) throws IOException;

         void complete() throws IOException;

         public interface Factory {
            Dispatcher make(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4);
         }

         public static class ForParallelTransformation implements Dispatcher {
            private int deferred;
            private final Map<TypeDescription, List<Throwable>> failed;
            private final Set<Future<?>> futures;
            private final CompletionService<Materializable> materializers;
            private final CompletionService<Callable<Materializable>> preprocessings;
            private final Target.Sink sink;
            private final List<TypeDescription> transformed;
            private final List<String> unresolved;

            protected ForParallelTransformation(Executor var1, Target.Sink var2, List<TypeDescription> var3, Map<TypeDescription, List<Throwable>> var4, List<String> var5) {
               this.sink = var2;
               this.transformed = var3;
               this.failed = var4;
               this.unresolved = var5;
               this.preprocessings = new ExecutorCompletionService(var1);
               this.materializers = new ExecutorCompletionService(var1);
               this.futures = new HashSet();
            }

            public void accept(Callable<? extends Callable<? extends Materializable>> var1, boolean var2) {
               if (var2) {
                  this.futures.add(this.materializers.submit(new EagerWork(var1)));
               } else {
                  ++this.deferred;
                  this.futures.add(this.preprocessings.submit(var1));
               }

            }

            public void close() {
               Iterator var1 = this.futures.iterator();

               while(var1.hasNext()) {
                  ((Future)var1.next()).cancel(true);
               }

            }

            public void complete() throws IOException {
               InterruptedException var22;
               label87: {
                  ExecutionException var10000;
                  label84: {
                     ArrayList var2;
                     boolean var10001;
                     try {
                        var2 = new ArrayList(this.deferred);
                     } catch (InterruptedException var14) {
                        var22 = var14;
                        var10001 = false;
                        break label87;
                     } catch (ExecutionException var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label84;
                     }

                     label82:
                     while(true) {
                        int var1;
                        try {
                           var1 = this.deferred--;
                        } catch (InterruptedException var10) {
                           var22 = var10;
                           var10001 = false;
                           break label87;
                        } catch (ExecutionException var11) {
                           var10000 = var11;
                           var10001 = false;
                           break;
                        }

                        if (var1 <= 0) {
                           Iterator var20;
                           try {
                              var20 = var2.iterator();
                           } catch (InterruptedException var6) {
                              var22 = var6;
                              var10001 = false;
                              break label87;
                           } catch (ExecutionException var7) {
                              var10000 = var7;
                              var10001 = false;
                              break;
                           }

                           while(true) {
                              try {
                                 if (!var20.hasNext()) {
                                    break;
                                 }

                                 Callable var16 = (Callable)var20.next();
                                 this.futures.add(this.materializers.submit(var16));
                              } catch (InterruptedException var8) {
                                 var22 = var8;
                                 var10001 = false;
                                 break label87;
                              } catch (ExecutionException var9) {
                                 var10000 = var9;
                                 var10001 = false;
                                 break label82;
                              }
                           }

                           while(true) {
                              try {
                                 if (this.futures.isEmpty()) {
                                    return;
                                 }

                                 Future var21 = this.materializers.take();
                                 this.futures.remove(var21);
                                 ((Materializable)var21.get()).materialize(this.sink, this.transformed, this.failed, this.unresolved);
                              } catch (InterruptedException var4) {
                                 var22 = var4;
                                 var10001 = false;
                                 break label87;
                              } catch (ExecutionException var5) {
                                 var10000 = var5;
                                 var10001 = false;
                                 break label82;
                              }
                           }
                        }

                        try {
                           Future var3 = this.preprocessings.take();
                           this.futures.remove(var3);
                           var2.add(var3.get());
                        } catch (InterruptedException var12) {
                           var22 = var12;
                           var10001 = false;
                           break label87;
                        } catch (ExecutionException var13) {
                           var10000 = var13;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  ExecutionException var17 = var10000;
                  Throwable var18 = var17.getCause();
                  if (!(var18 instanceof IOException)) {
                     if (!(var18 instanceof RuntimeException)) {
                        if (var18 instanceof Error) {
                           throw (Error)var18;
                        }

                        throw new IllegalStateException(var18);
                     }

                     throw (RuntimeException)var18;
                  }

                  throw (IOException)var18;
               }

               InterruptedException var19 = var22;
               Thread.currentThread().interrupt();
               throw new IllegalStateException(var19);
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class EagerWork implements Callable<Materializable> {
               private final Callable<? extends Callable<? extends Materializable>> work;

               protected EagerWork(Callable<? extends Callable<? extends Materializable>> var1) {
                  this.work = var1;
               }

               public Materializable call() throws Exception {
                  return (Materializable)((Callable)this.work.call()).call();
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.work.equals(((EagerWork)var1).work);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.work.hashCode();
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory implements Factory {
               private final Executor executor;

               public Factory(Executor var1) {
                  this.executor = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.executor.equals(((Factory)var1).executor);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.executor.hashCode();
               }

               public Dispatcher make(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) {
                  return new ForParallelTransformation(this.executor, var1, var2, var3, var4);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithThrowawayExecutorService extends ForParallelTransformation {
               private final ExecutorService executorService;

               protected WithThrowawayExecutorService(ExecutorService var1, Target.Sink var2, List<TypeDescription> var3, Map<TypeDescription, List<Throwable>> var4, List<String> var5) {
                  super(var1, var2, var3, var4, var5);
                  this.executorService = var1;
               }

               public void close() {
                  try {
                     super.close();
                  } finally {
                     this.executorService.shutdown();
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
                     return this.executorService.equals(((WithThrowawayExecutorService)var1).executorService);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.executorService.hashCode();
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Factory implements Factory {
                  private final int threads;

                  public Factory(int var1) {
                     this.threads = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.threads == ((Factory)var1).threads;
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.threads;
                  }

                  public Dispatcher make(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) {
                     return new WithThrowawayExecutorService(Executors.newFixedThreadPool(this.threads), var1, var2, var3, var4);
                  }
               }
            }
         }

         public static class ForSerialTransformation implements Dispatcher {
            private final Map<TypeDescription, List<Throwable>> failed;
            private final List<Callable<? extends Materializable>> preprocessings;
            private final Target.Sink sink;
            private final List<TypeDescription> transformed;
            private final List<String> unresolved;

            protected ForSerialTransformation(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) {
               this.sink = var1;
               this.transformed = var2;
               this.failed = var3;
               this.unresolved = var4;
               this.preprocessings = new ArrayList();
            }

            public void accept(Callable<? extends Callable<? extends Materializable>> var1, boolean var2) throws IOException {
               Exception var10000;
               label39: {
                  boolean var10001;
                  try {
                     var1 = (Callable)var1.call();
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label39;
                  }

                  if (var2) {
                     try {
                        ((Materializable)var1.call()).materialize(this.sink, this.transformed, this.failed, this.unresolved);
                     } catch (Exception var5) {
                        var10000 = var5;
                        var10001 = false;
                        break label39;
                     }
                  } else {
                     try {
                        this.preprocessings.add(var1);
                     } catch (Exception var4) {
                        var10000 = var4;
                        var10001 = false;
                        break label39;
                     }
                  }

                  try {
                     return;
                  } catch (Exception var3) {
                     var10000 = var3;
                     var10001 = false;
                  }
               }

               Exception var7 = var10000;
               if (!(var7 instanceof IOException)) {
                  if (var7 instanceof RuntimeException) {
                     throw (RuntimeException)var7;
                  } else {
                     throw new IllegalStateException(var7);
                  }
               } else {
                  throw (IOException)var7;
               }
            }

            public void close() {
            }

            public void complete() throws IOException {
               Iterator var1 = this.preprocessings.iterator();

               while(var1.hasNext()) {
                  Callable var2 = (Callable)var1.next();
                  if (Thread.interrupted()) {
                     Thread.currentThread().interrupt();
                     throw new IllegalStateException("Interrupted during plugin engine completion");
                  }

                  try {
                     ((Materializable)var2.call()).materialize(this.sink, this.transformed, this.failed, this.unresolved);
                  } catch (Exception var3) {
                     if (!(var3 instanceof IOException)) {
                        if (var3 instanceof RuntimeException) {
                           throw (RuntimeException)var3;
                        }

                        throw new IllegalStateException(var3);
                     }

                     throw (IOException)var3;
                  }
               }

            }

            public static enum Factory implements Factory {
               private static final Factory[] $VALUES;
               INSTANCE;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
               }

               public Dispatcher make(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) {
                  return new ForSerialTransformation(var1, var2, var3, var4);
               }
            }
         }

         public interface Materializable {
            void materialize(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) throws IOException;

            public static class ForFailedElement implements Materializable {
               private final Source.Element element;
               private final List<Throwable> errored;
               private final TypeDescription typeDescription;

               protected ForFailedElement(Source.Element var1, TypeDescription var2, List<Throwable> var3) {
                  this.element = var1;
                  this.typeDescription = var2;
                  this.errored = var3;
               }

               public void materialize(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) throws IOException {
                  var1.retain(this.element);
                  var3.put(this.typeDescription, this.errored);
               }
            }

            public static class ForRetainedElement implements Materializable {
               private final Source.Element element;

               protected ForRetainedElement(Source.Element var1) {
                  this.element = var1;
               }

               public void materialize(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) throws IOException {
                  var1.retain(this.element);
               }
            }

            public static class ForTransformedElement implements Materializable {
               private final DynamicType dynamicType;

               protected ForTransformedElement(DynamicType var1) {
                  this.dynamicType = var1;
               }

               public void materialize(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) throws IOException {
                  var1.store(this.dynamicType.getAllTypes());
                  var2.add(this.dynamicType.getTypeDescription());
               }
            }

            public static class ForUnresolvedElement implements Materializable {
               private final Source.Element element;
               private final String typeName;

               protected ForUnresolvedElement(Source.Element var1, String var2) {
                  this.element = var1;
                  this.typeName = var2;
               }

               public void materialize(Target.Sink var1, List<TypeDescription> var2, Map<TypeDescription, List<Throwable>> var3, List<String> var4) throws IOException {
                  var1.retain(this.element);
                  var4.add(this.typeName);
               }
            }
         }
      }

      public interface ErrorHandler {
         void onError(Map<TypeDescription, List<Throwable>> var1);

         void onError(Plugin var1, Throwable var2);

         void onError(TypeDescription var1, List<Throwable> var2);

         void onError(TypeDescription var1, Plugin var2, Throwable var3);

         void onLiveInitializer(TypeDescription var1, TypeDescription var2);

         void onManifest(@MaybeNull Manifest var1);

         void onResource(String var1);

         void onUnresolved(String var1);

         public static class Compound implements ErrorHandler {
            private final List<ErrorHandler> errorHandlers;

            public Compound(List<? extends ErrorHandler> var1) {
               this.errorHandlers = new ArrayList();
               Iterator var3 = var1.iterator();

               while(var3.hasNext()) {
                  ErrorHandler var2 = (ErrorHandler)var3.next();
                  if (var2 instanceof Compound) {
                     this.errorHandlers.addAll(((Compound)var2).errorHandlers);
                  } else if (!(var2 instanceof Listener.NoOp)) {
                     this.errorHandlers.add(var2);
                  }
               }

            }

            public Compound(ErrorHandler... var1) {
               this(Arrays.asList(var1));
            }

            public void onError(Map<TypeDescription, List<Throwable>> var1) {
               Iterator var2 = this.errorHandlers.iterator();

               while(var2.hasNext()) {
                  ((ErrorHandler)var2.next()).onError(var1);
               }

            }

            public void onError(Plugin var1, Throwable var2) {
               Iterator var3 = this.errorHandlers.iterator();

               while(var3.hasNext()) {
                  ((ErrorHandler)var3.next()).onError(var1, var2);
               }

            }

            public void onError(TypeDescription var1, List<Throwable> var2) {
               Iterator var3 = this.errorHandlers.iterator();

               while(var3.hasNext()) {
                  ((ErrorHandler)var3.next()).onError(var1, var2);
               }

            }

            public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
               Iterator var4 = this.errorHandlers.iterator();

               while(var4.hasNext()) {
                  ((ErrorHandler)var4.next()).onError(var1, var2, var3);
               }

            }

            public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
               Iterator var3 = this.errorHandlers.iterator();

               while(var3.hasNext()) {
                  ((ErrorHandler)var3.next()).onLiveInitializer(var1, var2);
               }

            }

            public void onManifest(@MaybeNull Manifest var1) {
               Iterator var2 = this.errorHandlers.iterator();

               while(var2.hasNext()) {
                  ((ErrorHandler)var2.next()).onManifest(var1);
               }

            }

            public void onResource(String var1) {
               Iterator var2 = this.errorHandlers.iterator();

               while(var2.hasNext()) {
                  ((ErrorHandler)var2.next()).onResource(var1);
               }

            }

            public void onUnresolved(String var1) {
               Iterator var2 = this.errorHandlers.iterator();

               while(var2.hasNext()) {
                  ((ErrorHandler)var2.next()).onUnresolved(var1);
               }

            }
         }

         public static enum Enforcing implements ErrorHandler {
            private static final Enforcing[] $VALUES;
            ALL_TYPES_RESOLVED,
            CLASS_FILES_ONLY,
            MANIFEST_REQUIRED,
            NO_LIVE_INITIALIZERS;

            static {
               Enforcing var3 = new Enforcing("ALL_TYPES_RESOLVED", 0) {
                  public void onUnresolved(String var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Failed to resolve type description for ");
                     var2.append(var1);
                     throw new IllegalStateException(var2.toString());
                  }
               };
               ALL_TYPES_RESOLVED = var3;
               Enforcing var1 = new Enforcing("NO_LIVE_INITIALIZERS", 1) {
                  public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Failed to instrument ");
                     var3.append(var1);
                     var3.append(" due to live initializer for ");
                     var3.append(var2);
                     throw new IllegalStateException(var3.toString());
                  }
               };
               NO_LIVE_INITIALIZERS = var1;
               Enforcing var0 = new Enforcing("CLASS_FILES_ONLY", 2) {
                  public void onResource(String var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Discovered a resource when only class files were allowed: ");
                     var2.append(var1);
                     throw new IllegalStateException(var2.toString());
                  }
               };
               CLASS_FILES_ONLY = var0;
               Enforcing var2 = new Enforcing("MANIFEST_REQUIRED", 3) {
                  public void onManifest(@MaybeNull Manifest var1) {
                     if (var1 == null) {
                        throw new IllegalStateException("Required a manifest but no manifest was found");
                     }
                  }
               };
               MANIFEST_REQUIRED = var2;
               $VALUES = new Enforcing[]{var3, var1, var0, var2};
            }

            private Enforcing() {
            }

            // $FF: synthetic method
            Enforcing(Object var3) {
               this();
            }

            public void onError(Map<TypeDescription, List<Throwable>> var1) {
            }

            public void onError(Plugin var1, Throwable var2) {
            }

            public void onError(TypeDescription var1, List<Throwable> var2) {
            }

            public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
            }

            public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
            }

            public void onManifest(@MaybeNull Manifest var1) {
            }

            public void onResource(String var1) {
            }

            public void onUnresolved(String var1) {
            }
         }

         public static enum Failing implements ErrorHandler {
            private static final Failing[] $VALUES;
            FAIL_AFTER_TYPE,
            FAIL_FAST,
            FAIL_LAST;

            static {
               Failing var0 = new Failing("FAIL_FAST", 0) {
                  public void onError(Map<TypeDescription, List<Throwable>> var1) {
                     throw new UnsupportedOperationException("onError");
                  }

                  public void onError(TypeDescription var1, List<Throwable> var2) {
                     throw new UnsupportedOperationException("onError");
                  }

                  public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("Failed to transform ");
                     var4.append(var1);
                     var4.append(" using ");
                     var4.append(var2);
                     throw new IllegalStateException(var4.toString(), var3);
                  }
               };
               FAIL_FAST = var0;
               Failing var2 = new Failing("FAIL_AFTER_TYPE", 1) {
                  public void onError(Map<TypeDescription, List<Throwable>> var1) {
                     throw new UnsupportedOperationException("onError");
                  }

                  public void onError(TypeDescription var1, List<Throwable> var2) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Failed to transform ");
                     var3.append(var1);
                     var3.append(": ");
                     var3.append(var2);
                     throw new IllegalStateException(var3.toString());
                  }

                  public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
                  }
               };
               FAIL_AFTER_TYPE = var2;
               Failing var1 = new Failing("FAIL_LAST", 2) {
                  public void onError(Map<TypeDescription, List<Throwable>> var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Failed to transform at least one type: ");
                     var2.append(var1);
                     throw new IllegalStateException(var2.toString());
                  }

                  public void onError(TypeDescription var1, List<Throwable> var2) {
                  }

                  public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
                  }
               };
               FAIL_LAST = var1;
               $VALUES = new Failing[]{var0, var2, var1};
            }

            private Failing() {
            }

            // $FF: synthetic method
            Failing(Object var3) {
               this();
            }

            public void onError(Plugin var1, Throwable var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Failed to close plugin ");
               var3.append(var1);
               throw new IllegalStateException(var3.toString(), var2);
            }

            public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
            }

            public void onManifest(Manifest var1) {
            }

            public void onResource(String var1) {
            }

            public void onUnresolved(String var1) {
            }
         }
      }

      public interface Listener extends ErrorHandler {
         void onComplete(TypeDescription var1);

         void onDiscovery(String var1);

         void onIgnored(TypeDescription var1, List<Plugin> var2);

         void onIgnored(TypeDescription var1, Plugin var2);

         void onTransformation(TypeDescription var1, List<Plugin> var2);

         void onTransformation(TypeDescription var1, Plugin var2);

         public abstract static class Adapter implements Listener {
            public void onComplete(TypeDescription var1) {
            }

            public void onDiscovery(String var1) {
            }

            public void onError(Map<TypeDescription, List<Throwable>> var1) {
            }

            public void onError(Plugin var1, Throwable var2) {
            }

            public void onError(TypeDescription var1, List<Throwable> var2) {
            }

            public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
            }

            public void onIgnored(TypeDescription var1, List<Plugin> var2) {
            }

            public void onIgnored(TypeDescription var1, Plugin var2) {
            }

            public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
            }

            public void onManifest(@MaybeNull Manifest var1) {
            }

            public void onResource(String var1) {
            }

            public void onTransformation(TypeDescription var1, List<Plugin> var2) {
            }

            public void onTransformation(TypeDescription var1, Plugin var2) {
            }

            public void onUnresolved(String var1) {
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Compound implements Listener {
            private final List<Listener> listeners;

            public Compound(List<? extends Listener> var1) {
               this.listeners = new ArrayList();
               Iterator var2 = var1.iterator();

               while(var2.hasNext()) {
                  Listener var3 = (Listener)var2.next();
                  if (var3 instanceof Compound) {
                     this.listeners.addAll(((Compound)var3).listeners);
                  } else if (!(var3 instanceof NoOp)) {
                     this.listeners.add(var3);
                  }
               }

            }

            public Compound(Listener... var1) {
               this(Arrays.asList(var1));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.listeners.equals(((Compound)var1).listeners);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.listeners.hashCode();
            }

            public void onComplete(TypeDescription var1) {
               Iterator var2 = this.listeners.iterator();

               while(var2.hasNext()) {
                  ((Listener)var2.next()).onComplete(var1);
               }

            }

            public void onDiscovery(String var1) {
               Iterator var2 = this.listeners.iterator();

               while(var2.hasNext()) {
                  ((Listener)var2.next()).onDiscovery(var1);
               }

            }

            public void onError(Map<TypeDescription, List<Throwable>> var1) {
               Iterator var2 = this.listeners.iterator();

               while(var2.hasNext()) {
                  ((Listener)var2.next()).onError(var1);
               }

            }

            public void onError(Plugin var1, Throwable var2) {
               Iterator var3 = this.listeners.iterator();

               while(var3.hasNext()) {
                  ((Listener)var3.next()).onError(var1, var2);
               }

            }

            public void onError(TypeDescription var1, List<Throwable> var2) {
               Iterator var3 = this.listeners.iterator();

               while(var3.hasNext()) {
                  ((Listener)var3.next()).onError(var1, var2);
               }

            }

            public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
               Iterator var4 = this.listeners.iterator();

               while(var4.hasNext()) {
                  ((Listener)var4.next()).onError(var1, var2, var3);
               }

            }

            public void onIgnored(TypeDescription var1, List<Plugin> var2) {
               Iterator var3 = this.listeners.iterator();

               while(var3.hasNext()) {
                  ((Listener)var3.next()).onIgnored(var1, var2);
               }

            }

            public void onIgnored(TypeDescription var1, Plugin var2) {
               Iterator var3 = this.listeners.iterator();

               while(var3.hasNext()) {
                  ((Listener)var3.next()).onIgnored(var1, var2);
               }

            }

            public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
               Iterator var3 = this.listeners.iterator();

               while(var3.hasNext()) {
                  ((Listener)var3.next()).onLiveInitializer(var1, var2);
               }

            }

            public void onManifest(@MaybeNull Manifest var1) {
               Iterator var2 = this.listeners.iterator();

               while(var2.hasNext()) {
                  ((Listener)var2.next()).onManifest(var1);
               }

            }

            public void onResource(String var1) {
               Iterator var2 = this.listeners.iterator();

               while(var2.hasNext()) {
                  ((Listener)var2.next()).onResource(var1);
               }

            }

            public void onTransformation(TypeDescription var1, List<Plugin> var2) {
               Iterator var3 = this.listeners.iterator();

               while(var3.hasNext()) {
                  ((Listener)var3.next()).onTransformation(var1, var2);
               }

            }

            public void onTransformation(TypeDescription var1, Plugin var2) {
               Iterator var3 = this.listeners.iterator();

               while(var3.hasNext()) {
                  ((Listener)var3.next()).onTransformation(var1, var2);
               }

            }

            public void onUnresolved(String var1) {
               Iterator var2 = this.listeners.iterator();

               while(var2.hasNext()) {
                  ((Listener)var2.next()).onUnresolved(var1);
               }

            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForErrorHandler extends Adapter {
            private final ErrorHandler errorHandler;

            public ForErrorHandler(ErrorHandler var1) {
               this.errorHandler = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.errorHandler.equals(((ForErrorHandler)var1).errorHandler);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.errorHandler.hashCode();
            }

            public void onError(Map<TypeDescription, List<Throwable>> var1) {
               this.errorHandler.onError(var1);
            }

            public void onError(Plugin var1, Throwable var2) {
               this.errorHandler.onError(var1, var2);
            }

            public void onError(TypeDescription var1, List<Throwable> var2) {
               this.errorHandler.onError(var1, var2);
            }

            public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
               this.errorHandler.onError(var1, var2, var3);
            }

            public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
               this.errorHandler.onLiveInitializer(var1, var2);
            }

            public void onManifest(@MaybeNull Manifest var1) {
               this.errorHandler.onManifest(var1);
            }

            public void onResource(String var1) {
               this.errorHandler.onResource(var1);
            }

            public void onUnresolved(String var1) {
               this.errorHandler.onUnresolved(var1);
            }
         }

         public static enum NoOp implements Listener {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public void onComplete(TypeDescription var1) {
            }

            public void onDiscovery(String var1) {
            }

            public void onError(Map<TypeDescription, List<Throwable>> var1) {
            }

            public void onError(Plugin var1, Throwable var2) {
            }

            public void onError(TypeDescription var1, List<Throwable> var2) {
            }

            public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
            }

            public void onIgnored(TypeDescription var1, List<Plugin> var2) {
            }

            public void onIgnored(TypeDescription var1, Plugin var2) {
            }

            public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
            }

            public void onManifest(@MaybeNull Manifest var1) {
            }

            public void onResource(String var1) {
            }

            public void onTransformation(TypeDescription var1, List<Plugin> var2) {
            }

            public void onTransformation(TypeDescription var1, Plugin var2) {
            }

            public void onUnresolved(String var1) {
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class StreamWriting extends Adapter {
            protected static final String PREFIX = "[Byte Buddy]";
            private final PrintStream printStream;

            public StreamWriting(PrintStream var1) {
               this.printStream = var1;
            }

            public static StreamWriting toSystemError() {
               return new StreamWriting(System.err);
            }

            public static StreamWriting toSystemOut() {
               return new StreamWriting(System.out);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.printStream.equals(((StreamWriting)var1).printStream);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.printStream.hashCode();
            }

            public void onComplete(TypeDescription var1) {
               this.printStream.printf("[Byte Buddy] COMPLETE %s", var1);
            }

            public void onDiscovery(String var1) {
               this.printStream.printf("[Byte Buddy] DISCOVERY %s", var1);
            }

            public void onError(Plugin param1, Throwable param2) {
               // $FF: Couldn't be decompiled
            }

            public void onError(TypeDescription param1, Plugin param2, Throwable param3) {
               // $FF: Couldn't be decompiled
            }

            public void onIgnored(TypeDescription var1, Plugin var2) {
               this.printStream.printf("[Byte Buddy] IGNORE %s for %s", var1, var2);
            }

            public void onLiveInitializer(TypeDescription var1, TypeDescription var2) {
               this.printStream.printf("[Byte Buddy] LIVE %s on %s", var1, var2);
            }

            public void onManifest(@MaybeNull Manifest var1) {
               PrintStream var3 = this.printStream;
               boolean var2 = true;
               if (var1 == null) {
                  var2 = false;
               }

               var3.printf("[Byte Buddy] MANIFEST %b", var2);
            }

            public void onResource(String var1) {
               this.printStream.printf("[Byte Buddy] RESOURCE %s", var1);
            }

            public void onTransformation(TypeDescription var1, Plugin var2) {
               this.printStream.printf("[Byte Buddy] TRANSFORM %s for %s", var1, var2);
            }

            public void onUnresolved(String var1) {
               this.printStream.printf("[Byte Buddy] UNRESOLVED %s", var1);
            }

            public Listener withErrorsOnly() {
               return new WithErrorsOnly(this);
            }

            public Listener withTransformationsOnly() {
               return new WithTransformationsOnly(this);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class WithErrorsOnly extends Adapter {
            private final Listener delegate;

            public WithErrorsOnly(Listener var1) {
               this.delegate = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.delegate.equals(((WithErrorsOnly)var1).delegate);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.delegate.hashCode();
            }

            public void onError(Map<TypeDescription, List<Throwable>> var1) {
               this.delegate.onError(var1);
            }

            public void onError(Plugin var1, Throwable var2) {
               this.delegate.onError(var1, var2);
            }

            public void onError(TypeDescription var1, List<Throwable> var2) {
               this.delegate.onError(var1, var2);
            }

            public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
               this.delegate.onError(var1, var2, var3);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class WithTransformationsOnly extends Adapter {
            private final Listener delegate;

            public WithTransformationsOnly(Listener var1) {
               this.delegate = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.delegate.equals(((WithTransformationsOnly)var1).delegate);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.delegate.hashCode();
            }

            public void onError(Map<TypeDescription, List<Throwable>> var1) {
               this.delegate.onError(var1);
            }

            public void onError(Plugin var1, Throwable var2) {
               this.delegate.onError(var1, var2);
            }

            public void onError(TypeDescription var1, List<Throwable> var2) {
               this.delegate.onError(var1, var2);
            }

            public void onError(TypeDescription var1, Plugin var2, Throwable var3) {
               this.delegate.onError(var1, var2, var3);
            }

            public void onTransformation(TypeDescription var1, List<Plugin> var2) {
               this.delegate.onTransformation(var1, var2);
            }

            public void onTransformation(TypeDescription var1, Plugin var2) {
               this.delegate.onTransformation(var1, var2);
            }
         }
      }

      public interface PoolStrategy {
         TypePool typePool(ClassFileLocator var1);

         public static enum Default implements PoolStrategy {
            private static final Default[] $VALUES;
            EXTENDED,
            FAST;

            private final TypePool.Default.ReaderMode readerMode;

            static {
               Default var0 = new Default("FAST", 0, TypePool.Default.ReaderMode.FAST);
               FAST = var0;
               Default var1 = new Default("EXTENDED", 1, TypePool.Default.ReaderMode.EXTENDED);
               EXTENDED = var1;
               $VALUES = new Default[]{var0, var1};
            }

            private Default(TypePool.Default.ReaderMode var3) {
               this.readerMode = var3;
            }

            public TypePool typePool(ClassFileLocator var1) {
               return new TypePool.Default.WithLazyResolution(new TypePool.CacheProvider.Simple(), var1, this.readerMode, TypePool.ClassLoading.ofPlatformLoader());
            }
         }

         public static enum Eager implements PoolStrategy {
            private static final Eager[] $VALUES;
            EXTENDED,
            FAST;

            private final TypePool.Default.ReaderMode readerMode;

            static {
               Eager var0 = new Eager("FAST", 0, TypePool.Default.ReaderMode.FAST);
               FAST = var0;
               Eager var1 = new Eager("EXTENDED", 1, TypePool.Default.ReaderMode.EXTENDED);
               EXTENDED = var1;
               $VALUES = new Eager[]{var0, var1};
            }

            private Eager(TypePool.Default.ReaderMode var3) {
               this.readerMode = var3;
            }

            public TypePool typePool(ClassFileLocator var1) {
               return new TypePool.Default(new TypePool.CacheProvider.Simple(), var1, this.readerMode, TypePool.ClassLoading.ofPlatformLoader());
            }
         }
      }

      public interface Source {
         Origin read() throws IOException;

         @HashCodeAndEqualsPlugin.Enhance
         public static class Compound implements Source {
            private final Collection<? extends Source> sources;

            public Compound(Collection<? extends Source> var1) {
               this.sources = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.sources.equals(((Compound)var1).sources);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.sources.hashCode();
            }

            public Origin read() throws IOException {
               if (this.sources.isEmpty()) {
                  return Plugin.Engine.Source.Empty.INSTANCE;
               } else {
                  ArrayList var1 = new ArrayList(this.sources.size());

                  IOException var10000;
                  label36: {
                     boolean var10001;
                     Iterator var2;
                     try {
                        var2 = this.sources.iterator();
                     } catch (IOException var4) {
                        var10000 = var4;
                        var10001 = false;
                        break label36;
                     }

                     while(true) {
                        try {
                           if (!var2.hasNext()) {
                              return new Origin(var1);
                           }

                           var1.add(((Source)var2.next()).read());
                        } catch (IOException var3) {
                           var10000 = var3;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  IOException var6 = var10000;
                  Iterator var5 = var1.iterator();

                  while(var5.hasNext()) {
                     ((Origin)var5.next()).close();
                  }

                  throw var6;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Origin implements Origin {
               private final List<Origin> origins;

               protected Origin(List<Origin> var1) {
                  this.origins = var1;
               }

               public void close() throws IOException {
                  Iterator var1 = this.origins.iterator();

                  while(var1.hasNext()) {
                     ((Origin)var1.next()).close();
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
                     return this.origins.equals(((Origin)var1).origins);
                  }
               }

               public ClassFileLocator getClassFileLocator() {
                  ArrayList var2 = new ArrayList(this.origins.size());
                  Iterator var1 = this.origins.iterator();

                  while(var1.hasNext()) {
                     var2.add(((Origin)var1.next()).getClassFileLocator());
                  }

                  return new ClassFileLocator.Compound(var2);
               }

               public Manifest getManifest() throws IOException {
                  Iterator var1 = this.origins.iterator();

                  Manifest var2;
                  do {
                     if (!var1.hasNext()) {
                        return NO_MANIFEST;
                     }

                     var2 = ((Origin)var1.next()).getManifest();
                  } while(var2 == null);

                  return var2;
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.origins.hashCode();
               }

               public Iterator<Element> iterator() {
                  return new CompoundIterator(this.origins);
               }

               protected static class CompoundIterator implements Iterator<Element> {
                  private final List<? extends Iterable<? extends Element>> backlog;
                  @MaybeNull
                  private Iterator<? extends Element> current;

                  protected CompoundIterator(List<? extends Iterable<? extends Element>> var1) {
                     this.backlog = var1;
                     this.forward();
                  }

                  private void forward() {
                     while(true) {
                        Iterator var1 = this.current;
                        if (var1 != null && var1.hasNext() || this.backlog.isEmpty()) {
                           return;
                        }

                        this.current = ((Iterable)this.backlog.remove(0)).iterator();
                     }
                  }

                  public boolean hasNext() {
                     Iterator var2 = this.current;
                     boolean var1;
                     if (var2 != null && var2.hasNext()) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     return var1;
                  }

                  public Element next() {
                     Throwable var10000;
                     label91: {
                        Iterator var1;
                        boolean var10001;
                        try {
                           var1 = this.current;
                        } catch (Throwable var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label91;
                        }

                        if (var1 != null) {
                           label85: {
                              Element var14;
                              try {
                                 var14 = (Element)var1.next();
                              } catch (Throwable var11) {
                                 var10000 = var11;
                                 var10001 = false;
                                 break label85;
                              }

                              this.forward();
                              return var14;
                           }
                        } else {
                           label87:
                           try {
                              NoSuchElementException var16 = new NoSuchElementException();
                              throw var16;
                           } catch (Throwable var12) {
                              var10000 = var12;
                              var10001 = false;
                              break label87;
                           }
                        }
                     }

                     Throwable var15 = var10000;
                     this.forward();
                     throw var15;
                  }

                  public void remove() {
                     throw new UnsupportedOperationException("remove");
                  }
               }
            }
         }

         public interface Element {
            InputStream getInputStream() throws IOException;

            String getName();

            @MaybeNull
            <T> T resolveAs(Class<T> var1);

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForByteArray implements Element {
               private final byte[] binaryRepresentation;
               private final String name;

               public ForByteArray(String var1, byte[] var2) {
                  this.name = var1;
                  this.binaryRepresentation = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     String var2 = this.name;
                     ForByteArray var3 = (ForByteArray)var1;
                     if (!var2.equals(var3.name)) {
                        return false;
                     } else {
                        return Arrays.equals(this.binaryRepresentation, var3.binaryRepresentation);
                     }
                  }
               }

               public InputStream getInputStream() {
                  return new ByteArrayInputStream(this.binaryRepresentation);
               }

               public String getName() {
                  return this.name;
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation);
               }

               @AlwaysNull
               public <T> T resolveAs(Class<T> var1) {
                  return null;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFile implements Element {
               private final File file;
               private final File root;

               public ForFile(File var1, File var2) {
                  this.root = var1;
                  this.file = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     File var2 = this.root;
                     ForFile var3 = (ForFile)var1;
                     if (!var2.equals(var3.root)) {
                        return false;
                     } else {
                        return this.file.equals(var3.file);
                     }
                  }
               }

               public InputStream getInputStream() throws IOException {
                  return new FileInputStream(this.file);
               }

               public String getName() {
                  return this.root.getAbsoluteFile().toURI().relativize(this.file.getAbsoluteFile().toURI()).getPath();
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.root.hashCode()) * 31 + this.file.hashCode();
               }

               @MaybeNull
               public <T> T resolveAs(Class<T> var1) {
                  File var2;
                  if (File.class.isAssignableFrom(var1)) {
                     var2 = this.file;
                  } else {
                     var2 = null;
                  }

                  return var2;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForJarEntry implements Element {
               private final JarEntry entry;
               private final JarFile file;

               public ForJarEntry(JarFile var1, JarEntry var2) {
                  this.file = var1;
                  this.entry = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     JarFile var2 = this.file;
                     ForJarEntry var3 = (ForJarEntry)var1;
                     if (!var2.equals(var3.file)) {
                        return false;
                     } else {
                        return this.entry.equals(var3.entry);
                     }
                  }
               }

               public InputStream getInputStream() throws IOException {
                  return this.file.getInputStream(this.entry);
               }

               public String getName() {
                  return this.entry.getName();
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.file.hashCode()) * 31 + this.entry.hashCode();
               }

               @MaybeNull
               public <T> T resolveAs(Class<T> var1) {
                  JarEntry var2;
                  if (JarEntry.class.isAssignableFrom(var1)) {
                     var2 = this.entry;
                  } else {
                     var2 = null;
                  }

                  return var2;
               }
            }
         }

         public static enum Empty implements Source, Origin {
            private static final Empty[] $VALUES;
            INSTANCE;

            static {
               Empty var0 = new Empty("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Empty[]{var0};
            }

            public void close() {
            }

            public ClassFileLocator getClassFileLocator() {
               return ClassFileLocator.NoOp.INSTANCE;
            }

            @MaybeNull
            public Manifest getManifest() {
               return NO_MANIFEST;
            }

            public Iterator<Element> iterator() {
               return Collections.emptySet().iterator();
            }

            public Origin read() {
               return this;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Filtering implements Source {
            private final Source delegate;
            private final boolean manifest;
            private final ElementMatcher<Element> matcher;

            public Filtering(Source var1, ElementMatcher<Element> var2) {
               this(var1, var2, true);
            }

            public Filtering(Source var1, ElementMatcher<Element> var2, boolean var3) {
               this.delegate = var1;
               this.matcher = var2;
               this.manifest = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  boolean var2 = this.manifest;
                  Filtering var3 = (Filtering)var1;
                  if (var2 != var3.manifest) {
                     return false;
                  } else if (!this.delegate.equals(var3.delegate)) {
                     return false;
                  } else {
                     return this.matcher.equals(var3.matcher);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.matcher.hashCode()) * 31 + this.manifest;
            }

            public Origin read() throws IOException {
               return new Origin.Filtering(this.delegate.read(), this.matcher, this.manifest);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForFolder implements Source, Origin {
            private final File folder;

            public ForFolder(File var1) {
               this.folder = var1;
            }

            public void close() {
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.folder.equals(((ForFolder)var1).folder);
               }
            }

            public ClassFileLocator getClassFileLocator() {
               return new ClassFileLocator.ForFolder(this.folder);
            }

            @MaybeNull
            public Manifest getManifest() throws IOException {
               File var1 = new File(this.folder, "META-INF/MANIFEST.MF");
               if (var1.exists()) {
                  FileInputStream var5 = new FileInputStream(var1);

                  Manifest var2;
                  try {
                     var2 = new Manifest(var5);
                  } finally {
                     var5.close();
                  }

                  return var2;
               } else {
                  return NO_MANIFEST;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.folder.hashCode();
            }

            public Iterator<Element> iterator() {
               return new FolderIterator(this, this.folder);
            }

            public Origin read() {
               return this;
            }

            protected class FolderIterator implements Iterator<Element> {
               private final List<File> files;
               final ForFolder this$0;

               protected FolderIterator(ForFolder var1, File var2) {
                  this.this$0 = var1;
                  this.files = new ArrayList(Collections.singleton(var2));

                  while(true) {
                     List var3 = this.files;
                     File[] var4 = ((File)var3.remove(var3.size() - 1)).listFiles();
                     if (var4 != null) {
                        this.files.addAll(Arrays.asList(var4));
                     }

                     if (this.files.isEmpty()) {
                        break;
                     }

                     var3 = this.files;
                     if (!((File)var3.get(var3.size() - 1)).isDirectory()) {
                        var3 = this.files;
                        if (!((File)var3.get(var3.size() - 1)).equals(new File(var2, "META-INF/MANIFEST.MF"))) {
                           break;
                        }
                     }
                  }

               }

               public boolean hasNext() {
                  return this.files.isEmpty() ^ true;
               }

               public Element next() {
                  Element.ForFile var5;
                  try {
                     File var2 = this.this$0.folder;
                     List var1 = this.files;
                     var5 = new Element.ForFile(var2, (File)var1.remove(var1.size() - 1));
                  } finally {
                     while(!this.files.isEmpty()) {
                        List var6 = this.files;
                        if (!((File)var6.get(var6.size() - 1)).isDirectory()) {
                           var6 = this.files;
                           if (!((File)var6.get(var6.size() - 1)).equals(new File(this.this$0.folder, "META-INF/MANIFEST.MF"))) {
                              break;
                           }
                        }

                        var6 = this.files;
                        File[] var7 = ((File)var6.remove(var6.size() - 1)).listFiles();
                        if (var7 != null) {
                           this.files.addAll(Arrays.asList(var7));
                        }
                     }

                  }

                  return var5;
               }

               public void remove() {
                  throw new UnsupportedOperationException("remove");
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForJarFile implements Source {
            private final File file;

            public ForJarFile(File var1) {
               this.file = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.file.equals(((ForJarFile)var1).file);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.file.hashCode();
            }

            public Origin read() throws IOException {
               return new Origin.ForJarFile(new JarFile(this.file));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class InMemory implements Source, Origin {
            private final Map<String, byte[]> storage;

            public InMemory(Map<String, byte[]> var1) {
               this.storage = var1;
            }

            public static Source ofTypes(Collection<? extends Class<?>> var0) {
               HashMap var1 = new HashMap();
               Iterator var2 = var0.iterator();

               while(var2.hasNext()) {
                  Class var3 = (Class)var2.next();
                  var1.put(TypeDescription.ForLoadedType.of(var3), ClassFileLocator.ForClassLoader.read(var3));
               }

               return ofTypes((Map)var1);
            }

            public static Source ofTypes(Map<TypeDescription, byte[]> var0) {
               HashMap var1 = new HashMap();
               Iterator var3 = var0.entrySet().iterator();

               while(var3.hasNext()) {
                  Map.Entry var4 = (Map.Entry)var3.next();
                  StringBuilder var2 = new StringBuilder();
                  var2.append(((TypeDescription)var4.getKey()).getInternalName());
                  var2.append(".class");
                  var1.put(var2.toString(), var4.getValue());
               }

               return new InMemory(var1);
            }

            public static Source ofTypes(Class<?>... var0) {
               return ofTypes((Collection)Arrays.asList(var0));
            }

            public void close() {
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.storage.equals(((InMemory)var1).storage);
               }
            }

            public ClassFileLocator getClassFileLocator() {
               return ClassFileLocator.Simple.ofResources(this.storage);
            }

            @MaybeNull
            public Manifest getManifest() throws IOException {
               byte[] var1 = (byte[])this.storage.get("META-INF/MANIFEST.MF");
               return var1 == null ? NO_MANIFEST : new Manifest(new ByteArrayInputStream(var1));
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.storage.hashCode();
            }

            public Iterator<Element> iterator() {
               return new MapEntryIterator(this.storage.entrySet().iterator());
            }

            public Origin read() {
               return this;
            }

            protected static class MapEntryIterator implements Iterator<Element> {
               private final Iterator<Map.Entry<String, byte[]>> iterator;

               protected MapEntryIterator(Iterator<Map.Entry<String, byte[]>> var1) {
                  this.iterator = var1;
               }

               public boolean hasNext() {
                  return this.iterator.hasNext();
               }

               public Element next() {
                  Map.Entry var1 = (Map.Entry)this.iterator.next();
                  return new Element.ForByteArray((String)var1.getKey(), (byte[])var1.getValue());
               }

               public void remove() {
                  throw new UnsupportedOperationException("remove");
               }
            }
         }

         public interface Origin extends Iterable<Element>, Closeable {
            @AlwaysNull
            Manifest NO_MANIFEST;

            ClassFileLocator getClassFileLocator();

            @MaybeNull
            Manifest getManifest() throws IOException;

            @HashCodeAndEqualsPlugin.Enhance
            public static class Filtering implements Origin {
               private final Origin delegate;
               private final boolean manifest;
               private final ElementMatcher<Element> matcher;

               public Filtering(Origin var1, ElementMatcher<Element> var2) {
                  this(var1, var2, true);
               }

               public Filtering(Origin var1, ElementMatcher<Element> var2, boolean var3) {
                  this.delegate = var1;
                  this.matcher = var2;
                  this.manifest = var3;
               }

               public void close() throws IOException {
                  this.delegate.close();
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     boolean var2 = this.manifest;
                     Filtering var3 = (Filtering)var1;
                     if (var2 != var3.manifest) {
                        return false;
                     } else if (!this.delegate.equals(var3.delegate)) {
                        return false;
                     } else {
                        return this.matcher.equals(var3.matcher);
                     }
                  }
               }

               public ClassFileLocator getClassFileLocator() {
                  return this.delegate.getClassFileLocator();
               }

               @MaybeNull
               public Manifest getManifest() throws IOException {
                  Manifest var1;
                  if (this.manifest) {
                     var1 = this.delegate.getManifest();
                  } else {
                     var1 = NO_MANIFEST;
                  }

                  return var1;
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.matcher.hashCode()) * 31 + this.manifest;
               }

               public Iterator<Element> iterator() {
                  return new FilteringIterator(this.delegate.iterator(), this.matcher);
               }

               private static class FilteringIterator implements Iterator<Element> {
                  @MaybeNull
                  private Element current;
                  private final Iterator<Element> iterator;
                  private final ElementMatcher<Element> matcher;

                  private FilteringIterator(Iterator<Element> var1, ElementMatcher<Element> var2) {
                     this.iterator = var1;
                     this.matcher = var2;

                     while(var1.hasNext()) {
                        Element var3 = (Element)var1.next();
                        if (var2.matches(var3)) {
                           this.current = var3;
                           break;
                        }
                     }

                  }

                  // $FF: synthetic method
                  FilteringIterator(Iterator var1, ElementMatcher var2, Object var3) {
                     this(var1, var2);
                  }

                  public boolean hasNext() {
                     boolean var1;
                     if (this.current != null) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     return var1;
                  }

                  public Element next() {
                     Element var2 = this.current;
                     if (var2 == null) {
                        throw new NoSuchElementException();
                     } else {
                        this.current = null;

                        while(this.iterator.hasNext()) {
                           Element var1 = (Element)this.iterator.next();
                           if (this.matcher.matches(var1)) {
                              this.current = var1;
                              break;
                           }
                        }

                        return var2;
                     }
                  }

                  public void remove() {
                     this.iterator.remove();
                  }
               }
            }

            public static class ForJarFile implements Origin {
               private final JarFile file;

               public ForJarFile(JarFile var1) {
                  this.file = var1;
               }

               public void close() throws IOException {
                  this.file.close();
               }

               public ClassFileLocator getClassFileLocator() {
                  return new ClassFileLocator.ForJarFile(this.file);
               }

               @MaybeNull
               public Manifest getManifest() throws IOException {
                  return this.file.getManifest();
               }

               public Iterator<Element> iterator() {
                  return new JarFileIterator(this, this.file.entries());
               }

               protected class JarFileIterator implements Iterator<Element> {
                  private final Enumeration<JarEntry> enumeration;
                  final ForJarFile this$0;

                  protected JarFileIterator(ForJarFile var1, Enumeration var2) {
                     this.this$0 = var1;
                     this.enumeration = var2;
                  }

                  public boolean hasNext() {
                     return this.enumeration.hasMoreElements();
                  }

                  public Element next() {
                     return new Element.ForJarEntry(this.this$0.file, (JarEntry)this.enumeration.nextElement());
                  }

                  public void remove() {
                     throw new UnsupportedOperationException("remove");
                  }
               }
            }
         }
      }

      public static class Summary {
         private final Map<TypeDescription, List<Throwable>> failed;
         private final List<TypeDescription> transformed;
         private final List<String> unresolved;

         public Summary(List<TypeDescription> var1, Map<TypeDescription, List<Throwable>> var2, List<String> var3) {
            this.transformed = var1;
            this.failed = var2;
            this.unresolved = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (var1 != null && this.getClass() == var1.getClass()) {
               Summary var3 = (Summary)var1;
               if (!this.transformed.equals(var3.transformed) || !this.failed.equals(var3.failed) || !this.unresolved.equals(var3.unresolved)) {
                  var2 = false;
               }

               return var2;
            } else {
               return false;
            }
         }

         public Map<TypeDescription, List<Throwable>> getFailed() {
            return this.failed;
         }

         public List<TypeDescription> getTransformed() {
            return this.transformed;
         }

         public List<String> getUnresolved() {
            return this.unresolved;
         }

         public int hashCode() {
            return (this.transformed.hashCode() * 31 + this.failed.hashCode()) * 31 + this.unresolved.hashCode();
         }
      }

      public interface Target {
         Sink write(@MaybeNull Manifest var1) throws IOException;

         public static enum Discarding implements Target, Sink {
            private static final Discarding[] $VALUES;
            INSTANCE;

            static {
               Discarding var0 = new Discarding("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Discarding[]{var0};
            }

            public void close() {
            }

            public void retain(Source.Element var1) {
            }

            public void store(Map<TypeDescription, byte[]> var1) {
            }

            public Sink write(@MaybeNull Manifest var1) {
               return this;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForFolder implements Target, Sink {
            private final File folder;

            public ForFolder(File var1) {
               this.folder = var1;
            }

            public void close() {
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.folder.equals(((ForFolder)var1).folder);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.folder.hashCode();
            }

            public void retain(Source.Element var1) throws IOException {
               String var3 = var1.getName();
               if (!var3.endsWith("/")) {
                  File var51 = new File(this.folder, var3);
                  File var4 = (File)var1.resolveAs(File.class);
                  String var5 = var51.getCanonicalPath();
                  StringBuilder var6 = new StringBuilder();
                  var6.append(this.folder.getCanonicalPath());
                  var6.append(File.separatorChar);
                  StringBuilder var50;
                  if (!var5.startsWith(var6.toString())) {
                     var50 = new StringBuilder();
                     var50.append(var51);
                     var50.append(" is not a subdirectory of ");
                     var50.append(this.folder);
                     throw new IllegalArgumentException(var50.toString());
                  }

                  if (!var51.getParentFile().isDirectory() && !var51.getParentFile().mkdirs()) {
                     var50 = new StringBuilder();
                     var50.append("Could not create directory: ");
                     var50.append(var51.getParent());
                     throw new IOException(var50.toString());
                  }

                  if (var4 != null && !var4.equals(var51)) {
                     FileSystem.getInstance().copy(var4, var51);
                  } else if (!var51.equals(var4)) {
                     InputStream var49 = var1.getInputStream();

                     label557: {
                        Throwable var10000;
                        Throwable var53;
                        label575: {
                           boolean var10001;
                           FileOutputStream var54;
                           try {
                              var54 = new FileOutputStream(var51);
                           } catch (Throwable var48) {
                              var10000 = var48;
                              var10001 = false;
                              break label575;
                           }

                           label551: {
                              byte[] var52;
                              try {
                                 var52 = new byte[1024];
                              } catch (Throwable var47) {
                                 var10000 = var47;
                                 var10001 = false;
                                 break label551;
                              }

                              while(true) {
                                 int var2;
                                 try {
                                    var2 = var49.read(var52);
                                 } catch (Throwable var46) {
                                    var10000 = var46;
                                    var10001 = false;
                                    break;
                                 }

                                 if (var2 == -1) {
                                    try {
                                       var54.close();
                                       break label557;
                                    } catch (Throwable var44) {
                                       var10000 = var44;
                                       var10001 = false;
                                       break label575;
                                    }
                                 }

                                 try {
                                    var54.write(var52, 0, var2);
                                 } catch (Throwable var45) {
                                    var10000 = var45;
                                    var10001 = false;
                                    break;
                                 }
                              }
                           }

                           var53 = var10000;

                           label524:
                           try {
                              var54.close();
                              throw var53;
                           } catch (Throwable var43) {
                              var10000 = var43;
                              var10001 = false;
                              break label524;
                           }
                        }

                        var53 = var10000;
                        var49.close();
                        throw var53;
                     }

                     var49.close();
                  }
               }

            }

            public void store(Map<TypeDescription, byte[]> var1) throws IOException {
               Iterator var2 = var1.entrySet().iterator();

               while(var2.hasNext()) {
                  Map.Entry var7 = (Map.Entry)var2.next();
                  File var3 = this.folder;
                  StringBuilder var4 = new StringBuilder();
                  var4.append(((TypeDescription)var7.getKey()).getInternalName());
                  var4.append(".class");
                  var3 = new File(var3, var4.toString());
                  if (!var3.getParentFile().isDirectory() && !var3.getParentFile().mkdirs()) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("Could not create directory: ");
                     var8.append(var3.getParent());
                     throw new IOException(var8.toString());
                  }

                  FileOutputStream var9 = new FileOutputStream(var3);

                  try {
                     var9.write((byte[])var7.getValue());
                  } finally {
                     var9.close();
                  }
               }

            }

            public Sink write(@MaybeNull Manifest var1) throws IOException {
               if (var1 != null) {
                  File var2 = new File(this.folder, "META-INF/MANIFEST.MF");
                  if (!var2.getParentFile().isDirectory() && !var2.getParentFile().mkdirs()) {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Could not create directory: ");
                     var5.append(var2.getParent());
                     throw new IOException(var5.toString());
                  }

                  FileOutputStream var6 = new FileOutputStream(var2);

                  try {
                     var1.write(var6);
                  } finally {
                     var6.close();
                  }
               }

               return this;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForJarFile implements Target {
            private final File file;

            public ForJarFile(File var1) {
               this.file = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.file.equals(((ForJarFile)var1).file);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.file.hashCode();
            }

            public Sink write(@MaybeNull Manifest var1) throws IOException {
               Sink.ForJarOutputStream var2;
               if (var1 == null) {
                  var2 = new Sink.ForJarOutputStream(new JarOutputStream(new FileOutputStream(this.file)));
               } else {
                  var2 = new Sink.ForJarOutputStream(new JarOutputStream(new FileOutputStream(this.file), var1));
               }

               return var2;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class InMemory implements Target, Sink {
            private final Map<String, byte[]> storage;

            public InMemory() {
               this(new HashMap());
            }

            public InMemory(Map<String, byte[]> var1) {
               this.storage = var1;
            }

            public void close() {
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.storage.equals(((InMemory)var1).storage);
               }
            }

            public Map<String, byte[]> getStorage() {
               return this.storage;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.storage.hashCode();
            }

            public void retain(Source.Element var1) throws IOException {
               if (!var1.getName().endsWith("/")) {
                  ByteArrayOutputStream var3 = new ByteArrayOutputStream();

                  label413: {
                     Throwable var10000;
                     Throwable var48;
                     label424: {
                        InputStream var4;
                        boolean var10001;
                        try {
                           var4 = var1.getInputStream();
                        } catch (Throwable var47) {
                           var10000 = var47;
                           var10001 = false;
                           break label424;
                        }

                        label407: {
                           byte[] var5;
                           try {
                              var5 = new byte[1024];
                           } catch (Throwable var46) {
                              var10000 = var46;
                              var10001 = false;
                              break label407;
                           }

                           while(true) {
                              int var2;
                              try {
                                 var2 = var4.read(var5);
                              } catch (Throwable var45) {
                                 var10000 = var45;
                                 var10001 = false;
                                 break;
                              }

                              if (var2 == -1) {
                                 try {
                                    var4.close();
                                    break label413;
                                 } catch (Throwable var43) {
                                    var10000 = var43;
                                    var10001 = false;
                                    break label424;
                                 }
                              }

                              try {
                                 var3.write(var5, 0, var2);
                              } catch (Throwable var44) {
                                 var10000 = var44;
                                 var10001 = false;
                                 break;
                              }
                           }
                        }

                        var48 = var10000;

                        label391:
                        try {
                           var4.close();
                           throw var48;
                        } catch (Throwable var42) {
                           var10000 = var42;
                           var10001 = false;
                           break label391;
                        }
                     }

                     var48 = var10000;
                     var3.close();
                     throw var48;
                  }

                  var3.close();
                  this.storage.put(var1.getName(), var3.toByteArray());
               }

            }

            public void store(Map<TypeDescription, byte[]> var1) {
               Iterator var4 = var1.entrySet().iterator();

               while(var4.hasNext()) {
                  Map.Entry var2 = (Map.Entry)var4.next();
                  Map var3 = this.storage;
                  StringBuilder var5 = new StringBuilder();
                  var5.append(((TypeDescription)var2.getKey()).getInternalName());
                  var5.append(".class");
                  var3.put(var5.toString(), var2.getValue());
               }

            }

            public Map<String, byte[]> toTypeMap() {
               HashMap var3 = new HashMap();
               Iterator var1 = this.storage.entrySet().iterator();

               while(var1.hasNext()) {
                  Map.Entry var2 = (Map.Entry)var1.next();
                  if (((String)var2.getKey()).endsWith(".class")) {
                     var3.put(((String)var2.getKey()).substring(0, ((String)var2.getKey()).length() - 6).replace('/', '.'), var2.getValue());
                  }
               }

               return var3;
            }

            public Sink write(@MaybeNull Manifest var1) throws IOException {
               if (var1 != null) {
                  ByteArrayOutputStream var2 = new ByteArrayOutputStream();

                  try {
                     var1.write(var2);
                  } finally {
                     var2.close();
                  }

                  this.storage.put("META-INF/MANIFEST.MF", var2.toByteArray());
               }

               return this;
            }
         }

         public interface Sink extends Closeable {
            void retain(Source.Element var1) throws IOException;

            void store(Map<TypeDescription, byte[]> var1) throws IOException;

            public static class ForJarOutputStream implements Sink {
               private final JarOutputStream outputStream;

               public ForJarOutputStream(JarOutputStream var1) {
                  this.outputStream = var1;
               }

               public void close() throws IOException {
                  this.outputStream.close();
               }

               public void retain(Source.Element var1) throws IOException {
                  JarEntry var4 = (JarEntry)var1.resolveAs(JarEntry.class);
                  JarOutputStream var5 = this.outputStream;
                  JarEntry var3 = var4;
                  if (var4 == null) {
                     var3 = new JarEntry(var1.getName());
                  }

                  var5.putNextEntry(var3);
                  InputStream var18 = var1.getInputStream();

                  Throwable var10000;
                  label137: {
                     boolean var10001;
                     byte[] var19;
                     try {
                        var19 = new byte[1024];
                     } catch (Throwable var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label137;
                     }

                     while(true) {
                        int var2;
                        try {
                           var2 = var18.read(var19);
                        } catch (Throwable var16) {
                           var10000 = var16;
                           var10001 = false;
                           break;
                        }

                        if (var2 == -1) {
                           var18.close();
                           this.outputStream.closeEntry();
                           return;
                        }

                        try {
                           this.outputStream.write(var19, 0, var2);
                        } catch (Throwable var15) {
                           var10000 = var15;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  Throwable var20 = var10000;
                  var18.close();
                  throw var20;
               }

               public void store(Map<TypeDescription, byte[]> var1) throws IOException {
                  Iterator var4 = var1.entrySet().iterator();

                  while(var4.hasNext()) {
                     Map.Entry var3 = (Map.Entry)var4.next();
                     JarOutputStream var2 = this.outputStream;
                     StringBuilder var5 = new StringBuilder();
                     var5.append(((TypeDescription)var3.getKey()).getInternalName());
                     var5.append(".class");
                     var2.putNextEntry(new JarEntry(var5.toString()));
                     this.outputStream.write((byte[])var3.getValue());
                     this.outputStream.closeEntry();
                  }

               }
            }
         }
      }

      public interface TypeStrategy {
         DynamicType.Builder<?> builder(ByteBuddy var1, TypeDescription var2, ClassFileLocator var3);

         public static enum Default implements TypeStrategy {
            private static final Default[] $VALUES;
            DECORATE,
            REBASE,
            REDEFINE;

            static {
               Default var1 = new Default("REDEFINE", 0) {
                  public DynamicType.Builder<?> builder(ByteBuddy var1, TypeDescription var2, ClassFileLocator var3) {
                     return var1.redefine(var2, var3);
                  }
               };
               REDEFINE = var1;
               Default var0 = new Default("REBASE", 1) {
                  public DynamicType.Builder<?> builder(ByteBuddy var1, TypeDescription var2, ClassFileLocator var3) {
                     return var1.rebase(var2, var3);
                  }
               };
               REBASE = var0;
               Default var2 = new Default("DECORATE", 2) {
                  public DynamicType.Builder<?> builder(ByteBuddy var1, TypeDescription var2, ClassFileLocator var3) {
                     return var1.decorate(var2, var3);
                  }
               };
               DECORATE = var2;
               $VALUES = new Default[]{var1, var0, var2};
            }

            private Default() {
            }

            // $FF: synthetic method
            Default(Object var3) {
               this();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForEntryPoint implements TypeStrategy {
            private final EntryPoint entryPoint;
            private final MethodNameTransformer methodNameTransformer;

            public ForEntryPoint(EntryPoint var1, MethodNameTransformer var2) {
               this.entryPoint = var1;
               this.methodNameTransformer = var2;
            }

            public DynamicType.Builder<?> builder(ByteBuddy var1, TypeDescription var2, ClassFileLocator var3) {
               return this.entryPoint.transform(var2, var1, var3, this.methodNameTransformer);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  EntryPoint var2 = this.entryPoint;
                  ForEntryPoint var3 = (ForEntryPoint)var1;
                  if (!var2.equals(var3.entryPoint)) {
                     return false;
                  } else {
                     return this.methodNameTransformer.equals(var3.methodNameTransformer);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.entryPoint.hashCode()) * 31 + this.methodNameTransformer.hashCode();
            }
         }
      }
   }

   public interface Factory {
      Plugin make();

      @HashCodeAndEqualsPlugin.Enhance
      public static class Simple implements Factory {
         private final Plugin plugin;

         public Simple(Plugin var1) {
            this.plugin = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.plugin.equals(((Simple)var1).plugin);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.plugin.hashCode();
         }

         public Plugin make() {
            return this.plugin;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class UsingReflection implements Factory {
         private final List<ArgumentResolver> argumentResolvers;
         private final Class<? extends Plugin> type;

         public UsingReflection(Class<? extends Plugin> var1) {
            this(var1, Collections.emptyList());
         }

         protected UsingReflection(Class<? extends Plugin> var1, List<ArgumentResolver> var2) {
            this.type = var1;
            this.argumentResolvers = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Class var2 = this.type;
               UsingReflection var3 = (UsingReflection)var1;
               if (!var2.equals(var3.type)) {
                  return false;
               } else {
                  return this.argumentResolvers.equals(var3.argumentResolvers);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.argumentResolvers.hashCode();
         }

         public Plugin make() {
            Object var7 = new Instantiator.Unresolved(this.type);
            Constructor[] var9 = this.type.getConstructors();
            int var5 = var9.length;

            Object var8;
            for(int var1 = 0; var1 < var5; var7 = var8) {
               Constructor var12 = var9[var1];
               var8 = var7;
               if (!var12.isSynthetic()) {
                  ArrayList var10 = new ArrayList(var12.getParameterTypes().length);
                  Class[] var11 = var12.getParameterTypes();
                  int var6 = var11.length;
                  int var3 = 0;
                  int var2 = 0;

                  while(true) {
                     if (var3 >= var6) {
                        var8 = ((Instantiator)var7).replaceBy(new Instantiator.Resolved(var12, var10));
                        break;
                     }

                     Class var15 = var11[var3];
                     Iterator var13 = this.argumentResolvers.iterator();

                     boolean var4;
                     while(true) {
                        if (!var13.hasNext()) {
                           var4 = false;
                           break;
                        }

                        ArgumentResolver.Resolution var14 = ((ArgumentResolver)var13.next()).resolve(var2, var15);
                        if (var14.isResolved()) {
                           var10.add(var14.getArgument());
                           var4 = true;
                           break;
                        }
                     }

                     var8 = var7;
                     if (!var4) {
                        break;
                     }

                     ++var2;
                     ++var3;
                  }
               }

               ++var1;
            }

            return ((Instantiator)var7).instantiate();
         }

         public UsingReflection with(List<? extends ArgumentResolver> var1) {
            return new UsingReflection(this.type, CompoundList.of(var1, this.argumentResolvers));
         }

         public UsingReflection with(ArgumentResolver... var1) {
            return this.with(Arrays.asList(var1));
         }

         public interface ArgumentResolver {
            Resolution resolve(int var1, Class<?> var2);

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForIndex implements ArgumentResolver {
               private static final Map<Class<?>, Class<?>> WRAPPER_TYPES;
               private final int index;
               @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
               @MaybeNull
               private final Object value;

               static {
                  HashMap var0 = new HashMap();
                  WRAPPER_TYPES = var0;
                  var0.put(Boolean.TYPE, Boolean.class);
                  var0.put(Byte.TYPE, Byte.class);
                  var0.put(Short.TYPE, Short.class);
                  var0.put(Character.TYPE, Character.class);
                  var0.put(Integer.TYPE, Integer.class);
                  var0.put(Long.TYPE, Long.class);
                  var0.put(Float.TYPE, Float.class);
                  var0.put(Double.TYPE, Double.class);
               }

               public ForIndex(int var1, @MaybeNull Object var2) {
                  this.index = var1;
                  this.value = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.index;
                     ForIndex var3 = (ForIndex)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else {
                        var1 = this.value;
                        Object var4 = var3.value;
                        if (var4 != null) {
                           if (var1 == null) {
                              return false;
                           }

                           if (!var1.equals(var4)) {
                              return false;
                           }
                        } else if (var1 != null) {
                           return false;
                        }

                        return true;
                     }
                  }
               }

               public int hashCode() {
                  int var2 = (this.getClass().hashCode() * 31 + this.index) * 31;
                  Object var3 = this.value;
                  int var1 = var2;
                  if (var3 != null) {
                     var1 = var2 + var3.hashCode();
                  }

                  return var1;
               }

               public Resolution resolve(int var1, Class<?> var2) {
                  if (this.index != var1) {
                     return Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
                  } else {
                     Object var4;
                     if (var2.isPrimitive()) {
                        if (((Class)WRAPPER_TYPES.get(var2)).isInstance(this.value)) {
                           var4 = new Resolution.Resolved(this.value);
                        } else {
                           var4 = Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
                        }

                        return (Resolution)var4;
                     } else {
                        Object var3 = this.value;
                        if (var3 != null && !var2.isInstance(var3)) {
                           var4 = Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
                        } else {
                           var4 = new Resolution.Resolved(this.value);
                        }

                        return (Resolution)var4;
                     }
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class WithDynamicType implements ArgumentResolver {
                  private final int index;
                  @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                  @MaybeNull
                  private final String value;

                  public WithDynamicType(int var1, @MaybeNull String var2) {
                     this.index = var1;
                     this.value = var2;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        int var2 = this.index;
                        WithDynamicType var3 = (WithDynamicType)var1;
                        if (var2 != var3.index) {
                           return false;
                        } else {
                           String var4 = this.value;
                           String var5 = var3.value;
                           if (var5 != null) {
                              if (var4 == null) {
                                 return false;
                              }

                              if (!var4.equals(var5)) {
                                 return false;
                              }
                           } else if (var4 != null) {
                              return false;
                           }

                           return true;
                        }
                     }
                  }

                  public int hashCode() {
                     int var2 = (this.getClass().hashCode() * 31 + this.index) * 31;
                     String var3 = this.value;
                     int var1 = var2;
                     if (var3 != null) {
                        var1 = var2 + var3.hashCode();
                     }

                     return var1;
                  }

                  public Resolution resolve(int var1, Class<?> var2) {
                     if (this.index != var1) {
                        return Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
                     } else {
                        Object var8;
                        if (var2 != Character.TYPE && var2 != Character.class) {
                           if (var2 == String.class) {
                              return new Resolution.Resolved(this.value);
                           } else {
                              Class var3 = var2;
                              if (var2.isPrimitive()) {
                                 var3 = (Class)Plugin.Factory.UsingReflection.ArgumentResolver.ForIndex.WRAPPER_TYPES.get(var2);
                              }

                              try {
                                 Method var9 = var3.getMethod("valueOf", String.class);
                                 if (Modifier.isStatic(var9.getModifiers()) && var3.isAssignableFrom(var9.getReturnType())) {
                                    var8 = new Resolution.Resolved(var9.invoke((Object)null, this.value));
                                 } else {
                                    var8 = Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
                                 }

                                 return (Resolution)var8;
                              } catch (IllegalAccessException var4) {
                                 throw new IllegalStateException(var4);
                              } catch (InvocationTargetException var5) {
                                 throw new IllegalStateException(var5.getTargetException());
                              } catch (NoSuchMethodException var6) {
                                 return Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
                              }
                           }
                        } else {
                           String var7 = this.value;
                           if (var7 != null && var7.length() == 1) {
                              var8 = new Resolution.Resolved(this.value.charAt(0));
                           } else {
                              var8 = Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
                           }

                           return (Resolution)var8;
                        }
                     }
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForType<T> implements ArgumentResolver {
               private final Class<? extends T> type;
               private final T value;

               protected ForType(Class<? extends T> var1, T var2) {
                  this.type = var1;
                  this.value = var2;
               }

               public static <S> ArgumentResolver of(Class<? extends S> var0, S var1) {
                  return new ForType(var0, var1);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     Class var2 = this.type;
                     ForType var3 = (ForType)var1;
                     if (!var2.equals(var3.type)) {
                        return false;
                     } else {
                        return this.value.equals(var3.value);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.value.hashCode();
               }

               public Resolution resolve(int var1, Class<?> var2) {
                  Object var3;
                  if (var2 == this.type) {
                     var3 = new Resolution.Resolved(this.value);
                  } else {
                     var3 = Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
                  }

                  return (Resolution)var3;
               }
            }

            public static enum NoOp implements ArgumentResolver {
               private static final NoOp[] $VALUES;
               INSTANCE;

               static {
                  NoOp var0 = new NoOp("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new NoOp[]{var0};
               }

               public Resolution resolve(int var1, Class<?> var2) {
                  return Plugin.Factory.UsingReflection.ArgumentResolver.Resolution.Unresolved.INSTANCE;
               }
            }

            public interface Resolution {
               @MaybeNull
               Object getArgument();

               boolean isResolved();

               @HashCodeAndEqualsPlugin.Enhance
               public static class Resolved implements Resolution {
                  @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                  @MaybeNull
                  private final Object argument;

                  public Resolved(@MaybeNull Object var1) {
                     this.argument = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        Object var2 = this.argument;
                        var1 = ((Resolved)var1).argument;
                        if (var1 != null) {
                           if (var2 == null) {
                              return false;
                           }

                           if (!var2.equals(var1)) {
                              return false;
                           }
                        } else if (var2 != null) {
                           return false;
                        }

                        return true;
                     }
                  }

                  @MaybeNull
                  public Object getArgument() {
                     return this.argument;
                  }

                  public int hashCode() {
                     int var2 = this.getClass().hashCode() * 31;
                     Object var3 = this.argument;
                     int var1 = var2;
                     if (var3 != null) {
                        var1 = var2 + var3.hashCode();
                     }

                     return var1;
                  }

                  public boolean isResolved() {
                     return true;
                  }
               }

               public static enum Unresolved implements Resolution {
                  private static final Unresolved[] $VALUES;
                  INSTANCE;

                  static {
                     Unresolved var0 = new Unresolved("INSTANCE", 0);
                     INSTANCE = var0;
                     $VALUES = new Unresolved[]{var0};
                  }

                  public Object getArgument() {
                     throw new IllegalStateException("Cannot get the argument for an unresolved parameter");
                  }

                  public boolean isResolved() {
                     return false;
                  }
               }
            }
         }

         protected interface Instantiator {
            Plugin instantiate();

            Instantiator replaceBy(Resolved var1);

            @HashCodeAndEqualsPlugin.Enhance
            public static class Ambiguous implements Instantiator {
               private final Constructor<?> left;
               private final int parameters;
               private final int priority;
               private final Constructor<?> right;

               protected Ambiguous(Constructor<?> var1, Constructor<?> var2, int var3, int var4) {
                  this.left = var1;
                  this.right = var2;
                  this.priority = var3;
                  this.parameters = var4;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.priority;
                     Ambiguous var3 = (Ambiguous)var1;
                     if (var2 != var3.priority) {
                        return false;
                     } else if (this.parameters != var3.parameters) {
                        return false;
                     } else if (!this.left.equals(var3.left)) {
                        return false;
                     } else {
                        return this.right.equals(var3.right);
                     }
                  }
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.left.hashCode()) * 31 + this.right.hashCode()) * 31 + this.priority) * 31 + this.parameters;
               }

               public Plugin instantiate() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("Ambiguous constructors ");
                  var1.append(this.left);
                  var1.append(" and ");
                  var1.append(this.right);
                  throw new IllegalStateException(var1.toString());
               }

               public Instantiator replaceBy(Resolved var1) {
                  Priority var4 = (Priority)var1.getConstructor().getAnnotation(Priority.class);
                  byte var3 = 0;
                  int var2;
                  if (var4 == null) {
                     var2 = 0;
                  } else {
                     var2 = var4.value();
                  }

                  if (var2 > this.priority) {
                     return var1;
                  } else {
                     if (var4 == null) {
                        var2 = var3;
                     } else {
                        var2 = var4.value();
                     }

                     if (var2 < this.priority) {
                        return this;
                     } else {
                        return (Instantiator)(var1.getConstructor().getParameterTypes().length > this.parameters ? var1 : this);
                     }
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Resolved implements Instantiator {
               private final List<?> arguments;
               private final Constructor<? extends Plugin> constructor;

               protected Resolved(Constructor<? extends Plugin> var1, List<?> var2) {
                  this.constructor = var1;
                  this.arguments = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     Constructor var2 = this.constructor;
                     Resolved var3 = (Resolved)var1;
                     if (!var2.equals(var3.constructor)) {
                        return false;
                     } else {
                        return this.arguments.equals(var3.arguments);
                     }
                  }
               }

               protected Constructor<? extends Plugin> getConstructor() {
                  return this.constructor;
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.constructor.hashCode()) * 31 + this.arguments.hashCode();
               }

               public Plugin instantiate() {
                  StringBuilder var2;
                  try {
                     Plugin var1 = (Plugin)this.constructor.newInstance(this.arguments.toArray(new Object[0]));
                     return var1;
                  } catch (InstantiationException var3) {
                     var2 = new StringBuilder();
                     var2.append("Failed to instantiate plugin via ");
                     var2.append(this.constructor);
                     throw new IllegalStateException(var2.toString(), var3);
                  } catch (IllegalAccessException var4) {
                     var2 = new StringBuilder();
                     var2.append("Failed to access ");
                     var2.append(this.constructor);
                     throw new IllegalStateException(var2.toString(), var4);
                  } catch (InvocationTargetException var5) {
                     var2 = new StringBuilder();
                     var2.append("Error during construction of");
                     var2.append(this.constructor);
                     throw new IllegalStateException(var2.toString(), var5.getTargetException());
                  }
               }

               public Instantiator replaceBy(Resolved var1) {
                  Priority var5 = (Priority)this.constructor.getAnnotation(Priority.class);
                  Priority var4 = (Priority)var1.getConstructor().getAnnotation(Priority.class);
                  int var3 = 0;
                  int var2;
                  if (var5 == null) {
                     var2 = 0;
                  } else {
                     var2 = var5.value();
                  }

                  if (var4 != null) {
                     var3 = var4.value();
                  }

                  if (var2 > var3) {
                     return this;
                  } else if (var2 < var3) {
                     return var1;
                  } else if (this.constructor.getParameterTypes().length > var1.getConstructor().getParameterTypes().length) {
                     return this;
                  } else {
                     return (Instantiator)(this.constructor.getParameterTypes().length < var1.getConstructor().getParameterTypes().length ? var1 : new Ambiguous(this.constructor, var1.getConstructor(), var2, this.constructor.getParameterTypes().length));
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Unresolved implements Instantiator {
               private final Class<? extends Plugin> type;

               protected Unresolved(Class<? extends Plugin> var1) {
                  this.type = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.type.equals(((Unresolved)var1).type);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.type.hashCode();
               }

               public Plugin instantiate() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("No constructor resolvable for ");
                  var1.append(this.type);
                  throw new IllegalStateException(var1.toString());
               }

               public Instantiator replaceBy(Resolved var1) {
                  return var1;
               }
            }
         }

         @Documented
         @Retention(RetentionPolicy.RUNTIME)
         @java.lang.annotation.Target({ElementType.CONSTRUCTOR})
         public @interface Priority {
            int DEFAULT = 0;

            int value();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public abstract static class ForElementMatcher implements Plugin {
      private final ElementMatcher<? super TypeDescription> matcher;

      protected ForElementMatcher(ElementMatcher<? super TypeDescription> var1) {
         this.matcher = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.matcher.equals(((ForElementMatcher)var1).matcher);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.matcher.hashCode();
      }

      public boolean matches(@MaybeNull TypeDescription var1) {
         return this.matcher.matches(var1);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class NoOp implements Plugin, Factory {
      public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3) {
         throw new IllegalStateException("Cannot apply non-operational plugin");
      }

      public void close() {
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else {
            return this.getClass() == var1.getClass();
         }
      }

      public int hashCode() {
         return this.getClass().hashCode();
      }

      public Plugin make() {
         return this;
      }

      public boolean matches(@MaybeNull TypeDescription var1) {
         return false;
      }
   }

   public interface WithInitialization extends Plugin {
      Map<TypeDescription, byte[]> initialize(ClassFileLocator var1);
   }

   public interface WithPreprocessor extends Plugin {
      void onPreprocess(TypeDescription var1, ClassFileLocator var2);
   }
}
