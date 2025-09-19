package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

class MapFieldSchemaFull implements MapFieldSchema {
   private static <K, V> int getSerializedSizeFull(int var0, Object var1, Object var2) {
      int var3 = 0;
      if (var1 == null) {
         return 0;
      } else {
         Map var4 = ((MapField)var1).getMap();
         MapEntry var5 = (MapEntry)var2;
         if (var4.isEmpty()) {
            return 0;
         } else {
            Map.Entry var7;
            for(Iterator var6 = var4.entrySet().iterator(); var6.hasNext(); var3 += CodedOutputStream.computeTagSize(var0) + CodedOutputStream.computeLengthDelimitedFieldSize(MapEntryLite.computeSerializedSize(var5.getMetadata(), var7.getKey(), var7.getValue()))) {
               var7 = (Map.Entry)var6.next();
            }

            return var3;
         }
      }
   }

   private static <K, V> Object mergeFromFull(Object var0, Object var1) {
      MapField var2 = (MapField)var0;
      MapField var3 = (MapField)var1;
      if (!var2.isMutable()) {
         var2.copy();
      }

      var2.mergeFrom(var3);
      return var2;
   }

   public Map<?, ?> forMapData(Object var1) {
      return ((MapField)var1).getMap();
   }

   public MapEntryLite.Metadata<?, ?> forMapMetadata(Object var1) {
      return ((MapEntry)var1).getMetadata();
   }

   public Map<?, ?> forMutableMapData(Object var1) {
      return ((MapField)var1).getMutableMap();
   }

   public int getSerializedSize(int var1, Object var2, Object var3) {
      return getSerializedSizeFull(var1, var2, var3);
   }

   public boolean isImmutable(Object var1) {
      return ((MapField)var1).isMutable() ^ true;
   }

   public Object mergeFrom(Object var1, Object var2) {
      return mergeFromFull(var1, var2);
   }

   public Object newMapField(Object var1) {
      return MapField.newMapField((MapEntry)var1);
   }

   public Object toImmutable(Object var1) {
      ((MapField)var1).makeImmutable();
      return var1;
   }
}
