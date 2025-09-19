package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.deskclock.provider.Ringtone;
import com.tpln.clauncher.bean.RingtoneDeleGate;
import com.tpln.clauncher.databinding.DialogAlarmMusicBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.crossprocess.ClockProvider;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B8\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0002\u0010\u000eJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016J\b\u0010\u001f\u001a\u00020\rH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R,\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "},
   d2 = {"Lcom/tpln/clauncher/dialog/AlarmMusicDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogAlarmMusicBinding;", "activity", "Landroidx/fragment/app/FragmentActivity;", "provider", "Lcom/tpln/crossprocess/ClockProvider;", "block", "Lkotlin/Function1;", "Lcom/tpln/clauncher/bean/RingtoneDeleGate;", "Lkotlin/ParameterName;", "name", "bean", "", "(Landroidx/fragment/app/FragmentActivity;Lcom/tpln/crossprocess/ClockProvider;Lkotlin/jvm/functions/Function1;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getBlock", "()Lkotlin/jvm/functions/Function1;", "musicAdapter", "com/tpln/clauncher/dialog/AlarmMusicDialog$musicAdapter$2$1", "getMusicAdapter", "()Lcom/tpln/clauncher/dialog/AlarmMusicDialog$musicAdapter$2$1;", "musicAdapter$delegate", "Lkotlin/Lazy;", "getProvider", "()Lcom/tpln/crossprocess/ClockProvider;", "getLayoutId", "", "initView", "binding", "initWidthHeight", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AlarmMusicDialog extends BaseDialog<DialogAlarmMusicBinding> {
   private final FragmentActivity activity;
   private final Function1<RingtoneDeleGate, Unit> block;
   private final Lazy musicAdapter$delegate;
   private final ClockProvider provider;

   public AlarmMusicDialog(FragmentActivity var1, ClockProvider var2, Function1<? super RingtoneDeleGate, Unit> var3) {
      // $FF: Couldn't be decompiled
   }

   private final <undefinedtype> getMusicAdapter() {
      return (<undefinedtype>)this.musicAdapter$delegate.getValue();
   }

   public final FragmentActivity getActivity() {
      return this.activity;
   }

   public final Function1<RingtoneDeleGate, Unit> getBlock() {
      return this.block;
   }

   public int getLayoutId() {
      return 2131492954;
   }

   public final ClockProvider getProvider() {
      return this.provider;
   }

   public void initView(DialogAlarmMusicBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      var1.lTitle.tvTitle.setText((CharSequence)this.activity.getString(2131820950));
      TextView var2 = var1.lTitle.tvCancel;
      Intrinsics.checkNotNullExpressionValue(var2, "lTitle.tvCancel");
      ((View)var2).getVisibility();
      ViewKt.clickDelay$default((View)var1.lTitle.tvOk, (Function1)(new Function1<TextView, Unit>(this) {
         final AlarmMusicDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            this.this$0.getProvider().stopPlayingRingtone();
            Iterator var2 = ((Iterable)this.this$0.getMusicAdapter().getMAllList()).iterator();

            Object var3;
            do {
               if (!var2.hasNext()) {
                  var3 = null;
                  break;
               }

               var3 = var2.next();
            } while(!((RingtoneDeleGate)var3).isSelected());

            RingtoneDeleGate var4 = (RingtoneDeleGate)var3;
            if (var4 != null) {
               this.this$0.getBlock().invoke(var4);
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.lTitle.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final AlarmMusicDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getProvider().stopPlayingRingtone();
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      RecyclerView var3 = var1.rvMusic;
      <undefinedtype> var6 = this.getMusicAdapter();
      Iterable var4 = (Iterable)this.provider.getRingtone();
      Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
      Iterator var8 = var4.iterator();

      while(var8.hasNext()) {
         Ringtone var5 = (Ringtone)var8.next();
         var7.add(new RingtoneDeleGate(var5.getId(), var5.getTitle(), var5.getUri(), false));
      }

      var6.setData((List)var7);
      var3.setAdapter((RecyclerView.Adapter)var6);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 0.356F);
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
}
