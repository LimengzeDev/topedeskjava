package com.tpln.view.widget.pager;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.view.R;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001JB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010&\u001a\u00020\u0017H\u0002J\u0014\u0010'\u001a\u00020\u00172\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150)J\b\u0010*\u001a\u0004\u0018\u00010+J\r\u0010,\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010-J\b\u0010.\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0015J\u0010\u00102\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u000100J\u0010\u00103\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u000100J\u0006\u00104\u001a\u00020\u0017J\u000e\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u000207J\u001a\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020:2\b\u00101\u001a\u0004\u0018\u00010\u0015H\u0002J\u000e\u0010;\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\u0007J/\u0010>\u001a\u00020\u00172'\b\u0002\u0010?\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fJF\u0010@\u001a\u00020\u00172>\b\u0002\u0010A\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013J\u0006\u0010B\u001a\u00020\u0017J\u0012\u0010C\u001a\u00020\u00172\n\b\u0002\u0010D\u001a\u0004\u0018\u00010EJ\u001a\u0010F\u001a\u00020\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010G\u001a\u00020\u0007J\u001a\u0010H\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010I\u001a\u00020\u0011H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R-\u0010\u000b\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000RD\u0010\u0012\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R9\u0010\u001d\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0017\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"},
   d2 = {"Lcom/tpln/view/widget/pager/HomePager;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAdapter", "Lcom/tpln/view/widget/pager/HomePagerAdapter;", "mInterceptUpdateTab", "Lkotlin/Function1;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "Lkotlin/ParameterName;", "name", "tab", "", "mSelectTab", "Lkotlin/Function2;", "position", "Lcom/tpln/view/widget/pager/HomePagerTabItemEntity;", "item", "", "mStyleType", "mTabLayout", "Lcom/tpln/view/widget/pager/HomeTabLayout;", "mTabLayoutMediator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "mTabSelectChange", "getMTabSelectChange", "()Lkotlin/jvm/functions/Function1;", "setMTabSelectChange", "(Lkotlin/jvm/functions/Function1;)V", "mTableLayoutBackgroundColor", "mViewPager2", "Landroidx/viewpager2/widget/ViewPager2;", "mViewpager2BackgroundColor", "addCallback", "addFragments", "fragmentEntities", "", "getCurrentFragment", "Landroidx/fragment/app/Fragment;", "getCurrentPosition", "()Ljava/lang/Integer;", "getTabLayout", "getTabName", "", "itemTab", "hasLottieNameFragment", "hasNameFragment", "hideTabView", "init", "activity", "Landroidx/fragment/app/FragmentActivity;", "scaleView", "lottie", "Lcom/airbnb/lottie/LottieAnimationView;", "selectItem", "setBgColor", "color", "setInterceptUpdateTab", "interceptUpdateTab", "setSelectTab", "selectTab", "showTabView", "updateConfig", "configs", "Lcom/tpln/view/widget/pager/HomePagerConfigs;", "updateMessageBubbleCount", "count", "updateTab", "isSelect", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HomePager extends LinearLayout {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int showBubbleCount = -1;
   public Map<Integer, View> _$_findViewCache;
   private HomePagerAdapter mAdapter;
   private Function1<? super TabLayout.Tab, Boolean> mInterceptUpdateTab;
   private Function2<? super Integer, ? super HomePagerTabItemEntity, Unit> mSelectTab;
   private int mStyleType;
   private HomeTabLayout mTabLayout;
   private TabLayoutMediator mTabLayoutMediator;
   private Function1<? super TabLayout.Tab, Unit> mTabSelectChange;
   private int mTableLayoutBackgroundColor;
   private ViewPager2 mViewPager2;
   private int mViewpager2BackgroundColor;

   // $FF: synthetic method
   public static void $r8$lambda$APFhc2iD7OIXseBJDjrJ1VS_JKs(HomePager var0, LayoutInflater var1, TabLayout.Tab var2, int var3) {
      addFragments$lambda-17(var0, var1, var2, var3);
   }

   public HomePager(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public HomePager(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public HomePager(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      if (var2 != null) {
         TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.HomePagerStyle);
         Intrinsics.checkNotNullExpressionValue(var6, "context.obtainStyledAttr…styleable.HomePagerStyle)");
         this.mViewpager2BackgroundColor = var6.getColor(R.styleable.HomePagerStyle_viewpagerBackgroundCustomColor, 0);
         this.mTableLayoutBackgroundColor = var6.getColor(R.styleable.HomePagerStyle_tableLayoutBackgroundCustomColor, 0);
         var6.recycle();
      }

      label17: {
         LayoutInflater var7 = ViewUtilsKt.getMLayoutInflater();
         if (var7 != null) {
            View var8 = var7.inflate(R.layout.view_home_pager, (ViewGroup)this, true);
            if (var8 != null) {
               this.mViewPager2 = (ViewPager2)var8.findViewById(R.id.vp2_view_home_pager);
               HomeTabLayout var5 = (HomeTabLayout)var8.findViewById(R.id.tl_view_home_pager);
               this.mTabLayout = var5;
               if (var5 != null) {
                  ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_home_bottom", false, false, 6, (Object)null);
                  var5.addOnTabSelectedListener((TabLayout.OnTabSelectedListener)(new TabLayout.OnTabSelectedListener(this) {
                     final HomePager this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void onTabReselected(TabLayout.Tab var1) {
                     }

                     public void onTabSelected(TabLayout.Tab var1) {
                        Function1 var4 = this.this$0.mInterceptUpdateTab;
                        byte var3 = 0;
                        boolean var2;
                        if (var4 != null && (Boolean)var4.invoke(var1)) {
                           var2 = true;
                        } else {
                           var2 = false;
                        }

                        if (!var2) {
                           this.this$0.updateTab(var1, true);
                        }

                        Function2 var6 = this.this$0.mSelectTab;
                        if (var6 != null) {
                           HomePagerTabItemEntity var5 = null;
                           Integer var9;
                           if (var1 != null) {
                              var9 = var1.getPosition();
                           } else {
                              var9 = null;
                           }

                           HomePagerAdapter var7 = this.this$0.mAdapter;
                           if (var7 != null) {
                              int var8 = var3;
                              if (var1 != null) {
                                 var8 = var1.getPosition();
                              }

                              var5 = var7.getHomeTabItem(var8);
                           }

                           var6.invoke(var9, var5);
                        }

                        var4 = this.this$0.getMTabSelectChange();
                        if (var4 != null) {
                           var4.invoke(var1);
                        }

                        SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, var1);
                     }

                     public void onTabUnselected(TabLayout.Tab var1) {
                        this.this$0.updateTab(var1, false);
                        Function1 var2 = this.this$0.getMTabSelectChange();
                        if (var2 != null) {
                           var2.invoke(var1);
                        }

                     }
                  }));
               }
               break label17;
            }
         }

         View var4 = (View)(new ConstraintLayout(var1));
      }

      this.addCallback();
      this.updateConfig(new HomePagerConfigs(0, false, 3, (DefaultConstructorMarker)null));
   }

   // $FF: synthetic method
   public HomePager(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void addCallback() {
      ViewPager2 var1 = this.mViewPager2;
      if (var1 != null) {
         var1.registerOnPageChangeCallback((ViewPager2.OnPageChangeCallback)(new ViewPager2.OnPageChangeCallback() {
            public void onPageScrollStateChanged(int var1) {
               super.onPageScrollStateChanged(var1);
            }

            public void onPageScrolled(int var1, float var2, int var3) {
               super.onPageScrolled(var1, var2, var3);
            }

            public void onPageSelected(int var1) {
               super.onPageSelected(var1);
               StringBuilder var2 = new StringBuilder();
               var2.append("onPageSelected   ");
               var2.append(var1);
               L.dl("HomePager", var2.toString());
            }
         }));
      }

   }

   private static final void addFragments$lambda_17/* $FF was: addFragments$lambda-17*/(HomePager var0, LayoutInflater var1, TabLayout.Tab var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var2, "tab");
      StringBuilder var6 = new StringBuilder();
      var6.append("切换页签操作   ");
      var6.append(var3);
      L.dl("HomePager", var6.toString());
      HomePagerAdapter var17 = var0.mAdapter;
      View var7 = null;
      HomePagerTabItemEntity var18;
      if (var17 != null) {
         var18 = var17.getHomeTabItem(var3);
      } else {
         var18 = null;
      }

      if (var18 != null) {
         Object var8 = var2.getTag();
         boolean var4 = true;
         boolean var5 = true;
         CharSequence var9;
         HomePagerImageType var10;
         LottieAnimationView var11;
         TextView var13;
         boolean var16;
         if (var8 == null) {
            if (var1 != null) {
               var7 = var1.inflate(R.layout.item_home_pager_tab, (ViewGroup)null, false);
            }

            var2.setTag(var18);
            if (var7 == null) {
               var2.setText((CharSequence)var0.getTabName(var18));
               var2.setIcon(var18.getTabIconRes());
            } else {
               var10 = var18.getImageType();
               int var14 = HomePager.WhenMappings.$EnumSwitchMapping$0[var10.ordinal()];
               if (var14 != 1) {
                  if (var14 != 2) {
                     if (var14 == 3) {
                        var11 = (LottieAnimationView)var7.findViewById(R.id.lav_item_home_pager_tab_icon);
                        if (var11 != null) {
                           Intrinsics.checkNotNullExpressionValue(var11, "findViewById<LottieAnima…item_home_pager_tab_icon)");
                           if (var18.isScale()) {
                              var0.scaleView(var11, var18);
                           }

                           var11.setVisibility(0);
                           var11.setRepeatCount(var18.getLottieRepeatCount());
                           ThemeExpandKt.setCustomImageAndAnimationDelegate(var11, var18.getLottieFileName(), var18.getLottieFilePath());
                           var11.playAnimation();
                        }
                     }
                  } else {
                     var11 = (LottieAnimationView)var7.findViewById(R.id.lav_item_home_pager_tab_icon);
                     if (var11 != null) {
                        Intrinsics.checkNotNullExpressionValue(var11, "findViewById<LottieAnima…item_home_pager_tab_icon)");
                        if (var18.isScale()) {
                           var0.scaleView(var11, var18);
                        }

                        ImageViewKt.showGifImage((ImageView)var11, var18.getTabIconRes());
                     }
                  }
               } else {
                  var11 = (LottieAnimationView)var7.findViewById(R.id.lav_item_home_pager_tab_icon);
                  if (var11 != null) {
                     Intrinsics.checkNotNullExpressionValue(var11, "findViewById<LottieAnima…item_home_pager_tab_icon)");
                     if (var18.isScale()) {
                        var0.scaleView(var11, var18);
                     }

                     var11.setBackgroundResource(var18.getTabIconRes());
                  }
               }

               var13 = (TextView)var7.findViewById(R.id.tv_item_home_pager_tab_name);
               if (var13 != null) {
                  Intrinsics.checkNotNullExpressionValue(var13, "findViewById<TextView>(R…item_home_pager_tab_name)");
                  Integer var19;
                  if (var3 == 0) {
                     var19 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_home_tab_color_select");
                     if (var19 != null) {
                        var3 = var19;
                     } else {
                        var3 = var13.getResources().getColor(R.color.brand_blue);
                     }

                     var13.setTextColor(var3);
                  } else {
                     var19 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_home_tab_color_normal");
                     if (var19 != null) {
                        var3 = var19;
                     } else {
                        var3 = var13.getResources().getColor(R.color.gray);
                     }

                     var13.setTextColor(var3);
                  }

                  var9 = (CharSequence)var0.getTabName(var18);
                  if (TextUtils.isEmpty(var9)) {
                     var13.setVisibility(8);
                  } else {
                     var13.setVisibility(0);
                     var13.setText(var9);
                  }

                  if (var18.getTabTextSize() == 0.0F) {
                     var16 = var5;
                  } else {
                     var16 = false;
                  }

                  if (!var16) {
                     var13.setTextSize(var18.getTabTextSize());
                  }
               }
            }

            var2.setCustomView(var7);
         } else if (var2.getCustomView() == null) {
            var2.setText((CharSequence)var0.getTabName(var18));
            var2.setIcon(var18.getTabIconRes());
         } else {
            var2.getCustomView();
            var10 = var18.getImageType();
            int var15 = HomePager.WhenMappings.$EnumSwitchMapping$0[var10.ordinal()];
            if (var15 != 1) {
               if (var15 != 2) {
                  if (var15 == 3) {
                     var11 = (LottieAnimationView)var0.findViewById(R.id.lav_item_home_pager_tab_icon);
                     if (var11 != null) {
                        Intrinsics.checkNotNullExpressionValue(var11, "findViewById<LottieAnima…item_home_pager_tab_icon)");
                        if (var18.isScale()) {
                           var0.scaleView(var11, var18);
                        }

                        var11.setVisibility(0);
                        var11.setRepeatCount(var18.getLottieRepeatCount());
                        var11.setAnimation(var18.getLottieFileName());
                        var11.setImageAssetsFolder(var18.getLottieFilePath());
                        var11.playAnimation();
                     }
                  }
               } else {
                  var11 = (LottieAnimationView)var0.findViewById(R.id.lav_item_home_pager_tab_icon);
                  if (var11 != null) {
                     Intrinsics.checkNotNullExpressionValue(var11, "findViewById<LottieAnima…item_home_pager_tab_icon)");
                     if (var18.isScale()) {
                        var0.scaleView(var11, var18);
                     }

                     ImageViewKt.showGifImage((ImageView)var11, var18.getTabIconRes());
                  }
               }
            } else {
               var11 = (LottieAnimationView)var0.findViewById(R.id.lav_item_home_pager_tab_icon);
               if (var11 != null) {
                  Intrinsics.checkNotNullExpressionValue(var11, "findViewById<LottieAnima…item_home_pager_tab_icon)");
                  if (var18.isScale()) {
                     var0.scaleView(var11, var18);
                  }

                  var11.setBackgroundResource(var18.getTabIconRes());
               }
            }

            var13 = (TextView)var0.findViewById(R.id.tv_item_home_pager_tab_name);
            if (var13 != null) {
               Intrinsics.checkNotNullExpressionValue(var13, "findViewById<TextView>(R…item_home_pager_tab_name)");
               Integer var12;
               if (var3 == 0) {
                  var12 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_home_tab_color_select");
                  if (var12 != null) {
                     var3 = var12;
                  } else {
                     var3 = var13.getResources().getColor(R.color.brand_blue);
                  }

                  var13.setTextColor(var3);
               } else {
                  var12 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_home_tab_color_normal");
                  if (var12 != null) {
                     var3 = var12;
                  } else {
                     var3 = var13.getResources().getColor(R.color.gray);
                  }

                  var13.setTextColor(var3);
               }

               var9 = (CharSequence)var0.getTabName(var18);
               if (TextUtils.isEmpty(var9)) {
                  var13.setVisibility(8);
               } else {
                  var13.setVisibility(0);
                  var13.setText(var9);
               }

               if (var18.getTabTextSize() == 0.0F) {
                  var16 = var4;
               } else {
                  var16 = false;
               }

               if (!var16) {
                  var13.setTextSize(var18.getTabTextSize());
               }
            }
         }
      }

   }

   private final void scaleView(LottieAnimationView var1, HomePagerTabItemEntity var2) {
      ViewGroup.LayoutParams var5 = var1.getLayoutParams();
      float var3;
      if (var2 != null) {
         var3 = var2.getScaleSize();
      } else {
         var3 = 50.0F;
      }

      int var4 = ScreenUtils.dp2px(var3);
      var5.width = var4;
      var5.height = var4;
      var1.setLayoutParams(var5);
   }

   // $FF: synthetic method
   public static void setInterceptUpdateTab$default(HomePager var0, Function1 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.setInterceptUpdateTab(var1);
   }

   // $FF: synthetic method
   public static void setSelectTab$default(HomePager var0, Function2 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.setSelectTab(var1);
   }

   // $FF: synthetic method
   public static void updateConfig$default(HomePager var0, HomePagerConfigs var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.updateConfig(var1);
   }

   // $FF: synthetic method
   public static void updateMessageBubbleCount$default(HomePager var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = 0;
      }

      if ((var3 & 2) != 0) {
         var2 = 0;
      }

      var0.updateMessageBubbleCount(var1, var2);
   }

   private final void updateTab(TabLayout.Tab var1, boolean var2) {
      Object var6;
      TextView var9;
      label42: {
         var6 = null;
         if (var1 != null) {
            View var4 = var1.getCustomView();
            if (var4 != null) {
               var9 = (TextView)var4.findViewById(R.id.tv_item_home_pager_tab_name);
               break label42;
            }
         }

         var9 = null;
      }

      LottieAnimationView var5 = (LottieAnimationView)var6;
      if (var1 != null) {
         View var7 = var1.getCustomView();
         var5 = (LottieAnimationView)var6;
         if (var7 != null) {
            var5 = (LottieAnimationView)var7.findViewById(R.id.lav_item_home_pager_tab_icon);
         }
      }

      if (var5 != null) {
         var5.setSelected(var2);
      }

      int var3;
      Integer var8;
      if (var2) {
         var8 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_home_tab_color_select");
         if (var8 != null) {
            var3 = var8;
         } else {
            var3 = this.getResources().getColor(R.color.brand_blue);
         }

         if (var9 != null) {
            var9.setTextColor(var3);
         }
      } else {
         var8 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_home_tab_color_normal");
         if (var8 != null) {
            var3 = var8;
         } else {
            var3 = this.getResources().getColor(R.color.gray);
         }

         if (var9 != null) {
            var9.setTextColor(var3);
         }
      }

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

   public final void addFragments(List<HomePagerTabItemEntity> var1) {
      Intrinsics.checkNotNullParameter(var1, "fragmentEntities");
      TabLayoutMediator var5 = this.mTabLayoutMediator;
      if (var5 != null) {
         var5.detach();
      }

      this.mTabLayoutMediator = null;
      if (this.mAdapter == null) {
         throw new IllegalArgumentException("homePager need init");
      } else {
         ViewPager2 var12 = this.mViewPager2;
         if (var12 != null) {
            var12.setCurrentItem(0);
         }

         HomePagerAdapter var13 = this.mAdapter;
         if (var13 != null) {
            var13.setFragments(var1);
         }

         HomeTabLayout var7 = this.mTabLayout;
         if (var7 != null) {
            var7.setTabMode(1);
            var7.removeAllTabs();
         }

         LayoutInflater var8 = LayoutInflater.from(this.getContext());
         HomeTabLayout var14;
         if (this.mTabLayout != null && this.mViewPager2 != null) {
            var14 = this.mTabLayout;
            Intrinsics.checkNotNull(var14);
            TabLayout var6 = (TabLayout)var14;
            var12 = this.mViewPager2;
            Intrinsics.checkNotNull(var12);
            TabLayoutMediator var9 = new TabLayoutMediator(var6, var12, true, false, new HomePager$$ExternalSyntheticLambda0(this, var8));
            this.mTabLayoutMediator = var9;
            var9.attach();
         }

         var14 = this.mTabLayout;
         if (var14 != null) {
            int var4 = var14.getTabCount();

            for(int var2 = 0; var2 < var4; ++var2) {
               HomePagerAdapter var10 = this.mAdapter;
               HomePagerTabItemEntity var11;
               if (var10 != null) {
                  var11 = var10.getHomeTabItem(var2);
               } else {
                  var11 = null;
               }

               TabLayout.Tab var15 = var14.getTabAt(var2);
               if (var15 != null) {
                  TabLayout.TabView var16 = var15.view;
                  if (var16 != null) {
                     var16.setOnClickListener((View.OnClickListener)null);
                     boolean var3;
                     if (var11 != null && var11.isTabClick()) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     if (var3 && var11.getOnClickListener() != null) {
                        var16.setOnClickListener(var11.getOnClickListener());
                     }
                  }
               }
            }
         }

      }
   }

   public final Fragment getCurrentFragment() {
      HomePagerAdapter var2 = this.mAdapter;
      Fragment var4;
      if (var2 != null) {
         ViewPager2 var3 = this.mViewPager2;
         int var1;
         if (var3 != null) {
            var1 = var3.getCurrentItem();
         } else {
            var1 = 0;
         }

         var4 = var2.getFragment(var1);
      } else {
         var4 = null;
      }

      return var4;
   }

   public final Integer getCurrentPosition() {
      ViewPager2 var1 = this.mViewPager2;
      Integer var2;
      if (var1 != null) {
         var2 = var1.getCurrentItem();
      } else {
         var2 = null;
      }

      return var2;
   }

   public final Function1<TabLayout.Tab, Unit> getMTabSelectChange() {
      return this.mTabSelectChange;
   }

   public final HomeTabLayout getTabLayout() {
      return this.mTabLayout;
   }

   public final String getTabName(HomePagerTabItemEntity var1) {
      String var2;
      if (var1 != null) {
         String var3;
         if (TextUtils.isEmpty((CharSequence)var1.getTabName()) && var1.getTabNameResId() != 0) {
            var3 = ResourceUtils.getString(var1.getTabNameResId());
         } else {
            var3 = var1.getTabName();
         }

         var2 = var3;
         if (var3 != null) {
            return var2;
         }
      }

      var2 = "";
      return var2;
   }

   public final boolean hasLottieNameFragment(String var1) {
      HomePagerAdapter var3 = this.mAdapter;
      boolean var2;
      if (var3 != null) {
         var2 = var3.hasLottieNameFragment(var1);
      } else {
         var2 = false;
      }

      return var2;
   }

   public final boolean hasNameFragment(String var1) {
      HomePagerAdapter var3 = this.mAdapter;
      boolean var2;
      if (var3 != null) {
         var2 = var3.hasNameFragment(var1);
      } else {
         var2 = false;
      }

      return var2;
   }

   public final void hideTabView() {
      HomeTabLayout var1 = this.mTabLayout;
      if (var1 != null) {
         var1.setVisibility(8);
      }

   }

   public final void init(FragmentActivity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      HomePagerAdapter var3 = new HomePagerAdapter(var1);
      this.mAdapter = var3;
      ViewPager2 var2 = this.mViewPager2;
      if (var2 != null) {
         var2.setAdapter((RecyclerView.Adapter)var3);
      }

   }

   public final void selectItem(int var1) {
      ViewPager2 var2 = this.mViewPager2;
      if (var2 != null) {
         var2.setCurrentItem(var1);
      }

   }

   public final void setBgColor(int var1) {
      ViewPager2 var2 = this.mViewPager2;
      if (var2 != null) {
         var2.setBackgroundColor(var1);
      }

   }

   public final void setInterceptUpdateTab(Function1<? super TabLayout.Tab, Boolean> var1) {
      this.mInterceptUpdateTab = var1;
   }

   public final void setMTabSelectChange(Function1<? super TabLayout.Tab, Unit> var1) {
      this.mTabSelectChange = var1;
   }

   public final void setSelectTab(Function2<? super Integer, ? super HomePagerTabItemEntity, Unit> var1) {
      this.mSelectTab = var1;
   }

   public final void showTabView() {
      HomeTabLayout var1 = this.mTabLayout;
      if (var1 != null) {
         var1.setVisibility(0);
      }

   }

   public final void updateConfig(HomePagerConfigs var1) {
      if (var1 != null) {
         ViewPager2 var2 = this.mViewPager2;
         if (var2 != null) {
            var2.setUserInputEnabled(var1.isUserInputEnabled());
         }

         if (var1.getOffscreenPageLimit() > 0) {
            var2 = this.mViewPager2;
            if (var2 != null) {
               var2.setOffscreenPageLimit(var1.getOffscreenPageLimit());
            }
         }
      }

   }

   public final void updateMessageBubbleCount(int var1, int var2) {
      HomeTabLayout var3 = this.mTabLayout;
      if (var3 != null) {
         View var5 = var3.getPosition(var1);
         if (var5 != null) {
            TextView var4 = (TextView)var5.findViewById(R.id.tv_item_home_pager_tab_message_count);
            if (var4 != null) {
               if (var2 <= 0) {
                  if (var2 == -1) {
                     var4.setVisibility(0);
                     var4.setText((CharSequence)"");
                  } else {
                     var4.setVisibility(8);
                  }
               } else {
                  var4.setVisibility(0);
                  CharSequence var6;
                  if (var2 > 99) {
                     var6 = (CharSequence)"99+";
                  } else {
                     var6 = (CharSequence)String.valueOf(var2);
                  }

                  var4.setText(var6);
               }
            }
         }
      }

   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tpln/view/widget/pager/HomePager$Companion;", "", "()V", "showBubbleCount", "", "view_release"},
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
         int[] var0 = new int[HomePagerImageType.values().length];
         var0[HomePagerImageType.PICTURE.ordinal()] = 1;
         var0[HomePagerImageType.GIF.ordinal()] = 2;
         var0[HomePagerImageType.LOTTIE.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
