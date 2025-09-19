package com.sensorsdata.analytics.android.sdk.visual.snap;

import android.view.View;
import android.view.ViewGroup;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class Pathfinder {
   private static final String TAG = "SA.PathFinder";
   private final IntStack mIndexStack = new IntStack();

   private View findPrefixedMatch(PathElement var1, View var2, int var3) {
      int var4 = this.mIndexStack.read(var3);
      if (this.matches(var1, var2)) {
         this.mIndexStack.increment(var3);
         if (var1.index == -1 || var1.index == var4) {
            return var2;
         }
      }

      if (var1.prefix == 1 && var2 instanceof ViewGroup) {
         ViewGroup var7 = (ViewGroup)var2;
         int var5 = var7.getChildCount();

         for(var4 = 0; var4 < var5; ++var4) {
            View var6 = var7.getChildAt(var4);
            if (var6 != null) {
               var6 = this.findPrefixedMatch(var1, var6, var3);
               if (var6 != null) {
                  return var6;
               }
            }
         }
      }

      return null;
   }

   private void findTargetsInMatchedView(View var1, List<PathElement> var2, Accumulator var3) {
      if (var2.isEmpty()) {
         var3.accumulate(var1);
      } else if (this.mIndexStack.full()) {
         SALog.i("SA.PathFinder", "Path is too deep, there is no memory to perfrom the finding");
      } else if (var1 instanceof ViewGroup) {
         ViewGroup var7 = (ViewGroup)var1;
         int var4 = 0;
         PathElement var9 = (PathElement)var2.get(0);
         List var8 = var2.subList(1, var2.size());
         int var6 = var7.getChildCount();

         for(int var5 = this.mIndexStack.alloc(); var4 < var6; ++var4) {
            View var10 = this.findPrefixedMatch(var9, var7.getChildAt(var4), var5);
            if (var10 != null) {
               this.findTargetsInMatchedView(var10, var8, var3);
            }

            if (var9.index >= 0 && this.mIndexStack.read(var5) > var9.index) {
               break;
            }
         }

         this.mIndexStack.free();
      }
   }

   public static boolean hasClassName(Object var0, String var1) {
      for(Class var2 = var0.getClass(); var2.getCanonicalName() != null; var2 = var2.getSuperclass()) {
         if (var2.getCanonicalName().equals(var1)) {
            return true;
         }

         if (var2 == Object.class) {
            break;
         }
      }

      return false;
   }

   private boolean matches(PathElement var1, View var2) {
      String var4 = var1.viewClassName;
      boolean var3 = false;
      if (var4 != null && !hasClassName(var2, var1.viewClassName)) {
         return false;
      } else {
         if (-1 == var1.viewId || var2.getId() == var1.viewId) {
            var3 = true;
         }

         return var3;
      }
   }

   public void findTargetsInRoot(View var1, List<PathElement> var2, Accumulator var3) {
      if (!var2.isEmpty()) {
         if (this.mIndexStack.full()) {
            SALog.i("SA.PathFinder", "Path is too deep, there is no memory to perfrom the finding");
         } else {
            PathElement var4 = (PathElement)var2.get(0);
            var2 = var2.subList(1, var2.size());
            var1 = this.findPrefixedMatch(var4, var1, this.mIndexStack.alloc());
            this.mIndexStack.free();
            if (var1 != null) {
               this.findTargetsInMatchedView(var1, var2, var3);
            }

         }
      }
   }

   public interface Accumulator {
      void accumulate(View var1);
   }

   private static class IntStack {
      private static final int MAX_INDEX_STACK_SIZE = 256;
      private final int[] mStack = new int[256];
      private int mStackSize = 0;

      public IntStack() {
      }

      public int alloc() {
         int var1 = this.mStackSize++;
         this.mStack[var1] = 0;
         return var1;
      }

      public void free() {
         int var1 = this.mStackSize - 1;
         this.mStackSize = var1;
         if (var1 < 0) {
            throw new ArrayIndexOutOfBoundsException(this.mStackSize);
         }
      }

      public boolean full() {
         boolean var1;
         if (this.mStack.length == this.mStackSize) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void increment(int var1) {
         int[] var2 = this.mStack;
         int var10002 = var2[var1]++;
      }

      public int read(int var1) {
         return this.mStack[var1];
      }
   }

   public static class PathElement {
      public static final int SHORTEST_PREFIX = 1;
      public static final int ZERO_LENGTH_PREFIX = 0;
      public final int index;
      public final int prefix;
      public final String viewClassName;
      public final int viewId;

      public PathElement(int var1, String var2, int var3, int var4) {
         this.prefix = var1;
         this.viewClassName = var2;
         this.index = var3;
         this.viewId = var4;
      }

      public String toString() {
         JSONException var10000;
         label65: {
            JSONObject var2;
            boolean var10001;
            try {
               var2 = new JSONObject();
               if (this.prefix == 1) {
                  var2.put("prefix", "shortest");
               }
            } catch (JSONException var11) {
               var10000 = var11;
               var10001 = false;
               break label65;
            }

            String var3;
            try {
               var3 = this.viewClassName;
            } catch (JSONException var10) {
               var10000 = var10;
               var10001 = false;
               break label65;
            }

            if (var3 != null) {
               try {
                  var2.put("view_class", var3);
               } catch (JSONException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label65;
               }
            }

            int var1;
            try {
               var1 = this.index;
            } catch (JSONException var8) {
               var10000 = var8;
               var10001 = false;
               break label65;
            }

            if (var1 > -1) {
               try {
                  var2.put("index", var1);
               } catch (JSONException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label65;
               }
            }

            try {
               var1 = this.viewId;
            } catch (JSONException var6) {
               var10000 = var6;
               var10001 = false;
               break label65;
            }

            if (var1 > -1) {
               try {
                  var2.put("id", var1);
               } catch (JSONException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label65;
               }
            }

            try {
               String var13 = var2.toString();
               return var13;
            } catch (JSONException var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         JSONException var12 = var10000;
         throw new RuntimeException("Can't serialize PathElement to String", var12);
      }
   }
}
