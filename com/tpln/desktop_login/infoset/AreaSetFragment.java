package com.tpln.desktop_login.infoset;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bigkoo.pickerview.builder.OptionsPickerBuilder;
import com.bigkoo.pickerview.view.OptionsPickerView;
import com.contrarywind.view.WheelView.DividerType;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.L;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.AreaBean;
import com.tpln.desktop_login.bean.CityBean;
import com.tpln.desktop_login.bean.ProvinceBean;
import com.tpln.desktop_login.databinding.FragmentAreaSetBinding;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.mvvm.fragment.StateLessFragment;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010-\u001a\u00020.H\u0002J\u0016\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0006J\b\u00103\u001a\u00020\fH\u0016J\b\u00104\u001a\u00020.H\u0016J\u0011\u00105\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u00106J\b\u00107\u001a\u00020.H\u0016J\b\u00108\u001a\u00020.H\u0002J\b\u00109\u001a\u00020.H\u0016J\u0010\u0010:\u001a\u00020.2\u0006\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u00020.H\u0016J\b\u0010>\u001a\u00020.H\u0016J\u0006\u0010?\u001a\u00020.J\u0006\u0010@\u001a\u00020.R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001e0\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010\u0010R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006A"},
   d2 = {"Lcom/tpln/desktop_login/infoset/AreaSetFragment;", "Lcom/tpln/mvvm/fragment/StateLessFragment;", "Lcom/tpln/desktop_login/databinding/FragmentAreaSetBinding;", "Landroid/view/View$OnClickListener;", "()V", "areaName", "", "getAreaName", "()Ljava/lang/String;", "setAreaName", "(Ljava/lang/String;)V", "cityID", "", "getCityID", "()I", "setCityID", "(I)V", "countyID", "getCountyID", "setCountyID", "mOptions1", "getMOptions1", "setMOptions1", "mOptions2", "getMOptions2", "setMOptions2", "mOptions3", "getMOptions3", "setMOptions3", "options1Items", "", "Lcom/tpln/desktop_login/bean/ProvinceBean;", "options2Items", "Lcom/tpln/desktop_login/bean/CityBean;", "options3Items", "Lcom/tpln/desktop_login/bean/AreaBean;", "provinceID", "getProvinceID", "setProvinceID", "scrop", "Lkotlinx/coroutines/CoroutineScope;", "getScrop", "()Lkotlinx/coroutines/CoroutineScope;", "setScrop", "(Lkotlinx/coroutines/CoroutineScope;)V", "applyTheme", "", "getAssetFileJson", "context", "Landroid/content/Context;", "fileName", "getLayoutId", "initData", "initJsonData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initObserve", "initOptionPicker", "initView", "onClick", "p0", "Landroid/view/View;", "onDestroy", "onPause", "resetAreaInfo", "stopVoice", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AreaSetFragment extends StateLessFragment<FragmentAreaSetBinding> implements View.OnClickListener {
   private String areaName = "";
   private int cityID;
   private int countyID;
   private int mOptions1;
   private int mOptions2;
   private int mOptions3;
   private List<ProvinceBean> options1Items = (List)(new ArrayList());
   private final List<List<CityBean>> options2Items = (List)(new ArrayList());
   private final List<List<List<AreaBean>>> options3Items = (List)(new ArrayList());
   private int provinceID;
   private CoroutineScope scrop;

   // $FF: synthetic method
   public static void $r8$lambda$Kjw6Aet23E8_94uyyhSrgEl6_UQ/* $FF was: $r8$lambda$Kjw6Aet23E8-94uyyhSrgEl6_UQ*/(View var0) {
      initOptionPicker$lambda$2(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$S6ChpSWxjIgvDKTnp69lGOcrcJU(AreaSetFragment var0, int var1, int var2, int var3) {
      initOptionPicker$lambda$3(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$oPfvSvXOOhNAoDXSJe3J5kfeDxQ(AreaSetFragment var0, int var1, int var2, int var3, View var4) {
      initOptionPicker$lambda$1(var0, var1, var2, var3, var4);
   }

   private final void applyTheme() {
      View var1 = ((FragmentAreaSetBinding)this.getBinding()).viewSignLeft;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.viewSignLeft");
      ThemeExpandKt.setViewThemeDrawableColor$default(var1, "theme_common_color_line", (String)null, 0.0F, 6, (Object)null);
      ImageView var2 = ((FragmentAreaSetBinding)this.getBinding()).ivVoice;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivVoice");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_bg_media", false, false, 6, (Object)null);
      LinearLayout var3 = ((FragmentAreaSetBinding)this.getBinding()).llAreaSet;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.llAreaSet");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_info_set", (String)null, 0.0F, 6, (Object)null);
      TextView var4 = ((FragmentAreaSetBinding)this.getBinding()).tvArea;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tvArea");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_btn");
   }

   private final Object initJsonData(Continuation<? super String> var1) {
      return CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super String>, Object>(this, (Continuation)null) {
         int label;
         final AreaSetFragment this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super String> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
               ResultKt.throwOnFailure(var1);
               StringBuilder var9 = new StringBuilder();
               var9.append("initJsonData thread:");
               var9.append(Thread.currentThread().getName());
               L.d(var9.toString());
               Type var10 = (new TypeToken<List<? extends ProvinceBean>>() {
               }).getType();
               AreaSetFragment var6 = this.this$0;
               Context var7 = var6.requireActivity().getApplicationContext();
               Intrinsics.checkNotNullExpressionValue(var7, "requireActivity().applicationContext");
               String var12 = var6.getAssetFileJson(var7, "province.json");
               var1 = (new Gson()).fromJson(var12, var10);
               Intrinsics.checkNotNullExpressionValue(var1, "Gson().fromJson(province, listType)");
               List var11 = (List)var1;
               this.this$0.options1Items = var11;
               int var4 = var11.size();

               for(int var2 = 0; var2 < var4; ++var2) {
                  List var8 = (List)(new ArrayList());
                  List var13 = (List)(new ArrayList());
                  int var5 = ((ProvinceBean)var11.get(var2)).getCity().size();

                  for(int var3 = 0; var3 < var5; ++var3) {
                     var8.add((CityBean)((ProvinceBean)var11.get(var2)).getCity().get(var3));
                     List var14 = (List)(new ArrayList());
                     if (((CityBean)((ProvinceBean)var11.get(var2)).getCity().get(var3)).getArea().isEmpty()) {
                        var14.add(new AreaBean(0, 0, ""));
                     } else {
                        var14.addAll((Collection)((CityBean)((ProvinceBean)var11.get(var2)).getCity().get(var3)).getArea());
                     }

                     var13.add(var14);
                  }

                  this.this$0.options2Items.add(var8);
                  this.this$0.options3Items.add(var13);
                  var6 = this.this$0;
                  var6.setProvinceID(((ProvinceBean)var6.options1Items.get(0)).getRegionID());
                  var6 = this.this$0;
                  var6.setCityID(((CityBean)((List)var6.options2Items.get(0)).get(0)).getRegionID());
                  var6 = this.this$0;
                  var6.setCountyID(((AreaBean)((List)((List)var6.options3Items.get(0)).get(0)).get(0)).getRegionID());
                  var6 = this.this$0;
                  StringBuilder var15 = new StringBuilder();
                  var15.append(((ProvinceBean)this.this$0.options1Items.get(0)).getRegionName());
                  var15.append(((CityBean)((List)this.this$0.options2Items.get(0)).get(0)).getRegionName());
                  var15.append(((AreaBean)((List)((List)this.this$0.options3Items.get(0)).get(0)).get(0)).getRegionName());
                  var6.setAreaName(var15.toString());
               }

               return "123";
            }
         }
      }), var1);
   }

   private final void initOptionPicker() {
      OptionsPickerBuilder var2 = (new OptionsPickerBuilder((Context)this.getActivity(), new AreaSetFragment$$ExternalSyntheticLambda2(this))).setLayoutRes(R.layout.login_pickerview_address, AreaSetFragment$$ExternalSyntheticLambda0.INSTANCE).setContentTextSize(20);
      Integer var3 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_common_color_line");
      int var1;
      if (var3 != null) {
         var1 = var3;
      } else {
         var1 = Color.parseColor("#3CC3F9");
      }

      OptionsPickerBuilder var6 = var2.setDividerColor(var1);
      Integer var4 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_common_color_line");
      if (var4 != null) {
         var1 = var4;
      } else {
         var1 = Color.parseColor("#3CC3F9");
      }

      var2 = var6.setTextColorCenter(var1);
      var3 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_common_color_des");
      if (var3 != null) {
         var1 = var3;
      } else {
         var1 = Color.parseColor("#828BB9");
      }

      OptionsPickerView var5 = var2.setTextColorOut(var1).setDecorView((ViewGroup)((FragmentAreaSetBinding)this.getBinding()).relPicker).setOutSideColor(0).setBgColor(0).setDividerType(DividerType.FILL).setOutSideCancelable(false).setItemVisibleCount(3).setLineSpacingMultiplier(2.5F).setOptionsSelectChangeListener(new AreaSetFragment$$ExternalSyntheticLambda1(this)).build();
      Intrinsics.checkNotNullExpressionValue(var5, "OptionsPickerBuilder(act…            .build<Any>()");
      var5.setPicker(this.options1Items, this.options2Items, this.options3Items);
      var5.setKeyBackCancelable(false);
      var5.show();
   }

   private static final void initOptionPicker$lambda$1(AreaSetFragment var0, int var1, int var2, int var3, View var4) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.mOptions1 = var1;
      var0.mOptions2 = var2;
      var0.mOptions3 = var3;
      var0.provinceID = ((ProvinceBean)var0.options1Items.get(var1)).getRegionID();
      var0.cityID = ((CityBean)((List)var0.options2Items.get(var1)).get(var2)).getRegionID();
      var0.countyID = ((AreaBean)((List)((List)var0.options3Items.get(var1)).get(var2)).get(var3)).getRegionID();
      StringBuilder var5 = new StringBuilder();
      var5.append(((ProvinceBean)var0.options1Items.get(var0.mOptions1)).getRegionName());
      var5.append(((CityBean)((List)var0.options2Items.get(var0.mOptions1)).get(var0.mOptions2)).getRegionName());
      var5.append(((AreaBean)((List)((List)var0.options3Items.get(var0.mOptions1)).get(var0.mOptions2)).get(var0.mOptions2)).getRegionName());
      var0.areaName = var5.toString();
   }

   private static final void initOptionPicker$lambda$2(View var0) {
   }

   private static final void initOptionPicker$lambda$3(AreaSetFragment var0, int var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.mOptions1 = var1;
      var0.mOptions2 = var2;
      var0.mOptions3 = var3;
      boolean var4;
      if (var1 < var0.options1Items.size() && var2 < ((List)var0.options2Items.get(var1)).size() && var3 < ((List)((List)var0.options3Items.get(var1)).get(var2)).size()) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         try {
            StringBuilder var5 = new StringBuilder();
            var5.append(((ProvinceBean)var0.options1Items.get(var1)).getRegionName());
            var5.append(((CityBean)((List)var0.options2Items.get(var1)).get(var2)).getRegionName());
            var5.append(((AreaBean)((List)((List)var0.options3Items.get(var1)).get(var2)).get(var3)).getRegionName());
            var0.areaName = var5.toString();
            var0.provinceID = ((ProvinceBean)var0.options1Items.get(var1)).getRegionID();
            var0.cityID = ((CityBean)((List)var0.options2Items.get(var1)).get(var2)).getRegionID();
            var0.countyID = ((AreaBean)((List)((List)var0.options3Items.get(var1)).get(var2)).get(var3)).getRegionID();
            TextView var6 = ((FragmentAreaSetBinding)var0.getBinding()).tvArea;
            var5 = new StringBuilder();
            var5.append(((ProvinceBean)var0.options1Items.get(var1)).getRegionName());
            var5.append('-');
            var5.append(((CityBean)((List)var0.options2Items.get(var1)).get(var2)).getRegionName());
            var5.append('-');
            var5.append(((AreaBean)((List)((List)var0.options3Items.get(var1)).get(var2)).get(var3)).getRegionName());
            var6.setText((CharSequence)var5.toString());
         } catch (Exception var7) {
            var7.printStackTrace();
         }

      }
   }

   public final String getAreaName() {
      return this.areaName;
   }

   public final String getAssetFileJson(Context var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "fileName");
      StringBuilder var3 = new StringBuilder();

      label31: {
         IOException var10000;
         label30: {
            BufferedReader var9;
            boolean var10001;
            try {
               AssetManager var5 = var1.getAssets();
               InputStreamReader var4 = new InputStreamReader(var5.open(var2));
               var9 = new BufferedReader((Reader)var4);
            } catch (IOException var8) {
               var10000 = var8;
               var10001 = false;
               break label30;
            }

            while(true) {
               try {
                  var2 = var9.readLine();
               } catch (IOException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }

               if (var2 == null) {
                  break label31;
               }

               try {
                  var3.append(var2);
               } catch (IOException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break;
               }
            }
         }

         IOException var10 = var10000;
         var10.printStackTrace();
      }

      String var11 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var11, "stringBuilder.toString()");
      return var11;
   }

   public final int getCityID() {
      return this.cityID;
   }

   public final int getCountyID() {
      return this.countyID;
   }

   public int getLayoutId() {
      return R.layout.fragment_area_set;
   }

   public final int getMOptions1() {
      return this.mOptions1;
   }

   public final int getMOptions2() {
      return this.mOptions2;
   }

   public final int getMOptions3() {
      return this.mOptions3;
   }

   public final int getProvinceID() {
      return this.provinceID;
   }

   public final CoroutineScope getScrop() {
      return this.scrop;
   }

   public void initData() {
      CoroutineScope var1 = CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getMain());
      this.scrop = var1;
      if (var1 != null) {
         BuildersKt.launch$default(var1, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            int label;
            final AreaSetFragment this$0;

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
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  Ref.ObjectRef var4 = new Ref.ObjectRef();
                  CoroutineContext var6 = (CoroutineContext)Dispatchers.getIO();
                  Function2 var5 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, this.this$0, (Continuation)null) {
                     final Ref.ObjectRef<String> $initJsonData;
                     Object L$0;
                     int label;
                     final AreaSetFragment this$0;

                     {
                        this.$initJsonData = var1;
                        this.this$0 = var2;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$initJsonData, this.this$0, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        Object var4;
                        Ref.ObjectRef var7;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var7 = (Ref.ObjectRef)this.L$0;
                           ResultKt.throwOnFailure(var1);
                           var4 = var1;
                        } else {
                           ResultKt.throwOnFailure(var1);
                           Ref.ObjectRef var6 = this.$initJsonData;
                           AreaSetFragment var5 = this.this$0;
                           Continuation var8 = (Continuation)this;
                           this.L$0 = var6;
                           this.label = 1;
                           var4 = var5.initJsonData(var8);
                           if (var4 == var3) {
                              return var3;
                           }

                           var7 = var6;
                        }

                        var7.element = var4;
                        return Unit.INSTANCE;
                     }
                  });
                  Continuation var8 = (Continuation)this;
                  this.label = 1;
                  if (BuildersKt.withContext(var6, var5, var8) == var3) {
                     return var3;
                  }
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("initData thread:");
               var7.append(Thread.currentThread().getName());
               L.d(var7.toString());
               this.this$0.initOptionPicker();
               return Unit.INSTANCE;
            }
         }), 3, (Object)null);
      }

      FragmentAreaSetBinding var2 = (FragmentAreaSetBinding)this.getBinding();
      ImageView var3;
      if (BlackFuncUtil.INSTANCE.getTrumpet()) {
         var3 = var2.ivVoice;
         Intrinsics.checkNotNullExpressionValue(var3, "ivVoice");
         ViewKt.visible((View)var3);
      } else {
         var3 = var2.ivVoice;
         Intrinsics.checkNotNullExpressionValue(var3, "ivVoice");
         ViewKt.gone((View)var3);
      }

   }

   public void initObserve() {
   }

   public void initView() {
      ((FragmentAreaSetBinding)this.getBinding()).ivVoice.setOnClickListener((View.OnClickListener)this);
      ((FragmentAreaSetBinding)this.getBinding()).ivVoice.setTag(true);
      this.applyTheme();
   }

   public void onClick(View var1) {
      Intrinsics.checkNotNullParameter(var1, "p0");
      if (var1.getId() == R.id.iv_voice) {
         FragmentActivity var2;
         ImageView var3;
         if (Intrinsics.areEqual(((FragmentAreaSetBinding)this.getBinding()).ivVoice.getTag(), true)) {
            ((FragmentAreaSetBinding)this.getBinding()).ivVoice.setTag(false);
            var2 = this.getActivity();
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.InfoSetActivity");
            ((InfoSetActivity)var2).stopMediaPlayer();
            ((FragmentAreaSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.novoice);
            var3 = ((FragmentAreaSetBinding)this.getBinding()).ivVoice;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.ivVoice");
            ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bg_no_voice", false, false, 6, (Object)null);
         } else {
            ((FragmentAreaSetBinding)this.getBinding()).ivVoice.setTag(true);
            var2 = this.getActivity();
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.InfoSetActivity");
            ((InfoSetActivity)var2).startVoice();
            ((FragmentAreaSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.login_infoset_media);
            var3 = ((FragmentAreaSetBinding)this.getBinding()).ivVoice;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.ivVoice");
            ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bg_media", false, false, 6, (Object)null);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void onDestroy() {
      super.onDestroy();
      CoroutineScope var1 = this.scrop;
      if (var1 != null) {
         CoroutineScopeKt.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

   }

   public void onPause() {
      super.onPause();
      this.stopVoice();
   }

   public final void resetAreaInfo() {
      this.provinceID = ((ProvinceBean)this.options1Items.get(this.mOptions1)).getRegionID();
      this.cityID = ((CityBean)((List)this.options2Items.get(this.mOptions1)).get(this.mOptions2)).getRegionID();
      this.countyID = ((AreaBean)((List)((List)this.options3Items.get(this.mOptions1)).get(this.mOptions2)).get(this.mOptions3)).getRegionID();
      StringBuilder var1 = new StringBuilder();
      var1.append(((ProvinceBean)this.options1Items.get(this.mOptions1)).getRegionName());
      var1.append(((CityBean)((List)this.options2Items.get(this.mOptions1)).get(this.mOptions2)).getRegionName());
      var1.append(((AreaBean)((List)((List)this.options3Items.get(this.mOptions1)).get(this.mOptions2)).get(this.mOptions2)).getRegionName());
      this.areaName = var1.toString();
   }

   public final void setAreaName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.areaName = var1;
   }

   public final void setCityID(int var1) {
      this.cityID = var1;
   }

   public final void setCountyID(int var1) {
      this.countyID = var1;
   }

   public final void setMOptions1(int var1) {
      this.mOptions1 = var1;
   }

   public final void setMOptions2(int var1) {
      this.mOptions2 = var1;
   }

   public final void setMOptions3(int var1) {
      this.mOptions3 = var1;
   }

   public final void setProvinceID(int var1) {
      this.provinceID = var1;
   }

   public final void setScrop(CoroutineScope var1) {
      this.scrop = var1;
   }

   public final void stopVoice() {
      ((FragmentAreaSetBinding)this.getBinding()).ivVoice.setTag(false);
      ((FragmentAreaSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.novoice);
      ImageView var1 = ((FragmentAreaSetBinding)this.getBinding()).ivVoice;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivVoice");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_no_voice", false, false, 6, (Object)null);
   }
}
