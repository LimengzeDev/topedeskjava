package com.noober.background.common;

public enum MultiSelector {
   private static final MultiSelector[] $VALUES;
   State_Activated,
   State_Checkable,
   State_Checked,
   State_Enabled,
   State_Focused,
   State_Hovered,
   State_Pressed,
   State_Selected;

   public int id;
   public String value;

   static {
      MultiSelector var4 = new MultiSelector("State_Checkable", 0, "state_checkable", 16842911);
      State_Checkable = var4;
      MultiSelector var6 = new MultiSelector("State_Checked", 1, "state_checked", 16842912);
      State_Checked = var6;
      MultiSelector var3 = new MultiSelector("State_Enabled", 2, "state_enabled", 16842910);
      State_Enabled = var3;
      MultiSelector var1 = new MultiSelector("State_Selected", 3, "state_selected", 16842913);
      State_Selected = var1;
      MultiSelector var2 = new MultiSelector("State_Pressed", 4, "state_pressed", 16842919);
      State_Pressed = var2;
      MultiSelector var5 = new MultiSelector("State_Focused", 5, "state_focused", 16842908);
      State_Focused = var5;
      MultiSelector var0 = new MultiSelector("State_Hovered", 6, "state_hovered", 16843623);
      State_Hovered = var0;
      MultiSelector var7 = new MultiSelector("State_Activated", 7, "state_activated", 16843518);
      State_Activated = var7;
      $VALUES = new MultiSelector[]{var4, var6, var3, var1, var2, var5, var0, var7};
   }

   private MultiSelector(String var3, int var4) {
      this.value = var3;
      this.id = var4;
   }

   public static MultiSelector getMultiAttr(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1722420599:
            if (var0.equals("state_selected")) {
               var1 = 0;
            }
            break;
         case -1616325175:
            if (var0.equals("state_focused")) {
               var1 = 1;
            }
            break;
         case -1243548044:
            if (var0.equals("state_pressed")) {
               var1 = 2;
            }
            break;
         case -182969863:
            if (var0.equals("state_checked")) {
               var1 = 3;
            }
            break;
         case 64931747:
            if (var0.equals("state_activated")) {
               var1 = 4;
            }
            break;
         case 175751469:
            if (var0.equals("state_hovered")) {
               var1 = 5;
            }
            break;
         case 259503156:
            if (var0.equals("state_checkable")) {
               var1 = 6;
            }
            break;
         case 1760089491:
            if (var0.equals("state_enabled")) {
               var1 = 7;
            }
      }

      switch (var1) {
         case 0:
            return State_Selected;
         case 1:
            return State_Focused;
         case 2:
            return State_Pressed;
         case 3:
            return State_Checked;
         case 4:
            return State_Activated;
         case 5:
            return State_Hovered;
         case 6:
            return State_Checkable;
         case 7:
            return State_Enabled;
         default:
            return null;
      }
   }
}
