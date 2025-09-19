package com.ccl.ndk.lamemp3;

import com.getkeepsafe.relinker.ReLinker;
import com.tpln.core.utils.AppManagerKt;
import kotlin.jvm.JvmStatic;

public class LameUtil {
   public static final int QUALITY_HIGH = 3;
   public static final int QUALITY_LOW = 7;
   public static final int QUALITY_MIDDLE = 5;

   static {
      ReLinker.loadLibrary(AppManagerKt.getApplication(), "lamemp3");
   }

   @JvmStatic
   public static native String getVersion();

   @JvmStatic
   public static native void pcm2mp3(String var0, boolean var1, String var2);

   @JvmStatic
   public static native void pcm2mp3withParm(String var0, boolean var1, String var2, int var3, int var4, int var5, int var6);
}
