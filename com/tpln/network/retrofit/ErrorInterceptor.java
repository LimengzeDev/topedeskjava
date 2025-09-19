package com.tpln.network.retrofit;

import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.network.entity.ErrorEntity;
import com.tpln.network.error.ErrorCodeImpl;
import com.tpln.network.interfaces.IErrorCode;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lcom/tpln/network/retrofit/ErrorInterceptor;", "Lokhttp3/Interceptor;", "()V", "errorCode", "", "", "iErrorCode", "Lcom/tpln/network/interfaces/IErrorCode;", "getIErrorCode", "()Lcom/tpln/network/interfaces/IErrorCode;", "setIErrorCode", "(Lcom/tpln/network/interfaces/IErrorCode;)V", "loginOutCode", "otherErrorCode", "handleCode", "", "code", "", "message", "url", "handleError", "Lokhttp3/Response;", "response", "intercept", "chain", "Lokhttp3/Interceptor$Chain;", "loginOut", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ErrorInterceptor implements Interceptor {
   private List<String> errorCode;
   private IErrorCode iErrorCode;
   private List<String> loginOutCode;
   private List<String> otherErrorCode;

   public ErrorInterceptor() {
      this.iErrorCode = (IErrorCode)ErrorCodeImpl.INSTANCE;
   }

   private final void handleCode(int var1, String var2, String var3) {
      List var7 = StringsKt.split$default((CharSequence)AppManagerKt.getMetaDataByString("ERROR_CODE"), new String[]{","}, false, 0, 6, (Object)null);
      this.errorCode = var7;
      List var6 = null;
      Object var5 = null;
      List var8 = var7;
      if (var7 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("errorCode");
         var8 = null;
      }

      int var4 = var8.size();
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 == 2) {
               var6 = this.errorCode;
               var8 = var6;
               if (var6 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("errorCode");
                  var8 = null;
               }

               this.loginOutCode = StringsKt.split$default((CharSequence)var8.get(0), new String[]{"|"}, false, 0, 6, (Object)null);
               var8 = this.errorCode;
               if (var8 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("errorCode");
                  var8 = (List)var5;
               }

               this.otherErrorCode = StringsKt.split$default((CharSequence)var8.get(1), new String[]{"|"}, false, 0, 6, (Object)null);
            }
         } else {
            var8 = this.errorCode;
            if (var8 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("errorCode");
               var8 = var6;
            }

            this.loginOutCode = StringsKt.split$default((CharSequence)var8.get(0), new String[]{"|"}, false, 0, 6, (Object)null);
            this.otherErrorCode = CollectionsKt.emptyList();
         }
      } else {
         this.loginOutCode = CollectionsKt.emptyList();
         this.otherErrorCode = CollectionsKt.emptyList();
      }

      this.loginOut(var1, var2);
      this.handleError(var1, var2);
   }

   private final Response handleError(Response var1) {
      Exception var10000;
      label140: {
         ResponseBody var7;
         boolean var10001;
         try {
            var7 = var1.newBuilder().build().body();
         } catch (Exception var20) {
            var10000 = var20;
            var10001 = false;
            break label140;
         }

         if (var7 == null) {
            return var1;
         }

         MediaType var9;
         try {
            var9 = var7.contentType();
         } catch (Exception var19) {
            var10000 = var19;
            var10001 = false;
            break label140;
         }

         if (var9 == null) {
            return var1;
         }

         String var8;
         try {
            var8 = var7.string();
         } catch (Exception var18) {
            var10000 = var18;
            var10001 = false;
            break label140;
         }

         boolean var2 = false;
         String var24 = var8;

         int var21;
         label146: {
            int var4;
            CharSequence var25;
            try {
               if (!StringsKt.startsWith$default(var8, "jQuery", false, 2, (Object)null)) {
                  break label146;
               }

               var25 = (CharSequence)var8;
               var4 = var25.length();
            } catch (Exception var17) {
               var10000 = var17;
               var10001 = false;
               break label140;
            }

            var21 = 0;

            byte var5;
            int var22;
            while(true) {
               var5 = -1;
               if (var21 >= var4) {
                  var22 = -1;
                  break;
               }

               boolean var3;
               label114: {
                  label113: {
                     try {
                        if (var25.charAt(var21) == '(') {
                           break label113;
                        }
                     } catch (Exception var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label140;
                     }

                     var3 = false;
                     break label114;
                  }

                  var3 = true;
               }

               if (var3) {
                  var22 = var21;
                  break;
               }

               ++var21;
            }

            try {
               var25 = (CharSequence)var8;
               var4 = var25.length() - 1;
            } catch (Exception var14) {
               var10000 = var14;
               var10001 = false;
               break label140;
            }

            var21 = var5;
            if (var4 >= 0) {
               var21 = var4;

               while(true) {
                  int var6 = var21 - 1;

                  boolean var23;
                  label97: {
                     label96: {
                        try {
                           if (var25.charAt(var21) == ')') {
                              break label96;
                           }
                        } catch (Exception var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label140;
                        }

                        var23 = false;
                        break label97;
                     }

                     var23 = true;
                  }

                  if (var23) {
                     break;
                  }

                  if (var6 < 0) {
                     var21 = var5;
                     break;
                  }

                  var21 = var6;
               }
            }

            try {
               var24 = var8.substring(var22 + 1, var21);
               Intrinsics.checkNotNullExpressionValue(var24, "this as java.lang.String…ing(startIndex, endIndex)");
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label140;
            }

            var2 = true;
         }

         if (!var2) {
            try {
               JSONObject var26 = new JSONObject(var24);
               var21 = var26.getInt("code");
               var8 = var26.getString("message");
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label140;
            }

            if (var21 != 200 && var21 != 0) {
               try {
                  Intrinsics.checkNotNullExpressionValue(var8, "message");
                  this.handleCode(var21, var8, var1.request().url().toString());
                  StringBuilder var28 = new StringBuilder();
                  var28.append("报错接口===");
                  var28.append(var1.request().url());
                  L.e(var28.toString());
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label140;
               }
            }
         }

         try {
            var7 = ResponseBody.Companion.create(var24, var9);
            Response var29 = var1.newBuilder().body(var7).build();
            return var29;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
         }
      }

      Exception var27 = var10000;
      var27.printStackTrace();
      return var1;
   }

   private final void handleError(int var1, String var2) {
      List var5 = this.otherErrorCode;
      List var4 = var5;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("otherErrorCode");
         var4 = null;
      }

      Iterator var6 = ((Iterable)var4).iterator();

      while(var6.hasNext()) {
         String var7 = (String)var6.next();
         boolean var3;
         if (((CharSequence)var7).length() > 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 && Integer.parseInt(var7) == var1) {
            IErrorCode var8 = this.iErrorCode;
            if (var8 != null) {
               var8.handleError(var1, var2);
            }

            ErrorEntity var9 = new ErrorEntity();
            var9.setCode(var1);
            var9.setMessage(var2);
            if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
               LDBus.INSTANCE.sendSpecialPlugin((String)null, "ld_bus_handle_error", JsonUtil.INSTANCE.toJson(var9));
            } else {
               LDBus.INSTANCE.sendSpecial("ld_bus_handle_error", var9);
            }
         }
      }

   }

   private final void loginOut(int var1, String var2) {
      List var5 = this.loginOutCode;
      List var4 = var5;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("loginOutCode");
         var4 = null;
      }

      Iterator var6 = ((Iterable)var4).iterator();

      while(var6.hasNext()) {
         String var7 = (String)var6.next();
         boolean var3;
         if (((CharSequence)var7).length() > 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 && Integer.parseInt(var7) == var1) {
            IErrorCode var8 = this.iErrorCode;
            if (var8 != null) {
               var8.loginOut();
            }

            ErrorEntity var9 = new ErrorEntity();
            var9.setCode(var1);
            var9.setMessage(var2);
            if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
               LDBus.INSTANCE.sendSpecialPlugin((String)null, "ld_bus_login_out", JsonUtil.INSTANCE.toJson(var9));
            } else {
               LDBus.INSTANCE.sendSpecial("ld_bus_login_out", var9);
            }
         }
      }

   }

   public final IErrorCode getIErrorCode() {
      return this.iErrorCode;
   }

   public Response intercept(Interceptor.Chain var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "chain");
      return this.handleError(var1.proceed(var1.request()));
   }

   public final void setIErrorCode(IErrorCode var1) {
      this.iErrorCode = var1;
   }
}
