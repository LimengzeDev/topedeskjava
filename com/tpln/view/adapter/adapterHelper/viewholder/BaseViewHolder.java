package com.tpln.view.adapter.adapterHelper.viewholder;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\b\b\u0000\u0010\b*\u00020\tH\u0017¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00032\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010\u000fJ#\u0010\u0010\u001a\u0004\u0018\u0001H\f\"\b\b\u0000\u0010\f*\u00020\u00032\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0012\u001a\u00020\u000eH\u0016J\u001c\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0014\u001a\u00020\u000eH\u0016J\u001a\u0010\u0015\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\u001c\u0010\u001a\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001c\u0010\u001d\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001c\u0010 \u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010!\u001a\u00020\u000eH\u0016J\u001c\u0010\"\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u001e\u0010\"\u001a\u0004\u0018\u00010\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010%\u001a\u00020\u000eH\u0016J\u001c\u0010&\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0012\u001a\u00020\u000eH\u0016J\u001c\u0010'\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010(\u001a\u00020\u000eH\u0016J\u001a\u0010)\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0017H\u0016J\u001d\u0010+\u001a\u0004\u0018\u0001H\f\"\b\b\u0000\u0010\f*\u00020\u0003*\u00020\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "views", "Landroid/util/SparseArray;", "getBinding", "B", "Landroidx/databinding/ViewDataBinding;", "()Landroidx/databinding/ViewDataBinding;", "getView", "T", "viewId", "", "(I)Landroid/view/View;", "getViewOrNull", "setBackgroundColor", "color", "setBackgroundResource", "backgroundRes", "setEnabled", "isEnabled", "", "setGone", "isGone", "setImageBitmap", "bitmap", "Landroid/graphics/Bitmap;", "setImageDrawable", "drawable", "Landroid/graphics/drawable/Drawable;", "setImageResource", "imageResId", "setText", "value", "", "strId", "setTextColor", "setTextColorRes", "colorRes", "setVisible", "isVisible", "findView", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class BaseViewHolder extends RecyclerView.ViewHolder {
   private final SparseArray<View> views;

   public BaseViewHolder(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      super(var1);
      this.views = new SparseArray();
   }

   public <T extends View> T findView(int var1) {
      return this.itemView.findViewById(var1);
   }

   @Deprecated(
      message = "Please use BaseDataBindingHolder class",
      replaceWith = @ReplaceWith(
   expression = "DataBindingUtil.getBinding(itemView)",
   imports = {"androidx.databinding.DataBindingUtil"}
)
   )
   public <B extends ViewDataBinding> B getBinding() {
      return DataBindingUtil.getBinding(this.itemView);
   }

   public <T extends View> T getView(int var1) {
      View var2 = this.getViewOrNull(var1);
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("No view found with id ");
         var3.append(var1);
         throw new IllegalStateException(var3.toString().toString());
      }
   }

   public <T extends View> T getViewOrNull(int var1) {
      View var3 = (View)this.views.get(var1);
      View var2;
      if (var3 == null) {
         var2 = this.itemView.findViewById(var1);
         if (var2 != null) {
            this.views.put(var1, var2);
            return var2;
         }
      }

      var2 = var3;
      if (var3 == null) {
         var2 = null;
      }

      return var2;
   }

   public BaseViewHolder setBackgroundColor(int var1, int var2) {
      this.getView(var1).setBackgroundColor(var2);
      return this;
   }

   public BaseViewHolder setBackgroundResource(int var1, int var2) {
      this.getView(var1).setBackgroundResource(var2);
      return this;
   }

   public BaseViewHolder setEnabled(int var1, boolean var2) {
      this.getView(var1).setEnabled(var2);
      return this;
   }

   public BaseViewHolder setGone(int var1, boolean var2) {
      View var3 = this.getView(var1);
      byte var4;
      if (var2) {
         var4 = 8;
      } else {
         var4 = 0;
      }

      var3.setVisibility(var4);
      return this;
   }

   public BaseViewHolder setImageBitmap(int var1, Bitmap var2) {
      ((ImageView)this.getView(var1)).setImageBitmap(var2);
      return this;
   }

   public BaseViewHolder setImageDrawable(int var1, Drawable var2) {
      ((ImageView)this.getView(var1)).setImageDrawable(var2);
      return this;
   }

   public BaseViewHolder setImageResource(int var1, int var2) {
      ((ImageView)this.getView(var1)).setImageResource(var2);
      return this;
   }

   public BaseViewHolder setText(int var1, int var2) {
      ((TextView)this.getView(var1)).setText(var2);
      return this;
   }

   public BaseViewHolder setText(int var1, CharSequence var2) {
      ((TextView)this.getView(var1)).setText(var2);
      return this;
   }

   public BaseViewHolder setTextColor(int var1, int var2) {
      ((TextView)this.getView(var1)).setTextColor(var2);
      return this;
   }

   public BaseViewHolder setTextColorRes(int var1, int var2) {
      ((TextView)this.getView(var1)).setTextColor(this.itemView.getResources().getColor(var2));
      return this;
   }

   public BaseViewHolder setVisible(int var1, boolean var2) {
      View var3 = this.getView(var1);
      byte var4;
      if (var2) {
         var4 = 0;
      } else {
         var4 = 4;
      }

      var3.setVisibility(var4);
      return this;
   }
}
