package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build.VERSION;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pools;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

@ViewPager.DecorView
public class TabLayout extends HorizontalScrollView {
   private static final int ANIMATION_DURATION = 300;
   static final int DEFAULT_GAP_TEXT_ICON = 8;
   private static final int DEFAULT_HEIGHT = 48;
   private static final int DEFAULT_HEIGHT_WITH_TEXT_ICON = 72;
   private static final int DEF_STYLE_RES;
   static final int FIXED_WRAP_GUTTER_MIN = 16;
   public static final int GRAVITY_CENTER = 1;
   public static final int GRAVITY_FILL = 0;
   public static final int GRAVITY_START = 2;
   public static final int INDICATOR_ANIMATION_MODE_ELASTIC = 1;
   public static final int INDICATOR_ANIMATION_MODE_LINEAR = 0;
   public static final int INDICATOR_GRAVITY_BOTTOM = 0;
   public static final int INDICATOR_GRAVITY_CENTER = 1;
   public static final int INDICATOR_GRAVITY_STRETCH = 3;
   public static final int INDICATOR_GRAVITY_TOP = 2;
   private static final int INVALID_WIDTH = -1;
   private static final String LOG_TAG = "TabLayout";
   public static final int MODE_AUTO = 2;
   public static final int MODE_FIXED = 1;
   public static final int MODE_SCROLLABLE = 0;
   public static final int TAB_LABEL_VISIBILITY_LABELED = 1;
   public static final int TAB_LABEL_VISIBILITY_UNLABELED = 0;
   private static final int TAB_MIN_WIDTH_MARGIN = 56;
   private static final Pools.Pool<Tab> tabPool;
   private AdapterChangeListener adapterChangeListener;
   private int contentInsetStart;
   private BaseOnTabSelectedListener currentVpSelectedListener;
   boolean inlineLabel;
   int mode;
   private TabLayoutOnPageChangeListener pageChangeListener;
   private PagerAdapter pagerAdapter;
   private DataSetObserver pagerAdapterObserver;
   private final int requestedTabMaxWidth;
   private final int requestedTabMinWidth;
   private ValueAnimator scrollAnimator;
   private final int scrollableTabMinWidth;
   private BaseOnTabSelectedListener selectedListener;
   private final ArrayList<BaseOnTabSelectedListener> selectedListeners;
   private Tab selectedTab;
   private boolean setupViewPagerImplicitly;
   final SlidingTabIndicator slidingTabIndicator;
   final int tabBackgroundResId;
   int tabGravity;
   ColorStateList tabIconTint;
   PorterDuff.Mode tabIconTintMode;
   int tabIndicatorAnimationDuration;
   int tabIndicatorAnimationMode;
   boolean tabIndicatorFullWidth;
   int tabIndicatorGravity;
   private TabIndicatorInterpolator tabIndicatorInterpolator;
   int tabMaxWidth;
   int tabPaddingBottom;
   int tabPaddingEnd;
   int tabPaddingStart;
   int tabPaddingTop;
   ColorStateList tabRippleColorStateList;
   Drawable tabSelectedIndicator;
   private int tabSelectedIndicatorColor;
   int tabTextAppearance;
   ColorStateList tabTextColors;
   float tabTextMultiLineSize;
   float tabTextSize;
   private final Pools.Pool<TabView> tabViewPool;
   private final ArrayList<Tab> tabs;
   boolean unboundedRipple;
   ViewPager viewPager;

   static {
      DEF_STYLE_RES = R.style.Widget_Design_TabLayout;
      tabPool = new Pools.SynchronizedPool(16);
   }

   public TabLayout(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public TabLayout(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.tabStyle);
   }

   public TabLayout(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      this.tabs = new ArrayList();
      this.tabSelectedIndicator = new GradientDrawable();
      this.tabSelectedIndicatorColor = 0;
      this.tabMaxWidth = Integer.MAX_VALUE;
      this.selectedListeners = new ArrayList();
      this.tabViewPool = new Pools.SimplePool(12);
      var1 = this.getContext();
      this.setHorizontalScrollBarEnabled(false);
      SlidingTabIndicator var5 = new SlidingTabIndicator(this, var1);
      this.slidingTabIndicator = var5;
      super.addView(var5, 0, new FrameLayout.LayoutParams(-2, -1));
      TypedArray var11 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.TabLayout, var3, var4, R.styleable.TabLayout_tabTextAppearance);
      if (this.getBackground() instanceof ColorDrawable) {
         ColorDrawable var7 = (ColorDrawable)this.getBackground();
         MaterialShapeDrawable var6 = new MaterialShapeDrawable();
         var6.setFillColor(ColorStateList.valueOf(var7.getColor()));
         var6.initializeElevationOverlay(var1);
         var6.setElevation(ViewCompat.getElevation(this));
         ViewCompat.setBackground(this, var6);
      }

