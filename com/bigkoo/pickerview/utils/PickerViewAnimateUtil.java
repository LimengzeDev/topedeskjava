package com.bigkoo.pickerview.utils;

import com.tpln.view.R.anim;

public class PickerViewAnimateUtil {
   private static final int INVALID = -1;

   public static int getAnimationResource(int var0, boolean var1) {
      if (var0 != 80) {
         return -1;
      } else {
         if (var1) {
            var0 = anim.pickerview_slide_in_bottom;
         } else {
            var0 = anim.pickerview_slide_out_bottom;
         }

         return var0;
      }
   }
}
