package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;

public class FileDescriptorAssetPathFetcher extends AssetPathFetcher<AssetFileDescriptor> {
   public FileDescriptorAssetPathFetcher(AssetManager var1, String var2) {
      super(var1, var2);
   }

   protected void close(AssetFileDescriptor var1) throws IOException {
      var1.close();
   }

   public Class<AssetFileDescriptor> getDataClass() {
      return AssetFileDescriptor.class;
   }

   protected AssetFileDescriptor loadResource(AssetManager var1, String var2) throws IOException {
      return var1.openFd(var2);
   }
}
