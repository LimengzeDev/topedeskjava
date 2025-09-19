package com.tpln.sensors;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.data.PersistentLoader;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstDay;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentIdentity;
import com.sensorsdata.analytics.android.sdk.util.AppInfoUtils;
import com.sensorsdata.analytics.android.sdk.util.DeviceUtils;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import com.tope.db.TpDatabaseHelper;
import com.tope.db.core.IDbAccess;
import com.tope.db.dao.SensorsDao;
import com.tope.db.tables.TableSensorsEntity;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.retrofit.RetrofitToolFactory;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u001a$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010\u001a`\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00012\u0018\b\u0002\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u001f\u001a\u00020 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\"2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190$H\u0007\u001ah\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00012\u0018\b\u0002\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\b\b\u0002\u0010&\u001a\u00020\u00132\b\b\u0002\u0010\u001f\u001a\u00020 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\"2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190$\u001a`\u0010'\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00012\u0018\b\u0002\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u001f\u001a\u00020 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\"2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190$H\u0007\u001a\u0016\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020\u0001\u001a8\u0010+\u001a\u00020\u00192&\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110-j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011`.2\u0006\u0010/\u001a\u000200H\u0002\u001aJ\u0010+\u001a\u00020\u00192&\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110-j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011`.2\u0018\b\u0002\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010H\u0002\u001aW\u00101\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110-j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011`.2*\u00102\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110403\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u001104¢\u0006\u0002\u00105\u001a\b\u00106\u001a\u000207H\u0002\u001a(\u00108\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110-j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0011`.H\u0002\u001a\u000e\u00109\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u0001\u001a\u0010\u0010;\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0001H\u0002\u001a\b\u0010<\u001a\u00020\u0001H\u0002\u001a\u001a\u0010=\u001a\u00020\u00192\b\b\u0002\u0010>\u001a\u00020\u00132\b\b\u0002\u0010?\u001a\u00020\u0013\u001a\u0010\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020%H\u0002\u001a\u000e\u0010B\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u0001\u001a:\u0010D\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00012\u0006\u0010C\u001a\u00020\u00012\"\u0010E\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010-j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001`.\u001a\u000e\u0010F\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u0001\u001a\u000e\u0010G\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u0001\u001aM\u0010H\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010I\u001a\u00020\u00012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\"2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190$H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010J\u001a2\u0010K\u001a\u00020\u00192\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\"2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190$\u001aO\u0010L\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010M\u001a\u00020\u00132\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\"2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190$H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010N\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0006\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001b\u0010\b\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"(\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006O"},
   d2 = {"APP_ID", "", "kotlin.jvm.PlatformType", "APP_NAME", "APP_VERSION", "MANUFACTURER", "MODEL", "OS_VERSION", "SA_BATCH_SERVER_URL", "getSA_BATCH_SERVER_URL", "()Ljava/lang/String;", "SA_BATCH_SERVER_URL$delegate", "Lkotlin/Lazy;", "TPHOME", "businessCommonPropertiesStore", "", "", "", "isSensors", "", "isUploading", "mEnableSensors", "sensor_general_url", "sensor_lbs_url", "addBusinessCommonProperty", "", "key", "value", "bindTrack", "code", "propertiesMap", "type", "Lcom/tpln/sensors/SensorType;", "success", "Lkotlin/Function0;", "error", "Lkotlin/Function2;", "", "isDelay", "bindTrackImmediately", "bindUserId2Sensor", "studentId", "studentName", "convertHashMap", "dataMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "item", "Lcom/tope/db/tables/TableSensorsEntity;", "createSensorMap", "pair", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Ljava/util/HashMap;", "generateLibJsonObject", "Lorg/json/JSONObject;", "generatePropertiesJsonObject", "getCodeBySource", "source", "getKey", "getLibDetails", "initSensors", "enableSensors", "enableLog", "isFirstDay", "eventTime", "trackTimerOnCreate", "eventKey", "trackTimerOnDestroy", "propertieMap", "trackTimerPause", "trackTimerResume", "upload", "body", "(Lcom/tpln/sensors/SensorType;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadSensorData", "uploadSensors", "isControlCount", "(Lcom/tpln/sensors/SensorType;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sensors_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class SensorUtilsKt {
   private static final String APP_ID;
   private static final String APP_NAME;
   private static final String APP_VERSION;
   private static final String MANUFACTURER;
   private static final String MODEL;
   private static final String OS_VERSION;
   private static final Lazy SA_BATCH_SERVER_URL$delegate;
   public static final String TPHOME = "tp-home";
   private static final Map<String, Map<String, Object>> businessCommonPropertiesStore;
   private static final boolean isSensors = false;
   private static volatile boolean isUploading;
   private static boolean mEnableSensors;
   public static final String sensor_general_url = "commonPointToKafkaByBatch";
   public static final String sensor_lbs_url = "lbs/commonPointToKafkaByBatch";

   static {
      SA_BATCH_SERVER_URL$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      mEnableSensors = true;
      businessCommonPropertiesStore = (Map)(new LinkedHashMap());
      APP_ID = AppInfoUtils.getProcessName((Context)AppManagerKt.getApplication());
      APP_NAME = AppInfoUtils.getAppName((Context)AppManagerKt.getApplication()).toString();
      APP_VERSION = AppInfoUtils.getAppVersionName((Context)AppManagerKt.getApplication());
      MANUFACTURER = DeviceUtils.getManufacturer();
      MODEL = DeviceUtils.getModel();
      OS_VERSION = DeviceUtils.getOS();
   }

   public static final void addBusinessCommonProperty(String var0, Map<String, ? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var0, "key");
      Intrinsics.checkNotNullParameter(var1, "value");
      businessCommonPropertiesStore.put(var0, var1);
   }

   public static final void bindTrack(String var0) {
      Intrinsics.checkNotNullParameter(var0, "code");
      bindTrack$default(var0, (Map)null, (SensorType)null, (Function0)null, (Function2)null, 30, (Object)null);
   }

   public static final void bindTrack(String var0, Map<String, ? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var0, "code");
      bindTrack$default(var0, var1, (SensorType)null, (Function0)null, (Function2)null, 28, (Object)null);
   }

   public static final void bindTrack(String var0, Map<String, ? extends Object> var1, SensorType var2) {
      Intrinsics.checkNotNullParameter(var0, "code");
      Intrinsics.checkNotNullParameter(var2, "type");
      bindTrack$default(var0, var1, var2, (Function0)null, (Function2)null, 24, (Object)null);
   }

   public static final void bindTrack(String var0, Map<String, ? extends Object> var1, SensorType var2, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "code");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var3, "success");
      bindTrack$default(var0, var1, var2, var3, (Function2)null, 16, (Object)null);
   }

   public static final void bindTrack(String var0, Map<String, ? extends Object> var1, SensorType var2, Function0<Unit> var3, Function2<? super Long, ? super String, Unit> var4) {
      Intrinsics.checkNotNullParameter(var0, "code");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var3, "success");
      Intrinsics.checkNotNullParameter(var4, "error");
      bindTrack(var0, var1, true, var2, var3, var4);
   }

   public static final void bindTrack(String var0, Map<String, ? extends Object> var1, boolean var2, SensorType var3, Function0<Unit> var4, Function2<? super Long, ? super String, Unit> var5) {
      Intrinsics.checkNotNullParameter(var0, "code");
      Intrinsics.checkNotNullParameter(var3, "type");
      Intrinsics.checkNotNullParameter(var4, "success");
      Intrinsics.checkNotNullParameter(var5, "error");
      if (mEnableSensors) {
         Map var6;
         if (var1 == null) {
            var6 = MapsKt.emptyMap();
         } else {
            var6 = var1;
         }

         var6 = MapsKt.plus(var6, businessCommonPropertiesStore);
         if (isSensors) {
            JSONException var10000;
            label55: {
               JSONObject var14;
               boolean var10001;
               try {
                  var14 = new JSONObject();
                  var14.put("code", var0);
               } catch (JSONException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label55;
               }

               if (var1 != null) {
                  Iterator var11;
                  try {
                     var11 = var1.entrySet().iterator();
                  } catch (JSONException var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label55;
                  }

                  while(true) {
                     try {
                        if (!var11.hasNext()) {
                           break;
                        }

                        Map.Entry var13 = (Map.Entry)var11.next();
                        var14.put((String)var13.getKey(), var13.getValue());
                     } catch (JSONException var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label55;
                     }
                  }
               }

               try {
                  SensorsDataAPI.sharedInstance().track("tpln", var14);
                  return;
               } catch (JSONException var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            JSONException var12 = var10000;
            var12.printStackTrace();
         } else {
            BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, var6, var0, var3, var4, var5, (Continuation)null) {
               final String $code;
               final Function2<Long, String, Unit> $error;
               final boolean $isDelay;
               final Map<String, Object> $mergedPropertiesMap;
               final Function0<Unit> $success;
               final SensorType $type;
               Object L$0;
               Object L$1;
               Object L$2;
               Object L$3;
               int label;

               {
                  this.$isDelay = var1;
                  this.$mergedPropertiesMap = var2;
                  this.$code = var3;
                  this.$type = var4;
                  this.$success = var5;
                  this.$error = var6;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$isDelay, this.$mergedPropertiesMap, this.$code, this.$type, this.$success, this.$error, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  String var3;
                  String var4;
                  String var5;
                  Object var7;
                  String var13;
                  Function0 var21;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2 && var2 != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var4 = (String)this.L$3;
                     var5 = (String)this.L$2;
                     var3 = (String)this.L$1;
                     String var6 = (String)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var7 = var1;
                     var13 = var6;
                  } else {
                     ResultKt.throwOnFailure(var1);
                     if (!this.$isDelay) {
                        SensorsOutput var14 = new SensorsOutput((List)(new ArrayList()));
                        HashMap var18 = new HashMap();
                        SensorUtilsKt.convertHashMap(var18, this.$mergedPropertiesMap);
                        var5 = this.$code;
                        var3 = SensorUtilsKt.APP_VERSION;
                        Intrinsics.checkNotNullExpressionValue(var3, "APP_VERSION");
                        Point var16 = new Point(var5, new Lib(var3, "Android", SensorUtilsKt.getLibDetails(), "code", "5.1.0"), CollectionsKt.mutableListOf(new HashMap[]{var18}));
                        var14.getPointList().addAll((Collection)CollectionsKt.mutableListOf(new Point[]{var16}));
                        if (((Collection)var14.getPointList()).isEmpty() ^ true) {
                           SensorType var17 = this.$type;
                           var4 = JsonUtil.INSTANCE.toJsonDisableHtml(var14);
                           var21 = this.$success;
                           Function2 var19 = this.$error;
                           Continuation var15 = (Continuation)this;
                           this.label = 3;
                           if (SensorUtilsKt.upload(var17, var4, var21, var19, var15) == var8) {
                              return var8;
                           }
                        }

                        return Unit.INSTANCE;
                     }

                     var13 = TPSKV.INSTANCE.getStudentId();
                     var3 = TPSKV.INSTANCE.getLongitude();
                     var5 = TPSKV.INSTANCE.getLatitude();
                     var4 = String.valueOf(TPSKV.INSTANCE.getAge());
                     IDbAccess var9 = TpDatabaseHelper.Companion.getInstance();
                     if (var9 == null) {
                        return Unit.INSTANCE;
                     }

                     KClass var22 = Reflection.getOrCreateKotlinClass(SensorsDao.class);
                     Continuation var20 = (Continuation)this;
                     this.L$0 = var13;
                     this.L$1 = var3;
                     this.L$2 = var5;
                     this.L$3 = var4;
                     this.label = 1;
                     var7 = var9.dao(var22, var20);
                     if (var7 == var8) {
                        return var8;
                     }
                  }

                  SensorsDao var24 = (SensorsDao)var7;
                  if (var24 != null) {
                     String var12 = this.$code;
                     SensorType var10 = this.$type;
                     var21 = this.$success;
                     Function2 var11 = this.$error;
                     Map var23 = this.$mergedPropertiesMap;
                     TableSensorsEntity var25 = new TableSensorsEntity(var12, 0L, 2, (DefaultConstructorMarker)null);
                     var25.setNetworkType(NetworkUtils.networkType((Context)AppManagerKt.getApplication()));
                     var25.setApp_id(SensorUtilsKt.APP_ID);
                     var25.setApp_name(SensorUtilsKt.APP_NAME);
                     var25.setApp_version(SensorUtilsKt.APP_VERSION);
                     var25.setDevice_id(AppManagerKt.getIMEI());
                     var25.setIsfirstday(String.valueOf(SensorUtilsKt.isFirstDay(System.currentTimeMillis())));
                     var25.setLib("Android");
                     var25.setLib_method("code");
                     var25.setLib_version("5.1.0");
                     var25.setManufacturer(SensorUtilsKt.MANUFACTURER);
                     var25.setModel(SensorUtilsKt.MODEL);
                     var25.setOs("Android");
                     var25.setOs_version(SensorUtilsKt.OS_VERSION);
                     var25.setScreen_height(String.valueOf(ScreenUtils.getHeight()));
                     var25.setScreen_width(String.valueOf(ScreenUtils.getWidth()));
                     var25.setTimezone_offset(String.valueOf(TimeUtils.getZoneOffset()));
                     var25.setWifi(String.valueOf(Intrinsics.areEqual(var25.getNetworkType(), "WIFI")));
                     var25.setUserId(var13);
                     var25.setLongitude(var3);
                     var25.setLatitude(var5);
                     var25.setTime(String.valueOf(System.currentTimeMillis()));
                     var25.setAge(var4);
                     var25.setStudent_type(TPSKV.INSTANCE.getStudentType());
                     var25.setPad_type(AppManagerKt.getDeviceName());
                     var25.setJson(JsonUtil.INSTANCE.toJsonDisableHtml(var23));
                     var24.insert(var25);
                     this.L$0 = null;
                     this.L$1 = null;
                     this.L$2 = null;
                     this.L$3 = null;
                     this.label = 2;
                     if (SensorUtilsKt.uploadSensors$default(var10, false, var21, var11, this, 2, (Object)null) == var8) {
                        return var8;
                     }
                  }

                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }

      }
   }

   // $FF: synthetic method
   public static void bindTrack$default(String var0, Map var1, SensorType var2, Function0 var3, Function2 var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var1 = null;
      }

      if ((var5 & 4) != 0) {
         var2 = SensorType.GENERAL;
      }

      if ((var5 & 8) != 0) {
         var3 = (Function0)null.INSTANCE;
      }

      if ((var5 & 16) != 0) {
         var4 = (Function2)null.INSTANCE;
      }

      bindTrack(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void bindTrack$default(String var0, Map var1, boolean var2, SensorType var3, Function0 var4, Function2 var5, int var6, Object var7) {
      if ((var6 & 2) != 0) {
         var1 = null;
      }

      if ((var6 & 4) != 0) {
         var2 = true;
      }

      if ((var6 & 8) != 0) {
         var3 = SensorType.GENERAL;
      }

      if ((var6 & 16) != 0) {
         var4 = (Function0)null.INSTANCE;
      }

      if ((var6 & 32) != 0) {
         var5 = (Function2)null.INSTANCE;
      }

      bindTrack(var0, var1, var2, var3, var4, var5);
   }

   public static final void bindTrackImmediately(String var0) {
      Intrinsics.checkNotNullParameter(var0, "code");
      bindTrackImmediately$default(var0, (Map)null, (SensorType)null, (Function0)null, (Function2)null, 30, (Object)null);
   }

   public static final void bindTrackImmediately(String var0, Map<String, ? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var0, "code");
      bindTrackImmediately$default(var0, var1, (SensorType)null, (Function0)null, (Function2)null, 28, (Object)null);
   }

   public static final void bindTrackImmediately(String var0, Map<String, ? extends Object> var1, SensorType var2) {
      Intrinsics.checkNotNullParameter(var0, "code");
      Intrinsics.checkNotNullParameter(var2, "type");
      bindTrackImmediately$default(var0, var1, var2, (Function0)null, (Function2)null, 24, (Object)null);
   }

   public static final void bindTrackImmediately(String var0, Map<String, ? extends Object> var1, SensorType var2, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "code");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var3, "success");
      bindTrackImmediately$default(var0, var1, var2, var3, (Function2)null, 16, (Object)null);
   }

   public static final void bindTrackImmediately(String var0, Map<String, ? extends Object> var1, SensorType var2, Function0<Unit> var3, Function2<? super Long, ? super String, Unit> var4) {
      Intrinsics.checkNotNullParameter(var0, "code");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var3, "success");
      Intrinsics.checkNotNullParameter(var4, "error");
      bindTrack(var0, var1, false, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void bindTrackImmediately$default(String var0, Map var1, SensorType var2, Function0 var3, Function2 var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var1 = null;
      }

      if ((var5 & 4) != 0) {
         var2 = SensorType.GENERAL;
      }

      if ((var5 & 8) != 0) {
         var3 = (Function0)null.INSTANCE;
      }

      if ((var5 & 16) != 0) {
         var4 = (Function2)null.INSTANCE;
      }

      bindTrackImmediately(var0, var1, var2, var3, var4);
   }

   public static final void bindUserId2Sensor(long var0, String var2) {
      Intrinsics.checkNotNullParameter(var2, "studentName");
      SensorsDataAPI.sharedInstance().login(String.valueOf(var0));

      try {
         JSONObject var3 = new JSONObject();
         var3.put("userId", String.valueOf(var0));
         var3.put("userName", var2);
         SensorsDataAPI.sharedInstance().registerSuperProperties(var3);
      } catch (JSONException var4) {
         var4.printStackTrace();
      }

   }

   private static final void convertHashMap(HashMap<String, Object> var0, TableSensorsEntity var1) {
      Map var3 = (Map)var0;
      var3.put(getKey("networkType"), var1.getNetworkType());
      var3.put(getKey("app_id"), var1.getApp_id());
      var3.put(getKey("app_name"), var1.getApp_name());
      var3.put(getKey("app_version"), var1.getApp_version());
      var3.put(getKey("device_id"), var1.getDevice_id());
      var3.put(getKey("imei"), AppManagerKt.getIMEI());
      var3.put(getKey("is_first_day"), var1.getIsfirstday());
      var3.put(getKey("lib"), var1.getLib());
      var3.put(getKey("lib_method"), var1.getLib_method());
      var3.put(getKey("lib_version"), var1.getLib_version());
      var3.put(getKey("manufacturer"), var1.getManufacturer());
      var3.put(getKey("model"), var1.getModel());
      var3.put(getKey("os"), var1.getOs());
      var3.put(getKey("os_version"), var1.getOs_version());
      var3.put(getKey("screen_height"), var1.getScreen_height());
      var3.put(getKey("screen_width"), var1.getScreen_width());
      var3.put(getKey("timezone_offset"), var1.getTimezone_offset());
      var3.put(getKey("wifi"), var1.getWifi());
      if (!TextUtils.isEmpty((CharSequence)var1.getUserId())) {
         var3.put(getKey("user_id"), var1.getUserId());
      }

      if (!TextUtils.isEmpty((CharSequence)var1.getLongitude())) {
         var3.put(getKey("longitude"), var1.getLongitude());
      }

      if (!TextUtils.isEmpty((CharSequence)var1.getLatitude())) {
         var3.put(getKey("latitude"), var1.getLatitude());
      }

      if (!TextUtils.isEmpty((CharSequence)var1.getTime())) {
         var3.put(getKey("time"), var1.getTime());
      }

      if (!TextUtils.isEmpty((CharSequence)var1.getAge())) {
         var3.put("age", var1.getAge());
      }

      if (!TextUtils.isEmpty((CharSequence)var1.getStudent_type())) {
         var3.put("student_type", var1.getStudent_type());
      }

      if (!TextUtils.isEmpty((CharSequence)var1.getPad_type())) {
         var3.put(getKey("pad_type"), var1.getPad_type());
      }

      String var4 = var1.getJson();
      if (var4 != null) {
         HashMap var5 = (HashMap)JsonUtil.INSTANCE.fromJsonMap(var4, (Type)HashMap.class);
         if (var5 != null) {
            Iterator var6 = ((Map)var5).entrySet().iterator();

            while(var6.hasNext()) {
               Map.Entry var2 = (Map.Entry)var6.next();
               var3.put(var2.getKey(), var2.getValue());
            }
         }
      }

   }

   private static final void convertHashMap(HashMap<String, Object> var0, Map<String, ? extends Object> var1) {
      String var2 = NetworkUtils.networkType((Context)AppManagerKt.getApplication());
      Map var3 = (Map)var0;
      var3.put(getKey("networkType"), var2);
      var3.put(getKey("app_id"), APP_ID);
      var3.put(getKey("app_name"), APP_NAME);
      var3.put(getKey("app_version"), APP_VERSION);
      var3.put(getKey("device_id"), AppManagerKt.getIMEI());
      var3.put(getKey("imei"), AppManagerKt.getIMEI());
      var3.put(getKey("is_first_day"), String.valueOf(isFirstDay(System.currentTimeMillis())));
      var3.put(getKey("lib"), "Android");
      var3.put(getKey("lib_method"), "code");
      var3.put(getKey("lib_version"), "5.1.0");
      var3.put(getKey("manufacturer"), MANUFACTURER);
      var3.put(getKey("model"), MODEL);
      var3.put(getKey("os"), "Android");
      var3.put(getKey("os_version"), OS_VERSION);
      var3.put(getKey("screen_height"), String.valueOf(ScreenUtils.getHeight()));
      var3.put(getKey("screen_width"), String.valueOf(ScreenUtils.getWidth()));
      var3.put(getKey("timezone_offset"), String.valueOf(TimeUtils.getZoneOffset()));
      var3.put(getKey("wifi"), String.valueOf(Intrinsics.areEqual(var2, "WIFI")));
      if (!TextUtils.isEmpty((CharSequence)TPSKV.INSTANCE.getStudentId())) {
         var3.put(getKey("user_id"), TPSKV.INSTANCE.getStudentId());
      }

      if (!TextUtils.isEmpty((CharSequence)TPSKV.INSTANCE.getLongitude())) {
         var3.put(getKey("longitude"), TPSKV.INSTANCE.getLongitude());
      }

      if (!TextUtils.isEmpty((CharSequence)TPSKV.INSTANCE.getLatitude())) {
         var3.put(getKey("latitude"), TPSKV.INSTANCE.getLatitude());
      }

      var3.put(getKey("time"), String.valueOf(System.currentTimeMillis()));
      if (!TextUtils.isEmpty((CharSequence)String.valueOf(TPSKV.INSTANCE.getAge()))) {
         var3.put("age", String.valueOf(TPSKV.INSTANCE.getAge()));
      }

      if (!TextUtils.isEmpty((CharSequence)TPSKV.INSTANCE.getStudentType())) {
         var3.put("student_type", TPSKV.INSTANCE.getStudentType());
      }

      var3.put(getKey("pad_type"), AppManagerKt.getDeviceName());
      if (var1 != null) {
         Iterator var5 = var1.entrySet().iterator();

         while(var5.hasNext()) {
            Map.Entry var4 = (Map.Entry)var5.next();
            var3.put(var4.getKey(), var4.getValue());
         }
      }

   }

   // $FF: synthetic method
   static void convertHashMap$default(HashMap var0, Map var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = null;
      }

      convertHashMap(var0, var1);
   }

   public static final HashMap<String, Object> createSensorMap(Pair<String, ? extends Object>... var0) {
      Intrinsics.checkNotNullParameter(var0, "pair");
      return MapsKt.hashMapOf((Pair[])Arrays.copyOf(var0, var0.length));
   }

   private static final JSONObject generateLibJsonObject() {
      JSONObject var0 = new JSONObject();
      var0.put(getKey("app_version"), AppInfoUtils.getAppVersionName((Context)AppManagerKt.getApplication()));
      var0.put(getKey("lib"), "Android");
      var0.put(getKey("lib_detail"), getLibDetails());
      var0.put(getKey("lib_method"), "code");
      var0.put(getKey("lib_version"), "5.1.0");
      return var0;
   }

   private static final HashMap<String, Object> generatePropertiesJsonObject() {
      HashMap var1 = new HashMap();
      String var0 = NetworkUtils.networkType((Context)AppManagerKt.getApplication());
      var1.put(getKey("networkType"), var0);
      var1.put(getKey("app_id"), AppInfoUtils.getProcessName((Context)AppManagerKt.getApplication()));
      var1.put(getKey("app_name"), AppInfoUtils.getAppName((Context)AppManagerKt.getApplication()));
      var1.put(getKey("app_version"), AppInfoUtils.getAppVersionName((Context)AppManagerKt.getApplication()));
      var1.put(getKey("carrier"), SensorsDataUtils.getCarrier((Context)AppManagerKt.getApplication()));
      var1.put(getKey("device_id"), AppManagerKt.getIMEI());
      var1.put(getKey("is_first_day"), isFirstDay(System.currentTimeMillis()));
      var1.put(getKey("imei"), AppManagerKt.getIMEI());
      var1.put(getKey("lib"), "Android");
      var1.put(getKey("lib_method"), "code");
      var1.put(getKey("lib_version"), "5.1.0");
      var1.put(getKey("manufacturer"), DeviceUtils.getManufacturer());
      var1.put(getKey("model"), DeviceUtils.getModel());
      var1.put(getKey("os"), "Android");
      var1.put(getKey("os_version"), DeviceUtils.getOS());
      var1.put(getKey("screen_height"), DeviceUtils.getDeviceSize((Context)AppManagerKt.getApplication())[1]);
      var1.put(getKey("screen_width"), DeviceUtils.getDeviceSize((Context)AppManagerKt.getApplication())[0]);
      var1.put(getKey("timezone_offset"), TimeUtils.getZoneOffset());
      var1.put(getKey("wifi"), Intrinsics.areEqual(var0, "WIFI"));
      var1.put(getKey("user_id"), TPSKV.INSTANCE.getStudentId());
      var1.put(getKey("longitude"), TPSKV.INSTANCE.getLongitude());
      var1.put(getKey("latitude"), TPSKV.INSTANCE.getLatitude());
      var1.put(getKey("time"), System.currentTimeMillis());
      var1.put(getKey("age"), TPSKV.INSTANCE.getAge());
      var1.put(getKey("student_type"), TPSKV.INSTANCE.getStudentType());
      var1.put(getKey("pad_type"), AppManagerKt.getDeviceName());
      return var1;
   }

   public static final String getCodeBySource(String var0) {
      Intrinsics.checkNotNullParameter(var0, "source");
      Intrinsics.areEqual(var0, "tp-home");
      return "1328957080588400001";
   }

   private static final String getKey(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append('$');
      var1.append(var0);
      return var1.toString();
   }

   private static final String getLibDetails() {
      StackTraceElement[] var0 = (new Exception()).getStackTrace();
      String var3;
      if (var0.length > 1) {
         StackTraceElement var1 = var0[0];
         StringCompanionObject var2 = StringCompanionObject.INSTANCE;
         var3 = String.format("%s##%s##%s##%s", Arrays.copyOf(new Object[]{var1.getClassName(), var1.getMethodName(), var1.getFileName(), var1.getLineNumber()}, 4));
         Intrinsics.checkNotNullExpressionValue(var3, "format(format, *args)");
      } else {
         var3 = "";
      }

      return var3;
   }

   public static final String getSA_BATCH_SERVER_URL() {
      return (String)SA_BATCH_SERVER_URL$delegate.getValue();
   }

   public static final void initSensors(boolean var0, boolean var1) {
      mEnableSensors = var0;

      Exception var10000;
      label36: {
         boolean var10001;
         Application var2;
         try {
            var2 = AppManagerKt.getApplication();
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label36;
         }

         Context var6;
         if (var2 != null) {
            try {
               var6 = var2.getApplicationContext();
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label36;
            }
         } else {
            var6 = null;
         }

         try {
            PersistentLoader.initLoader(var6);
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
   }

   // $FF: synthetic method
   public static void initSensors$default(boolean var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = true;
      }

      if ((var2 & 2) != 0) {
         var1 = false;
      }

      initSensors(var0, var1);
   }

   private static final boolean isFirstDay(long var0) {
      Exception var10000;
      label33: {
         PersistentIdentity var2;
         boolean var10001;
         try {
            var2 = PersistentLoader.loadPersistent("first_day");
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label33;
         }

         if (var2 != null) {
            label35: {
               String var8;
               try {
                  var8 = (String)((PersistentFirstDay)var2).get();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label35;
               }

               if (var8 == null) {
                  return true;
               }

               try {
                  SimpleDateFormat var3 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                  String var11 = var3.format(var0);
                  Intrinsics.checkNotNullExpressionValue(var11, "SimpleDateFormat(\"yyyy-M…ault()).format(eventTime)");
                  return Intrinsics.areEqual(var8, var11);
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }
         } else {
            try {
               NullPointerException var10 = new NullPointerException("null cannot be cast to non-null type com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstDay");
               throw var10;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }
      }

      Exception var9 = var10000;
      SALog.printStackTrace(var9);
      return true;
   }

   public static final void trackTimerOnCreate(String var0) {
      Intrinsics.checkNotNullParameter(var0, "eventKey");

      try {
         SensorsDataAPI.sharedInstance().trackTimerStart(var0);
      } catch (JSONException var1) {
         var1.printStackTrace();
      }

   }

   public static final void trackTimerOnDestroy(String var0, String var1, HashMap<String, String> var2) {
      Intrinsics.checkNotNullParameter(var0, "source");
      Intrinsics.checkNotNullParameter(var1, "eventKey");
      Intrinsics.checkNotNullParameter(var2, "propertieMap");

      JSONException var10000;
      label34: {
         boolean var10001;
         JSONObject var3;
         Iterator var4;
         try {
            var3 = new JSONObject();
            var4 = ((Map)var2).entrySet().iterator();
         } catch (JSONException var6) {
            var10000 = var6;
            var10001 = false;
            break label34;
         }

         while(true) {
            try {
               if (var4.hasNext()) {
                  Map.Entry var9 = (Map.Entry)var4.next();
                  var3.put((String)var9.getKey(), var9.getValue());
                  continue;
               }
            } catch (JSONException var7) {
               var10000 = var7;
               var10001 = false;
               break;
            }

            try {
               var3.put("code", getCodeBySource(var0));
               SensorsDataAPI.sharedInstance().trackTimerEnd(var1, var3);
               return;
            } catch (JSONException var5) {
               var10000 = var5;
               var10001 = false;
               break;
            }
         }
      }

      JSONException var8 = var10000;
      var8.printStackTrace();
   }

   public static final void trackTimerPause(String var0) {
      Intrinsics.checkNotNullParameter(var0, "eventKey");

      try {
         SensorsDataAPI.sharedInstance().trackTimerPause(var0);
      } catch (JSONException var1) {
         var1.printStackTrace();
      }

   }

   public static final void trackTimerResume(String var0) {
      Intrinsics.checkNotNullParameter(var0, "eventKey");

      try {
         SensorsDataAPI.sharedInstance().trackTimerResume(var0);
      } catch (JSONException var1) {
         var1.printStackTrace();
      }

   }

   private static final Object upload(SensorType var0, String var1, Function0<Unit> var2, Function2<? super Long, ? super String, Unit> var3, Continuation<? super Unit> var4) {
      Object var6;
      label211: {
         if (var4 instanceof <undefinedtype>) {
            var6 = (<undefinedtype>)var4;
            if ((((<undefinedtype>)var6).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var6).label += Integer.MIN_VALUE;
               break label211;
            }
         }

         var6 = new ContinuationImpl(var4) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return SensorUtilsKt.upload((SensorType)null, (String)null, (Function0)null, (Function2)null, (Continuation)this);
            }
         };
      }

      Exception var10000;
      Function2 var40;
      label219: {
         Object var7 = ((<undefinedtype>)var6).result;
         Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var5 = ((<undefinedtype>)var6).label;
         boolean var10001;
         Object var31;
         String var32;
         if (var5 != 0) {
            if (var5 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var3 = (Function2)((<undefinedtype>)var6).L$1;
            var2 = (Function0)((<undefinedtype>)var6).L$0;
            var40 = var3;

            try {
               ResultKt.throwOnFailure(var7);
            } catch (Exception var30) {
               var10000 = var30;
               var10001 = false;
               break label219;
            }

            var31 = var7;
         } else {
            ResultKt.throwOnFailure(var7);
            var40 = var3;

            StringBuilder var41;
            try {
               var41 = new StringBuilder;
            } catch (Exception var29) {
               var10000 = var29;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            try {
               var41.<init>();
            } catch (Exception var28) {
               var10000 = var28;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            try {
               var41.append(getSA_BATCH_SERVER_URL());
            } catch (Exception var27) {
               var10000 = var27;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            try {
               var5 = SensorUtilsKt.WhenMappings.$EnumSwitchMapping$0[var0.ordinal()];
            } catch (Exception var26) {
               var10000 = var26;
               var10001 = false;
               break label219;
            }

            if (var5 != 1) {
               if (var5 != 2) {
                  var40 = var3;

                  NoWhenBranchMatchedException var33;
                  try {
                     var33 = new NoWhenBranchMatchedException;
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label219;
                  }

                  var40 = var3;

                  try {
                     var33.<init>();
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label219;
                  }

                  var40 = var3;

                  try {
                     throw var33;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label219;
                  }
               }

               var32 = "lbs/commonPointToKafkaByBatch";
            } else {
               var32 = "commonPointToKafkaByBatch";
            }

            var40 = var3;

            try {
               var41.append(var32);
            } catch (Exception var25) {
               var10000 = var25;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            String var42;
            try {
               var42 = var41.toString();
            } catch (Exception var24) {
               var10000 = var24;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            SensorService var36;
            try {
               var36 = (SensorService)RetrofitToolFactory.Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(SensorService.class);
            } catch (Exception var23) {
               var10000 = var23;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            RequestBody var34;
            try {
               var34 = RequestBody.Companion.create(var1, MediaType.Companion.parse("application/json; charset=utf-8"));
            } catch (Exception var22) {
               var10000 = var22;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            try {
               ((<undefinedtype>)var6).L$0 = var2;
            } catch (Exception var21) {
               var10000 = var21;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            try {
               ((<undefinedtype>)var6).L$1 = var3;
            } catch (Exception var20) {
               var10000 = var20;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            try {
               ((<undefinedtype>)var6).label = 1;
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            Object var35;
            try {
               var35 = var36.commonPointToKafka(var42, var34, (Continuation)var6);
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
               break label219;
            }

            var31 = var35;
            if (var35 == var8) {
               return var8;
            }
         }

         var40 = var3;

         BaseModel var37;
         try {
            var37 = (BaseModel)var31;
         } catch (Exception var17) {
            var10000 = var17;
            var10001 = false;
            break label219;
         }

         var40 = var3;

         label218: {
            try {
               if (var37.getCode() != 0L) {
                  break label218;
               }
            } catch (Exception var16) {
               var10000 = var16;
               var10001 = false;
               break label219;
            }

            var40 = var3;

            try {
               var2.invoke();
               return Unit.INSTANCE;
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label219;
            }
         }

         var40 = var3;

         Long var38;
         try {
            var38 = Boxing.boxLong(var37.getCode());
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label219;
         }

         var40 = var3;

         try {
            var1 = var37.getMessage();
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label219;
         }

         var32 = var1;
         if (var1 == null) {
            var32 = "";
         }

         var40 = var3;

         try {
            var3.invoke(var38, var32);
            return Unit.INSTANCE;
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
         }
      }

      Exception var39 = var10000;
      var40.invoke(Boxing.boxLong(-1L), "SensorService Exception");
      var39.printStackTrace();
      return Unit.INSTANCE;
   }

   // $FF: synthetic method
   static Object upload$default(SensorType var0, String var1, Function0 var2, Function2 var3, Continuation var4, int var5, Object var6) {
      if ((var5 & 4) != 0) {
         var2 = (Function0)null.INSTANCE;
      }

      if ((var5 & 8) != 0) {
         var3 = (Function2)null.INSTANCE;
      }

      return upload(var0, var1, var2, var3, var4);
   }

   public static final void uploadSensorData(Function0<Unit> var0, Function2<? super Long, ? super String, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "success");
      Intrinsics.checkNotNullParameter(var1, "error");
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, (Continuation)null) {
         final Function2<Long, String, Unit> $error;
         final Function0<Unit> $success;
         int label;

         {
            this.$success = var1;
            this.$error = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$success, this.$error, var2));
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
               SensorType var5 = SensorType.GENERAL;
               Function0 var6 = this.$success;
               Function2 var7 = this.$error;
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (SensorUtilsKt.uploadSensors(var5, false, var6, var7, var4) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   // $FF: synthetic method
   public static void uploadSensorData$default(Function0 var0, Function2 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = (Function0)null.INSTANCE;
      }

      if ((var2 & 2) != 0) {
         var1 = (Function2)null.INSTANCE;
      }

      uploadSensorData(var0, var1);
   }

   private static final Object uploadSensors(SensorType param0, boolean param1, Function0<Unit> param2, Function2<? super Long, ? super String, Unit> param3, Continuation<? super Unit> param4) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   static Object uploadSensors$default(SensorType var0, boolean var1, Function0 var2, Function2 var3, Continuation var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var1 = true;
      }

      if ((var5 & 4) != 0) {
         var2 = (Function0)null.INSTANCE;
      }

      if ((var5 & 8) != 0) {
         var3 = (Function2)null.INSTANCE;
      }

      return uploadSensors(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[SensorType.values().length];
         var0[SensorType.GENERAL.ordinal()] = 1;
         var0[SensorType.LBS.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
