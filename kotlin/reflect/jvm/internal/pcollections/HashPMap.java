package kotlin.reflect.jvm.internal.pcollections;

public final class HashPMap<K, V> {
   private static final HashPMap<Object, Object> EMPTY = new HashPMap(IntTreePMap.empty(), 0);
   private final IntTreePMap<ConsPStack<MapEntry<K, V>>> intMap;
   private final int size;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[]{"kotlin/reflect/jvm/internal/pcollections/HashPMap", null};
      if (var0 != 1) {
         var1[1] = "empty";
      } else {
         var1[1] = "minus";
      }

      throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", var1));
   }

   private HashPMap(IntTreePMap<ConsPStack<MapEntry<K, V>>> var1, int var2) {
      this.intMap = var1;
      this.size = var2;
   }

   public static <K, V> HashPMap<K, V> empty() {
      HashPMap var0 = EMPTY;
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return var0;
   }

   private ConsPStack<MapEntry<K, V>> getEntries(int var1) {
      ConsPStack var3 = (ConsPStack)this.intMap.get(var1);
      ConsPStack var2 = var3;
      if (var3 == null) {
         var2 = ConsPStack.empty();
      }

      return var2;
   }

   private static <K, V> int keyIndexIn(ConsPStack<MapEntry<K, V>> var0, Object var1) {
      for(int var2 = 0; var0 != null && var0.size() > 0; ++var2) {
         if (((MapEntry)var0.first).key.equals(var1)) {
            return var2;
         }

         var0 = var0.rest;
      }

      return -1;
   }

   public boolean containsKey(Object var1) {
      boolean var2;
      if (keyIndexIn(this.getEntries(var1.hashCode()), var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public V get(Object var1) {
      for(ConsPStack var2 = this.getEntries(var1.hashCode()); var2 != null && var2.size() > 0; var2 = var2.rest) {
         MapEntry var3 = (MapEntry)var2.first;
         if (var3.key.equals(var1)) {
            return var3.value;
         }
      }

      return null;
   }

   public HashPMap<K, V> minus(Object var1) {
      ConsPStack var3 = this.getEntries(var1.hashCode());
      int var2 = keyIndexIn(var3, var1);
      if (var2 == -1) {
         return this;
      } else {
         var3 = var3.minus(var2);
         return var3.size() == 0 ? new HashPMap(this.intMap.minus(var1.hashCode()), this.size - 1) : new HashPMap(this.intMap.plus(var1.hashCode(), var3), this.size - 1);
      }
   }

   public HashPMap<K, V> plus(K var1, V var2) {
      ConsPStack var6 = this.getEntries(var1.hashCode());
      int var4 = var6.size();
      int var3 = keyIndexIn(var6, var1);
      ConsPStack var5 = var6;
      if (var3 != -1) {
         var5 = var6.minus(var3);
      }

      ConsPStack var7 = var5.plus(new MapEntry(var1, var2));
      return new HashPMap(this.intMap.plus(var1.hashCode(), var7), this.size - var4 + var7.size());
   }

   public int size() {
      return this.size;
   }
}
