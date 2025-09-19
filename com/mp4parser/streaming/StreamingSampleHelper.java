package com.mp4parser.streaming;

public class StreamingSampleHelper {
   static <B extends SampleExtension> B getSampleExtension(StreamingSample var0, Class<B> var1) {
      SampleExtension[] var5 = var0.getExtensions();
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         SampleExtension var4 = var5[var2];
         if (var1.isAssignableFrom(var4.getClass())) {
            return var4;
         }
      }

      return null;
   }

   static boolean hasSampleExtension(StreamingSample var0, Class<? extends SampleExtension> var1) {
      SampleExtension[] var4 = var0.getExtensions();
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (var1.isAssignableFrom(var4[var2].getClass())) {
            return true;
         }
      }

      return false;
   }
}
