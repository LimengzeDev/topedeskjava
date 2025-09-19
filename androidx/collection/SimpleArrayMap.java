package androidx.collection;

import java.util.ConcurrentModificationException;
import java.util.Map;

public class SimpleArrayMap<K, V> {
   private static final int BASE_SIZE = 4;
   private static final int CACHE_SIZE = 10;
   private static final boolean CONCURRENT_MODIFICATION_EXCEPTIONS = true;
   private static final boolean DEBUG = false;
   private static final String TAG = "ArrayMap";
   static Object[] mBaseCache;
   static int mBaseCacheSize;
   static Object[] mTwiceBaseCache;
   static int mTwiceBaseCacheSize;
   Object[] mArray;
   int[] mHashes;
   int mSize;

   public SimpleArrayMap() {
      this.mHashes = ContainerHelpers.EMPTY_INTS;
      this.mArray = ContainerHelpers.EMPTY_OBJECTS;
      this.mSize = 0;
   }

   public SimpleArrayMap(int var1) {
      if (var1 == 0) {
         this.mHashes = ContainerHelpers.EMPTY_INTS;
         this.mArray = ContainerHelpers.EMPTY_OBJECTS;
      } else {
         this.allocArrays(var1);
      }

      this.mSize = 0;
   }

   public SimpleArrayMap(SimpleArrayMap<K, V> var1) {
      this();
      if (var1 != null) {
         this.putAll(var1);
      }

   }

   private void allocArrays(int var1) {
      Throwable var10000;
      boolean var10001;
      Throwable var114;
      label952: {
         Class var2 = SimpleArrayMap.class;
         Object[] var3;
         if (var1 == 8) {
            synchronized(var2){}

            try {
               var3 = mTwiceBaseCache;
            } catch (Throwable var111) {
               var10000 = var111;
               var10001 = false;
               break label952;
            }

            if (var3 != null) {
               try {
                  this.mArray = var3;
                  mTwiceBaseCache = (Object[])var3[0];
                  this.mHashes = (int[])var3[1];
               } catch (Throwable var107) {
                  var10000 = var107;
                  var10001 = false;
                  break label952;
               }

               var3[1] = null;
               var3[0] = null;

               try {
                  --mTwiceBaseCacheSize;
                  return;
               } catch (Throwable var106) {
                  var10000 = var106;
                  var10001 = false;
                  break label952;
               }
            }

            try {
               ;
            } catch (Throwable var110) {
               var10000 = var110;
               var10001 = false;
               break label952;
            }
         } else if (var1 == 4) {
            label951: {
               synchronized(var2){}

               label937: {
                  try {
                     var3 = mBaseCache;
                  } catch (Throwable var113) {
                     var10000 = var113;
                     var10001 = false;
                     break label937;
                  }

                  if (var3 != null) {
                     label949: {
                        try {
                           this.mArray = var3;
                           mBaseCache = (Object[])var3[0];
                           this.mHashes = (int[])var3[1];
                        } catch (Throwable var109) {
                           var10000 = var109;
                           var10001 = false;
                           break label949;
                        }

                        var3[1] = null;
                        var3[0] = null;

                        label917:
                        try {
                           --mBaseCacheSize;
                           return;
                        } catch (Throwable var108) {
                           var10000 = var108;
                           var10001 = false;
                           break label917;
                        }
                     }
                  } else {
                     label933:
                     try {
                        break label951;
                     } catch (Throwable var112) {
                        var10000 = var112;
                        var10001 = false;
                        break label933;
                     }
                  }
               }

               while(true) {
                  var114 = var10000;

                  try {
                     throw var114;
                  } catch (Throwable var105) {
                     var10000 = var105;
                     var10001 = false;
                     continue;
                  }
               }
            }
         }

         this.mHashes = new int[var1];
         this.mArray = new Object[var1 << 1];
         return;
      }

      while(true) {
         var114 = var10000;

         try {
            throw var114;
         } catch (Throwable var104) {
            var10000 = var104;
            var10001 = false;
            continue;
         }
      }
   }

