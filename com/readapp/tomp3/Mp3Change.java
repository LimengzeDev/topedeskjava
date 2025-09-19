package com.readapp.tomp3;

public class Mp3Change {
   static {
      System.loadLibrary("LameMp301");
   }

   public static native boolean changeAudio(String var0, String var1);

   public boolean changePCM(String var1, String var2) {
      return changeAudio(var1, var2);
   }
}
