package com.bumptech.glide.util;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class LruCache<T, Y> {
   private final Map<T, Entry<Y>> cache = new LinkedHashMap(100, 0.75F, true);
   private long currentSize;
   private final long initialMaxSize;
   private long maxSize;

   public LruCache(long var1) {
      this.initialMaxSize = var1;
      this.maxSize = var1;
   }

   private void evict() {
      this.trimToSize(this.maxSize);
   }

   public void clearMemory() {
      this.trimToSize(0L);
   }

   public boolean contains(T var1) {
      synchronized(this){}

      boolean var2;
      try {
         var2 = this.cache.containsKey(var1);
      } finally {
         ;
      }

      return var2;
   }

   public Y get(T var1) {
      synchronized(this){}

      Throwable var10000;
      label79: {
         boolean var10001;
         Entry var8;
         try {
            var8 = (Entry)this.cache.get(var1);
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label79;
         }

         if (var8 == null) {
            var1 = null;
            return var1;
         }

         label69:
         try {
            var1 = var8.value;
            return var1;
         } catch (Throwable var6) {
            var10000 = var6;
            var10001 = false;
            break label69;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   protected int getCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.cache.size();
      } finally {
         ;
      }

      return var1;
   }

   public long getCurrentSize() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.currentSize;
      } finally {
         ;
      }

      return var1;
   }

   public long getMaxSize() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.maxSize;
      } finally {
         ;
      }

      return var1;
   }

   protected int getSize(Y var1) {
      return 1;
   }

   protected void onItemEvicted(T var1, Y var2) {
   }

   public Y put(T var1, Y var2) {
      synchronized(this){}

      Throwable var10000;
      label868: {
         int var3;
         boolean var10001;
         try {
            var3 = this.getSize(var2);
         } catch (Throwable var120) {
            var10000 = var120;
            var10001 = false;
            break label868;
         }

         long var6 = (long)var3;

         long var4;
         try {
            var4 = this.maxSize;
         } catch (Throwable var119) {
            var10000 = var119;
            var10001 = false;
            break label868;
         }

         Object var9 = null;
         if (var6 >= var4) {
            label831: {
               try {
                  this.onItemEvicted(var1, var2);
               } catch (Throwable var111) {
                  var10000 = var111;
                  var10001 = false;
                  break label831;
               }

               return null;
            }
         } else {
            label869: {
               if (var2 != null) {
                  try {
                     this.currentSize += var6;
                  } catch (Throwable var118) {
                     var10000 = var118;
                     var10001 = false;
                     break label869;
                  }
               }

               Map var10;
               try {
                  var10 = this.cache;
               } catch (Throwable var117) {
                  var10000 = var117;
                  var10001 = false;
                  break label869;
               }

               Entry var8;
               if (var2 == null) {
                  var8 = null;
               } else {
                  try {
                     var8 = new Entry(var2, var3);
                  } catch (Throwable var116) {
                     var10000 = var116;
                     var10001 = false;
                     break label869;
                  }
               }

               try {
                  var8 = (Entry)var10.put(var1, var8);
               } catch (Throwable var115) {
                  var10000 = var115;
                  var10001 = false;
                  break label869;
               }

               if (var8 != null) {
                  try {
                     this.currentSize -= (long)var8.size;
                     if (!var8.value.equals(var2)) {
                        this.onItemEvicted(var1, var8.value);
                     }
                  } catch (Throwable var114) {
                     var10000 = var114;
                     var10001 = false;
                     break label869;
                  }
               }

               try {
                  this.evict();
               } catch (Throwable var113) {
                  var10000 = var113;
                  var10001 = false;
                  break label869;
               }

               var1 = var9;
               if (var8 != null) {
                  try {
                     var1 = var8.value;
                  } catch (Throwable var112) {
                     var10000 = var112;
                     var10001 = false;
                     break label869;
                  }
               }

               return var1;
            }
         }
      }

      Throwable var121 = var10000;
      throw var121;
   }

   public Y remove(T var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         Entry var8;
         try {
            var8 = (Entry)this.cache.remove(var1);
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         if (var8 == null) {
            return null;
         }

         try {
            this.currentSize -= (long)var8.size;
            var1 = var8.value;
         } catch (Throwable var6) {
            var10000 = var6;
            var10001 = false;
            break label78;
         }

         return var1;
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public void setSizeMultiplier(float var1) {
      synchronized(this){}
      Throwable var10000;
      boolean var10001;
      if (!(var1 < 0.0F)) {
         label51: {
            try {
               this.maxSize = (long)Math.round((float)this.initialMaxSize * var1);
               this.evict();
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label51;
            }

            return;
         }
      } else {
         label53:
         try {
            IllegalArgumentException var9 = new IllegalArgumentException("Multiplier must be >= 0");
            throw var9;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label53;
         }
      }

      Throwable var2 = var10000;
      throw var2;
   }

   protected void trimToSize(long var1) {
      synchronized(this){}

      while(true) {
         boolean var7 = false;

         try {
            var7 = true;
            if (this.currentSize <= var1) {
               var7 = false;
               return;
            }

            Iterator var3 = this.cache.entrySet().iterator();
            Map.Entry var5 = (Map.Entry)var3.next();
            Entry var4 = (Entry)var5.getValue();
            this.currentSize -= (long)var4.size;
            Object var9 = var5.getKey();
            var3.remove();
            this.onItemEvicted(var9, var4.value);
            var7 = false;
         } finally {
            if (var7) {
               ;
            }
         }
      }
   }

   static final class Entry<Y> {
      final int size;
      final Y value;

      Entry(Y var1, int var2) {
         this.value = var1;
         this.size = var2;
      }
   }
}
