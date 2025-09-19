package com.getkeepsafe.relinker;

import android.content.Context;
import java.io.File;

public class ReLinker {
   private ReLinker() {
   }

   public static ReLinkerInstance force() {
      return (new ReLinkerInstance()).force();
   }

   public static void loadLibrary(Context var0, String var1) {
      loadLibrary(var0, var1, (String)null, (LoadListener)null);
   }

   public static void loadLibrary(Context var0, String var1, LoadListener var2) {
      loadLibrary(var0, var1, (String)null, var2);
   }

   public static void loadLibrary(Context var0, String var1, String var2) {
      loadLibrary(var0, var1, var2, (LoadListener)null);
   }

   public static void loadLibrary(Context var0, String var1, String var2, LoadListener var3) {
      (new ReLinkerInstance()).loadLibrary(var0, var1, var2, var3);
   }

   public static ReLinkerInstance log(Logger var0) {
      return (new ReLinkerInstance()).log(var0);
   }

   public static ReLinkerInstance recursively() {
      return (new ReLinkerInstance()).recursively();
   }

   public interface LibraryInstaller {
      void installLibrary(Context var1, String[] var2, String var3, File var4, ReLinkerInstance var5);
   }

   public interface LibraryLoader {
      void loadLibrary(String var1);

      void loadPath(String var1);

      String mapLibraryName(String var1);

      String[] supportedAbis();

      String unmapLibraryName(String var1);
   }

   public interface LoadListener {
      void failure(Throwable var1);

      void success();
   }

   public interface Logger {
      void log(String var1);
   }
}
