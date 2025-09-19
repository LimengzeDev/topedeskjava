package com.getkeepsafe.relinker;

import android.content.Context;
import android.util.Log;
import com.getkeepsafe.relinker.elf.ElfParser;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class ReLinkerInstance {
   private static final String LIB_DIR = "lib";
   protected boolean force;
   protected final ReLinker.LibraryInstaller libraryInstaller;
   protected final ReLinker.LibraryLoader libraryLoader;
   protected final Set<String> loadedLibraries;
   protected ReLinker.Logger logger;
   protected boolean recursive;

   protected ReLinkerInstance() {
      this(new SystemLibraryLoader(), new ApkLibraryInstaller());
   }

   protected ReLinkerInstance(ReLinker.LibraryLoader var1, ReLinker.LibraryInstaller var2) {
      this.loadedLibraries = new HashSet();
      if (var1 != null) {
         if (var2 != null) {
            this.libraryLoader = var1;
            this.libraryInstaller = var2;
         } else {
            throw new IllegalArgumentException("Cannot pass null library installer");
         }
      } else {
         throw new IllegalArgumentException("Cannot pass null library loader");
      }
   }

   private void loadLibraryInternal(Context var1, String var2, String var3) {
      if (this.loadedLibraries.contains(var2) && !this.force) {
         this.log("%s already loaded previously!", var2);
      } else {
         try {
            this.libraryLoader.loadLibrary(var2);
            this.loadedLibraries.add(var2);
            this.log("%s (%s) was loaded normally!", var2, var3);
         } catch (UnsatisfiedLinkError var29) {
            this.log("Loading the library normally failed: %s", Log.getStackTraceString(var29));
            this.log("%s (%s) was not loaded normally, re-linking...", var2, var3);
            File var7 = this.getWorkaroundLibFile(var1, var2, var3);
            if (!var7.exists() || this.force) {
               if (this.force) {
                  this.log("Forcing a re-link of %s (%s)...", var2, var3);
               }

               this.cleanupOldLibFiles(var1, var2, var3);
               this.libraryInstaller.installLibrary(var1, this.libraryLoader.supportedAbis(), this.libraryLoader.mapLibraryName(var2), var7, this);
            }

            label222: {
               boolean var4;
               boolean var10001;
               try {
                  var4 = this.recursive;
               } catch (IOException var28) {
                  var10001 = false;
                  break label222;
               }

               if (var4) {
                  label225: {
                     List var5 = null;
                     boolean var22 = false;

                     ElfParser var6;
                     try {
                        var22 = true;
                        var6 = new ElfParser(var7);
                        var22 = false;
                     } finally {
                        if (var22) {
                           try {
                              var5.close();
                           } catch (IOException var24) {
                              var10001 = false;
                              break label225;
                           }
                        }
                     }

                     try {
                        var5 = var6.parseNeededDependencies();
                     } finally {
                        ;
                     }

                     Iterator var31;
                     try {
                        var6.close();
                        var31 = var5.iterator();
                     } catch (IOException var26) {
                        var10001 = false;
                        break label225;
                     }

                     while(true) {
                        try {
                           if (!var31.hasNext()) {
                              break;
                           }

                           String var30 = (String)var31.next();
                           this.loadLibrary(var1, this.libraryLoader.unmapLibraryName(var30));
                        } catch (IOException var25) {
                           var10001 = false;
                           break;
                        }
                     }
                  }
               }
            }

            this.libraryLoader.loadPath(var7.getAbsolutePath());
            this.loadedLibraries.add(var2);
            this.log("%s (%s) was re-linked!", var2, var3);
         }
      }
   }

   protected void cleanupOldLibFiles(Context var1, String var2, String var3) {
      File var6 = this.getWorkaroundLibDir(var1);
      File var7 = this.getWorkaroundLibFile(var1, var2, var3);
      File[] var8 = var6.listFiles(new FilenameFilter(this, this.libraryLoader.mapLibraryName(var2)) {
         final ReLinkerInstance this$0;
         final String val$mappedLibraryName;

         {
            this.this$0 = var1;
            this.val$mappedLibraryName = var2;
         }

         public boolean accept(File var1, String var2) {
            return var2.startsWith(this.val$mappedLibraryName);
         }
      });
      if (var8 != null) {
         int var5 = var8.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            File var9 = var8[var4];
            if (this.force || !var9.getAbsolutePath().equals(var7.getAbsolutePath())) {
               var9.delete();
            }
         }

      }
   }

   public ReLinkerInstance force() {
      this.force = true;
      return this;
   }

   protected File getWorkaroundLibDir(Context var1) {
      return var1.getDir("lib", 0);
   }

   protected File getWorkaroundLibFile(Context var1, String var2, String var3) {
      var2 = this.libraryLoader.mapLibraryName(var2);
      if (TextUtils.isEmpty(var3)) {
         return new File(this.getWorkaroundLibDir(var1), var2);
      } else {
         File var5 = this.getWorkaroundLibDir(var1);
         StringBuilder var4 = new StringBuilder();
         var4.append(var2);
         var4.append(".");
         var4.append(var3);
         return new File(var5, var4.toString());
      }
   }

   public void loadLibrary(Context var1, String var2) {
      this.loadLibrary(var1, var2, (String)null, (ReLinker.LoadListener)null);
   }

   public void loadLibrary(Context var1, String var2, ReLinker.LoadListener var3) {
      this.loadLibrary(var1, var2, (String)null, var3);
   }

   public void loadLibrary(Context var1, String var2, String var3) {
      this.loadLibrary(var1, var2, var3, (ReLinker.LoadListener)null);
   }

   public void loadLibrary(Context var1, String var2, String var3, ReLinker.LoadListener var4) {
      if (var1 != null) {
         if (!TextUtils.isEmpty(var2)) {
            this.log("Beginning load of %s...", var2);
            if (var4 == null) {
               this.loadLibraryInternal(var1, var2, var3);
            } else {
               (new Thread(new Runnable(this, var1, var2, var3, var4) {
                  final ReLinkerInstance this$0;
                  final Context val$context;
                  final String val$library;
                  final ReLinker.LoadListener val$listener;
                  final String val$version;

                  {
                     this.this$0 = var1;
                     this.val$context = var2;
                     this.val$library = var3;
                     this.val$version = var4;
                     this.val$listener = var5;
                  }

                  public void run() {
                     try {
                        this.this$0.loadLibraryInternal(this.val$context, this.val$library, this.val$version);
                        this.val$listener.success();
                     } catch (UnsatisfiedLinkError var2) {
                        this.val$listener.failure(var2);
                     } catch (MissingLibraryException var3) {
                        this.val$listener.failure(var3);
                     }

                  }
               })).start();
            }

         } else {
            throw new IllegalArgumentException("Given library is either null or empty");
         }
      } else {
         throw new IllegalArgumentException("Given context is null");
      }
   }

   public ReLinkerInstance log(ReLinker.Logger var1) {
      this.logger = var1;
      return this;
   }

   public void log(String var1) {
      ReLinker.Logger var2 = this.logger;
      if (var2 != null) {
         var2.log(var1);
      }

   }

   public void log(String var1, Object... var2) {
      this.log(String.format(Locale.US, var1, var2));
   }

   public ReLinkerInstance recursively() {
      this.recursive = true;
      return this;
   }
}
