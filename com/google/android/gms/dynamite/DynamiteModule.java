package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public final class DynamiteModule {
   public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzd();
   public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zze();
   public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzf();
   public static final VersionPolicy PREFER_LOCAL = new zzc();
   public static final VersionPolicy PREFER_REMOTE = new com.google.android.gms.dynamite.zzb();
   private static Boolean zzif;
   private static zzi zzig;
   private static zzk zzih;
   private static String zzii;
   private static int zzij;
   private static final ThreadLocal<zza> zzik = new ThreadLocal();
   private static final VersionPolicy.zza zzil = new com.google.android.gms.dynamite.zza();
   private static final VersionPolicy zzim = new zzg();
   private final Context zzin;

   private DynamiteModule(Context var1) {
      this.zzin = (Context)Preconditions.checkNotNull(var1);
   }

   public static int getLocalVersion(Context var0, String var1) {
      StringBuilder var8;
      try {
         ClassLoader var4 = var0.getApplicationContext().getClassLoader();
         int var2 = String.valueOf(var1).length();
         var8 = new StringBuilder(var2 + 61);
         var8.append("com.google.android.gms.dynamite.descriptors.");
         var8.append(var1);
         var8.append(".ModuleDescriptor");
         Class var10 = var4.loadClass(var8.toString());
         Field var9 = var10.getDeclaredField("MODULE_ID");
         Field var11 = var10.getDeclaredField("MODULE_VERSION");
         if (!var9.get((Object)null).equals(var1)) {
            String var12 = String.valueOf(var9.get((Object)null));
            var2 = String.valueOf(var12).length();
            int var3 = String.valueOf(var1).length();
            var8 = new StringBuilder(var2 + 51 + var3);
            var8.append("Module descriptor id '");
            var8.append(var12);
            var8.append("' didn't match expected id '");
            var8.append(var1);
            var8.append("'");
            Log.e("DynamiteModule", var8.toString());
            return 0;
         }

         var2 = var11.getInt((Object)null);
         return var2;
      } catch (ClassNotFoundException var5) {
         var8 = new StringBuilder(String.valueOf(var1).length() + 45);
         var8.append("Local module descriptor class for ");
         var8.append(var1);
         var8.append(" not found.");
         Log.w("DynamiteModule", var8.toString());
      } catch (Exception var6) {
         String var7 = String.valueOf(var6.getMessage());
         if (var7.length() != 0) {
            var7 = "Failed to load module descriptor class: ".concat(var7);
         } else {
            var7 = new String("Failed to load module descriptor class: ");
         }

         Log.e("DynamiteModule", var7);
      }

      return 0;
   }

   public static int getRemoteVersion(Context var0, String var1) {
      return zza(var0, var1, false);
   }

   public static DynamiteModule load(Context param0, VersionPolicy param1, String param2) throws LoadingException {
      // $FF: Couldn't be decompiled
   }

   public static int zza(Context param0, String param1, boolean param2) {
      // $FF: Couldn't be decompiled
   }

   private static DynamiteModule zza(Context param0, String param1, int param2) throws LoadingException {
      // $FF: Couldn't be decompiled
   }

   private static void zza(ClassLoader var0) throws LoadingException {
      Object var23;
      ClassNotFoundException var27;
      label102: {
         IllegalAccessException var26;
         label103: {
            InstantiationException var25;
            label104: {
               InvocationTargetException var24;
               label105: {
                  NoSuchMethodException var10000;
                  label87: {
                     boolean var10001;
                     IBinder var22;
                     try {
                        var22 = (IBinder)var0.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor().newInstance();
                     } catch (ClassNotFoundException var17) {
                        var27 = var17;
                        var10001 = false;
                        break label102;
                     } catch (IllegalAccessException var18) {
                        var26 = var18;
                        var10001 = false;
                        break label103;
                     } catch (InstantiationException var19) {
                        var25 = var19;
                        var10001 = false;
                        break label104;
                     } catch (InvocationTargetException var20) {
                        var24 = var20;
                        var10001 = false;
                        break label105;
                     } catch (NoSuchMethodException var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label87;
                     }

                     if (var22 == null) {
                        var23 = null;
                     } else {
                        label88: {
                           try {
                              IInterface var1 = var22.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                              if (var1 instanceof zzk) {
                                 var23 = (zzk)var1;
                                 break label88;
                              }
                           } catch (ClassNotFoundException var12) {
                              var27 = var12;
                              var10001 = false;
                              break label102;
                           } catch (IllegalAccessException var13) {
                              var26 = var13;
                              var10001 = false;
                              break label103;
                           } catch (InstantiationException var14) {
                              var25 = var14;
                              var10001 = false;
                              break label104;
                           } catch (InvocationTargetException var15) {
                              var24 = var15;
                              var10001 = false;
                              break label105;
                           } catch (NoSuchMethodException var16) {
                              var10000 = var16;
                              var10001 = false;
                              break label87;
                           }

                           try {
                              var23 = new zzl(var22);
                           } catch (ClassNotFoundException var7) {
                              var27 = var7;
                              var10001 = false;
                              break label102;
                           } catch (IllegalAccessException var8) {
                              var26 = var8;
                              var10001 = false;
                              break label103;
                           } catch (InstantiationException var9) {
                              var25 = var9;
                              var10001 = false;
                              break label104;
                           } catch (InvocationTargetException var10) {
                              var24 = var10;
                              var10001 = false;
                              break label105;
                           } catch (NoSuchMethodException var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label87;
                           }
                        }
                     }

                     try {
                        zzih = (zzk)var23;
                        return;
                     } catch (ClassNotFoundException var2) {
                        var27 = var2;
                        var10001 = false;
                        break label102;
                     } catch (IllegalAccessException var3) {
                        var26 = var3;
                        var10001 = false;
                        break label103;
                     } catch (InstantiationException var4) {
                        var25 = var4;
                        var10001 = false;
                        break label104;
                     } catch (InvocationTargetException var5) {
                        var24 = var5;
                        var10001 = false;
                        break label105;
                     } catch (NoSuchMethodException var6) {
                        var10000 = var6;
                        var10001 = false;
                     }
                  }

                  var23 = var10000;
                  throw new LoadingException("Failed to instantiate dynamite loader", (Throwable)var23, (com.google.android.gms.dynamite.zza)null);
               }

               var23 = var24;
               throw new LoadingException("Failed to instantiate dynamite loader", (Throwable)var23, (com.google.android.gms.dynamite.zza)null);
            }

            var23 = var25;
            throw new LoadingException("Failed to instantiate dynamite loader", (Throwable)var23, (com.google.android.gms.dynamite.zza)null);
         }

         var23 = var26;
         throw new LoadingException("Failed to instantiate dynamite loader", (Throwable)var23, (com.google.android.gms.dynamite.zza)null);
      }

      var23 = var27;
      throw new LoadingException("Failed to instantiate dynamite loader", (Throwable)var23, (com.google.android.gms.dynamite.zza)null);
   }

   private static Boolean zzaj() {
      Class var1 = DynamiteModule.class;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label133: {
         boolean var0;
         label132: {
            label131: {
               try {
                  if (zzij >= 2) {
                     break label131;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label133;
               }

               var0 = false;
               break label132;
            }

            var0 = true;
         }

         label125:
         try {
            return var0;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label125;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   private static int zzb(Context var0, String var1, boolean var2) {
      zzi var4 = zzj(var0);
      if (var4 == null) {
         return 0;
      } else {
         try {
            if (var4.zzak() >= 2) {
               return var4.zzb(ObjectWrapper.wrap(var0), var1, var2);
            } else {
               Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
               int var3 = var4.zza(ObjectWrapper.wrap(var0), var1, var2);
               return var3;
            }
         } catch (RemoteException var5) {
            String var6 = String.valueOf(var5.getMessage());
            if (var6.length() != 0) {
               var6 = "Failed to retrieve remote module version: ".concat(var6);
            } else {
               var6 = new String("Failed to retrieve remote module version: ");
            }

            Log.w("DynamiteModule", var6);
            return 0;
         }
      }
   }

   private static DynamiteModule zzb(Context param0, String param1, int param2) throws LoadingException, RemoteException {
      // $FF: Couldn't be decompiled
   }

   private static int zzc(Context param0, String param1, boolean param2) throws LoadingException {
      // $FF: Couldn't be decompiled
   }

   private static DynamiteModule zze(Context var0, String var1) {
      var1 = String.valueOf(var1);
      if (var1.length() != 0) {
         var1 = "Selected local version of ".concat(var1);
      } else {
         var1 = new String("Selected local version of ");
      }

      Log.i("DynamiteModule", var1);
      return new DynamiteModule(var0.getApplicationContext());
   }

   private static zzi zzj(Context param0) {
      // $FF: Couldn't be decompiled
   }

   public final Context getModuleContext() {
      return this.zzin;
   }

   public final IBinder instantiate(String var1) throws LoadingException {
      Object var2;
      try {
         IBinder var6 = (IBinder)this.zzin.getClassLoader().loadClass(var1).newInstance();
         return var6;
      } catch (ClassNotFoundException var3) {
         var2 = var3;
      } catch (InstantiationException var4) {
         var2 = var4;
      } catch (IllegalAccessException var5) {
         var2 = var5;
      }

      var1 = String.valueOf(var1);
      if (var1.length() != 0) {
         var1 = "Failed to instantiate module class: ".concat(var1);
      } else {
         var1 = new String("Failed to instantiate module class: ");
      }

      throw new LoadingException(var1, (Throwable)var2, (com.google.android.gms.dynamite.zza)null);
   }

   public static class DynamiteLoaderClassLoader {
      public static ClassLoader sClassLoader;
   }

   public static class LoadingException extends Exception {
      private LoadingException(String var1) {
         super(var1);
      }

      // $FF: synthetic method
      LoadingException(String var1, com.google.android.gms.dynamite.zza var2) {
         this(var1);
      }

      private LoadingException(String var1, Throwable var2) {
         super(var1, var2);
      }

      // $FF: synthetic method
      LoadingException(String var1, Throwable var2, com.google.android.gms.dynamite.zza var3) {
         this(var1, var2);
      }
   }

   public interface VersionPolicy {
      zzb zza(Context var1, String var2, zza var3) throws LoadingException;

      public interface zza {
         int getLocalVersion(Context var1, String var2);

         int zza(Context var1, String var2, boolean var3) throws LoadingException;
      }

      public static final class zzb {
         public int zzir = 0;
         public int zzis = 0;
         public int zzit = 0;
      }
   }

   private static final class zza {
      public Cursor zzio;

      private zza() {
      }

      // $FF: synthetic method
      zza(com.google.android.gms.dynamite.zza var1) {
         this();
      }
   }

   private static final class zzb implements VersionPolicy.zza {
      private final int zzip;
      private final int zziq;

      public zzb(int var1, int var2) {
         this.zzip = var1;
         this.zziq = 0;
      }

      public final int getLocalVersion(Context var1, String var2) {
         return this.zzip;
      }

      public final int zza(Context var1, String var2, boolean var3) {
         return 0;
      }
   }
}
