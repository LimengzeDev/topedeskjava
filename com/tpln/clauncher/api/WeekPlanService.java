package com.tpln.clauncher.api;

import com.tpln.clauncher.bean.Comment;
import com.tpln.clauncher.bean.LockedDatesBean;
import com.tpln.clauncher.bean.PlanSwitchBean;
import com.tpln.clauncher.bean.PopWindowBean;
import com.tpln.clauncher.bean.ResourceModule;
import com.tpln.clauncher.bean.WeekPlanRecent;
import com.tpln.clauncher.bean.WeeklyPlanAuthorityBean;
import com.tpln.clauncher.bean.YearWeekInfo;
import com.tpln.network.entity.BaseModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

@Metadata(
   d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J'\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"},
   d2 = {"Lcom/tpln/clauncher/api/WeekPlanService;", "", "getPopWindow", "Lcom/tpln/network/entity/BaseModel;", "Lcom/tpln/clauncher/bean/PopWindowBean;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPreviousNextWeeklyPlan", "Lcom/tpln/clauncher/bean/PlanSwitchBean;", "getRecentWeeklyPlan", "Lcom/tpln/clauncher/bean/WeekPlanRecent;", "getResourceModule", "Lcom/tpln/clauncher/bean/ResourceModule;", "getWeeklyPlanAuthority", "Lcom/tpln/clauncher/bean/WeeklyPlanAuthorityBean;", "listLockedDates", "Lcom/tpln/clauncher/bean/LockedDatesBean;", "listUserPlanMenu", "", "Lcom/tpln/clauncher/bean/YearWeekInfo;", "saveOrUpdateWeeklyPlan", "", "teacherComment", "Lcom/tpln/clauncher/bean/Comment;", "teacherCommentRead", "Ljava/lang/Void;", "updatePopWindow", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public interface WeekPlanService {
   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/desktop/getPopWindow")
   Object getPopWindow(@Body RequestBody var1, Continuation<? super BaseModel<PopWindowBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/homePage/getPreviousNextWeeklyPlan")
   Object getPreviousNextWeeklyPlan(@Body RequestBody var1, Continuation<? super BaseModel<PlanSwitchBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/homePage/getRecentWeeklyPlan")
   Object getRecentWeeklyPlan(@Body RequestBody var1, Continuation<? super BaseModel<WeekPlanRecent>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/resource/getResourceModule")
   Object getResourceModule(@Body RequestBody var1, Continuation<? super BaseModel<ResourceModule>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/desktop/getWeeklyPlanAuthority")
   Object getWeeklyPlanAuthority(@Body RequestBody var1, Continuation<? super BaseModel<WeeklyPlanAuthorityBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/homePage/listLockedDates")
   Object listLockedDates(@Body RequestBody var1, Continuation<? super BaseModel<LockedDatesBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/homePage/listUserPlanMenu")
   Object listUserPlanMenu(@Body RequestBody var1, Continuation<? super BaseModel<List<YearWeekInfo>>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/homePage/saveOrUpdateWeeklyPlan")
   Object saveOrUpdateWeeklyPlan(@Body RequestBody var1, Continuation<? super BaseModel<String>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/teacherComment/list")
   Object teacherComment(@Body RequestBody var1, Continuation<? super BaseModel<Comment>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/teacherComment/read")
   Object teacherCommentRead(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/tope-plan-web/weeklyPlan/desktop/updatePopWindow")
   Object updatePopWindow(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);
}