   private static int binarySearchHashes(int[] var0, int var1, int var2) {
      try {
         var1 = ContainerHelpers.binarySearch(var0, var1, var2);
         return var1;
      } catch (ArrayIndexOutOfBoundsException var3) {
         throw new ConcurrentModificationException();
      }
   }

   private static void freeArrays(int[] var0, Object[] var1, int var2) {
      Class var3 = SimpleArrayMap.class;
      Throwable var76;
      Throwable var10000;
      boolean var10001;
      if (var0.length == 8) {
         synchronized(var3){}

         label811: {
            label838: {
               try {
                  if (mTwiceBaseCacheSize >= 10) {
                     break label838;
                  }

                  var1[0] = mTwiceBaseCache;
               } catch (Throwable var72) {
                  var10000 = var72;
                  var10001 = false;
                  break label811;
               }

               var1[1] = var0;
               var2 = (var2 << 1) - 1;

               while(true) {
                  if (var2 < 2) {
                     try {
                        mTwiceBaseCache = var1;
                        ++mTwiceBaseCacheSize;
                        break;
                     } catch (Throwable var71) {
                        var10000 = var71;
                        var10001 = false;
                        break label811;
                     }
                  }

                  var1[var2] = null;
                  --var2;
               }
            }

            label798:
            try {
               return;
            } catch (Throwable var70) {
               var10000 = var70;
               var10001 = false;
               break label798;
            }
         }

         while(true) {
            var76 = var10000;

            try {
               throw var76;
            } catch (Throwable var68) {
               var10000 = var68;
               var10001 = false;
               continue;
            }
         }
      } else if (var0.length == 4) {
         synchronized(var3){}

         label829: {
            label839: {
               try {
                  if (mBaseCacheSize >= 10) {
                     break label839;
                  }

                  var1[0] = mBaseCache;
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break label829;
               }

               var1[1] = var0;
               var2 = (var2 << 1) - 1;

               while(true) {
                  if (var2 < 2) {
                     try {
                        mBaseCache = var1;
                        ++mBaseCacheSize;
                        break;
                     } catch (Throwable var74) {
                        var10000 = var74;
                        var10001 = false;
                        break label829;
                     }
                  }

                  var1[var2] = null;
                  --var2;
               }
            }

            label816:
            try {
               return;
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label816;
            }
         }

         while(true) {
            var76 = var10000;

            try {
               throw var76;
            } catch (Throwable var69) {
               var10000 = var69;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void clear() {
      int var1 = this.mSize;
      if (var1 > 0) {
         int[] var3 = this.mHashes;
         Object[] var2 = this.mArray;
         this.mHashes = ContainerHelpers.EMPTY_INTS;
         this.mArray = ContainerHelpers.EMPTY_OBJECTS;
         this.mSize = 0;
         freeArrays(var3, var2, var1);
      }

      if (this.mSize > 0) {
         throw new ConcurrentModificationException();
      }
   }

   public boolean containsKey(Object var1) {
      boolean var2;
      if (this.indexOfKey(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean containsValue(Object var1) {
      boolean var2;
      if (this.indexOfValue(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void ensureCapacity(int var1) {
      int var2 = this.mSize;
      int[] var3 = this.mHashes;
      if (var3.length < var1) {
         Object[] var4 = this.mArray;
         this.allocArrays(var1);
         if (this.mSize > 0) {
            System.arraycopy(var3, 0, this.mHashes, 0, var2);
            System.arraycopy(var4, 0, this.mArray, 0, var2 << 1);
         }

         freeArrays(var3, var4, var2);
      }

      if (this.mSize != var2) {
         throw new ConcurrentModificationException();
      }
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         boolean var10001;
         int var2;
         boolean var3;
         Object var6;
         if (var1 instanceof SimpleArrayMap) {
            SimpleArrayMap var13 = (SimpleArrayMap)var1;
            if (this.size() != var13.size()) {
               return false;
            } else {
               var2 = 0;

               while(true) {
                  Object var14;
                  try {
                     if (var2 >= this.mSize) {
                        return true;
                     }

                     var1 = this.keyAt(var2);
                     var14 = this.valueAt(var2);
                     var6 = var13.get(var1);
                  } catch (ClassCastException | NullPointerException var9) {
                     var10001 = false;
                     break;
                  }

                  if (var14 == null) {
                     label67: {
                        if (var6 == null) {
                           try {
                              if (var13.containsKey(var1)) {
                                 break label67;
                              }
                           } catch (ClassCastException | NullPointerException var8) {
                              var10001 = false;
                              break;
                           }
                        }

                        return false;
                     }
                  } else {
                     try {
                        var3 = var14.equals(var6);
                     } catch (ClassCastException | NullPointerException var7) {
                        var10001 = false;
                        break;
                     }

                     if (!var3) {
                        return false;
                     }
                  }

                  ++var2;
               }

               return false;
            }
         } else {
            if (var1 instanceof Map) {
               Map var5 = (Map)var1;
               if (this.size() != var5.size()) {
                  return false;
               }

               var2 = 0;

               while(true) {
                  Object var4;
                  try {
                     if (var2 >= this.mSize) {
                        return true;
                     }

                     var6 = this.keyAt(var2);
                     var1 = this.valueAt(var2);
                     var4 = var5.get(var6);
                  } catch (ClassCastException | NullPointerException var12) {
                     var10001 = false;
                     break;
                  }

                  if (var1 == null) {
                     label91: {
                        if (var4 == null) {
                           try {
                              if (var5.containsKey(var6)) {
                                 break label91;
                              }
                           } catch (ClassCastException | NullPointerException var11) {
                              var10001 = false;
                              break;
                           }
                        }

                        return false;
                     }
                  } else {
                     try {
                        var3 = var1.equals(var4);
                     } catch (ClassCastException | NullPointerException var10) {
                        var10001 = false;
                        break;
                     }

                     if (!var3) {
                        return false;
                     }
                  }

                  ++var2;
               }
            }

            return false;
         }
      }
   }

   public V get(Object var1) {
      return this.getOrDefault(var1, (Object)null);
   }

   public V getOrDefault(Object var1, V var2) {
      int var3 = this.indexOfKey(var1);
      if (var3 >= 0) {
         var2 = this.mArray[(var3 << 1) + 1];
      }

      return var2;
   }

   public int hashCode() {
      int[] var7 = this.mHashes;
      Object[] var8 = this.mArray;
      int var5 = this.mSize;
      int var1 = 1;
      int var3 = 0;

      int var2;
      for(var2 = 0; var3 < var5; var1 += 2) {
         Object var9 = var8[var1];
         int var6 = var7[var3];
         int var4;
         if (var9 == null) {
            var4 = 0;
         } else {
            var4 = var9.hashCode();
         }

         var2 += var4 ^ var6;
         ++var3;
      }

      return var2;
   }

   int indexOf(Object var1, int var2) {
      int var5 = this.mSize;
      if (var5 == 0) {
         return -1;
      } else {
         int var4 = binarySearchHashes(this.mHashes, var5, var2);
         if (var4 < 0) {
            return var4;
         } else if (var1.equals(this.mArray[var4 << 1])) {
            return var4;
         } else {
            int var3;
            for(var3 = var4 + 1; var3 < var5 && this.mHashes[var3] == var2; ++var3) {
               if (var1.equals(this.mArray[var3 << 1])) {
                  return var3;
               }
            }

            --var4;

            while(var4 >= 0 && this.mHashes[var4] == var2) {
               if (var1.equals(this.mArray[var4 << 1])) {
                  return var4;
               }

               --var4;
            }

            return ~var3;
         }
      }
   }

   public int indexOfKey(Object var1) {
      int var2;
      if (var1 == null) {
         var2 = this.indexOfNull();
      } else {
         var2 = this.indexOf(var1, var1.hashCode());
      }

      return var2;
   }

   int indexOfNull() {
      int var2 = this.mSize;
      if (var2 == 0) {
         return -1;
      } else {
         int var3 = binarySearchHashes(this.mHashes, var2, 0);
         if (var3 < 0) {
            return var3;
         } else if (this.mArray[var3 << 1] == null) {
            return var3;
         } else {
            int var1;
            for(var1 = var3 + 1; var1 < var2 && this.mHashes[var1] == 0; ++var1) {
               if (this.mArray[var1 << 1] == null) {
                  return var1;
               }
            }

            for(var2 = var3 - 1; var2 >= 0 && this.mHashes[var2] == 0; --var2) {
               if (this.mArray[var2 << 1] == null) {
                  return var2;
               }
            }

            return ~var1;
         }
      }
   }

   int indexOfValue(Object var1) {
      int var3 = this.mSize * 2;
      Object[] var4 = this.mArray;
      int var2;
      if (var1 == null) {
         for(var2 = 1; var2 < var3; var2 += 2) {
            if (var4[var2] == null) {
               return var2 >> 1;
            }
         }
      } else {
         for(var2 = 1; var2 < var3; var2 += 2) {
            if (var1.equals(var4[var2])) {
               return var2 >> 1;
            }
         }
      }

      return -1;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.mSize <= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public K keyAt(int var1) {
      return this.mArray[var1 << 1];
   }

   public V put(K var1, V var2) {
      int var5 = this.mSize;
      int var3;
      int var4;
      if (var1 == null) {
         var3 = this.indexOfNull();
         var4 = 0;
      } else {
         var4 = var1.hashCode();
         var3 = this.indexOf(var1, var4);
      }

      if (var3 >= 0) {
         var3 = (var3 << 1) + 1;
         Object[] var10 = this.mArray;
         Object var12 = var10[var3];
         var10[var3] = var2;
         return var12;
      } else {
         int var6 = ~var3;
         int[] var9 = this.mHashes;
         Object[] var7;
         if (var5 >= var9.length) {
            var3 = 4;
            if (var5 >= 8) {
               var3 = (var5 >> 1) + var5;
            } else if (var5 >= 4) {
               var3 = 8;
            }

            var7 = this.mArray;
            this.allocArrays(var3);
            if (var5 != this.mSize) {
               throw new ConcurrentModificationException();
            }

            int[] var8 = this.mHashes;
            if (var8.length > 0) {
               System.arraycopy(var9, 0, var8, 0, var9.length);
               System.arraycopy(var7, 0, this.mArray, 0, var7.length);
            }

            freeArrays(var9, var7, var5);
         }

         int[] var11;
         if (var6 < var5) {
            var11 = this.mHashes;
            var3 = var6 + 1;
            System.arraycopy(var11, var6, var11, var3, var5 - var6);
            var7 = this.mArray;
            System.arraycopy(var7, var6 << 1, var7, var3 << 1, this.mSize - var6 << 1);
         }

         var3 = this.mSize;
         if (var5 == var3) {
            var11 = this.mHashes;
            if (var6 < var11.length) {
               var11[var6] = var4;
               var7 = this.mArray;
               var4 = var6 << 1;
               var7[var4] = var1;
               var7[var4 + 1] = var2;
               this.mSize = var3 + 1;
               return null;
            }
         }

         throw new ConcurrentModificationException();
      }
   }

   public void putAll(SimpleArrayMap<? extends K, ? extends V> var1) {
      int var3 = var1.mSize;
      this.ensureCapacity(this.mSize + var3);
      int var4 = this.mSize;
      int var2 = 0;
      if (var4 == 0) {
         if (var3 > 0) {
            System.arraycopy(var1.mHashes, 0, this.mHashes, 0, var3);
            System.arraycopy(var1.mArray, 0, this.mArray, 0, var3 << 1);
            this.mSize = var3;
         }
      } else {
         while(var2 < var3) {
            this.put(var1.keyAt(var2), var1.valueAt(var2));
            ++var2;
         }
      }

   }

   public V putIfAbsent(K var1, V var2) {
      Object var4 = this.get(var1);
      Object var3 = var4;
      if (var4 == null) {
         var3 = this.put(var1, var2);
      }

      return var3;
   }

   public V remove(Object var1) {
      int var2 = this.indexOfKey(var1);
      return var2 >= 0 ? this.removeAt(var2) : null;
   }

   public boolean remove(Object var1, Object var2) {
      int var3 = this.indexOfKey(var1);
      if (var3 >= 0) {
         var1 = this.valueAt(var3);
         if (var2 == var1 || var2 != null && var2.equals(var1)) {
            this.removeAt(var3);
            return true;
         }
      }

      return false;
   }

   public V removeAt(int var1) {
      Object[] var9 = this.mArray;
      int var5 = var1 << 1;
      Object var7 = var9[var5 + 1];
      int var4 = this.mSize;
      int var2 = 0;
      if (var4 <= 1) {
         freeArrays(this.mHashes, var9, var4);
         this.mHashes = ContainerHelpers.EMPTY_INTS;
         this.mArray = ContainerHelpers.EMPTY_OBJECTS;
         var1 = var2;
      } else {
         int var3 = var4 - 1;
         int[] var8 = this.mHashes;
         int var6 = var8.length;
         var2 = 8;
         if (var6 > 8 && var4 < var8.length / 3) {
            if (var4 > 8) {
               var2 = var4 + (var4 >> 1);
            }

            this.allocArrays(var2);
            if (var4 != this.mSize) {
               throw new ConcurrentModificationException();
            }

            if (var1 > 0) {
               System.arraycopy(var8, 0, this.mHashes, 0, var1);
               System.arraycopy(var9, 0, this.mArray, 0, var5);
            }

            if (var1 < var3) {
               var2 = var1 + 1;
               int[] var10 = this.mHashes;
               var6 = var3 - var1;
               System.arraycopy(var8, var2, var10, var1, var6);
               System.arraycopy(var9, var2 << 1, this.mArray, var5, var6 << 1);
            }
         } else {
            Object[] var11;
            if (var1 < var3) {
               var6 = var1 + 1;
               var2 = var3 - var1;
               System.arraycopy(var8, var6, var8, var1, var2);
               var11 = this.mArray;
               System.arraycopy(var11, var6 << 1, var11, var5, var2 << 1);
            }

            var11 = this.mArray;
            var1 = var3 << 1;
            var11[var1] = null;
            var11[var1 + 1] = null;
         }

         var1 = var3;
      }

      if (var4 == this.mSize) {
         this.mSize = var1;
         return var7;
      } else {
         throw new ConcurrentModificationException();
      }
   }

   public V replace(K var1, V var2) {
      int var3 = this.indexOfKey(var1);
      return var3 >= 0 ? this.setValueAt(var3, var2) : null;
   }

   public boolean replace(K var1, V var2, V var3) {
      int var4 = this.indexOfKey(var1);
      if (var4 >= 0) {
         var1 = this.valueAt(var4);
         if (var1 == var2 || var2 != null && var2.equals(var1)) {
            this.setValueAt(var4, var3);
            return true;
         }
      }

      return false;
   }

   public V setValueAt(int var1, V var2) {
      var1 = (var1 << 1) + 1;
      Object[] var3 = this.mArray;
      Object var4 = var3[var1];
      var3[var1] = var2;
      return var4;
   }

   public int size() {
      return this.mSize;
   }

   public String toString() {
      if (this.isEmpty()) {
         return "{}";
      } else {
         StringBuilder var2 = new StringBuilder(this.mSize * 28);
         var2.append('{');

         for(int var1 = 0; var1 < this.mSize; ++var1) {
            if (var1 > 0) {
               var2.append(", ");
            }

            Object var3 = this.keyAt(var1);
            if (var3 != this) {
               var2.append(var3);
            } else {
               var2.append("(this Map)");
            }

            var2.append('=');
            var3 = this.valueAt(var1);
            if (var3 != this) {
               var2.append(var3);
            } else {
               var2.append("(this Map)");
            }
         }

         var2.append('}');
         return var2.toString();
      }
   }

   public V valueAt(int var1) {
      return this.mArray[(var1 << 1) + 1];
   }
}
