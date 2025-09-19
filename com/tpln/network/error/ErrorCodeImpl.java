package com.tpln.network.error;

import android.app.Activity;
import com.tpln.network.interfaces.IErrorCode;
import com.tpln.network.interfaces.IErrorCodeCallBack;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/network/error/ErrorCodeImpl;", "Lcom/tpln/network/interfaces/IErrorCode;", "()V", "callBackListI", "", "", "Lcom/tpln/network/interfaces/IErrorCodeCallBack;", "addErrorCodeLisener", "", "activity", "Landroid/app/Activity;", "callBack", "handleError", "code", "", "message", "loginOut", "removeErrorCodeLisener", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ErrorCodeImpl implements IErrorCode {
   public static final ErrorCodeImpl INSTANCE = new ErrorCodeImpl();
   private static Map<String, IErrorCodeCallBack> callBackListI = (Map)(new LinkedHashMap());

   private ErrorCodeImpl() {
   }

   public void addErrorCodeLisener(Activity var1, IErrorCodeCallBack var2) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      Intrinsics.checkNotNullParameter(var2, "callBack");
      Map var3 = callBackListI;
      String var4 = var1.getLocalClassName();
      Intrinsics.checkNotNullExpressionValue(var4, "activity.localClassName");
      var3.put(var4, var2);
   }

   public void handleError(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "message");
      Iterator var3 = callBackListI.entrySet().iterator();

      while(var3.hasNext()) {
         ((IErrorCodeCallBack)((Map.Entry)var3.next()).getValue()).handleError(var1, var2);
      }

   }

   public void loginOut() {
      Iterator var1 = callBackListI.entrySet().iterator();

      while(var1.hasNext()) {
         ((IErrorCodeCallBack)((Map.Entry)var1.next()).getValue()).loginOut();
      }

   }

   public void removeErrorCodeLisener(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      callBackListI.remove(var1.getLocalClassName());
   }
}
