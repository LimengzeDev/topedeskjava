package com.tpln.view.widget.note;

import android.content.Context;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.LDBusEvent;
import com.tpln.core.utils.ThreadManager;
import com.tpln.view.widget.okgo.OkGoUtils;
import com.tpln.view.widget.okgo.OssFileInfo;
import com.tpln.view.widget.okgo.OssUploadCallBack;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OssFileUploadManager {
   private NoteEditBean.NoteDayThinkingBean dayThinkDetailBean;
   private boolean isRuning;
   private Map<String, NoteEditBean.NoteDayThinkingBean.ContentBean> mapFailed;
   private OssAuthInfo ossAuthInfo;
   private int position;

   private OssFileUploadManager() {
      this.mapFailed = new HashMap();
      this.isRuning = false;
   }

   // $FF: synthetic method
   OssFileUploadManager(Object var1) {
      this();
   }

   // $FF: synthetic method
   static int access$108(OssFileUploadManager var0) {
      int var1 = var0.position++;
      return var1;
   }

   public static OssFileUploadManager getInstance() {
      return OssFileUploadManager.Holder.INSTANCE;
   }

   private void upload() {
      NoteEditBean.NoteDayThinkingBean var2 = this.dayThinkDetailBean;
      if (var2 != null) {
         List var4 = var2.getContent();
         if (var4 != null) {
            if (this.position > var4.size() - 1) {
               this.position = 0;
               this.dayThinkDetailBean.setContent(var4);
               LDBus.INSTANCE.postDelay(new LDBusEvent("finish_upload_audio", NoteEditBean.NoteDayThinkingBean.class, this.dayThinkDetailBean), 500L);
            } else {
               NoteEditBean.NoteDayThinkingBean.ContentBean var3 = (NoteEditBean.NoteDayThinkingBean.ContentBean)var4.get(this.position);
               int var1 = var3.getType();
               if (var1 != 1 && var1 != 2) {
                  ++this.position;
                  this.upload();
               } else {
                  String var5 = var3.getContent();
                  if (!var5.contains("@") && !var5.contains("http")) {
                     OkGoUtils.UploadFileToOssServer2(this.ossAuthInfo, var5, (Context)null, new OssUploadCallBack(this, var3) {
                        final OssFileUploadManager this$0;
                        final NoteEditBean.NoteDayThinkingBean.ContentBean val$contentBean;

                        {
                           this.this$0 = var1;
                           this.val$contentBean = var2;
                        }

                        public void onFail(String var1, String var2) {
                           this.this$0.isRuning = false;
                           if (var1 != null && this.val$contentBean != null && this.this$0.mapFailed != null) {
                              this.this$0.mapFailed.put(var1, this.val$contentBean);
                           }

                        }

                        public void success(String var1, OssFileInfo var2) {
                           this.val$contentBean.setContent(var2.getData().getStoredInfo());
                           OssFileUploadManager.access$108(this.this$0);
                           this.this$0.upload();
                        }
                     });
                  } else {
                     ++this.position;
                     this.upload();
                  }
               }
            }
         }
      }
   }

   public void executeUpload(NoteEditBean.NoteDayThinkingBean var1, OssAuthInfo var2) {
      this.dayThinkDetailBean = var1;
      this.ossAuthInfo = var2;
      this.position = 0;
      ThreadManager.Companion.getINSTANCE().setExecutors(new Runnable(this) {
         final OssFileUploadManager this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.upload();
         }
      });
   }

   public boolean isRuning() {
      return this.isRuning;
   }

   public void onDestroy() {
      Map var1 = this.mapFailed;
      if (var1 != null && var1.size() > 0) {
         this.mapFailed.clear();
         this.mapFailed = null;
      }

      this.dayThinkDetailBean = null;
      this.isRuning = false;
      this.position = 0;
   }

   private static class Holder {
      static OssFileUploadManager INSTANCE = new OssFileUploadManager();
   }
}
