package com.bumptech.glide.util;

import com.bumptech.glide.ListPreloader;

public class FixedPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T> {
   private final int[] size;

   public FixedPreloadSizeProvider(int var1, int var2) {
      this.size = new int[]{var1, var2};
   }

   public int[] getPreloadSize(T var1, int var2, int var3) {
      return this.size;
   }
}
