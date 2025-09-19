package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
   private static final byte ABSENT = -1;
   private static final int BYTE_MASK = 255;
   private static final int BYTE_MAX_SIZE = 128;
   static final ImmutableMap<Object, Object> EMPTY = new RegularImmutableMap((Object)null, new Object[0], 0);
   private static final int SHORT_MASK = 65535;
   private static final int SHORT_MAX_SIZE = 32768;
   private static final long serialVersionUID = 0L;
   final transient Object[] alternatingKeysAndValues;
   private final transient Object hashTable;
   private final transient int size;

   private RegularImmutableMap(Object var1, Object[] var2, int var3) {
      this.hashTable = var1;
      this.alternatingKeysAndValues = var2;
      this.size = var3;
   }

   static <K, V> RegularImmutableMap<K, V> create(int var0, Object[] var1) {
      if (var0 == 0) {
         return (RegularImmutableMap)EMPTY;
      } else if (var0 == 1) {
         CollectPreconditions.checkEntryNotNull(var1[0], var1[1]);
         return new RegularImmutableMap((Object)null, var1, 1);
      } else {
         Preconditions.checkPositionIndex(var0, var1.length >> 1);
         return new RegularImmutableMap(createHashTable(var1, var0, ImmutableSet.chooseTableSize(var0), 0), var1, var0);
      }
   }

   static Object createHashTable(Object[] var0, int var1, int var2, int var3) {
      if (var1 == 1) {
         CollectPreconditions.checkEntryNotNull(var0[var3], var0[var3 ^ 1]);
         return null;
      } else {
         int var7 = var2 - 1;
         int var5 = 0;
         int var4 = 0;
         int var6 = 0;
         Object var8;
         if (var2 <= 128) {
            byte[] var13 = new byte[var2];
            Arrays.fill(var13, (byte)-1);

            for(var2 = var6; var2 < var1; ++var2) {
               var5 = var2 * 2 + var3;
               Object var12 = var0[var5];
               var8 = var0[var5 ^ 1];
               CollectPreconditions.checkEntryNotNull(var12, var8);
               var4 = Hashing.smear(var12.hashCode());

               while(true) {
                  var6 = var4 & var7;
                  var4 = var13[var6] & 255;
                  if (var4 == 255) {
                     var13[var6] = (byte)var5;
                     break;
                  }

                  if (var0[var4].equals(var12)) {
                     throw duplicateKeyException(var12, var8, var0, var4);
                  }

                  var4 = var6 + 1;
               }
            }

            return var13;
         } else {
            Object var10;
            if (var2 <= 32768) {
               short[] var11 = new short[var2];
               Arrays.fill(var11, (short)-1);

               for(var2 = var5; var2 < var1; ++var2) {
                  var5 = var2 * 2 + var3;
                  var10 = var0[var5];
                  var8 = var0[var5 ^ 1];
                  CollectPreconditions.checkEntryNotNull(var10, var8);
                  var4 = Hashing.smear(var10.hashCode());

                  while(true) {
                     var6 = var4 & var7;
                     var4 = var11[var6] & '\uffff';
                     if (var4 == 65535) {
                        var11[var6] = (short)var5;
                        break;
                     }

                     if (var0[var4].equals(var10)) {
                        throw duplicateKeyException(var10, var8, var0, var4);
                     }

                     var4 = var6 + 1;
                  }
               }

               return var11;
            } else {
               int[] var9 = new int[var2];
               Arrays.fill(var9, -1);

               for(var2 = var4; var2 < var1; ++var2) {
                  var5 = var2 * 2 + var3;
                  var8 = var0[var5];
                  var10 = var0[var5 ^ 1];
                  CollectPreconditions.checkEntryNotNull(var8, var10);
                  var4 = Hashing.smear(var8.hashCode());

                  while(true) {
                     var6 = var4 & var7;
                     var4 = var9[var6];
                     if (var4 == -1) {
                        var9[var6] = var5;
                        break;
                     }

                     if (var0[var4].equals(var8)) {
                        throw duplicateKeyException(var8, var10, var0, var4);
                     }

                     var4 = var6 + 1;
                  }
               }

               return var9;
            }
         }
      }
   }

   private static IllegalArgumentException duplicateKeyException(Object var0, Object var1, Object[] var2, int var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("Multiple entries with same key: ");
      var4.append(var0);
      var4.append("=");
      var4.append(var1);
      var4.append(" and ");
      var4.append(var2[var3]);
      var4.append("=");
      var4.append(var2[var3 ^ 1]);
      return new IllegalArgumentException(var4.toString());
   }

   static Object get(@NullableDecl Object var0, @NullableDecl Object[] var1, int var2, int var3, @NullableDecl Object var4) {
      Object var6 = null;
      if (var4 == null) {
         return null;
      } else if (var2 == 1) {
         var0 = var6;
         if (var1[var3].equals(var4)) {
            var0 = var1[var3 ^ 1];
         }

         return var0;
      } else if (var0 == null) {
         return null;
      } else {
         int var5;
         if (var0 instanceof byte[]) {
            byte[] var9 = (byte[])var0;
            var3 = var9.length;
            var2 = Hashing.smear(var4.hashCode());

            while(true) {
               var5 = var2 & var3 - 1;
               var2 = var9[var5] & 255;
               if (var2 == 255) {
                  return null;
               }

               if (var1[var2].equals(var4)) {
                  return var1[var2 ^ 1];
               }

               var2 = var5 + 1;
            }
         } else if (var0 instanceof short[]) {
            short[] var8 = (short[])var0;
            var3 = var8.length;
            var2 = Hashing.smear(var4.hashCode());

            while(true) {
               var2 &= var3 - 1;
               var5 = var8[var2] & '\uffff';
               if (var5 == 65535) {
                  return null;
               }

               if (var1[var5].equals(var4)) {
                  return var1[var5 ^ 1];
               }

               ++var2;
            }
         } else {
            int[] var7 = (int[])var0;
            var3 = var7.length;
            var2 = Hashing.smear(var4.hashCode());

            while(true) {
               var2 &= var3 - 1;
               var5 = var7[var2];
               if (var5 == -1) {
                  return null;
               }

               if (var1[var5].equals(var4)) {
                  return var1[var5 ^ 1];
               }

               ++var2;
            }
         }
      }
   }

   ImmutableSet<Map.Entry<K, V>> createEntrySet() {
      return new EntrySet(this, this.alternatingKeysAndValues, 0, this.size);
   }

   ImmutableSet<K> createKeySet() {
      return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.size));
   }

   ImmutableCollection<V> createValues() {
      return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.size);
   }

   @NullableDecl
   public V get(@NullableDecl Object var1) {
      return get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, var1);
   }

   boolean isPartialView() {
      return false;
   }

   public int size() {
      return this.size;
   }

   static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
      private final transient Object[] alternatingKeysAndValues;
      private final transient int keyOffset;
      private final transient ImmutableMap<K, V> map;
      private final transient int size;

      EntrySet(ImmutableMap<K, V> var1, Object[] var2, int var3, int var4) {
         this.map = var1;
         this.alternatingKeysAndValues = var2;
         this.keyOffset = var3;
         this.size = var4;
      }

      public boolean contains(Object var1) {
         boolean var4 = var1 instanceof Map.Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            Map.Entry var5 = (Map.Entry)var1;
            var1 = var5.getKey();
            Object var6 = var5.getValue();
            var2 = var3;
            if (var6 != null) {
               var2 = var3;
               if (var6.equals(this.map.get(var1))) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      int copyIntoArray(Object[] var1, int var2) {
         return this.asList().copyIntoArray(var1, var2);
      }

      ImmutableList<Map.Entry<K, V>> createAsList() {
         return new ImmutableList<Map.Entry<K, V>>(this) {
            final EntrySet this$0;

            {
               this.this$0 = var1;
            }

            public Map.Entry<K, V> get(int var1) {
               Preconditions.checkElementIndex(var1, this.this$0.size);
               Object[] var2 = this.this$0.alternatingKeysAndValues;
               var1 *= 2;
               return new AbstractMap.SimpleImmutableEntry(var2[this.this$0.keyOffset + var1], this.this$0.alternatingKeysAndValues[var1 + (this.this$0.keyOffset ^ 1)]);
            }

            public boolean isPartialView() {
               return true;
            }

            public int size() {
               return this.this$0.size;
            }
         };
      }

      boolean isPartialView() {
         return true;
      }

      public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
         return this.asList().iterator();
      }

      public int size() {
         return this.size;
      }
   }

   static final class KeySet<K> extends ImmutableSet<K> {
      private final transient ImmutableList<K> list;
      private final transient ImmutableMap<K, ?> map;

      KeySet(ImmutableMap<K, ?> var1, ImmutableList<K> var2) {
         this.map = var1;
         this.list = var2;
      }

      public ImmutableList<K> asList() {
         return this.list;
      }

      public boolean contains(@NullableDecl Object var1) {
         boolean var2;
         if (this.map.get(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      int copyIntoArray(Object[] var1, int var2) {
         return this.asList().copyIntoArray(var1, var2);
      }

      boolean isPartialView() {
         return true;
      }

      public UnmodifiableIterator<K> iterator() {
         return this.asList().iterator();
      }

      public int size() {
         return this.map.size();
      }
   }

   static final class KeysOrValuesAsList extends ImmutableList<Object> {
      private final transient Object[] alternatingKeysAndValues;
      private final transient int offset;
      private final transient int size;

      KeysOrValuesAsList(Object[] var1, int var2, int var3) {
         this.alternatingKeysAndValues = var1;
         this.offset = var2;
         this.size = var3;
      }

      public Object get(int var1) {
         Preconditions.checkElementIndex(var1, this.size);
         return this.alternatingKeysAndValues[var1 * 2 + this.offset];
      }

      boolean isPartialView() {
         return true;
      }

      public int size() {
         return this.size;
      }
   }
}
