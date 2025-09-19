package com.tpln.desktop_login.infoset;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.GradeInfo;
import com.tpln.desktop_login.databinding.LoginItemGradeSetBinding;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/tpln/desktop_login/infoset/GradeSetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/desktop_login/infoset/GradeSetAdapter$ContetHodler;", "mContext", "Landroid/content/Context;", "list", "", "Lcom/tpln/desktop_login/bean/GradeInfo;", "(Landroid/content/Context;Ljava/util/List;)V", "inflater", "Landroid/view/LayoutInflater;", "mData", "mOnClickListener", "Landroid/view/View$OnClickListener;", "selectMap", "", "", "getItemCount", "getSelectMap", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ContetHodler", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class GradeSetAdapter extends RecyclerView.Adapter<ContetHodler> {
   private final LayoutInflater inflater;
   private List<GradeInfo> mData;
   private final View.OnClickListener mOnClickListener;
   private final Map<Integer, GradeInfo> selectMap;

   // $FF: synthetic method
   public static void $r8$lambda$qasnfvUYCgrGKAlzmJpNV38bSiQ(GradeSetAdapter var0, View var1) {
      mOnClickListener$lambda$1(var0, var1);
   }

   public GradeSetAdapter(Context var1, List<GradeInfo> var2) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      super();
      this.selectMap = (Map)(new HashMap());
      this.mOnClickListener = new GradeSetAdapter$$ExternalSyntheticLambda0(this);
      this.mData = var2;
      LayoutInflater var3 = LayoutInflater.from(var1);
      Intrinsics.checkNotNullExpressionValue(var3, "from(mContext)");
      this.inflater = var3;
   }

   private static final void mOnClickListener$lambda$1(GradeSetAdapter var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var1.getId() == R.id.tv_grade) {
         Object var3 = var1.getTag(R.id.position);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Int");
         int var2 = (Integer)var3;
         var3 = var1.getTag(R.id.bean);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type com.tpln.desktop_login.bean.GradeInfo");
         GradeInfo var4 = (GradeInfo)var3;
         var0.selectMap.clear();
         var0.selectMap.put(var2, var4);
         var1.setSelected(true);
         var0.notifyDataSetChanged();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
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

   public final Map<Integer, GradeInfo> getSelectMap() {
      return this.selectMap;
   }

   public void onBindViewHolder(ContetHodler var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      List var4 = this.mData;
      if (var4 != null) {
         GradeInfo var5 = (GradeInfo)var4.get(var2);
         if (var5 != null) {
            LoginItemGradeSetBinding var7 = var1.getBinding();
            TextView var6;
            if (var7 != null) {
               var6 = var7.tvGrade;
            } else {
               var6 = null;
            }

            if (var6 != null) {
               var6.setText((CharSequence)var5.getRealGradeName());
            }

            if (var7 != null) {
               var6 = var7.tvGrade;
               if (var6 != null) {
                  var6.setTag(R.id.position, var2);
               }
            }

            if (var7 != null) {
               var6 = var7.tvGrade;
               if (var6 != null) {
                  var6.setTag(R.id.bean, var5);
               }
            }

            boolean var3;
            if (this.selectMap.isEmpty() ^ true && this.selectMap.containsKey(var2)) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var7 != null) {
               var6 = var7.tvGrade;
            } else {
               var6 = null;
            }

            if (var6 != null) {
               var6.setSelected(var3);
            }

            if (var7 != null) {
               var6 = var7.tvGrade;
               if (var6 != null) {
                  var6.setOnClickListener(this.mOnClickListener);
               }
            }

            if (var7 != null) {
               var6 = var7.tvGrade;
               if (var6 != null) {
                  Intrinsics.checkNotNullExpressionValue(var6, "tvGrade");
                  ThemeExpandKt.setViewThemeSelectorDrawable$default((View)var6, CollectionsKt.listOf(new Triple[]{new Triple(16842913, "theme_common_color_btn", 15.0F), new Triple(16842912, "theme_common_color_btn", 15.0F), new Triple(-16842913, "theme_common_color_user", 15.0F)}), false, 2, (Object)null);
               }
            }

            if (var7 != null) {
               var6 = var7.tvGrade;
               if (var6 != null) {
                  Intrinsics.checkNotNullExpressionValue(var6, "tvGrade");
                  ThemeExpandKt.setViewThemeSelectorDrawable((View)var6, CollectionsKt.listOf(new Triple[]{new Triple(16842913, "theme_common_color_white", (Object)null), new Triple(16842912, "theme_common_color_white", (Object)null), new Triple(0, "theme_common_color_line", (Object)null)}), true);
               }
            }
         }
      }

   }

   public ContetHodler onCreateViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      View var3 = this.inflater.inflate(R.layout.login_item_grade_set, var1, false);
      Intrinsics.checkNotNullExpressionValue(var3, "inflater.inflate(R.layou…grade_set, parent, false)");
      return new ContetHodler(var3);
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"},
      d2 = {"Lcom/tpln/desktop_login/infoset/GradeSetAdapter$ContetHodler;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "binding", "Lcom/tpln/desktop_login/databinding/LoginItemGradeSetBinding;", "getBinding", "()Lcom/tpln/desktop_login/databinding/LoginItemGradeSetBinding;", "setBinding", "(Lcom/tpln/desktop_login/databinding/LoginItemGradeSetBinding;)V", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class ContetHodler extends RecyclerView.ViewHolder {
      private LoginItemGradeSetBinding binding;

      public ContetHodler(View var1) {
         Intrinsics.checkNotNullParameter(var1, "itemView");
         super(var1);
         this.binding = (LoginItemGradeSetBinding)DataBindingUtil.bind(var1);
      }

      public final LoginItemGradeSetBinding getBinding() {
         return this.binding;
      }

      public final void setBinding(LoginItemGradeSetBinding var1) {
         this.binding = var1;
      }
   }
}
