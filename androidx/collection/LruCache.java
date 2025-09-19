package androidx.collection;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class LruCache<K, V> {
   private int createCount;
   private int evictionCount;
   private int hitCount;
   private final LinkedHashMap<K, V> map;
   private int maxSize;
   private int missCount;
   private int putCount;
   private int size;

   public LruCache(int var1) {
      if (var1 > 0) {
         this.maxSize = var1;
         this.map = new LinkedHashMap(0, 0.75F, true);
      } else {
         throw new IllegalArgumentException("maxSize <= 0");
      }
   }

   private int safeSizeOf(K var1, V var2) {
      int var3 = this.sizeOf(var1, var2);
      if (var3 >= 0) {
         return var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Negative size: ");
         var4.append(var1);
         var4.append("=");
         var4.append(var2);
         throw new IllegalStateException(var4.toString());
      }
   }

   protected V create(K var1) {
      return null;
   }

   public final int createCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.createCount;
      } finally {
         ;
      }

      return var1;
   }

   protected void entryRemoved(boolean var1, K var2, V var3, V var4) {
   }

   public final void evictAll() {
      this.trimToSize(-1);
   }

   public final int evictionCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.evictionCount;
      } finally {
         ;
      }

      return var1;
   }

   public final V get(K var1) {
      Objects.requireNonNull(var1, "key == null");
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      Throwable var94;
      label805: {
         Object var2;
         try {
            var2 = this.map.get(var1);
         } catch (Throwable var93) {
            var10000 = var93;
            var10001 = false;
            break label805;
         }

         if (var2 != null) {
            label798:
            try {
               ++this.hitCount;
               return var2;
            } catch (Throwable var91) {
               var10000 = var91;
               var10001 = false;
               break label798;
            }
         } else {
            label809: {
               try {
                  ++this.missCount;
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label809;
               }

               var2 = this.create(var1);
               if (var2 == null) {
                  return null;
               }

               synchronized(this){}

               Object var3;
               label810: {
                  label811: {
                     try {
                        ++this.createCount;
                        var3 = this.map.put(var1, var2);
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break label811;
                     }

                     if (var3 != null) {
                        try {
                           this.map.put(var1, var3);
                        } catch (Throwable var89) {
                           var10000 = var89;
                           var10001 = false;
                           break label811;
                        }
                     } else {
                        try {
                           this.size += this.safeSizeOf(var1, var2);
                        } catch (Throwable var88) {
                           var10000 = var88;
                           var10001 = false;
                           break label811;
                        }
                     }

                     label781:
                     try {
                        break label810;
                     } catch (Throwable var87) {
                        var10000 = var87;
                        var10001 = false;
                        break label781;
                     }
                  }

                  while(true) {
                     var94 = var10000;

                     try {
                        throw var94;
                     } catch (Throwable var86) {
                        var10000 = var86;
                        var10001 = false;
                        continue;
                     }
                  }
               }

               if (var3 != null) {
                  this.entryRemoved(false, var1, var2, var3);
                  return var3;
               }

               this.trimToSize(this.maxSize);
               return var2;
            }
         }
      }

      while(true) {
         var94 = var10000;

         try {
            throw var94;
         } catch (Throwable var85) {
            var10000 = var85;
            var10001 = false;
            continue;
         }
      }
   }

   public final int hitCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.hitCount;
      } finally {
         ;
      }

      return var1;
   }

   public final int maxSize() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.maxSize;
      } finally {
         ;
      }

      return var1;
   }

   public final int missCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.missCount;
      } finally {
         ;
      }

      return var1;
   }

   public final V put(K var1, V var2) {
      if (var1 != null && var2 != null) {
         synchronized(this){}

         Object var3;
         label239: {
            Throwable var10000;
            boolean var10001;
            label240: {
               try {
                  ++this.putCount;
                  this.size += this.safeSizeOf(var1, var2);
                  var3 = this.map.put(var1, var2);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label240;
               }

               if (var3 != null) {
                  try {
                     this.size -= this.safeSizeOf(var1, var3);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label240;
                  }
               }

               label224:
               try {
                  break label239;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label224;
               }
            }

            while(true) {
               Throwable var24 = var10000;

               try {
                  throw var24;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  continue;
               }
            }
         }

         if (var3 != null) {
            this.entryRemoved(false, var1, var3, var2);
         }

         this.trimToSize(this.maxSize);
         return var3;
      } else {
         throw new NullPointerException("key == null || value == null");
      }
   }

   public final int putCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.putCount;
      } finally {
         ;
      }

      return var1;
   }

   public final V remove(K var1) {
      Objects.requireNonNull(var1, "key == null");
      synchronized(this){}

      Object var2;
      label209: {
         Throwable var10000;
         boolean var10001;
         label210: {
            try {
               var2 = this.map.remove(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label210;
            }

            if (var2 != null) {
               try {
                  this.size -= this.safeSizeOf(var1, var2);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label210;
               }
            }

            label197:
            try {
               break label209;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label197;
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      if (var2 != null) {
         this.entryRemoved(false, var1, var2, (Object)null);
      }

      return var2;
   }

   public void resize(int param1) {
      // $FF: Couldn't be decompiled
   }

   public final int size() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.size;
      } finally {
         ;
      }

      return var1;
   }

   protected int sizeOf(K var1, V var2) {
      return 1;
   }

   public final Map<K, V> snapshot() {
      synchronized(this){}

      LinkedHashMap var1;
      try {
         var1 = new LinkedHashMap(this.map);
      } finally {
         ;
      }

      return var1;
   }

   public final String toString() {
      synchronized(this){}

      Throwable var10000;
      label128: {
         int var1;
         boolean var10001;
         int var2;
         try {
            var1 = this.hitCount;
            var2 = this.missCount + var1;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label128;
         }

         if (var2 != 0) {
            try {
               var1 = var1 * 100 / var2;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label128;
            }
         } else {
            var1 = 0;
         }

         label115:
         try {
            String var16 = String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", this.maxSize, this.hitCount, this.missCount, var1);
            return var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label115;
         }
      }

      Throwable var3 = var10000;
      throw var3;
   }

   public void trimToSize(int var1) {
      while(true) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label443: {
            label448: {
               try {
                  if (this.size < 0 || this.map.isEmpty() && this.size != 0) {
                     break label448;
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label443;
               }

               label450: {
                  try {
                     if (this.size > var1 && !this.map.isEmpty()) {
                        break label450;
                     }
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label443;
                  }

                  try {
                     return;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label443;
                  }
               }

               Object var2;
               Object var48;
               try {
                  Map.Entry var3 = (Map.Entry)this.map.entrySet().iterator().next();
                  var2 = var3.getKey();
                  var48 = var3.getValue();
                  this.map.remove(var2);
                  this.size -= this.safeSizeOf(var2, var48);
                  ++this.evictionCount;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label443;
               }

               this.entryRemoved(true, var2, var48, (Object)null);
               continue;
            }

            label432:
            try {
               StringBuilder var49 = new StringBuilder();
               var49.append(this.getClass().getName());
               var49.append(".sizeOf() is reporting inconsistent results!");
               IllegalStateException var47 = new IllegalStateException(var49.toString());
               throw var47;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label432;
            }
         }

         while(true) {
            Throwable var46 = var10000;

            try {
               throw var46;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               continue;
            }
         }
      }
   }
}
