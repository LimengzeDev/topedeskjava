package com.tpln.clauncher.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.databinding.ViewTimeLineBinding;
import com.tpln.clauncher.databinding.ViewTimePointBinding;
import com.tpln.clauncher.dialog.DailyPlanDeleteDialog;
import com.tpln.clauncher.view.smartpopupwindow.SmartPopupWindow;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.ThreadManager;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001BB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0014\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0006\u0010-\u001a\u00020+J\u000e\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020\fJ\f\u00100\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0010\u00101\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\fH\u0002J\f\u00102\u001a\b\u0012\u0004\u0012\u00020\f03J\b\u00104\u001a\u00020+H\u0002J\b\u00105\u001a\u00020+H\u0002J\u000e\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\fJ\u0006\u00108\u001a\u00020+J\u0006\u00109\u001a\u00020+J\u0006\u0010:\u001a\u00020+J\u000e\u0010;\u001a\u00020+2\u0006\u0010<\u001a\u00020\u0010J\u000e\u0010=\u001a\u00020+2\u0006\u0010>\u001a\u00020)J\u0012\u0010?\u001a\u00020\u001a2\b\u0010@\u001a\u0004\u0018\u00010\u001fH\u0002J\u0006\u0010A\u001a\u00020+R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R3\u0010\u001c\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0004\u0012\u00020 0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"},
   d2 = {"Lcom/tpln/clauncher/view/DailyPlanListView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/tpln/clauncher/databinding/ViewTimeLineBinding;", "dailyPlantList", "", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "dailyPlantViewList", "Landroid/view/View;", "editModel", "", "isPreToday", "()Z", "setPreToday", "(Z)V", "minHeight", "", "getMinHeight", "()F", "minMinute", "", "minuteHeight", "timeAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "", "", "Lcom/tpln/clauncher/databinding/ViewTimePointBinding;", "getTimeAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "timeAdapter$delegate", "Lkotlin/Lazy;", "timer", "Ljava/util/Timer;", "topHeight", "viewlistener", "Lcom/tpln/clauncher/view/DailyPlanListView$ViewListener;", "addPlans", "", "plans", "closeEditModel", "deleteItem", "item", "getData", "getItemHeight", "getSelectUserPlanRule", "", "initTimer", "initView", "isEnableClockIn", "dailyPlanItem", "onDestroy", "openEditModel", "scrollToCurrentTime", "selectAllItem", "selectState", "setViewListener", "listener", "timeToInt", "timeStr", "updateView", "ViewListener", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DailyPlanListView extends FrameLayout {
   private ViewTimeLineBinding binding;
   private List<DailyPlanItem> dailyPlantList;
   private List<View> dailyPlantViewList;
   private boolean editModel;
   private boolean isPreToday;
   private int minMinute;
   private float minuteHeight;
   private final Lazy timeAdapter$delegate;
   private Timer timer;
   private float topHeight;
   private ViewListener viewlistener;

   // $FF: synthetic method
   public static boolean $r8$lambda$LY_pflkguhIDbn_MBTM64FlZTm0/* $FF was: $r8$lambda$LY-pflkguhIDbn-MBTM64FlZTm0*/(DailyPlanListView var0, DailyPlanItem var1, View var2) {
      return addPlans$lambda$14$lambda$13(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$R3RAjOJGLU_n_rLNyqT3qms8tAM(View var0, DailyPlanListView var1, CompoundButton var2, boolean var3) {
      addPlans$lambda$14$lambda$4$lambda$3(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static int $r8$lambda$l34Wx89O1_5bQFRTY1Ueh6GMh4g/* $FF was: $r8$lambda$l34Wx89O1-5bQFRTY1Ueh6GMh4g*/(Function2 var0, Object var1, Object var2) {
      return addPlans$lambda$0(var0, var1, var2);
   }

   public DailyPlanListView(Context var1) {
      // $FF: Couldn't be decompiled
   }

   public DailyPlanListView(Context var1, AttributeSet var2) {
      // $FF: Couldn't be decompiled
   }

   private static final int addPlans$lambda$0(Function2 var0, Object var1, Object var2) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      return ((Number)var0.invoke(var1, var2)).intValue();
   }

   private static final boolean addPlans$lambda$14$lambda$13(DailyPlanListView var0, DailyPlanItem var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$item");
      if (var0.isPreToday) {
         return true;
      } else {
         if (!var0.editModel && var1.getPlanMark() != 3 && var1.getPlanStatus() != 1) {
            View var3 = View.inflate(var0.getContext(), 2131493202, (ViewGroup)null);
            Context var4 = var0.getContext();
            Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type android.app.Activity");
            SmartPopupWindow var7 = SmartPopupWindow.Builder.build((Activity)var4, var3).setOutsideTouchDismiss(true).createPopupWindow();
            var7.showAtAnchorView(var2, 1, 0);
            View var5 = var3.findViewById(2131297435);
            TextView var6 = (TextView)var5;
            if (var1.getPlanMark() == 4) {
               Intrinsics.checkNotNullExpressionValue(var6, "this");
               ViewKt.gone((View)var6);
            }

            ViewKt.clickDelay$default(var5, (Function1)(new Function1<TextView, Unit>(var0, var1, var7) {
               final DailyPlanItem $item;
               final SmartPopupWindow $popupWindow;
               final DailyPlanListView this$0;

               {
                  this.this$0 = var1;
                  this.$item = var2;
                  this.$popupWindow = var3;
               }

               public final void invoke(TextView var1) {
                  ViewListener var2 = this.this$0.viewlistener;
                  if (var2 != null) {
                     var2.onEditClick(this.$item);
                  }

                  this.$popupWindow.dismiss();
               }
            }), 0, 0, false, 14, (Object)null);
            ViewKt.clickDelay$default(var3.findViewById(2131297422), (Function1)(new Function1<TextView, Unit>(var0, var1, var7) {
               final DailyPlanItem $item;
               final SmartPopupWindow $popupWindow;
               final DailyPlanListView this$0;

               {
                  this.this$0 = var1;
                  this.$item = var2;
                  this.$popupWindow = var3;
               }

               public final void invoke(TextView var1) {
                  Context var2 = this.this$0.getContext();
                  Intrinsics.checkNotNullExpressionValue(var2, "context");
                  (new DailyPlanDeleteDialog(var2, this.$item, (Function1)(new Function1<Integer, Unit>(this.this$0, this.$item) {
                     final DailyPlanItem $item;
                     final DailyPlanListView this$0;

                     {
                        this.this$0 = var1;
                        this.$item = var2;
                     }

                     public final void invoke(int var1) {
                        ViewListener var2 = this.this$0.viewlistener;
                        if (var2 != null) {
                           var2.onDeleteClick(var1, this.$item);
                        }

                     }
                  }))).show();
                  this.$popupWindow.dismiss();
               }
            }), 0, 0, false, 14, (Object)null);
         }

         return true;
      }
   }

   private static final void addPlans$lambda$14$lambda$4$lambda$3(View var0, DailyPlanListView var1, CompoundButton var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "this$0");
      if (!var2.isPressed()) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
      } else {
         Iterator var6 = ((Iterable)var1.dailyPlantViewList).iterator();
         var3 = false;
         int var4 = 0;

         while(true) {
            if (!var6.hasNext()) {
               var3 = true;
               break;
            }

            Object var5 = var6.next();
            if (var4 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            View var8 = (View)var5;
            if (var1.isEnableClockIn((DailyPlanItem)var1.dailyPlantList.get(var4)) && !((CheckBox)var8.findViewById(2131296404)).isChecked()) {
               break;
            }

            ++var4;
         }

         ViewListener var7 = var1.viewlistener;
         if (var7 != null) {
            var7.checkAll(var3);
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
      }
   }

   private final int getItemHeight(DailyPlanItem var1) {
      int var2 = this.timeToInt(var1.getPlanEndTime()) - this.timeToInt(var1.getPlanStartTime());
      if (var2 >= this.minMinute) {
         var2 = ScreenUtils.dp2px(this.minuteHeight * (float)var2);
      } else {
         var2 = ScreenUtils.dp2px(this.getMinHeight());
      }

      return var2;
   }

   private final float getMinHeight() {
      return this.minuteHeight * (float)this.minMinute;
   }

   private final BaseRVSimpleAdapter<Map<String, String>, ViewTimePointBinding> getTimeAdapter() {
      return (BaseRVSimpleAdapter)this.timeAdapter$delegate.getValue();
   }

   private final void initTimer() {
      Timer var1 = new Timer();
      this.timer = var1;
      var1.schedule((TimerTask)(new TimerTask(this) {
         private final WeakReference<DailyPlanListView> activityRef;

         {
            this.activityRef = new WeakReference(var1);
         }

         public final WeakReference<DailyPlanListView> getActivityRef() {
            return this.activityRef;
         }

         public void run() {
            DailyPlanListView var1 = (DailyPlanListView)this.activityRef.get();
            if (var1 != null) {
               ThreadManager.Companion.getINSTANCE().mainThread((Function0)(new Function0<Unit>(var1) {
                  final DailyPlanListView $this_apply;

                  {
                     this.$this_apply = var1;
                  }

                  public final void invoke() {
                     String var7 = DateUtil.getStringByFormat(new Date(), "HH:mm");
                     DailyPlanListView var4 = this.$this_apply;
                     Intrinsics.checkNotNullExpressionValue(var4, "invoke");
                     float var1 = (float)var4.timeToInt(var7);
                     var4 = this.$this_apply;
                     Intrinsics.checkNotNullExpressionValue(var4, "invoke");
                     float var2 = var4.minuteHeight;
                     var4 = this.$this_apply;
                     Intrinsics.checkNotNullExpressionValue(var4, "invoke");
                     float var3 = var4.topHeight;
                     var4 = this.$this_apply;
                     Intrinsics.checkNotNullExpressionValue(var4, "invoke");
                     ViewTimeLineBinding var6 = var4.binding;
                     Object var5 = null;
                     ViewTimeLineBinding var8 = var6;
                     if (var6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        var8 = null;
                     }

                     var8.llCurrentTime.setPadding(0, ScreenUtils.dp2px(var1 * var2 - 10.0F + var3), 0, 0);
                     var4 = this.$this_apply;
                     Intrinsics.checkNotNullExpressionValue(var4, "invoke");
                     var8 = var4.binding;
                     if (var8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        var8 = (ViewTimeLineBinding)var5;
                     }

                     var8.tvCurrentTime.setText((CharSequence)var7);
                  }
               }));
            }

         }
      }), 1L, 30000L);
   }

   private final void initView() {
      List var5 = (List)(new ArrayList());

      Map var3;
      for(int var1 = 0; var1 < 25; ++var1) {
         HashMap var4 = new HashMap();
         var3 = (Map)var4;
         StringBuilder var2;
         String var6;
         if (var1 < 10) {
            var2 = new StringBuilder();
            var2.append('0');
            var2.append(var1);
            var2.append(":00");
            var6 = var2.toString();
         } else {
            var2 = new StringBuilder();
            var2.append(var1);
            var2.append(":00");
            var6 = var2.toString();
         }

         var3.put("time", var6);
         var5.add(var4);
      }

      ViewDataBinding var7 = DataBindingUtil.inflate(LayoutInflater.from(this.getContext()), 2131493205, (ViewGroup)this, true);
      Intrinsics.checkNotNullExpressionValue(var7, "inflate(\n            Lay…           true\n        )");
      ViewTimeLineBinding var9 = (ViewTimeLineBinding)var7;
      this.binding = var9;
      var3 = null;
      ViewTimeLineBinding var8 = var9;
      if (var9 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var8 = null;
      }

      var8.rclPoint.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(this.getContext())));
      var8 = this.binding;
      if (var8 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var8 = var3;
      }

      var8.rclPoint.setAdapter((RecyclerView.Adapter)this.getTimeAdapter());
      this.getTimeAdapter().setData(var5);
      this.initTimer();
   }

   private final int timeToInt(String var1) {
      CharSequence var3 = (CharSequence)var1;
      boolean var2;
      if (var3 != null && !StringsKt.isBlank(var3)) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         return 0;
      } else {
         List var4 = StringsKt.split$default(var3, new String[]{":"}, false, 0, 6, (Object)null);
         return Integer.parseInt((String)var4.get(0)) * 60 + Integer.parseInt((String)var4.get(1));
      }
   }

   public final void addPlans(List<DailyPlanItem> var1) {
      List var7 = var1;
      Intrinsics.checkNotNullParameter(var1, "plans");
      if (!var1.isEmpty()) {
         var1 = CollectionsKt.sortedWith((Iterable)var1, new DailyPlanListView$$ExternalSyntheticLambda2((Function2)null.INSTANCE));
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type kotlin.collections.MutableList<com.tpln.clauncher.bean.DailyPlanItem>");
         var7 = TypeIntrinsics.asMutableList(var1);
      }

      this.dailyPlantList = var7;
      this.dailyPlantViewList.clear();
      ViewTimeLineBinding var21 = this.binding;
      ViewTimeLineBinding var15 = var21;
      if (var21 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var15 = null;
      }

      var15.flContent.removeAllViews();
      List var11 = (List)(new ArrayList());
      var21 = this.binding;
      var15 = var21;
      if (var21 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var15 = null;
      }

      TextView var16 = var15.tvEmpty;
      int var3;
      if (this.dailyPlantList.isEmpty()) {
         var3 = 0;
      } else {
         var3 = 8;
      }

      var16.setVisibility(var3);
      Iterator var12 = ((Iterable)this.dailyPlantList).iterator();
      LinearLayout var23 = null;
      DailyPlanItem var17 = null;

      int var5;
      View var10;
      int var19;
      LinearLayout var36;
      for(var3 = 0; var12.hasNext(); var23 = var36) {
         Object var8 = var12.next();
         var5 = var3 + 1;
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         DailyPlanItem var9 = (DailyPlanItem)var8;
         View var13 = View.inflate(this.getContext(), 2131493045, (ViewGroup)null);
         View var22 = var13.findViewById(2131296669);
         Intrinsics.checkNotNullExpressionValue(var22, "findViewById<ImageView>(R.id.img_icon)");
         ImageViewKt.showImage((ImageView)var22, var9.getDailyPlanIcon());
         CharSequence var24 = (CharSequence)var9.getPlanExperience();
         boolean var4;
         if (var24 != null && !StringsKt.isBlank(var24)) {
            var4 = false;
         } else {
            var4 = true;
         }

         if (var4) {
            var22 = var13.findViewById(2131296672);
            Intrinsics.checkNotNullExpressionValue(var22, "findViewById<ImageView>(R.id.img_note_state)");
            ViewKt.gone(var22);
            var22 = var13.findViewById(2131297740);
            Intrinsics.checkNotNullExpressionValue(var22, "findViewById<View>(R.id.view_divider)");
            ViewKt.gone(var22);
         } else {
            var22 = var13.findViewById(2131296672);
            Intrinsics.checkNotNullExpressionValue(var22, "findViewById<ImageView>(R.id.img_note_state)");
            ViewKt.visible(var22);
            var22 = var13.findViewById(2131297740);
            Intrinsics.checkNotNullExpressionValue(var22, "findViewById<View>(R.id.view_divider)");
            ViewKt.visible(var22);
         }

         ImageView var27 = (ImageView)var13.findViewById(2131296665);
         if (var9.getPlanStatus() == 1) {
            var19 = 2131623982;
         } else {
            var19 = 2131623985;
         }

         label173: {
            DailyPlanItem var29;
            label169: {
               var27.setImageResource(var19);
               ((CheckBox)var13.findViewById(2131296404)).setOnCheckedChangeListener(new DailyPlanListView$$ExternalSyntheticLambda1(var13, this));
               Unit var34;
               if (var3 > 0) {
                  var19 = this.timeToInt(var9.getPlanStartTime());
                  List var30 = this.dailyPlantList;
                  int var6 = var3 - 1;
                  if (var19 < this.timeToInt(((DailyPlanItem)var30.get(var6)).getPlanStartTime()) + this.minMinute || this.timeToInt(var9.getPlanStartTime()) < this.timeToInt(((DailyPlanItem)this.dailyPlantList.get(var6)).getPlanEndTime())) {
                     if (var23 != null) {
                        ((TextView)var13.findViewById(2131297616)).setVisibility(8);
                        FrameLayout.LayoutParams var32 = new FrameLayout.LayoutParams(-2, this.getItemHeight(var9));
                        float var2 = this.minuteHeight;
                        var3 = this.timeToInt(var9.getPlanStartTime());
                        String var39;
                        if (var17 != null) {
                           var39 = var17.getPlanStartTime();
                        } else {
                           var39 = null;
                        }

                        var32.setMargins(5, ScreenUtils.dp2px(var2 * (float)(var3 - this.timeToInt(var39))), 5, 0);
                        var34 = Unit.INSTANCE;
                        var23.addView(var13, (ViewGroup.LayoutParams)var32);
                     }

                     var36 = var23;
                     var29 = var17;
                     break label169;
                  }
               }

               ViewTimeLineBinding var33;
               if (var3 >= CollectionsKt.getLastIndex(this.dailyPlantList) || this.timeToInt(((DailyPlanItem)this.dailyPlantList.get(var3)).getPlanStartTime()) + this.minMinute <= this.timeToInt(((DailyPlanItem)this.dailyPlantList.get(var5)).getPlanStartTime()) && this.timeToInt(((DailyPlanItem)this.dailyPlantList.get(var3)).getPlanEndTime()) <= this.timeToInt(((DailyPlanItem)this.dailyPlantList.get(var5)).getPlanStartTime())) {
                  ViewTimeLineBinding var28 = this.binding;
                  var33 = var28;
                  if (var28 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("binding");
                     var33 = null;
                  }

                  FrameLayout var31 = var33.flContent;
                  var13.setPadding(ScreenUtils.dp2px(90.0F), 0, 0, 0);
                  FrameLayout.LayoutParams var38 = new FrameLayout.LayoutParams(ScreenUtils.dp2px(578.0F), this.getItemHeight(var9));
                  var38.setMargins(0, ScreenUtils.dp2px(this.minuteHeight * (float)this.timeToInt(var9.getPlanStartTime()) + this.topHeight), 0, 0);
                  Unit var40 = Unit.INSTANCE;
                  var31.addView(var13, (ViewGroup.LayoutParams)var38);
                  var36 = var23;
                  break label173;
               }

               var10 = View.inflate(this.getContext(), 2131493046, (ViewGroup)null);
               LinearLayout var18;
               if (var10 != null) {
                  var18 = (LinearLayout)var10.findViewById(2131296905);
               } else {
                  var18 = null;
               }

               var33 = this.binding;
               var21 = var33;
               if (var33 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("binding");
                  var21 = null;
               }

               FrameLayout var14 = var21.flContent;
               FrameLayout.LayoutParams var26 = new FrameLayout.LayoutParams(-2, -2);
               var26.setMargins(0, ScreenUtils.dp2px(this.minuteHeight * (float)this.timeToInt(var9.getPlanStartTime()) + this.topHeight), 0, 0);
               var34 = Unit.INSTANCE;
               var14.addView(var10, (ViewGroup.LayoutParams)var26);
               if (var18 != null) {
                  var18.removeAllViews();
               }

               if (var18 != null) {
                  var13.setPadding(ScreenUtils.dp2px(90.0F), 0, 5, 0);
                  ((TextView)var13.findViewById(2131297616)).setVisibility(8);
                  var18.addView(var13, (ViewGroup.LayoutParams)(new FrameLayout.LayoutParams(-2, this.getItemHeight(var9))));
               }

               if (var18 != null) {
                  var11.add(var18);
               }

               var29 = var9;
               var36 = var18;
            }

            var17 = var29;
         }

         ((TextView)var13.findViewById(2131297494)).setText((CharSequence)var9.getPlanName());
         ((TextView)var13.findViewById(2131297616)).setText((CharSequence)var9.getTimeString());
         ViewKt.clickDelay$default(var13, (Function1)(new Function1<View, Unit>(this, var9) {
            final DailyPlanItem $item;
            final DailyPlanListView this$0;

            {
               this.this$0 = var1;
               this.$item = var2;
            }

            public final void invoke(View var1) {
               if (!this.this$0.editModel && this.$item.getPlanMark() != 3) {
                  ViewListener var2 = this.this$0.viewlistener;
                  if (var2 != null) {
                     var2.onClockInClick(this.$item);
                  }
               }

            }
         }), 0, 0, false, 14, (Object)null);
         var13.setOnLongClickListener(new DailyPlanListView$$ExternalSyntheticLambda0(this, var9));
         if (var9.getPlanMark() == 3) {
            var13.setBackgroundResource(2131231229);
            if (var9.getPlanStatus() != 1) {
               View var35 = var13.findViewById(2131296665);
               Intrinsics.checkNotNullExpressionValue(var35, "itemView.findViewById<Im…eView>(R.id.img_dk_state)");
               ViewKt.gone(var35);
            }
         }

         var7 = this.dailyPlantViewList;
         Intrinsics.checkNotNullExpressionValue(var13, "itemView");
         var7.add(var13);
         var3 = var5;
      }

      Iterator var37 = ((Iterable)var11).iterator();

      while(true) {
         ViewGroup var41;
         do {
            if (!var37.hasNext()) {
               return;
            }

            var41 = (ViewGroup)((LinearLayout)var37.next());
            var5 = var41.getChildCount();
         } while(var5 <= 0);

         var3 = 0;

         while(true) {
            var19 = var3 + 1;
            View var20 = var41.getChildAt(var3);
            Intrinsics.checkNotNullExpressionValue(var20, "getChildAt(index)");
            ViewGroup.LayoutParams var25;
            if (var3 == 0) {
               var25 = var20.getLayoutParams();
               if (var41.getChildCount() == 2) {
                  var10 = var20.findViewById(2131296669);
                  Intrinsics.checkNotNullExpressionValue(var10, "view.findViewById<ImageView>(R.id.img_icon)");
                  ViewKt.visible(var10);
                  var3 = ScreenUtils.dp2px(331.0F);
               } else {
                  var10 = var20.findViewById(2131296669);
                  Intrinsics.checkNotNullExpressionValue(var10, "view.findViewById<ImageView>(R.id.img_icon)");
                  ViewKt.gone(var10);
                  var3 = ScreenUtils.dp2px(244.0F);
               }

               var25.width = var3;
               var20.setLayoutParams(var25);
            } else {
               var25 = var20.getLayoutParams();
               if (var41.getChildCount() == 2) {
                  var10 = var20.findViewById(2131296669);
                  Intrinsics.checkNotNullExpressionValue(var10, "view.findViewById<ImageView>(R.id.img_icon)");
                  ViewKt.visible(var10);
                  var3 = ScreenUtils.dp2px(240.0F);
               } else {
                  var10 = var20.findViewById(2131296669);
                  Intrinsics.checkNotNullExpressionValue(var10, "view.findViewById<ImageView>(R.id.img_icon)");
                  ViewKt.gone(var10);
                  var3 = ScreenUtils.dp2px(151.0F);
               }

               var25.width = var3;
               var20.setLayoutParams(var25);
            }

            if (var19 >= var5) {
               break;
            }

            var3 = var19;
         }
      }
   }

   public final void closeEditModel() {
      Iterator var2 = ((Iterable)this.dailyPlantViewList).iterator();

      for(int var1 = 0; var2.hasNext(); ++var1) {
         Object var3 = var2.next();
         if (var1 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         View var6 = (View)var3;
         View var4 = var6.findViewById(2131296936);
         Intrinsics.checkNotNullExpressionValue(var4, "view.findViewById<ImageView>(R.id.ll_state)");
         ViewKt.visible(var4);
         ((CheckBox)var6.findViewById(2131296404)).setChecked(false);
         var6 = var6.findViewById(2131296404);
         Intrinsics.checkNotNullExpressionValue(var6, "view.findViewById<CheckBox>(R.id.checkBox)");
         ViewKt.gone(var6);
      }

      this.editModel = false;
      ViewListener var5 = this.viewlistener;
      if (var5 != null) {
         var5.checkAll(false);
      }

   }

   public final void deleteItem(DailyPlanItem var1) {
      Intrinsics.checkNotNullParameter(var1, "item");
      this.dailyPlantList.remove(var1);
      this.addPlans(this.dailyPlantList);
   }

   public final List<DailyPlanItem> getData() {
      return this.dailyPlantList;
   }

   public final List<DailyPlanItem> getSelectUserPlanRule() {
      List var4 = (List)(new ArrayList());
      Iterator var2 = ((Iterable)this.dailyPlantViewList).iterator();

      for(int var1 = 0; var2.hasNext(); ++var1) {
         Object var3 = var2.next();
         if (var1 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         if (((CheckBox)((View)var3).findViewById(2131296404)).isChecked()) {
            var4.add(this.dailyPlantList.get(var1));
         }
      }

      return CollectionsKt.toList((Iterable)var4);
   }

   public final boolean isEnableClockIn(DailyPlanItem var1) {
      Intrinsics.checkNotNullParameter(var1, "dailyPlanItem");
      int var2 = var1.getPlanMark();
      boolean var3 = true;
      if (var2 == 3 || var1.getPlanStatus() == 1) {
         var3 = false;
      }

      return var3;
   }

   public final boolean isPreToday() {
      return this.isPreToday;
   }

   public final void onDestroy() {
      Timer var1 = this.timer;
      if (var1 != null) {
         var1.cancel();
      }

   }

   public final void openEditModel() {
      Iterator var2 = ((Iterable)this.dailyPlantViewList).iterator();

      for(int var1 = 0; var2.hasNext(); ++var1) {
         Object var3 = var2.next();
         if (var1 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         View var4 = (View)var3;
         View var5 = var4.findViewById(2131296936);
         Intrinsics.checkNotNullExpressionValue(var5, "view.findViewById<ImageView>(R.id.ll_state)");
         ViewKt.gone(var5);
         if (!this.isEnableClockIn((DailyPlanItem)this.dailyPlantList.get(var1))) {
            var5 = var4.findViewById(2131296404);
            Intrinsics.checkNotNullExpressionValue(var5, "view.findViewById<CheckBox>(R.id.checkBox)");
            ViewKt.gone(var5);
         } else {
            var5 = var4.findViewById(2131296404);
            Intrinsics.checkNotNullExpressionValue(var5, "view.findViewById<CheckBox>(R.id.checkBox)");
            ViewKt.visible(var5);
         }
      }

      this.editModel = true;
   }

   public final void scrollToCurrentTime() {
      float var3 = (float)this.timeToInt(DateUtil.getStringByFormat(new Date(), "HH:mm"));
      float var2 = this.minuteHeight;
      float var1 = this.topHeight;
      ViewTimeLineBinding var5 = this.binding;
      ViewTimeLineBinding var4 = var5;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var4 = null;
      }

      var4.scrollView.scrollTo(0, ScreenUtils.dp2px(var3 * var2 - 10.0F + var1));
   }

   public final void selectAllItem(boolean var1) {
      Iterator var3 = ((Iterable)this.dailyPlantViewList).iterator();

      for(int var2 = 0; var3.hasNext(); ++var2) {
         Object var4 = var3.next();
         if (var2 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         View var6 = (View)var4;
         if (this.isEnableClockIn((DailyPlanItem)this.dailyPlantList.get(var2))) {
            ((CheckBox)var6.findViewById(2131296404)).setChecked(var1);
         }
      }

      ViewListener var5 = this.viewlistener;
      if (var5 != null) {
         var5.checkAll(var1);
      }

   }

   public final void setPreToday(boolean var1) {
      this.isPreToday = var1;
   }

   public final void setViewListener(ViewListener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.viewlistener = var1;
   }

   public final void updateView() {
      this.addPlans(this.dailyPlantList);
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\r"},
      d2 = {"Lcom/tpln/clauncher/view/DailyPlanListView$ViewListener;", "", "checkAll", "", "bool", "", "onClockInClick", "item", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "onDeleteClick", "type", "", "onEditClick", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public interface ViewListener {
      void checkAll(boolean var1);

      void onClockInClick(DailyPlanItem var1);

      void onDeleteClick(int var1, DailyPlanItem var2);

      void onEditClick(DailyPlanItem var1);
   }
}
