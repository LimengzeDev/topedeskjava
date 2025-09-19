package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

final class ResourceCacheKey implements Key {
   private static final LruCache<Class<?>, byte[]> RESOURCE_CLASS_BYTES = new LruCache(50L);
   private final ArrayPool arrayPool;
   private final Class<?> decodedResourceClass;
   private final int height;
   private final Options options;
   private final Key signature;
   private final Key sourceKey;
   private final Transformation<?> transformation;
   private final int width;

   ResourceCacheKey(ArrayPool var1, Key var2, Key var3, int var4, int var5, Transformation<?> var6, Class<?> var7, Options var8) {
      this.arrayPool = var1;
      this.sourceKey = var2;
      this.signature = var3;
      this.width = var4;
      this.height = var5;
      this.transformation = var6;
      this.decodedResourceClass = var7;
      this.options = var8;
   }

   private byte[] getResourceClassBytes() {
      LruCache var3 = RESOURCE_CLASS_BYTES;
      byte[] var2 = (byte[])var3.get(this.decodedResourceClass);
      byte[] var1 = var2;
      if (var2 == null) {
         var1 = this.decodedResourceClass.getName().getBytes(CHARSET);
         var3.put(this.decodedResourceClass, var1);
      }

      return var1;
   }

   public boolean equals(Object var1) {
      boolean var4 = var1 instanceof ResourceCacheKey;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         ResourceCacheKey var5 = (ResourceCacheKey)var1;
         var2 = var3;
         if (this.height == var5.height) {
            var2 = var3;
            if (this.width == var5.width) {
               var2 = var3;
               if (Util.bothNullOrEqual(this.transformation, var5.transformation)) {
                  var2 = var3;
                  if (this.decodedResourceClass.equals(var5.decodedResourceClass)) {
                     var2 = var3;
                     if (this.sourceKey.equals(var5.sourceKey)) {
                        var2 = var3;
                        if (this.signature.equals(var5.signature)) {
                           var2 = var3;
                           if (this.options.equals(var5.options)) {
                              var2 = true;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   public int hashCode() {
      int var2 = ((this.sourceKey.hashCode() * 31 + this.signature.hashCode()) * 31 + this.width) * 31 + this.height;
      Transformation var3 = this.transformation;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2 * 31 + var3.hashCode();
      }

      return (var1 * 31 + this.decodedResourceClass.hashCode()) * 31 + this.options.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ResourceCacheKey{sourceKey=");
      var1.append(this.sourceKey);
      var1.append(", signature=");
      var1.append(this.signature);
      var1.append(", width=");
      var1.append(this.width);
      var1.append(", height=");
      var1.append(this.height);
      var1.append(", decodedResourceClass=");
      var1.append(this.decodedResourceClass);
      var1.append(", transformation='");
      var1.append(this.transformation);
      var1.append('\'');
      var1.append(", options=");
      var1.append(this.options);
      var1.append('}');
      return var1.toString();
   }

   public void updateDiskCacheKey(MessageDigest var1) {
      byte[] var3 = (byte[])this.arrayPool.getExact(8, byte[].class);
      ByteBuffer.wrap(var3).putInt(this.width).putInt(this.height).array();
      this.signature.updateDiskCacheKey(var1);
      this.sourceKey.updateDiskCacheKey(var1);
      var1.update(var3);
      Transformation var2 = this.transformation;
      if (var2 != null) {
         var2.updateDiskCacheKey(var1);
      }

      this.options.updateDiskCacheKey(var1);
      var1.update(this.getResourceClassBytes());
      this.arrayPool.put(var3);
   }
}
