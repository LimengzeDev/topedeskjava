package com.tpln.view.widget.okgo;

import android.content.Context;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.view.widget.note.OssAuthInfo;
import java.io.File;

public class OkGoUtils {
   public static void UploadFileToOssServer2(OssAuthInfo var0, String var1, Context var2, OssUploadCallBack var3) {
      UploadFileToOssServer2(var0, var1, var2, 3, var3);
   }

   public static void UploadFileToOssServer2(OssAuthInfo var0, String var1, Context var2, Integer var3, OssUploadCallBack var4) {
      File var6 = new File(var1);
      String var5 = FileUtilKt.getFileName(var1);
      PostRequest var7 = (PostRequest)((PostRequest)((PostRequest)OkGo.post(var0.getHost()).tag(var2)).params("file", var6)).params("name", var5, new boolean[0]);
      StringBuilder var8 = new StringBuilder();
      var8.append(var0.getDir());
      var8.append("/");
      var8.append(var5);
      ((PostRequest)((PostRequest)((PostRequest)((PostRequest)((PostRequest)((PostRequest)((PostRequest)var7.params("key", var8.toString(), new boolean[0])).params("policy", var0.getPolicy(), new boolean[0])).params("OSSAccessKeyId", var0.getAccessId(), new boolean[0])).params("success_action_status", 200, new boolean[0])).params("callback", var0.getCallback(), new boolean[0])).params("signature", var0.getSignature(), new boolean[0])).retryCount(var3)).execute(new StringCallback(var4, var1) {
         final String val$filePath;
         final OssUploadCallBack val$uploadCallBack;

         {
            this.val$uploadCallBack = var1;
            this.val$filePath = var2;
         }

         public void onError(Response<String> var1) {
            super.onError(var1);
            var1.getException().printStackTrace();
            this.val$uploadCallBack.onFail(this.val$filePath, "上传失败,请重试");
         }

         public void onSuccess(Response<String> var1) {
            try {
               OssFileInfo var3 = (OssFileInfo)GsonUtil.GsonToBean((String)var1.body(), OssFileInfo.class);
               if (var3.getCode() == 0) {
                  this.val$uploadCallBack.success(this.val$filePath, var3);
               } else {
                  this.val$uploadCallBack.onFail(this.val$filePath, "上传失败,请稍后再试");
               }
            } catch (Exception var2) {
               var2.printStackTrace();
               this.val$uploadCallBack.onFail(this.val$filePath, "上传失败,请稍后再试");
            }

         }
      });
   }
}
