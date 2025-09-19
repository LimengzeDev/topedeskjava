package com.tpln.view.widget.iv.round;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.tpln.core.utils.L;
import com.tpln.view.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 j2\u00020\u0001:\u0001jB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010@\u001a\u00020AH\u0002J\u0006\u0010B\u001a\u00020AJ\b\u0010C\u001a\u00020AH\u0014J\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\bJ\b\u0010E\u001a\u000202H\u0016J\u000e\u0010F\u001a\u00020A2\u0006\u0010G\u001a\u00020\u001fJ\u0006\u0010H\u001a\u00020\u001fJ\n\u0010I\u001a\u0004\u0018\u00010%H\u0003J\n\u0010J\u001a\u0004\u0018\u00010%H\u0002J\u0010\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020%H\u0016J\u0010\u0010M\u001a\u00020A2\u0006\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010N\u001a\u00020A2\u0006\u0010L\u001a\u00020%H\u0017J\u0012\u0010O\u001a\u00020A2\b\b\u0001\u0010P\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020A2\b\u0010Q\u001a\u0004\u0018\u00010\u0011J\u000e\u0010R\u001a\u00020A2\u0006\u0010S\u001a\u00020\u0015J\u0010\u0010R\u001a\u00020A2\b\b\u0001\u0010P\u001a\u00020\bJ\u0012\u0010T\u001a\u00020A2\b\u0010U\u001a\u0004\u0018\u00010(H\u0016J&\u0010\u001c\u001a\u00020A2\u0006\u0010V\u001a\u00020\u00152\u0006\u0010W\u001a\u00020\u00152\u0006\u0010X\u001a\u00020\u00152\u0006\u0010Y\u001a\u00020\u0015J\u0016\u0010\u001c\u001a\u00020A2\u0006\u0010D\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0015J\u0010\u0010Z\u001a\u00020A2\b\b\u0001\u0010P\u001a\u00020\bJ\u0018\u0010Z\u001a\u00020A2\u0006\u0010D\u001a\u00020\b2\b\b\u0001\u0010P\u001a\u00020\bJ\u0012\u0010[\u001a\u00020A2\b\u0010\\\u001a\u0004\u0018\u00010]H\u0016J\u0012\u0010^\u001a\u00020A2\b\u0010_\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010`\u001a\u00020A2\b\b\u0001\u0010P\u001a\u00020\bH\u0016J\u0012\u0010a\u001a\u00020A2\b\u0010b\u001a\u0004\u0018\u00010cH\u0016J\u0010\u0010d\u001a\u00020A2\u0006\u0010e\u001a\u000202H\u0016J\u001c\u0010f\u001a\u00020A2\b\u0010_\u001a\u0004\u0018\u00010%2\b\u0010e\u001a\u0004\u0018\u000102H\u0002J\u0010\u0010g\u001a\u00020A2\u0006\u0010h\u001a\u00020\u001fH\u0002J\b\u0010i\u001a\u00020AH\u0002R$\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001dR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00106\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b7\u0010\u0018R(\u00108\u001a\u0004\u0018\u0001042\b\u00108\u001a\u0004\u0018\u0001048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010=\u001a\u0004\u0018\u0001042\b\u0010=\u001a\u0004\u0018\u0001048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<¨\u0006k"},
   d2 = {"Lcom/tpln/view/widget/iv/round/RoundImageView;", "Landroid/widget/ImageView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "borderColor", "getBorderColor", "()I", "setBorderColor", "(I)V", "<set-?>", "Landroid/content/res/ColorStateList;", "borderColors", "getBorderColors", "()Landroid/content/res/ColorStateList;", "", "borderWidth", "getBorderWidth", "()F", "radius", "cornerRadius", "getCornerRadius", "setCornerRadius", "(F)V", "oval", "", "isOval", "()Z", "setOval", "(Z)V", "mBackgroundDrawable", "Landroid/graphics/drawable/Drawable;", "mBackgroundResource", "mColorFilter", "Landroid/graphics/ColorFilter;", "mColorMod", "mCornerRadii", "", "mDrawable", "mHasColorFilter", "mIsOval", "mMutateBackground", "mResource", "mScaleType", "Landroid/widget/ImageView$ScaleType;", "mTileModeX", "Landroid/graphics/Shader$TileMode;", "mTileModeY", "maxCornerRadius", "getMaxCornerRadius", "tileModeX", "getTileModeX", "()Landroid/graphics/Shader$TileMode;", "setTileModeX", "(Landroid/graphics/Shader$TileMode;)V", "tileModeY", "getTileModeY", "setTileModeY", "applyColorMod", "", "clearColorFilters", "drawableStateChanged", "corner", "getScaleType", "mutateBackground", "mutate", "mutatesBackground", "resolveBackgroundResource", "resolveResource", "setBackground", "background", "setBackgroundColor", "setBackgroundDrawable", "setBackgroundResource", "resId", "colors", "setBorderWidth", "width", "setColorFilter", "cf", "topLeft", "topRight", "bottomLeft", "bottomRight", "setCornerRadiusDimen", "setImageBitmap", "bm", "Landroid/graphics/Bitmap;", "setImageDrawable", "drawable", "setImageResource", "setImageURI", "uri", "Landroid/net/Uri;", "setScaleType", "scaleType", "updateAttrs", "updateBackgroundDrawableAttrs", "convert", "updateDrawableAttrs", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RoundImageView extends ImageView {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final float DEFAULT_BORDER_WIDTH = 0.0F;
   public static final float DEFAULT_RADIUS = 0.0F;
   private static final Shader.TileMode DEFAULT_TILE_MODE;
   private static final ImageView.ScaleType[] SCALE_TYPES;
   public static final String TAG = "RoundImageView";
   private static final int TILE_MODE_CLAMP = 0;
   private static final int TILE_MODE_MIRROR = 2;
   private static final int TILE_MODE_REPEAT = 1;
   private static final int TILE_MODE_UNDEFINED = -2;
   public Map<Integer, View> _$_findViewCache;
   private ColorStateList borderColors;
   private float borderWidth;
   private Drawable mBackgroundDrawable;
   private int mBackgroundResource;
   private ColorFilter mColorFilter;
   private boolean mColorMod;
   private final float[] mCornerRadii;
   private Drawable mDrawable;
   private boolean mHasColorFilter;
   private boolean mIsOval;
   private boolean mMutateBackground;
   private int mResource;
   private ImageView.ScaleType mScaleType;
   private Shader.TileMode mTileModeX;
   private Shader.TileMode mTileModeY;

   static {
      DEFAULT_TILE_MODE = TileMode.CLAMP;
      SCALE_TYPES = new ImageView.ScaleType[]{ScaleType.MATRIX, ScaleType.FIT_XY, ScaleType.FIT_START, ScaleType.FIT_CENTER, ScaleType.FIT_END, ScaleType.CENTER, ScaleType.CENTER_CROP, ScaleType.CENTER_INSIDE};
   }

   public RoundImageView(Context var1) {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      Intrinsics.checkNotNull(var1);
      super(var1);
      this.mCornerRadii = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      this.borderColors = ColorStateList.valueOf(-16777216);
      Shader.TileMode var2 = DEFAULT_TILE_MODE;
      this.mTileModeX = var2;
      this.mTileModeY = var2;
   }

   public RoundImageView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public RoundImageView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      float[] var8 = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      this.mCornerRadii = var8;
      this.borderColors = ColorStateList.valueOf(-16777216);
      Shader.TileMode var9 = DEFAULT_TILE_MODE;
      this.mTileModeX = var9;
      this.mTileModeY = var9;
      TypedArray var11 = var1.obtainStyledAttributes(var2, R.styleable.RoundImageView, var3, 0);
      Intrinsics.checkNotNullExpressionValue(var11, "context.obtainStyledAttr…ndImageView, defStyle, 0)");
      var3 = var11.getInt(R.styleable.RoundImageView_android_scaleType, -1);
      ImageView.ScaleType var10;
      if (var3 >= 0) {
         var10 = SCALE_TYPES[var3];
      } else {
         var10 = ScaleType.FIT_CENTER;
      }

      this.setScaleType(var10);
      float var5 = (float)var11.getDimensionPixelSize(R.styleable.RoundImageView_corner_radius, -1);
      Intrinsics.checkNotNull(var8);
      var8[0] = (float)var11.getDimensionPixelSize(R.styleable.RoundImageView_corner_radius_top_left, -1);
      var8[1] = (float)var11.getDimensionPixelSize(R.styleable.RoundImageView_corner_radius_top_right, -1);
      var8[2] = (float)var11.getDimensionPixelSize(R.styleable.RoundImageView_corner_radius_bottom_right, -1);
      var8[3] = (float)var11.getDimensionPixelSize(R.styleable.RoundImageView_corner_radius_bottom_left, -1);
      int var7 = var8.length;
      var3 = 0;

      boolean var6;
      for(var6 = false; var3 < var7; ++var3) {
         float[] var12 = this.mCornerRadii;
         if (var12[var3] < 0.0F) {
            var12[var3] = 0.0F;
         } else {
            var6 = true;
         }
      }

      float var4;
      if (!var6) {
         var4 = var5;
         if (var5 < 0.0F) {
            var4 = 0.0F;
         }

         int var16 = this.mCornerRadii.length;

         for(var3 = 0; var3 < var16; ++var3) {
            this.mCornerRadii[var3] = var4;
         }
      }

      var4 = (float)var11.getDimensionPixelSize(R.styleable.RoundImageView_border_width, -1);
      this.borderWidth = var4;
      if (var4 < 0.0F) {
         this.borderWidth = 0.0F;
      }

      ColorStateList var13 = var11.getColorStateList(R.styleable.RoundImageView_border_color);
      this.borderColors = var13;
      if (var13 == null) {
         this.borderColors = ColorStateList.valueOf(-16777216);
      }

      this.mMutateBackground = var11.getBoolean(R.styleable.RoundImageView_mutate_background, false);
      this.mIsOval = var11.getBoolean(R.styleable.RoundImageView_oval, false);
      var3 = var11.getInt(R.styleable.RoundImageView_tile_mode, -2);
      if (var3 != -2) {
         Companion var14 = Companion;
         this.setTileModeX(var14.parseTileMode(var3));
         this.setTileModeY(var14.parseTileMode(var3));
      }

      var3 = var11.getInt(R.styleable.RoundImageView_tile_mode_x, -2);
      Shader.TileMode var15;
      if (var3 != -2) {
         var15 = Companion.parseTileMode(var3);
         if (var15 != null) {
            var15.ordinal();
         }
      }

      var3 = var11.getInt(R.styleable.RoundImageView_tile_mode_y, -2);
      if (var3 != -2) {
         var15 = Companion.parseTileMode(var3);
         if (var15 != null) {
            var15.ordinal();
         }
      }

      this.updateDrawableAttrs();
      this.updateBackgroundDrawableAttrs(true);
      if (this.mMutateBackground) {
         super.setBackgroundDrawable(this.mBackgroundDrawable);
      }

      var11.recycle();
   }

   // $FF: synthetic method
   public RoundImageView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void applyColorMod() {
      Drawable var1 = this.mDrawable;
      if (var1 != null && this.mColorMod) {
         Intrinsics.checkNotNull(var1);
         var1 = var1.mutate();
         this.mDrawable = var1;
         if (this.mHasColorFilter) {
            Intrinsics.checkNotNull(var1);
            var1.setColorFilter(this.mColorFilter);
         }
      }

   }

   private final Drawable resolveBackgroundResource() {
      Resources var4 = this.getResources();
      Object var3 = null;
      if (var4 == null) {
         return null;
      } else {
         int var1 = this.mBackgroundResource;
         Drawable var2 = (Drawable)var3;
         if (var1 != 0) {
            try {
               var2 = var4.getDrawable(var1);
            } catch (Exception var5) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Unable to find resource: ");
               var6.append(this.mBackgroundResource);
               var6.append(var5);
               L.wl("RoundImageView", var6.toString());
               this.mBackgroundResource = 0;
               var2 = (Drawable)var3;
            }
         }

         return RoundDrawable.fromDrawable(var2);
      }
   }

   private final Drawable resolveResource() {
      Resources var4 = this.getResources();
      Object var3 = null;
      if (var4 == null) {
         return null;
      } else {
         int var1 = this.mResource;
         Drawable var2 = (Drawable)var3;
         if (var1 != 0) {
            try {
               var2 = var4.getDrawable(var1);
            } catch (Exception var5) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Unable to find resource: ");
               var6.append(this.mResource);
               var6.append(var5);
               L.wl("RoundImageView", var6.toString());
               this.mResource = 0;
               var2 = (Drawable)var3;
            }
         }

         return RoundDrawable.fromDrawable(var2);
      }
   }

   private final void updateAttrs(Drawable var1, ImageView.ScaleType var2) {
      if (var1 != null) {
         boolean var5 = var1 instanceof RoundDrawable;
         int var3 = 0;
         if (var5) {
            RoundDrawable var6 = (RoundDrawable)var1;
            var6.setScaleType(var2).setBorderWidth(this.borderWidth).setBorderColor(this.borderColors).setOval(this.mIsOval).setTileModeX(this.mTileModeX).setTileModeY(this.mTileModeY);
            float[] var8 = this.mCornerRadii;
            if (var8 != null) {
               var6.setCornerRadius(var8[0], var8[1], var8[2], var8[3]);
            }

            this.applyColorMod();
         } else if (var1 instanceof LayerDrawable) {
            LayerDrawable var7 = (LayerDrawable)var1;

            for(int var4 = var7.getNumberOfLayers(); var3 < var4; ++var3) {
               this.updateAttrs(var7.getDrawable(var3), var2);
            }
         }

      }
   }

   private final void updateBackgroundDrawableAttrs(boolean var1) {
      if (this.mMutateBackground) {
         if (var1) {
            this.mBackgroundDrawable = RoundDrawable.fromDrawable(this.mBackgroundDrawable);
         }

         this.updateAttrs(this.mBackgroundDrawable, ScaleType.FIT_XY);
      }

   }

   private final void updateDrawableAttrs() {
      this.updateAttrs(this.mDrawable, this.mScaleType);
   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public final void clearColorFilters() {
      this.setColorFilter((ColorFilter)null);
   }

   protected void drawableStateChanged() {
      super.drawableStateChanged();
      this.invalidate();
   }

   public final int getBorderColor() {
      ColorStateList var1 = this.borderColors;
      Intrinsics.checkNotNull(var1);
      return var1.getDefaultColor();
   }

   public final ColorStateList getBorderColors() {
      return this.borderColors;
   }

   public final float getBorderWidth() {
      return this.borderWidth;
   }

   public final float getCornerRadius() {
      return this.getMaxCornerRadius();
   }

   public final float getCornerRadius(int var1) {
      float[] var2 = this.mCornerRadii;
      Intrinsics.checkNotNull(var2);
      return var2[var1];
   }

   public final float getMaxCornerRadius() {
      float[] var4 = this.mCornerRadii;
      Intrinsics.checkNotNull(var4);
      int var3 = var4.length;
      float var1 = 0.0F;

      for(int var2 = 0; var2 < var3; ++var2) {
         var1 = Math.max(var4[var2], var1);
      }

      return var1;
   }

   public ImageView.ScaleType getScaleType() {
      ImageView.ScaleType var1 = this.mScaleType;
      Intrinsics.checkNotNull(var1);
      return var1;
   }

   public final Shader.TileMode getTileModeX() {
      return this.mTileModeX;
   }

   public final Shader.TileMode getTileModeY() {
      return this.mTileModeY;
   }

   public final boolean isOval() {
      return this.mIsOval;
   }

   public final void mutateBackground(boolean var1) {
      if (this.mMutateBackground != var1) {
         this.mMutateBackground = var1;
         this.updateBackgroundDrawableAttrs(true);
         this.invalidate();
      }
   }

   public final boolean mutatesBackground() {
      return this.mMutateBackground;
   }

   public void setBackground(Drawable var1) {
      Intrinsics.checkNotNullParameter(var1, "background");
      this.setBackgroundDrawable(var1);
   }

   public void setBackgroundColor(int var1) {
      Drawable var2 = (Drawable)(new ColorDrawable(var1));
      this.mBackgroundDrawable = var2;
      Objects.requireNonNull(var2, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
      this.setBackgroundDrawable((Drawable)((ColorDrawable)var2));
   }

   @Deprecated(
      message = ""
   )
   public void setBackgroundDrawable(Drawable var1) {
      Intrinsics.checkNotNullParameter(var1, "background");
      this.mBackgroundDrawable = var1;
      this.updateBackgroundDrawableAttrs(true);
      super.setBackgroundDrawable(this.mBackgroundDrawable);
   }

   public void setBackgroundResource(int var1) {
      if (this.mBackgroundResource != var1) {
         this.mBackgroundResource = var1;
         Drawable var2 = this.resolveBackgroundResource();
         this.mBackgroundDrawable = var2;
         Intrinsics.checkNotNull(var2);
         this.setBackgroundDrawable(var2);
      }

   }

   public final void setBorderColor(int var1) {
      this.setBorderColor(ColorStateList.valueOf(var1));
   }

   public final void setBorderColor(ColorStateList var1) {
      if (!Intrinsics.areEqual((Object)this.borderColors, (Object)var1)) {
         ColorStateList var2 = var1;
         if (var1 == null) {
            var2 = ColorStateList.valueOf(-16777216);
         }

         this.borderColors = var2;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         if (this.borderWidth > 0.0F) {
            this.invalidate();
         }

      }
   }

   public final void setBorderWidth(float var1) {
      boolean var2;
      if (this.borderWidth == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2) {
         this.borderWidth = var1;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   public final void setBorderWidth(int var1) {
      this.setBorderWidth(this.getResources().getDimension(var1));
   }

   public void setColorFilter(ColorFilter var1) {
      if (this.mColorFilter != var1) {
         this.mColorFilter = var1;
         this.mHasColorFilter = true;
         this.mColorMod = true;
         this.applyColorMod();
         this.invalidate();
      }

   }

   public final void setCornerRadius(float var1) {
      this.setCornerRadius(var1, var1, var1, var1);
   }

   public final void setCornerRadius(float var1, float var2, float var3, float var4) {
      float[] var6 = this.mCornerRadii;
      Intrinsics.checkNotNull(var6);
      boolean var5;
      if (var6[0] == var1) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         var6 = this.mCornerRadii;
         if (var6[1] == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            if (var6[2] == var4) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var5) {
               if (var6[3] == var3) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (var5) {
                  return;
               }
            }
         }
      }

      var6 = this.mCornerRadii;
      var6[0] = var1;
      var6[1] = var2;
      var6[3] = var3;
      var6[2] = var4;
      this.updateDrawableAttrs();
      this.updateBackgroundDrawableAttrs(false);
      this.invalidate();
   }

   public final void setCornerRadius(int var1, float var2) {
      float[] var4 = this.mCornerRadii;
      Intrinsics.checkNotNull(var4);
      boolean var3;
      if (var4[var1] == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         this.mCornerRadii[var1] = var2;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   public final void setCornerRadiusDimen(int var1) {
      float var2 = this.getResources().getDimension(var1);
      this.setCornerRadius(var2, var2, var2, var2);
   }

   public final void setCornerRadiusDimen(int var1, int var2) {
      this.setCornerRadius(var1, (float)this.getResources().getDimensionPixelSize(var2));
   }

   public void setImageBitmap(Bitmap var1) {
      if (var1 != null) {
         this.mResource = 0;
         this.mDrawable = (Drawable)RoundDrawable.fromBitmap(var1);
         this.updateDrawableAttrs();
         super.setImageDrawable(this.mDrawable);
      }

   }

   public void setImageDrawable(Drawable var1) {
      this.mResource = 0;
      this.mDrawable = RoundDrawable.fromDrawable(var1);
      this.updateDrawableAttrs();
      super.setImageDrawable(this.mDrawable);
   }

   public void setImageResource(int var1) {
      if (this.mResource != var1) {
         this.mResource = var1;
         this.mDrawable = this.resolveResource();
         this.updateDrawableAttrs();
         super.setImageDrawable(this.mDrawable);
      }

   }

   public void setImageURI(Uri var1) {
      super.setImageURI(var1);
      this.setImageDrawable(this.getDrawable());
   }

   public final void setOval(boolean var1) {
      this.mIsOval = var1;
      this.updateDrawableAttrs();
      this.updateBackgroundDrawableAttrs(false);
      this.invalidate();
   }

   public void setScaleType(ImageView.ScaleType var1) {
      Intrinsics.checkNotNullParameter(var1, "scaleType");
      if (this.mScaleType != var1) {
         this.mScaleType = var1;
         switch (RoundImageView.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
               super.setScaleType(ScaleType.FIT_XY);
               break;
            default:
               super.setScaleType(var1);
         }

         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }

   }

   public final void setTileModeX(Shader.TileMode var1) {
      if (this.mTileModeX != var1) {
         this.mTileModeX = var1;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   public final void setTileModeY(Shader.TileMode var1) {
      if (this.mTileModeY != var1) {
         this.mTileModeY = var1;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   @Metadata(
      d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"},
      d2 = {"Lcom/tpln/view/widget/iv/round/RoundImageView$Companion;", "", "()V", "DEFAULT_BORDER_WIDTH", "", "DEFAULT_RADIUS", "DEFAULT_TILE_MODE", "Landroid/graphics/Shader$TileMode;", "getDEFAULT_TILE_MODE", "()Landroid/graphics/Shader$TileMode;", "SCALE_TYPES", "", "Landroid/widget/ImageView$ScaleType;", "[Landroid/widget/ImageView$ScaleType;", "TAG", "", "TILE_MODE_CLAMP", "", "TILE_MODE_MIRROR", "TILE_MODE_REPEAT", "TILE_MODE_UNDEFINED", "parseTileMode", "tileMode", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final Shader.TileMode parseTileMode(int var1) {
         Shader.TileMode var2;
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 != 2) {
                  var2 = null;
               } else {
                  var2 = TileMode.MIRROR;
               }
            } else {
               var2 = TileMode.REPEAT;
            }
         } else {
            var2 = TileMode.CLAMP;
         }

         return var2;
      }

      public final Shader.TileMode getDEFAULT_TILE_MODE() {
         return RoundImageView.DEFAULT_TILE_MODE;
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[ScaleType.values().length];
         var0[ScaleType.CENTER.ordinal()] = 1;
         var0[ScaleType.CENTER_CROP.ordinal()] = 2;
         var0[ScaleType.CENTER_INSIDE.ordinal()] = 3;
         var0[ScaleType.FIT_CENTER.ordinal()] = 4;
         var0[ScaleType.FIT_START.ordinal()] = 5;
         var0[ScaleType.FIT_END.ordinal()] = 6;
         var0[ScaleType.FIT_XY.ordinal()] = 7;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
