package com.tpln.clauncher.activity;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.location.Address;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Build.VERSION;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.clauncher.broadcast.AboutLoginBroadcast;
import com.tpln.clauncher.broadcast.CheckApkInstallReceiver;
import com.tpln.clauncher.broadcast.PowerScreenReceiver;
import com.tpln.clauncher.databinding.ActivityMainBinding;
import com.tpln.clauncher.fragment.ApplicationFragment;
import com.tpln.clauncher.utils.ClockVersionUpdateManager;
import com.tpln.clauncher.utils.LocationUtils;
import com.tpln.clauncher.utils.SougouoemVersionUpdateManager;
import com.tpln.clauncher.viewmodel.HomePageViewModel;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.share.ShareBean;
import com.tpln.core.share.TplnShareUtils;
import com.tpln.core.share.UriQueryUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppInstallUtilsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.core.utils.ThreadManager;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.updateversion.VersionUpdateManager;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.msgpush.utils.FloatWindowManager;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.netty.TpNetty;
import com.tpln.view.theme.ThemeExpandKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Job.DefaultImpls;
import me.jessyan.autosize.AutoSizeCompat;

@Metadata(
   d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u000f\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020\tH\u0016J\n\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020$H\u0016J\b\u0010+\u001a\u00020$H\u0016J\b\u0010,\u001a\u00020$H\u0002J\b\u0010-\u001a\u00020$H\u0016J\b\u0010.\u001a\u00020\u0018H\u0016J\u0010\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u000201H\u0002J\"\u00102\u001a\u00020$2\u0006\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u000106H\u0014J\b\u00107\u001a\u00020$H\u0016J\u0012\u00108\u001a\u00020$2\b\u00109\u001a\u0004\u0018\u00010:H\u0014J\b\u0010;\u001a\u00020$H\u0014J\u0012\u0010<\u001a\u00020$2\b\u0010=\u001a\u0004\u0018\u000106H\u0014J\b\u0010>\u001a\u00020$H\u0014J\b\u0010?\u001a\u00020$H\u0014J\b\u0010@\u001a\u00020\u0018H\u0002J\u0006\u0010A\u001a\u00020$J\u0006\u0010B\u001a\u00020$R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"},
   d2 = {"Lcom/tpln/clauncher/activity/MainActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityMainBinding;", "()V", "CLOCK_PKG", "", "getCLOCK_PKG", "()Ljava/lang/String;", "FLOAT_REQUESTCODE", "", "SOUGOU_PKG", "getSOUGOU_PKG", "aboutLoginBroadcast", "Lcom/tpln/clauncher/broadcast/AboutLoginBroadcast;", "appDataObserver", "com/tpln/clauncher/activity/MainActivity$appDataObserver$1", "Lcom/tpln/clauncher/activity/MainActivity$appDataObserver$1;", "homeViewModel", "Lcom/tpln/clauncher/viewmodel/HomePageViewModel;", "getHomeViewModel", "()Lcom/tpln/clauncher/viewmodel/HomePageViewModel;", "homeViewModel$delegate", "Lkotlin/Lazy;", "isPause", "", "mCheckApkInstallReceiver", "Lcom/tpln/clauncher/broadcast/CheckApkInstallReceiver;", "mPowerScreenReceiver", "Lcom/tpln/clauncher/broadcast/PowerScreenReceiver;", "mUploadHeartBeatJob", "Lkotlinx/coroutines/Job;", "versionManager", "Lcom/tpln/desktop_login/updateversion/VersionUpdateManager;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkAndUploadLocation", "", "checkNettyClient", "closeOtherActivity", "getLayoutId", "getResources", "Landroid/content/res/Resources;", "initData", "initObserve", "initPushMsg", "initView", "isHideActionBar", "isScreenOn", "context", "Landroid/content/Context;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intent", "onPause", "onResume", "shouldToLogin", "updateClock", "updateSougouoem", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public class MainActivity extends DeskTopUiStateActivity<ActivityMainBinding> {
   private final String CLOCK_PKG;
   private final int FLOAT_REQUESTCODE = 1;
   private final String SOUGOU_PKG;
   private AboutLoginBroadcast aboutLoginBroadcast;
   private <undefinedtype> appDataObserver;
   private final Lazy homeViewModel$delegate;
   private boolean isPause;
   private CheckApkInstallReceiver mCheckApkInstallReceiver;
   private PowerScreenReceiver mPowerScreenReceiver;
   private Job mUploadHeartBeatJob;
   private final VersionUpdateManager versionManager;

   // $FF: synthetic method
   public static void $r8$lambda$OdVjO7MIjpPPeKB1cSug8awppx8(Function1 var0, Object var1) {
      initObserve$lambda$11(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$SCJKOMyOrQBpzhn9Ba3nAx2Qf_U/* $FF was: $r8$lambda$SCJKOMyOrQBpzhn9Ba3nAx2Qf-U*/(MainActivity var0, Object var1) {
      initObserve$lambda$12(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$XnXyY8a5rpwisF2KrQXZyCUg_Hs() {
      onPause$lambda$10();
   }

   public MainActivity() {
      ComponentActivity var1 = (ComponentActivity)this;
      Function0 var2 = (Function0)null;
      var2 = (Function0)(new Function0<ViewModelProvider.Factory>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelProvider.Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
         }
      });
      this.homeViewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(HomePageViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = this.$this_viewModels.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "viewModelStore");
            return var1;
         }
      }), var2));
      this.versionManager = new VersionUpdateManager();
      this.CLOCK_PKG = "com.tpln.protection";
      this.SOUGOU_PKG = "com.sohu.inputmethod.sogouoem";
      this.appDataObserver = new ContentObserver(this, new Handler(Looper.getMainLooper())) {
         final MainActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onChange(boolean var1, Uri var2) {
            super.onChange(var1, var2);
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(var2));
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
                     ShareBean var4 = TplnShareUtils.queryData$default(TplnShareUtils.INSTANCE, false, 1, (Object)null);
                     CoroutineContext var6 = (CoroutineContext)Dispatchers.getMain();
                     Function2 var7 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, (Continuation)null) {
                        final ShareBean $bean;
                        int label;

                        {
                           this.$bean = var1;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           return (Continuation)(new <anonymous constructor>(this.$bean, var2));
                        }

                        public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label == 0) {
                              ResultKt.throwOnFailure(var1);
                              TPSKV var2 = TPSKV.INSTANCE;
                              ShareBean var3 = this.$bean;
                              String var4;
                              if (var3 != null) {
                                 var4 = var3.getPwd();
                              } else {
                                 var4 = null;
                              }

                              var2.setPassword(var4);
                              return Unit.INSTANCE;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     });
                     Continuation var5 = (Continuation)this;
                     this.label = 1;
                     if (BuildersKt.withContext(var6, var7, var5) == var3) {
                        return var3;
                     }
                  }

                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }
      };
   }

   private final void checkAndUploadLocation() {
      LocationUtils.Companion.register((Activity)this, 300000L, 0L, (LocationUtils.OnLocationChangeListener)(new LocationUtils.OnLocationChangeListener(this) {
         final MainActivity this$0;

         {
            this.this$0 = var1;
         }

         public void getLastKnownLocation(Location var1) {
         }

         public void onLocationChanged(Location var1) {
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var1, (Continuation)null) {
               final Location $location;
               int label;
               final MainActivity this$0;

               {
                  this.this$0 = var1;
                  this.$location = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.this$0, this.$location, var2));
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
                     LocationUtils.Companion var5 = LocationUtils.Companion;
                     Context var4 = (Context)this.this$0;
                     Location var6 = this.$location;
                     Intrinsics.checkNotNull(var6);
                     Address var9 = var5.getAddress(var4, var6.getLatitude(), this.$location.getLongitude());
                     if (var9 == null) {
                        L.e("防窜货  address is null");
                        return Unit.INSTANCE;
                     }

                     StringBuilder var7 = new StringBuilder();
                     var7.append(": ");
                     var7.append(var9.getAdminArea());
                     var7.append("   ");
                     var7.append(var9.getLocality());
                     var7.append("   ");
                     var7.append(var9.getSubLocality());
                     L.dl("onLocationChanged", var7.toString());
                     CoroutineContext var8 = (CoroutineContext)Dispatchers.getMain();
                     Function2 var11 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var9, (Continuation)null) {
                        final Address $address;
                        int label;
                        final MainActivity this$0;

                        {
                           this.this$0 = var1;
                           this.$address = var2;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           return (Continuation)(new <anonymous constructor>(this.this$0, this.$address, var2));
                        }

                        public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label == 0) {
                              ResultKt.throwOnFailure(var1);
                              HomePageViewModel var2 = this.this$0.getHomeViewModel();
                              String var3;
                              if (TextUtils.isEmpty((CharSequence)this.$address.getAdminArea())) {
                                 var3 = this.$address.getLocality();
                              } else {
                                 var3 = this.$address.getAdminArea();
                              }

                              var2.insertLocationRecord(TuplesKt.to("provinceName", var3), TuplesKt.to("cityName", this.$address.getLocality()), TuplesKt.to("countyName", this.$address.getSubLocality()));
                              return Unit.INSTANCE;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     });
                     Continuation var10 = (Continuation)this;
                     this.label = 1;
                     if (BuildersKt.withContext(var8, var11, var10) == var3) {
                        return var3;
                     }
                  }

                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }

         public void onStatusChanged(String var1, int var2, Bundle var3) {
         }
      }));
   }

   private final void checkNettyClient() {
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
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
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (DelayKt.delay(5000L, var4) == var3) {
                  return var3;
               }
            }

            TpNetty.INSTANCE.checkAndReConnect();
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private final void closeOtherActivity() {
      List var1 = (List)(new ArrayList());
      Iterator var4 = MyUtilsKt.getMActivityList().iterator();

      Activity var3;
      while(var4.hasNext()) {
         var3 = (Activity)var4.next();
         String var2 = var3.getComponentName().getClassName();
         Intrinsics.checkNotNullExpressionValue(var2, "activity.componentName.className");
         if (!StringsKt.contains$default((CharSequence)var2, (CharSequence)"MainActivity", false, 2, (Object)null)) {
            var1.add(new WeakReference(var3));
         }
      }

      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         var3 = (Activity)((WeakReference)var5.next()).get();
         if (var3 != null) {
            var3.finish();
         }
      }

      var1.clear();
   }

   private final HomePageViewModel getHomeViewModel() {
      return (HomePageViewModel)this.homeViewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$11(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$12(MainActivity var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.getHomeViewModel().setUploadLocation(true);
      LocationUtils.Companion.unregister();
   }

   private final void initPushMsg() {
      if (BlackFuncUtil.INSTANCE.getNettyMsgPush()) {
         BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);
                  FloatWindowManager.INSTANCE.initMsgPush("common", 13, 13);
                  return Unit.INSTANCE;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }), 2, (Object)null);
      }
   }

   private final boolean isScreenOn(Context var1) {
      Object var2 = var1.getSystemService("power");
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.os.PowerManager");
      return ((PowerManager)var2).isInteractive();
   }

   private static final void onPause$lambda$10() {
      AppManagerKt.clearSDCard();
      StringBuilder var0 = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append("/tpln/download/apps/");
      FileUtilKt.deleteFileByPath(var0.toString());
   }

   private final boolean shouldToLogin() {
      if (ActivityCompat.checkSelfPermission((Context)this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
         return true;
      } else {
         String var1 = TPSKV.INSTANCE.getToken();
         if (!Intrinsics.areEqual(var1, "") && !Intrinsics.areEqual(var1, "-1")) {
            return !LoginUtils.Companion.checkIsRealLogin();
         } else {
            return true;
         }
      }
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getHomeViewModel();
   }

   public final String getCLOCK_PKG() {
      return this.CLOCK_PKG;
   }

   public int getLayoutId() {
      return 2131492915;
   }

   public Resources getResources() {
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final MainActivity this$0;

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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               AutoSizeCompat.autoConvertDensity(this.this$0.getResources(), 600.0F, true);
               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
      return super.getResources();
   }

   public final String getSOUGOU_PKG() {
      return this.SOUGOU_PKG;
   }

   public void initData() {
   }

   public void initObserve() {
      BaseViewModel var1 = (BaseViewModel)this.getHomeViewModel();
      if (var1.getMData().get("LOCATION_IS_RECORD") != null) {
         var1.getMData().remove("LOCATION_IS_RECORD");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("LOCATION_IS_RECORD", var2);
      LifecycleOwner var4 = (LifecycleOwner)this;
      var2.observe(var4, new MainActivity$$ExternalSyntheticLambda1((Function1)(new Function1<Boolean, Unit>(this) {
         final MainActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Boolean var1) {
            if (!Intrinsics.areEqual(var1, true)) {
               this.this$0.checkAndUploadLocation();
            } else {
               this.this$0.getHomeViewModel().setUploadLocation(true);
            }

         }
      })));
      BaseViewModel var5 = (BaseViewModel)this.getHomeViewModel();
      if (var5.getMData().get("LOCATION_INSERT") != null) {
         var5.getMData().remove("LOCATION_INSERT");
      }

      MutableLiveData var3 = new MutableLiveData();
      ((Map)var5.getMData()).put("LOCATION_INSERT", var3);
      var3.observe(var4, new MainActivity$$ExternalSyntheticLambda0(this));
   }

   public void initView() {
      super.initView();
      LottieAnimationView var1 = ((ActivityMainBinding)this.getBinding()).lottieAnimation;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.lottieAnimation");
      ThemeExpandKt.setCustomImageAndAnimationDelegate(var1, "data.json", "images");
      ((ActivityMainBinding)this.getBinding()).lottieAnimation.playAnimation();
      if (this.shouldToLogin()) {
         LoginUtils.Companion.sendBroadcast();
      }

      this.getSupportFragmentManager().beginTransaction().replace(2131296582, (Fragment)ApplicationFragment.Companion.newInstance()).commit();
   }

   public boolean isHideActionBar() {
      return true;
   }

   protected void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      if (var1 == this.FLOAT_REQUESTCODE) {
         if (VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays((Context)this)) {
            UIExtsKt.toast$default((Activity)this, "拒绝权限将无法正常接收推送消息！", 0, 2, (Object)null);
         } else if (BlackFuncUtil.INSTANCE.getNettyMsgPush()) {
            FloatWindowManager.INSTANCE.showBell();
         }
      }

   }

   public void onBackPressed() {
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      ARouter.getInstance().inject(this);
      MdmUtils.Companion.getINSTANCE().isOnline();
      if (!Intrinsics.areEqual(AppManagerKt.getMetaDataByString("CHANNEL"), "tphw000")) {
         MdmUtils var3 = MdmUtils.Companion.getINSTANCE();
         String var4 = this.getPackageName();
         Application var6 = AppManagerKt.getApplication();
         String var7;
         if (var6 != null) {
            var7 = var6.getString(2131821203);
         } else {
            var7 = null;
         }

         var3.setHomeLauncher(var4, var7);
      }

      this.isPause = false;
      AboutLoginBroadcast var8 = new AboutLoginBroadcast();
      this.aboutLoginBroadcast = var8;
      this.registerReceiver((BroadcastReceiver)var8, new IntentFilter("Broadcast_to_login"));
      CheckApkInstallReceiver var9 = new CheckApkInstallReceiver();
      this.mCheckApkInstallReceiver = var9;
      BroadcastReceiver var15 = (BroadcastReceiver)var9;
      IntentFilter var10 = new IntentFilter();
      var10.addAction("action.BROADCAST_CHECK_APK_INSTALL");
      var10.addAction("action.BROADCAST_INSTALL_APK");
      var10.addAction("action.BROADCAST_DOWNLOAD_APK_RESOURCE");
      Unit var11 = Unit.INSTANCE;
      this.registerReceiver(var15, var10);
      var9 = this.mCheckApkInstallReceiver;
      if (var9 != null) {
         var9.resetDownloadTask((Context)this);
      }

      PowerScreenReceiver var13 = this.mPowerScreenReceiver;
      boolean var2 = true;
      if (var13 != null) {
         var13.unRegister();

         try {
            this.unregisterReceiver((BroadcastReceiver)var13);
         } catch (Exception var5) {
            var5.printStackTrace();
         }

         Job var16 = this.mUploadHeartBeatJob;
         if (var16 != null) {
            DefaultImpls.cancel$default(var16, (CancellationException)null, 1, (Object)null);
         }

         this.mUploadHeartBeatJob = null;
         this.mPowerScreenReceiver = null;
      }

      var13 = new PowerScreenReceiver();
      this.mPowerScreenReceiver = var13;
      BroadcastReceiver var12 = (BroadcastReceiver)var13;
      var10 = new IntentFilter();
      var10.addAction("android.intent.action.SCREEN_OFF");
      var10.addAction("android.intent.action.SCREEN_ON");
      Unit var18 = Unit.INSTANCE;
      this.registerReceiver(var12, var10);
      Context var19 = (Context)this;
      StringBuilder var17;
      if (this.isScreenOn(var19)) {
         PowerScreenReceiver var14 = this.mPowerScreenReceiver;
         if (var14 == null || var14.uploadHeartBeatJobIsActive()) {
            var2 = false;
         }

         if (var2) {
            this.mUploadHeartBeatJob = BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
               private Object L$0;
               int label;
               final MainActivity this$0;

               {
                  this.this$0 = var1;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  Function2 var3 = new <anonymous constructor>(this.this$0, var2);
                  var3.L$0 = var1;
                  return (Continuation)var3;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  CoroutineScope var8;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     CoroutineScope var5 = (CoroutineScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var8 = var5;
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var8 = (CoroutineScope)this.L$0;
                  }

                  while(CoroutineScopeKt.isActive(var8)) {
                     PowerScreenReceiver var7 = this.this$0.mPowerScreenReceiver;
                     if (var7 != null) {
                        var7.addScreenStatesListener((Function1)(new Function1<String, Unit>(this.this$0, var7) {
                           final PowerScreenReceiver $it;
                           final MainActivity this$0;

                           {
                              this.this$0 = var1;
                              this.$it = var2;
                           }

                           public final void invoke(String var1) {
                              Intrinsics.checkNotNullParameter(var1, "screenState");
                              if (Intrinsics.areEqual(var1, PowerScreenReceiver.ScreenStates.SCREEN_OFF.getValue())) {
                                 StringBuilder var2 = new StringBuilder();
                                 var2.append("heartbeat upload uploadHeartBeatJob=");
                                 var2.append(this.this$0.mUploadHeartBeatJob);
                                 var2.append(" cancel on isScreenOn");
                                 L.d(var2.toString());
                                 this.$it.removeScreenStatesListener();
                                 Job var3 = this.this$0.mUploadHeartBeatJob;
                                 if (var3 != null) {
                                    DefaultImpls.cancel$default(var3, (CancellationException)null, 1, (Object)null);
                                 }

                                 this.this$0.mUploadHeartBeatJob = null;
                              }

                           }
                        }));
                        var7.uploadHeartBeat(PowerScreenReceiver.ScreenStates.SCREEN_ON.getValue());
                        long var3 = var7.getMUploadHeartTime();
                        this.L$0 = var8;
                        this.label = 1;
                        if (DelayKt.delay(var3, this) == var6) {
                           return var6;
                        }
                     }
                  }

                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
            var17 = new StringBuilder();
            var17.append("heartbeat upload uploadHeartBeatJob=");
            var17.append(this.mUploadHeartBeatJob);
            var17.append(" create on isScreenOn");
            L.d(var17.toString());
         }
      }

      this.closeOtherActivity();
      if (VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(var19)) {
         var17 = new StringBuilder();
         var17.append("package:");
         var17.append(this.getPackageName());
         this.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse(var17.toString())), this.FLOAT_REQUESTCODE);
      }

      this.getContentResolver().registerContentObserver(UriQueryUtils.INSTANCE.getSelfUri(var19), false, (ContentObserver)this.appDataObserver);
      this.initPushMsg();
   }

   protected void onDestroy() {
      super.onDestroy();
      FloatWindowManager.INSTANCE.onDestroy();
      this.versionManager.dismissDialog();

      label56: {
         Exception var10000;
         label60: {
            AboutLoginBroadcast var1;
            boolean var10001;
            try {
               var1 = this.aboutLoginBroadcast;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label60;
            }

            if (var1 != null) {
               try {
                  this.unregisterReceiver((BroadcastReceiver)var1);
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label60;
               }
            }

            CheckApkInstallReceiver var9;
            try {
               var9 = this.mCheckApkInstallReceiver;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label60;
            }

            if (var9 != null) {
               try {
                  var9.unRegister((Context)this);
                  this.unregisterReceiver((BroadcastReceiver)var9);
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label60;
               }
            }

            PowerScreenReceiver var10;
            try {
               var10 = this.mPowerScreenReceiver;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label60;
            }

            if (var10 == null) {
               break label56;
            }

            try {
               var10.unRegister();
               this.unregisterReceiver((BroadcastReceiver)var10);
               this.mPowerScreenReceiver = null;
               break label56;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var11 = var10000;
         var11.printStackTrace();
      }

      Job var12 = this.mUploadHeartBeatJob;
      if (var12 != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("heartbeat upload uploadHeartBeatJob=");
         var2.append(this.mUploadHeartBeatJob);
         var2.append(" cancel on  onDestroy");
         L.d(var2.toString());
         DefaultImpls.cancel$default(var12, (CancellationException)null, 1, (Object)null);
         this.mUploadHeartBeatJob = null;
      }

      this.getContentResolver().unregisterContentObserver((ContentObserver)this.appDataObserver);
   }

   protected void onNewIntent(Intent var1) {
      super.onNewIntent(var1);
      boolean var4 = this.isFinishing();
      boolean var3 = false;
      if (!var4) {
         this.isPause = false;
         if (this.shouldToLogin()) {
            LoginUtils.Companion.sendBroadcast();
         }
      }

      this.versionManager.dismissDialog();
      boolean var2 = var3;
      if (var1 != null) {
         Bundle var5 = var1.getExtras();
         var2 = var3;
         if (var5 != null) {
            var2 = var3;
            if (var5.containsKey("appRestart")) {
               var2 = true;
            }
         }
      }

      if (var2 && var1 != null) {
         Bundle var6 = var1.getExtras();
         if (var6 != null && var6.getBoolean("appRestart")) {
            LoginUtils.Companion.sendBroadcast();
         }
      }

   }

   protected void onPause() {
      super.onPause();
      ((ActivityMainBinding)this.getBinding()).lottieAnimation.pauseAnimation();
      this.isPause = true;
      if (!this.isScreenOn((Context)this) && !DateUtil.INSTANCE.isSameDay("clear_sdcard") && Environment.getExternalStorageDirectory().getFreeSpace() / (long)1024 < 3145728L) {
         ThreadManager.Companion.getINSTANCE().setRatExecutors(MainActivity$$ExternalSyntheticLambda2.INSTANCE, 5000);
      }

   }

   protected void onResume() {
      super.onResume();
      ((ActivityMainBinding)this.getBinding()).lottieAnimation.resumeAnimation();
      String var1 = TPSKV.INSTANCE.getToken();
      if (!Intrinsics.areEqual(var1, "") && !Intrinsics.areEqual(var1, "-1")) {
         VersionUpdateManager.checkVersion$default(this.versionManager, (Context)this, (String)null, (Function1)null, 6, (Object)null);
         this.updateClock();
      }

      if (this.isPause && this.shouldToLogin()) {
         LoginUtils.Companion.sendBroadcast();
      }

      if (!this.getHomeViewModel().isUploadLocation()) {
         this.getHomeViewModel().locationIsRecord();
      }

      this.checkNettyClient();
   }

   public final void updateClock() {
      String var5 = "";

      Exception var10000;
      label54: {
         boolean var3;
         boolean var10001;
         try {
            var3 = AppInstallUtilsKt.isInstallApkByName(this.CLOCK_PKG, (Context)this);
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label54;
         }

         byte var2 = 0;
         String var4 = var5;
         int var1 = var2;
         if (var3) {
            Application var6;
            try {
               var6 = AppManagerKt.getApplication();
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label54;
            }

            var4 = var5;
            var1 = var2;
            if (var6 != null) {
               PackageManager var15;
               try {
                  var15 = var6.getPackageManager();
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label54;
               }

               var4 = var5;
               var1 = var2;
               if (var15 != null) {
                  PackageInfo var16;
                  try {
                     var16 = var15.getPackageInfo(this.CLOCK_PKG, 0);
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label54;
                  }

                  var4 = var5;
                  var1 = var2;
                  if (var16 != null) {
                     try {
                        var1 = var16.versionCode;
                        var4 = var16.versionName;
                        Intrinsics.checkNotNullExpressionValue(var4, "packageinfo.versionName");
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label54;
                     }
                  }
               }
            }
         }

         try {
            ClockVersionUpdateManager var13 = new ClockVersionUpdateManager();
            var13.checkVersion(var1, var4);
            return;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      Exception var14 = var10000;
      var14.printStackTrace();
   }

   public final void updateSougouoem() {
      String var5 = "";

      Exception var10000;
      label54: {
         boolean var3;
         boolean var10001;
         try {
            var3 = AppInstallUtilsKt.isInstallApkByName(this.SOUGOU_PKG, (Context)this);
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label54;
         }

         byte var2 = 0;
         String var4 = var5;
         int var1 = var2;
         if (var3) {
            Application var6;
            try {
               var6 = AppManagerKt.getApplication();
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label54;
            }

            var4 = var5;
            var1 = var2;
            if (var6 != null) {
               PackageManager var15;
               try {
                  var15 = var6.getPackageManager();
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label54;
               }

               var4 = var5;
               var1 = var2;
               if (var15 != null) {
                  PackageInfo var16;
                  try {
                     var16 = var15.getPackageInfo(this.SOUGOU_PKG, 0);
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label54;
                  }

                  var4 = var5;
                  var1 = var2;
                  if (var16 != null) {
                     try {
                        var1 = var16.versionCode;
                        var4 = var16.versionName;
                        Intrinsics.checkNotNullExpressionValue(var4, "packageinfo.versionName");
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label54;
                     }
                  }
               }
            }
         }

         try {
            SougouoemVersionUpdateManager var13 = new SougouoemVersionUpdateManager();
            var13.checkVersion(var1, var4);
            return;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      Exception var14 = var10000;
      var14.printStackTrace();
   }
}
