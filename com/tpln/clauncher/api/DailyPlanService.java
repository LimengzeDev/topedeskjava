package com.tpln.clauncher.api;

import com.tpln.clauncher.bean.DetermineStatus;
import com.tpln.clauncher.bean.HistoryPlan;
import com.tpln.clauncher.bean.IconCategory;
import com.tpln.clauncher.bean.PlanWarehouseBean;
import com.tpln.clauncher.bean.PlanWarehouseCategory;
import com.tpln.clauncher.bean.PlanWarehousePermissionsBean;
import com.tpln.clauncher.bean.SubjectBean;
import com.tpln.clauncher.bean.SubjectWeekBean;
import com.tpln.clauncher.bean.UnitBean;
import com.tpln.network.entity.BaseModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

@Metadata(
   d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u0018H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J'\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J'\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u001f\u001a\u00020 H§@ø\u0001\u0000¢\u0006\u0002\u0010!J!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00032\b\b\u0001\u0010&\u001a\u00020\u0018H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"},
   d2 = {"Lcom/tpln/clauncher/api/DailyPlanService;", "", "determineTime", "Lcom/tpln/network/entity/BaseModel;", "Lcom/tpln/clauncher/bean/DetermineStatus;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHistoryPlan", "", "Lcom/tpln/clauncher/bean/HistoryPlan;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIcon", "", "Lcom/tpln/clauncher/bean/IconCategory;", "getPlanWarehouse", "Lcom/tpln/clauncher/bean/PlanWarehouseCategory;", "getTodayWeeklyPlanProgress", "Lcom/tpln/clauncher/bean/PlanWarehouseBean;", "getWeeklyPlanAuthority", "Lcom/tpln/clauncher/bean/PlanWarehousePermissionsBean;", "listBySubjectType", "Lcom/tpln/clauncher/bean/SubjectBean;", "subjectType", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listResource", "Lcom/tpln/clauncher/bean/SubjectWeekBean;", "listUnit", "Lcom/tpln/clauncher/bean/UnitBean;", "removeHistoryPlan", "userPlanRuleId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitEditPlan", "submitNewPlan", "Ljava/lang/Void;", "weeklyConfirmPop", "appId", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public interface DailyPlanService {
   @Headers({"apiServiceBusName:user"})
   @POST("tope-plan-web/user/plan/determineTime")
   Object determineTime(@Body RequestBody var1, Continuation<? super BaseModel<DetermineStatus>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-plan-web/user/plan/history")
   Object getHistoryPlan(Continuation<? super BaseModel<List<HistoryPlan>>> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-plan-web/plan/list")
   Object getIcon(Continuation<? super BaseModel<List<IconCategory>>> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-plan-web/plan/list")
   Object getPlanWarehouse(Continuation<? super BaseModel<List<PlanWarehouseCategory>>> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/desktop/getTodayWeeklyPlanProgress")
   Object getTodayWeeklyPlanProgress(@Body RequestBody var1, Continuation<? super BaseModel<PlanWarehouseBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/desktop/getWeeklyPlanAuthority")
   Object getWeeklyPlanAuthority(@Body RequestBody var1, Continuation<? super BaseModel<PlanWarehousePermissionsBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/resource/listBySubjectType/{subjectType}")
   Object listBySubjectType(@Path("subjectType") String var1, Continuation<? super BaseModel<SubjectBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/resource/listResource")
   Object listResource(@Body RequestBody var1, Continuation<? super BaseModel<List<SubjectWeekBean>>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/resource/listUnit")
   Object listUnit(@Body RequestBody var1, Continuation<? super BaseModel<List<UnitBean>>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/updateHistory")
   Object removeHistoryPlan(@Query("userPlanRuleId") long var1, Continuation<? super BaseModel<String>> var3);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/update")
   Object submitEditPlan(@Body RequestBody var1, Continuation<? super BaseModel<String>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/user/plan/insert")
   Object submitNewPlan(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/desktop/weeklyConfirmPop/{planId}")
   Object weeklyConfirmPop(@Path("planId") String var1, Continuation<? super BaseModel<Void>> var2);
}
