package com.tpln.clauncher.view.weekcalendar.view;

import android.app.Application;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.core.content.ContextCompat;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.R;
import com.tpln.clauncher.databinding.ItemCalendarBinding;
import com.tpln.clauncher.view.weekcalendar.entity.CalendarData;
import com.tpln.clauncher.view.weekcalendar.utils.WeekCalendarUtil;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.L;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 J2\u00020\u0001:\u0004IJKLB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010'\u001a\u00020 H\u0002J\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010)\u001a\u00020\u000fJ\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020$H\u0002J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010.\u001a\u00020\u000fJ\u0010\u0010/\u001a\u00020+2\b\b\u0002\u00100\u001a\u00020\u000fJ\b\u00101\u001a\u000202H\u0002J\u0012\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\nH\u0002J\u001a\u00105\u001a\u0002022\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u00106\u001a\u000202H\u0002J\b\u00107\u001a\u000202H\u0002J\u000e\u00108\u001a\u00020+2\u0006\u00109\u001a\u00020$J\u0015\u0010:\u001a\u00020+2\b\u0010;\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010<J\b\u0010=\u001a\u0004\u0018\u00010\nJ\b\u0010>\u001a\u0004\u0018\u00010\nJ\u0010\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u0002022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u000e\u0010C\u001a\u0002022\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010D\u001a\u0002022\b\u0010\u0013\u001a\u0004\u0018\u00010\rJ\u000e\u0010E\u001a\u0002022\u0006\u0010)\u001a\u00020\u000fJ\u000e\u0010F\u001a\u0002022\u0006\u0010.\u001a\u00020\u000fJ\u000e\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020\nR\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010%\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"},
   d2 = {"Lcom/tpln/clauncher/view/weekcalendar/view/WeekCalendar;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "calendarDatas", "", "Lcom/tpln/clauncher/view/weekcalendar/entity/CalendarData;", "dayOfSelected", "dialogListener", "Landroid/view/View$OnClickListener;", "hideTodayName", "", "isShowMonth", "isTodayIsSelectedDay", "()Z", "listener", "Lcom/tpln/clauncher/view/weekcalendar/view/WeekCalendar$OnDateClickListener;", "llYearMonth", "mLastX", "", "mRvDay", "Landroid/widget/ViewFlipper;", "mTvMonth", "Landroid/widget/TextView;", "mTvYear", "onCurrentMonthDateListener", "Lcom/tpln/clauncher/view/weekcalendar/view/WeekCalendar$OnCurrentMonthDateListener;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "theDayForShow", "today", "weekPosition", "", "weeks", "", "addDayView", "getLastWeekDatas", "isShowLastWeek", "getMonthStrByMonth", "", "month", "getNextWeekDatas", "isShowNextWeek", "getTheDayOfSelected", "isInternation", "getToday", "", "getWholeMonthDatas", "data", "init", "initDatas", "initView", "numMonth2CapitalStr", "monthNum", "numberToChinese", "number", "(Ljava/lang/Integer;)Ljava/lang/String;", "obtainTheDayOfSelected", "obtainToday", "onInterceptTouchEvent", "event", "Landroid/view/MotionEvent;", "setOnCurrentMonthDateListener", "setOnDateClickListener", "setOnShowDialog", "showLastView", "showNextView", "showSelectDay", "selectDay", "CalendarAdapter", "Companion", "OnCurrentMonthDateListener", "OnDateClickListener", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WeekCalendar extends LinearLayout {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String[] numArray = new String[]{"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};
   private static final String[] unitArray = new String[]{"", "十", "百", "千", "万", "十", "百", "千", "亿", "十", "百", "千", "万"};
   private List<? extends CalendarData> calendarDatas;
   private CalendarData dayOfSelected;
   private View.OnClickListener dialogListener;
   private boolean hideTodayName;
   private boolean isShowMonth;
   private OnDateClickListener listener;
   private LinearLayout llYearMonth;
   private float mLastX;
   private ViewFlipper mRvDay;
   private TextView mTvMonth;
   private TextView mTvYear;
   private OnCurrentMonthDateListener onCurrentMonthDateListener;
   private RecyclerView recyclerView;
   private CalendarData theDayForShow;
   private CalendarData today;
   private int weekPosition;
   private Map<Integer, ? extends List<? extends CalendarData>> weeks;

   // $FF: synthetic method
   public static void $r8$lambda$beF_ahGhluQVYgK56mL2B2wu_aM/* $FF was: $r8$lambda$beF-ahGhluQVYgK56mL2B2wu_aM*/(WeekCalendar var0, View var1) {
      initView$lambda$1(var0, var1);
   }

   public WeekCalendar(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.isShowMonth = true;
      this.mLastX = -1.0F;
      this.init(var1, (AttributeSet)null);
   }

   public WeekCalendar(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, var2);
      this.isShowMonth = true;
      this.mLastX = -1.0F;
      this.init(var1, var2);
   }

   private final RecyclerView addDayView() {
      LinearLayout.LayoutParams var1 = new LinearLayout.LayoutParams(-1, -2);
      Context var2 = this.getContext();
      Intrinsics.checkNotNull(var2);
      RecyclerView var3 = new RecyclerView(var2);
      var3.setLayoutManager((RecyclerView.LayoutManager)(new GridLayoutManager(this.getContext(), 7)));
      var3.setLayoutParams((ViewGroup.LayoutParams)var1);
      return var3;
   }

   private final String getMonthStrByMonth(int var1) {
      String var2;
      switch (var1) {
         case 1:
            var2 = this.getContext().getString(2131820884);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_1)");
            break;
         case 2:
            var2 = this.getContext().getString(2131820888);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_2)");
            break;
         case 3:
            var2 = this.getContext().getString(2131820889);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_3)");
            break;
         case 4:
            var2 = this.getContext().getString(2131820890);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_4)");
            break;
         case 5:
            var2 = this.getContext().getString(2131820891);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_5)");
            break;
         case 6:
            var2 = this.getContext().getString(2131820892);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_6)");
            break;
         case 7:
            var2 = this.getContext().getString(2131820893);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_7)");
            break;
         case 8:
            var2 = this.getContext().getString(2131820894);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_8)");
            break;
         case 9:
            var2 = this.getContext().getString(2131820895);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…launcher_month_of_year_9)");
            break;
         case 10:
            var2 = this.getContext().getString(2131820885);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…auncher_month_of_year_10)");
            break;
         case 11:
            var2 = this.getContext().getString(2131820886);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…auncher_month_of_year_11)");
            break;
         case 12:
            var2 = this.getContext().getString(2131820887);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…auncher_month_of_year_12)");
            break;
         default:
            var2 = "";
      }

      return var2;
   }

   // $FF: synthetic method
   public static String getTheDayOfSelected$default(WeekCalendar var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      return var0.getTheDayOfSelected(var1);
   }

   private final void getToday() {
      Date var3 = new Date();
      String var5 = (new SimpleDateFormat("yyyy-M-d")).format(var3);
      Intrinsics.checkNotNullExpressionValue(var5, "currentDate");
      CharSequence var6 = (CharSequence)var5;
      Object[] var4 = ((Collection)StringsKt.split$default(var6, new String[]{"-"}, false, 0, 6, (Object)null)).toArray(new String[0]);
      Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      int var2 = Integer.parseInt(((String[])var4)[0]);
      var4 = ((Collection)StringsKt.split$default(var6, new String[]{"-"}, false, 0, 6, (Object)null)).toArray(new String[0]);
      Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      int var1 = Integer.parseInt(((String[])var4)[1]);
      Object[] var7 = ((Collection)StringsKt.split$default(var6, new String[]{"-"}, false, 0, 6, (Object)null)).toArray(new String[0]);
      Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      this.today = new CalendarData(var2, var1, Integer.parseInt(((String[])var7)[2]));
   }

   private final void getWholeMonthDatas(CalendarData var1) {
      List var2 = WeekCalendarUtil.getWholeMonthDay(var1);
      this.calendarDatas = var2;
      this.weeks = WeekCalendarUtil.getWholeWeeks(var2);
      OnCurrentMonthDateListener var3 = this.onCurrentMonthDateListener;
      if (var3 != null) {
         Intrinsics.checkNotNull(var3);
         Intrinsics.checkNotNull(var1);
         var3.onCallbackMonthDate(String.valueOf(var1.year), String.valueOf(var1.month));
      }

   }

   private final void init(Context var1, AttributeSet var2) {
      Object var3 = var1.getSystemService("layout_inflater");
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type android.view.LayoutInflater");
      ((LayoutInflater)var3).inflate(2131493199, (ViewGroup)this, true);
      View var5 = this.findViewById(2131296942);
      Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.widget.LinearLayout");
      this.llYearMonth = (LinearLayout)var5;
      var5 = this.findViewById(2131297663);
      Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.widget.TextView");
      this.mTvYear = (TextView)var5;
      var5 = this.findViewById(2131297489);
      Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.widget.TextView");
      this.mTvMonth = (TextView)var5;
      var5 = this.findViewById(2131297141);
      Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.widget.ViewFlipper");
      this.mRvDay = (ViewFlipper)var5;
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.WeekCalendar);
      Intrinsics.checkNotNullExpressionValue(var4, "context.obtainStyledAttr…R.styleable.WeekCalendar)");
      this.hideTodayName = var4.getBoolean(2, false);
      this.isShowMonth = var4.getBoolean(3, true);
      this.initDatas();
      this.initView();
      var4.recycle();
   }

   private final void initDatas() {
      this.calendarDatas = (List)(new ArrayList());
      this.getToday();
      CalendarData var1 = this.today;
      this.dayOfSelected = var1;
      this.theDayForShow = var1;
      this.getWholeMonthDatas(var1);
      this.weekPosition = WeekCalendarUtil.getTheWeekPosition(this.weeks, this.dayOfSelected);
   }

   private final void initView() {
      RecyclerView var1 = this.addDayView();
      this.recyclerView = var1;
      Intrinsics.checkNotNull(var1);
      CalendarAdapter var2 = new CalendarAdapter(this);
      Map var3 = this.weeks;
      Intrinsics.checkNotNull(var3);
      var2.setData((List)var3.get(this.weekPosition));
      var1.setAdapter((RecyclerView.Adapter)var2);
      ViewFlipper var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.addView((View)this.recyclerView, 0);
      LinearLayout var5 = this.llYearMonth;
      Intrinsics.checkNotNull(var5);
      var5.setOnClickListener(new WeekCalendar$$ExternalSyntheticLambda0(this));
   }

   private static final void initView$lambda$1(WeekCalendar var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      View.OnClickListener var2 = var0.dialogListener;
      if (var2 != null) {
         Intrinsics.checkNotNull(var2);
         var2.onClick(var1);
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final List<CalendarData> getLastWeekDatas(boolean var1) {
      int var2 = this.weekPosition;
      Map var6;
      if (var2 != 0 && var1) {
         this.weekPosition = var2 - 1;
      } else {
         CalendarData var4 = this.theDayForShow;
         Intrinsics.checkNotNull(var4);
         if (var4.isLastMonthDay) {
            var4 = this.theDayForShow;
         } else {
            var4 = WeekCalendarUtil.getTheDayOfLastMonth(this.theDayForShow);
         }

         this.theDayForShow = var4;
         this.getWholeMonthDatas(var4);
         if (var1) {
            var6 = this.weeks;
            Intrinsics.checkNotNull(var6);
            int var3 = var6.size();
            byte var5;
            if (WeekCalendarUtil.getWeekdayOfEndDayInMonth(this.theDayForShow) == 6) {
               var5 = 1;
            } else {
               var5 = 2;
            }

            var2 = var3 - var5;
         } else {
            var2 = 0;
         }

         this.weekPosition = var2;
      }

      var6 = this.weeks;
      Intrinsics.checkNotNull(var6);
      Object var7 = var6.get(this.weekPosition);
      Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.collections.List<com.tpln.clauncher.view.weekcalendar.entity.CalendarData>");
      return (List)var7;
   }

   public final List<CalendarData> getNextWeekDatas(boolean var1) {
      int var4 = this.weekPosition;
      Map var5 = this.weeks;
      Intrinsics.checkNotNull(var5);
      int var3 = var5.size();
      byte var2 = 1;
      if (var4 != var3 - 1 && var1) {
         ++this.weekPosition;
      } else {
         CalendarData var6 = this.theDayForShow;
         Intrinsics.checkNotNull(var6);
         if (var6.isNextMonthDay) {
            var6 = this.theDayForShow;
         } else {
            var6 = WeekCalendarUtil.getTheDayOfNextMonth(this.theDayForShow);
         }

         this.theDayForShow = var6;
         this.getWholeMonthDatas(var6);
         if (WeekCalendarUtil.getWeekdayOfFirstDayInMonth(this.theDayForShow) == 0 || !var1) {
            var2 = 0;
         }

         this.weekPosition = var2;
      }

      var5 = this.weeks;
      Intrinsics.checkNotNull(var5);
      Object var7 = var5.get(this.weekPosition);
      Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.collections.List<com.tpln.clauncher.view.weekcalendar.entity.CalendarData>");
      return (List)var7;
   }

   public final String getTheDayOfSelected(boolean var1) {
      CalendarData var7 = this.dayOfSelected;
      if (var7 != null) {
         Intrinsics.checkNotNull(var7);
         int var2 = var7.year;
         var7 = this.dayOfSelected;
         Intrinsics.checkNotNull(var7);
         int var3 = var7.month;
         var7 = this.dayOfSelected;
         Intrinsics.checkNotNull(var7);
         int var4 = var7.day;
         Calendar var10 = Calendar.getInstance();
         var10.set(var2, var3 - 1, var4, 0, 0, 0);
         var10.set(14, 0);
         long var5 = var10.getTimeInMillis();
         String var8 = "yyyy-MM-dd";
         String var11 = var8;
         if (var1) {
            Application var9 = AppManagerKt.getApplication();
            var11 = var8;
            if (var9 != null) {
               var11 = var9.getString(2131820964);
               if (var11 == null) {
                  var11 = var8;
               }
            }
         }

         var8 = DateUtil.INSTANCE.format(var5, var11);
         StringBuilder var12 = new StringBuilder();
         var12.append("格式化后:");
         var12.append(var8);
         L.d(var12.toString());
         return var8;
      } else {
         return "";
      }
   }

   public final boolean isTodayIsSelectedDay() {
      CalendarData var2 = this.today;
      Intrinsics.checkNotNull(var2);
      boolean var1;
      if (var2.isSameDay(this.theDayForShow)) {
         var2 = this.today;
         Intrinsics.checkNotNull(var2);
         if (var2.isSameDay(this.dayOfSelected)) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   public final String numMonth2CapitalStr(int var1) {
      String var2;
      switch (var1) {
         case 1:
            var2 = this.getContext().getString(2131820870);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_1)");
            break;
         case 2:
            var2 = this.getContext().getString(2131820874);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_2)");
            break;
         case 3:
            var2 = this.getContext().getString(2131820875);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_3)");
            break;
         case 4:
            var2 = this.getContext().getString(2131820876);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_4)");
            break;
         case 5:
            var2 = this.getContext().getString(2131820877);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_5)");
            break;
         case 6:
            var2 = this.getContext().getString(2131820878);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_6)");
            break;
         case 7:
            var2 = this.getContext().getString(2131820879);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_7)");
            break;
         case 8:
            var2 = this.getContext().getString(2131820880);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_8)");
            break;
         case 9:
            var2 = this.getContext().getString(2131820881);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…_month_capital_of_year_9)");
            break;
         case 10:
            var2 = this.getContext().getString(2131820871);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…month_capital_of_year_10)");
            break;
         case 11:
            var2 = this.getContext().getString(2131820872);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…month_capital_of_year_11)");
            break;
         case 12:
            var2 = this.getContext().getString(2131820873);
            Intrinsics.checkNotNullExpressionValue(var2, "context.getString(R.stri…month_capital_of_year_12)");
            break;
         default:
            var2 = "";
      }

      return var2;
   }

   public final String numberToChinese(Integer var1) {
      if (var1 == null) {
         return "";
      } else if (var1 == 0) {
         return "零";
      } else {
         char[] var5 = var1.toString().toCharArray();
         Intrinsics.checkNotNullExpressionValue(var5, "this as java.lang.String).toCharArray()");
         int var4 = var5.length;
         StringBuilder var9 = new StringBuilder();
         int var2 = 0;

         while(true) {
            boolean var3 = true;
            if (var2 >= var4) {
               String var11 = var9.toString();
               Intrinsics.checkNotNullExpressionValue(var11, "stringBuilder.toString()");
               String var10 = var11;
               if (var11.length() > 1) {
                  char[] var13 = var11.toCharArray();
                  Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String).toCharArray()");
                  var10 = var11;
                  if (var13[0] == 19968) {
                     var13 = var11.toCharArray();
                     Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String).toCharArray()");
                     var10 = var11;
                     if (var13[1] == 21313) {
                        var10 = var11.substring(1);
                        Intrinsics.checkNotNullExpressionValue(var10, "this as java.lang.String).substring(startIndex)");
                     }
                  }
               }

               return var10;
            }

            StringBuilder var6 = new StringBuilder();
            var6.append(var5[var2]);
            var6.append("");
            Integer var12 = Integer.valueOf(var6.toString());
            if (var12 == null || var12 != 0) {
               var3 = false;
            }

            String var7 = unitArray[var4 - 1 - var2];
            if (!var3) {
               String[] var8;
               if (var2 == 0) {
                  var8 = numArray;
                  Intrinsics.checkNotNullExpressionValue(var12, "num");
                  var9.append(var8[var12]);
                  var9.append(var7);
               } else if (var5[var2 - 1] == '0') {
                  var9.append("零");
                  var8 = numArray;
                  Intrinsics.checkNotNullExpressionValue(var12, "num");
                  var9.append(var8[var12]);
                  var9.append(var7);
               } else {
                  var8 = numArray;
                  Intrinsics.checkNotNullExpressionValue(var12, "num");
                  var9.append(var8[var12]);
                  var9.append(var7);
               }
            }

            ++var2;
         }
      }
   }

   public final CalendarData obtainTheDayOfSelected() {
      return this.dayOfSelected;
   }

   public final CalendarData obtainToday() {
      return this.today;
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      int var3 = var1.getAction();
      if (var3 != 0) {
         if (var3 == 2) {
            float var2 = this.mLastX - var1.getRawX();
            if (var2 > 80.0F) {
               this.showNextView(true);
               return true;
            }

            if (var2 < -80.0F) {
               this.showLastView(true);
               return true;
            }
         }
      } else {
         this.mLastX = var1.getRawX();
      }

      return super.onInterceptTouchEvent(var1);
   }

   public final void setOnCurrentMonthDateListener(OnCurrentMonthDateListener var1) {
      this.onCurrentMonthDateListener = var1;
   }

   public final void setOnDateClickListener(OnDateClickListener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.listener = var1;
   }

   public final void setOnShowDialog(View.OnClickListener var1) {
      this.dialogListener = var1;
   }

   public final void showLastView(boolean var1) {
      RecyclerView var2 = this.addDayView();
      CalendarAdapter var3 = new CalendarAdapter(this);
      var3.setData(this.getLastWeekDatas(var1));
      var2.setAdapter((RecyclerView.Adapter)var3);
      ViewFlipper var5 = this.mRvDay;
      Intrinsics.checkNotNull(var5);
      var5.addView((View)var2, 1);
      ViewFlipper var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.setInAnimation(AnimationUtils.loadAnimation(this.getContext(), 2130772018));
      var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.setOutAnimation(AnimationUtils.loadAnimation(this.getContext(), 2130772019));
      var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.showNext();
      var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.removeViewAt(0);
   }

   public final void showNextView(boolean var1) {
      RecyclerView var2 = this.addDayView();
      CalendarAdapter var3 = new CalendarAdapter(this);
      var3.setData(this.getNextWeekDatas(var1));
      var2.setAdapter((RecyclerView.Adapter)var3);
      ViewFlipper var5 = this.mRvDay;
      Intrinsics.checkNotNull(var5);
      var5.addView((View)var2, 1);
      ViewFlipper var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.setInAnimation(AnimationUtils.loadAnimation(this.getContext(), 2130772016));
      var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.setOutAnimation(AnimationUtils.loadAnimation(this.getContext(), 2130772017));
      var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.showNext();
      var4 = this.mRvDay;
      Intrinsics.checkNotNull(var4);
      var4.removeViewAt(0);
   }

   public final boolean showSelectDay(CalendarData var1) {
      Intrinsics.checkNotNullParameter(var1, "selectDay");
      if (var1.isSameDay(this.theDayForShow) && var1.isSameDay(this.dayOfSelected) && this.weekPosition == WeekCalendarUtil.getTheWeekPosition(this.weeks, var1)) {
         return true;
      } else {
         int var2;
         label45: {
            CalendarData var4 = this.theDayForShow;
            Intrinsics.checkNotNull(var4);
            if (var4.year <= var1.year) {
               var4 = this.theDayForShow;
               Intrinsics.checkNotNull(var4);
               if (var4.month <= var1.month) {
                  var4 = this.theDayForShow;
                  Intrinsics.checkNotNull(var4);
                  if (var4.year >= var1.year) {
                     var4 = this.theDayForShow;
                     Intrinsics.checkNotNull(var4);
                     if (var4.month >= var1.month) {
                        int var3 = WeekCalendarUtil.getTheWeekPosition(this.weeks, var1);
                        var2 = this.weekPosition;
                        if (var2 < var3) {
                           var2 = 1;
                        } else if (var2 > var3) {
                           var2 = 2;
                        } else {
                           var2 = 0;
                        }

                        this.weekPosition = var3;
                        break label45;
                     }
                  }

                  this.getWholeMonthDatas(var1);
                  this.weekPosition = WeekCalendarUtil.getTheWeekPosition(this.weeks, var1);
                  var2 = 1;
                  break label45;
               }
            }

            this.getWholeMonthDatas(var1);
            this.weekPosition = WeekCalendarUtil.getTheWeekPosition(this.weeks, var1);
            var2 = 2;
         }

         this.dayOfSelected = var1;
         this.theDayForShow = var1;
         RecyclerView var6 = this.addDayView();
         CalendarAdapter var5 = new CalendarAdapter(this);
         Map var8 = this.weeks;
         Intrinsics.checkNotNull(var8);
         var5.setData((List)var8.get(this.weekPosition));
         var6.setAdapter((RecyclerView.Adapter)var5);
         ViewFlipper var9 = this.mRvDay;
         Intrinsics.checkNotNull(var9);
         var9.addView((View)var6, 1);
         ViewFlipper var7;
         if (var2 != 1) {
            if (var2 != 2) {
               var7 = this.mRvDay;
               Intrinsics.checkNotNull(var7);
               var7.setInAnimation((Animation)null);
               var7 = this.mRvDay;
               Intrinsics.checkNotNull(var7);
               var7.setOutAnimation((Animation)null);
            } else {
               var7 = this.mRvDay;
               Intrinsics.checkNotNull(var7);
               var7.setInAnimation(AnimationUtils.loadAnimation(this.getContext(), 2130772018));
               var7 = this.mRvDay;
               Intrinsics.checkNotNull(var7);
               var7.setOutAnimation(AnimationUtils.loadAnimation(this.getContext(), 2130772019));
            }
         } else {
            var7 = this.mRvDay;
            Intrinsics.checkNotNull(var7);
            var7.setInAnimation(AnimationUtils.loadAnimation(this.getContext(), 2130772016));
            var7 = this.mRvDay;
            Intrinsics.checkNotNull(var7);
            var7.setOutAnimation(AnimationUtils.loadAnimation(this.getContext(), 2130772017));
         }

         var7 = this.mRvDay;
         Intrinsics.checkNotNull(var7);
         var7.showNext();
         var7 = this.mRvDay;
         Intrinsics.checkNotNull(var7);
         var7.removeViewAt(0);
         return false;
      }
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"},
      d2 = {"Lcom/tpln/clauncher/view/weekcalendar/view/WeekCalendar$CalendarAdapter;", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/clauncher/view/weekcalendar/entity/CalendarData;", "Lcom/tpln/clauncher/databinding/ItemCalendarBinding;", "(Lcom/tpln/clauncher/view/weekcalendar/view/WeekCalendar;)V", "bindOtherViewIfNeed", "", "binding", "t", "position", "", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class CalendarAdapter extends BaseRVSimpleAdapter<CalendarData, ItemCalendarBinding> {
      final WeekCalendar this$0;

      // $FF: synthetic method
      public static void $r8$lambda$VyVJfTD9hs101lrHRsnt5Cestxs(WeekCalendar var0, CalendarData var1, CalendarAdapter var2, View var3) {
         bindOtherViewIfNeed$lambda$0(var0, var1, var2, var3);
      }

      public CalendarAdapter(WeekCalendar var1) {
         this.this$0 = var1;
         Context var2 = var1.getContext();
         Intrinsics.checkNotNullExpressionValue(var2, "context");
         super(var2, (List)null, 2131493043, 0, (Function2)null.INSTANCE);
      }

      private static final void bindOtherViewIfNeed$lambda$0(WeekCalendar var0, CalendarData var1, CalendarAdapter var2, View var3) {
         Intrinsics.checkNotNullParameter(var0, "this$0");
         Intrinsics.checkNotNullParameter(var1, "$t");
         Intrinsics.checkNotNullParameter(var2, "this$1");
         var0.dayOfSelected = var1;
         var0.theDayForShow = var1;
         var2.notifyDataSetChanged();
         if (var0.listener != null) {
            OnDateClickListener var4 = var0.listener;
            Intrinsics.checkNotNull(var4);
            var4.onDateClick(WeekCalendar.getTheDayOfSelected$default(var0, false, 1, (Object)null));
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var3);
      }

      public void bindOtherViewIfNeed(ItemCalendarBinding var1, CalendarData var2, int var3) {
         Intrinsics.checkNotNullParameter(var1, "binding");
         Intrinsics.checkNotNullParameter(var2, "t");
         super.bindOtherViewIfNeed((ViewDataBinding)var1, var2, var3);
         Object var4 = this.getItem(var3);
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type com.tpln.clauncher.view.weekcalendar.entity.CalendarData");
         CalendarData var8 = (CalendarData)var4;
         LinearLayout var10 = var1.llBg;
         Intrinsics.checkNotNullExpressionValue(var10, "binding.llBg");
         TextView var6 = var1.tvMonth;
         Intrinsics.checkNotNullExpressionValue(var6, "binding.tvMonth");
         TextView var5 = var1.tvCalendarDay;
         Intrinsics.checkNotNullExpressionValue(var5, "binding.tvCalendarDay");
         TextView var7 = var1.tvCalendarWeek;
         Intrinsics.checkNotNullExpressionValue(var7, "binding.tvCalendarWeek");
         if (var3 == 0) {
            TextView var9 = this.this$0.mTvYear;
            Intrinsics.checkNotNull(var9);
            var9.setText((CharSequence)String.valueOf(var8.year));
            var9 = this.this$0.mTvMonth;
            Intrinsics.checkNotNull(var9);
            var9.setText((CharSequence)this.this$0.getMonthStrByMonth(var8.month));
         }

         if (var8.day == 1) {
            var6.setVisibility(0);
            var6.setText((CharSequence)this.this$0.numMonth2CapitalStr(var8.month));
            var6.setBackgroundColor(Color.parseColor("#ffffffff"));
            var6.setTextColor(Color.parseColor("#7B8188"));
         } else {
            var6.setVisibility(8);
         }

         var7.setText((CharSequence)WeekCalendarUtil.getWeekString(this.this$0.getContext()).get(var3));
         if (!this.this$0.hideTodayName) {
            if (!var8.isSameDay(this.this$0.today)) {
               var5.setText((CharSequence)String.valueOf(var8.day));
            } else {
               var5.setText((CharSequence)"今");
            }
         } else {
            var5.setText((CharSequence)String.valueOf(var8.day));
         }

         if (var8.isSameDay(this.this$0.dayOfSelected)) {
            Context var16 = this.this$0.getContext();
            Intrinsics.checkNotNull(var16);
            var7.setTextColor(ContextCompat.getColor(var16, 2131100118));
            Context var15 = this.this$0.getContext();
            Intrinsics.checkNotNull(var15);
            var5.setTextColor(ContextCompat.getColor(var15, 2131100118));
            var10.setBackgroundResource(2131231154);
            var6.setBackgroundColor(0);
            var6.setTextColor(-1);
            var5 = this.this$0.mTvYear;
            Intrinsics.checkNotNull(var5);
            CalendarData var11 = this.this$0.dayOfSelected;
            Intrinsics.checkNotNull(var11);
            var5.setText((CharSequence)String.valueOf(var11.year));
            var6 = this.this$0.mTvMonth;
            Intrinsics.checkNotNull(var6);
            WeekCalendar var12 = this.this$0;
            CalendarData var13 = var12.dayOfSelected;
            Intrinsics.checkNotNull(var13);
            var6.setText((CharSequence)var12.getMonthStrByMonth(var13.month));
         } else {
            Context var14;
            if (var8.isSameDay(this.this$0.today)) {
               var14 = this.this$0.getContext();
               Intrinsics.checkNotNull(var14);
               var7.setTextColor(ContextCompat.getColor(var14, 2131099900));
               var14 = this.this$0.getContext();
               Intrinsics.checkNotNull(var14);
               var5.setTextColor(ContextCompat.getColor(var14, 2131099900));
            } else {
               var7.setTextColor(Color.parseColor("#ff444444"));
               var14 = this.this$0.getContext();
               Intrinsics.checkNotNull(var14);
               var5.setTextColor(ContextCompat.getColor(var14, 2131100118));
            }

            var10.setBackground((Drawable)null);
         }

         var1.getRoot().setOnClickListener(new WeekCalendar$CalendarAdapter$$ExternalSyntheticLambda0(this.this$0, var2, this));
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lcom/tpln/clauncher/view/weekcalendar/view/WeekCalendar$Companion;", "", "()V", "numArray", "", "", "getNumArray", "()[Ljava/lang/String;", "[Ljava/lang/String;", "unitArray", "getUnitArray", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final String[] getNumArray() {
         return WeekCalendar.numArray;
      }

      public final String[] getUnitArray() {
         return WeekCalendar.unitArray;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"},
      d2 = {"Lcom/tpln/clauncher/view/weekcalendar/view/WeekCalendar$OnCurrentMonthDateListener;", "", "onCallbackMonthDate", "", "year", "", "month", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public interface OnCurrentMonthDateListener {
      void onCallbackMonthDate(String var1, String var2);
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"},
      d2 = {"Lcom/tpln/clauncher/view/weekcalendar/view/WeekCalendar$OnDateClickListener;", "", "onDateClick", "", "time", "", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public interface OnDateClickListener {
      void onDateClick(String var1);
   }
}
