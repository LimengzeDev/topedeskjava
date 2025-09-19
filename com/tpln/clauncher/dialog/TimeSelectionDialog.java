package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarUtil;
import com.haibin.calendarview.CalendarView;
import com.tpln.clauncher.databinding.DialogTimeSelectionBinding;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fJ6\u0010\t\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018J\u001a\u0010\t\u001a\u00020\u00102\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0#J\u0006\u0010$\u001a\u00020\u0010J\b\u0010%\u001a\u00020\u0018H\u0016J\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0'J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0002H\u0016J\b\u0010*\u001a\u00020\u0010H\u0016J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\fJ\u0016\u0010+\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fJ\u0010\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020\fH\u0016J\u0018\u0010/\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\f2\u0006\u00100\u001a\u00020,H\u0016J\u0018\u00101\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\f2\u0006\u00102\u001a\u00020,H\u0016J\u0010\u00103\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\fH\u0016J\u0018\u00104\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\u0018\u00105\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\f2\u0006\u00106\u001a\u00020,H\u0016J\u0014\u00107\u001a\u00020\u00102\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ>\u00108\u001a\u00020\u001026\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00100\u0012J>\u00109\u001a\u00020\u001026\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00100\u0012J\u0016\u0010:\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fJ\u0006\u0010;\u001a\u00020\u0010R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0011\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"},
   d2 = {"Lcom/tpln/clauncher/dialog/TimeSelectionDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogTimeSelectionBinding;", "Lcom/haibin/calendarview/CalendarView$OnCalendarInterceptListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarRangeSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnMonthChangeListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "addSchemeDate", "", "", "Lcom/haibin/calendarview/Calendar;", "endSelectDate", "onCancelListener", "Lkotlin/Function0;", "", "onConfirmListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startCalendar", "endCalendar", "onMonthChangeListener", "", "year", "month", "startSelectDate", "startYear", "startMonth", "startDay", "endYear", "endMonth", "endDay", "map", "", "clearSchemeDate", "getLayoutId", "getSelectDate", "Lkotlin/Pair;", "initView", "binding", "initWidthHeight", "isAddSchemeDate", "", "calendar", "onCalendarIntercept", "onCalendarInterceptClick", "isClick", "onCalendarRangeSelect", "isEnd", "onCalendarSelectOutOfRange", "onMonthChange", "onSelectOutOfRange", "isOutOfMinRange", "setOnCancelListener", "setOnConfirmListener", "setOnMonthChangeListener", "setSelectDate", "testAddSchemeDate", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TimeSelectionDialog extends BaseDialog<DialogTimeSelectionBinding> implements CalendarView.OnCalendarInterceptListener, CalendarView.OnCalendarRangeSelectListener, CalendarView.OnMonthChangeListener {
   private final Map<String, Calendar> addSchemeDate;
   private Calendar endSelectDate;
   private Function0<Unit> onCancelListener;
   private Function2<? super Calendar, ? super Calendar, Unit> onConfirmListener;
   private Function2<? super Integer, ? super Integer, Unit> onMonthChangeListener;
   private Calendar startSelectDate;

   public TimeSelectionDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, 2131886306);
      this.addSchemeDate = (Map)(new LinkedHashMap());
      this.startSelectDate = new Calendar();
      this.endSelectDate = new Calendar();
   }

   public final void addSchemeDate(int var1, int var2, int var3, int var4, int var5, int var6) {
      Map var9 = (Map)(new LinkedHashMap());
      Calendar var10;
      String var11;
      if (var1 == var4 && var2 == var5) {
         if (var3 <= var6) {
            while(true) {
               var10 = new Calendar();
               var10.setYear(var1);
               var10.setMonth(var2);
               var10.setDay(var3);
               var11 = var10.toString();
               Intrinsics.checkNotNullExpressionValue(var11, "calendar.toString()");
               var9.put(var11, var10);
               if (var3 == var6) {
                  break;
               }

               ++var3;
            }
         }
      } else {
         int var7 = CalendarUtil.getMonthDaysCount(var1, var2);
         if (var3 <= var7) {
            while(true) {
               var10 = new Calendar();
               var10.setYear(var1);
               var10.setMonth(var2);
               var10.setDay(var3);
               var11 = var10.toString();
               Intrinsics.checkNotNullExpressionValue(var11, "calendar.toString()");
               var9.put(var11, var10);
               if (var3 == var7) {
                  break;
               }

               ++var3;
            }
         }

         byte var12 = 1;
         ++var2;

         for(; var2 < var5; ++var2) {
            int var8 = CalendarUtil.getMonthDaysCount(var1, var2);
            if (1 <= var8) {
               var3 = 1;

               while(true) {
                  Calendar var14 = new Calendar();
                  var14.setYear(var1);
                  var14.setMonth(var2);
                  var14.setDay(var3);
                  String var13 = var14.toString();
                  Intrinsics.checkNotNullExpressionValue(var13, "calendar.toString()");
                  var9.put(var13, var14);
                  if (var3 == var8) {
                     break;
                  }

                  ++var3;
               }
            }
         }

         if (1 <= var6) {
            var1 = var12;

            while(true) {
               var10 = new Calendar();
               var10.setYear(var4);
               var10.setMonth(var5);
               var10.setDay(var1);
               var11 = var10.toString();
               Intrinsics.checkNotNullExpressionValue(var11, "calendar.toString()");
               var9.put(var11, var10);
               if (var1 == var6) {
                  break;
               }

               ++var1;
            }
         }
      }

      this.addSchemeDate(var9);
   }

   public final void addSchemeDate(Calendar var1, Calendar var2) {
      Intrinsics.checkNotNullParameter(var1, "startCalendar");
      Intrinsics.checkNotNullParameter(var2, "endCalendar");
      this.addSchemeDate(var1.getYear(), var1.getMonth(), var1.getDay(), var2.getYear(), var2.getMonth(), var2.getDay());
   }

   public final void addSchemeDate(Map<String, ? extends Calendar> var1) {
      Intrinsics.checkNotNullParameter(var1, "map");
      this.addSchemeDate.putAll(var1);
      ((DialogTimeSelectionBinding)this.getBinding()).calendarView.addSchemeDate(var1);
   }

   public final void clearSchemeDate() {
      this.addSchemeDate.clear();
      ((DialogTimeSelectionBinding)this.getBinding()).calendarView.clearSchemeDate();
   }

   public int getLayoutId() {
      return 2131493004;
   }

   public final Pair<Calendar, Calendar> getSelectDate() {
      return new Pair(this.startSelectDate, this.endSelectDate);
   }

   public void initView(DialogTimeSelectionBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.setCanceledOnTouchOutside(true);
      ViewKt.clickDelay$default((View)var1.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final TimeSelectionDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function0 var2 = this.this$0.onCancelListener;
            if (var2 != null) {
               var2.invoke();
            }

            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvConfirm, (Function1)(new Function1<TextView, Unit>(this) {
         final TimeSelectionDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (!Intrinsics.areEqual(this.this$0.startSelectDate.toString(), "00000") && !Intrinsics.areEqual(this.this$0.endSelectDate.toString(), "00000")) {
               Function2 var2 = this.this$0.onConfirmListener;
               if (var2 != null) {
                  var2.invoke(this.this$0.startSelectDate, this.this$0.endSelectDate);
               }

               this.this$0.cancel();
            } else {
               UIExtsKt.toast$default(this.this$0.getContext(), 2131820956, 0, 2, (Object)null);
            }
         }
      }), 0, 0, false, 14, (Object)null);
      var1.calendarView.setOnCalendarRangeSelectListener((CalendarView.OnCalendarRangeSelectListener)this);
      var1.calendarView.setOnMonthChangeListener((CalendarView.OnMonthChangeListener)this);
      var1.calendarView.setOnCalendarInterceptListener((CalendarView.OnCalendarInterceptListener)this);
      java.util.Calendar var4 = java.util.Calendar.getInstance();
      int var2 = var4.get(1);
      int var3 = var4.get(2) + 1;
      var1.calendarView.setRange(var2, var3, 1, var2, var3 + 2, 31);
      var1.tvTime.setText((CharSequence)this.getContext().getString(2131821000, new Object[]{String.valueOf(var1.calendarView.getCurYear()), String.valueOf(var1.calendarView.getCurMonth())}));
   }

   public void initWidthHeight() {
      DialogKt.setWidth((BaseDialog)this, 1.0F);
      Window var1 = this.getWindow();
      WindowManager.LayoutParams var2;
      if (var1 != null) {
         var2 = var1.getAttributes();
      } else {
         var2 = null;
      }

      if (var2 != null) {
         var2.gravity = 80;
      }

      var1 = this.getWindow();
      if (var1 != null) {
         var1.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }

   public final boolean isAddSchemeDate(Calendar var1) {
      Intrinsics.checkNotNullParameter(var1, "calendar");
      return this.addSchemeDate.keySet().contains(var1.toString());
   }

   public final boolean isAddSchemeDate(Calendar var1, Calendar var2) {
      Intrinsics.checkNotNullParameter(var1, "startCalendar");
      Intrinsics.checkNotNullParameter(var2, "endCalendar");
      String var8 = var1.toString();
      Intrinsics.checkNotNullExpressionValue(var8, "startCalendar.toString()");
      String var9 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var9, "endCalendar.toString()");
      Iterable var6 = (Iterable)this.addSchemeDate.keySet();
      boolean var5 = var6 instanceof Collection;
      boolean var4 = true;
      if (!var5 || !((Collection)var6).isEmpty()) {
         Iterator var7 = var6.iterator();

         while(var7.hasNext()) {
            String var10 = (String)var7.next();
            boolean var3;
            if (var10.compareTo(var8) > 0 && var10.compareTo(var9) < 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               return var4;
            }
         }
      }

      var4 = false;
      return var4;
   }

   public boolean onCalendarIntercept(Calendar var1) {
      Intrinsics.checkNotNullParameter(var1, "calendar");
      int var3 = var1.getYear();
      int var2 = ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurYear();
      boolean var4 = true;
      if (var3 >= var2 && (var1.getYear() != ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurYear() || var1.getMonth() >= ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurMonth()) && (var1.getYear() != ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurYear() || var1.getMonth() != ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurMonth() || var1.getDay() >= ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurDay()) && !this.isAddSchemeDate(var1)) {
         var4 = false;
      }

      return var4;
   }

   public void onCalendarInterceptClick(Calendar var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "calendar");
   }

   public void onCalendarRangeSelect(Calendar var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "calendar");
      if (var2) {
         this.endSelectDate = var1;
         if (this.isAddSchemeDate(this.startSelectDate, var1)) {
            ((DialogTimeSelectionBinding)this.getBinding()).calendarView.clearSelectRange();
            this.startSelectDate = var1;
            ((DialogTimeSelectionBinding)this.getBinding()).calendarView.setSelectStartCalendar(var1);
            UIExtsKt.toast$default(this.getContext(), this.getContext().getString(2131820909), 0, 2, (Object)null);
         }
      } else {
         this.startSelectDate = var1;
         this.endSelectDate = new Calendar();
         UIExtsKt.toast$default(this.getContext(), this.getContext().getString(2131820951), 0, 2, (Object)null);
      }

   }

   public void onCalendarSelectOutOfRange(Calendar var1) {
      Intrinsics.checkNotNullParameter(var1, "calendar");
   }

   public void onMonthChange(int var1, int var2) {
      ((DialogTimeSelectionBinding)this.getBinding()).tvTime.setText((CharSequence)this.getContext().getString(2131821000, new Object[]{String.valueOf(var1), String.valueOf(var2)}));
      Function2 var3 = this.onMonthChangeListener;
      if (var3 != null) {
         var3.invoke(var1, var2);
      }

   }

   public void onSelectOutOfRange(Calendar var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "calendar");
      if (!var2) {
         UIExtsKt.toast$default(this.getContext(), this.getContext().getString(2131820910), 0, 2, (Object)null);
      }

   }

   public final void setOnCancelListener(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onCancelListener");
      this.onCancelListener = var1;
   }

   public final void setOnConfirmListener(Function2<? super Calendar, ? super Calendar, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onConfirmListener");
      this.onConfirmListener = var1;
   }

   public final void setOnMonthChangeListener(Function2<? super Integer, ? super Integer, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onMonthChangeListener");
      this.onMonthChangeListener = var1;
   }

   public final void setSelectDate(Calendar var1, Calendar var2) {
      Intrinsics.checkNotNullParameter(var1, "startCalendar");
      Intrinsics.checkNotNullParameter(var2, "endCalendar");
      this.startSelectDate = var1;
      this.endSelectDate = var2;
      ((DialogTimeSelectionBinding)this.getBinding()).calendarView.setSelectCalendarRange(var1, var2);
   }

   public final void testAddSchemeDate() {
      int var3 = ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurDay();
      int var4 = ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurYear();
      int var2 = ((DialogTimeSelectionBinding)this.getBinding()).calendarView.getCurMonth();
      Map var5 = (Map)(new LinkedHashMap());

      for(int var1 = 1; var1 < 4; ++var1) {
         Calendar var7 = new Calendar();
         var7.setYear(var4);
         var7.setMonth(var2);
         var7.setDay(var3 + var1);
         String var6 = var7.toString();
         Intrinsics.checkNotNullExpressionValue(var6, "calendar.toString()");
         var5.put(var6, var7);
      }

      this.addSchemeDate(var5);
   }
}
