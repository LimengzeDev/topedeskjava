package com.google.android.material.badge;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.R;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.internal.ToolbarUtils;

public class BadgeUtils {
   private static final String LOG_TAG = "BadgeUtils";
   public static final boolean USE_COMPAT_PARENT;

   static {
      boolean var0;
      if (VERSION.SDK_INT < 18) {
         var0 = true;
      } else {
         var0 = false;
      }

      USE_COMPAT_PARENT = var0;
   }

   private BadgeUtils() {
   }

   public static void attachBadgeDrawable(BadgeDrawable var0, View var1) {
      attachBadgeDrawable(var0, var1, (FrameLayout)null);
   }

   public static void attachBadgeDrawable(BadgeDrawable var0, View var1, FrameLayout var2) {
      setBadgeDrawableBounds(var0, var1, var2);
      if (var0.getCustomBadgeParent() != null) {
         var0.getCustomBadgeParent().setForeground(var0);
      } else {
         if (USE_COMPAT_PARENT) {
            throw new IllegalArgumentException("Trying to reference null customBadgeParent");
         }

         var1.getOverlay().add(var0);
      }

   }

   public static void attachBadgeDrawable(BadgeDrawable var0, Toolbar var1, int var2) {
      attachBadgeDrawable(var0, var1, var2, (FrameLayout)null);
   }

   public static void attachBadgeDrawable(BadgeDrawable var0, Toolbar var1, int var2, FrameLayout var3) {
      var1.post(new Runnable(var1, var2, var0, var3) {
         final BadgeDrawable val$badgeDrawable;
         final FrameLayout val$customBadgeParent;
         final int val$menuItemId;
         final Toolbar val$toolbar;

         {
            this.val$toolbar = var1;
            this.val$menuItemId = var2;
            this.val$badgeDrawable = var3;
            this.val$customBadgeParent = var4;
         }

         public void run() {
            ActionMenuItemView var1 = ToolbarUtils.getActionMenuItemView(this.val$toolbar, this.val$menuItemId);
            if (var1 != null) {
               BadgeDrawable var2 = this.val$badgeDrawable;
               var2.setHorizontalOffset(var2.getHorizontalOffset() + this.val$toolbar.getResources().getDimensionPixelOffset(R.dimen.mtrl_badge_toolbar_action_menu_item_horizontal_offset));
               var2 = this.val$badgeDrawable;
               var2.setVerticalOffset(var2.getVerticalOffset() + this.val$toolbar.getResources().getDimensionPixelOffset(R.dimen.mtrl_badge_toolbar_action_menu_item_vertical_offset));
               BadgeUtils.attachBadgeDrawable(this.val$badgeDrawable, var1, this.val$customBadgeParent);
            }

         }
      });
   }

   public static SparseArray<BadgeDrawable> createBadgeDrawablesFromSavedStates(Context var0, ParcelableSparseArray var1) {
      SparseArray var4 = new SparseArray(var1.size());

      for(int var2 = 0; var2 < var1.size(); ++var2) {
         int var3 = var1.keyAt(var2);
         BadgeDrawable.SavedState var5 = (BadgeDrawable.SavedState)var1.valueAt(var2);
         if (var5 == null) {
            throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
         }

         var4.put(var3, BadgeDrawable.createFromSavedState(var0, var5));
      }

      return var4;
   }

   public static ParcelableSparseArray createParcelableBadgeStates(SparseArray<BadgeDrawable> var0) {
      ParcelableSparseArray var3 = new ParcelableSparseArray();

      for(int var1 = 0; var1 < var0.size(); ++var1) {
         int var2 = var0.keyAt(var1);
         BadgeDrawable var4 = (BadgeDrawable)var0.valueAt(var1);
         if (var4 == null) {
            throw new IllegalArgumentException("badgeDrawable cannot be null");
         }

         var3.put(var2, var4.getSavedState());
      }

      return var3;
   }

   public static void detachBadgeDrawable(BadgeDrawable var0, View var1) {
      if (var0 != null) {
         if (!USE_COMPAT_PARENT && var0.getCustomBadgeParent() == null) {
            var1.getOverlay().remove(var0);
         } else {
            var0.getCustomBadgeParent().setForeground((Drawable)null);
         }

      }
   }

   public static void detachBadgeDrawable(BadgeDrawable var0, Toolbar var1, int var2) {
      if (var0 != null) {
         ActionMenuItemView var4 = ToolbarUtils.getActionMenuItemView(var1, var2);
         if (var4 != null) {
            detachBadgeDrawable(var0, var4);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Trying to remove badge from a null menuItemView: ");
            var3.append(var2);
            Log.w("BadgeUtils", var3.toString());
         }

      }
   }

   public static void setBadgeDrawableBounds(BadgeDrawable var0, View var1, FrameLayout var2) {
      Rect var3 = new Rect();
      var1.getDrawingRect(var3);
      var0.setBounds(var3);
      var0.updateBadgeCoordinates(var1, var2);
   }

   public static void updateBadgeBounds(Rect var0, float var1, float var2, float var3, float var4) {
      var0.set((int)(var1 - var3), (int)(var2 - var4), (int)(var1 + var3), (int)(var2 + var4));
   }
}
