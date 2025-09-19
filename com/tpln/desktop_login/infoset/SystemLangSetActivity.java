package com.tpln.desktop_login.infoset;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bigkoo.pickerview.adapter.ArrayWheelAdapter;
import com.contrarywind.adapter.WheelAdapter;
import com.contrarywind.view.WheelView;
import com.contrarywind.view.WheelView.DividerType;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopStateLessActivity;
import com.tpln.desktop_login.databinding.ActivitySystemLangSetBinding;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016R\u001c\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/desktop_login/infoset/SystemLangSetActivity;", "Lcom/tpln/desktop_login/base/DeskTopStateLessActivity;", "Lcom/tpln/desktop_login/databinding/ActivitySystemLangSetBinding;", "()V", "langKeyList", "", "Ljava/util/Locale;", "kotlin.jvm.PlatformType", "langNameList", "", "selectLang", "getLayoutId", "", "initData", "", "initObserve", "initView", "onBackPressed", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SystemLangSetActivity extends DeskTopStateLessActivity<ActivitySystemLangSetBinding> {
   private List<Locale> langKeyList;
   private List<String> langNameList = CollectionsKt.listOf(new String[]{"ภาษาไทย", "繁體中文", "English", "简体中文", "粵語", "日本語"});
   private Locale selectLang;

   // $FF: synthetic method
   public static void $r8$lambda$Onp__VxtukAiwNc5_jrTsFDUjkc/* $FF was: $r8$lambda$Onp_-VxtukAiwNc5-jrTsFDUjkc*/(SystemLangSetActivity var0, int var1) {
      initData$lambda$1$lambda$0(var0, var1);
   }

   public SystemLangSetActivity() {
      this.langKeyList = CollectionsKt.listOf(new Locale[]{new Locale("th", "TH"), Locale.TAIWAN, Locale.US, Locale.SIMPLIFIED_CHINESE, new Locale("zh", "HK"), Locale.JAPAN});
   }

   private static final void initData$lambda$1$lambda$0(SystemLangSetActivity var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.selectLang = (Locale)var0.langKeyList.get(var1);
   }

   public int getLayoutId() {
      return R.layout.activity_system_lang_set;
   }

   public void initData() {
      WheelView var1 = ((ActivitySystemLangSetBinding)this.getBinding()).wvAddress;
      var1.setItemsVisibleCount(5);
      var1.setDividerColor(0);
      var1.setDividerType(DividerType.FILL);
      var1.setCyclic(false);
      var1.setAdapter((WheelAdapter)(new ArrayWheelAdapter(this.langNameList)));
      this.selectLang = (Locale)CollectionsKt.first(this.langKeyList);
      var1.setOnItemSelectedListener(new SystemLangSetActivity$$ExternalSyntheticLambda0(this));
   }

   public void initObserve() {
   }

   public void initView() {
      ViewKt.clickDelay$default((View)((ActivitySystemLangSetBinding)this.getBinding()).tvNextstep, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final SystemLangSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
               int label;
               final SystemLangSetActivity this$0;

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
                  label20: {
                     Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        TPSKV.INSTANCE.setSystemLangSet(true);
                        Locale var3 = this.this$0.selectLang;
                        if (var3 == null) {
                           break label20;
                        }

                        MdmUtils var5 = MdmUtils.Companion.getINSTANCE();
                        this.label = 1;
                        Object var6 = var5.updateSystemLocale(var3, this);
                        var1 = var6;
                        if (var6 == var4) {
                           return var4;
                        }
                     }

                     Boxing.boxBoolean((Boolean)var1);
                  }

                  LanguageUtilKt.updateApplication();
                  this.this$0.finish();
                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }
      })), 0, 0, false, 14, (Object)null);
   }

   public void onBackPressed() {
      TPSKV.INSTANCE.setSystemLangSet(true);
      super.onBackPressed();
   }
}
