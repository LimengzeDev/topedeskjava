package com.airbnb.lottie;

import android.util.Log;
import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import com.airbnb.lottie.utils.MeanCalculator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PerformanceTracker {
   private boolean enabled = false;
   private final Comparator<Pair<String, Float>> floatComparator = new Comparator<Pair<String, Float>>(this) {
      final PerformanceTracker this$0;

      {
         this.this$0 = var1;
      }

      public int compare(Pair<String, Float> var1, Pair<String, Float> var2) {
         float var4 = (Float)var1.second;
         float var3 = (Float)var2.second;
         if (var3 > var4) {
            return 1;
         } else {
            return var4 > var3 ? -1 : 0;
         }
      }
   };
   private final Set<FrameListener> frameListeners = new ArraySet();
   private final Map<String, MeanCalculator> layerRenderTimes = new HashMap();

   public void addFrameListener(FrameListener var1) {
      this.frameListeners.add(var1);
   }

   public void clearRenderTimes() {
      this.layerRenderTimes.clear();
   }

   public List<Pair<String, Float>> getSortedRenderTimes() {
      if (!this.enabled) {
         return Collections.emptyList();
      } else {
         ArrayList var1 = new ArrayList(this.layerRenderTimes.size());
         Iterator var2 = this.layerRenderTimes.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            var1.add(new Pair((String)var3.getKey(), ((MeanCalculator)var3.getValue()).getMean()));
         }

         Collections.sort(var1, this.floatComparator);
         return var1;
      }
   }

   public void logRenderTimes() {
      if (this.enabled) {
         List var3 = this.getSortedRenderTimes();
         Log.d("LOTTIE", "Render times:");

         for(int var1 = 0; var1 < var3.size(); ++var1) {
            Pair var2 = (Pair)var3.get(var1);
            Log.d("LOTTIE", String.format("\t\t%30s:%.2f", var2.first, var2.second));
         }

      }
   }

   public void recordRenderTime(String var1, float var2) {
      if (this.enabled) {
         MeanCalculator var4 = (MeanCalculator)this.layerRenderTimes.get(var1);
         MeanCalculator var3 = var4;
         if (var4 == null) {
            var3 = new MeanCalculator();
            this.layerRenderTimes.put(var1, var3);
         }

         var3.add(var2);
         if (var1.equals("__container")) {
            Iterator var5 = this.frameListeners.iterator();

            while(var5.hasNext()) {
               ((FrameListener)var5.next()).onFrameRendered(var2);
            }
         }

      }
   }

   public void removeFrameListener(FrameListener var1) {
      this.frameListeners.remove(var1);
   }

   void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public interface FrameListener {
      void onFrameRendered(float var1);
   }
}
