package com.tpln.clauncher.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.android.deskclock.Callback;
import com.android.deskclock.provider.Alarm;
import com.android.deskclock.provider.Ringtone;
import com.android.deskclock.provider.Weekdays;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.activity.AddDailyPlanActivity;
import com.tpln.clauncher.activity.AddWeekPlanActivity;
import com.tpln.clauncher.activity.PersonCenterActivity;
import com.tpln.clauncher.activity.PlanHomeActivity;
import com.tpln.clauncher.bean.AllSubjectsCompletionBean;
import com.tpln.clauncher.bean.ChineseCompletionBean;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.bean.EnglishCompletionBean;
import com.tpln.clauncher.bean.EnterIReadingModel;
import com.tpln.clauncher.bean.GuideShowBean;
import com.tpln.clauncher.bean.PayInfoBean;
import com.tpln.clauncher.bean.PlanWarehouseBean;
import com.tpln.clauncher.bean.PlanWarehousePermissionsBean;
import com.tpln.clauncher.bean.ShowType;
import com.tpln.clauncher.bean.SubjectTypeEnum;
import com.tpln.clauncher.bean.WeekPlanProductInfoVo;
import com.tpln.clauncher.broadcast.AboutLoginBroadcast;
import com.tpln.clauncher.databinding.FragmentApplicationBinding;
import com.tpln.clauncher.databinding.LayoutAppItemAllBinding;
import com.tpln.clauncher.databinding.MainItemDailyPlanBinding;
import com.tpln.clauncher.dialog.CommentMessageDialog;
import com.tpln.clauncher.dialog.ConfirmWeekPlantDialog;
import com.tpln.clauncher.notification.LauncherNotificationService;
import com.tpln.clauncher.utils.CheckAppKt;
import com.tpln.clauncher.utils.CommonCheckAppFragment;
import com.tpln.clauncher.utils.ProcessUtils;
import com.tpln.clauncher.utils.SilentInstallVersionUpdateManager;
import com.tpln.clauncher.utils.UtilKt;
import com.tpln.clauncher.viewmodel.AddDailyPlanViewModel;
import com.tpln.clauncher.viewmodel.HomePageViewModel;
import com.tpln.core.exts.FragmentKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.router.provider.ConnectionCallback;
import com.tpln.core.share.AppInfo;
import com.tpln.core.share.TplnShareUtils;
import com.tpln.core.storage.SPType;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppInstallUtilsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.GlideHelper;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.glidetransform.RoundDirection;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.desktop_login.bean.ApplicationItem;
import com.tpln.desktop_login.bean.FunctionSwitchBean;
import com.tpln.desktop_login.update.VersionUpdateApplicationManager;
import com.tpln.desktop_login.updateversion.VersionUpdateManager;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.desktop_login.utils.DeskTopUtils;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.desktop_login.view.EnPrimaryPayRenewalDialog;
import com.tpln.desktop_login.view.PayRenewalDialog;
import com.tpln.msgpush.entity.MsgClickEntity;
import com.tpln.msgpush.utils.FloatWindowManager;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.sensors.SensorType;
import com.tpln.sensors.SensorUtilsKt;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.binding.ImageViewKt;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;
import com.tpln.view.widget.iv.round.RoundImageView;
import com.tpln.webview.builder.WebBuilder;
import com.tpln.webview.builder.WebType;
import io.sentry.Sentry;
import io.sentry.protocol.User;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import me.jessyan.autosize.AutoSizeCompat;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0092\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0092\u0001\u0093\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u000f2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010G\u001a\u00020DH\u0002J`\u0010H\u001a\u00020D2\u0006\u0010I\u001a\u00020)2\u0006\u0010J\u001a\u0002062\u0006\u0010K\u001a\u00020\u00052\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\"2\u0006\u0010P\u001a\u00020\"2\u0006\u0010Q\u001a\u00020\"2\u0006\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u0005H\u0002J\u0010\u0010U\u001a\u00020D2\u0006\u0010E\u001a\u00020\u000fH\u0002J\b\u0010V\u001a\u00020DH\u0002J,\u0010W\u001a\u00020D2\b\u0010F\u001a\u0004\u0018\u00010\u00052\u0006\u0010X\u001a\u00020\"2\u0006\u0010Y\u001a\u00020\u00052\b\b\u0002\u0010Z\u001a\u00020\u0005H\u0002J\b\u0010[\u001a\u00020\\H\u0016J\u0018\u0010]\u001a\u0002062\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020_H\u0002J\u0010\u0010a\u001a\u0002062\u0006\u0010b\u001a\u00020\"H\u0002J\b\u0010c\u001a\u00020DH\u0016J\u0006\u0010d\u001a\u00020DJ8\u0010e\u001a\u00020D2\u0006\u0010f\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u00052\u0006\u0010h\u001a\u00020\u00052\u0006\u0010i\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\"H\u0002J\u0006\u0010k\u001a\u00020DJ\b\u0010l\u001a\u00020\"H\u0016J\b\u0010m\u001a\u00020\"H\u0016J\u0010\u0010n\u001a\u00020D2\u0006\u0010o\u001a\u00020pH\u0002J\b\u0010q\u001a\u00020DH\u0016J\b\u0010r\u001a\u00020DH\u0016J\b\u0010s\u001a\u00020DH\u0016J\u0006\u0010t\u001a\u00020\u0014J\u0012\u0010u\u001a\u00020D2\b\u0010v\u001a\u0004\u0018\u00010wH\u0016J\b\u0010x\u001a\u00020DH\u0017J\u001c\u0010y\u001a\u00020D2\u0006\u0010E\u001a\u00020\u000f2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010z\u001a\u00020DH\u0017J\b\u0010{\u001a\u00020DH\u0016J\u001c\u0010|\u001a\u00020D2\u0006\u0010E\u001a\u00020\u000f2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010}\u001a\u00020D2\u0006\u0010~\u001a\u00020\"J\b\u0010\u007f\u001a\u00020DH\u0016J\u0018\u0010\u0080\u0001\u001a\u00020D2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0002J\u0013\u0010\u0082\u0001\u001a\u00020D2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0002J\u001c\u0010\u0085\u0001\u001a\u00020D2\u0006\u0010Y\u001a\u0002062\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005H\u0016J\t\u0010\u0087\u0001\u001a\u00020DH\u0002J#\u0010\u0088\u0001\u001a\u00020D2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\"2\u0007\u0010\u0089\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0003\u0010\u008a\u0001J\t\u0010\u008b\u0001\u001a\u00020\u0014H\u0002J\u0012\u0010\u008c\u0001\u001a\u00020\"2\u0007\u0010\u008d\u0001\u001a\u00020\u0005H\u0002J\u0019\u0010\u008e\u0001\u001a\u00020D2\u000e\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010\u0011H\u0002J\t\u0010\u0090\u0001\u001a\u00020DH\u0002J\t\u0010\u0091\u0001\u001a\u00020DH\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010 \u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\"02X\u0082\u0004¢\u0006\u0004\n\u0002\u00103R\u0016\u00104\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0094\u0001"},
   d2 = {"Lcom/tpln/clauncher/fragment/ApplicationFragment;", "Lcom/tpln/clauncher/utils/CommonCheckAppFragment;", "Lcom/tpln/clauncher/databinding/FragmentApplicationBinding;", "()V", "RECEIVER_CHINESE_ACTION", "", "getRECEIVER_CHINESE_ACTION", "()Ljava/lang/String;", "addDailyPlanViewModel", "Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "getAddDailyPlanViewModel", "()Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "addDailyPlanViewModel$delegate", "Lkotlin/Lazy;", "currentItem", "Lcom/tpln/desktop_login/bean/ApplicationItem;", "guideJsonList", "", "guideShowEndState", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "guideShowList", "", "Lcom/tpln/clauncher/bean/GuideShowBean;", "haveDailyPlan", "haveDailyPlanGuide", "homeViewModel", "Lcom/tpln/clauncher/viewmodel/HomePageViewModel;", "getHomeViewModel", "()Lcom/tpln/clauncher/viewmodel/HomePageViewModel;", "homeViewModel$delegate", "isClickPersonalState", "mCurrentSilentInstallationTimes", "", "mInstallationList", "mPayBusinessTypeKey", "mPayBusinessTypeValue", "mPayProductKey", "mPayProductType", "mProvider", "Lcom/tpln/crossprocess/ClockProvider;", "mReceiver", "Landroid/content/BroadcastReceiver;", "getMReceiver", "()Landroid/content/BroadcastReceiver;", "setMReceiver", "(Landroid/content/BroadcastReceiver;)V", "mRenewPopupState", "mSilentInstallVersionTypeList", "", "[Ljava/lang/Integer;", "mSilentInstallationList", "mSilentInstallationMaxFlushedTimes", "", "mSilentInstallationMaxTimes", "mSilentInstallationMaxTimesEnable", "nextPoint", "openChineseReceiver", "Lcom/tpln/clauncher/fragment/ApplicationFragment$OpenChineseReceiver;", "showGuideViewRun", "tempAlarmList", "Lcom/android/deskclock/provider/Alarm;", "timer", "Ljava/util/Timer;", "versionManager", "Lcom/tpln/desktop_login/update/VersionUpdateApplicationManager;", "aboutAppClick", "", "applicationItem", "pushData", "aboutChineseReceiver", "addClock", "provider", "alarmId", "name", "weekdays", "Lcom/android/deskclock/provider/Weekdays;", "time", "ringtoneId", "alarmType", "length", "dailyTimes", "content", "icon", "addInstallItem", "applyTheme", "bindTrack", "type", "code", "reason", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "calculateDaysDifference", "startDate", "Ljava/util/Date;", "endDate", "calculateInstallTimes", "appSize", "checkChinese", "dismissApplicationDownDialog", "downLoadAndSilentInstall", "packageName", "downloadPath", "checkCode", "versionCode", "silentInstallationMaxTimes", "getAppData", "getErrorIcon", "getLayoutId", "hideToolTipText", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "initData", "initObserve", "initView", "isShowApplicationDownDialog", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onItemClick", "onResume", "onStop", "openApp", "openChineseHere", "sendOpen", "openNewChinese", "paymentDialog", "list", "setSeekBarProgressDrawable", "seekBar", "Landroid/widget/SeekBar;", "showError", "message", "showGuideView", "showLoading", "isShowDialog", "(Ljava/lang/Integer;Z)V", "showTabWeek", "timeToInt", "timeStr", "toDealWithAlarms", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "updateDailyPlanList", "updateWeekPlantView", "Companion", "OpenChineseReceiver", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ApplicationFragment extends CommonCheckAppFragment<FragmentApplicationBinding> {
   private static final String APP_NAME = "app";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final String RECEIVER_CHINESE_ACTION;
   private final Lazy addDailyPlanViewModel$delegate;
   private ApplicationItem currentItem;
   private List<String> guideJsonList;
   private MutableLiveData<Boolean> guideShowEndState;
   private List<GuideShowBean> guideShowList;
   private boolean haveDailyPlan;
   private boolean haveDailyPlanGuide;
   private final Lazy homeViewModel$delegate;
   private boolean isClickPersonalState;
   private int mCurrentSilentInstallationTimes;
   private List<ApplicationItem> mInstallationList;
   private final String mPayBusinessTypeKey;
   private final String mPayBusinessTypeValue;
   private final String mPayProductKey;
   private String mPayProductType;
   private ClockProvider mProvider = (ClockProvider)ARouter.getInstance().navigation(ClockProvider.class);
   private BroadcastReceiver mReceiver;
   private boolean mRenewPopupState;
   private final Integer[] mSilentInstallVersionTypeList;
   private List<ApplicationItem> mSilentInstallationList;
   private long mSilentInstallationMaxFlushedTimes;
   private final int mSilentInstallationMaxTimes;
   private final boolean mSilentInstallationMaxTimesEnable;
   private int nextPoint;
   private OpenChineseReceiver openChineseReceiver;
   private boolean showGuideViewRun;
   private List<Alarm> tempAlarmList;
   private Timer timer;
   private VersionUpdateApplicationManager versionManager;

   // $FF: synthetic method
   public static void $r8$lambda$0lxIXF70tdr3kglXE6qYjdz42P4(Function1 var0, Object var1) {
      initObserve$lambda$26(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$4QQj1nuKk5_LbX1XIBFqcM1LAGA/* $FF was: $r8$lambda$4QQj1nuKk5-LbX1XIBFqcM1LAGA*/(Function1 var0, Object var1) {
      initObserve$lambda$24(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$HjXcQmLVbnUiAXITG8GQYLfz7JU(Function1 var0, Object var1) {
      initObserve$lambda$27(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$QFbJzx9EV_Q69BkiajdSo1wZ2zU(Function1 var0, Object var1) {
      initObserve$lambda$28(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$QvFmcZH7ViyK17CPbyJlr27U8bw(Function1 var0, Object var1) {
      initObserve$lambda$30(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$Rq9lJBLy8zxne8UqImWTXN9w0fo(Function1 var0, Object var1) {
      initObserve$lambda$29(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$VLz3ySrQtYfBRS4usG6LSb2Brg4(Function1 var0, Object var1) {
      initObserve$lambda$20(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$Xsax7ExHbHc7vz4hbpJSMdpfWmk(Function1 var0, Object var1) {
      initObserve$lambda$23(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ZfXw82aTCf4zH_aDSH5JCZRQte8(Function1 var0, Object var1) {
      initObserve$lambda$21(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$kex_HdT5WGTApxDHt9xkhJVspm0(Function1 var0, Object var1) {
      initObserve$lambda$22(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$tyU6RboIjCG4nyMAfw59aubKOPQ(Function1 var0, Object var1) {
      initObserve$lambda$25(var0, var1);
   }

   public ApplicationFragment() {
      Fragment var1 = (Fragment)this;
      Function0 var3 = (Function0)(new Function0<Fragment>(var1) {
         final Fragment $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final Fragment invoke() {
            return this.$this_viewModels;
         }
      });
      Function0 var2 = (Function0)null;
      this.homeViewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(var1, Reflection.getOrCreateKotlinClass(HomePageViewModel.class), (Function0)(new Function0<ViewModelStore>(var3) {
         final Function0 $ownerProducer;

         public {
            this.$ownerProducer = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = ((ViewModelStoreOwner)this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "ownerProducer().viewModelStore");
            return var1;
         }
      }), (Function0)null);
      var2 = (Function0)(new Function0<Fragment>(var1) {
         final Fragment $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final Fragment invoke() {
            return this.$this_viewModels;
         }
      });
      this.addDailyPlanViewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(var1, Reflection.getOrCreateKotlinClass(AddDailyPlanViewModel.class), (Function0)(new Function0<ViewModelStore>(var2) {
         final Function0 $ownerProducer;

         public {
            this.$ownerProducer = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = ((ViewModelStoreOwner)this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "ownerProducer().viewModelStore");
            return var1;
         }
      }), (Function0)null);
      this.versionManager = new VersionUpdateApplicationManager();
      this.nextPoint = -1;
      this.tempAlarmList = (List)(new ArrayList());
      this.guideJsonList = CollectionsKt.listOf(new String[]{"01.json", "06.json", "flash_letter_guide.json", "week_new.json", "week_all_done_once.json", "week_left_done.json", "week_right_done.json", "week_day_new.json", "week_comment.json"});
      this.mPayProductKey = "product";
      this.mPayBusinessTypeKey = "businessType";
      this.mPayBusinessTypeValue = "desk";
      this.mSilentInstallationMaxTimes = 3;
      this.mSilentInstallationMaxFlushedTimes = 10000L;
      this.mCurrentSilentInstallationTimes = 1;
      this.mSilentInstallVersionTypeList = new Integer[]{9};
      this.guideShowList = (List)(new ArrayList());
      this.guideShowEndState = new MutableLiveData(false);
      this.mReceiver = (BroadcastReceiver)(new BroadcastReceiver(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onReceive(Context var1, Intent var2) {
            String var3;
            if (var2 != null) {
               var3 = var2.getAction();
            } else {
               var3 = null;
            }

            if (Intrinsics.areEqual(var3, "android.intent.action.PACKAGE_ADDED")) {
               Uri var4 = var2.getData();
               if (var4 != null) {
                  var3 = var4.getSchemeSpecificPart();
                  if (var3 != null) {
                     FragmentActivity var5 = this.this$0.getActivity();
                     if (var5 != null) {
                        Intrinsics.checkNotNullExpressionValue(var5, "activity");
                        LifecycleCoroutineScope var6 = LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)var5);
                        if (var6 != null) {
                           BuildersKt.launch$default((CoroutineScope)var6, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var3, (Continuation)null) {
                              final String $packageName;
                              int label;

                              {
                                 this.$packageName = var1;
                              }

                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 return (Continuation)(new <anonymous constructor>(this.$packageName, var2));
                              }

                              public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                 return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                              }

                              public final Object invokeSuspend(Object var1) {
                                 IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 if (this.label == 0) {
                                    ResultKt.throwOnFailure(var1);
                                    StringBuilder var2 = new StringBuilder();
                                    var2.append(VersionUpdateManager.Companion.getDownloadAppsDir());
                                    var2.append(this.$packageName);
                                    FileUtilKt.deleteFileByPath(var2.toString());
                                    return Unit.INSTANCE;
                                 } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }
                              }
                           }), 2, (Object)null);
                        }
                     }
                  }
               }
            }

         }
      });
      this.RECEIVER_CHINESE_ACTION = "CHINESE_RECEIVER_OPEN";
   }

   private final void aboutAppClick(ApplicationItem var1, String var2) {
      if (!this.isClickPersonalState) {
         Context var3 = this.getContext();
         if (var3 != null && !ProcessUtils.Companion.actionHasPower(var1, var3, (Function1)(new Function1<String, Unit>(this) {
            final ApplicationFragment this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(String var1) {
               this.this$0.mPayProductType = var1;
               this.this$0.getHomeViewModel().getPayInfo();
            }
         }))) {
            this.bindTrack(var2, 2, "143969921094294351392", "用户无权限");
         } else {
            this.currentItem = var1;
            if (var1.getVersionType() == 102) {
               this.getHomeViewModel().checkEnglishPower();
            } else if (StringsKt.equals(var1.getPackageName(), "com.tpln.ichinese", true) && TPSKV.INSTANCE.getPrimaryApp() == 1) {
               this.getHomeViewModel().getAppStatus();
            } else if (StringsKt.equals(var1.getPackageName(), "com.tpln.flashletter", true)) {
               this.getHomeViewModel().checkFlashLetterPower();
            } else {
               this.openApp(var1, var2);
            }

         }
      }
   }

   // $FF: synthetic method
   static void aboutAppClick$default(ApplicationFragment var0, ApplicationItem var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.aboutAppClick(var1, var2);
   }

   private final void aboutChineseReceiver() {
      this.openChineseReceiver = new OpenChineseReceiver(new WeakReference(this));
      IntentFilter var2 = new IntentFilter(this.RECEIVER_CHINESE_ACTION);
      FragmentActivity var1 = this.getActivity();
      if (var1 != null) {
         var1.registerReceiver((BroadcastReceiver)this.openChineseReceiver, var2);
      }

   }

   private final void addClock(ClockProvider var1, long var2, String var4, Weekdays var5, String var6, int var7, int var8, int var9, String var10, String var11, String var12) {
      Calendar var17 = Calendar.getInstance();
      int var14 = -1;

      int var13;
      label94: {
         try {
            SimpleDateFormat var16 = new SimpleDateFormat("HH:mm");
            var17.setTime(var16.parse(var6));
            var13 = var17.get(11);
         } catch (Exception var19) {
            var13 = -1;
            break label94;
         }

         int var15;
         try {
            var15 = var17.get(12);
         } catch (Exception var18) {
            break label94;
         }

         var14 = var15;
      }

      if (var13 >= 0 && var14 >= 0) {
         Alarm var31 = new Alarm(var13, var14);
         var31.id = var2;
         var31.label = var4;
         var31.type = var8;
         var31.enabled = true;
         var31.daysOfWeek = var5;
         var31.snoozeLength = var9;
         var31.dailyTime = var10;
         var31.dailyContent = var11;
         var31.dailyIcon = var12;
         List var21 = var1.getRingtone();
         if (((Collection)var21).isEmpty() ^ true) {
            Iterator var23 = ((Iterable)var21).iterator();

            Object var22;
            boolean var29;
            do {
               if (!var23.hasNext()) {
                  var22 = null;
                  break;
               }

               var22 = var23.next();
               if (((Ringtone)var22).getId() == var7) {
                  var29 = true;
               } else {
                  var29 = false;
               }
            } while(!var29);

            String var26;
            label71: {
               Ringtone var24 = (Ringtone)var22;
               if (var24 != null) {
                  var6 = var24.getUri();
                  var26 = var6;
                  if (var6 != null) {
                     break label71;
                  }
               }

               var26 = "";
            }

            var31.alert = Uri.parse(var26);
         }

         ApplicationFragment var28 = (ApplicationFragment)this;
         var21 = this.getHomeViewModel().getAlarmList();
         Intrinsics.checkNotNullExpressionValue(var21, "homeViewModel.alarmList");
         Iterator var30 = ((Iterable)var21).iterator();

         byte var27;
         while(true) {
            if (!var30.hasNext()) {
               var27 = 1;
               break;
            }

            Alarm var25 = (Alarm)var30.next();
            if (var25.id == var31.id) {
               if (Intrinsics.areEqual(var25.label, var31.label) && Intrinsics.areEqual(var25.alert, var31.alert) && var25.snoozeLength == var31.snoozeLength && var25.hour == var31.hour && var25.minutes == var31.minutes) {
                  var27 = 3;
                  break;
               }

               var27 = 2;
               break;
            }
         }

         StringBuilder var20;
         if (var27 != 1) {
            if (var27 != 2) {
               var20 = new StringBuilder();
               var20.append("闹钟数据已经存在");
               var20.append(var4);
               Log.d("闹钟提示:", var20.toString());
            } else {
               var1.updateAlarm(var31, 0);
               var20 = new StringBuilder();
               var20.append("更新闹钟成功 ");
               var20.append(var4);
               Log.d("闹钟提示:", var20.toString());
            }
         } else {
            var1.addAlarm(var31, 0);
            var20 = new StringBuilder();
            var20.append("插入闹钟成功 ");
            var20.append(var4);
            Log.d("闹钟提示:", var20.toString());
         }

         this.tempAlarmList.add(var31);
      }

   }

   private final void addInstallItem(ApplicationItem var1) {
      List var2 = this.mInstallationList;
      if (var2 != null) {
         var2.add(var1);
      }

      List var6 = this.mInstallationList;
      var2 = null;
      if (var6 != null) {
         Iterable var4 = (Iterable)var6;
         HashSet var7 = new HashSet();
         ArrayList var3 = new ArrayList();
         Iterator var5 = var4.iterator();

         while(var5.hasNext()) {
            Object var9 = var5.next();
            if (var7.add(((ApplicationItem)var9).getId())) {
               var3.add(var9);
            }
         }

         var6 = CollectionsKt.toMutableList((Collection)((List)var3));
      } else {
         var6 = null;
      }

      this.mInstallationList = var6;
      BaseRVSimpleAdapter var8 = this.getHomeViewModel().getAdapter();
      if (var8 != null) {
         List var10 = this.mInstallationList;
         var6 = var2;
         if (var10 != null) {
            var6 = CollectionsKt.sortedWith((Iterable)var10, (Comparator)(new Comparator() {
               public final int compare(T var1, T var2) {
                  return ComparisonsKt.compareValues((Comparable)((ApplicationItem)var1).getSort(), (Comparable)((ApplicationItem)var2).getSort());
               }
            }));
         }

         var8.setData(var6);
      }

   }

   private final void applyTheme() {
      ImageView var1 = ((FragmentApplicationBinding)this.getBinding()).imgHeaderBg;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.imgHeaderBg");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_bg_header", false, false, 6, (Object)null);
      TextView var3 = ((FragmentApplicationBinding)this.getBinding()).tvUserName;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvUserName");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_label");
      Context var4 = this.getContext();
      if (var4 != null) {
         Drawable var2 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var4, "theme_personal_launcher_timer_select_icon");
         if (var2 != null) {
            ((FragmentApplicationBinding)this.getBinding()).tvUserName.setCompoundDrawablesWithIntrinsicBounds((Drawable)null, (Drawable)null, var2, (Drawable)null);
         }

         var2 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var4, "theme_home_main_ic_newadd");
         if (var2 != null) {
            ((FragmentApplicationBinding)this.getBinding()).tvAdd.setCompoundDrawablesWithIntrinsicBounds((Drawable)null, (Drawable)null, var2, (Drawable)null);
         }

         Drawable var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var4, "theme_home_main_ic_newadd");
         if (var5 != null) {
            ((FragmentApplicationBinding)this.getBinding()).tvReCreate.setCompoundDrawablesWithIntrinsicBounds((Drawable)null, (Drawable)null, var5, (Drawable)null);
         }
      }

      ConstraintLayout var6 = ((FragmentApplicationBinding)this.getBinding()).clPlan;
      Intrinsics.checkNotNullExpressionValue(var6, "binding.clPlan");
      ThemeExpandKt.setViewThemeIcon$default((View)var6, "theme_home_launcher_bg_home_plant", false, false, 6, (Object)null);
      var1 = ((FragmentApplicationBinding)this.getBinding()).clPlanAdd;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.clPlanAdd");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_icon_home_plant", false, false, 4, (Object)null);
      var3 = ((FragmentApplicationBinding)this.getBinding()).tvAdd;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvAdd");
      ThemeExpandKt.setViewThemeDrawableColor((View)var3, "theme_common_color_line", "theme_common_color_btn_bg_border", 2.0F);
      View var7 = ((FragmentApplicationBinding)this.getBinding()).divider;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.divider");
      ThemeExpandKt.setViewThemeColor(var7, "theme_common_color_btn_bg_border");
      var3 = ((FragmentApplicationBinding)this.getBinding()).tvCommented;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvCommented");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_home_launcher_bg_comment", false, false, 6, (Object)null);
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivCommentedModify;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivCommentedModify");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "launcher_bg_week_plant_fix_status", false, false, 6, (Object)null);
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivWeekPlan;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivWeekPlan");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_bg_home_plant_week", false, false, 6, (Object)null);
      var7 = ((FragmentApplicationBinding)this.getBinding()).vTag;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.vTag");
      ThemeExpandKt.setViewThemeColor(var7, "theme_common_color_line");
      var7 = ((FragmentApplicationBinding)this.getBinding()).vLine;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.vLine");
      ThemeExpandKt.setViewThemeColor(var7, "theme_common_color_line_spilt");
      var3 = ((FragmentApplicationBinding)this.getBinding()).tvWeekCountDown;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvWeekCountDown");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_line_spilt", (String)null, 0.0F, 4, (Object)null);
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivCountDown;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivCountDown");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_icon_weekplan_countdown", false, false, 6, (Object)null);
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivWeekPlanBottom;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivWeekPlanBottom");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_bg_home_plant_week_bottom", false, false, 6, (Object)null);
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivChineseIcon;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivChineseIcon");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_icon_home_chinese", false, false, 6, (Object)null);
      var3 = ((FragmentApplicationBinding)this.getBinding()).tvChinese;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvChinese");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivChineseDone;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivChineseDone");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_icon_home_plant_week_done", false, false, 6, (Object)null);
      var3 = ((FragmentApplicationBinding)this.getBinding()).tvChineseProgress;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvChineseProgress");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_label");
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivEnglishIcon;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivEnglishIcon");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_icon_home_english", false, false, 6, (Object)null);
      var3 = ((FragmentApplicationBinding)this.getBinding()).tvEnglish;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvEnglish");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivEnglishDone;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivEnglishDone");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_icon_home_plant_week_done", false, false, 6, (Object)null);
      var3 = ((FragmentApplicationBinding)this.getBinding()).tvEnglishProgress;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvEnglishProgress");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_label");
      var1 = ((FragmentApplicationBinding)this.getBinding()).ivWeekPlanDone;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivWeekPlanDone");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_home_launcher_bg_plant_week_done", false, false, 6, (Object)null);
      var3 = ((FragmentApplicationBinding)this.getBinding()).tvReCreate;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvReCreate");
      ThemeExpandKt.setViewThemeDrawableColor((View)var3, "theme_common_color_line", "theme_common_color_btn_bg_border", 2.0F);
      SeekBar var8 = ((FragmentApplicationBinding)this.getBinding()).seekBarChineseProgress;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.seekBarChineseProgress");
      this.setSeekBarProgressDrawable(var8);
      var8 = ((FragmentApplicationBinding)this.getBinding()).seekBarEnglishProgress;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.seekBarEnglishProgress");
      this.setSeekBarProgressDrawable(var8);
   }

   private final void bindTrack(String var1, int var2, String var3, String var4) {
      if (var1 != null) {
         JSONObject var6 = new JSONObject(var1);

         Exception var10000;
         label69: {
            boolean var5;
            List var14;
            boolean var10001;
            try {
               var14 = StringsKt.split$default((CharSequence)TPSKV.INSTANCE.getPowerApp(), new String[]{","}, false, 0, 6, (Object)null);
               if (!Intrinsics.areEqual(var6.getString("msgType"), "4")) {
                  return;
               }

               var5 = var14.contains("902");
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label69;
            }

            if (var5) {
               var1 = "小学";
            } else {
               label57: {
                  label56: {
                     try {
                        if (var14.contains("9")) {
                           break label56;
                        }
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label69;
                     }

                     var1 = "";
                     break label57;
                  }

                  var1 = "幼儿";
               }
            }

            String var17;
            try {
               var17 = var6.getString("gameInfo");
               JSONObject var7 = new JSONObject(var17);
               var17 = var7.optString("gameRoomId");
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label69;
            }

            Map var15;
            if (var2 == 1) {
               try {
                  var15 = MapsKt.mapOf(new Pair[]{TuplesKt.to("my_role", ""), TuplesKt.to("product_power", var1), TuplesKt.to("room_id", var17)});
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label69;
               }
            } else {
               try {
                  var15 = MapsKt.mapOf(new Pair[]{TuplesKt.to("my_role", ""), TuplesKt.to("product_power", var1), TuplesKt.to("room_id", var17), TuplesKt.to("reason", var4)});
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label69;
               }
            }

            try {
               SensorUtilsKt.bindTrack$default(var3, var15, false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
               return;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
            }
         }

         Exception var16 = var10000;
         var16.printStackTrace();
      }
   }

   // $FF: synthetic method
   static void bindTrack$default(ApplicationFragment var0, String var1, int var2, String var3, String var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = "";
      }

      var0.bindTrack(var1, var2, var3, var4);
   }

   private final long calculateDaysDifference(Date var1, Date var2) {
      long var5 = var2.getTime() - var1.getTime();
      long var7 = TimeUnit.MILLISECONDS.toDays(var5);
      long var3 = 0L;
      if (var5 >= 0L && var7 >= 0L) {
         var3 = var7 + 1L;
      }

      return var3;
   }

   private final long calculateInstallTimes(int var1) {
      return (long)((int)Math.ceil((double)var1 / (double)100) * 10 + 5) * 1000L;
   }

   private final void downLoadAndSilentInstall(String var1, String var2, String var3, String var4, ApplicationItem var5, int var6) {
      (new SilentInstallVersionUpdateManager()).downLoadAndSilentInstall(var1, var2, var3, var4, (Function1)(new Function1<Boolean, Unit>(this, var6, var5, var1, var2, var3, var4) {
         final ApplicationItem $applicationItem;
         final String $checkCode;
         final String $downloadPath;
         final String $packageName;
         final int $silentInstallationMaxTimes;
         final String $versionCode;
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
            this.$silentInstallationMaxTimes = var2;
            this.$applicationItem = var3;
            this.$packageName = var4;
            this.$downloadPath = var5;
            this.$checkCode = var6;
            this.$versionCode = var7;
         }

         public final void invoke(boolean var1) {
            if (!this.this$0.mSilentInstallationMaxTimesEnable) {
               BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$applicationItem, (Continuation)null) {
                  final ApplicationItem $applicationItem;
                  int label;
                  final ApplicationFragment this$0;

                  {
                     this.this$0 = var1;
                     this.$applicationItem = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.this$0, this.$applicationItem, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        long var3 = this.this$0.mSilentInstallationMaxFlushedTimes;
                        Continuation var6 = (Continuation)this;
                        this.label = 1;
                        if (DelayKt.delay(var3, var6) == var5) {
                           return var5;
                        }
                     }

                     this.this$0.addInstallItem(this.$applicationItem);
                     return Unit.INSTANCE;
                  }
               }), 3, (Object)null);
            } else {
               if (var1) {
                  BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$applicationItem, (Continuation)null) {
                     final ApplicationItem $applicationItem;
                     int label;
                     final ApplicationFragment this$0;

                     {
                        this.this$0 = var1;
                        this.$applicationItem = var2;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.this$0, this.$applicationItem, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var1);
                        } else {
                           ResultKt.throwOnFailure(var1);
                           long var3 = this.this$0.mSilentInstallationMaxFlushedTimes;
                           Continuation var6 = (Continuation)this;
                           this.label = 1;
                           if (DelayKt.delay(var3, var6) == var5) {
                              return var5;
                           }
                        }

                        this.this$0.addInstallItem(this.$applicationItem);
                        return Unit.INSTANCE;
                     }
                  }), 3, (Object)null);
               } else if (this.this$0.mCurrentSilentInstallationTimes > this.$silentInstallationMaxTimes) {
                  this.this$0.addInstallItem(this.$applicationItem);
               } else {
                  ApplicationFragment var2 = this.this$0;
                  var2.mCurrentSilentInstallationTimes = var2.mCurrentSilentInstallationTimes + 1;
                  var2 = this.this$0;
                  var2.downLoadAndSilentInstall(this.$packageName, this.$downloadPath, this.$checkCode, this.$versionCode, this.$applicationItem, var2.mSilentInstallationMaxTimes);
               }

            }
         }
      }));
   }

   private final void hideToolTipText(TabLayout.Tab var1) {
      var1.view.setLongClickable(false);
      if (VERSION.SDK_INT > 26) {
         var1.view.setTooltipText((CharSequence)"");
      }

   }

   private static final void initObserve$lambda$20(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$21(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$22(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$23(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$24(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$25(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$26(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$27(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$28(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$29(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$30(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final void onItemClick(ApplicationItem var1, String var2) {
      TPS var7 = TPS.INSTANCE;
      SPType var5 = SPType.SP_TYPE_USER;
      String var6 = "";
      String var10 = (String)var7.get(var5, "selectApp", "");
      if (!TextUtils.isEmpty((CharSequence)var10)) {
         label43: {
            ApplicationItem var12 = (ApplicationItem)JsonUtil.INSTANCE.fromJson(var10, ApplicationItem.class);
            String var8 = var1.getAppName();
            var10 = var6;
            if (var12 != null) {
               var10 = var12.getAppName();
               if (var10 == null) {
                  var10 = var6;
               }
            }

            if (Intrinsics.areEqual(var8, var10)) {
               boolean var4 = false;
               boolean var3 = var4;
               if (var12 != null) {
                  var3 = var4;
                  if (var1.getVersionType() == var12.getVersionType()) {
                     var3 = true;
                  }
               }

               if (var3) {
                  break label43;
               }
            }

            PadType var13 = AppManagerKt.getDeviceType();
            PadType var9 = PadType.I5;
            var6 = null;
            var10 = null;
            if (var13 == var9) {
               Context var11 = this.getContext();
               if (var11 != null) {
                  DeskTopUtils.Companion var15 = DeskTopUtils.Companion;
                  if (var12 != null) {
                     var10 = var12.getPackageName();
                  }

                  var15.sendBroadToAllApplicationForI5(var11, var10, (Function0)(new Function0<Unit>(this, var1, var2) {
                     final ApplicationItem $applicationItem;
                     final String $pushData;
                     final ApplicationFragment this$0;

                     {
                        this.this$0 = var1;
                        this.$applicationItem = var2;
                        this.$pushData = var3;
                     }

                     public final void invoke() {
                        this.this$0.aboutAppClick(this.$applicationItem, this.$pushData);
                     }
                  }));
               }

               return;
            }

            MdmUtils var14 = MdmUtils.Companion.getINSTANCE();
            var10 = var6;
            if (var12 != null) {
               var10 = var12.getPackageName();
            }

            var14.forceStopApp(var10);
         }
      }

      this.aboutAppClick(var1, var2);
   }

   // $FF: synthetic method
   static void onItemClick$default(ApplicationFragment var0, ApplicationItem var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.onItemClick(var1, var2);
   }

   private final void openApp(ApplicationItem var1, String var2) {
      String var3 = JsonUtil.INSTANCE.toJson(var1);
      TPS.INSTANCE.set(SPType.SP_TYPE_USER, "selectApp", var3);
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var3, (Continuation)null) {
         final ApplicationItem $applicationItem;
         final String $it;
         int label;

         {
            this.$applicationItem = var1;
            this.$it = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$applicationItem, this.$it, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               String var13;
               if (TplnShareUtils.queryData$default(TplnShareUtils.INSTANCE, false, 1, (Object)null) != null) {
                  TplnShareUtils var10 = TplnShareUtils.INSTANCE;
                  AppInfo var2 = new AppInfo(this.$applicationItem.getAppId(), (String)null, (Bundle)null, (String)null, 14, (DefaultConstructorMarker)null);
                  JSONObject var3 = new JSONObject();
                  var3.put("langType", TPSKV.INSTANCE.getToLanguageSetType());
                  var13 = var3.toString();
                  TplnShareUtils.updateData$default(var10, (String)null, var2, this.$it, (String)null, (String)null, (String)null, (String)null, var13, false, 377, (Object)null);
               } else {
                  TplnShareUtils var12 = TplnShareUtils.INSTANCE;
                  String var5 = TPSKV.INSTANCE.getLoginInfo();
                  AppInfo var7 = new AppInfo(this.$applicationItem.getAppId(), (String)null, (Bundle)null, (String)null, 14, (DefaultConstructorMarker)null);
                  String var6 = this.$it;
                  var13 = TPSKV.INSTANCE.getPassword();
                  String var9 = TPSKV.INSTANCE.getLoginName();
                  String var11 = TPSKV.INSTANCE.getToken();
                  JSONObject var8 = new JSONObject();
                  var8.put("langType", TPSKV.INSTANCE.getToLanguageSetType());
                  Unit var4 = Unit.INSTANCE;
                  TplnShareUtils.insertData$default(var12, var5, var7, var6, var13, var9, var11, var8.toString(), false, 128, (Object)null);
               }

               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
      Context var4 = this.getContext();
      if (var4 != null && ProcessUtils.Companion.actionApplicationDownload(var4, var1, this.versionManager)) {
         this.bindTrack(var2, 2, "143969921094294351392", "应用正在下载中");
      } else {
         var4 = this.getContext();
         if (var4 != null && ProcessUtils.Companion.actionApplicationUpdate(var4, var1, this.versionManager)) {
            this.bindTrack(var2, 2, "143969921094294351392", "应用正在更新中");
         } else {
            var4 = this.getContext();
            if (var4 != null) {
               ProcessUtils.Companion.actionEnterApp(var4, var1, var2);
            }

         }
      }
   }

   // $FF: synthetic method
   static void openApp$default(ApplicationFragment var0, ApplicationItem var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.openApp(var1, var2);
   }

   private final void paymentDialog(List<ApplicationItem> var1) {
      int var2 = ((Number)TPS.INSTANCE.get(LoginUtils.Companion.getIS_SEND_PAYMENT(), 0)).intValue();
      boolean var3 = true;
      if (var2 == 1 && TPSKV.INSTANCE.getPrimaryApp() == 1) {
         Iterable var11 = (Iterable)var1;
         Iterator var6 = var11.iterator();

         Object var12;
         boolean var13;
         do {
            if (!var6.hasNext()) {
               var12 = null;
               break;
            }

            var12 = var6.next();
            ApplicationItem var7 = (ApplicationItem)var12;
            if (var7.getVersionType() != 1 && var7.getVersionType() != 109 && var7.isNeedPay() != 1) {
               var13 = false;
            } else {
               var13 = true;
            }
         } while(!var13);

         if (var12 != null) {
            Ref.LongRef var10 = new Ref.LongRef();
            var10.element = -1L;
            Ref.LongRef var9 = new Ref.LongRef();
            var9.element = -1L;
            var6 = var11.iterator();

            label138: {
               while(var6.hasNext()) {
                  var12 = var6.next();
                  if (((ApplicationItem)var12).getVersionType() == 2) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  if (var13) {
                     break label138;
                  }
               }

               var12 = null;
            }

            ApplicationItem var8 = (ApplicationItem)var12;
            String var16 = "";
            long var4;
            String var14;
            String var15;
            String var17;
            if (var8 != null) {
               var15 = var8.getSubjectName();
               var14 = var15;
               if (var15 == null) {
                  var14 = "";
               }

               var15 = var8.getInvalidTime();
               if (var15 == null) {
                  var17 = var14;
               } else {
                  var4 = this.calculateDaysDifference(new Date(), DateUtil.INSTANCE.getDateByFormat(var15, "yyyy-MM-dd HH:mm:ss"));
                  if (0L <= var4 && var4 < 8L) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  if (var13) {
                     this.mPayProductType = "read";
                  }

                  var9.element = var4;
                  var17 = var14;
               }
            } else {
               var17 = "";
            }

            var6 = var11.iterator();

            ApplicationItem var19;
            do {
               if (!var6.hasNext()) {
                  var12 = null;
                  break;
               }

               var12 = var6.next();
               var19 = (ApplicationItem)var12;
               if (var19.getVersionType() != 1 && !Intrinsics.areEqual(var19.getPackageName(), "com.ReadApp.client")) {
                  var13 = false;
               } else {
                  var13 = true;
               }
            } while(!var13);

            label105: {
               var19 = (ApplicationItem)var12;
               var15 = var16;
               if (var19 != null) {
                  var14 = var19.getSubjectName();
                  if (var14 == null) {
                     var14 = var16;
                  }

                  var16 = var19.getInvalidTime();
                  var15 = var14;
                  if (var16 != null) {
                     var4 = this.calculateDaysDifference(new Date(), DateUtil.INSTANCE.getDateByFormat(var16, "yyyy-MM-dd HH:mm:ss"));
                     if (0L <= var4 && var4 < 8L) {
                        var13 = true;
                     } else {
                        var13 = false;
                     }

                     if (var13) {
                        this.mPayProductType = "iEnglish";
                     }

                     var10.element = var4;
                     break label105;
                  }
               }

               var14 = var15;
            }

            if (0L <= var10.element && var10.element < 8L) {
               var13 = true;
            } else {
               var13 = false;
            }

            if (!var13) {
               if (0L <= var9.element && var9.element < 8L) {
                  var13 = var3;
               } else {
                  var13 = false;
               }

               if (!var13) {
                  return;
               }
            }

            this.getHomeViewModel().closeRenewPopup(false);
            Context var18 = this.getContext();
            if (var18 != null) {
               (new PayRenewalDialog(var18)).buildExpired(var14, (int)var10.element, var17, (int)var9.element).setRightBtn((Function0)(new Function0<Unit>(this) {
                  final ApplicationFragment this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     this.this$0.getHomeViewModel().getPayInfo();
                  }
               })).show();
            }
         }
      }

   }

   private final void setSeekBarProgressDrawable(SeekBar var1) {
      Integer var3 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_common_color_white");
      if (var3 != null) {
         int var2 = ((Number)var3).intValue();
         Drawable var5 = var1.getProgressDrawable();
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
         LayerDrawable var4 = (LayerDrawable)var5;
         var5 = var4.findDrawableByLayerId(16908288);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
         ((GradientDrawable)var5).setStroke(2, var2);
         var1.setProgressDrawable((Drawable)var4);
      }

   }

   private final void showGuideView() {
      if (!this.showGuideViewRun) {
         Iterator var6 = ((Iterable)CollectionsKt.reversed((Iterable)CollectionsKt.distinct((Iterable)this.guideShowList))).iterator();

         boolean var1;
         boolean var2;
         Object var4;
         String var5;
         do {
            var2 = var6.hasNext();
            var5 = null;
            if (!var2) {
               var4 = null;
               break;
            }

            var4 = var6.next();
            if (((GuideShowBean)var4).getType() == ShowType.SHOW_TYPE_GUIDE) {
               var1 = true;
            } else {
               var1 = false;
            }
         } while(!var1);

         GuideShowBean var11 = (GuideShowBean)var4;
         Unit var9 = var5;
         if (var11 != null) {
            this.showGuideViewRun = true;
            FragmentActivity var7 = this.getActivity();
            var9 = var5;
            if (var7 != null) {
               var5 = (String)this.guideJsonList.get(var11.getGuideValue());
               String var10 = var11.getContent();
               boolean var3 = var11.getRemoved();
               var2 = var11.getEverShow();
               int var8 = var11.getRepeatCount();
               UtilKt.addLottieGuideView$default((Activity)var7, var5, var10, (Function0)(new Function0<Unit>(this, var11) {
                  final GuideShowBean $guideShowBean;
                  final ApplicationFragment this$0;

                  {
                     this.this$0 = var1;
                     this.$guideShowBean = var2;
                  }

                  public final void invoke() {
                     this.this$0.guideShowList.remove(this.$guideShowBean);
                     this.this$0.showGuideViewRun = false;
                     this.this$0.showGuideView();
                  }
               }), (Function0)null, 0.0F, var2, var8, var3, 24, (Object)null);
               var9 = Unit.INSTANCE;
            }
         }

         if (var9 == null) {
            ApplicationFragment var12 = (ApplicationFragment)this;
            this.guideShowEndState.setValue(true);
         }

      }
   }

   private final boolean showTabWeek() {
      TabLayout var5 = ((FragmentApplicationBinding)this.getBinding()).tabLayoutContainer;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tabLayoutContainer");
      boolean var4 = ViewKt.isVisible((View)var5);
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         TabLayout.Tab var6 = ((FragmentApplicationBinding)this.getBinding()).tabLayoutContainer.getTabAt(1);
         boolean var1;
         if (var6 != null && var6.isSelected()) {
            var1 = true;
         } else {
            var1 = false;
         }

         var2 = var3;
         if (var1) {
            PlanWarehouseBean var7 = this.getAddDailyPlanViewModel().getPlanWarehouseBean();
            if (var7 != null && var7.getHasWeekPlanToday()) {
               var1 = true;
            } else {
               var1 = false;
            }

            var2 = var3;
            if (var1) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   private final int timeToInt(String var1) {
      List var2 = StringsKt.split$default((CharSequence)var1, new String[]{":"}, false, 0, 6, (Object)null);
      return Integer.parseInt((String)var2.get(0)) * 60 + Integer.parseInt((String)var2.get(1));
   }

   private final void toDealWithAlarms(List<DailyPlanItem> var1) {
      this.tempAlarmList.clear();
      Iterable var11 = (Iterable)var1;
      Collection var13 = (Collection)(new ArrayList());
      Iterator var8 = var11.iterator();

      while(true) {
         boolean var7 = var8.hasNext();
         boolean var2 = false;
         if (!var7) {
            var1 = (List)var13;
            long var5;
            String var14;
            ClockProvider var20;
            DailyPlanItem var30;
            if (((Collection)var1).isEmpty() ^ true) {
               Object var17 = var1.get(0);
               Iterator var12 = ((Iterable)var1).iterator();
               var14 = "";

               while(var12.hasNext()) {
                  DailyPlanItem var19 = (DailyPlanItem)var12.next();
                  if (var19.getPlanWarnSwitch() == 1 && var19.getPlanStatus() != 1) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append(var14);
                     var10.append(var19.getPlanName());
                     var10.append(' ');
                     String var22 = var10.toString();
                     var14 = var22;
                     if (StringsKt.contains$default((CharSequence)var19.getPlanName(), (CharSequence)"iEnglish", false, 2, (Object)null)) {
                        var17 = var19;
                        var14 = var22;
                     }
                  }
               }

               if (!TextUtils.isEmpty((CharSequence)var14)) {
                  var20 = this.mProvider;
                  if (var20 != null) {
                     var30 = (DailyPlanItem)var17;
                     var5 = var30.getUserPlanRuleId();
                     Weekdays var26 = Weekdays.NONE;
                     String var18;
                     if (TextUtils.isEmpty((CharSequence)var30.getPlanWarnTime())) {
                        var18 = var30.getPlanStartTime();
                     } else {
                        var18 = var30.getPlanWarnTime();
                     }

                     this.addClock(var20, var5, var14, var26, var18, var30.getPlanWarnMusicCode(), Alarm.TYPE_END, var30.getPlanWarnDelayTime(), var30.getTimeString(), var14, var30.getDailyPlanIcon());
                     var5 = var30.getUserPlanRuleId();
                     this.addClock(var20, (long)2 * var5, var14, Weekdays.NONE, var30.getPlanWarnEndTime(), var30.getPlanWarnMusicCode(), Alarm.TYPE_END, var30.getPlanWarnDelayTime(), var30.getTimeString(), var14, var30.getDailyPlanIcon());
                  }
               }
            }

            var8 = var11.iterator();

            while(var8.hasNext()) {
               var30 = (DailyPlanItem)var8.next();
               if (var30.getPlanWarnSwitch() == 1 && var30.getPlanStatus() != 1 && var30.getPlanMark() != 3) {
                  ClockProvider var27 = this.mProvider;
                  if (var27 != null) {
                     var5 = var30.getUserPlanRuleId();
                     String var21 = var30.getPlanName();
                     Weekdays var28 = Weekdays.NONE;
                     if (TextUtils.isEmpty((CharSequence)var30.getPlanWarnTime())) {
                        var14 = var30.getPlanStartTime();
                     } else {
                        var14 = var30.getPlanWarnTime();
                     }

                     int var4 = var30.getPlanWarnMusicCode();
                     int var15 = var30.getPlanMark();
                     if (var15 != 1) {
                        if (var15 != 3) {
                           var15 = Alarm.TYPE_DAILY;
                        } else {
                           var15 = Alarm.TYPE_START;
                        }
                     } else {
                        var15 = Alarm.TYPE_DAILY_PLAN;
                     }

                     int var3;
                     if (var30.getPlanMark() == 4) {
                        var3 = var30.getPlanWarnDelayTime();
                     } else {
                        var3 = 0;
                     }

                     this.addClock(var27, var5, var21, var28, var14, var4, var15, var3, var30.getTimeString(), var30.getPlanName(), var30.getDailyPlanIcon());
                  }
               }
            }

            var1 = this.getHomeViewModel().getAlarmList();
            Intrinsics.checkNotNullExpressionValue(var1, "homeViewModel.alarmList");
            Iterator var16 = ((Iterable)var1).iterator();

            while(var16.hasNext()) {
               Alarm var23 = (Alarm)var16.next();
               ApplicationFragment var24 = (ApplicationFragment)this;
               Iterator var25 = ((Iterable)this.tempAlarmList).iterator();

               while(true) {
                  if (!var25.hasNext()) {
                     var2 = true;
                     break;
                  }

                  Alarm var29 = (Alarm)var25.next();
                  if (var23.id == var29.id) {
                     var2 = false;
                     break;
                  }
               }

               if (var2) {
                  var20 = this.mProvider;
                  if (var20 != null) {
                     var20.deleteAlarm(var23.id, (Callback)(new Callback.Stub(var23) {
                        final Alarm $alarm;

                        {
                           this.$alarm = var1;
                        }

                        public void onFail() {
                        }

                        public void onSuccess() {
                           StringBuilder var1 = new StringBuilder();
                           var1.append("删除闹钟成功");
                           var1.append(this.$alarm.label);
                           Log.d("闹钟提示:", var1.toString());
                        }
                     }));
                  }
               }
            }

            this.getHomeViewModel().getAlarmList().clear();
            this.getHomeViewModel().getAlarmList().addAll((Collection)this.tempAlarmList);
            return;
         }

         Object var9 = var8.next();
         if (((DailyPlanItem)var9).getPlanMark() == 3) {
            var2 = true;
         }

         if (var2) {
            var13.add(var9);
         }
      }
   }

   private final void updateDailyPlanList() {
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         private Object L$0;
         int label;
         final ApplicationFragment this$0;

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
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var6 = (CoroutineScope)this.L$0;
               ApplicationFragment var7 = this.this$0;
               BaseRVSimpleAdapter var4 = var7.getHomeViewModel().getDailyPlanAdapter();
               if (var4 != null) {
                  CopyOnWriteArrayList var9 = var4.getData();
                  if (var9 != null) {
                     Iterable var10 = (Iterable)var9;
                     var2 = 0;

                     for(Iterator var11 = var10.iterator(); var11.hasNext(); ++var2) {
                        Object var5 = var11.next();
                        if (var2 < 0) {
                           CollectionsKt.throwIndexOverflow();
                        }

                        if (var7.timeToInt(((DailyPlanItem)var5).getPlanStartTime()) > var7.timeToInt(DateUtil.INSTANCE.getCurrentDate("HH:mm"))) {
                           var7.nextPoint = var2;
                           break;
                        }

                        var7.nextPoint = -1;
                     }
                  }
               }

               CoroutineContext var12 = (CoroutineContext)Dispatchers.getMain();
               Function2 var13 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                  int label;
                  final ApplicationFragment this$0;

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
                        BaseRVSimpleAdapter var3 = this.this$0.getHomeViewModel().getDailyPlanAdapter();
                        if (var3 != null) {
                           var3.notifyDataSetChanged();
                        }

                        if (this.this$0.nextPoint != -1) {
                           var3 = this.this$0.getHomeViewModel().getDailyPlanAdapter();
                           if (var3 != null) {
                              ApplicationFragment var2 = this.this$0;
                              ((FragmentApplicationBinding)var2.getBinding()).rclDailyPlan.scrollToPosition(RangesKt.coerceAtMost(var2.nextPoint + 1, var3.getItemCount() - 1));
                           }
                        }

                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               Continuation var8 = (Continuation)this;
               this.label = 1;
               if (BuildersKt.withContext(var12, var13, var8) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private final void updateWeekPlantView() {
      PlanWarehouseBean var4 = this.getAddDailyPlanViewModel().getPlanWarehouseBean();
      String var3;
      String var7;
      if (var4 != null && var4.getPlanProgress() == 100) {
         AllSubjectsCompletionBean var2 = var4.getAllSubjectsCompletion();
         if (var2 != null) {
            var7 = var2.getCompletionText();
         } else {
            var7 = null;
         }

         if (var7 != null) {
            List var5;
            ShowType var6;
            label109: {
               var5 = this.guideShowList;
               var6 = ShowType.SHOW_TYPE_GUIDE;
               var2 = var4.getAllSubjectsCompletion();
               if (var2 != null) {
                  var3 = var2.getCompletionText();
                  var7 = var3;
                  if (var3 != null) {
                     break label109;
                  }
               }

               var7 = "";
            }

            var5.add(new GuideShowBean(var6, 4, true, true, var7, 0));
            var4.setAllSubjectsCompletion((AllSubjectsCompletionBean)null);
         }
      }

      TabLayout.Tab var9 = ((FragmentApplicationBinding)this.getBinding()).tabLayoutContainer.getTabAt(0);
      boolean var1;
      if (var9 != null && var9.isSelected()) {
         var1 = true;
      } else {
         var1 = false;
      }

      TextView var11;
      ImageView var13;
      Group var17;
      RecyclerView var21;
      View var22;
      if (var1) {
         var11 = ((FragmentApplicationBinding)this.getBinding()).tvAdd;
         Intrinsics.checkNotNullExpressionValue(var11, "binding.tvAdd");
         ViewKt.visible((View)var11);
         ((FragmentApplicationBinding)this.getBinding()).ivAddPlanTip.setBackgroundResource(2131624062);
         var13 = ((FragmentApplicationBinding)this.getBinding()).ivAddPlanTip;
         Intrinsics.checkNotNullExpressionValue(var13, "binding.ivAddPlanTip");
         ThemeExpandKt.setViewThemeIcon$default((View)var13, "theme_home_launcher_bg_plant_day_tip", false, false, 4, (Object)null);
         ((FragmentApplicationBinding)this.getBinding()).ivAddPlan.setBackgroundResource(2131624158);
         var13 = ((FragmentApplicationBinding)this.getBinding()).ivAddPlan;
         Intrinsics.checkNotNullExpressionValue(var13, "binding.ivAddPlan");
         ThemeExpandKt.setViewThemeIcon$default((View)var13, "theme_home_main_daily_plan_tips_add", false, false, 4, (Object)null);
         var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlan;
         Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlan");
         ViewKt.gone((View)var17);
         var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanChinese;
         Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanChinese");
         ViewKt.gone((View)var17);
         var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanEnglish;
         Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanEnglish");
         ViewKt.gone((View)var17);
         var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanNew;
         Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanNew");
         ViewKt.gone((View)var17);
         var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanCountDown;
         Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanCountDown");
         ViewKt.gone((View)var17);
         var11 = ((FragmentApplicationBinding)this.getBinding()).tvCommented;
         Intrinsics.checkNotNullExpressionValue(var11, "binding.tvCommented");
         ViewKt.gone((View)var11);
         var13 = ((FragmentApplicationBinding)this.getBinding()).ivCommentedStatus;
         Intrinsics.checkNotNullExpressionValue(var13, "binding.ivCommentedStatus");
         ViewKt.gone((View)var13);
         var13 = ((FragmentApplicationBinding)this.getBinding()).ivCommentedModify;
         Intrinsics.checkNotNullExpressionValue(var13, "binding.ivCommentedModify");
         ViewKt.gone((View)var13);
         if (this.haveDailyPlan) {
            var21 = ((FragmentApplicationBinding)this.getBinding()).rclDailyPlan;
            Intrinsics.checkNotNullExpressionValue(var21, "binding.rclDailyPlan");
            ViewKt.visible((View)var21);
            var22 = ((FragmentApplicationBinding)this.getBinding()).divider;
            Intrinsics.checkNotNullExpressionValue(var22, "binding.divider");
            ViewKt.visible(var22);
            var17 = ((FragmentApplicationBinding)this.getBinding()).groupAddPlan;
            Intrinsics.checkNotNullExpressionValue(var17, "binding.groupAddPlan");
            ViewKt.gone((View)var17);
         } else {
            var17 = ((FragmentApplicationBinding)this.getBinding()).groupAddPlan;
            Intrinsics.checkNotNullExpressionValue(var17, "binding.groupAddPlan");
            ViewKt.visible((View)var17);
            var21 = ((FragmentApplicationBinding)this.getBinding()).rclDailyPlan;
            Intrinsics.checkNotNullExpressionValue(var21, "binding.rclDailyPlan");
            ViewKt.gone((View)var21);
            var22 = ((FragmentApplicationBinding)this.getBinding()).divider;
            Intrinsics.checkNotNullExpressionValue(var22, "binding.divider");
            ViewKt.gone(var22);
         }
      } else {
         var11 = ((FragmentApplicationBinding)this.getBinding()).tvAdd;
         Intrinsics.checkNotNullExpressionValue(var11, "binding.tvAdd");
         ViewKt.gone((View)var11);
         var17 = ((FragmentApplicationBinding)this.getBinding()).groupAddPlan;
         Intrinsics.checkNotNullExpressionValue(var17, "binding.groupAddPlan");
         ViewKt.gone((View)var17);
         var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanNew;
         Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanNew");
         ViewKt.gone((View)var17);
         if (this.haveDailyPlan) {
            var21 = ((FragmentApplicationBinding)this.getBinding()).rclDailyPlan;
            Intrinsics.checkNotNullExpressionValue(var21, "binding.rclDailyPlan");
            ViewKt.gone((View)var21);
            var22 = ((FragmentApplicationBinding)this.getBinding()).divider;
            Intrinsics.checkNotNullExpressionValue(var22, "binding.divider");
            ViewKt.gone(var22);
         }

         var4 = this.getAddDailyPlanViewModel().getPlanWarehouseBean();
         if (var4 != null) {
            var11 = ((FragmentApplicationBinding)this.getBinding()).tvCommented;
            Intrinsics.checkNotNullExpressionValue(var11, "binding.tvCommented");
            ViewKt.visible((View)var11);
            Integer var23 = var4.getUnreadComment();
            if (var23 != null && var23 == 1) {
               var13 = ((FragmentApplicationBinding)this.getBinding()).ivCommentedStatus;
               Intrinsics.checkNotNullExpressionValue(var13, "binding.ivCommentedStatus");
               ViewKt.visible((View)var13);
               ((FragmentApplicationBinding)this.getBinding()).ivCommentedStatus.setBackgroundResource(2131624049);
            } else {
               var13 = ((FragmentApplicationBinding)this.getBinding()).ivCommentedStatus;
               Intrinsics.checkNotNullExpressionValue(var13, "binding.ivCommentedStatus");
               ViewKt.gone((View)var13);
            }

            var23 = var4.getExistUnUpdatePlan();
            if (var23 != null && var23 == 1) {
               var13 = ((FragmentApplicationBinding)this.getBinding()).ivCommentedModify;
               Intrinsics.checkNotNullExpressionValue(var13, "binding.ivCommentedModify");
               ViewKt.visible((View)var13);
               var13 = ((FragmentApplicationBinding)this.getBinding()).ivCommentedStatus;
               Intrinsics.checkNotNullExpressionValue(var13, "binding.ivCommentedStatus");
               ViewKt.gone((View)var13);
            } else {
               var13 = ((FragmentApplicationBinding)this.getBinding()).ivCommentedModify;
               Intrinsics.checkNotNullExpressionValue(var13, "binding.ivCommentedModify");
               ViewKt.gone((View)var13);
            }

            if (var4.getHasWeekPlanToday()) {
               var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlan;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlan");
               ViewKt.visible((View)var17);
               ((FragmentApplicationBinding)this.getBinding()).tvContent.setText((CharSequence)this.getResources().getString(2131820854, new Object[]{String.valueOf(var4.getPlanMonth()), String.valueOf(var4.getSeq())}));
               Date var24 = DateUtil.INSTANCE.formatDate(var4.getStartTime());
               if (var24 != null) {
                  var7 = DateUtil.getStringByFormat(var24, "MM/dd");
               } else {
                  var7 = null;
               }

               Date var8 = DateUtil.INSTANCE.formatDate(var4.getEndTime());
               if (var8 != null) {
                  var3 = DateUtil.getStringByFormat(var8, "MM/dd");
               } else {
                  var3 = null;
               }

               TextView var19 = ((FragmentApplicationBinding)this.getBinding()).tvWeekContent;
               StringBuilder var14 = new StringBuilder();
               var14.append(var7);
               var14.append('-');
               var14.append(var3);
               var19.setText((CharSequence)var14.toString());
               if (var4.getAllPlanCompleted()) {
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanNew;
                  Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanNew");
                  ViewKt.visible((View)var17);
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlan;
                  Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlan");
                  ViewKt.visible((View)var17);
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanChinese;
                  Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanChinese");
                  ViewKt.gone((View)var17);
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanEnglish;
                  Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanEnglish");
                  ViewKt.gone((View)var17);
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanCountDown;
                  Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanCountDown");
                  ViewKt.gone((View)var17);
                  return;
               }

               var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanCountDown;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanCountDown");
               ViewKt.visible((View)var17);
               if (var4.getSubjectNum() <= 1) {
                  if (StringsKt.contains$default((CharSequence)var4.getSubjectType(), (CharSequence)SubjectTypeEnum.CHINESE.getPower(), false, 2, (Object)null)) {
                     var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanChinese;
                     Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanChinese");
                     ViewKt.visible((View)var17);
                     var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanEnglish;
                     Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanEnglish");
                     ViewKt.gone((View)var17);
                     ((FragmentApplicationBinding)this.getBinding()).ivWeekChineseProgressBg.setBackgroundResource(2131624077);
                     var13 = ((FragmentApplicationBinding)this.getBinding()).ivWeekChineseProgressBg;
                     Intrinsics.checkNotNullExpressionValue(var13, "binding.ivWeekChineseProgressBg");
                     ThemeExpandKt.setViewThemeIcon$default((View)var13, "theme_home_launcher_bg_week_progress_one", false, false, 4, (Object)null);
                  } else {
                     var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanChinese;
                     Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanChinese");
                     ViewKt.gone((View)var17);
                     var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanEnglish;
                     Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanEnglish");
                     ViewKt.visible((View)var17);
                     ((FragmentApplicationBinding)this.getBinding()).ivWeekEnglishProgressBg.setBackgroundResource(2131624077);
                     var13 = ((FragmentApplicationBinding)this.getBinding()).ivWeekEnglishProgressBg;
                     Intrinsics.checkNotNullExpressionValue(var13, "binding.ivWeekEnglishProgressBg");
                     ThemeExpandKt.setViewThemeIcon$default((View)var13, "theme_home_launcher_bg_week_progress_one", false, false, 4, (Object)null);
                  }
               } else {
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanChinese;
                  Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanChinese");
                  ViewKt.visible((View)var17);
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanEnglish;
                  Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanEnglish");
                  ViewKt.visible((View)var17);
                  ((FragmentApplicationBinding)this.getBinding()).ivWeekChineseProgressBg.setBackgroundResource(2131624076);
                  var13 = ((FragmentApplicationBinding)this.getBinding()).ivWeekChineseProgressBg;
                  Intrinsics.checkNotNullExpressionValue(var13, "binding.ivWeekChineseProgressBg");
                  ThemeExpandKt.setViewThemeIcon$default((View)var13, "theme_home_launcher_bg_week_progress", false, false, 4, (Object)null);
                  ((FragmentApplicationBinding)this.getBinding()).ivWeekEnglishProgressBg.setBackgroundResource(2131624076);
                  var13 = ((FragmentApplicationBinding)this.getBinding()).ivWeekEnglishProgressBg;
                  Intrinsics.checkNotNullExpressionValue(var13, "binding.ivWeekEnglishProgressBg");
                  ThemeExpandKt.setViewThemeIcon$default((View)var13, "theme_home_launcher_bg_week_progress", false, false, 4, (Object)null);
               }

               var7 = this.getResources().getString(2131820852, new Object[]{String.valueOf(var4.getDeadDay()), String.valueOf(var4.getDeadHour())});
               Intrinsics.checkNotNullExpressionValue(var7, "resources.getString(\n   …g()\n                    )");
               CharSequence var25 = (CharSequence)var7;
               SpannableString var10 = new SpannableString(var25);
               var10.setSpan(new AbsoluteSizeSpan(22, true), StringsKt.indexOf$default(var25, String.valueOf(var4.getDeadDay()), 0, false, 6, (Object)null), StringsKt.indexOf$default(var25, String.valueOf(var4.getDeadDay()), 0, false, 6, (Object)null) + String.valueOf(var4.getDeadDay()).length(), 33);
               var10.setSpan(new StyleSpan(1), StringsKt.indexOf$default(var25, String.valueOf(var4.getDeadDay()), 0, false, 6, (Object)null), StringsKt.indexOf$default(var25, String.valueOf(var4.getDeadDay()), 0, false, 6, (Object)null) + String.valueOf(var4.getDeadDay()).length(), 33);
               var10.setSpan(new AbsoluteSizeSpan(22, true), StringsKt.indexOf$default(var25, String.valueOf(var4.getDeadHour()), 0, false, 6, (Object)null), StringsKt.indexOf$default(var25, String.valueOf(var4.getDeadHour()), 0, false, 6, (Object)null) + String.valueOf(var4.getDeadHour()).length(), 33);
               var10.setSpan(new StyleSpan(1), StringsKt.indexOf$default(var25, String.valueOf(var4.getDeadHour()), 0, false, 6, (Object)null), StringsKt.indexOf$default(var25, String.valueOf(var4.getDeadHour()), 0, false, 6, (Object)null) + String.valueOf(var4.getDeadHour()).length(), 33);
               ((FragmentApplicationBinding)this.getBinding()).tvWeekCountDown.setText((CharSequence)var10);
               TextView var12 = ((FragmentApplicationBinding)this.getBinding()).tvChineseProgress;
               StringBuilder var26 = new StringBuilder();
               var26.append(var4.getChineseProgress());
               var26.append('%');
               var12.setText((CharSequence)var26.toString());
               ((FragmentApplicationBinding)this.getBinding()).seekBarChineseProgress.setProgress(var4.getChineseProgress());
               ((FragmentApplicationBinding)this.getBinding()).seekBarChineseProgress.setEnabled(false);
               var11 = ((FragmentApplicationBinding)this.getBinding()).tvEnglishProgress;
               StringBuilder var15 = new StringBuilder();
               var15.append(var4.getEnglishProgress());
               var15.append('%');
               var11.setText((CharSequence)var15.toString());
               ((FragmentApplicationBinding)this.getBinding()).seekBarEnglishProgress.setProgress(var4.getEnglishProgress());
               ((FragmentApplicationBinding)this.getBinding()).seekBarEnglishProgress.setEnabled(false);
               int[] var18;
               List var20;
               if (var4.getChineseProgress() == 100) {
                  if (var4.getChineseCompletion() != null) {
                     var13 = ((FragmentApplicationBinding)this.getBinding()).ivChineseDone;
                     Intrinsics.checkNotNullExpressionValue(var13, "binding.ivChineseDone");
                     ViewKt.gone((View)var13);
                     FragmentActivity var16 = this.getActivity();
                     if (var16 != null) {
                        var7 = (String)this.guideJsonList.get(5);
                        UtilKt.addLottieGuideView$default((Activity)var16, var7, (String)null, (Function0)(new Function0<Unit>(this) {
                           final ApplicationFragment this$0;

                           {
                              this.this$0 = var1;
                           }

                           public final void invoke() {
                              ImageView var1 = ((FragmentApplicationBinding)this.this$0.getBinding()).ivChineseDone;
                              Intrinsics.checkNotNullExpressionValue(var1, "binding.ivChineseDone");
                              ViewKt.visible((View)var1);
                           }
                        }), (Function0)null, 0.0F, true, 0, true, 26, (Object)null);
                     }

                     var4.setChineseCompletion((ChineseCompletionBean)null);
                  } else {
                     var13 = ((FragmentApplicationBinding)this.getBinding()).ivChineseDone;
                     Intrinsics.checkNotNullExpressionValue(var13, "binding.ivChineseDone");
                     ViewKt.visible((View)var13);
                  }
               } else {
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanChinese;
                  var18 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanChinese.getReferencedIds();
                  Intrinsics.checkNotNullExpressionValue(var18, "binding.groupWeekPlanChinese.referencedIds");
                  var20 = ArraysKt.toMutableList(var18);
                  var20.add(2131296719);
                  var17.setReferencedIds(CollectionsKt.toIntArray((Collection)var20));
                  var13 = ((FragmentApplicationBinding)this.getBinding()).ivChineseDone;
                  Intrinsics.checkNotNullExpressionValue(var13, "binding.ivChineseDone");
                  ViewKt.gone((View)var13);
               }

               if (var4.getEnglishProgress() == 100) {
                  if (var4.getEnglishCompletion() != null) {
                     var13 = ((FragmentApplicationBinding)this.getBinding()).ivEnglishDone;
                     Intrinsics.checkNotNullExpressionValue(var13, "binding.ivEnglishDone");
                     ViewKt.gone((View)var13);
                     FragmentActivity var27 = this.getActivity();
                     if (var27 != null) {
                        var3 = (String)this.guideJsonList.get(6);
                        UtilKt.addLottieGuideView$default((Activity)var27, var3, (String)null, (Function0)(new Function0<Unit>(this) {
                           final ApplicationFragment this$0;

                           {
                              this.this$0 = var1;
                           }

                           public final void invoke() {
                              ImageView var1 = ((FragmentApplicationBinding)this.this$0.getBinding()).ivEnglishDone;
                              Intrinsics.checkNotNullExpressionValue(var1, "binding.ivEnglishDone");
                              ViewKt.visible((View)var1);
                           }
                        }), (Function0)null, 0.0F, true, 0, true, 26, (Object)null);
                     }

                     var4.setEnglishCompletion((EnglishCompletionBean)null);
                  } else {
                     var13 = ((FragmentApplicationBinding)this.getBinding()).ivEnglishDone;
                     Intrinsics.checkNotNullExpressionValue(var13, "binding.ivEnglishDone");
                     ViewKt.visible((View)var13);
                  }
               } else {
                  var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanEnglish;
                  var18 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanEnglish.getReferencedIds();
                  Intrinsics.checkNotNullExpressionValue(var18, "binding.groupWeekPlanEnglish.referencedIds");
                  var20 = ArraysKt.toMutableList(var18);
                  var20.add(2131296747);
                  var17.setReferencedIds(CollectionsKt.toIntArray((Collection)var20));
                  var13 = ((FragmentApplicationBinding)this.getBinding()).ivEnglishDone;
                  Intrinsics.checkNotNullExpressionValue(var13, "binding.ivEnglishDone");
                  ViewKt.gone((View)var13);
               }
            } else {
               var17 = ((FragmentApplicationBinding)this.getBinding()).groupAddPlan;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupAddPlan");
               ViewKt.visible((View)var17);
               var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlan;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlan");
               ViewKt.gone((View)var17);
               var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanChinese;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanChinese");
               ViewKt.gone((View)var17);
               var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanEnglish;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanEnglish");
               ViewKt.gone((View)var17);
               var17 = ((FragmentApplicationBinding)this.getBinding()).groupWeekPlanCountDown;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupWeekPlanCountDown");
               ViewKt.gone((View)var17);
               ((FragmentApplicationBinding)this.getBinding()).ivAddPlanTip.setBackgroundResource(2131624068);
               var13 = ((FragmentApplicationBinding)this.getBinding()).ivAddPlanTip;
               Intrinsics.checkNotNullExpressionValue(var13, "binding.ivAddPlanTip");
               ThemeExpandKt.setViewThemeIcon$default((View)var13, "theme_home_launcher_bg_plant_week_tip", false, false, 4, (Object)null);
               ((FragmentApplicationBinding)this.getBinding()).ivAddPlan.setBackgroundResource(2131624052);
               var13 = ((FragmentApplicationBinding)this.getBinding()).ivAddPlan;
               Intrinsics.checkNotNullExpressionValue(var13, "binding.ivAddPlan");
               ThemeExpandKt.setViewThemeIcon$default((View)var13, "theme_home_launcher_bg_home_plant_add", false, false, 4, (Object)null);
            }
         }
      }

   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getHomeViewModel();
   }

   public void checkChinese() {
      this.getHomeViewModel().getChineseTime();
   }

   public final void dismissApplicationDownDialog() {
      this.versionManager.cancel();
   }

   public final AddDailyPlanViewModel getAddDailyPlanViewModel() {
      return (AddDailyPlanViewModel)this.addDailyPlanViewModel$delegate.getValue();
   }

   public final void getAppData() {
      String var1 = TPSKV.INSTANCE.getToken();
      if (!Intrinsics.areEqual(var1, "") && !Intrinsics.areEqual(var1, "-1")) {
         this.getHomeViewModel().getRenewPopup(false);
         if (!BlackFuncUtil.INSTANCE.getDailyPlan()) {
            return;
         }

         if (!(Boolean)TPS.INSTANCE.get(LoginUtils.Companion.getIS_SHOW_HABIT_ALARM(), true)) {
            return;
         }

         this.getHomeViewModel().getDailyPlan(DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd"), true, true);
      }

   }

   public int getErrorIcon() {
      return 2131623999;
   }

   public final HomePageViewModel getHomeViewModel() {
      return (HomePageViewModel)this.homeViewModel$delegate.getValue();
   }

   public int getLayoutId() {
      return 2131493019;
   }

   public final BroadcastReceiver getMReceiver() {
      return this.mReceiver;
   }

   public final String getRECEIVER_CHINESE_ACTION() {
      return this.RECEIVER_CHINESE_ACTION;
   }

   public void initData() {
      if ((Boolean)TPS.INSTANCE.get(LoginUtils.Companion.getIS_SHOW_HABIT_ALARM(), true)) {
         Timer var1 = new Timer();
         this.timer = var1;
         var1.schedule((TimerTask)(new TimerTask(this) {
            final ApplicationFragment this$0;

            // $FF: synthetic method
            public static void $r8$lambda$3JAvGrRSSCsoe_YbtTSkHAAx0mE/* $FF was: $r8$lambda$3JAvGrRSSCsoe-YbtTSkHAAx0mE*/(ApplicationFragment var0) {
               run$lambda$0(var0);
            }

            {
               this.this$0 = var1;
            }

            private static final void run$lambda$0(ApplicationFragment var0) {
               Intrinsics.checkNotNullParameter(var0, "this$0");
               String var6 = DateUtil.INSTANCE.getCurrentDate("HH:mm");
               if (!Intrinsics.areEqual(var6, "23:59") && Intrinsics.areEqual(DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd"), var0.getHomeViewModel().getLastTime())) {
                  BaseRVSimpleAdapter var5 = var0.getHomeViewModel().getDailyPlanAdapter();
                  boolean var2 = false;
                  boolean var1 = var2;
                  if (var5 != null) {
                     var1 = var2;
                     if (var5.getItemCount() == 0) {
                        var1 = true;
                     }
                  }

                  if (!var1 || ((FragmentApplicationBinding)var0.getBinding()).cslDailyPlan.getVisibility() != 0) {
                     var0.updateDailyPlanList();
                     return;
                  }
               }

               Calendar var9 = Calendar.getInstance();
               if (Intrinsics.areEqual(var6, "23:59")) {
                  var9.add(5, 1);
                  var0.getHomeViewModel().getAlarmList().clear();
                  ClockProvider var7 = var0.mProvider;
                  if (var7 != null) {
                     var7.deleteAlarms((Callback)(new Callback.Stub() {
                        public void onFail() {
                        }

                        public void onSuccess() {
                           Log.d("闹钟提示:", "删除所有闹钟成功");
                        }
                     }));
                  }
               }

               boolean var3 = Intrinsics.areEqual(var6, "23:59");
               boolean var4 = Intrinsics.areEqual(var6, "00:00");
               HomePageViewModel var8 = var0.getHomeViewModel();
               Date var10 = var9.getTime();
               Intrinsics.checkNotNullExpressionValue(var10, "calendar.time");
               var8.getDailyPlan(DateUtil.getStringByFormat(var10, "yyyy-MM-dd"), var3 ^ true, var4 ^ true);
            }

            public void run() {
               if (this.this$0.getActivity() != null) {
                  FragmentActivity var1 = this.this$0.getActivity();
                  if (var1 != null) {
                     var1.runOnUiThread(new ApplicationFragment$initData$1$$ExternalSyntheticLambda0(this.this$0));
                  }

               }
            }
         }), 30000L, 30000L);
         Context var3 = this.getContext();
         if (var3 != null) {
            ClockProvider var2 = this.mProvider;
            if (var2 != null) {
               var2.bind(var3, (ConnectionCallback)(new ConnectionCallback(this) {
                  final ApplicationFragment this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void onConnection() {
                     ClockProvider var1 = this.this$0.mProvider;
                     if (var1 != null) {
                        var1.setAppId(AppManagerKt.getAppPackageName());
                     }

                     var1 = this.this$0.mProvider;
                     if (var1 != null) {
                        var1.isLogin(true);
                     }

                     var1 = this.this$0.mProvider;
                     if (var1 != null) {
                        var1.setImei(AppManagerKt.getIMEI());
                     }

                     var1 = this.this$0.mProvider;
                     if (var1 != null) {
                        var1.setToken(TPSKV.INSTANCE.getToken());
                     }

                     if (this.this$0.getHomeViewModel().getAlarmList().isEmpty()) {
                        var1 = this.this$0.mProvider;
                        if (var1 != null) {
                           var1.deleteAlarms((Callback)(new Callback.Stub() {
                              public void onFail() {
                              }

                              public void onSuccess() {
                                 Log.d("闹钟提示:", "删除所有闹钟成功");
                              }
                           }));
                        }
                     }

                  }

                  public void onDisConnection() {
                     L.d("UiStateActivity------>onConnection: 闹钟服务绑定失败");
                  }
               }));
            }
         }

      }
   }

   public void initObserve() {
      super.initObserve();
      MutableLiveData var2 = this.guideShowEndState;
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new ApplicationFragment$$ExternalSyntheticLambda7((Function1)(new Function1<Boolean, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Boolean var1) {
            Intrinsics.checkNotNullExpressionValue(var1, "it");
            if (var1) {
               PlanWarehouseBean var5 = this.this$0.getAddDailyPlanViewModel().getPlanWarehouseBean();
               Context var3;
               LauncherNotificationService.Companion var13;
               Unit var14;
               if (var5 != null) {
                  label52: {
                     ApplicationFragment var6 = this.this$0;
                     Integer var11 = var5.getConfirmed();
                     if (var11 != null && var11 == 0) {
                        CharSequence var12 = (CharSequence)var5.getPlanId();
                        boolean var2;
                        if (var12 != null && var12.length() != 0) {
                           var2 = false;
                        } else {
                           var2 = true;
                        }

                        if (!var2) {
                           Context var7 = var6.getContext();
                           String var16 = "";
                           String var15;
                           if (var7 != null) {
                              Calendar var8 = Calendar.getInstance();
                              DateUtil var9 = DateUtil.INSTANCE;
                              String var4 = var5.getStartTime();
                              var15 = var4;
                              if (var4 == null) {
                                 var15 = "";
                              }

                              var8.setTime(var9.getDateByFormat(var15, "yyyy-MM-dd"));
                              Calendar var18 = Calendar.getInstance();
                              DateUtil var10 = DateUtil.INSTANCE;
                              var4 = var5.getEndTime();
                              var15 = var4;
                              if (var4 == null) {
                                 var15 = "";
                              }

                              var18.setTime(var10.getDateByFormat(var15, "yyyy-MM-dd"));
                              var15 = var7.getString(2131820882, new Object[]{var8.get(2) + 1, var8.get(5)});
                              Intrinsics.checkNotNullExpressionValue(var15, "context.getString(\n     …                        )");
                              var4 = var7.getString(2131820882, new Object[]{var18.get(2) + 1, var18.get(5)});
                              Intrinsics.checkNotNullExpressionValue(var4, "context.getString(\n     …                        )");
                              Intrinsics.checkNotNullExpressionValue(var7, "context");
                              (new ConfirmWeekPlantDialog(var7)).setContent(var15, var4, TPSKV.INSTANCE.getStudentName(), var5.getPlanMonth(), var5.getSeq()).setOnCancelListener((Function0)(new Function0<Unit>(var7) {
                                 final Context $context;

                                 {
                                    this.$context = var1;
                                 }

                                 public final void invoke() {
                                    LauncherNotificationService.Companion var1 = LauncherNotificationService.Companion;
                                    Context var2 = this.$context;
                                    Intrinsics.checkNotNullExpressionValue(var2, "context");
                                    var1.sendStartReceivePushMsg(var2, true);
                                 }
                              })).setOnConfirmListener((Function0)(new Function0<Unit>(var7, var6) {
                                 final Context $context;
                                 final ApplicationFragment this$0;

                                 {
                                    this.$context = var1;
                                    this.this$0 = var2;
                                 }

                                 public final void invoke() {
                                    LauncherNotificationService.Companion var1 = LauncherNotificationService.Companion;
                                    Context var2 = this.$context;
                                    Intrinsics.checkNotNullExpressionValue(var2, "context");
                                    var1.sendStartReceivePushMsg(var2, true);
                                    FragmentActivity var3 = this.this$0.getActivity();
                                    if (var3 != null) {
                                       PlanHomeActivity.Companion.start$default(PlanHomeActivity.Companion, (Activity)var3, "plan_week", (String)null, 4, (Object)null);
                                    }

                                 }
                              })).show();
                           }

                           AddDailyPlanViewModel var17 = var6.getAddDailyPlanViewModel();
                           var15 = var5.getPlanId();
                           if (var15 == null) {
                              var15 = var16;
                           }

                           var17.weeklyConfirmPop(var15);
                           var5.setConfirmed(1);
                           var14 = Unit.INSTANCE;
                           break label52;
                        }
                     }

                     var3 = var6.getContext();
                     if (var3 != null) {
                        var13 = LauncherNotificationService.Companion;
                        Intrinsics.checkNotNullExpressionValue(var3, "context");
                        var13.sendStartReceivePushMsg(var3, true);
                        var14 = Unit.INSTANCE;
                     } else {
                        var14 = null;
                     }
                  }

                  if (var14 != null) {
                     return;
                  }
               }

               var3 = this.this$0.getContext();
               if (var3 != null) {
                  var13 = LauncherNotificationService.Companion;
                  Intrinsics.checkNotNullExpressionValue(var3, "context");
                  var13.sendStartReceivePushMsg(var3, true);
                  var14 = Unit.INSTANCE;
               }
            }

         }
      })));
      this.getAddDailyPlanViewModel().getWeeklyPlanAuthorityResult().observe(var1, new ApplicationFragment$$ExternalSyntheticLambda9((Function1)(new Function1<List<? extends PlanWarehousePermissionsBean>, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<PlanWarehousePermissionsBean> var1) {
            Unit var10;
            if (var1 != null) {
               ApplicationFragment var4 = this.this$0;
               boolean var3 = ((Collection)var1).isEmpty();
               boolean var2 = true;
               Group var5;
               TabLayout var6;
               ImageView var8;
               if (var3 ^ true && ((PlanWarehousePermissionsBean)var1.get(0)).getShowWeeklyPlan()) {
                  var4.guideShowList.add(new GuideShowBean(ShowType.SHOW_TYPE_GUIDE, 8, false, false, (String)null, 0, 60, (DefaultConstructorMarker)null));
                  if (var4.haveDailyPlanGuide) {
                     var4.guideShowList.add(new GuideShowBean(ShowType.SHOW_TYPE_GUIDE, 7, false, false, (String)null, 0, 60, (DefaultConstructorMarker)null));
                  } else {
                     var4.guideShowList.add(new GuideShowBean(ShowType.SHOW_TYPE_GUIDE, 3, false, false, (String)null, 0, 60, (DefaultConstructorMarker)null));
                  }

                  ((FragmentApplicationBinding)var4.getBinding()).ivPlantContent.setBackgroundResource(2131624067);
                  var8 = ((FragmentApplicationBinding)var4.getBinding()).ivPlantContent;
                  Intrinsics.checkNotNullExpressionValue(var8, "binding.ivPlantContent");
                  ThemeExpandKt.setViewThemeIcon$default((View)var8, "theme_home_launcher_bg_plant_week_header_tip", false, false, 4, (Object)null);
                  var6 = ((FragmentApplicationBinding)var4.getBinding()).tabLayoutContainer;
                  Intrinsics.checkNotNullExpressionValue(var6, "binding.tabLayoutContainer");
                  ViewKt.visible((View)var6);
                  if (!var4.haveDailyPlan) {
                     TabLayout.Tab var9 = ((FragmentApplicationBinding)var4.getBinding()).tabLayoutContainer.getTabAt(1);
                     if (var9 == null || !var9.isSelected()) {
                        var2 = false;
                     }

                     if (var2) {
                        var5 = ((FragmentApplicationBinding)var4.getBinding()).groupAddPlan;
                        Intrinsics.checkNotNullExpressionValue(var5, "binding.groupAddPlan");
                        ViewKt.gone((View)var5);
                     }
                  }

                  var4.updateWeekPlantView();
               } else {
                  if (!var4.haveDailyPlan) {
                     var5 = ((FragmentApplicationBinding)var4.getBinding()).groupAddPlan;
                     Intrinsics.checkNotNullExpressionValue(var5, "binding.groupAddPlan");
                     ViewKt.visible((View)var5);
                  }

                  var6 = ((FragmentApplicationBinding)var4.getBinding()).tabLayoutContainer;
                  Intrinsics.checkNotNullExpressionValue(var6, "binding.tabLayoutContainer");
                  ViewKt.gone((View)var6);
                  var5 = ((FragmentApplicationBinding)var4.getBinding()).groupWeekPlan;
                  Intrinsics.checkNotNullExpressionValue(var5, "binding.groupWeekPlan");
                  ViewKt.gone((View)var5);
                  var5 = ((FragmentApplicationBinding)var4.getBinding()).groupWeekPlanChinese;
                  Intrinsics.checkNotNullExpressionValue(var5, "binding.groupWeekPlanChinese");
                  ViewKt.gone((View)var5);
                  var5 = ((FragmentApplicationBinding)var4.getBinding()).groupWeekPlanEnglish;
                  Intrinsics.checkNotNullExpressionValue(var5, "binding.groupWeekPlanEnglish");
                  ViewKt.gone((View)var5);
                  var5 = ((FragmentApplicationBinding)var4.getBinding()).groupWeekPlanNew;
                  Intrinsics.checkNotNullExpressionValue(var5, "binding.groupWeekPlanNew");
                  ViewKt.gone((View)var5);
                  var5 = ((FragmentApplicationBinding)var4.getBinding()).groupWeekPlanCountDown;
                  Intrinsics.checkNotNullExpressionValue(var5, "binding.groupWeekPlanCountDown");
                  ViewKt.gone((View)var5);
                  TextView var7 = ((FragmentApplicationBinding)var4.getBinding()).tvCommented;
                  Intrinsics.checkNotNullExpressionValue(var7, "binding.tvCommented");
                  ViewKt.gone((View)var7);
                  var8 = ((FragmentApplicationBinding)var4.getBinding()).ivCommentedStatus;
                  Intrinsics.checkNotNullExpressionValue(var8, "binding.ivCommentedStatus");
                  ViewKt.gone((View)var8);
                  var8 = ((FragmentApplicationBinding)var4.getBinding()).ivCommentedModify;
                  Intrinsics.checkNotNullExpressionValue(var8, "binding.ivCommentedModify");
                  ViewKt.gone((View)var8);
                  ((FragmentApplicationBinding)var4.getBinding()).ivAddPlanTip.setBackgroundResource(2131624062);
                  var8 = ((FragmentApplicationBinding)var4.getBinding()).ivAddPlanTip;
                  Intrinsics.checkNotNullExpressionValue(var8, "binding.ivAddPlanTip");
                  ThemeExpandKt.setViewThemeIcon$default((View)var8, "theme_home_launcher_bg_plant_day_tip", false, false, 4, (Object)null);
                  ((FragmentApplicationBinding)var4.getBinding()).ivAddPlan.setBackgroundResource(2131624158);
                  var8 = ((FragmentApplicationBinding)var4.getBinding()).ivAddPlan;
                  Intrinsics.checkNotNullExpressionValue(var8, "binding.ivAddPlan");
                  ThemeExpandKt.setViewThemeIcon$default((View)var8, "theme_home_main_daily_plan_tips_add", false, false, 4, (Object)null);
                  ((FragmentApplicationBinding)var4.getBinding()).ivPlantContent.setBackgroundResource(2131624061);
                  var8 = ((FragmentApplicationBinding)var4.getBinding()).ivPlantContent;
                  Intrinsics.checkNotNullExpressionValue(var8, "binding.ivPlantContent");
                  ThemeExpandKt.setViewThemeIcon$default((View)var8, "theme_home_launcher_bg_plant_day_header_tip", false, false, 4, (Object)null);
                  if (var4.haveDailyPlanGuide) {
                     var4.guideShowList.add(new GuideShowBean(ShowType.SHOW_TYPE_GUIDE, 0, false, false, (String)null, 0, 60, (DefaultConstructorMarker)null));
                  }
               }

               var10 = Unit.INSTANCE;
            } else {
               var10 = null;
            }

            if (var10 == null) {
               ApplicationFragment var11 = this.this$0;
               if (var11.haveDailyPlanGuide) {
                  var11.guideShowList.add(new GuideShowBean(ShowType.SHOW_TYPE_GUIDE, 0, false, false, (String)null, 0, 60, (DefaultConstructorMarker)null));
               }
            }

            this.this$0.showGuideView();
         }
      })));
      BaseViewModel var3 = (BaseViewModel)this.getHomeViewModel();
      if (var3.getMData().get("get_renew_popup") != null) {
         var3.getMData().remove("get_renew_popup");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("get_renew_popup", var2);
      var2.observe(var1, new ApplicationFragment$$ExternalSyntheticLambda10((Function1)(new Function1<Boolean, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Boolean var1) {
            ApplicationFragment var2 = this.this$0;
            Intrinsics.checkNotNullExpressionValue(var1, "it");
            var2.mRenewPopupState = var1;
            this.this$0.getHomeViewModel().getAppList(false);
         }
      })));
      var3 = (BaseViewModel)this.getHomeViewModel();
      if (var3.getMData().get("pay_info") != null) {
         var3.getMData().remove("pay_info");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("pay_info", var2);
      var2.observe(var1, new ApplicationFragment$$ExternalSyntheticLambda8((Function1)(new Function1<PayInfoBean, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(PayInfoBean var1) {
            String var3 = var1.getRenewFormH5Url().getUrl();
            if (var3 != null) {
               ApplicationFragment var2 = this.this$0;
               Postcard var5 = ARouter.getInstance().build("/web/portrait");
               WebBuilder var7 = new WebBuilder(var3);
               var7.hideSystemUI = false;
               var7.webType = WebType.PAYMENT_WEB;
               var7.titleBar = true;
               var7.screenOrientation = 0;
               var7.keepScreenOn = true;
               JSONObject var4 = new JSONObject();
               var4.put(var2.mPayProductKey, var2.mPayProductType);
               var4.put(var2.mPayBusinessTypeKey, var2.mPayBusinessTypeValue);
               var7.gson = var4.toString();
               Unit var6 = Unit.INSTANCE;
               var5 = var5.withSerializable("webSettingKey", (Serializable)var7.build());
               if (var5 != null) {
                  var5.navigation();
               }
            }

         }
      })));
      var3 = (BaseViewModel)this.getHomeViewModel();
      if (var3.getMData().get("recharge_pay_info") != null) {
         var3.getMData().remove("recharge_pay_info");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("recharge_pay_info", var2);
      var2.observe(var1, new ApplicationFragment$$ExternalSyntheticLambda2((Function1)(new Function1<PayInfoBean, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(PayInfoBean var1) {
            String var3 = var1.getRechargeFormH5Url().getUrl();
            if (var3 != null) {
               ApplicationFragment var2 = this.this$0;
               Postcard var5 = ARouter.getInstance().build("/web/portrait");
               WebBuilder var7 = new WebBuilder(var3);
               var7.hideSystemUI = false;
               var7.webType = WebType.PAYMENT_WEB;
               var7.titleBar = true;
               var7.screenOrientation = 0;
               var7.keepScreenOn = true;
               JSONObject var4 = new JSONObject();
               var4.put(var2.mPayProductKey, var2.mPayProductType);
               var4.put(var2.mPayBusinessTypeKey, var2.mPayBusinessTypeValue);
               var7.gson = var4.toString();
               Unit var6 = Unit.INSTANCE;
               var5 = var5.withSerializable("webSettingKey", (Serializable)var7.build());
               if (var5 != null) {
                  var5.navigation();
               }
            }

         }
      })));
      LDBus.INSTANCE.multiObservers(var1, "update_portrait", (Function1)(new Function1<Object, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            FragmentActivity var4 = this.this$0.getActivity();
            boolean var3 = false;
            boolean var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (!var4.isFinishing()) {
                  var2 = true;
               }
            }

            if (var2) {
               ImageView var5 = ((FragmentApplicationBinding)this.this$0.getBinding()).imgHeader;
               Intrinsics.checkNotNullExpressionValue(var5, "binding.imgHeader");
               ImageViewKt.bindImageUrl(var5, var1.toString(), 2131165337);
            }

         }
      }));
      LDBus.INSTANCE.multiObservers(var1, "update_daily_data", (Function1)(new Function1<Object, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (TextUtils.isEmpty((CharSequence)var1.toString()) || Intrinsics.areEqual(DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd"), var1.toString())) {
               this.this$0.getHomeViewModel().getDailyPlan(DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd"), true, true);
            }

         }
      }));
      LDBus.INSTANCE.multiObservers(var1, "add_clock_data", (Function1)(new Function1<Object, Unit>(this) {
         final ApplicationFragment this$0;

         // $FF: synthetic method
         public static void $r8$lambda$1hqHCjKbPQ2OSXx0zV7P3AI1yNA(ApplicationFragment var0, Object var1) {
            invoke$lambda$0(var0, var1);
         }

         {
            this.this$0 = var1;
         }

         private static final void invoke$lambda$0(ApplicationFragment var0, Object var1) {
            Intrinsics.checkNotNullParameter(var0, "this$0");
            Intrinsics.checkNotNullParameter(var1, "$it");
            var0.toDealWithAlarms((List)var1);
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ThreadManager.Companion.getINSTANCE().setExecutors(new ApplicationFragment$initObserve$8$$ExternalSyntheticLambda0(this.this$0, var1));
         }
      }));
      LDBus.INSTANCE.multiObservers(var1, "msg_push_click", (Function1)(new Function1<Object, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (var1 instanceof MsgClickEntity) {
               ApplicationFragment var2 = this.this$0;
               MsgClickEntity var6 = (MsgClickEntity)var1;
               ApplicationFragment.bindTrack$default(var2, var6.getPushData(), 1, "143969921094291985060", (String)null, 8, (Object)null);
               String var7 = var6.getPackageName();
               BaseRVSimpleAdapter var3 = this.this$0.getHomeViewModel().getAdapter();
               if (var3 != null) {
                  CopyOnWriteArrayList var8 = var3.getData();
                  if (var8 != null) {
                     Iterable var4 = (Iterable)var8;
                     Collection var9 = (Collection)(new ArrayList());
                     Iterator var5 = var4.iterator();

                     while(var5.hasNext()) {
                        Object var11 = var5.next();
                        if (Intrinsics.areEqual(((ApplicationItem)var11).getPackageName(), var7)) {
                           var9.add(var11);
                        }
                     }

                     List var10 = (List)var9;
                     var2 = this.this$0;
                     if (((Collection)var10).isEmpty() ^ true) {
                        Object var12 = var10.get(0);
                        Intrinsics.checkNotNullExpressionValue(var12, "this[0]");
                        var2.onItemClick((ApplicationItem)var12, var6.getPushData());
                     } else {
                        var2.bindTrack(var6.getPushData(), 2, "143969921094294351392", "应用未安装");
                     }
                  }
               }
            }

         }
      }));
      LDBus.INSTANCE.multiObservers(var1, "AppClick", (Function1)(new Function1<Object, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "packageName");
            if (var1 instanceof String) {
               BaseRVSimpleAdapter var2 = this.this$0.getHomeViewModel().getAdapter();
               if (var2 != null) {
                  CopyOnWriteArrayList var6 = var2.getData();
                  if (var6 != null) {
                     Iterable var3 = (Iterable)var6;
                     Collection var7 = (Collection)(new ArrayList());
                     Iterator var4 = var3.iterator();

                     while(var4.hasNext()) {
                        Object var10 = var4.next();
                        if (Intrinsics.areEqual(((ApplicationItem)var10).getPackageName(), var1)) {
                           var7.add(var10);
                        }
                     }

                     List var8 = (List)var7;
                     ApplicationFragment var5 = this.this$0;
                     Object var9 = var8.get(0);
                     Intrinsics.checkNotNullExpressionValue(var9, "it[0]");
                     ApplicationFragment.onItemClick$default(var5, (ApplicationItem)var9, (String)null, 2, (Object)null);
                  }
               }
            }

         }
      }));
      var3 = (BaseViewModel)this.getHomeViewModel();
      if (var3.getMData().get("desktop_app_list") != null) {
         var3.getMData().remove("desktop_app_list");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("desktop_app_list", var2);
      var2.observe(var1, new ApplicationFragment$$ExternalSyntheticLambda1((Function1)(new Function1<List<? extends ApplicationItem>, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<ApplicationItem> var1) {
            User var4 = new User();
            var4.setId(TPSKV.INSTANCE.getSystemLoginName());
            Sentry.setUser(var4);
            Sentry.captureMessage(JsonUtil.INSTANCE.toJson(var1));
            if (this.this$0.mRenewPopupState) {
               ApplicationFragment var13 = this.this$0;
               Intrinsics.checkNotNullExpressionValue(var1, "list");
               var13.paymentDialog(var1);
            }

            TPS var14 = TPS.INSTANCE;
            Gson var5 = new Gson();
            List var6 = (List)(new ArrayList());
            Intrinsics.checkNotNullExpressionValue(var1, "list");
            Iterable var10 = (Iterable)var1;
            Iterator var7 = var10.iterator();

            while(var7.hasNext()) {
               var6.add(((ApplicationItem)var7.next()).getPackageName());
            }

            Unit var23 = Unit.INSTANCE;
            String var16 = var5.toJson((Object)var6);
            Intrinsics.checkNotNullExpressionValue(var16, "Gson().toJson(mutableLis…     }\n                })");
            var14.set("PACKAGE_NAME_LIST", var16);
            if (this.this$0.getHomeViewModel().isFirstStart()) {
               this.this$0.getHomeViewModel().setFirstStart(false);
               Context var15 = this.this$0.getContext();
               if (var15 != null) {
                  DeskTopUtils.Companion.sendBroadToAllApplication(var15);
               }
            }

            BaseRVSimpleAdapter var22;
            if (AppManagerKt.getDeviceType() == PadType.I4) {
               ApplicationFragment var18 = this.this$0;
               Collection var17 = (Collection)(new ArrayList());
               Iterator var20 = var10.iterator();

               while(true) {
                  boolean var3 = var20.hasNext();
                  boolean var2 = true;
                  ApplicationItem var24;
                  if (!var3) {
                     var18.mInstallationList = CollectionsKt.toMutableList((Collection)CollectionsKt.sortedWith((Iterable)((List)var17), (Comparator)(new Comparator() {
                        public final int compare(T var1, T var2) {
                           return ComparisonsKt.compareValues((Comparable)((ApplicationItem)var1).getSort(), (Comparable)((ApplicationItem)var2).getSort());
                        }
                     })));
                     var18 = this.this$0;
                     var17 = (Collection)(new ArrayList());
                     var20 = var10.iterator();

                     while(var20.hasNext()) {
                        Object var11 = var20.next();
                        var24 = (ApplicationItem)var11;
                        if (!ArraysKt.contains(var18.mSilentInstallVersionTypeList, var24.getVersionType()) && var24.getInstallType() != 1) {
                           var2 = false;
                        } else {
                           var2 = true;
                        }

                        if (var2) {
                           var17.add(var11);
                        }
                     }

                     var18.mSilentInstallationList = CollectionsKt.toMutableList((Collection)((List)var17));
                     var1 = this.this$0.mSilentInstallationList;
                     var5 = null;
                     if (var1 != null) {
                        ApplicationFragment var21 = this.this$0;
                        Iterator var25 = ((Iterable)var1).iterator();

                        while(var25.hasNext()) {
                           var24 = (ApplicationItem)var25.next();
                           if (!AppInstallUtilsKt.isInstallApkByName(var24.getPackageName(), var21.getContext())) {
                              String var12 = var24.getAppSize();
                              if (((CharSequence)var12).length() > 0) {
                                 var2 = true;
                              } else {
                                 var2 = false;
                              }

                              if (var2) {
                                 var21.mSilentInstallationMaxFlushedTimes = var21.calculateInstallTimes(Integer.parseInt(StringsKt.substringBefore$default(var12, '.', (String)null, 2, (Object)null)));
                              }

                              String var9 = var24.getPackageName();
                              var12 = var24.getDownloadLink();
                              if (var12 == null) {
                                 var12 = "";
                              }

                              String var19 = var24.getCheckCode();
                              if (var19 == null) {
                                 var19 = "";
                              }

                              var21.downLoadAndSilentInstall(var9, var12, var19, String.valueOf(var24.getVersionCode()), var24, var21.mSilentInstallationMaxTimes);
                           } else {
                              var21.addInstallItem(var24);
                           }
                        }
                     }

                     var22 = this.this$0.getHomeViewModel().getAdapter();
                     if (var22 != null) {
                        var6 = this.this$0.mInstallationList;
                        var1 = var5;
                        if (var6 != null) {
                           var1 = CollectionsKt.sortedWith((Iterable)var6, (Comparator)(new Comparator() {
                              public final int compare(T var1, T var2) {
                                 return ComparisonsKt.compareValues((Comparable)((ApplicationItem)var1).getSort(), (Comparable)((ApplicationItem)var2).getSort());
                              }
                           }));
                        }

                        var22.setData(var1);
                     }
                     break;
                  }

                  Object var8 = var20.next();
                  var24 = (ApplicationItem)var8;
                  if (ArraysKt.contains(var18.mSilentInstallVersionTypeList, var24.getVersionType()) || var24.getInstallType() == 1) {
                     var2 = false;
                  }

                  if (var2) {
                     var17.add(var8);
                  }
               }
            } else {
               var22 = this.this$0.getHomeViewModel().getAdapter();
               if (var22 != null) {
                  var22.setData(CollectionsKt.sortedWith(var10, (Comparator)(new Comparator() {
                     public final int compare(T var1, T var2) {
                        return ComparisonsKt.compareValues((Comparable)((ApplicationItem)var1).getSort(), (Comparable)((ApplicationItem)var2).getSort());
                     }
                  })));
               }
            }

         }
      })));
      BaseViewModel var4 = (BaseViewModel)this.getHomeViewModel();
      if (var4.getMData().get("ENGLISH_POWER") != null) {
         var4.getMData().remove("ENGLISH_POWER");
      }

      MutableLiveData var5 = new MutableLiveData();
      ((Map)var4.getMData()).put("ENGLISH_POWER", var5);
      var5.observe(var1, new ApplicationFragment$$ExternalSyntheticLambda0((Function1)(new Function1<Map<String, ? extends Object>, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Map<String, ? extends Object> var1) {
            String var2 = String.valueOf(var1.get("msgCode"));
            if (Intrinsics.areEqual(var2, "200.0")) {
               ApplicationItem var3 = this.this$0.currentItem;
               if (var3 != null) {
                  ApplicationFragment.openApp$default(this.this$0, var3, (String)null, 2, (Object)null);
               }
            } else if (Intrinsics.areEqual(var2, "203.0")) {
               Context var4 = this.this$0.getContext();
               if (var4 != null) {
                  ApplicationFragment var5 = this.this$0;
                  (new EnPrimaryPayRenewalDialog(var4)).setRightBtnClick((Function0)(new Function0<Unit>(var5) {
                     final ApplicationFragment this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final void invoke() {
                        this.this$0.getHomeViewModel().getRechargePayInfo();
                     }
                  })).show();
               }
            } else {
               Context var6 = this.this$0.getContext();
               if (var6 != null) {
                  ProcessUtils.Companion.showTipsDialog(var6, String.valueOf(var1.get("msgContent")), String.valueOf(var1.get("msgTitle")));
               }
            }

         }
      })));
      var4 = (BaseViewModel)this.getHomeViewModel();
      if (var4.getMData().get("FLASH_LETTER_POWER") != null) {
         var4.getMData().remove("FLASH_LETTER_POWER");
      }

      var5 = new MutableLiveData();
      ((Map)var4.getMData()).put("FLASH_LETTER_POWER", var5);
      var5.observe(var1, new ApplicationFragment$$ExternalSyntheticLambda3((Function1)(new Function1<Map<String, ? extends Object>, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Map<String, ? extends Object> var1) {
            if (Boolean.parseBoolean(String.valueOf(var1.get("isMeet")))) {
               ApplicationItem var3 = this.this$0.currentItem;
               if (var3 != null) {
                  ApplicationFragment.openApp$default(this.this$0, var3, (String)null, 2, (Object)null);
               }
            } else {
               Context var2 = this.this$0.getContext();
               if (var2 != null) {
                  ProcessUtils.Companion.showTipsDialog$default(ProcessUtils.Companion, var2, String.valueOf(var1.get("errorMsg")), (String)null, 4, (Object)null);
               }
            }

         }
      })));
      var4 = (BaseViewModel)this.getHomeViewModel();
      if (var4.getMData().get("daily_plan_list") != null) {
         var4.getMData().remove("daily_plan_list");
      }

      var5 = new MutableLiveData();
      ((Map)var4.getMData()).put("daily_plan_list", var5);
      var5.observeForever(new ApplicationFragment$$ExternalSyntheticLambda4((Function1)(new Function1<Result<? extends List<? extends DailyPlanItem>>, Unit>(this) {
         final ApplicationFragment this$0;

         // $FF: synthetic method
         public static int $r8$lambda$Bddb5yvZYzkBlZDVLeW_MvJaN9Y(Function2 var0, Object var1, Object var2) {
            return invoke$lambda$1$lambda$0(var0, var1, var2);
         }

         {
            this.this$0 = var1;
         }

         private static final int invoke$lambda$1$lambda$0(Function2 var0, Object var1, Object var2) {
            Intrinsics.checkNotNullParameter(var0, "$tmp0");
            return ((Number)var0.invoke(var1, var2)).intValue();
         }

         public final void invoke(Result<? extends List<DailyPlanItem>> var1) {
            boolean var4 = var1 instanceof Result.Success;
            boolean var3 = true;
            ApplicationFragment var6;
            Group var9;
            if (var4) {
               Result.Success var7 = (Result.Success)var1;
               List var5 = (List)var7.getData();
               int var2;
               if (var5 != null) {
                  var2 = var5.size();
               } else {
                  var2 = 0;
               }

               if (var2 > 0) {
                  this.this$0.haveDailyPlan = true;
                  ((FragmentApplicationBinding)this.this$0.getBinding()).cslDailyPlan.setVisibility(0);
                  ((FragmentApplicationBinding)this.this$0.getBinding()).groupAddPlan.setVisibility(8);
                  List var8 = (List)var7.getData();
                  if (var8 != null) {
                     var6 = this.this$0;
                     BaseRVSimpleAdapter var12 = var6.getHomeViewModel().getDailyPlanAdapter();
                     if (var12 != null) {
                        var12.setData(CollectionsKt.sortedWith((Iterable)var8, new ApplicationFragment$initObserve$14$$ExternalSyntheticLambda0((Function2)null.INSTANCE)));
                     }

                     var6.updateDailyPlanList();
                     if (var8.size() >= 3) {
                        var6.guideShowList.add(new GuideShowBean(ShowType.SHOW_TYPE_GUIDE, 1, false, false, (String)null, 0, 60, (DefaultConstructorMarker)null));
                     }
                  }
               } else {
                  this.this$0.haveDailyPlan = false;
                  ((FragmentApplicationBinding)this.this$0.getBinding()).cslDailyPlan.setVisibility(8);
                  if (this.this$0.showTabWeek()) {
                     var9 = ((FragmentApplicationBinding)this.this$0.getBinding()).groupAddPlan;
                     Intrinsics.checkNotNullExpressionValue(var9, "binding.groupAddPlan");
                     ViewKt.gone((View)var9);
                  } else {
                     var9 = ((FragmentApplicationBinding)this.this$0.getBinding()).groupAddPlan;
                     Intrinsics.checkNotNullExpressionValue(var9, "binding.groupAddPlan");
                     ViewKt.visible((View)var9);
                  }
               }
            } else if (var1 instanceof Result.NoData) {
               this.this$0.haveDailyPlan = false;
               ((FragmentApplicationBinding)this.this$0.getBinding()).cslDailyPlan.setVisibility(8);
               if (this.this$0.showTabWeek()) {
                  var9 = ((FragmentApplicationBinding)this.this$0.getBinding()).groupAddPlan;
                  Intrinsics.checkNotNullExpressionValue(var9, "binding.groupAddPlan");
                  ViewKt.gone((View)var9);
               } else {
                  var9 = ((FragmentApplicationBinding)this.this$0.getBinding()).groupAddPlan;
                  Intrinsics.checkNotNullExpressionValue(var9, "binding.groupAddPlan");
                  ViewKt.visible((View)var9);
               }
            } else if (!Intrinsics.areEqual(DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd"), this.this$0.getHomeViewModel().getLastTime())) {
               this.this$0.haveDailyPlan = true;
               ((FragmentApplicationBinding)this.this$0.getBinding()).cslDailyPlan.setVisibility(0);
               ((FragmentApplicationBinding)this.this$0.getBinding()).groupAddPlan.setVisibility(8);
               BaseRVSimpleAdapter var10 = this.this$0.getHomeViewModel().getDailyPlanAdapter();
               if (var10 != null) {
                  var10.setData(CollectionsKt.emptyList());
               }
            }

            var6 = this.this$0;
            TPS var13 = TPS.INSTANCE;
            StringBuilder var11 = new StringBuilder();
            var11.append((String)this.this$0.guideJsonList.get(0));
            var11.append(TPSKV.INSTANCE.getStudentId());
            if (((Number)var13.get(var11.toString(), 0)).intValue() != 0) {
               var3 = false;
            }

            var6.haveDailyPlanGuide = var3;
            this.this$0.getAddDailyPlanViewModel().getWeeklyPlanAuthority();
         }
      })));
      var3 = (BaseViewModel)this.getHomeViewModel();
      if (var3.getMData().get("app_status") != null) {
         var3.getMData().remove("app_status");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("app_status", var2);
      var2.observe(var1, new ApplicationFragment$$ExternalSyntheticLambda6((Function1)(new Function1<List<? extends EnterIReadingModel>, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<EnterIReadingModel> var1) {
            int var4 = var1.size();
            int var3 = 0;
            int var2 = 0;

            while(true) {
               if (var2 >= var4) {
                  var2 = -1;
                  break;
               }

               String var5 = ((EnterIReadingModel)var1.get(var2)).getPackageName();
               if (!TextUtils.isEmpty((CharSequence)var5) && Intrinsics.areEqual("com.tpln.ichinese", var5)) {
                  var3 = ((EnterIReadingModel)var1.get(var2)).getIsEnter();
                  break;
               }

               ++var2;
            }

            if (var3 == 1) {
               this.this$0.checkChinese();
            } else if (var2 != -1 && !TextUtils.isEmpty((CharSequence)((EnterIReadingModel)var1.get(var2)).getMessage())) {
               Context var6 = this.this$0.getContext();
               if (var6 != null) {
                  ProcessUtils.Companion.showTipsDialog$default(ProcessUtils.Companion, var6, String.valueOf(((EnterIReadingModel)var1.get(var2)).getMessage()), (String)null, 4, (Object)null);
               }
            } else {
               UIExtsKt.toast((Fragment)this.this$0, 2131820708);
            }

         }
      })));
      this.getHomeViewModel().getLiveDataBlackFuncListConfig().observe(var1, new ApplicationFragment$$ExternalSyntheticLambda5((Function1)(new Function1<List<FunctionSwitchBean>, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<FunctionSwitchBean> var1) {
            if (BlackFuncUtil.INSTANCE.getDailyPlan()) {
               ConstraintLayout var3 = ((FragmentApplicationBinding)this.this$0.getBinding()).clPlan;
               Integer var4 = 0;
               ((Number)var4).intValue();
               if (!(Boolean)TPS.INSTANCE.get(LoginUtils.Companion.getIS_SHOW_PLAN(), true)) {
                  var4 = null;
               }

               int var2;
               if (var4 != null) {
                  var2 = var4;
               } else {
                  var2 = 8;
               }

               var3.setVisibility(var2);
            } else {
               ConstraintLayout var5 = ((FragmentApplicationBinding)this.this$0.getBinding()).clPlan;
               Intrinsics.checkNotNullExpressionValue(var5, "binding.clPlan");
               ViewKt.gone((View)var5);
            }

            if (BlackFuncUtil.INSTANCE.getNettyMsgPush()) {
               if (VERSION.SDK_INT >= 23 && Settings.canDrawOverlays(this.this$0.getContext())) {
                  BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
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
                  FloatWindowManager.INSTANCE.showBell();
               }
            } else {
               FloatWindowManager.INSTANCE.onDestroy();
            }

            this.this$0.getAppData();
         }
      })));
   }

   public void initView() {
      ((FragmentApplicationBinding)this.getBinding()).ivAddPlanTip.setBackgroundResource(2131624062);
      ImageView var3 = ((FragmentApplicationBinding)this.getBinding()).ivAddPlanTip;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivAddPlanTip");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_home_launcher_bg_plant_day_tip", false, false, 4, (Object)null);
      ((FragmentApplicationBinding)this.getBinding()).ivAddPlan.setBackgroundResource(2131624158);
      var3 = ((FragmentApplicationBinding)this.getBinding()).ivAddPlan;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivAddPlan");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_home_main_daily_plan_tips_add", false, false, 4, (Object)null);
      ((FragmentApplicationBinding)this.getBinding()).ivPlantContent.setBackgroundResource(2131624061);
      var3 = ((FragmentApplicationBinding)this.getBinding()).ivPlantContent;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivPlantContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_home_launcher_bg_plant_day_header_tip", false, false, 4, (Object)null);
      var3 = ((FragmentApplicationBinding)this.getBinding()).imgHeader;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.imgHeader");
      ImageViewKt.bindImageUrl(var3, TPSKV.INSTANCE.getPortraitUrl(), 2131165337);
      ((FragmentApplicationBinding)this.getBinding()).tvUserName.setText((CharSequence)TPSKV.INSTANCE.getStudentName());
      ViewKt.clickDelay$default((View)((FragmentApplicationBinding)this.getBinding()).tvCommented, (Function1)(new Function1<TextView, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Context var3 = this.this$0.getContext();
            if (var3 != null) {
               ApplicationFragment var2 = this.this$0;
               if (var2.getAddDailyPlanViewModel().getPlanWarehouseBean() != null) {
                  CommentMessageDialog.showDataTip$default(new CommentMessageDialog(var3), false, 1, (Object)null).setOnCancelListener((Function0)(new Function0<Unit>(var2) {
                     final ApplicationFragment this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final void invoke() {
                        this.this$0.getAddDailyPlanViewModel().getTodayWeeklyPlanProgress();
                     }
                  })).show();
               }
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentApplicationBinding)this.getBinding()).imgHeaderBg, (Function1)(new Function1<ImageView, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.isClickPersonalState = true;
            if (this.this$0.versionManager.isShow()) {
               UIExtsKt.toast$default(this.this$0.getContext(), 2131821021, 0, 2, (Object)null);
            } else {
               FragmentActivity var2 = this.this$0.getActivity();
               if (var2 != null) {
                  this.this$0.startActivity(new Intent((Context)var2, PersonCenterActivity.class));
               }

            }
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentApplicationBinding)this.getBinding()).ivAddPlan, (Function1)(new Function1<ImageView, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            TabLayout var6 = ((FragmentApplicationBinding)this.this$0.getBinding()).tabLayoutContainer;
            Intrinsics.checkNotNullExpressionValue(var6, "binding.tabLayoutContainer");
            FragmentActivity var11;
            if (ViewKt.isVisible((View)var6)) {
               var6 = ((FragmentApplicationBinding)this.this$0.getBinding()).tabLayoutContainer;
               boolean var3 = true;
               TabLayout.Tab var7 = var6.getTabAt(1);
               boolean var2;
               if (var7 != null && var7.isSelected()) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  PlanWarehousePermissionsBean var4 = this.this$0.getAddDailyPlanViewModel().getPlanWarehousePermissionsBean();
                  if (var4 != null) {
                     ApplicationFragment var8;
                     label67: {
                        var8 = this.this$0;
                        Iterable var12 = (Iterable)var4.getWeekPlanProductInfoVo();
                        if (!(var12 instanceof Collection) || !((Collection)var12).isEmpty()) {
                           Iterator var13 = var12.iterator();

                           while(var13.hasNext()) {
                              WeekPlanProductInfoVo var5 = (WeekPlanProductInfoVo)var13.next();
                              if (Intrinsics.areEqual(var5.getExpired(), false) && Intrinsics.areEqual(var5.getAllowShow(), true)) {
                                 var2 = true;
                              } else {
                                 var2 = false;
                              }

                              if (var2) {
                                 var2 = var3;
                                 break label67;
                              }
                           }
                        }

                        var2 = false;
                     }

                     if (var2) {
                        FragmentActivity var14 = var8.getActivity();
                        if (var14 != null) {
                           var8.startActivity(new Intent((Context)var14, AddWeekPlanActivity.class));
                        }
                     } else {
                        Context var15 = var8.getContext();
                        if (var15 != null) {
                           String var16 = var8.getResources().getString(2131820856);
                           String var9 = var8.getResources().getString(2131820780);
                           Intrinsics.checkNotNullExpressionValue(var15, "context");
                           DeskTopCommonDialog var10 = new DeskTopCommonDialog(var15, var16, 2131820857, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, var9, false, false, 0, 0, (String)null, (String)null, 130008, (DefaultConstructorMarker)null);
                           var10.setClickEvent((Function0)(new Function0<Unit>(var10) {
                              final DeskTopCommonDialog $dialog;

                              {
                                 this.$dialog = var1;
                              }

                              public final void invoke() {
                                 this.$dialog.dismiss();
                              }
                           }));
                           var10.show();
                        }
                     }
                  }
               } else {
                  var11 = this.this$0.getActivity();
                  if (var11 != null) {
                     PlanHomeActivity.Companion.start$default(PlanHomeActivity.Companion, (Activity)var11, "plan_daily", (String)null, 4, (Object)null);
                  }
               }
            } else {
               var11 = this.this$0.getActivity();
               if (var11 != null) {
                  this.this$0.startActivity(new Intent((Context)var11, PlanHomeActivity.class));
               }
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentApplicationBinding)this.getBinding()).clPlan, (Function1)(new Function1<ConstraintLayout, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ConstraintLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            TabLayout var6 = ((FragmentApplicationBinding)this.this$0.getBinding()).tabLayoutContainer;
            Intrinsics.checkNotNullExpressionValue(var6, "binding.tabLayoutContainer");
            FragmentActivity var7;
            if (!ViewKt.isVisible((View)var6)) {
               var7 = this.this$0.getActivity();
               if (var7 != null) {
                  this.this$0.startActivity(new Intent((Context)var7, PlanHomeActivity.class));
               }

            } else {
               var7 = this.this$0.getActivity();
               if (var7 != null) {
                  ApplicationFragment var3 = this.this$0;
                  PlanHomeActivity.Companion var4 = PlanHomeActivity.Companion;
                  Activity var5 = (Activity)var7;
                  var6 = ((FragmentApplicationBinding)var3.getBinding()).tabLayoutContainer;
                  boolean var2 = true;
                  TabLayout.Tab var8 = var6.getTabAt(1);
                  if (var8 == null || !var8.isSelected()) {
                     var2 = false;
                  }

                  String var9;
                  if (var2) {
                     var9 = "plan_week";
                  } else {
                     var9 = "plan_daily";
                  }

                  PlanWarehouseBean var10 = var3.getAddDailyPlanViewModel().getPlanWarehouseBean();
                  String var11;
                  if (var10 != null) {
                     var11 = var10.getPlanId();
                  } else {
                     var11 = null;
                  }

                  var4.start(var5, var9, var11);
               }

            }
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentApplicationBinding)this.getBinding()).tvAdd, (Function1)(new Function1<TextView, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            FragmentKt.open((Fragment)this.this$0, AddDailyPlanActivity.class, (new Intent()).putExtra("from", 0));
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentApplicationBinding)this.getBinding()).tvReCreate, (Function1)(new Function1<TextView, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            FragmentActivity var2 = this.this$0.getActivity();
            if (var2 != null) {
               this.this$0.startActivity(new Intent((Context)var2, AddWeekPlanActivity.class));
            }

         }
      }), 0, 0, false, 14, (Object)null);
      this.aboutChineseReceiver();
      Context var5;
      if (this.getHomeViewModel().getAdapter() == null) {
         var5 = this.getContext();
         if (var5 != null) {
            this.getHomeViewModel().setAdapter((BaseRVSimpleAdapter)(new BaseRVSimpleAdapter<ApplicationItem, LayoutAppItemAllBinding>(var5, new Function2<Integer, ApplicationItem, Unit>(this) {
               final ApplicationFragment this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(int var1, ApplicationItem var2) {
                  Intrinsics.checkNotNullParameter(var2, "applicationItem");
                  ApplicationFragment.onItemClick$default(this.this$0, var2, (String)null, 2, (Object)null);
               }
            }) {
               final Context $context;

               {
                  this.$context = var1;
                  Intrinsics.checkNotNullExpressionValue(var1, "context");
               }

               private final void showDefaultAppIcon(ApplicationItem var1, LayoutAppItemAllBinding var2) {
                  if (TextUtils.isEmpty((CharSequence)var1.getAppIconLink())) {
                     var2.appicon.setImageResource(2131231112);
                  } else {
                     GlideHelper var3 = GlideHelper.INSTANCE;
                     RoundImageView var4 = var2.appicon;
                     Intrinsics.checkNotNullExpressionValue(var4, "binding.appicon");
                     var3.showSpecifyRoundImageView((ImageView)var4, var1.getAppIconLink(), 0, 2131231112, RoundDirection.ALL);
                  }

               }

               public void bindOtherViewIfNeed(LayoutAppItemAllBinding var1, ApplicationItem var2, int var3) {
                  Intrinsics.checkNotNullParameter(var1, "binding");
                  Intrinsics.checkNotNullParameter(var2, "t");
                  super.bindOtherViewIfNeed((ViewDataBinding)var1, var2, var3);
                  var1.tvAppName.setText((CharSequence)var2.getAppName());
                  TextView var5 = var1.tvAppName;
                  Intrinsics.checkNotNullExpressionValue(var5, "binding.tvAppName");
                  ThemeExpandKt.setViewThemeDrawableColor$default((View)var5, "theme_login_color_app_item", (String)null, 0.0F, 6, (Object)null);
                  boolean var4 = LoginUtils.Companion.isApplicationAvilible(this.$context, var2.getPackageName());
                  byte var6 = 0;
                  if (!var4) {
                     var1.llApplicationDownload.setVisibility(0);
                  } else {
                     var1.llApplicationDownload.setVisibility(8);
                  }

                  RoundImageView var7 = var1.imgNopower;
                  if (var2.getPowerStatus()) {
                     var6 = 8;
                  }

                  var7.setVisibility(var6);
                  this.showDefaultAppIcon(var2, var1);
               }
            }));
         }
      }

      var5 = this.getContext();
      if (var5 != null) {
         ((FragmentApplicationBinding)this.getBinding()).recylerview.setLayoutManager((RecyclerView.LayoutManager)(new GridLayoutManager(var5, 4)));
      }

      ((FragmentApplicationBinding)this.getBinding()).recylerview.setAdapter((RecyclerView.Adapter)this.getHomeViewModel().getAdapter());
      if (this.getHomeViewModel().getDailyPlanAdapter() == null) {
         var5 = this.getContext();
         if (var5 != null) {
            this.getHomeViewModel().setDailyPlanAdapter((BaseRVSimpleAdapter)(new BaseRVSimpleAdapter<DailyPlanItem, MainItemDailyPlanBinding>(var5, this, new Function2<Integer, DailyPlanItem, Unit>(this) {
               final ApplicationFragment this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(int var1, DailyPlanItem var2) {
                  Intrinsics.checkNotNullParameter(var2, "<anonymous parameter 1>");
                  FragmentActivity var3 = this.this$0.getActivity();
                  if (var3 != null) {
                     ApplicationFragment var5 = this.this$0;
                     TabLayout var4 = ((FragmentApplicationBinding)var5.getBinding()).tabLayoutContainer;
                     Intrinsics.checkNotNullExpressionValue(var4, "binding.tabLayoutContainer");
                     if (ViewKt.isVisible((View)var4)) {
                        PlanHomeActivity.Companion.start$default(PlanHomeActivity.Companion, (Activity)var3, "plan_daily", (String)null, 4, (Object)null);
                     } else {
                        var5.startActivity(new Intent((Context)var3, PlanHomeActivity.class));
                     }
                  }

               }
            }) {
               final ApplicationFragment this$0;

               {
                  this.this$0 = var2;
                  Intrinsics.checkNotNullExpressionValue(var1, "context");
               }

               public void bindOtherViewIfNeed(MainItemDailyPlanBinding var1, DailyPlanItem var2, int var3) {
                  Intrinsics.checkNotNullParameter(var1, "binding");
                  Intrinsics.checkNotNullParameter(var2, "t");
                  super.bindOtherViewIfNeed((ViewDataBinding)var1, var2, var3);
                  int var5 = this.this$0.nextPoint;
                  byte var4 = 0;
                  TextView var6;
                  ImageView var9;
                  if (var5 == var3) {
                     var1.tvTips.setVisibility(0);
                     var1.tvTips.setText((CharSequence)var2.getPlanName());
                     var6 = var1.tvTips;
                     Intrinsics.checkNotNullExpressionValue(var6, "binding.tvTips");
                     ThemeExpandKt.setViewThemeIcon$default((View)var6, "theme_home_item_tips_bg", false, false, 6, (Object)null);
                     var1.tvTips2.setVisibility(4);
                     var1.imgPoint.setImageResource(2131624160);
                     var9 = var1.imgPoint;
                     Intrinsics.checkNotNullExpressionValue(var9, "binding.imgPoint");
                     ThemeExpandKt.setViewThemeIcon$default((View)var9, "theme_home_main_item_point_check", false, false, 6, (Object)null);
                  } else {
                     var1.tvTips.setVisibility(4);
                     var1.tvTips2.setVisibility(0);
                     var6 = var1.tvTips2;
                     Intrinsics.checkNotNullExpressionValue(var6, "binding.tvTips2");
                     ThemeExpandKt.setViewThemeColor((View)var6, "theme_common_color_line_spilt");
                     var1.tvTips2.setText((CharSequence)var2.getPlanName());
                     var1.imgPoint.setImageResource(2131624161);
                     var9 = var1.imgPoint;
                     Intrinsics.checkNotNullExpressionValue(var9, "binding.imgPoint");
                     ThemeExpandKt.setViewThemeIcon$default((View)var9, "theme_home_main_item_point_uncheck", false, false, 6, (Object)null);
                  }

                  var9 = var1.imgClockIn;
                  byte var8;
                  if (var2.getPlanStatus() == 1) {
                     var8 = var4;
                  } else {
                     var8 = 8;
                  }

                  var9.setVisibility(var8);
                  var1.tvTime.setText((CharSequence)var2.getPlanStartTime());
                  TextView var7 = var1.tvTime;
                  Intrinsics.checkNotNullExpressionValue(var7, "binding.tvTime");
                  ThemeExpandKt.setViewThemeColor((View)var7, "theme_common_color_line");
               }
            }));
         }
      }

      Context var4 = this.getContext();
      int var1 = 0;
      if (var4 != null) {
         RecyclerView var7 = ((FragmentApplicationBinding)this.getBinding()).rclDailyPlan;
         LinearLayoutManager var6 = new LinearLayoutManager(var4);
         var6.setOrientation(0);
         var7.setLayoutManager((RecyclerView.LayoutManager)var6);
      }

      ((FragmentApplicationBinding)this.getBinding()).rclDailyPlan.setAdapter((RecyclerView.Adapter)this.getHomeViewModel().getDailyPlanAdapter());
      int var2 = ((FragmentApplicationBinding)this.getBinding()).tabLayoutContainer.getTabCount();
      if (var2 >= 0) {
         while(true) {
            TabLayout.Tab var8 = ((FragmentApplicationBinding)this.getBinding()).tabLayoutContainer.getTabAt(var1);
            if (var8 != null) {
               this.hideToolTipText(var8);
            }

            if (var1 == var2) {
               break;
            }

            ++var1;
         }
      }

      ((FragmentApplicationBinding)this.getBinding()).tabLayoutContainer.addOnTabSelectedListener((TabLayout.OnTabSelectedListener)(new TabLayout.OnTabSelectedListener(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onTabReselected(TabLayout.Tab var1) {
         }

         public void onTabSelected(TabLayout.Tab var1) {
            Intrinsics.checkNotNullParameter(var1, "tab");
            this.this$0.updateWeekPlantView();
            SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, var1);
         }

         public void onTabUnselected(TabLayout.Tab var1) {
         }
      }));
      this.applyTheme();
   }

   public final boolean isShowApplicationDownDialog() {
      return this.versionManager.isShow();
   }

   public void onActivityCreated(Bundle var1) {
      super.onActivityCreated(var1);
      IntentFilter var3 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
      var3.addAction("android.intent.action.PACKAGE_REMOVED");
      var3.addAction("android.intent.action.PACKAGE_REPLACED");
      var3.addDataScheme("package");
      Application var2 = AppManagerKt.getApplication();
      if (var2 != null) {
         var2.registerReceiver(this.mReceiver, var3);
      }

      AppInstallUtilsKt.registerTPPackageReceiver();
   }

   public void onDestroy() {
      super.onDestroy();

      label63: {
         Application var1;
         boolean var10001;
         try {
            var1 = AppManagerKt.getApplication();
         } catch (Exception var7) {
            var10001 = false;
            break label63;
         }

         if (var1 != null) {
            try {
               var1.unregisterReceiver(this.mReceiver);
            } catch (Exception var6) {
               var10001 = false;
               break label63;
            }
         }

         label50: {
            try {
               if (this.openChineseReceiver == null) {
                  break label50;
               }

               var1 = AppManagerKt.getApplication();
            } catch (Exception var5) {
               var10001 = false;
               break label63;
            }

            if (var1 != null) {
               try {
                  var1.unregisterReceiver((BroadcastReceiver)this.openChineseReceiver);
               } catch (Exception var4) {
                  var10001 = false;
                  break label63;
               }
            }
         }

         ClockProvider var8;
         try {
            var8 = this.mProvider;
         } catch (Exception var3) {
            var10001 = false;
            break label63;
         }

         if (var8 != null) {
            try {
               var8.unbind();
            } catch (Exception var2) {
               var10001 = false;
            }
         }
      }

      LottieCompositionCache.getInstance().clear();
      Timer var9 = this.timer;
      if (var9 != null) {
         var9.cancel();
      }

   }

   public void onResume() {
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final ApplicationFragment this$0;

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
      super.onResume();
      Context var1 = this.getContext();
      if (var1 != null) {
         LauncherNotificationService.Companion.sendStartReceivePushMsg(var1, false);
      }

      if (AppManagerKt.getDeviceType() == PadType.Other) {
         UIExtsKt.toast((Fragment)this, 2131821296);
         AboutLoginBroadcast.Companion.toLogin();
      }

      this.isClickPersonalState = false;
      SensorUtilsKt.bindTrack$default("143922495685358623018", MapsKt.mapOf(new Pair[]{TuplesKt.to("code", "143922495685358623018"), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId())}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
      ThemeResourceManager var3 = ThemeResourceManager.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append(ThemeResourceManager.INSTANCE.getThemeResourceZipPath());
      var2.append("theme_resource.zip");
      ThemeResourceManager.initThemeResource$default(var3, var2.toString(), false, (Function0)null.INSTANCE, (Function2)(new Function2<Boolean, String, Unit>(this) {
         final ApplicationFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(boolean var1, String var2) {
            Intrinsics.checkNotNullParameter(var2, "message");
            StringBuilder var3 = new StringBuilder();
            var3.append("initThemeResource finishListener result:");
            var3.append(var1);
            var3.append(", message:");
            var3.append(var2);
            L.e(var3.toString());
            if (var1) {
               ThreadManager.Companion.getINSTANCE().mainThread((Function0)(new Function0<Unit>(this.this$0) {
                  final ApplicationFragment this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     this.this$0.applyTheme();
                  }
               }));
            }

         }
      }), (Function1)null, 18, (Object)null);
      this.getHomeViewModel().getBlackFuncListConfig();
   }

   public void onStop() {
      super.onStop();
      this.showGuideViewRun = false;
   }

   public final void openChineseHere(int var1) {
      CheckAppKt.openChinese((CommonCheckAppFragment)this, var1);
   }

   public void openNewChinese() {
      ApplicationItem var1 = this.currentItem;
      if (var1 != null) {
         openApp$default(this, var1, (String)null, 2, (Object)null);
      }

   }

   public final void setMReceiver(BroadcastReceiver var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.mReceiver = var1;
   }

   public void showError(long var1, String var3) {
      super.showError(var1, var3);
      this.getStateView().setBackgroundResource(2131623977);
      TextView var4 = (TextView)this.getStateView().findViewById(2131296538);
      if (var1 == -1001L) {
         if (var4 != null) {
            var4.setText((CharSequence)this.getResources().getString(2131821184));
         }
      } else if (var1 == -1000L) {
         if (var4 != null) {
            var4.setText((CharSequence)this.getResources().getString(2131820751));
         }
      } else if (var4 != null) {
         var4.setText((CharSequence)this.getResources().getString(2131820751));
      }

   }

   public void showLoading(Integer var1, boolean var2) {
      super.showLoading(var1, var2);
      this.getStateView().setBackgroundColor(this.getResources().getColor(2131100118));
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"},
      d2 = {"Lcom/tpln/clauncher/fragment/ApplicationFragment$Companion;", "", "()V", "APP_NAME", "", "getAPP_NAME", "()Ljava/lang/String;", "newInstance", "Lcom/tpln/clauncher/fragment/ApplicationFragment;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final String getAPP_NAME() {
         return ApplicationFragment.APP_NAME;
      }

      public final ApplicationFragment newInstance() {
         return new ApplicationFragment();
      }
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0002\u0010\u0005J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\"\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\u0010"},
      d2 = {"Lcom/tpln/clauncher/fragment/ApplicationFragment$OpenChineseReceiver;", "Landroid/content/BroadcastReceiver;", "weakReference", "Ljava/lang/ref/WeakReference;", "Lcom/tpln/clauncher/fragment/ApplicationFragment;", "(Ljava/lang/ref/WeakReference;)V", "innerWeak", "getInnerWeak", "()Ljava/lang/ref/WeakReference;", "setInnerWeak", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class OpenChineseReceiver extends BroadcastReceiver {
      private WeakReference<ApplicationFragment> innerWeak;

      public OpenChineseReceiver(WeakReference<ApplicationFragment> var1) {
         Intrinsics.checkNotNullParameter(var1, "weakReference");
         super();
         this.innerWeak = var1;
      }

      public final WeakReference<ApplicationFragment> getInnerWeak() {
         return this.innerWeak;
      }

      public void onReceive(Context var1, Intent var2) {
         ApplicationFragment var4 = (ApplicationFragment)this.innerWeak.get();
         if (var4 != null) {
            Integer var5;
            if (var2 != null) {
               var5 = var2.getIntExtra(ApplicationFragment.Companion.getAPP_NAME(), 0);
            } else {
               var5 = null;
            }

            if (var5 == null || var5 != 0) {
               byte var3 = 1;
               if (var5 == null || var5 != 1) {
                  var3 = 2;
               }

               var4.openChineseHere(var3);
            }
         }

      }

      public final void setInnerWeak(WeakReference<ApplicationFragment> var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.innerWeak = var1;
      }
   }
}
