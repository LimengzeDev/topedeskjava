package com.tpln.clauncher.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.fragment.app.FragmentActivity;
import com.tpln.clauncher.bean.CheckControllModel;
import com.tpln.clauncher.bean.ControllItem;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u0001\"\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u0003*\u0002H\u00022\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a3\u0010\u0007\u001a\u00020\b\"\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u0003*\u0002H\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000e\u001a'\u0010\u000f\u001a\u00020\u0001\"\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u0003*\u0002H\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0010\u001a\u00020\u0001\"\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u0003*\u0002H\u00022\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013¨\u0006\u0014"},
   d2 = {"checkInControll", "", "T", "Lcom/tpln/clauncher/utils/CommonCheckAppFragment;", "checkControllModel", "Lcom/tpln/clauncher/bean/CheckControllModel;", "(Lcom/tpln/clauncher/utils/CommonCheckAppFragment;Lcom/tpln/clauncher/bean/CheckControllModel;)V", "getTimeControllString", "Landroid/text/SpannableStringBuilder;", "lists", "", "Lcom/tpln/clauncher/bean/ControllItem;", "isFirstTips", "", "(Lcom/tpln/clauncher/utils/CommonCheckAppFragment;Ljava/util/List;Z)Landroid/text/SpannableStringBuilder;", "open", "openChinese", "type", "", "(Lcom/tpln/clauncher/utils/CommonCheckAppFragment;I)V", "app_tclRelease"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class CheckAppKt {
   // $FF: synthetic method
   public static void $r8$lambda$5ZOnnO2GOQuELGt9eR3wHzDaXj8(Function1 var0, Object var1) {
      open$lambda$3$lambda$2(var0, var1);
   }

   public static final <T extends CommonCheckAppFragment<?>> void checkInControll(T var0, CheckControllModel var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "checkControllModel");
      var0.setMCheckControllModel(var1);
      Collection var3 = (Collection)var1.getTimeSlot();
      boolean var2;
      if (var3 != null && !var3.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         var0.openNewChinese();
      } else if (var1.checkInControll(new Date())) {
         SpannableStringBuilder var9 = getTimeControllString(var0, var1.getTimeSlot(), false);
         String var6 = ResourceUtils.getString(2131820780);
         Context var5 = var0.requireContext();
         Intrinsics.checkNotNullExpressionValue(var5, "requireContext()");
         (new DeskTopCommonDialog(var5, (String)null, 2131821415, var9, 0, true, false, false, (String)null, (String)null, var6, false, false, 2131165787, 0, (String)null, (String)null, 121810, (DefaultConstructorMarker)null)).show();
      } else if (!var1.getShow()) {
         SpannableStringBuilder var7 = getTimeControllString(var0, var1.getTimeSlot(), true);
         String var10 = ResourceUtils.getString(2131820780);
         Context var4 = var0.requireContext();
         Intrinsics.checkNotNullExpressionValue(var4, "requireContext()");
         DeskTopCommonDialog var8 = new DeskTopCommonDialog(var4, (String)null, 2131821415, var7, 0, true, false, false, (String)null, (String)null, var10, false, false, 2131165787, 0, (String)null, (String)null, 121810, (DefaultConstructorMarker)null);
         var8.setClickEvent((Function0)(new Function0<Unit>(var0) {
            final T $this_checkInControll;

            {
               this.$this_checkInControll = var1;
            }

            public final void invoke() {
               this.$this_checkInControll.checkChinese();
            }
         }));
         var8.show();
      } else {
         open(var0, var1);
      }

   }

   public static final <T extends CommonCheckAppFragment<?>> SpannableStringBuilder getTimeControllString(T var0, List<ControllItem> var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "lists");
      StringBuilder var5 = new StringBuilder();
      List var4 = (List)(new ArrayList());
      Iterator var10 = ((Iterable)var1).iterator();

      while(var10.hasNext()) {
         ControllItem var6 = (ControllItem)var10.next();
         StringBuilder var7 = new StringBuilder();
         var7.append(var6.getStartTime());
         var7.append("-");
         var7.append(var6.getEndTime());
         String var17 = var7.toString();
         Intrinsics.checkNotNullExpressionValue(var17, "stringBuilder1.toString()");
         var4.add(var17);
         var5.append(var17);
         var5.append("，");
      }

      StringCompanionObject var12 = StringCompanionObject.INSTANCE;
      Context var8 = var0.requireContext();
      int var3;
      if (var2) {
         var3 = 2131820762;
      } else {
         var3 = 2131820686;
      }

      String var9 = var8.getString(var3);
      Intrinsics.checkNotNullExpressionValue(var9, "requireContext().getStri…e R.string.controll_tips)");
      String var13 = var5.toString();
      Intrinsics.checkNotNullExpressionValue(var13, "stringBuilder.toString()");
      var13 = var13.substring(0, var5.toString().length() - 1);
      Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String…ing(startIndex, endIndex)");
      var9 = String.format(var9, Arrays.copyOf(new Object[]{var13}, 1));
      Intrinsics.checkNotNullExpressionValue(var9, "format(format, *args)");
      CharSequence var14 = (CharSequence)var9;
      SpannableStringBuilder var11 = new SpannableStringBuilder(var14);
      Iterator var16 = ((Iterable)var4).iterator();

      while(var16.hasNext()) {
         String var15 = (String)var16.next();
         var3 = StringsKt.indexOf$default(var14, var15, 0, false, 6, (Object)null);
         if (var3 != -1) {
            var11.setSpan(new ForegroundColorSpan(Color.parseColor("#44B6FF")), var3, var15.length() + var3, 17);
         }
      }

      return var11;
   }

   private static final <T extends CommonCheckAppFragment<?>> void open(T var0, CheckControllModel var1) {
      var0.openNewChinese();
      if (var0.getScheduler() == null) {
         var0.setScheduler(Observable.interval(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new CheckAppKt$$ExternalSyntheticLambda0((Function1)(new Function1<Long, Unit>(var1, var0) {
            final CheckControllModel $checkControllModel;
            final T $this_run;

            {
               this.$checkControllModel = var1;
               this.$this_run = var2;
            }

            public final void invoke(Long var1) {
               boolean var2 = this.$checkControllModel.checkKillApp(System.currentTimeMillis());
               StringBuilder var3 = new StringBuilder();
               var3.append("checkKillApp:");
               var3.append(var2);
               L.d(var3.toString());
               if (this.$this_run.getOpenChinese() && this.$checkControllModel.checkComingSoon(System.currentTimeMillis())) {
                  this.$this_run.requireActivity().sendBroadcast(new Intent("com.tope365.readapp.COMING_SOON_BRODCAST_NEWCHINESE"));
               }

               if (var2) {
                  this.$this_run.requireActivity().sendBroadcast(new Intent("com.tope365.readapp.KILL_APP_BRODCAST_NEWCHINESE"));
                  this.$this_run.deposeTime();
               }

            }
         }))));
         Unit var2 = Unit.INSTANCE;
      }

   }

   private static final void open$lambda$3$lambda$2(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public static final <T extends CommonCheckAppFragment<?>> void openChinese(T var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setOpenChinese(true);
      CheckControllModel var3 = var0.getMCheckControllModel();
      boolean var2;
      if (var3 != null) {
         var2 = var3.checkComingSoon(System.currentTimeMillis());
      } else {
         var2 = false;
      }

      if (var2) {
         FragmentActivity var5 = var0.getActivity();
         if (var5 != null) {
            String var4;
            if (var1 == 2) {
               var4 = "com.tope365.readapp.COMING_SOON_BRODCAST";
            } else {
               var4 = "com.tope365.readapp.COMING_SOON_BRODCAST_NEWCHINESE";
            }

            var5.sendBroadcast(new Intent(var4));
         }
      }

   }
}
