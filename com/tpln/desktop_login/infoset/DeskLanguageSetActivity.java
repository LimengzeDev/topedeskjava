package com.tpln.desktop_login.infoset;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.multilanguage.LanguageType;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopStateLessActivity;
import com.tpln.desktop_login.bean.DeskLangBean;
import com.tpln.desktop_login.databinding.ActivityDeskLanguageSetBinding;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/desktop_login/infoset/DeskLanguageSetActivity;", "Lcom/tpln/desktop_login/base/DeskTopStateLessActivity;", "Lcom/tpln/desktop_login/databinding/ActivityDeskLanguageSetBinding;", "()V", "currentLang", "", "currentLocale", "Ljava/util/Locale;", "langListData", "", "Lcom/tpln/desktop_login/bean/DeskLangBean;", "mAdapter", "Lcom/tpln/desktop_login/infoset/DeskLanguageAdapter;", "getLayoutId", "", "initData", "", "initObserve", "initView", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DeskLanguageSetActivity extends DeskTopStateLessActivity<ActivityDeskLanguageSetBinding> {
   private String currentLang = "zh";
   private Locale currentLocale;
   private final List<DeskLangBean> langListData;
   private DeskLanguageAdapter mAdapter;

   // $FF: synthetic method
   public static void $r8$lambda$0oJBnJ2OHrJqGpRiZjNuFKasI9s(DeskLanguageSetActivity var0, BaseQuickAdapter var1, View var2, int var3) {
      initData$lambda$2(var0, var1, var2, var3);
   }

   public DeskLanguageSetActivity() {
      Locale var1 = Locale.SIMPLIFIED_CHINESE;
      Intrinsics.checkNotNullExpressionValue(var1, "SIMPLIFIED_CHINESE");
      this.currentLocale = var1;
      var1 = Locale.SIMPLIFIED_CHINESE;
      Intrinsics.checkNotNullExpressionValue(var1, "SIMPLIFIED_CHINESE");
      DeskLangBean var7 = new DeskLangBean(var1, "简体中文", false);
      Locale var2 = Locale.TRADITIONAL_CHINESE;
      Intrinsics.checkNotNullExpressionValue(var2, "TRADITIONAL_CHINESE");
      DeskLangBean var8 = new DeskLangBean(var2, "繁體中文", false);
      Locale var3 = Locale.US;
      Intrinsics.checkNotNullExpressionValue(var3, "US");
      DeskLangBean var9 = new DeskLangBean(var3, "English", false);
      DeskLangBean var4 = new DeskLangBean(new Locale("th", "TH"), "ภาษาไทย", false);
      DeskLangBean var5 = new DeskLangBean(new Locale("zh", "HK"), "粤语", false);
      Locale var6 = Locale.JAPAN;
      Intrinsics.checkNotNullExpressionValue(var6, "JAPAN");
      this.langListData = CollectionsKt.mutableListOf(new DeskLangBean[]{var7, var8, var9, var4, var5, new DeskLangBean(var6, "日本語", false)});
      this.mAdapter = new DeskLanguageAdapter();
   }

   private static final void initData$lambda$2(DeskLanguageSetActivity var0, BaseQuickAdapter var1, View var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "baseQuickAdapter");
      Intrinsics.checkNotNullParameter(var2, "view");
      Iterator var4 = ((Iterable)var0.langListData).iterator();

      while(var4.hasNext()) {
         ((DeskLangBean)var4.next()).setSelected(false);
      }

      ((DeskLangBean)var0.langListData.get(var3)).setSelected(true);
      var0.currentLocale = ((DeskLangBean)var0.langListData.get(var3)).getLocale();
      StringBuilder var5 = new StringBuilder();
      var5.append(((DeskLangBean)var0.langListData.get(var3)).getLocale().getCountry());
      var5.append('_');
      var5.append(((DeskLangBean)var0.langListData.get(var3)).getLocale().getLanguage());
      var0.currentLang = var5.toString();
      var0.mAdapter.notifyDataSetChanged();
   }

   public int getLayoutId() {
      return R.layout.activity_desk_language_set;
   }

   public void initData() {
      this.currentLang = TPSKV.INSTANCE.getLanguage();
      Iterator var1 = ((Iterable)this.langListData).iterator();

      while(var1.hasNext()) {
         DeskLangBean var3 = (DeskLangBean)var1.next();
         String var2 = var3.getLocale().toString();
         Intrinsics.checkNotNullExpressionValue(var2, "it.locale.toString()");
         if (Intrinsics.areEqual(var2, this.currentLang)) {
            var3.setSelected(true);
            this.currentLocale = var3.getLocale();
         }
      }

      this.mAdapter.setNewInstance(this.langListData);
      this.mAdapter.setOnItemClickListener(new DeskLanguageSetActivity$$ExternalSyntheticLambda0(this));
   }

   public void initObserve() {
   }

   public void initView() {
      ActivityDeskLanguageSetBinding var1 = (ActivityDeskLanguageSetBinding)this.getBinding();
      var1.rvContent.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager((Context)this)));
      var1.rvContent.setAdapter((RecyclerView.Adapter)this.mAdapter);
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final DeskLanguageSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvSave, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final DeskLanguageSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
               int label;
               final DeskLanguageSetActivity this$0;

               {
                  this.this$0 = var1;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.this$0, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     MdmUtils var6 = MdmUtils.Companion.getINSTANCE();
                     Locale var8 = this.this$0.currentLocale;
                     Continuation var5 = (Continuation)this;
                     this.label = 1;
                     if (var6.updateSystemLocale(var8, var5) == var4) {
                        return var4;
                     }
                  }

                  LanguageType[] var10 = LanguageType.values();
                  DeskLanguageSetActivity var7 = this.this$0;
                  var2 = 0;
                  int var3 = var10.length;

                  LanguageType var9;
                  while(true) {
                     if (var2 >= var3) {
                        var9 = null;
                        break;
                     }

                     var9 = var10[var2];
                     String var12 = var9.getSimpleName();
                     StringBuilder var14 = new StringBuilder();
                     var14.append(var7.currentLocale.getLanguage());
                     var14.append('_');
                     var14.append(var7.currentLocale.getCountry());
                     if (Intrinsics.areEqual(var12, var14.toString())) {
                        break;
                     }

                     ++var2;
                  }

                  if (var9 != null) {
                     TPS.INSTANCE.set("language_country", var9.getSimpleName());
                     TPSKV.INSTANCE.setToLanguageSetType(var9.getValue());
                     TPSKV var13 = TPSKV.INSTANCE;
                     StringBuilder var11 = new StringBuilder();
                     var11.append(TPSKV.INSTANCE.getStudentId());
                     var11.append("languageType");
                     var13.setUserSetLanguage(var11.toString(), var9.getValue());
                  }

                  LanguageUtilKt.updateApplication();
                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }
      })), 0, 0, false, 14, (Object)null);
   }
}
