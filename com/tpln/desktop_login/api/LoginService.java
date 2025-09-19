package com.tpln.desktop_login.api;

import com.tpln.core.bean.DesktopPowerEntity;
import com.tpln.desktop_login.bean.BindInfo;
import com.tpln.desktop_login.bean.CheckTimeBean;
import com.tpln.desktop_login.bean.ContactUs;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.bean.NetWorkWhiteInfo;
import com.tpln.desktop_login.bean.SecurityPhoneInfo;
import com.tpln.desktop_login.bean.SecurityQuestionBean;
import com.tpln.desktop_login.bean.SecurityQuestionListBean;
import com.tpln.desktop_login.bean.StuInfo;
import com.tpln.desktop_login.bean.StuInfoUpdate;
import com.tpln.desktop_login.bean.VersionUpdateEntity;
import com.tpln.network.entity.BaseModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

@Metadata(
   d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\t\u001a\u00020\nH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\u001a\u001a\u00020\u0001H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007JC\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00032\b\b\u0001\u0010\u001f\u001a\u00020\n2\b\b\u0001\u0010 \u001a\u00020\n2\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\nH§@ø\u0001\u0000¢\u0006\u0002\u0010#J!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J+\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00032\b\b\u0001\u0010\u001f\u001a\u00020+2\b\b\u0001\u0010\"\u001a\u00020\nH§@ø\u0001\u0000¢\u0006\u0002\u0010,J!\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00100\u001a\b\u0012\u0004\u0012\u0002010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00105\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00106\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006<"},
   d2 = {"Lcom/tpln/desktop_login/api/LoginService;", "", "checkMsgCodeAndLogin", "Lcom/tpln/network/entity/BaseModel;", "Ljava/lang/Void;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkPassword", "password", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkQuestionAndLogin", "Lcom/tpln/desktop_login/bean/SecurityQuestionBean;", "checkTime", "Lcom/tpln/desktop_login/bean/CheckTimeBean;", "checkUserName", "getBindInfo", "Lcom/tpln/desktop_login/bean/BindInfo;", "getCheckLoginNameGetPhone", "Lcom/tpln/desktop_login/bean/SecurityPhoneInfo;", "getDomainAndIpWhiteList", "Lcom/tpln/desktop_login/bean/NetWorkWhiteInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEnglishPower", "Lcom/tpln/core/bean/DesktopPowerEntity;", "getGameVersionInfo", "getGradeInfo", "Lcom/tpln/desktop_login/bean/StuInfo;", "getNewVersion", "Lcom/tpln/desktop_login/bean/VersionUpdateEntity;", "appId", "versionCode", "productPower", "channel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPhoneCode", "getQuestion", "getQuestionList", "Lcom/tpln/desktop_login/bean/SecurityQuestionListBean;", "getVersion", "getiEng", "Lcom/tpln/desktop_login/bean/EditionVO;", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/tpln/desktop_login/bean/LoginBean;", "macUnbind", "onlineHelp", "Lcom/tpln/desktop_login/bean/ContactUs;", "postLoginUpdateAnswer", "saveOrUpdateUserProduct", "setPrimaryPwd", "skipSetPrimaryPwd", "updateAgreement", "updateComAgreement", "updatePsw", "updateUserInfo", "Lcom/tpln/desktop_login/bean/StuInfoUpdate;", "uploadRegisterInfo", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public interface LoginService {
   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/student/checkLoginPhoneNumber")
   Object checkMsgCodeAndLogin(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @POST("/person/center/checkPassword")
   Object checkPassword(@Query("password") String var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/student/checkLoginAnswer")
   Object checkQuestionAndLogin(@Body RequestBody var1, Continuation<? super BaseModel<SecurityQuestionBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/checkTime")
   Object checkTime(@Body RequestBody var1, Continuation<? super BaseModel<CheckTimeBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/studentAccount/getByLoginName")
   Object checkUserName(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("login/getBindInfo")
   Object getBindInfo(@Body RequestBody var1, Continuation<? super BaseModel<BindInfo>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/student/getPhoneNumberByLoginName")
   Object getCheckLoginNameGetPhone(@Body RequestBody var1, Continuation<? super BaseModel<SecurityPhoneInfo>> var2);

   @POST("user/commonConfig/getDomainAndIpWhiteList")
   Object getDomainAndIpWhiteList(Continuation<? super BaseModel<NetWorkWhiteInfo>> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("login/power/getPower")
   Object getEnglishPower(@Body RequestBody var1, Continuation<? super BaseModel<DesktopPowerEntity>> var2);

   @GET("guoxuegame/gameinfo.json")
   @Headers({"apiServiceBusName:game"})
   Object getGameVersionInfo(Continuation<Object> var1);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/student/get")
   Object getGradeInfo(@Body RequestBody var1, Continuation<? super BaseModel<StuInfo>> var2);

   @POST("user/edition/check")
   Object getNewVersion(@Header("appId") String var1, @Header("versionCode") String var2, @Header("productPower") String var3, @Header("channel") String var4, Continuation<? super BaseModel<VersionUpdateEntity>> var5);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/sms/getByPhoneNumber/v2")
   Object getPhoneCode(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/studentSecurityQuestion/get")
   Object getQuestion(@Body RequestBody var1, Continuation<? super BaseModel<SecurityQuestionBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/studentSecurityQuestion/list")
   Object getQuestionList(@Body RequestBody var1, Continuation<? super BaseModel<SecurityQuestionListBean>> var2);

   @POST("user/edition/check")
   Object getVersion(Continuation<? super BaseModel<VersionUpdateEntity>> var1);

   @GET("user/appsMarketplace/app/{appId}/{channel}")
   Object getiEng(@Path("appId") int var1, @Path("channel") String var2, Continuation<? super BaseModel<EditionVO>> var3);

   @Headers({"apiServiceBusName:user"})
   @POST("login/v2/desktopLogin")
   Object login(@Body RequestBody var1, Continuation<? super BaseModel<LoginBean>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("login/macUnbind")
   Object macUnbind(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @POST("person/onlineHelp/help")
   Object onlineHelp(@Body RequestBody var1, Continuation<? super BaseModel<ContactUs>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/student/updateAnswer")
   Object postLoginUpdateAnswer(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("/login/user/prod/reso/saveOrUpdateUserProductResourcesForStudent")
   Object saveOrUpdateUserProduct(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("login/firstLoginUpdatePassword")
   Object setPrimaryPwd(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("login/skipUpdatePassword")
   Object skipSetPrimaryPwd(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("login/agreement/update")
   Object updateAgreement(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("login/sign/update")
   Object updateComAgreement(@Body RequestBody var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/studentAccount/updateForgetPassword")
   Object updatePsw(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/student/updateBasicInfo")
   Object updateUserInfo(@Body RequestBody var1, Continuation<? super BaseModel<StuInfoUpdate>> var2);

   @Headers({"apiServiceBusName:user"})
   @POST("tope-student-web/studentAccount/insert")
   Object uploadRegisterInfo(@Body RequestBody var1, Continuation<? super BaseModel<Void>> var2);
}
