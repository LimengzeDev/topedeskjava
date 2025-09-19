package com.tpln.view.widget.pager;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000b¢\u0006\u0002\u0010\u001aJ\u0011\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u00103\u001a\u00020\u0015HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u00105\u001a\u00020\u0015HÆ\u0003J\t\u00106\u001a\u00020\u000bHÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\t\u0010:\u001a\u00020\u000bHÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\t\u0010>\u001a\u00020\bHÆ\u0003J«\u0001\u0010?\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u000bHÆ\u0001J\u0013\u0010@\u001a\u00020\u00152\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0006HÖ\u0001J\t\u0010C\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0018\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010!R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010!R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0019\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*¨\u0006D"},
   d2 = {"Lcom/tpln/view/widget/pager/HomePagerTabItemEntity;", "", "cls", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "tabNameResId", "", "tabName", "", "tabIconRes", "tabTextSize", "", "tabIconUrl", "imageType", "Lcom/tpln/view/widget/pager/HomePagerImageType;", "lottieFileName", "lottieFilePath", "lottieRepeatCount", "bundle", "Landroid/os/Bundle;", "isTabClick", "", "onClickListener", "Landroid/view/View$OnClickListener;", "isScale", "scaleSize", "(Ljava/lang/Class;ILjava/lang/String;IFLjava/lang/String;Lcom/tpln/view/widget/pager/HomePagerImageType;Ljava/lang/String;Ljava/lang/String;ILandroid/os/Bundle;ZLandroid/view/View$OnClickListener;ZF)V", "getBundle", "()Landroid/os/Bundle;", "getCls", "()Ljava/lang/Class;", "getImageType", "()Lcom/tpln/view/widget/pager/HomePagerImageType;", "()Z", "getLottieFileName", "()Ljava/lang/String;", "getLottieFilePath", "getLottieRepeatCount", "()I", "getOnClickListener", "()Landroid/view/View$OnClickListener;", "getScaleSize", "()F", "getTabIconRes", "getTabIconUrl", "getTabName", "getTabNameResId", "getTabTextSize", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HomePagerTabItemEntity {
   private final Bundle bundle;
   private final Class<? extends Fragment> cls;
   private final HomePagerImageType imageType;
   private final boolean isScale;
   private final boolean isTabClick;
   private final String lottieFileName;
   private final String lottieFilePath;
   private final int lottieRepeatCount;
   private final View.OnClickListener onClickListener;
   private final float scaleSize;
   private final int tabIconRes;
   private final String tabIconUrl;
   private final String tabName;
   private final int tabNameResId;
   private final float tabTextSize;

   public HomePagerTabItemEntity() {
      this((Class)null, 0, (String)null, 0, 0.0F, (String)null, (HomePagerImageType)null, (String)null, (String)null, 0, (Bundle)null, false, (View.OnClickListener)null, false, 0.0F, 32767, (DefaultConstructorMarker)null);
   }

   public HomePagerTabItemEntity(Class<? extends Fragment> var1, int var2, String var3, int var4, float var5, String var6, HomePagerImageType var7, String var8, String var9, int var10, Bundle var11, boolean var12, View.OnClickListener var13, boolean var14, float var15) {
      Intrinsics.checkNotNullParameter(var1, "cls");
      Intrinsics.checkNotNullParameter(var3, "tabName");
      Intrinsics.checkNotNullParameter(var6, "tabIconUrl");
      Intrinsics.checkNotNullParameter(var7, "imageType");
      Intrinsics.checkNotNullParameter(var8, "lottieFileName");
      Intrinsics.checkNotNullParameter(var9, "lottieFilePath");
      super();
      this.cls = var1;
      this.tabNameResId = var2;
      this.tabName = var3;
      this.tabIconRes = var4;
      this.tabTextSize = var5;
      this.tabIconUrl = var6;
      this.imageType = var7;
      this.lottieFileName = var8;
      this.lottieFilePath = var9;
      this.lottieRepeatCount = var10;
      this.bundle = var11;
      this.isTabClick = var12;
      this.onClickListener = var13;
      this.isScale = var14;
      this.scaleSize = var15;
   }

   // $FF: synthetic method
   public HomePagerTabItemEntity(Class var1, int var2, String var3, int var4, float var5, String var6, HomePagerImageType var7, String var8, String var9, int var10, Bundle var11, boolean var12, View.OnClickListener var13, boolean var14, float var15, int var16, DefaultConstructorMarker var17) {
      if ((var16 & 1) != 0) {
         var1 = EmptyFragment.class;
      }

      boolean var18 = false;
      if ((var16 & 2) != 0) {
         var2 = 0;
      }

      String var19 = "";
      if ((var16 & 4) != 0) {
         var3 = "";
      }

      if ((var16 & 8) != 0) {
         var4 = 0;
      }

      if ((var16 & 16) != 0) {
         var5 = 0.0F;
      }

      if ((var16 & 32) != 0) {
         var6 = "";
      }

      if ((var16 & 64) != 0) {
         var7 = HomePagerImageType.PICTURE;
      }

      if ((var16 & 128) != 0) {
         var8 = "";
      }

      if ((var16 & 256) != 0) {
         var9 = var19;
      }

      if ((var16 & 512) != 0) {
         var10 = 0;
      }

      var17 = null;
      if ((var16 & 1024) != 0) {
         var11 = null;
      }

      if ((var16 & 2048) != 0) {
         var12 = false;
      }

      if ((var16 & 4096) != 0) {
         var13 = var17;
      }

      if ((var16 & 8192) != 0) {
         var14 = var18;
      }

      if ((var16 & 16384) != 0) {
         var15 = 50.0F;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   // $FF: synthetic method
   public static HomePagerTabItemEntity copy$default(HomePagerTabItemEntity var0, Class var1, int var2, String var3, int var4, float var5, String var6, HomePagerImageType var7, String var8, String var9, int var10, Bundle var11, boolean var12, View.OnClickListener var13, boolean var14, float var15, int var16, Object var17) {
      if ((var16 & 1) != 0) {
         var1 = var0.cls;
      }

      if ((var16 & 2) != 0) {
         var2 = var0.tabNameResId;
      }

      if ((var16 & 4) != 0) {
         var3 = var0.tabName;
      }

      if ((var16 & 8) != 0) {
         var4 = var0.tabIconRes;
      }

      if ((var16 & 16) != 0) {
         var5 = var0.tabTextSize;
      }

      if ((var16 & 32) != 0) {
         var6 = var0.tabIconUrl;
      }

      if ((var16 & 64) != 0) {
         var7 = var0.imageType;
      }

      if ((var16 & 128) != 0) {
         var8 = var0.lottieFileName;
      }

      if ((var16 & 256) != 0) {
         var9 = var0.lottieFilePath;
      }

      if ((var16 & 512) != 0) {
         var10 = var0.lottieRepeatCount;
      }

      if ((var16 & 1024) != 0) {
         var11 = var0.bundle;
      }

      if ((var16 & 2048) != 0) {
         var12 = var0.isTabClick;
      }

      if ((var16 & 4096) != 0) {
         var13 = var0.onClickListener;
      }

      if ((var16 & 8192) != 0) {
         var14 = var0.isScale;
      }

      if ((var16 & 16384) != 0) {
         var15 = var0.scaleSize;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   public final Class<? extends Fragment> component1() {
      return this.cls;
   }

   public final int component10() {
      return this.lottieRepeatCount;
   }

   public final Bundle component11() {
      return this.bundle;
   }

   public final boolean component12() {
      return this.isTabClick;
   }

   public final View.OnClickListener component13() {
      return this.onClickListener;
   }

   public final boolean component14() {
      return this.isScale;
   }

   public final float component15() {
      return this.scaleSize;
   }

   public final int component2() {
      return this.tabNameResId;
   }

   public final String component3() {
      return this.tabName;
   }

   public final int component4() {
      return this.tabIconRes;
   }

   public final float component5() {
      return this.tabTextSize;
   }

   public final String component6() {
      return this.tabIconUrl;
   }

   public final HomePagerImageType component7() {
      return this.imageType;
   }

   public final String component8() {
      return this.lottieFileName;
   }

   public final String component9() {
      return this.lottieFilePath;
   }

   public final HomePagerTabItemEntity copy(Class<? extends Fragment> var1, int var2, String var3, int var4, float var5, String var6, HomePagerImageType var7, String var8, String var9, int var10, Bundle var11, boolean var12, View.OnClickListener var13, boolean var14, float var15) {
      Intrinsics.checkNotNullParameter(var1, "cls");
      Intrinsics.checkNotNullParameter(var3, "tabName");
      Intrinsics.checkNotNullParameter(var6, "tabIconUrl");
      Intrinsics.checkNotNullParameter(var7, "imageType");
      Intrinsics.checkNotNullParameter(var8, "lottieFileName");
      Intrinsics.checkNotNullParameter(var9, "lottieFilePath");
      return new HomePagerTabItemEntity(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof HomePagerTabItemEntity)) {
         return false;
      } else {
         HomePagerTabItemEntity var2 = (HomePagerTabItemEntity)var1;
         if (!Intrinsics.areEqual((Object)this.cls, (Object)var2.cls)) {
            return false;
         } else if (this.tabNameResId != var2.tabNameResId) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.tabName, (Object)var2.tabName)) {
            return false;
         } else if (this.tabIconRes != var2.tabIconRes) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.tabTextSize, (Object)var2.tabTextSize)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.tabIconUrl, (Object)var2.tabIconUrl)) {
            return false;
         } else if (this.imageType != var2.imageType) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.lottieFileName, (Object)var2.lottieFileName)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.lottieFilePath, (Object)var2.lottieFilePath)) {
            return false;
         } else if (this.lottieRepeatCount != var2.lottieRepeatCount) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.bundle, (Object)var2.bundle)) {
            return false;
         } else if (this.isTabClick != var2.isTabClick) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.onClickListener, (Object)var2.onClickListener)) {
            return false;
         } else if (this.isScale != var2.isScale) {
            return false;
         } else {
            return Intrinsics.areEqual((Object)this.scaleSize, (Object)var2.scaleSize);
         }
      }
   }

   public final Bundle getBundle() {
      return this.bundle;
   }

   public final Class<? extends Fragment> getCls() {
      return this.cls;
   }

   public final HomePagerImageType getImageType() {
      return this.imageType;
   }

   public final String getLottieFileName() {
      return this.lottieFileName;
   }

   public final String getLottieFilePath() {
      return this.lottieFilePath;
   }

   public final int getLottieRepeatCount() {
      return this.lottieRepeatCount;
   }

   public final View.OnClickListener getOnClickListener() {
      return this.onClickListener;
   }

   public final float getScaleSize() {
      return this.scaleSize;
   }

   public final int getTabIconRes() {
      return this.tabIconRes;
   }

   public final String getTabIconUrl() {
      return this.tabIconUrl;
   }

   public final String getTabName() {
      return this.tabName;
   }

   public final int getTabNameResId() {
      return this.tabNameResId;
   }

   public final float getTabTextSize() {
      return this.tabTextSize;
   }

   public int hashCode() {
      int var7 = this.cls.hashCode();
      int var14 = this.tabNameResId;
      int var12 = this.tabName.hashCode();
      int var15 = this.tabIconRes;
      int var6 = Float.floatToIntBits(this.tabTextSize);
      int var10 = this.tabIconUrl.hashCode();
      int var9 = this.imageType.hashCode();
      int var11 = this.lottieFileName.hashCode();
      int var13 = this.lottieFilePath.hashCode();
      int var8 = this.lottieRepeatCount;
      Bundle var16 = this.bundle;
      int var3 = 0;
      int var1;
      if (var16 == null) {
         var1 = 0;
      } else {
         var1 = var16.hashCode();
      }

      byte var5 = this.isTabClick;
      byte var4 = 1;
      byte var2 = var5;
      if (var5 != 0) {
         var2 = 1;
      }

      View.OnClickListener var17 = this.onClickListener;
      if (var17 != null) {
         var3 = var17.hashCode();
      }

      var5 = this.isScale;
      if (var5 == 0) {
         var4 = var5;
      }

      return (((((((((((((var7 * 31 + var14) * 31 + var12) * 31 + var15) * 31 + var6) * 31 + var10) * 31 + var9) * 31 + var11) * 31 + var13) * 31 + var8) * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + Float.floatToIntBits(this.scaleSize);
   }

   public final boolean isScale() {
      return this.isScale;
   }

   public final boolean isTabClick() {
      return this.isTabClick;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HomePagerTabItemEntity(cls=");
      var1.append(this.cls);
      var1.append(", tabNameResId=");
      var1.append(this.tabNameResId);
      var1.append(", tabName=");
      var1.append(this.tabName);
      var1.append(", tabIconRes=");
      var1.append(this.tabIconRes);
      var1.append(", tabTextSize=");
      var1.append(this.tabTextSize);
      var1.append(", tabIconUrl=");
      var1.append(this.tabIconUrl);
      var1.append(", imageType=");
      var1.append(this.imageType);
      var1.append(", lottieFileName=");
      var1.append(this.lottieFileName);
      var1.append(", lottieFilePath=");
      var1.append(this.lottieFilePath);
      var1.append(", lottieRepeatCount=");
      var1.append(this.lottieRepeatCount);
      var1.append(", bundle=");
      var1.append(this.bundle);
      var1.append(", isTabClick=");
      var1.append(this.isTabClick);
      var1.append(", onClickListener=");
      var1.append(this.onClickListener);
      var1.append(", isScale=");
      var1.append(this.isScale);
      var1.append(", scaleSize=");
      var1.append(this.scaleSize);
      var1.append(')');
      return var1.toString();
   }
}
