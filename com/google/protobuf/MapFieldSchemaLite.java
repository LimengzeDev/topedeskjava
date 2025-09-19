package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

class MapFieldSchemaLite implements MapFieldSchema {
   private static <K, V> int getSerializedSizeLite(int var0, Object var1, Object var2) {
      MapFieldLite var5 = (MapFieldLite)var1;
      MapEntryLite var6 = (MapEntryLite)var2;
      boolean var4 = var5.isEmpty();
      int var3 = 0;
      if (var4) {
         return 0;
      } else {
         Map.Entry var7;
         for(Iterator var8 = var5.entrySet().iterator(); var8.hasNext(); var3 += var6.computeMessageSize(var0, var7.getKey(), var7.getValue())) {
            var7 = (Map.Entry)var8.next();
         }

         return var3;
      }
   }

   private static <K, V> MapFieldLite<K, V> mergeFromLite(Object var0, Object var1) {
      MapFieldLite var2 = (MapFieldLite)var0;
      MapFieldLite var4 = (MapFieldLite)var1;
      MapFieldLite var3 = var2;
      if (!var4.isEmpty()) {
         var3 = var2;
         if (!var2.isMutable()) {
            var3 = var2.mutableCopy();
         }

         var3.mergeFrom(var4);
      }

      return var3;
   }

   public Map<?, ?> forMapData(Object var1) {
      return (MapFieldLite)var1;
   }

   public MapEntryLite.Metadata<?, ?> forMapMetadata(Object var1) {
      return ((MapEntryLite)var1).getMetadata();
   }

   public Map<?, ?> forMutableMapData(Object var1) {
      return (MapFieldLite)var1;
   }

   public int getSerializedSize(int var1, Object var2, Object var3) {
      return getSerializedSizeLite(var1, var2, var3);
   }

   public boolean isImmutable(Object var1) {
      return ((MapFieldLite)var1).isMutable() ^ true;
   }

   public Object mergeFrom(Object var1, Object var2) {
      return mergeFromLite(var1, var2);
   }

   public Object newMapField(Object var1) {
      return MapFieldLite.emptyMapField().mutableCopy();
   }

   public Object toImmutable(Object var1) {
      ((MapFieldLite)var1).makeImmutable();
      return var1;
   }
}
