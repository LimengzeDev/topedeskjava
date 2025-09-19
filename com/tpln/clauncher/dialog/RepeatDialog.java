package com.tpln.clauncher.dialog;

import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.noober.background.drawable.DrawableCreator;
import com.tpln.clauncher.bean.ChosenDay;
import com.tpln.clauncher.databinding.DialogSelectRepeatBinding;
import com.tpln.clauncher.utils.RepeatMode;
import com.tpln.core.exts.ContextKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012<\u0010\u0007\u001a8\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0002\u0010\u0011J \u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0002J\u0016\u0010)\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020&H\u0002J\b\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u0002H\u0016J\b\u00101\u001a\u00020\u0010H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013RG\u0010\u0007\u001a8\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"},
   d2 = {"Lcom/tpln/clauncher/dialog/RepeatDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogSelectRepeatBinding;", "activity", "Landroidx/fragment/app/FragmentActivity;", "repeatMode", "Lcom/tpln/clauncher/utils/RepeatMode;", "block", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "str", "", "Lcom/tpln/clauncher/bean/ChosenDay;", "list", "", "(Landroidx/fragment/app/FragmentActivity;Lcom/tpln/clauncher/utils/RepeatMode;Lkotlin/jvm/functions/Function2;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getBlock", "()Lkotlin/jvm/functions/Function2;", "dayAdapter", "com/tpln/clauncher/dialog/RepeatDialog$dayAdapter$2$1", "getDayAdapter", "()Lcom/tpln/clauncher/dialog/RepeatDialog$dayAdapter$2$1;", "dayAdapter$delegate", "Lkotlin/Lazy;", "days", "", "[Ljava/lang/String;", "getRepeatMode", "()Lcom/tpln/clauncher/utils/RepeatMode;", "setRepeatMode", "(Lcom/tpln/clauncher/utils/RepeatMode;)V", "weekDays", "changeBg", "first", "", "second", "third", "changeThreeTextBg", "getBgDrawable", "Landroid/graphics/drawable/Drawable;", "isSelected", "getLayoutId", "", "initView", "binding", "initWidthHeight", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class RepeatDialog extends BaseDialog<DialogSelectRepeatBinding> {
   private final FragmentActivity activity;
   private final Function2<String, List<ChosenDay>, Unit> block;
   private final Lazy dayAdapter$delegate;
   private final String[] days;
   private RepeatMode repeatMode;
   private final List<String> weekDays;

   public RepeatDialog(FragmentActivity var1, RepeatMode var2, Function2<? super String, ? super List<ChosenDay>, Unit> var3) {
      // $FF: Couldn't be decompiled
   }

   private final void changeBg(boolean var1, boolean var2, boolean var3) {
      DialogSelectRepeatBinding var4 = (DialogSelectRepeatBinding)this.getBinding();
      var4.tvNoRepeat.setBackground(this.getBgDrawable(var1));
      var4.tvRepeatEachDay.setBackground(this.getBgDrawable(var2));
      var4.tvRepeatWeekend.setBackground(this.getBgDrawable(var3));
   }

   private final void changeThreeTextBg(List<ChosenDay> var1) {
      boolean var2;
      boolean var3;
      Iterable var4;
      Iterator var5;
      label110: {
         var4 = (Iterable)var1;
         var3 = var4 instanceof Collection;
         if (!var3 || !((Collection)var4).isEmpty()) {
            var5 = var4.iterator();

            while(var5.hasNext()) {
               if (!((ChosenDay)var5.next()).isSelected()) {
                  var2 = false;
                  break label110;
               }
            }
         }

         var2 = true;
      }

      if (var2) {
         this.changeBg(false, true, false);
         this.repeatMode = RepeatMode.REPEAT_EACH_DAY;
      } else {
         label111: {
            if (!var3 || !((Collection)var4).isEmpty()) {
               var5 = var4.iterator();

               while(var5.hasNext()) {
                  if (!(((ChosenDay)var5.next()).isSelected() ^ true)) {
                     var2 = false;
                     break label111;
                  }
               }
            }

            var2 = true;
         }

         if (var2) {
            this.changeBg(true, false, false);
            this.repeatMode = RepeatMode.NO_REPEAT;
         } else {
            label112: {
               var4 = (Iterable)CollectionsKt.drop(var4, 5);
               if (!(var4 instanceof Collection) || !((Collection)var4).isEmpty()) {
                  Iterator var8 = var4.iterator();

                  while(var8.hasNext()) {
                     if (!((ChosenDay)var8.next()).isSelected()) {
                        var2 = false;
                        break label112;
                     }
                  }
               }

               var2 = true;
            }

            if (var2) {
               label113: {
                  Iterable var6 = (Iterable)CollectionsKt.dropLast(var1, 2);
                  if (!(var6 instanceof Collection) || !((Collection)var6).isEmpty()) {
                     Iterator var7 = var6.iterator();

                     while(var7.hasNext()) {
                        if (!(((ChosenDay)var7.next()).isSelected() ^ true)) {
                           var2 = false;
                           break label113;
                        }
                     }
                  }

                  var2 = true;
               }

               if (var2) {
                  this.changeBg(false, false, true);
                  this.repeatMode = RepeatMode.REPEAT_WEEKEND;
                  return;
               }
            }

            this.changeBg(false, false, false);
            this.repeatMode = RepeatMode.SPECIFIED;
         }
      }
   }

   private final Drawable getBgDrawable(boolean var1) {
      Drawable var2;
      if (var1) {
         var2 = (new DrawableCreator.Builder()).setCornersRadius((float)ScreenUtils.dp2px(8.0F)).setSolidColor(Color.parseColor("#FFFFBD1A")).build();
         Intrinsics.checkNotNullExpressionValue(var2, "Builder()\n              …lor(\"#FFFFBD1A\")).build()");
         return var2;
      } else {
         var2 = (new DrawableCreator.Builder()).setCornersRadius((float)ScreenUtils.dp2px(8.0F)).setSolidColor(Color.parseColor("#FFD0CFE9")).build();
         Intrinsics.checkNotNullExpressionValue(var2, "Builder()\n              …lor(\"#FFD0CFE9\")).build()");
         return var2;
      }
   }

   private final <undefinedtype> getDayAdapter() {
      return (<undefinedtype>)this.dayAdapter$delegate.getValue();
   }

   public final FragmentActivity getActivity() {
      return this.activity;
   }

   public final Function2<String, List<ChosenDay>, Unit> getBlock() {
      return this.block;
   }

   public int getLayoutId() {
      return 2131493002;
   }

   public final RepeatMode getRepeatMode() {
      return this.repeatMode;
   }

   public void initView(DialogSelectRepeatBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      var1.lTitle.tvTitle.setText((CharSequence)this.activity.getString(2131820957));
      ViewKt.clickDelay$default((View)var1.lTitle.tvOk, (Function1)(new Function1<TextView, Unit>(this) {
         final RepeatDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            Function2 var3 = this.this$0.getBlock();
            String var7;
            if (this.this$0.getRepeatMode().ordinal() == 0) {
               label25: {
                  Application var6 = AppManagerKt.getApplication();
                  if (var6 != null) {
                     String var2 = var6.getString(2131820946);
                     var7 = var2;
                     if (var2 != null) {
                        break label25;
                     }
                  }

                  var7 = "重复";
               }

               Iterable var4 = (Iterable)this.this$0.getDayAdapter().getMAllList();
               Collection var8 = (Collection)(new ArrayList());
               Iterator var9 = var4.iterator();

               while(var9.hasNext()) {
                  Object var5 = var9.next();
                  if (((ChosenDay)var5).isSelected()) {
                     var8.add(var5);
                  }
               }

               var7 = CollectionsKt.joinToString$default((Iterable)((List)var8), (CharSequence)"、", (CharSequence)null, (CharSequence)var7, 0, (CharSequence)null, (Function1)null.INSTANCE, 26, (Object)null);
            } else {
               var7 = this.this$0.getRepeatMode().getLocalizedStr();
            }

            var3.invoke(var7, this.this$0.getDayAdapter().getMAllList());
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.lTitle.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final RepeatDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      RecyclerView var2 = var1.rvWeek;
      <undefinedtype> var4 = this.getDayAdapter();
      Iterable var5 = (Iterable)this.weekDays;
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
      Iterator var6 = var5.iterator();

      while(var6.hasNext()) {
         var3.add(new ChosenDay((String)var6.next(), false));
      }

      var4.setData((List)var3);
      var2.setAdapter((RecyclerView.Adapter)var4);
      ViewKt.clickDelay$default((View)var1.tvNoRepeat, (Function1)(new Function1<TextView, Unit>(this) {
         final RepeatDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            <undefinedtype> var2 = this.this$0.getDayAdapter();
            Iterable var3 = (Iterable)this.this$0.weekDays;
            Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
            Iterator var5 = var3.iterator();

            while(var5.hasNext()) {
               var4.add(new ChosenDay((String)var5.next(), false));
            }

            var2.setData((List)var4);
            this.this$0.changeBg(true, false, false);
            this.this$0.setRepeatMode(RepeatMode.NO_REPEAT);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvRepeatEachDay, (Function1)(new Function1<TextView, Unit>(this) {
         final RepeatDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            <undefinedtype> var4 = this.this$0.getDayAdapter();
            Iterable var3 = (Iterable)this.this$0.weekDays;
            Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
            Iterator var5 = var3.iterator();

            while(var5.hasNext()) {
               var2.add(new ChosenDay((String)var5.next(), true));
            }

            var4.setData((List)var2);
            this.this$0.changeBg(false, true, false);
            this.this$0.setRepeatMode(RepeatMode.REPEAT_EACH_DAY);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvRepeatWeekend, (Function1)(new Function1<TextView, Unit>(this) {
         final RepeatDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            <undefinedtype> var5 = this.this$0.getDayAdapter();
            Iterable var6 = (Iterable)this.this$0.weekDays;
            Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
            Iterator var9 = var6.iterator();
            int var2 = 0;

            while(true) {
               boolean var4 = var9.hasNext();
               boolean var3 = true;
               if (!var4) {
                  var5.setData((List)var8);
                  this.this$0.changeBg(false, false, true);
                  this.this$0.setRepeatMode(RepeatMode.REPEAT_WEEKEND);
                  return;
               }

               Object var7 = var9.next();
               if (var2 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               String var10 = (String)var7;
               if (var2 <= 4) {
                  var3 = false;
               }

               var8.add(new ChosenDay(var10, var3));
               ++var2;
            }
         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 0.58F);
      Window var2 = this.getWindow();
      WindowManager.LayoutParams var3;
      if (var2 != null) {
         var3 = var2.getAttributes();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var3.gravity = 80;
      }

      var2 = this.getWindow();
      if (var2 != null) {
         var2.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }

   public final void setRepeatMode(RepeatMode var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.repeatMode = var1;
   }
}
