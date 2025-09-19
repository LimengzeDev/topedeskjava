package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.MergePathsContent;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.Logger;

public class MergePaths implements ContentModel {
   private final boolean hidden;
   private final MergePathsMode mode;
   private final String name;

   public MergePaths(String var1, MergePathsMode var2, boolean var3) {
      this.name = var1;
      this.mode = var2;
      this.hidden = var3;
   }

   public MergePathsMode getMode() {
      return this.mode;
   }

   public String getName() {
      return this.name;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   public Content toContent(LottieDrawable var1, BaseLayer var2) {
      if (!var1.enableMergePathsForKitKatAndAbove()) {
         Logger.warning("Animation contains merge paths but they are disabled.");
         return null;
      } else {
         return new MergePathsContent(this);
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MergePaths{mode=");
      var1.append(this.mode);
      var1.append('}');
      return var1.toString();
   }

   public static enum MergePathsMode {
      private static final MergePathsMode[] $VALUES;
      ADD,
      EXCLUDE_INTERSECTIONS,
      INTERSECT,
      MERGE,
      SUBTRACT;

      static {
         MergePathsMode var0 = new MergePathsMode("MERGE", 0);
         MERGE = var0;
         MergePathsMode var3 = new MergePathsMode("ADD", 1);
         ADD = var3;
         MergePathsMode var1 = new MergePathsMode("SUBTRACT", 2);
         SUBTRACT = var1;
         MergePathsMode var4 = new MergePathsMode("INTERSECT", 3);
         INTERSECT = var4;
         MergePathsMode var2 = new MergePathsMode("EXCLUDE_INTERSECTIONS", 4);
         EXCLUDE_INTERSECTIONS = var2;
         $VALUES = new MergePathsMode[]{var0, var3, var1, var4, var2};
      }

      public static MergePathsMode forId(int var0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     return var0 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
                  } else {
                     return INTERSECT;
                  }
               } else {
                  return SUBTRACT;
               }
            } else {
               return ADD;
            }
         } else {
            return MERGE;
         }
      }
   }
}
