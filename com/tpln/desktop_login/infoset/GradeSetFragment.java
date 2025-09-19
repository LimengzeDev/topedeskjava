package com.tpln.desktop_login.infoset;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.GradeInfo;
import com.tpln.desktop_login.databinding.FragmentGradeSetBinding;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.desktop_login.view.GradeSpacesItemDecoration;
import com.tpln.mvvm.fragment.StateLessFragment;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0004J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\u0016\u0010\u001a\u001a\u00020\r2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ\u0006\u0010\u001c\u001a\u00020\rR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/tpln/desktop_login/infoset/GradeSetFragment;", "Lcom/tpln/mvvm/fragment/StateLessFragment;", "Lcom/tpln/desktop_login/databinding/FragmentGradeSetBinding;", "Landroid/view/View$OnClickListener;", "()V", "mAdapter", "Lcom/tpln/desktop_login/infoset/GradeSetAdapter;", "mDatas", "", "Lcom/tpln/desktop_login/bean/GradeInfo;", "mLayoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "applyTheme", "", "getCurrentGradeInfo", "getLayoutId", "", "initData", "initObserve", "initView", "isCanNext", "", "onClick", "p0", "Landroid/view/View;", "onPause", "setDatas", "gradeInfoList", "stopVoice", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class GradeSetFragment extends StateLessFragment<FragmentGradeSetBinding> implements View.OnClickListener {
   private GradeSetAdapter mAdapter;
   private List<GradeInfo> mDatas;
   private GridLayoutManager mLayoutManager;

   private final void applyTheme() {
      View var1 = ((FragmentGradeSetBinding)this.getBinding()).viewSignLeft;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.viewSignLeft");
      ThemeExpandKt.setViewThemeDrawableColor$default(var1, "theme_common_color_line", (String)null, 0.0F, 6, (Object)null);
      ImageView var2 = ((FragmentGradeSetBinding)this.getBinding()).ivVoice;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivVoice");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_bg_media", false, false, 6, (Object)null);
      LinearLayout var3 = ((FragmentGradeSetBinding)this.getBinding()).llGradeBg;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.llGradeBg");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_info_set", (String)null, 0.0F, 6, (Object)null);
   }

   public final GradeInfo getCurrentGradeInfo() {
      GradeSetAdapter var2 = this.mAdapter;
      GradeInfo var3 = null;
      Map var4;
      if (var2 != null) {
         var4 = var2.getSelectMap();
      } else {
         var4 = null;
      }

      Iterator var6;
      label30: {
         if (var4 != null) {
            Set var5 = var4.entrySet();
            if (var5 != null) {
               var6 = var5.iterator();
               break label30;
            }
         }

         var6 = null;
      }

      while(true) {
         boolean var1 = true;
         if (var6 == null || !var6.hasNext()) {
            var1 = false;
         }

         if (!var1) {
            return var3;
         }

         var3 = (GradeInfo)((Map.Entry)var6.next()).getValue();
      }
   }

   public int getLayoutId() {
      return R.layout.fragment_grade_set;
   }

   public void initData() {
      FragmentGradeSetBinding var1 = (FragmentGradeSetBinding)this.getBinding();
      ImageView var2;
      if (BlackFuncUtil.INSTANCE.getTrumpet()) {
         var2 = var1.ivVoice;
         Intrinsics.checkNotNullExpressionValue(var2, "ivVoice");
         ViewKt.visible((View)var2);
      } else {
         var2 = var1.ivVoice;
         Intrinsics.checkNotNullExpressionValue(var2, "ivVoice");
         ViewKt.gone((View)var2);
      }

   }

   public void initObserve() {
   }

   public void initView() {
      ((FragmentGradeSetBinding)this.getBinding()).ivVoice.setOnClickListener((View.OnClickListener)this);
      ((FragmentGradeSetBinding)this.getBinding()).ivVoice.setTag(true);
      this.mLayoutManager = new GridLayoutManager(this.getContext(), 3);
      ((FragmentGradeSetBinding)this.getBinding()).recyclerView.setLayoutManager((RecyclerView.LayoutManager)this.mLayoutManager);
      RecyclerView var1 = ((FragmentGradeSetBinding)this.getBinding()).recyclerView;
      Context var2 = this.requireActivity().getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var2, "requireActivity().applicationContext");
      var1.addItemDecoration((RecyclerView.ItemDecoration)(new GradeSpacesItemDecoration(var2)));
      this.applyTheme();
   }

   protected final boolean isCanNext() {
      GradeSetAdapter var1 = this.mAdapter;
      Boolean var2 = null;
      Map var3;
      if (var1 != null) {
         var3 = var1.getSelectMap();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var2 = var3.isEmpty() ^ true;
      }

      return Intrinsics.areEqual(var2, true);
   }

   public void onClick(View var1) {
      Intrinsics.checkNotNullParameter(var1, "p0");
      if (var1.getId() == R.id.iv_voice) {
         FragmentActivity var2;
         ImageView var3;
         if (Intrinsics.areEqual(((FragmentGradeSetBinding)this.getBinding()).ivVoice.getTag(), true)) {
            ((FragmentGradeSetBinding)this.getBinding()).ivVoice.setTag(false);
            var2 = this.getActivity();
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.InfoSetActivity");
            ((InfoSetActivity)var2).stopMediaPlayer();
            ((FragmentGradeSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.novoice);
            var3 = ((FragmentGradeSetBinding)this.getBinding()).ivVoice;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.ivVoice");
            ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bg_no_voice", false, false, 6, (Object)null);
         } else {
            ((FragmentGradeSetBinding)this.getBinding()).ivVoice.setTag(true);
            var2 = this.getActivity();
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.InfoSetActivity");
            ((InfoSetActivity)var2).startVoice();
            ((FragmentGradeSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.login_infoset_media);
            var3 = ((FragmentGradeSetBinding)this.getBinding()).ivVoice;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.ivVoice");
            ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bg_media", false, false, 6, (Object)null);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void onPause() {
      super.onPause();
      this.stopVoice();
   }

   public final void setDatas(List<GradeInfo> var1) {
      this.mDatas = var1;
      if (var1 == null) {
         this.mDatas = (List)(new ArrayList());
      }

      Context var2 = this.requireActivity().getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var2, "requireActivity().applicationContext");
      this.mAdapter = new GradeSetAdapter(var2, this.mDatas);
      ((FragmentGradeSetBinding)this.getBinding()).recyclerView.setAdapter((RecyclerView.Adapter)this.mAdapter);
   }

   public final void stopVoice() {
      ((FragmentGradeSetBinding)this.getBinding()).ivVoice.setTag(false);
      ((FragmentGradeSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.novoice);
      ImageView var1 = ((FragmentGradeSetBinding)this.getBinding()).ivVoice;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivVoice");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_no_voice", false, false, 6, (Object)null);
   }
}
