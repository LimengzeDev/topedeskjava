package com.tpln.clauncher.api;

import com.tpln.clauncher.bean.CheckControllModel;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.bean.EnterIReadingModel;
import com.tpln.clauncher.bean.PayInfoBean;
import com.tpln.clauncher.bean.ProductAccountModel;
import com.tpln.clauncher.bean.ProductInfo;
import com.tpln.clauncher.bean.SystemPortrait;
import com.tpln.core.bean.DesktopPowerEntity;
import com.tpln.core.storage.TPSKV;
import com.tpln.desktop_login.bean.ApplicationItem;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.FunctionSwitchBean;
import com.tpln.network.entity.BaseModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

@Metadata(
   d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0002\u0010\bJ-\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ-\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0015\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ'\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJG\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\f2\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0003\u0010#\u001a\u00020\"2\b\b\u0003\u0010$\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010%J!\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ'\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u001c0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010-J!\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u0017\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010-J!\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010-J'\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u001c0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001d\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u001c0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010-J!\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0015\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010-J!\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010A\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006B"},
   d2 = {"Lcom/tpln/clauncher/api/HomePageService;", "", "cancelDailyPlan", "Lcom/tpln/network/entity/BaseModel;", "planDate", "", "userPlanRuleId", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkEnglishPower", "", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkFlashLetterPower", "checkPassword", "", "password", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkUpdateInternational", "Lcom/tpln/desktop_login/bean/EditionVO;", "body", "clockInMultiple", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clockInSingle", "closeRenewPopup", "deleteDailyPlan", "getAppList", "", "Lcom/tpln/desktop_login/bean/ApplicationItem;", "getBlackFuncListConfig", "", "Lcom/tpln/desktop_login/bean/FunctionSwitchBean;", "registerSource", "", "productPower", "lang", "(Lokhttp3/RequestBody;Ljava/lang/Integer;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChineseTime", "Lcom/tpln/clauncher/bean/CheckControllModel;", "getContactAI", "getDailyPlanList", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "getInformation", "Lcom/tpln/clauncher/bean/ProductInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayInfo", "Lcom/tpln/clauncher/bean/PayInfoBean;", "getPower", "Lcom/tpln/core/bean/DesktopPowerEntity;", "getProductPowerDetail", "Lcom/tpln/clauncher/bean/ProductAccountModel;", "getRenewPopup", "getSouGouVersion", "getStatus", "Lcom/tpln/clauncher/bean/EnterIReadingModel;", "getSystemPortraitList", "Lcom/tpln/clauncher/bean/SystemPortrait;", "getVersion", "heartbeat", "insertLocationRecord", "locationIsRecord", "logOut", "updateExperience", "updatePortraitUrl", "portraitUrl", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public interface HomePageService {
   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/cancel/record")
   Object cancelDailyPlan(@Query("planDate") String var1, @Query("userPlanRuleId") long var2, Continuation<? super BaseModel<Object>> var4);

   @Headers({"apiServiceBusName:user"})
   @POST("login/power/checkProductPower")
   Object checkEnglishPower(@Body RequestBody var1, Continuation<? super BaseModel<Map<String, Object>>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-social/index/desktopEnter")
   Object checkFlashLetterPower(@Body RequestBody var1, Continuation<? super BaseModel<Map<String, Object>>> var2);

   @POST("/person/center/checkPassword")
   Object checkPassword(@Query("password") String var1, Continuation<? super BaseModel<Boolean>> var2);

   @Headers({"apiServiceBusName:user", "appId:4"})
   @POST("english-habit-web/eyesSaver/check/update")
   Object checkUpdateInternational(@Body RequestBody var1, Continuation<? super BaseModel<EditionVO>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/record")
   Object clockInMultiple(@Query("planDate") String var1, @Body RequestBody var2, Continuation<? super BaseModel<Object>> var3);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/experience")
   Object clockInSingle(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("login/renewPopup/closeRenewPopup")
   Object closeRenewPopup(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/remove")
   Object deleteDailyPlan(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @POST("user/appsMarketplace/deskToplist")
   Object getAppList(@Body RequestBody var1, Continuation<? super BaseModel<List<ApplicationItem>>> var2);

   @Headers({"apiServiceBusName:detection"})
   @POST("/login/product/function")
   Object getBlackFuncListConfig(@Body RequestBody var1, @Header("registerSource") Integer var2, @Header("productPower") int var3, @Header("language") String var4, Continuation<? super BaseModel<List<FunctionSwitchBean>>> var5);

   @Headers({"apiServiceBusName:user"})
   @POST("english-teacher-web/timeControl/get")
   Object getChineseTime(@Body RequestBody var1, Continuation<? super BaseModel<CheckControllModel>> var2);

   @POST("/person/onlineHelp/overseasHelp")
   Object getContactAI(@Body RequestBody var1, Continuation<? super BaseModel<String>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/list")
   Object getDailyPlanList(@Query("planDate") String var1, Continuation<? super BaseModel<List<DailyPlanItem>>> var2);

   @GET("/person/center/getUserDeskInformation")
   Object getInformation(Continuation<? super BaseModel<ProductInfo>> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/h5Url/get")
   Object getPayInfo(@Body RequestBody var1, Continuation<? super BaseModel<PayInfoBean>> var2);

   @GET("user/appsMarketplace/check/deskTopUser")
   Object getPower(Continuation<? super BaseModel<DesktopPowerEntity>> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("/login/power/getProductPowerDetail")
   Object getProductPowerDetail(@Body RequestBody var1, Continuation<? super BaseModel<ProductAccountModel>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("login/renewPopup/getRenewPopup")
   Object getRenewPopup(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @POST("/tope-common-business-web/api/ime/app/version/info")
   Object getSouGouVersion(Continuation<? super BaseModel<EditionVO>> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/student/enterApp")
   Object getStatus(@Body RequestBody var1, Continuation<? super BaseModel<List<EnterIReadingModel>>> var2);

   @POST("/person/center/getSystemPortraitList")
   Object getSystemPortraitList(Continuation<? super BaseModel<List<SystemPortrait>>> var1);

   @Headers({"apiServiceBusName:user", "appId:1"})
   @POST("/tope-control-web/eyesSaver/check/update")
   Object getVersion(@Body RequestBody var1, Continuation<? super BaseModel<EditionVO>> var2);

   @Headers({"apiServiceBusName:platform"})
   @POST("admin/online/user/heartbeat")
   Object heartbeat(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/studentDayLocationRecord/insertLocationRecord")
   Object insertLocationRecord(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @GET("tope-student-web/studentDayLocationRecord/isRecord")
   @Headers({"apiServiceBusName:user"})
   Object locationIsRecord(Continuation<? super BaseModel<Boolean>> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/logoutNew")
   Object logOut(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/updateExperience")
   Object updateExperience(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @POST("/person/center/updatePortraitUrl")
   Object updatePortraitUrl(@Query("portraitUrl") String var1, Continuation<? super BaseModel<Object>> var2);

   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static Object getBlackFuncListConfig$default(HomePageService var0, RequestBody var1, Integer var2, int var3, String var4, Continuation var5, int var6, Object var7) {
         if (var7 == null) {
            if ((var6 & 4) != 0) {
               var3 = 8;
            }

            if ((var6 & 8) != 0) {
               var4 = TPSKV.INSTANCE.getLanguage();
            }

            return var0.getBlackFuncListConfig(var1, var2, var3, var4, var5);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBlackFuncListConfig");
         }
      }
   }
}
