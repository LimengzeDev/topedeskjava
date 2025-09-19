package com.google.android.material.internal;

import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;

public class ToolbarUtils {
   private ToolbarUtils() {
   }

   public static ActionMenuItemView getActionMenuItemView(Toolbar var0, int var1) {
      ActionMenuView var4 = getActionMenuView(var0);
      if (var4 != null) {
         for(int var2 = 0; var2 < var4.getChildCount(); ++var2) {
            View var3 = var4.getChildAt(var2);
            if (var3 instanceof ActionMenuItemView) {
               ActionMenuItemView var5 = (ActionMenuItemView)var3;
               if (var5.getItemData().getItemId() == var1) {
                  return var5;
               }
            }
         }
      }

      return null;
   }

   public static ActionMenuView getActionMenuView(Toolbar var0) {
      for(int var1 = 0; var1 < var0.getChildCount(); ++var1) {
         View var2 = var0.getChildAt(var1);
         if (var2 instanceof ActionMenuView) {
            return (ActionMenuView)var2;
         }
      }

      return null;
   }

   public static ImageButton getNavigationIconButton(Toolbar var0) {
      if (var0.getChildCount() > 0) {
         View var1 = var0.getChildAt(0);
         if (var1 instanceof ImageButton) {
            return (ImageButton)var1;
         }
      }

      return null;
   }

   public static View getSecondaryActionMenuItemView(Toolbar var0) {
      ActionMenuView var1 = getActionMenuView(var0);
      return var1 != null && var1.getChildCount() > 1 ? var1.getChildAt(0) : null;
   }
}
