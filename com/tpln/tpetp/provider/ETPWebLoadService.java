package com.tpln.tpetp.provider;

import android.app.Activity;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.template.IProvider;
import java.util.HashMap;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0019J\b\u0010\u0002\u001a\u00020\u0003H&J0\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\u0006\u0010\b\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\nH&J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0006H&J\b\u0010\u0013\u001a\u00020\u0003H&J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0006H&¨\u0006\u001a"},
   d2 = {"Lcom/tpln/tpetp/provider/ETPWebLoadService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "clearAllUploadData", "", "getLoadHeader", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "url", "homeIsInRecommend", "", "loginIn", "activity", "Landroid/app/Activity;", "loginListener", "Lcom/tpln/tpetp/provider/ETPWebLoadService$onLoginListener;", "loginOut", "onConsoleMessage", "message", "pushSmartPushCount", "toError", "bundle", "Landroid/os/Bundle;", "toRead", "urlIsLegal", "onLoginListener", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface ETPWebLoadService extends IProvider {
   void clearAllUploadData();

   HashMap<String, String> getLoadHeader(String var1);

   boolean homeIsInRecommend();

   void loginIn(Activity var1, onLoginListener var2);

   void loginOut();

   void onConsoleMessage(String var1);

   void pushSmartPushCount();

   void toError(Activity var1, Bundle var2);

   void toRead(Activity var1);

   boolean urlIsLegal(String var1);

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"},
      d2 = {"Lcom/tpln/tpetp/provider/ETPWebLoadService$onLoginListener;", "", "fail", "", "code", "", "msg", "", "success", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface onLoginListener {
      void fail(int var1, String var2);

      void success();
   }
}
