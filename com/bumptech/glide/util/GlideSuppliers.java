package com.bumptech.glide.util;

public final class GlideSuppliers {
   private GlideSuppliers() {
   }

   public static <T> GlideSupplier<T> memorize(GlideSupplier<T> var0) {
      return new GlideSupplier<T>(var0) {
         private volatile T instance;
         final GlideSupplier val$supplier;

         {
            this.val$supplier = var1;
         }

         public T get() {
            if (this.instance == null) {
               synchronized(this){}

               Throwable var10000;
               boolean var10001;
               label144: {
                  try {
                     if (this.instance == null) {
                        this.instance = Preconditions.checkNotNull(this.val$supplier.get());
                     }
                  } catch (Throwable var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label144;
                  }

                  label141:
                  try {
                     return this.instance;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label141;
                  }
               }

               while(true) {
                  Throwable var1 = var10000;

                  try {
                     throw var1;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     var10001 = false;
                     continue;
                  }
               }
            } else {
               return this.instance;
            }
         }
      };
   }

   public interface GlideSupplier<T> {
      T get();
   }
}