      this.setSelectedTabIndicator(MaterialResources.getDrawable(var1, var11, R.styleable.TabLayout_tabIndicator));
      this.setSelectedTabIndicatorColor(var11.getColor(R.styleable.TabLayout_tabIndicatorColor, 0));
      var5.setSelectedIndicatorHeight(var11.getDimensionPixelSize(R.styleable.TabLayout_tabIndicatorHeight, -1));
      this.setSelectedTabIndicatorGravity(var11.getInt(R.styleable.TabLayout_tabIndicatorGravity, 0));
      this.setTabIndicatorFullWidth(var11.getBoolean(R.styleable.TabLayout_tabIndicatorFullWidth, true));
      this.setTabIndicatorAnimationMode(var11.getInt(R.styleable.TabLayout_tabIndicatorAnimationMode, 0));
      var3 = var11.getDimensionPixelSize(R.styleable.TabLayout_tabPadding, 0);
      this.tabPaddingBottom = var3;
      this.tabPaddingEnd = var3;
      this.tabPaddingTop = var3;
      this.tabPaddingStart = var3;
      this.tabPaddingStart = var11.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingStart, this.tabPaddingStart);
      this.tabPaddingTop = var11.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingTop, this.tabPaddingTop);
      this.tabPaddingEnd = var11.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingEnd, this.tabPaddingEnd);
      this.tabPaddingBottom = var11.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingBottom, this.tabPaddingBottom);
      var3 = var11.getResourceId(R.styleable.TabLayout_tabTextAppearance, R.style.TextAppearance_Design_Tab);
      this.tabTextAppearance = var3;
      TypedArray var12 = var1.obtainStyledAttributes(var3, androidx.appcompat.R.styleable.TextAppearance);

      try {
         this.tabTextSize = (float)var12.getDimensionPixelSize(androidx.appcompat.R.styleable.TextAppearance_android_textSize, 0);
         this.tabTextColors = MaterialResources.getColorStateList(var1, var12, androidx.appcompat.R.styleable.TextAppearance_android_textColor);
      } finally {
         var12.recycle();
      }

      if (var11.hasValue(R.styleable.TabLayout_tabTextColor)) {
         this.tabTextColors = MaterialResources.getColorStateList(var1, var11, R.styleable.TabLayout_tabTextColor);
      }

      if (var11.hasValue(R.styleable.TabLayout_tabSelectedTextColor)) {
         var3 = var11.getColor(R.styleable.TabLayout_tabSelectedTextColor, 0);
         this.tabTextColors = createColorStateList(this.tabTextColors.getDefaultColor(), var3);
      }

      this.tabIconTint = MaterialResources.getColorStateList(var1, var11, R.styleable.TabLayout_tabIconTint);
      this.tabIconTintMode = ViewUtils.parseTintMode(var11.getInt(R.styleable.TabLayout_tabIconTintMode, -1), (PorterDuff.Mode)null);
      this.tabRippleColorStateList = MaterialResources.getColorStateList(var1, var11, R.styleable.TabLayout_tabRippleColor);
      this.tabIndicatorAnimationDuration = var11.getInt(R.styleable.TabLayout_tabIndicatorAnimationDuration, 300);
      this.requestedTabMinWidth = var11.getDimensionPixelSize(R.styleable.TabLayout_tabMinWidth, -1);
      this.requestedTabMaxWidth = var11.getDimensionPixelSize(R.styleable.TabLayout_tabMaxWidth, -1);
      this.tabBackgroundResId = var11.getResourceId(R.styleable.TabLayout_tabBackground, 0);
      this.contentInsetStart = var11.getDimensionPixelSize(R.styleable.TabLayout_tabContentStart, 0);
      this.mode = var11.getInt(R.styleable.TabLayout_tabMode, 1);
      this.tabGravity = var11.getInt(R.styleable.TabLayout_tabGravity, 0);
      this.inlineLabel = var11.getBoolean(R.styleable.TabLayout_tabInlineLabel, false);
      this.unboundedRipple = var11.getBoolean(R.styleable.TabLayout_tabUnboundedRipple, false);
      var11.recycle();
      Resources var10 = this.getResources();
      this.tabTextMultiLineSize = (float)var10.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
      this.scrollableTabMinWidth = var10.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
      this.applyModeAndGravity();
   }

   private void addTabFromItemView(TabItem var1) {
      Tab var2 = this.newTab();
      if (var1.text != null) {
         var2.setText(var1.text);
      }

      if (var1.icon != null) {
         var2.setIcon(var1.icon);
      }

      if (var1.customLayout != 0) {
         var2.setCustomView(var1.customLayout);
      }

      if (!TextUtils.isEmpty(var1.getContentDescription())) {
         var2.setContentDescription(var1.getContentDescription());
      }

      this.addTab(var2);
   }

   private void addTabView(Tab var1) {
      TabView var2 = var1.view;
      var2.setSelected(false);
      var2.setActivated(false);
      this.slidingTabIndicator.addView(var2, var1.getPosition(), this.createLayoutParamsForTabs());
   }

   private void addViewInternal(View var1) {
      if (var1 instanceof TabItem) {
         this.addTabFromItemView((TabItem)var1);
      } else {
         throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
      }
   }

   private void animateToTab(int var1) {
      if (var1 != -1) {
         if (this.getWindowToken() != null && ViewCompat.isLaidOut(this) && !this.slidingTabIndicator.childrenNeedLayout()) {
            int var3 = this.getScrollX();
            int var2 = this.calculateScrollXForTab(var1, 0.0F);
            if (var3 != var2) {
               this.ensureScrollAnimator();
               this.scrollAnimator.setIntValues(new int[]{var3, var2});
               this.scrollAnimator.start();
            }

            this.slidingTabIndicator.animateIndicatorToPosition(var1, this.tabIndicatorAnimationDuration);
         } else {
            this.setScrollPosition(var1, 0.0F, true);
         }
      }
   }

   private void applyGravityForModeScrollable(int var1) {
      if (var1 != 0) {
         if (var1 == 1) {
            this.slidingTabIndicator.setGravity(1);
            return;
         }

         if (var1 != 2) {
            return;
         }
      } else {
         Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
      }

      this.slidingTabIndicator.setGravity(8388611);
   }

   private void applyModeAndGravity() {
      int var1 = this.mode;
      if (var1 != 0 && var1 != 2) {
         var1 = 0;
      } else {
         var1 = Math.max(0, this.contentInsetStart - this.tabPaddingStart);
      }

      ViewCompat.setPaddingRelative(this.slidingTabIndicator, var1, 0, 0, 0);
      var1 = this.mode;
      if (var1 != 0) {
         if (var1 == 1 || var1 == 2) {
            if (this.tabGravity == 2) {
               Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }

            this.slidingTabIndicator.setGravity(1);
         }
      } else {
         this.applyGravityForModeScrollable(this.tabGravity);
      }

      this.updateTabViews(true);
   }

   private int calculateScrollXForTab(int var1, float var2) {
      int var4 = this.mode;
      int var3 = 0;
      if (var4 != 0 && var4 != 2) {
         return 0;
      } else {
         View var6 = this.slidingTabIndicator.getChildAt(var1);
         ++var1;
         View var5;
         if (var1 < this.slidingTabIndicator.getChildCount()) {
            var5 = this.slidingTabIndicator.getChildAt(var1);
         } else {
            var5 = null;
         }

         if (var6 != null) {
            var1 = var6.getWidth();
         } else {
            var1 = 0;
         }

         if (var5 != null) {
            var3 = var5.getWidth();
         }

         var4 = var6.getLeft() + var1 / 2 - this.getWidth() / 2;
         var1 = (int)((float)(var1 + var3) * 0.5F * var2);
         if (ViewCompat.getLayoutDirection(this) == 0) {
            var1 += var4;
         } else {
            var1 = var4 - var1;
         }

         return var1;
      }
   }

   private void configureTab(Tab var1, int var2) {
      var1.setPosition(var2);
      this.tabs.add(var2, var1);
      int var3 = this.tabs.size();

      while(true) {
         ++var2;
         if (var2 >= var3) {
            return;
         }

         ((Tab)this.tabs.get(var2)).setPosition(var2);
      }
   }

   private static ColorStateList createColorStateList(int var0, int var1) {
      return new ColorStateList(new int[][]{SELECTED_STATE_SET, EMPTY_STATE_SET}, new int[]{var1, var0});
   }

   private LinearLayout.LayoutParams createLayoutParamsForTabs() {
      LinearLayout.LayoutParams var1 = new LinearLayout.LayoutParams(-2, -1);
      this.updateTabViewLayoutParams(var1);
      return var1;
   }

   private TabView createTabView(Tab var1) {
      Pools.Pool var2 = this.tabViewPool;
      TabView var4;
      if (var2 != null) {
         var4 = (TabView)var2.acquire();
      } else {
         var4 = null;
      }

      TabView var3 = var4;
      if (var4 == null) {
         var3 = new TabView(this, this.getContext());
      }

      var3.setTab(var1);
      var3.setFocusable(true);
      var3.setMinimumWidth(this.getTabMinWidth());
      if (TextUtils.isEmpty(var1.contentDesc)) {
         var3.setContentDescription(var1.text);
      } else {
         var3.setContentDescription(var1.contentDesc);
      }

      return var3;
   }

   private void dispatchTabReselected(Tab var1) {
      for(int var2 = this.selectedListeners.size() - 1; var2 >= 0; --var2) {
         ((BaseOnTabSelectedListener)this.selectedListeners.get(var2)).onTabReselected(var1);
      }

   }

   private void dispatchTabSelected(Tab var1) {
      for(int var2 = this.selectedListeners.size() - 1; var2 >= 0; --var2) {
         ((BaseOnTabSelectedListener)this.selectedListeners.get(var2)).onTabSelected(var1);
      }

   }

   private void dispatchTabUnselected(Tab var1) {
      for(int var2 = this.selectedListeners.size() - 1; var2 >= 0; --var2) {
         ((BaseOnTabSelectedListener)this.selectedListeners.get(var2)).onTabUnselected(var1);
      }

   }

   private void ensureScrollAnimator() {
      if (this.scrollAnimator == null) {
         ValueAnimator var1 = new ValueAnimator();
         this.scrollAnimator = var1;
         var1.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
         this.scrollAnimator.setDuration((long)this.tabIndicatorAnimationDuration);
         this.scrollAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            final TabLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               this.this$0.scrollTo((Integer)var1.getAnimatedValue(), 0);
            }
         });
      }

   }

   private int getDefaultHeight() {
      int var4 = this.tabs.size();
      boolean var3 = false;
      int var1 = 0;

      boolean var2;
      while(true) {
         var2 = var3;
         if (var1 >= var4) {
            break;
         }

         Tab var5 = (Tab)this.tabs.get(var1);
         if (var5 != null && var5.getIcon() != null && !TextUtils.isEmpty(var5.getText())) {
            var2 = true;
            break;
         }

         ++var1;
      }

      byte var6;
      if (var2 && !this.inlineLabel) {
         var6 = 72;
      } else {
         var6 = 48;
      }

      return var6;
   }

   private int getTabMinWidth() {
      int var1 = this.requestedTabMinWidth;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = this.mode;
         if (var1 != 0 && var1 != 2) {
            var1 = 0;
         } else {
            var1 = this.scrollableTabMinWidth;
         }

         return var1;
      }
   }

   private int getTabScrollRange() {
      return Math.max(0, this.slidingTabIndicator.getWidth() - this.getWidth() - this.getPaddingLeft() - this.getPaddingRight());
   }

   private void removeTabViewAt(int var1) {
      TabView var2 = (TabView)this.slidingTabIndicator.getChildAt(var1);
      this.slidingTabIndicator.removeViewAt(var1);
      if (var2 != null) {
         var2.reset();
         this.tabViewPool.release(var2);
      }

      this.requestLayout();
   }

   private void setSelectedTabView(int var1) {
      int var3 = this.slidingTabIndicator.getChildCount();
      if (var1 < var3) {
         for(int var2 = 0; var2 < var3; ++var2) {
            View var6 = this.slidingTabIndicator.getChildAt(var2);
            boolean var5 = true;
            boolean var4;
            if (var2 == var1) {
               var4 = true;
            } else {
               var4 = false;
            }

            var6.setSelected(var4);
            if (var2 == var1) {
               var4 = var5;
            } else {
               var4 = false;
            }

            var6.setActivated(var4);
         }
      }

   }

   private void setupWithViewPager(ViewPager var1, boolean var2, boolean var3) {
      ViewPager var4 = this.viewPager;
      if (var4 != null) {
         TabLayoutOnPageChangeListener var5 = this.pageChangeListener;
         if (var5 != null) {
            var4.removeOnPageChangeListener(var5);
         }

         AdapterChangeListener var8 = this.adapterChangeListener;
         if (var8 != null) {
            this.viewPager.removeOnAdapterChangeListener(var8);
         }
      }

      BaseOnTabSelectedListener var9 = this.currentVpSelectedListener;
      if (var9 != null) {
         this.removeOnTabSelectedListener(var9);
         this.currentVpSelectedListener = null;
      }

      if (var1 != null) {
         this.viewPager = var1;
         if (this.pageChangeListener == null) {
            this.pageChangeListener = new TabLayoutOnPageChangeListener(this);
         }

         this.pageChangeListener.reset();
         var1.addOnPageChangeListener(this.pageChangeListener);
         ViewPagerOnTabSelectedListener var6 = new ViewPagerOnTabSelectedListener(var1);
         this.currentVpSelectedListener = var6;
         this.addOnTabSelectedListener((BaseOnTabSelectedListener)var6);
         PagerAdapter var7 = var1.getAdapter();
         if (var7 != null) {
            this.setPagerAdapter(var7, var2);
         }

         if (this.adapterChangeListener == null) {
            this.adapterChangeListener = new AdapterChangeListener(this);
         }

         this.adapterChangeListener.setAutoRefresh(var2);
         var1.addOnAdapterChangeListener(this.adapterChangeListener);
         this.setScrollPosition(var1.getCurrentItem(), 0.0F, true);
      } else {
         this.viewPager = null;
         this.setPagerAdapter((PagerAdapter)null, false);
      }

      this.setupViewPagerImplicitly = var3;
   }

   private void updateAllTabs() {
      int var2 = this.tabs.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         ((Tab)this.tabs.get(var1)).updateView();
      }

   }

   private void updateTabViewLayoutParams(LinearLayout.LayoutParams var1) {
      if (this.mode == 1 && this.tabGravity == 0) {
         var1.width = 0;
         var1.weight = 1.0F;
      } else {
         var1.width = -2;
         var1.weight = 0.0F;
      }

   }

   @Deprecated
   public void addOnTabSelectedListener(BaseOnTabSelectedListener var1) {
      if (!this.selectedListeners.contains(var1)) {
         this.selectedListeners.add(var1);
      }

   }

   public void addOnTabSelectedListener(OnTabSelectedListener var1) {
      this.addOnTabSelectedListener((BaseOnTabSelectedListener)var1);
   }

   public void addTab(Tab var1) {
      this.addTab(var1, this.tabs.isEmpty());
   }

   public void addTab(Tab var1, int var2) {
      this.addTab(var1, var2, this.tabs.isEmpty());
   }

   public void addTab(Tab var1, int var2, boolean var3) {
      if (var1.parent == this) {
         this.configureTab(var1, var2);
         this.addTabView(var1);
         if (var3) {
            var1.select();
         }

      } else {
         throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
      }
   }

   public void addTab(Tab var1, boolean var2) {
      this.addTab(var1, this.tabs.size(), var2);
   }

   public void addView(View var1) {
      this.addViewInternal(var1);
   }

   public void addView(View var1, int var2) {
      this.addViewInternal(var1);
   }

   public void addView(View var1, int var2, ViewGroup.LayoutParams var3) {
      this.addViewInternal(var1);
   }

   public void addView(View var1, ViewGroup.LayoutParams var2) {
      this.addViewInternal(var1);
   }

   public void clearOnTabSelectedListeners() {
      this.selectedListeners.clear();
   }

   protected Tab createTabFromPool() {
      Tab var2 = (Tab)tabPool.acquire();
      Tab var1 = var2;
      if (var2 == null) {
         var1 = new Tab();
      }

      return var1;
   }

   public FrameLayout.LayoutParams generateLayoutParams(AttributeSet var1) {
      return this.generateDefaultLayoutParams();
   }

   public int getSelectedTabPosition() {
      Tab var2 = this.selectedTab;
      int var1;
      if (var2 != null) {
         var1 = var2.getPosition();
      } else {
         var1 = -1;
      }

      return var1;
   }

   public Tab getTabAt(int var1) {
      Tab var2;
      if (var1 >= 0 && var1 < this.getTabCount()) {
         var2 = (Tab)this.tabs.get(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public int getTabCount() {
      return this.tabs.size();
   }

   public int getTabGravity() {
      return this.tabGravity;
   }

   public ColorStateList getTabIconTint() {
      return this.tabIconTint;
   }

   public int getTabIndicatorAnimationMode() {
      return this.tabIndicatorAnimationMode;
   }

   public int getTabIndicatorGravity() {
      return this.tabIndicatorGravity;
   }

   int getTabMaxWidth() {
      return this.tabMaxWidth;
   }

   public int getTabMode() {
      return this.mode;
   }

   public ColorStateList getTabRippleColor() {
      return this.tabRippleColorStateList;
   }

   public Drawable getTabSelectedIndicator() {
      return this.tabSelectedIndicator;
   }

   public ColorStateList getTabTextColors() {
      return this.tabTextColors;
   }

   public boolean hasUnboundedRipple() {
      return this.unboundedRipple;
   }

   public boolean isInlineLabel() {
      return this.inlineLabel;
   }

   public boolean isTabIndicatorFullWidth() {
      return this.tabIndicatorFullWidth;
   }

   public Tab newTab() {
      Tab var1 = this.createTabFromPool();
      var1.parent = this;
      var1.view = this.createTabView(var1);
      if (var1.id != -1) {
         var1.view.setId(var1.id);
      }

      return var1;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      MaterialShapeUtils.setParentAbsoluteElevation(this);
      if (this.viewPager == null) {
         ViewParent var1 = this.getParent();
         if (var1 instanceof ViewPager) {
            this.setupWithViewPager((ViewPager)var1, true, true);
         }
      }

   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      if (this.setupViewPagerImplicitly) {
         this.setupWithViewPager((ViewPager)null);
         this.setupViewPagerImplicitly = false;
      }

   }

   protected void onDraw(Canvas var1) {
      for(int var2 = 0; var2 < this.slidingTabIndicator.getChildCount(); ++var2) {
         View var3 = this.slidingTabIndicator.getChildAt(var2);
         if (var3 instanceof TabView) {
            ((TabView)var3).drawBackground(var1);
         }
      }

      super.onDraw(var1);
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      AccessibilityNodeInfoCompat.wrap(var1).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, this.getTabCount(), false, 1));
   }

   protected void onMeasure(int var1, int var2) {
      int var5 = Math.round(ViewUtils.dpToPx(this.getContext(), this.getDefaultHeight()));
      int var3 = MeasureSpec.getMode(var2);
      boolean var4 = false;
      if (var3 != Integer.MIN_VALUE) {
         if (var3 != 0) {
            var3 = var2;
         } else {
            var3 = MeasureSpec.makeMeasureSpec(var5 + this.getPaddingTop() + this.getPaddingBottom(), 1073741824);
         }
      } else {
         var3 = var2;
         if (this.getChildCount() == 1) {
            var3 = var2;
            if (MeasureSpec.getSize(var2) >= var5) {
               this.getChildAt(0).setMinimumHeight(var5);
               var3 = var2;
            }
         }
      }

      var5 = MeasureSpec.getSize(var1);
      if (MeasureSpec.getMode(var1) != 0) {
         var2 = this.requestedTabMaxWidth;
         if (var2 <= 0) {
            var2 = (int)((float)var5 - ViewUtils.dpToPx(this.getContext(), 56));
         }

         this.tabMaxWidth = var2;
      }

      super.onMeasure(var1, var3);
      if (this.getChildCount() == 1) {
         View var6;
         boolean var7;
         label46: {
            label45: {
               var6 = this.getChildAt(0);
               var1 = this.mode;
               if (var1 != 0) {
                  if (var1 == 1) {
                     var7 = var4;
                     if (var6.getMeasuredWidth() == this.getMeasuredWidth()) {
                        break label46;
                     }
                     break label45;
                  }

                  if (var1 != 2) {
                     var7 = var4;
                     break label46;
                  }
               }

               var7 = var4;
               if (var6.getMeasuredWidth() >= this.getMeasuredWidth()) {
                  break label46;
               }
            }

            var7 = true;
         }

         if (var7) {
            var1 = getChildMeasureSpec(var3, this.getPaddingTop() + this.getPaddingBottom(), var6.getLayoutParams().height);
            var6.measure(MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 1073741824), var1);
         }
      }

   }

   void populateFromPagerAdapter() {
      this.removeAllTabs();
      PagerAdapter var3 = this.pagerAdapter;
      if (var3 != null) {
         int var2 = var3.getCount();

         int var1;
         for(var1 = 0; var1 < var2; ++var1) {
            this.addTab(this.newTab().setText(this.pagerAdapter.getPageTitle(var1)), false);
         }

         ViewPager var4 = this.viewPager;
         if (var4 != null && var2 > 0) {
            var1 = var4.getCurrentItem();
            if (var1 != this.getSelectedTabPosition() && var1 < this.getTabCount()) {
               this.selectTab(this.getTabAt(var1));
            }
         }
      }

   }

   protected boolean releaseFromTabPool(Tab var1) {
      return tabPool.release(var1);
   }

   public void removeAllTabs() {
      for(int var1 = this.slidingTabIndicator.getChildCount() - 1; var1 >= 0; --var1) {
         this.removeTabViewAt(var1);
      }

      Iterator var3 = this.tabs.iterator();

      while(var3.hasNext()) {
         Tab var2 = (Tab)var3.next();
         var3.remove();
         var2.reset();
         this.releaseFromTabPool(var2);
      }

      this.selectedTab = null;
   }

   @Deprecated
   public void removeOnTabSelectedListener(BaseOnTabSelectedListener var1) {
      this.selectedListeners.remove(var1);
   }

   public void removeOnTabSelectedListener(OnTabSelectedListener var1) {
      this.removeOnTabSelectedListener((BaseOnTabSelectedListener)var1);
   }

   public void removeTab(Tab var1) {
      if (var1.parent == this) {
         this.removeTabAt(var1.getPosition());
      } else {
         throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
      }
   }

   public void removeTabAt(int var1) {
      Tab var5 = this.selectedTab;
      int var2;
      if (var5 != null) {
         var2 = var5.getPosition();
      } else {
         var2 = 0;
      }

      this.removeTabViewAt(var1);
      var5 = (Tab)this.tabs.remove(var1);
      if (var5 != null) {
         var5.reset();
         this.releaseFromTabPool(var5);
      }

      int var4 = this.tabs.size();

      for(int var3 = var1; var3 < var4; ++var3) {
         ((Tab)this.tabs.get(var3)).setPosition(var3);
      }

      if (var2 == var1) {
         if (this.tabs.isEmpty()) {
            var5 = null;
         } else {
            var5 = (Tab)this.tabs.get(Math.max(0, var1 - 1));
         }

         this.selectTab(var5);
      }

   }

   public void selectTab(Tab var1) {
      this.selectTab(var1, true);
   }

   public void selectTab(Tab var1, boolean var2) {
      Tab var4 = this.selectedTab;
      if (var4 == var1) {
         if (var4 != null) {
            this.dispatchTabReselected(var1);
            this.animateToTab(var1.getPosition());
         }
      } else {
         int var3;
         if (var1 != null) {
            var3 = var1.getPosition();
         } else {
            var3 = -1;
         }

         if (var2) {
            if ((var4 == null || var4.getPosition() == -1) && var3 != -1) {
               this.setScrollPosition(var3, 0.0F, true);
            } else {
               this.animateToTab(var3);
            }

            if (var3 != -1) {
               this.setSelectedTabView(var3);
            }
         }

         this.selectedTab = var1;
         if (var4 != null) {
            this.dispatchTabUnselected(var4);
         }

         if (var1 != null) {
            this.dispatchTabSelected(var1);
         }
      }

   }

   public void setElevation(float var1) {
      super.setElevation(var1);
      MaterialShapeUtils.setElevation(this, var1);
   }

   public void setInlineLabel(boolean var1) {
      if (this.inlineLabel != var1) {
         this.inlineLabel = var1;

         for(int var2 = 0; var2 < this.slidingTabIndicator.getChildCount(); ++var2) {
            View var3 = this.slidingTabIndicator.getChildAt(var2);
            if (var3 instanceof TabView) {
               ((TabView)var3).updateOrientation();
            }
         }

         this.applyModeAndGravity();
      }

   }

   public void setInlineLabelResource(int var1) {
      this.setInlineLabel(this.getResources().getBoolean(var1));
   }

   @Deprecated
   public void setOnTabSelectedListener(BaseOnTabSelectedListener var1) {
      BaseOnTabSelectedListener var2 = this.selectedListener;
      if (var2 != null) {
         this.removeOnTabSelectedListener(var2);
      }

      this.selectedListener = var1;
      if (var1 != null) {
         this.addOnTabSelectedListener(var1);
      }

   }

   @Deprecated
   public void setOnTabSelectedListener(OnTabSelectedListener var1) {
      this.setOnTabSelectedListener((BaseOnTabSelectedListener)var1);
   }

   void setPagerAdapter(PagerAdapter var1, boolean var2) {
      PagerAdapter var4 = this.pagerAdapter;
      if (var4 != null) {
         DataSetObserver var3 = this.pagerAdapterObserver;
         if (var3 != null) {
            var4.unregisterDataSetObserver(var3);
         }
      }

      this.pagerAdapter = var1;
      if (var2 && var1 != null) {
         if (this.pagerAdapterObserver == null) {
            this.pagerAdapterObserver = new PagerAdapterObserver(this);
         }

         var1.registerDataSetObserver(this.pagerAdapterObserver);
      }

      this.populateFromPagerAdapter();
   }

   void setScrollAnimatorListener(Animator.AnimatorListener var1) {
      this.ensureScrollAnimator();
      this.scrollAnimator.addListener(var1);
   }

   public void setScrollPosition(int var1, float var2, boolean var3) {
      this.setScrollPosition(var1, var2, var3, true);
   }

   public void setScrollPosition(int var1, float var2, boolean var3, boolean var4) {
      int var5 = Math.round((float)var1 + var2);
      if (var5 >= 0 && var5 < this.slidingTabIndicator.getChildCount()) {
         if (var4) {
            this.slidingTabIndicator.setIndicatorPositionFromTabPosition(var1, var2);
         }

         ValueAnimator var6 = this.scrollAnimator;
         if (var6 != null && var6.isRunning()) {
            this.scrollAnimator.cancel();
         }

         this.scrollTo(this.calculateScrollXForTab(var1, var2), 0);
         if (var3) {
            this.setSelectedTabView(var5);
         }
      }

   }

   public void setSelectedTabIndicator(int var1) {
      if (var1 != 0) {
         this.setSelectedTabIndicator(AppCompatResources.getDrawable(this.getContext(), var1));
      } else {
         this.setSelectedTabIndicator((Drawable)null);
      }

   }

   public void setSelectedTabIndicator(Drawable var1) {
      if (this.tabSelectedIndicator != var1) {
         if (var1 == null) {
            var1 = new GradientDrawable();
         }

         this.tabSelectedIndicator = (Drawable)var1;
      }

   }

   public void setSelectedTabIndicatorColor(int var1) {
      this.tabSelectedIndicatorColor = var1;
   }

   public void setSelectedTabIndicatorGravity(int var1) {
      if (this.tabIndicatorGravity != var1) {
         this.tabIndicatorGravity = var1;
         ViewCompat.postInvalidateOnAnimation(this.slidingTabIndicator);
      }

   }

   @Deprecated
   public void setSelectedTabIndicatorHeight(int var1) {
      this.slidingTabIndicator.setSelectedIndicatorHeight(var1);
   }

   public void setTabGravity(int var1) {
      if (this.tabGravity != var1) {
         this.tabGravity = var1;
         this.applyModeAndGravity();
      }

   }

   public void setTabIconTint(ColorStateList var1) {
      if (this.tabIconTint != var1) {
         this.tabIconTint = var1;
         this.updateAllTabs();
      }

   }

   public void setTabIconTintResource(int var1) {
      this.setTabIconTint(AppCompatResources.getColorStateList(this.getContext(), var1));
   }

   public void setTabIndicatorAnimationMode(int var1) {
      this.tabIndicatorAnimationMode = var1;
      if (var1 != 0) {
         if (var1 != 1) {
            StringBuilder var2 = new StringBuilder();
            var2.append(var1);
            var2.append(" is not a valid TabIndicatorAnimationMode");
            throw new IllegalArgumentException(var2.toString());
         }

         this.tabIndicatorInterpolator = new ElasticTabIndicatorInterpolator();
      } else {
         this.tabIndicatorInterpolator = new TabIndicatorInterpolator();
      }

   }

   public void setTabIndicatorFullWidth(boolean var1) {
      this.tabIndicatorFullWidth = var1;
      ViewCompat.postInvalidateOnAnimation(this.slidingTabIndicator);
   }

   public void setTabMode(int var1) {
      if (var1 != this.mode) {
         this.mode = var1;
         this.applyModeAndGravity();
      }

   }

   public void setTabRippleColor(ColorStateList var1) {
      if (this.tabRippleColorStateList != var1) {
         this.tabRippleColorStateList = var1;

         for(int var2 = 0; var2 < this.slidingTabIndicator.getChildCount(); ++var2) {
            View var3 = this.slidingTabIndicator.getChildAt(var2);
            if (var3 instanceof TabView) {
               ((TabView)var3).updateBackgroundDrawable(this.getContext());
            }
         }
      }

   }

   public void setTabRippleColorResource(int var1) {
      this.setTabRippleColor(AppCompatResources.getColorStateList(this.getContext(), var1));
   }

   public void setTabTextColors(int var1, int var2) {
      this.setTabTextColors(createColorStateList(var1, var2));
   }

   public void setTabTextColors(ColorStateList var1) {
      if (this.tabTextColors != var1) {
         this.tabTextColors = var1;
         this.updateAllTabs();
      }

   }

   @Deprecated
   public void setTabsFromPagerAdapter(PagerAdapter var1) {
      this.setPagerAdapter(var1, false);
   }

   public void setUnboundedRipple(boolean var1) {
      if (this.unboundedRipple != var1) {
         this.unboundedRipple = var1;

         for(int var2 = 0; var2 < this.slidingTabIndicator.getChildCount(); ++var2) {
            View var3 = this.slidingTabIndicator.getChildAt(var2);
            if (var3 instanceof TabView) {
               ((TabView)var3).updateBackgroundDrawable(this.getContext());
            }
         }
      }

   }

   public void setUnboundedRippleResource(int var1) {
      this.setUnboundedRipple(this.getResources().getBoolean(var1));
   }

   public void setupWithViewPager(ViewPager var1) {
      this.setupWithViewPager(var1, true);
   }

   public void setupWithViewPager(ViewPager var1, boolean var2) {
      this.setupWithViewPager(var1, var2, false);
   }

   public boolean shouldDelayChildPressedState() {
      boolean var1;
      if (this.getTabScrollRange() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   void updateTabViews(boolean var1) {
      for(int var2 = 0; var2 < this.slidingTabIndicator.getChildCount(); ++var2) {
         View var3 = this.slidingTabIndicator.getChildAt(var2);
         var3.setMinimumWidth(this.getTabMinWidth());
         this.updateTabViewLayoutParams((LinearLayout.LayoutParams)var3.getLayoutParams());
         if (var1) {
            var3.requestLayout();
         }
      }

   }

   private class AdapterChangeListener implements ViewPager.OnAdapterChangeListener {
      private boolean autoRefresh;
      final TabLayout this$0;

      AdapterChangeListener(TabLayout var1) {
         this.this$0 = var1;
      }

      public void onAdapterChanged(ViewPager var1, PagerAdapter var2, PagerAdapter var3) {
         if (this.this$0.viewPager == var1) {
            this.this$0.setPagerAdapter(var3, this.autoRefresh);
         }

      }

      void setAutoRefresh(boolean var1) {
         this.autoRefresh = var1;
      }
   }

   @Deprecated
   public interface BaseOnTabSelectedListener<T extends Tab> {
      void onTabReselected(T var1);

      void onTabSelected(T var1);

      void onTabUnselected(T var1);
   }

   public @interface LabelVisibility {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Mode {
   }

   public interface OnTabSelectedListener extends BaseOnTabSelectedListener<Tab> {
   }

   private class PagerAdapterObserver extends DataSetObserver {
      final TabLayout this$0;

      PagerAdapterObserver(TabLayout var1) {
         this.this$0 = var1;
      }

      public void onChanged() {
         this.this$0.populateFromPagerAdapter();
      }

      public void onInvalidated() {
         this.this$0.populateFromPagerAdapter();
      }
   }

   class SlidingTabIndicator extends LinearLayout {
      ValueAnimator indicatorAnimator;
      private int layoutDirection;
      int selectedPosition;
      float selectionOffset;
      final TabLayout this$0;

      SlidingTabIndicator(TabLayout var1, Context var2) {
         super(var2);
         this.this$0 = var1;
         this.selectedPosition = -1;
         this.layoutDirection = -1;
         this.setWillNotDraw(false);
      }

      private void jumpIndicatorToSelectedPosition() {
         View var1 = this.getChildAt(this.selectedPosition);
         TabIndicatorInterpolator var2 = this.this$0.tabIndicatorInterpolator;
         TabLayout var3 = this.this$0;
         var2.setIndicatorBoundsForTab(var3, var1, var3.tabSelectedIndicator);
      }

      private void tweenIndicatorPosition(View var1, View var2, float var3) {
         boolean var4;
         if (var1 != null && var1.getWidth() > 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            TabIndicatorInterpolator var6 = this.this$0.tabIndicatorInterpolator;
            TabLayout var5 = this.this$0;
            var6.setIndicatorBoundsForOffset(var5, var1, var2, var3, var5.tabSelectedIndicator);
         } else {
            this.this$0.tabSelectedIndicator.setBounds(-1, this.this$0.tabSelectedIndicator.getBounds().top, -1, this.this$0.tabSelectedIndicator.getBounds().bottom);
         }

         ViewCompat.postInvalidateOnAnimation(this);
      }

      private void updateOrRecreateIndicatorAnimation(boolean var1, int var2, int var3) {
         View var5 = this.getChildAt(this.selectedPosition);
         View var4 = this.getChildAt(var2);
         if (var4 == null) {
            this.jumpIndicatorToSelectedPosition();
         } else {
            ValueAnimator.AnimatorUpdateListener var7 = new ValueAnimator.AnimatorUpdateListener(this, var5, var4) {
               final SlidingTabIndicator this$1;
               final View val$currentView;
               final View val$targetView;

               {
                  this.this$1 = var1;
                  this.val$currentView = var2;
                  this.val$targetView = var3;
               }

               public void onAnimationUpdate(ValueAnimator var1) {
                  this.this$1.tweenIndicatorPosition(this.val$currentView, this.val$targetView, var1.getAnimatedFraction());
               }
            };
            if (var1) {
               ValueAnimator var6 = new ValueAnimator();
               this.indicatorAnimator = var6;
               var6.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
               var6.setDuration((long)var3);
               var6.setFloatValues(new float[]{0.0F, 1.0F});
               var6.addUpdateListener(var7);
               var6.addListener(new AnimatorListenerAdapter(this, var2) {
                  final SlidingTabIndicator this$1;
                  final int val$position;

                  {
                     this.this$1 = var1;
                     this.val$position = var2;
                  }

                  public void onAnimationEnd(Animator var1) {
                     this.this$1.selectedPosition = this.val$position;
                  }

                  public void onAnimationStart(Animator var1) {
                     this.this$1.selectedPosition = this.val$position;
                  }
               });
               var6.start();
            } else {
               this.indicatorAnimator.removeAllUpdateListeners();
               this.indicatorAnimator.addUpdateListener(var7);
            }

         }
      }

      void animateIndicatorToPosition(int var1, int var2) {
         ValueAnimator var3 = this.indicatorAnimator;
         if (var3 != null && var3.isRunning()) {
            this.indicatorAnimator.cancel();
         }

         this.updateOrRecreateIndicatorAnimation(true, var1, var2);
      }

      boolean childrenNeedLayout() {
         int var2 = this.getChildCount();

         for(int var1 = 0; var1 < var2; ++var1) {
            if (this.getChildAt(var1).getWidth() <= 0) {
               return true;
            }
         }

         return false;
      }

      public void draw(Canvas var1) {
         int var3 = this.this$0.tabSelectedIndicator.getBounds().height();
         int var2 = var3;
         if (var3 < 0) {
            var2 = this.this$0.tabSelectedIndicator.getIntrinsicHeight();
         }

         int var5 = this.this$0.tabIndicatorGravity;
         byte var4 = 0;
         if (var5 != 0) {
            if (var5 != 1) {
               var3 = var4;
               if (var5 != 2) {
                  if (var5 != 3) {
                     var2 = 0;
                     var3 = var4;
                  } else {
                     var2 = this.getHeight();
                     var3 = var4;
                  }
               }
            } else {
               var3 = (this.getHeight() - var2) / 2;
               var2 = (this.getHeight() + var2) / 2;
            }
         } else {
            var3 = this.getHeight() - var2;
            var2 = this.getHeight();
         }

         if (this.this$0.tabSelectedIndicator.getBounds().width() > 0) {
            Rect var6 = this.this$0.tabSelectedIndicator.getBounds();
            this.this$0.tabSelectedIndicator.setBounds(var6.left, var3, var6.right, var2);
            Drawable var7 = this.this$0.tabSelectedIndicator;
            Drawable var8 = var7;
            if (this.this$0.tabSelectedIndicatorColor != 0) {
               var8 = DrawableCompat.wrap(var7);
               if (VERSION.SDK_INT == 21) {
                  var8.setColorFilter(this.this$0.tabSelectedIndicatorColor, android.graphics.PorterDuff.Mode.SRC_IN);
               } else {
                  DrawableCompat.setTint(var8, this.this$0.tabSelectedIndicatorColor);
               }
            }

            var8.draw(var1);
         }

         super.draw(var1);
      }

      float getIndicatorPosition() {
         return (float)this.selectedPosition + this.selectionOffset;
      }

      protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
         super.onLayout(var1, var2, var3, var4, var5);
         ValueAnimator var6 = this.indicatorAnimator;
         if (var6 != null && var6.isRunning()) {
            this.updateOrRecreateIndicatorAnimation(false, this.selectedPosition, -1);
         } else {
            this.jumpIndicatorToSelectedPosition();
         }

      }

      protected void onMeasure(int var1, int var2) {
         super.onMeasure(var1, var2);
         if (MeasureSpec.getMode(var1) == 1073741824) {
            int var3 = this.this$0.tabGravity;
            boolean var6 = true;
            if (var3 == 1 || this.this$0.mode == 2) {
               int var8 = this.getChildCount();
               byte var7 = 0;
               var3 = 0;

               int var4;
               int var5;
               for(var4 = 0; var3 < var8; var4 = var5) {
                  View var9 = this.getChildAt(var3);
                  var5 = var4;
                  if (var9.getVisibility() == 0) {
                     var5 = Math.max(var4, var9.getMeasuredWidth());
                  }

                  ++var3;
               }

               if (var4 <= 0) {
                  return;
               }

               var3 = (int)ViewUtils.dpToPx(this.getContext(), 16);
               boolean var10;
               if (var4 * var8 > this.getMeasuredWidth() - var3 * 2) {
                  this.this$0.tabGravity = 0;
                  this.this$0.updateTabViews(false);
                  var10 = var6;
               } else {
                  var10 = false;

                  for(var5 = var7; var5 < var8; ++var5) {
                     LinearLayout.LayoutParams var11 = (LinearLayout.LayoutParams)this.getChildAt(var5).getLayoutParams();
                     if (var11.width != var4 || var11.weight != 0.0F) {
                        var11.width = var4;
                        var11.weight = 0.0F;
                        var10 = true;
                     }
                  }
               }

               if (var10) {
                  super.onMeasure(var1, var2);
               }
            }

         }
      }

      public void onRtlPropertiesChanged(int var1) {
         super.onRtlPropertiesChanged(var1);
         if (VERSION.SDK_INT < 23 && this.layoutDirection != var1) {
            this.requestLayout();
            this.layoutDirection = var1;
         }

      }

      void setIndicatorPositionFromTabPosition(int var1, float var2) {
         ValueAnimator var3 = this.indicatorAnimator;
         if (var3 != null && var3.isRunning()) {
            this.indicatorAnimator.cancel();
         }

         this.selectedPosition = var1;
         this.selectionOffset = var2;
         this.tweenIndicatorPosition(this.getChildAt(var1), this.getChildAt(this.selectedPosition + 1), this.selectionOffset);
      }

      void setSelectedIndicatorHeight(int var1) {
         Rect var2 = this.this$0.tabSelectedIndicator.getBounds();
         this.this$0.tabSelectedIndicator.setBounds(var2.left, 0, var2.right, var1);
         this.requestLayout();
      }
   }

   public static class Tab {
      public static final int INVALID_POSITION = -1;
      private CharSequence contentDesc;
      private View customView;
      private Drawable icon;
      private int id = -1;
      private int labelVisibilityMode = 1;
      public TabLayout parent;
      private int position = -1;
      private Object tag;
      private CharSequence text;
      public TabView view;

      public BadgeDrawable getBadge() {
         return this.view.getBadge();
      }

      public CharSequence getContentDescription() {
         TabView var1 = this.view;
         CharSequence var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.getContentDescription();
         }

         return var2;
      }

      public View getCustomView() {
         return this.customView;
      }

      public Drawable getIcon() {
         return this.icon;
      }

      public int getId() {
         return this.id;
      }

      public BadgeDrawable getOrCreateBadge() {
         return this.view.getOrCreateBadge();
      }

      public int getPosition() {
         return this.position;
      }

      public int getTabLabelVisibility() {
         return this.labelVisibilityMode;
      }

      public Object getTag() {
         return this.tag;
      }

      public CharSequence getText() {
         return this.text;
      }

      public boolean isSelected() {
         TabLayout var2 = this.parent;
         if (var2 != null) {
            boolean var1;
            if (var2.getSelectedTabPosition() == this.position) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         } else {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
         }
      }

      public void removeBadge() {
         this.view.removeBadge();
      }

      void reset() {
         this.parent = null;
         this.view = null;
         this.tag = null;
         this.icon = null;
         this.id = -1;
         this.text = null;
         this.contentDesc = null;
         this.position = -1;
         this.customView = null;
      }

      public void select() {
         TabLayout var1 = this.parent;
         if (var1 != null) {
            var1.selectTab(this);
         } else {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
         }
      }

      public Tab setContentDescription(int var1) {
         TabLayout var2 = this.parent;
         if (var2 != null) {
            return this.setContentDescription(var2.getResources().getText(var1));
         } else {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
         }
      }

      public Tab setContentDescription(CharSequence var1) {
         this.contentDesc = var1;
         this.updateView();
         return this;
      }

      public Tab setCustomView(int var1) {
         return this.setCustomView(LayoutInflater.from(this.view.getContext()).inflate(var1, this.view, false));
      }

      public Tab setCustomView(View var1) {
         this.customView = var1;
         this.updateView();
         return this;
      }

      public Tab setIcon(int var1) {
         TabLayout var2 = this.parent;
         if (var2 != null) {
            return this.setIcon(AppCompatResources.getDrawable(var2.getContext(), var1));
         } else {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
         }
      }

      public Tab setIcon(Drawable var1) {
         this.icon = var1;
         if (this.parent.tabGravity == 1 || this.parent.mode == 2) {
            this.parent.updateTabViews(true);
         }

         this.updateView();
         if (BadgeUtils.USE_COMPAT_PARENT && this.view.hasBadgeDrawable() && this.view.badgeDrawable.isVisible()) {
            this.view.invalidate();
         }

         return this;
      }

      public Tab setId(int var1) {
         this.id = var1;
         TabView var2 = this.view;
         if (var2 != null) {
            var2.setId(var1);
         }

         return this;
      }

      void setPosition(int var1) {
         this.position = var1;
      }

      public Tab setTabLabelVisibility(int var1) {
         this.labelVisibilityMode = var1;
         if (this.parent.tabGravity == 1 || this.parent.mode == 2) {
            this.parent.updateTabViews(true);
         }

         this.updateView();
         if (BadgeUtils.USE_COMPAT_PARENT && this.view.hasBadgeDrawable() && this.view.badgeDrawable.isVisible()) {
            this.view.invalidate();
         }

         return this;
      }

      public Tab setTag(Object var1) {
         this.tag = var1;
         return this;
      }

      public Tab setText(int var1) {
         TabLayout var2 = this.parent;
         if (var2 != null) {
            return this.setText(var2.getResources().getText(var1));
         } else {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
         }
      }

      public Tab setText(CharSequence var1) {
         if (TextUtils.isEmpty(this.contentDesc) && !TextUtils.isEmpty(var1)) {
            this.view.setContentDescription(var1);
         }

         this.text = var1;
         this.updateView();
         return this;
      }

      void updateView() {
         TabView var1 = this.view;
         if (var1 != null) {
            var1.update();
         }

      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface TabGravity {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface TabIndicatorAnimationMode {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface TabIndicatorGravity {
   }

   public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {
      private int previousScrollState;
      private int scrollState;
      private final WeakReference<TabLayout> tabLayoutRef;

      public TabLayoutOnPageChangeListener(TabLayout var1) {
         this.tabLayoutRef = new WeakReference(var1);
      }

      public void onPageScrollStateChanged(int var1) {
         this.previousScrollState = this.scrollState;
         this.scrollState = var1;
      }

      public void onPageScrolled(int var1, float var2, int var3) {
         TabLayout var6 = (TabLayout)this.tabLayoutRef.get();
         if (var6 != null) {
            var3 = this.scrollState;
            boolean var5 = false;
            boolean var4;
            if (var3 == 2 && this.previousScrollState != 1) {
               var4 = false;
            } else {
               var4 = true;
            }

            if (var3 != 2 || this.previousScrollState != 0) {
               var5 = true;
            }

            var6.setScrollPosition(var1, var2, var4, var5);
         }

      }

      public void onPageSelected(int var1) {
         TabLayout var4 = (TabLayout)this.tabLayoutRef.get();
         if (var4 != null && var4.getSelectedTabPosition() != var1 && var1 < var4.getTabCount()) {
            int var2 = this.scrollState;
            boolean var3;
            if (var2 == 0 || var2 == 2 && this.previousScrollState == 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            var4.selectTab(var4.getTabAt(var1), var3);
         }

      }

      void reset() {
         this.scrollState = 0;
         this.previousScrollState = 0;
      }
   }

   public final class TabView extends LinearLayout {
      private View badgeAnchorView;
      private BadgeDrawable badgeDrawable;
      private Drawable baseBackgroundDrawable;
      private ImageView customIconView;
      private TextView customTextView;
      private View customView;
      private int defaultMaxLines;
      private ImageView iconView;
      private Tab tab;
      private TextView textView;
      final TabLayout this$0;

      public TabView(TabLayout var1, Context var2) {
         super(var2);
         this.this$0 = var1;
         this.defaultMaxLines = 2;
         this.updateBackgroundDrawable(var2);
         ViewCompat.setPaddingRelative(this, var1.tabPaddingStart, var1.tabPaddingTop, var1.tabPaddingEnd, var1.tabPaddingBottom);
         this.setGravity(17);
         this.setOrientation(var1.inlineLabel ^ 1);
         this.setClickable(true);
         ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(this.getContext(), 1002));
      }

      private void addOnLayoutChangeListener(View var1) {
         if (var1 != null) {
            var1.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this, var1) {
               final TabView this$1;
               final View val$view;

               {
                  this.this$1 = var1;
                  this.val$view = var2;
               }

               public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
                  if (this.val$view.getVisibility() == 0) {
                     this.this$1.tryUpdateBadgeDrawableBounds(this.val$view);
                  }

               }
            });
         }
      }

      private float approximateLineWidth(Layout var1, int var2, float var3) {
         return var1.getLineWidth(var2) * (var3 / var1.getPaint().getTextSize());
      }

      private void clipViewToPaddingForBadge(boolean var1) {
         this.setClipChildren(var1);
         this.setClipToPadding(var1);
         ViewGroup var2 = (ViewGroup)this.getParent();
         if (var2 != null) {
            var2.setClipChildren(var1);
            var2.setClipToPadding(var1);
         }

      }

      private FrameLayout createPreApi18BadgeAnchorRoot() {
         FrameLayout var1 = new FrameLayout(this.getContext());
         var1.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
         return var1;
      }

      private void drawBackground(Canvas var1) {
         Drawable var2 = this.baseBackgroundDrawable;
         if (var2 != null) {
            var2.setBounds(this.getLeft(), this.getTop(), this.getRight(), this.getBottom());
            this.baseBackgroundDrawable.draw(var1);
         }

      }

      private BadgeDrawable getBadge() {
         return this.badgeDrawable;
      }

      private FrameLayout getCustomParentForBadge(View var1) {
         ImageView var3 = this.iconView;
         FrameLayout var2 = null;
         if (var1 != var3 && var1 != this.textView) {
            return null;
         } else {
            if (BadgeUtils.USE_COMPAT_PARENT) {
               var2 = (FrameLayout)var1.getParent();
            }

            return var2;
         }
      }

      private BadgeDrawable getOrCreateBadge() {
         if (this.badgeDrawable == null) {
            this.badgeDrawable = BadgeDrawable.create(this.getContext());
         }

         this.tryUpdateBadgeAnchor();
         BadgeDrawable var1 = this.badgeDrawable;
         if (var1 != null) {
            return var1;
         } else {
            throw new IllegalStateException("Unable to create badge");
         }
      }

      private boolean hasBadgeDrawable() {
         boolean var1;
         if (this.badgeDrawable != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private void inflateAndAddDefaultIconView() {
         Object var1;
         if (BadgeUtils.USE_COMPAT_PARENT) {
            var1 = this.createPreApi18BadgeAnchorRoot();
            this.addView((View)var1, 0);
         } else {
            var1 = this;
         }

         ImageView var2 = (ImageView)LayoutInflater.from(this.getContext()).inflate(R.layout.design_layout_tab_icon, (ViewGroup)var1, false);
         this.iconView = var2;
         ((ViewGroup)var1).addView(var2, 0);
      }

      private void inflateAndAddDefaultTextView() {
         Object var1;
         if (BadgeUtils.USE_COMPAT_PARENT) {
            var1 = this.createPreApi18BadgeAnchorRoot();
            this.addView((View)var1);
         } else {
            var1 = this;
         }

         TextView var2 = (TextView)LayoutInflater.from(this.getContext()).inflate(R.layout.design_layout_tab_text, (ViewGroup)var1, false);
         this.textView = var2;
         ((ViewGroup)var1).addView(var2);
      }

      private void removeBadge() {
         if (this.badgeAnchorView != null) {
            this.tryRemoveBadgeFromAnchor();
         }

         this.badgeDrawable = null;
      }

      private void tryAttachBadgeToAnchor(View var1) {
         if (this.hasBadgeDrawable()) {
            if (var1 != null) {
               this.clipViewToPaddingForBadge(false);
               BadgeUtils.attachBadgeDrawable(this.badgeDrawable, var1, this.getCustomParentForBadge(var1));
               this.badgeAnchorView = var1;
            }

         }
      }

      private void tryRemoveBadgeFromAnchor() {
         if (this.hasBadgeDrawable()) {
            this.clipViewToPaddingForBadge(true);
            View var1 = this.badgeAnchorView;
            if (var1 != null) {
               BadgeUtils.detachBadgeDrawable(this.badgeDrawable, var1);
               this.badgeAnchorView = null;
            }

         }
      }

      private void tryUpdateBadgeAnchor() {
         if (this.hasBadgeDrawable()) {
            if (this.customView != null) {
               this.tryRemoveBadgeFromAnchor();
            } else {
               Tab var1;
               if (this.iconView != null) {
                  var1 = this.tab;
                  if (var1 != null && var1.getIcon() != null) {
                     View var5 = this.badgeAnchorView;
                     ImageView var4 = this.iconView;
                     if (var5 != var4) {
                        this.tryRemoveBadgeFromAnchor();
                        this.tryAttachBadgeToAnchor(this.iconView);
                     } else {
                        this.tryUpdateBadgeDrawableBounds(var4);
                     }

                     return;
                  }
               }

               if (this.textView != null) {
                  var1 = this.tab;
                  if (var1 != null && var1.getTabLabelVisibility() == 1) {
                     View var3 = this.badgeAnchorView;
                     TextView var2 = this.textView;
                     if (var3 != var2) {
                        this.tryRemoveBadgeFromAnchor();
                        this.tryAttachBadgeToAnchor(this.textView);
                     } else {
                        this.tryUpdateBadgeDrawableBounds(var2);
                     }

                     return;
                  }
               }

               this.tryRemoveBadgeFromAnchor();
            }

         }
      }

      private void tryUpdateBadgeDrawableBounds(View var1) {
         if (this.hasBadgeDrawable() && var1 == this.badgeAnchorView) {
            BadgeUtils.setBadgeDrawableBounds(this.badgeDrawable, var1, this.getCustomParentForBadge(var1));
         }

      }

      private void updateBackgroundDrawable(Context var1) {
         int var2 = this.this$0.tabBackgroundResId;
         Object var4 = null;
         Drawable var6;
         if (var2 != 0) {
            var6 = AppCompatResources.getDrawable(var1, this.this$0.tabBackgroundResId);
            this.baseBackgroundDrawable = var6;
            if (var6 != null && var6.isStateful()) {
               this.baseBackgroundDrawable.setState(this.getDrawableState());
            }
         } else {
            this.baseBackgroundDrawable = null;
         }

         GradientDrawable var3 = new GradientDrawable();
         GradientDrawable var7 = (GradientDrawable)var3;
         var3.setColor(0);
         Object var8 = var3;
         if (this.this$0.tabRippleColorStateList != null) {
            var7 = new GradientDrawable();
            var7.setCornerRadius(1.0E-5F);
            var7.setColor(-1);
            ColorStateList var5 = RippleUtils.convertToRippleDrawableColor(this.this$0.tabRippleColorStateList);
            if (VERSION.SDK_INT >= 21) {
               if (this.this$0.unboundedRipple) {
                  var3 = null;
               }

               if (this.this$0.unboundedRipple) {
                  var7 = (GradientDrawable)var4;
               }

               var8 = new RippleDrawable(var5, var3, var7);
            } else {
               var6 = DrawableCompat.wrap(var7);
               DrawableCompat.setTintList(var6, var5);
               var8 = new LayerDrawable(new Drawable[]{var3, var6});
            }
         }

         ViewCompat.setBackground(this, (Drawable)var8);
         this.this$0.invalidate();
      }

      private void updateTextAndIcon(TextView var1, ImageView var2) {
         Tab var5 = this.tab;
         Object var7 = null;
         Drawable var6;
         if (var5 != null && var5.getIcon() != null) {
            var6 = DrawableCompat.wrap(this.tab.getIcon()).mutate();
         } else {
            var6 = null;
         }

         var5 = this.tab;
         CharSequence var11;
         if (var5 != null) {
            var11 = var5.getText();
         } else {
            var11 = null;
         }

         if (var2 != null) {
            if (var6 != null) {
               var2.setImageDrawable(var6);
               var2.setVisibility(0);
               this.setVisibility(0);
            } else {
               var2.setVisibility(8);
               var2.setImageDrawable((Drawable)null);
            }
         }

         boolean var4 = TextUtils.isEmpty(var11) ^ true;
         if (var1 != null) {
            if (var4) {
               var1.setText(var11);
               if (this.tab.labelVisibilityMode == 1) {
                  var1.setVisibility(0);
               } else {
                  var1.setVisibility(8);
               }

               this.setVisibility(0);
            } else {
               var1.setVisibility(8);
               var1.setText((CharSequence)null);
            }
         }

         if (var2 != null) {
            ViewGroup.MarginLayoutParams var8 = (ViewGroup.MarginLayoutParams)var2.getLayoutParams();
            int var3;
            if (var4 && var2.getVisibility() == 0) {
               var3 = (int)ViewUtils.dpToPx(this.getContext(), 8);
            } else {
               var3 = 0;
            }

            if (this.this$0.inlineLabel) {
               if (var3 != MarginLayoutParamsCompat.getMarginEnd(var8)) {
                  MarginLayoutParamsCompat.setMarginEnd(var8, var3);
                  var8.bottomMargin = 0;
                  var2.setLayoutParams(var8);
                  var2.requestLayout();
               }
            } else if (var3 != var8.bottomMargin) {
               var8.bottomMargin = var3;
               MarginLayoutParamsCompat.setMarginEnd(var8, 0);
               var2.setLayoutParams(var8);
               var2.requestLayout();
            }
         }

         Tab var10 = this.tab;
         CharSequence var9 = (CharSequence)var7;
         if (var10 != null) {
            var9 = var10.contentDesc;
         }

         if (var4) {
            var9 = var11;
         }

         TooltipCompat.setTooltipText(this, var9);
      }

      protected void drawableStateChanged() {
         super.drawableStateChanged();
         int[] var4 = this.getDrawableState();
         Drawable var3 = this.baseBackgroundDrawable;
         boolean var2 = false;
         boolean var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (var3.isStateful()) {
               var1 = false | this.baseBackgroundDrawable.setState(var4);
            }
         }

         if (var1) {
            this.invalidate();
            this.this$0.invalidate();
         }

      }

      int getContentHeight() {
         TextView var9 = this.textView;
         int var3 = 0;
         ImageView var11 = this.iconView;
         View var10 = this.customView;
         int var4 = 0;
         int var6 = 0;

         boolean var5;
         for(boolean var2 = false; var3 < 3; var2 = var5) {
            View var8 = (new View[]{var9, var11, var10})[var3];
            int var7 = var4;
            int var1 = var6;
            var5 = var2;
            if (var8 != null) {
               var7 = var4;
               var1 = var6;
               var5 = var2;
               if (var8.getVisibility() == 0) {
                  if (var2) {
                     var1 = Math.min(var6, var8.getTop());
                  } else {
                     var1 = var8.getTop();
                  }

                  int var12;
                  if (var2) {
                     var12 = Math.max(var4, var8.getBottom());
                  } else {
                     var12 = var8.getBottom();
                  }

                  var5 = true;
                  var7 = var12;
               }
            }

            ++var3;
            var4 = var7;
            var6 = var1;
         }

         return var4 - var6;
      }

      int getContentWidth() {
         TextView var10 = this.textView;
         int var3 = 0;
         ImageView var9 = this.iconView;
         View var11 = this.customView;
         int var4 = 0;
         int var1 = 0;

         boolean var5;
         for(boolean var2 = false; var3 < 3; var2 = var5) {
            View var8 = (new View[]{var10, var9, var11})[var3];
            int var7 = var4;
            int var6 = var1;
            var5 = var2;
            if (var8 != null) {
               var7 = var4;
               var6 = var1;
               var5 = var2;
               if (var8.getVisibility() == 0) {
                  if (var2) {
                     var1 = Math.min(var1, var8.getLeft());
                  } else {
                     var1 = var8.getLeft();
                  }

                  int var12;
                  if (var2) {
                     var12 = Math.max(var4, var8.getRight());
                  } else {
                     var12 = var8.getRight();
                  }

                  var5 = true;
                  var6 = var1;
                  var7 = var12;
               }
            }

            ++var3;
            var4 = var7;
            var1 = var6;
         }

         return var4 - var1;
      }

      public Tab getTab() {
         return this.tab;
      }

      public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
         super.onInitializeAccessibilityNodeInfo(var1);
         BadgeDrawable var2 = this.badgeDrawable;
         if (var2 != null && var2.isVisible()) {
            CharSequence var5 = this.getContentDescription();
            StringBuilder var3 = new StringBuilder();
            var3.append(var5);
            var3.append(", ");
            var3.append(this.badgeDrawable.getContentDescription());
            var1.setContentDescription(var3.toString());
         }

         AccessibilityNodeInfoCompat var4 = AccessibilityNodeInfoCompat.wrap(var1);
         var4.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.tab.getPosition(), 1, false, this.isSelected()));
         if (this.isSelected()) {
            var4.setClickable(false);
            var4.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
         }

         var4.setRoleDescription(this.getResources().getString(R.string.item_view_role_description));
      }

      public void onMeasure(int var1, int var2) {
         int var8 = MeasureSpec.getSize(var1);
         int var7 = MeasureSpec.getMode(var1);
         int var6 = this.this$0.getTabMaxWidth();
         int var5 = var1;
         if (var6 > 0) {
            label57: {
               if (var7 != 0) {
                  var5 = var1;
                  if (var8 <= var6) {
                     break label57;
                  }
               }

               var5 = MeasureSpec.makeMeasureSpec(this.this$0.tabMaxWidth, Integer.MIN_VALUE);
            }
         }

         super.onMeasure(var5, var2);
         if (this.textView != null) {
            float var4 = this.this$0.tabTextSize;
            var6 = this.defaultMaxLines;
            ImageView var10 = this.iconView;
            boolean var12 = true;
            float var3;
            if (var10 != null && var10.getVisibility() == 0) {
               var1 = 1;
               var3 = var4;
            } else {
               TextView var13 = this.textView;
               var3 = var4;
               var1 = var6;
               if (var13 != null) {
                  var3 = var4;
                  var1 = var6;
                  if (var13.getLineCount() > 1) {
                     var3 = this.this$0.tabTextMultiLineSize;
                     var1 = var6;
                  }
               }
            }

            var4 = this.textView.getTextSize();
            var8 = this.textView.getLineCount();
            var6 = TextViewCompat.getMaxLines(this.textView);
            float var15;
            int var9 = (var15 = var3 - var4) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
            if (var9 != 0 || var6 >= 0 && var1 != var6) {
               boolean var11 = var12;
               if (this.this$0.mode == 1) {
                  var11 = var12;
                  if (var9 > 0) {
                     var11 = var12;
                     if (var8 == 1) {
                        label65: {
                           Layout var14 = this.textView.getLayout();
                           if (var14 != null) {
                              var11 = var12;
                              if (!(this.approximateLineWidth(var14, 0, var3) > (float)(this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight()))) {
                                 break label65;
                              }
                           }

                           var11 = false;
                        }
                     }
                  }
               }

               if (var11) {
                  this.textView.setTextSize(0, var3);
                  this.textView.setMaxLines(var1);
                  super.onMeasure(var5, var2);
               }
            }
         }

      }

      public boolean performClick() {
         boolean var2 = super.performClick();
         boolean var1 = var2;
         if (this.tab != null) {
            if (!var2) {
               this.playSoundEffect(0);
            }

            this.tab.select();
            var1 = true;
         }

         return var1;
      }

      void reset() {
         this.setTab((Tab)null);
         this.setSelected(false);
      }

      public void setSelected(boolean var1) {
         boolean var2;
         if (this.isSelected() != var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         super.setSelected(var1);
         if (var2 && var1 && VERSION.SDK_INT < 16) {
            this.sendAccessibilityEvent(4);
         }

         TextView var3 = this.textView;
         if (var3 != null) {
            var3.setSelected(var1);
         }

         ImageView var4 = this.iconView;
         if (var4 != null) {
            var4.setSelected(var1);
         }

         View var5 = this.customView;
         if (var5 != null) {
            var5.setSelected(var1);
         }

      }

      void setTab(Tab var1) {
         if (var1 != this.tab) {
            this.tab = var1;
            this.update();
         }

      }

      final void update() {
         Tab var4 = this.tab;
         Object var3 = null;
         View var2;
         if (var4 != null) {
            var2 = var4.getCustomView();
         } else {
            var2 = null;
         }

         if (var2 != null) {
            ViewParent var5 = var2.getParent();
            if (var5 != this) {
               if (var5 != null) {
                  ((ViewGroup)var5).removeView(var2);
               }

               this.addView(var2);
            }

            this.customView = var2;
            TextView var8 = this.textView;
            if (var8 != null) {
               var8.setVisibility(8);
            }

            ImageView var9 = this.iconView;
            if (var9 != null) {
               var9.setVisibility(8);
               this.iconView.setImageDrawable((Drawable)null);
            }

            var8 = (TextView)var2.findViewById(16908308);
            this.customTextView = var8;
            if (var8 != null) {
               this.defaultMaxLines = TextViewCompat.getMaxLines(var8);
            }

            this.customIconView = (ImageView)var2.findViewById(16908294);
         } else {
            var2 = this.customView;
            if (var2 != null) {
               this.removeView(var2);
               this.customView = null;
            }

            this.customTextView = null;
            this.customIconView = null;
         }

         if (this.customView == null) {
            if (this.iconView == null) {
               this.inflateAndAddDefaultIconView();
            }

            Drawable var6 = (Drawable)var3;
            if (var4 != null) {
               var6 = (Drawable)var3;
               if (var4.getIcon() != null) {
                  var6 = DrawableCompat.wrap(var4.getIcon()).mutate();
               }
            }

            if (var6 != null) {
               DrawableCompat.setTintList(var6, this.this$0.tabIconTint);
               if (this.this$0.tabIconTintMode != null) {
                  DrawableCompat.setTintMode(var6, this.this$0.tabIconTintMode);
               }
            }

            if (this.textView == null) {
               this.inflateAndAddDefaultTextView();
               this.defaultMaxLines = TextViewCompat.getMaxLines(this.textView);
            }

            TextViewCompat.setTextAppearance(this.textView, this.this$0.tabTextAppearance);
            if (this.this$0.tabTextColors != null) {
               this.textView.setTextColor(this.this$0.tabTextColors);
            }

            this.updateTextAndIcon(this.textView, this.iconView);
            this.tryUpdateBadgeAnchor();
            this.addOnLayoutChangeListener(this.iconView);
            this.addOnLayoutChangeListener(this.textView);
         } else {
            TextView var7 = this.customTextView;
            if (var7 != null || this.customIconView != null) {
               this.updateTextAndIcon(var7, this.customIconView);
            }
         }

         if (var4 != null && !TextUtils.isEmpty(var4.contentDesc)) {
            this.setContentDescription(var4.contentDesc);
         }

         boolean var1;
         if (var4 != null && var4.isSelected()) {
            var1 = true;
         } else {
            var1 = false;
         }

         this.setSelected(var1);
      }

      final void updateOrientation() {
         this.setOrientation(this.this$0.inlineLabel ^ 1);
         TextView var1 = this.customTextView;
         if (var1 == null && this.customIconView == null) {
            this.updateTextAndIcon(this.textView, this.iconView);
         } else {
            this.updateTextAndIcon(var1, this.customIconView);
         }

      }
   }

   public static class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {
      private final ViewPager viewPager;

      public ViewPagerOnTabSelectedListener(ViewPager var1) {
         this.viewPager = var1;
      }

      public void onTabReselected(Tab var1) {
      }

      public void onTabSelected(Tab var1) {
         this.viewPager.setCurrentItem(var1.getPosition());
         SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, var1);
      }

      public void onTabUnselected(Tab var1) {
      }
   }
}
