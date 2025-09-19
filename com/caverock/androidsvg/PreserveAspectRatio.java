package com.caverock.androidsvg;

public class PreserveAspectRatio {
   public static final PreserveAspectRatio BOTTOM;
   public static final PreserveAspectRatio END;
   public static final PreserveAspectRatio FULLSCREEN;
   public static final PreserveAspectRatio FULLSCREEN_START;
   public static final PreserveAspectRatio LETTERBOX;
   public static final PreserveAspectRatio START;
   public static final PreserveAspectRatio STRETCH;
   public static final PreserveAspectRatio TOP;
   public static final PreserveAspectRatio UNSCALED = new PreserveAspectRatio((Alignment)null, (Scale)null);
   private Alignment alignment;
   private Scale scale;

   static {
      STRETCH = new PreserveAspectRatio(PreserveAspectRatio.Alignment.None, (Scale)null);
      LETTERBOX = new PreserveAspectRatio(PreserveAspectRatio.Alignment.XMidYMid, PreserveAspectRatio.Scale.Meet);
      START = new PreserveAspectRatio(PreserveAspectRatio.Alignment.XMinYMin, PreserveAspectRatio.Scale.Meet);
      END = new PreserveAspectRatio(PreserveAspectRatio.Alignment.XMaxYMax, PreserveAspectRatio.Scale.Meet);
      TOP = new PreserveAspectRatio(PreserveAspectRatio.Alignment.XMidYMin, PreserveAspectRatio.Scale.Meet);
      BOTTOM = new PreserveAspectRatio(PreserveAspectRatio.Alignment.XMidYMax, PreserveAspectRatio.Scale.Meet);
      FULLSCREEN = new PreserveAspectRatio(PreserveAspectRatio.Alignment.XMidYMid, PreserveAspectRatio.Scale.Slice);
      FULLSCREEN_START = new PreserveAspectRatio(PreserveAspectRatio.Alignment.XMinYMin, PreserveAspectRatio.Scale.Slice);
   }

   public PreserveAspectRatio(Alignment var1, Scale var2) {
      this.alignment = var1;
      this.scale = var2;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         PreserveAspectRatio var2 = (PreserveAspectRatio)var1;
         if (this.alignment != var2.alignment) {
            return false;
         } else {
            return this.scale == var2.scale;
         }
      }
   }

   public Alignment getAlignment() {
      return this.alignment;
   }

   public Scale getScale() {
      return this.scale;
   }

   public static enum Alignment {
      private static final Alignment[] ENUM$VALUES;
      None,
      XMaxYMax,
      XMaxYMid,
      XMaxYMin,
      XMidYMax,
      XMidYMid,
      XMidYMin,
      XMinYMax,
      XMinYMid,
      XMinYMin;

      static {
         Alignment var0 = new Alignment("None", 0);
         None = var0;
         Alignment var8 = new Alignment("XMinYMin", 1);
         XMinYMin = var8;
         Alignment var6 = new Alignment("XMidYMin", 2);
         XMidYMin = var6;
         Alignment var9 = new Alignment("XMaxYMin", 3);
         XMaxYMin = var9;
         Alignment var2 = new Alignment("XMinYMid", 4);
         XMinYMid = var2;
         Alignment var3 = new Alignment("XMidYMid", 5);
         XMidYMid = var3;
         Alignment var1 = new Alignment("XMaxYMid", 6);
         XMaxYMid = var1;
         Alignment var5 = new Alignment("XMinYMax", 7);
         XMinYMax = var5;
         Alignment var4 = new Alignment("XMidYMax", 8);
         XMidYMax = var4;
         Alignment var7 = new Alignment("XMaxYMax", 9);
         XMaxYMax = var7;
         ENUM$VALUES = new Alignment[]{var0, var8, var6, var9, var2, var3, var1, var5, var4, var7};
      }
   }

   public static enum Scale {
      private static final Scale[] ENUM$VALUES;
      Meet,
      Slice;

      static {
         Scale var1 = new Scale("Meet", 0);
         Meet = var1;
         Scale var0 = new Scale("Slice", 1);
         Slice = var0;
         ENUM$VALUES = new Scale[]{var1, var0};
      }
   }
}
