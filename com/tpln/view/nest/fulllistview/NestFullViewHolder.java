package com.tpln.view.nest.fulllistview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.util.Linkify;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J#\u0010\f\u001a\u0004\u0018\u0001H\r\"\n\b\u0000\u0010\r*\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0016\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fJ\u0016\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fJ\u0016\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010!J\u0016\u0010\"\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000fJ\u0016\u0010$\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fJ\u0018\u0010&\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010(J\u0018\u0010)\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010*J\u0018\u0010+\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010,J\u0016\u0010-\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000fJ\u001e\u0010-\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fJ\u0016\u0010/\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u0014J\u001e\u0010/\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u000fJ\u0016\u00101\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u001bJ\u0018\u00103\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u00010\u0001J \u00103\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u00010\u0001J\u0018\u00106\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u000108J\u0016\u00109\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u000fJ\u0016\u0010;\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u000fJ\u001c\u0010=\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010?2\n\u0010@\u001a\u00020A\"\u00020\u000fJ\u0016\u0010B\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"},
   d2 = {"Lcom/tpln/view/nest/fulllistview/NestFullViewHolder;", "", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "convertView", "getConvertView", "()Landroid/view/View;", "mViews", "Landroid/util/SparseArray;", "getView", "T", "viewId", "", "(I)Landroid/view/View;", "linkify", "setAlpha", "value", "", "setBackgroundColor", "color", "setBackgroundRes", "backgroundRes", "setChecked", "checked", "", "setImageBitmap", "bitmap", "Landroid/graphics/Bitmap;", "setImageDrawable", "drawable", "Landroid/graphics/drawable/Drawable;", "setImageResource", "resId", "setMax", "max", "setOnClickListener", "listener", "Landroid/view/View$OnClickListener;", "setOnLongClickListener", "Landroid/view/View$OnLongClickListener;", "setOnTouchListener", "Landroid/view/View$OnTouchListener;", "setProgress", "progress", "setRating", "rating", "setSelected", "flag", "setTag", "tag", "key", "setText", "text", "", "setTextColor", "textColor", "setTextColorRes", "textColorRes", "setTypeface", "typeface", "Landroid/graphics/Typeface;", "viewIds", "", "setVisible", "visible", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NestFullViewHolder {
   private final Context context;
   private final View convertView;
   private final SparseArray<View> mViews;

   public NestFullViewHolder(Context var1, View var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "view");
      super();
      this.context = var1;
      this.mViews = new SparseArray();
      this.convertView = var2;
   }

   private final <T extends View> T getView(int var1) {
      View var3 = (View)this.mViews.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.convertView.findViewById(var1);
         this.mViews.put(var1, var2);
      }

      return var2;
   }

   public final View getConvertView() {
      return this.convertView;
   }

   public final NestFullViewHolder linkify(int var1) {
      View var2 = this.getView(var1);
      Intrinsics.checkNotNull(var2);
      Linkify.addLinks((TextView)var2, 15);
      return this;
   }

   public final NestFullViewHolder setAlpha(int var1, float var2) {
      View var3;
      if (VERSION.SDK_INT >= 11) {
         var3 = this.getView(var1);
         Intrinsics.checkNotNull(var3);
         var3.setAlpha(var2);
      } else {
         AlphaAnimation var4 = new AlphaAnimation(var2, var2);
         var4.setDuration(0L);
         var4.setFillAfter(true);
         var3 = this.getView(var1);
         Intrinsics.checkNotNull(var3);
         var3.startAnimation((Animation)var4);
      }

      return this;
   }

   public final NestFullViewHolder setBackgroundColor(int var1, int var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      var3.setBackgroundColor(var2);
      return this;
   }

   public final NestFullViewHolder setBackgroundRes(int var1, int var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      var3.setBackgroundResource(var2);
      return this;
   }

   public final NestFullViewHolder setChecked(int var1, boolean var2) {
      View var3 = this.getView(var1);
      Objects.requireNonNull(var3, "null cannot be cast to non-null type android.widget.Checkable");
      ((Checkable)var3).setChecked(var2);
      return this;
   }

   public final NestFullViewHolder setImageBitmap(int var1, Bitmap var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((ImageView)var3).setImageBitmap(var2);
      return this;
   }

   public final NestFullViewHolder setImageDrawable(int var1, Drawable var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((ImageView)var3).setImageDrawable(var2);
      return this;
   }

   public final NestFullViewHolder setImageResource(int var1, int var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((ImageView)var3).setImageResource(var2);
      return this;
   }

   public final NestFullViewHolder setMax(int var1, int var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((ProgressBar)var3).setMax(var2);
      return this;
   }

   public final NestFullViewHolder setOnClickListener(int var1, View.OnClickListener var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      var3.setOnClickListener(var2);
      return this;
   }

   public final NestFullViewHolder setOnLongClickListener(int var1, View.OnLongClickListener var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      var3.setOnLongClickListener(var2);
      return this;
   }

   public final NestFullViewHolder setOnTouchListener(int var1, View.OnTouchListener var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      var3.setOnTouchListener(var2);
      return this;
   }

   public final NestFullViewHolder setProgress(int var1, int var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((ProgressBar)var3).setProgress(var2);
      return this;
   }

   public final NestFullViewHolder setProgress(int var1, int var2, int var3) {
      View var4 = this.getView(var1);
      Intrinsics.checkNotNull(var4);
      ProgressBar var5 = (ProgressBar)var4;
      var5.setMax(var3);
      var5.setProgress(var2);
      return this;
   }

   public final NestFullViewHolder setRating(int var1, float var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((RatingBar)var3).setRating(var2);
      return this;
   }

   public final NestFullViewHolder setRating(int var1, float var2, int var3) {
      View var4 = this.getView(var1);
      Intrinsics.checkNotNull(var4);
      RatingBar var5 = (RatingBar)var4;
      var5.setMax(var3);
      var5.setRating(var2);
      return this;
   }

   public final NestFullViewHolder setSelected(int var1, boolean var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      var3.setSelected(var2);
      return this;
   }

   public final NestFullViewHolder setTag(int var1, int var2, Object var3) {
      View var4 = this.getView(var1);
      Intrinsics.checkNotNull(var4);
      var4.setTag(var2, var3);
      return this;
   }

   public final NestFullViewHolder setTag(int var1, Object var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      var3.setTag(var2);
      return this;
   }

   public final NestFullViewHolder setText(int var1, String var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((TextView)var3).setText((CharSequence)var2);
      return this;
   }

   public final NestFullViewHolder setTextColor(int var1, int var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((TextView)var3).setTextColor(var2);
      return this;
   }

   public final NestFullViewHolder setTextColorRes(int var1, int var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      ((TextView)var3).setTextColor(this.context.getResources().getColor(var2));
      return this;
   }

   public final NestFullViewHolder setTypeface(Typeface var1, int... var2) {
      Intrinsics.checkNotNullParameter(var2, "viewIds");
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         View var5 = this.getView(var2[var3]);
         Intrinsics.checkNotNull(var5);
         TextView var6 = (TextView)var5;
         var6.setTypeface(var1);
         var6.setPaintFlags(var6.getPaintFlags() | 128);
      }

      return this;
   }

   public final NestFullViewHolder setVisible(int var1, boolean var2) {
      View var3 = this.getView(var1);
      Intrinsics.checkNotNull(var3);
      byte var4;
      if (var2) {
         var4 = 0;
      } else {
         var4 = 8;
      }

      var3.setVisibility(var4);
      return this;
   }
}
