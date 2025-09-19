package com.bumptech.glide.load.engine.prefill;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class PreFillQueue {
   private final Map<PreFillType, Integer> bitmapsPerType;
   private int bitmapsRemaining;
   private int keyIndex;
   private final List<PreFillType> keyList;

   public PreFillQueue(Map<PreFillType, Integer> var1) {
      this.bitmapsPerType = var1;
      this.keyList = new ArrayList(var1.keySet());

      Integer var3;
      for(Iterator var2 = var1.values().iterator(); var2.hasNext(); this.bitmapsRemaining += var3) {
         var3 = (Integer)var2.next();
      }

   }

   public int getSize() {
      return this.bitmapsRemaining;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.bitmapsRemaining == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public PreFillType remove() {
      PreFillType var2 = (PreFillType)this.keyList.get(this.keyIndex);
      Integer var3 = (Integer)this.bitmapsPerType.get(var2);
      if (var3 == 1) {
         this.bitmapsPerType.remove(var2);
         this.keyList.remove(this.keyIndex);
      } else {
         this.bitmapsPerType.put(var2, var3 - 1);
      }

      --this.bitmapsRemaining;
      int var1;
      if (this.keyList.isEmpty()) {
         var1 = 0;
      } else {
         var1 = (this.keyIndex + 1) % this.keyList.size();
      }

      this.keyIndex = var1;
      return var2;
   }
}
