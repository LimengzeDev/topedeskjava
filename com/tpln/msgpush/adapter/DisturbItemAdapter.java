package com.tpln.msgpush.adapter;

import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.storage.TPSKV;
import com.tpln.msgpush.R;
import com.tpln.msgpush.entity.DisturbTimeEntity;
import com.tpln.msgpush.exts.TpskvExtKt;
import com.tpln.msgpush.utils.DisturbManager;
import com.tpln.msgpush.utils.MsgPushUtils;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0014¨\u0006\r"},
   d2 = {"Lcom/tpln/msgpush/adapter/DisturbItemAdapter;", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "Lcom/tpln/msgpush/entity/DisturbTimeEntity;", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "convert", "", "holder", "item", "position", "", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DisturbItemAdapter extends BaseQuickAdapter<DisturbTimeEntity, BaseViewHolder> {
   // $FF: synthetic method
   public static void $r8$lambda$GhqB6RgqCXWiVJs49VpKNyer54o(DisturbTimeEntity var0, CompoundButton var1, boolean var2) {
      convert$lambda-2(var0, var1, var2);
   }

   public DisturbItemAdapter(List<DisturbTimeEntity> var1) {
      super(R.layout.item_disturb_time_content, var1);
   }

   private static final void convert$lambda_2/* $FF was: convert$lambda-2*/(DisturbTimeEntity var0, CompoundButton var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "$item");
      var0.setEnabled(var2);
      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, (Continuation)null) {
         final DisturbTimeEntity $item;
         int label;

         {
            this.$item = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$item, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DisturbManager var6 = DisturbManager.INSTANCE;
               DisturbTimeEntity var5 = this.$item;
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (var6.updateDisturbTime(var5, var4) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void convert(BaseViewHolder var1, DisturbTimeEntity var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "item");
      TextView var5 = (TextView)var1.getView(R.id.tv_repeat_title);
      TextView var4 = (TextView)var1.getView(R.id.tv_repeat_time);
      Switch var8 = (Switch)var1.getView(R.id.sw_enable);
      Iterable var7 = (Iterable)StringsKt.split$default((CharSequence)var2.getRepeatDays(), new String[]{","}, false, 0, 6, (Object)null);
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
      Iterator var12 = var7.iterator();

      while(var12.hasNext()) {
         var6.add(Integer.parseInt(StringsKt.trim((CharSequence)((String)var12.next())).toString()));
      }

      boolean var9;
      label46: {
         Set var11 = CollectionsKt.toSet((Iterable)((List)var6));
         var9 = false;
         var7 = (Iterable)SetsKt.setOf(new Integer[]{1, 2, 3, 4, 5, 6, 7});
         if (!(var7 instanceof Collection) || !((Collection)var7).isEmpty()) {
            var12 = var7.iterator();

            while(var12.hasNext()) {
               if (!var11.contains(((Number)var12.next()).intValue())) {
                  break label46;
               }
            }
         }

         var9 = true;
      }

      if (var9) {
         var5.setText((CharSequence)this.getContext().getString(R.string.msg_push_every_day));
      } else {
         var5.setText((CharSequence)var2.getRepeatDaysStr());
      }

      var8.setChecked(var2.isEnabled());
      StringBuilder var10;
      if (var2.getEndTime() < var2.getStartTime()) {
         var10 = new StringBuilder();
         var10.append(MsgPushUtils.INSTANCE.formatTimeMinute(var2.getStartTime()));
         var10.append(" — 次日");
         var10.append(MsgPushUtils.INSTANCE.formatTimeMinute(var2.getEndTime()));
         var4.setText((CharSequence)var10.toString());
      } else {
         var10 = new StringBuilder();
         var10.append(MsgPushUtils.INSTANCE.formatTimeMinute(var2.getStartTime()));
         var10.append(" — ");
         var10.append(MsgPushUtils.INSTANCE.formatTimeMinute(var2.getEndTime()));
         var4.setText((CharSequence)var10.toString());
      }

      var8.setEnabled(TpskvExtKt.getDisturbAll(TPSKV.INSTANCE) ^ true);
      var8.setOnCheckedChangeListener(new DisturbItemAdapter$$ExternalSyntheticLambda0(var2));
   }
}
