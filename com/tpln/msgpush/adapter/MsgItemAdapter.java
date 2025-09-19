package com.tpln.msgpush.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.tpln.core.exts.ViewKt;
import com.tpln.msgpush.R;
import com.tpln.msgpush.entity.GameInfo;
import com.tpln.msgpush.entity.MsgPushItemEntity;
import com.tpln.msgpush.entity.UserInfo;
import com.tpln.msgpush.utils.DisturbManager;
import com.tpln.msgpush.utils.MsgPushUtils;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001d\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0014J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0014J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/tpln/msgpush/adapter/MsgItemAdapter;", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "Lcom/tpln/msgpush/entity/MsgPushItemEntity;", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "data", "", "itemBtnClickListener", "Lcom/tpln/msgpush/adapter/MsgItemAdapter$OnItemBtnClickListener;", "(Ljava/util/List;Lcom/tpln/msgpush/adapter/MsgItemAdapter$OnItemBtnClickListener;)V", "convert", "", "holder", "item", "position", "", "payloads", "", "", "deleteItem", "OnItemBtnClickListener", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MsgItemAdapter extends BaseQuickAdapter<MsgPushItemEntity, BaseViewHolder> {
   private final OnItemBtnClickListener itemBtnClickListener;

   public MsgItemAdapter(List<MsgPushItemEntity> var1, OnItemBtnClickListener var2) {
      Intrinsics.checkNotNullParameter(var2, "itemBtnClickListener");
      super(R.layout.item_msg_push_content, var1);
      this.itemBtnClickListener = var2;
   }

   protected void convert(BaseViewHolder var1, MsgPushItemEntity var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "item");
      ImageView var11 = (ImageView)var1.getView(R.id.iv_avatar);
      ImageView var6 = (ImageView)var1.getView(R.id.iv_expand);
      TextView var9 = (TextView)var1.getView(R.id.tv_name);
      TextView var8 = (TextView)var1.getView(R.id.tv_msg_content);
      TextView var5 = (TextView)var1.getView(R.id.tv_create_time);
      TextView var12 = (TextView)var1.getView(R.id.tv_challenge_time);
      TextView var7 = (TextView)var1.getView(R.id.tv_msg_disturb);
      TextView var10 = (TextView)var1.getView(R.id.tv_msg_delete);
      if (var2.getMsgType() == 1) {
         ((View)var12).setVisibility(0);
         GameInfo var14 = var2.getGameInfo();
         if (var14 != null) {
            Integer var15 = var14.getPromiseTime();
            if (var15 != null) {
               int var4 = ((Number)var15).intValue();
               var12.setText((CharSequence)MsgPushUtils.INSTANCE.formatPromiseTime(var2.getCreateTime(), var4));
            }
         }
      } else {
         ((View)var12).setVisibility(4);
      }

      UserInfo var16;
      String var17;
      Unit var18;
      label43: {
         var2.getCreateTime();
         var5.setText((CharSequence)MsgPushUtils.INSTANCE.formatTimeMills(var2.getCreateTime()));
         var16 = var2.getUserInfo();
         var5 = null;
         if (var16 != null) {
            var17 = var16.getSourceUserId();
            if (var17 != null) {
               if (DisturbManager.INSTANCE.isDisturbUser(var17)) {
                  var7.setText((CharSequence)this.getContext().getString(R.string.msg_push_disturb));
               } else {
                  var7.setText((CharSequence)this.getContext().getString(R.string.msg_push_not_disturb));
               }

               var18 = Unit.INSTANCE;
               break label43;
            }
         }

         var18 = null;
      }

      if (var18 == null) {
         MsgItemAdapter var19 = (MsgItemAdapter)this;
         var7.setText((CharSequence)this.getContext().getString(R.string.msg_push_not_disturb));
      }

      Ref.BooleanRef var21 = new Ref.BooleanRef();
      if (var21.element) {
         var6.setImageResource(R.drawable.notice_sprite_expandsmall2);
         var8.setMaxLines(10);
         ((View)var7).setVisibility(0);
         ((View)var10).setVisibility(0);
      } else {
         var6.setImageResource(R.drawable.notice_sprite_expandsmall);
         var8.setMaxLines(1);
         ((View)var7).setVisibility(8);
         ((View)var10).setVisibility(8);
      }

      RequestManager var13 = Glide.with((View)var11);
      var16 = var2.getUserInfo();
      if (var16 != null) {
         var17 = var16.getSourceUserAvatar();
      } else {
         var17 = null;
      }

      var13.load(var17).into(var11);
      UserInfo var20 = var2.getUserInfo();
      var17 = var5;
      if (var20 != null) {
         var17 = var20.getSourceUserName();
      }

      var9.setText((CharSequence)var17);
      var8.setText((CharSequence)var2.getMsgContent());
      ViewKt.clickDelay$default((View)var7, (Function1)((Function1)(new Function1<TextView, Unit>(this, var2, var3) {
         final MsgPushItemEntity $item;
         final int $position;
         final MsgItemAdapter this$0;

         {
            this.this$0 = var1;
            this.$item = var2;
            this.$position = var3;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.itemBtnClickListener.onItemDisturbClick(this.$item, this.$position);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var10, (Function1)((Function1)(new Function1<TextView, Unit>(this, var3) {
         final int $position;
         final MsgItemAdapter this$0;

         {
            this.this$0 = var1;
            this.$position = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.deleteItem(this.$position);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var6, (Function1)((Function1)(new Function1<ImageView, Unit>(var21, var6, var8, var7, var10) {
         final Ref.BooleanRef $isExpand;
         final ImageView $ivExpand;
         final TextView $tvMsgContent;
         final TextView $tvMsgDelete;
         final TextView $tvMsgDisturb;

         {
            this.$isExpand = var1;
            this.$ivExpand = var2;
            this.$tvMsgContent = var3;
            this.$tvMsgDisturb = var4;
            this.$tvMsgDelete = var5;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Ref.BooleanRef var2 = this.$isExpand;
            var2.element ^= true;
            if (this.$isExpand.element) {
               this.$ivExpand.setImageResource(R.drawable.notice_sprite_expandsmall2);
               this.$tvMsgContent.setMaxLines(10);
               ((View)this.$tvMsgDisturb).setVisibility(0);
               ((View)this.$tvMsgDelete).setVisibility(0);
            } else {
               this.$ivExpand.setImageResource(R.drawable.notice_sprite_expandsmall);
               this.$tvMsgContent.setMaxLines(1);
               ((View)this.$tvMsgDisturb).setVisibility(8);
               ((View)this.$tvMsgDelete).setVisibility(8);
            }

         }
      })), 0, 0, false, 14, (Object)null);
   }

   protected void convert(BaseViewHolder var1, MsgPushItemEntity var2, List<? extends Object> var3) {
      Unit var6;
      TextView var8;
      label21: {
         Intrinsics.checkNotNullParameter(var1, "holder");
         Intrinsics.checkNotNullParameter(var2, "item");
         Intrinsics.checkNotNullParameter(var3, "payloads");
         super.convert(var1, var2, var3);
         var8 = (TextView)var1.getView(R.id.tv_msg_disturb);
         UserInfo var4 = var2.getUserInfo();
         if (var4 != null) {
            String var5 = var4.getSourceUserId();
            if (var5 != null) {
               if (DisturbManager.INSTANCE.isDisturbUser(var5)) {
                  var8.setText((CharSequence)this.getContext().getString(R.string.msg_push_disturb));
               } else {
                  var8.setText((CharSequence)this.getContext().getString(R.string.msg_push_not_disturb));
               }

               var6 = Unit.INSTANCE;
               break label21;
            }
         }

         var6 = null;
      }

      if (var6 == null) {
         MsgItemAdapter var7 = (MsgItemAdapter)this;
         var8.setText((CharSequence)this.getContext().getString(R.string.msg_push_not_disturb));
      }

   }

   public final void deleteItem(int var1) {
      MsgPushItemEntity var2 = (MsgPushItemEntity)this.getItem(var1);
      this.remove(var2);
      this.itemBtnClickListener.onItemDeleteClick(var2, var1);
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"},
      d2 = {"Lcom/tpln/msgpush/adapter/MsgItemAdapter$OnItemBtnClickListener;", "", "onItemDeleteClick", "", "entity", "Lcom/tpln/msgpush/entity/MsgPushItemEntity;", "position", "", "onItemDisturbClick", "msgpush_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnItemBtnClickListener {
      void onItemDeleteClick(MsgPushItemEntity var1, int var2);

      void onItemDisturbClick(MsgPushItemEntity var1, int var2);
   }
}
