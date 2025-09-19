package com.tpln.view.adapter.adapterHelper;

import com.tpln.view.adapter.adapterHelper.entity.SectionEntity;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B-\b\u0016\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0002\u0010\u000bB#\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0002\u0010\fJ\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u0011J+\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00028\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u0014¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0014J\u001d\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00028\u00012\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\u001bJ+\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00028\u00012\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u0016¢\u0006\u0002\u0010\u001cJ\u0012\u0010\u001d\u001a\u00020\u000e2\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0004R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseSectionQuickAdapter;", "T", "Lcom/tpln/view/adapter/adapterHelper/entity/SectionEntity;", "VH", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "Lcom/tpln/view/adapter/adapterHelper/BaseMultiItemQuickAdapter;", "sectionHeadResId", "", "layoutResId", "data", "", "(IILjava/util/List;)V", "(ILjava/util/List;)V", "convertHeader", "", "helper", "item", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Lcom/tpln/view/adapter/adapterHelper/entity/SectionEntity;)V", "payloads", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Lcom/tpln/view/adapter/adapterHelper/entity/SectionEntity;Ljava/util/List;)V", "isFixedViewType", "", "type", "onBindViewHolder", "holder", "position", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;I)V", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;ILjava/util/List;)V", "setNormalLayout", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseSectionQuickAdapter<T extends SectionEntity, VH extends BaseViewHolder> extends BaseMultiItemQuickAdapter<T, VH> {
   private final int sectionHeadResId;

   public BaseSectionQuickAdapter(int var1) {
      this(var1, (List)null, 2, (DefaultConstructorMarker)null);
   }

   public BaseSectionQuickAdapter(int var1, int var2, List<T> var3) {
      this(var1, var3);
      this.setNormalLayout(var2);
   }

   // $FF: synthetic method
   public BaseSectionQuickAdapter(int var1, int var2, List var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   public BaseSectionQuickAdapter(int var1, List<T> var2) {
      super(var2);
      this.sectionHeadResId = var1;
      this.addItemType(-99, var1);
   }

   // $FF: synthetic method
   public BaseSectionQuickAdapter(int var1, List var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   protected abstract void convertHeader(VH var1, T var2);

   protected void convertHeader(VH var1, T var2, List<Object> var3) {
      Intrinsics.checkNotNullParameter(var1, "helper");
      Intrinsics.checkNotNullParameter(var2, "item");
      Intrinsics.checkNotNullParameter(var3, "payloads");
   }

   protected boolean isFixedViewType(int var1) {
      boolean var2;
      if (!super.isFixedViewType(var1) && var1 != -99) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void onBindViewHolder(VH var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      if (var1.getItemViewType() == -99) {
         this.convertHeader(var1, (SectionEntity)this.getItem(var2 - this.getHeaderLayoutCount()));
      } else {
         super.onBindViewHolder(var1, var2);
      }

   }

   public void onBindViewHolder(VH var1, int var2, List<Object> var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var3, "payloads");
      if (var3.isEmpty()) {
         this.onBindViewHolder(var1, var2);
      } else {
         if (var1.getItemViewType() == -99) {
            this.convertHeader(var1, (SectionEntity)this.getItem(var2 - this.getHeaderLayoutCount()), var3);
         } else {
            super.onBindViewHolder(var1, var2, var3);
         }

      }
   }

   protected final void setNormalLayout(int var1) {
      this.addItemType(-100, var1);
   }
}
