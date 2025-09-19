package com.tpln.desktop_login.activity;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.SecurityPatternQuestion;
import com.tpln.desktop_login.databinding.SecurityItemPopLetterPwdQBinding;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001d\u001eB;\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\b\u0010\u0014\u001a\u00020\nH\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\nH\u0016R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"},
   d2 = {"Lcom/tpln/desktop_login/activity/SecurityPopLetterboxQAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mContext", "Landroid/content/Context;", "list", "", "Lcom/tpln/desktop_login/bean/SecurityPatternQuestion;", "mapSelect", "", "", "onItemClickListener", "Lcom/tpln/desktop_login/activity/SecurityPopLetterboxQAdapter$OnItemClickListener;", "(Landroid/content/Context;Ljava/util/List;Ljava/util/Map;Lcom/tpln/desktop_login/activity/SecurityPopLetterboxQAdapter$OnItemClickListener;)V", "inflater", "Landroid/view/LayoutInflater;", "listener", "Landroid/view/View$OnClickListener;", "mData", "", "getItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ContentHolder", "OnItemClickListener", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SecurityPopLetterboxQAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
   private final LayoutInflater inflater;
   private final View.OnClickListener listener;
   private final Context mContext;
   private List<SecurityPatternQuestion> mData;
   private Map<Integer, SecurityPatternQuestion> mapSelect;
   private final OnItemClickListener onItemClickListener;

   // $FF: synthetic method
   public static void $r8$lambda$3TvjoMTbZzeYye1rtv3hASis4Y0(Map var0, SecurityPopLetterboxQAdapter var1, OnItemClickListener var2, View var3) {
      listener$lambda$1(var0, var1, var2, var3);
   }

   public SecurityPopLetterboxQAdapter(Context var1, List<SecurityPatternQuestion> var2, Map<Integer, SecurityPatternQuestion> var3, OnItemClickListener var4) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      Intrinsics.checkNotNullParameter(var3, "mapSelect");
      super();
      this.mContext = var1;
      LayoutInflater var5 = LayoutInflater.from(var1);
      Intrinsics.checkNotNullExpressionValue(var5, "from(mContext)");
      this.inflater = var5;
      this.mapSelect = (Map)(new HashMap());
      this.listener = new SecurityPopLetterboxQAdapter$$ExternalSyntheticLambda0(var3, this, var4);
      this.mData = var2;
      this.mapSelect = var3;
      this.onItemClickListener = var4;
   }

   private static final void listener$lambda$1(Map var0, SecurityPopLetterboxQAdapter var1, OnItemClickListener var2, View var3) {
      Intrinsics.checkNotNullParameter(var0, "$mapSelect");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      if (var3.getId() == R.id.tv_q_desc) {
         Object var5 = var3.getTag(R.id.position);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Int");
         int var4 = (Integer)var5;
         var5 = var3.getTag(R.id.bean);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type com.tpln.desktop_login.bean.SecurityPatternQuestion");
         SecurityPatternQuestion var6 = (SecurityPatternQuestion)var5;
         var0.clear();
         var0.put(var4, var6);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type android.widget.TextView");
         ((TextView)var3).setTextColor(ContextCompat.getColor(var1.mContext, R.color.color_35A9F4));
         if (var2 != null) {
            var2.onItemClickListener(var4, var6);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var3);
   }

   public int getItemCount() {
      if (this.mData == null) {
         this.mData = (List)(new ArrayList());
      }

      List var2 = this.mData;
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      SecurityItemPopLetterPwdQBinding var4 = ((ContentHolder)var1).getBinding();
      List var6 = this.mData;
      String var3 = null;
      SecurityPatternQuestion var7;
      if (var6 != null) {
         var7 = (SecurityPatternQuestion)var6.get(var2);
      } else {
         var7 = null;
      }

      if (var4 != null) {
         var4.tvQDesc.setTag(R.id.position, var2);
         var4.tvQDesc.setTag(R.id.bean, var7);
         TextView var5 = var4.tvQDesc;
         if (var7 != null) {
            var3 = var7.getQuestion();
         }

         var5.setText((CharSequence)var3);
         var4.tvQDesc.setOnClickListener(this.listener);
         TextView var8;
         if (this.mapSelect.containsKey(var2)) {
            var2 = Color.parseColor("#44B6FF");
            var4.tvQDesc.setTextColor(var2);
            var8 = var4.tvQDesc;
            Intrinsics.checkNotNullExpressionValue(var8, "binding.tvQDesc");
            ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_line");
         } else {
            var2 = ContextCompat.getColor(this.mContext, R.color.color_B5B5B5);
            var4.tvQDesc.setTextColor(var2);
            var8 = var4.tvQDesc;
            Intrinsics.checkNotNullExpressionValue(var8, "binding.tvQDesc");
            ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_des");
         }
      }

   }

   public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      View var3 = this.inflater.inflate(R.layout.security_item_pop_letter_pwd_q, var1, false);
      Intrinsics.checkNotNullExpressionValue(var3, "inflater.inflate(\n      …rent, false\n            )");
      return (RecyclerView.ViewHolder)(new ContentHolder(var3));
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"},
      d2 = {"Lcom/tpln/desktop_login/activity/SecurityPopLetterboxQAdapter$ContentHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "binding", "Lcom/tpln/desktop_login/databinding/SecurityItemPopLetterPwdQBinding;", "getBinding", "()Lcom/tpln/desktop_login/databinding/SecurityItemPopLetterPwdQBinding;", "setBinding", "(Lcom/tpln/desktop_login/databinding/SecurityItemPopLetterPwdQBinding;)V", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   private static final class ContentHolder extends RecyclerView.ViewHolder {
      private SecurityItemPopLetterPwdQBinding binding;

      public ContentHolder(View var1) {
         Intrinsics.checkNotNullParameter(var1, "itemView");
         super(var1);
         this.binding = (SecurityItemPopLetterPwdQBinding)DataBindingUtil.bind(var1);
      }

      public final SecurityItemPopLetterPwdQBinding getBinding() {
         return this.binding;
      }

      public final void setBinding(SecurityItemPopLetterPwdQBinding var1) {
         this.binding = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"},
      d2 = {"Lcom/tpln/desktop_login/activity/SecurityPopLetterboxQAdapter$OnItemClickListener;", "", "onItemClickListener", "", "position", "", "patternQuestion", "Lcom/tpln/desktop_login/bean/SecurityPatternQuestion;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public interface OnItemClickListener {
      void onItemClickListener(int var1, SecurityPatternQuestion var2);
   }
}
