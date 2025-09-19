package com.liulishuo.filedownloader.services;

import android.content.Intent;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadUtils;

public class FileDownloadBroadcastHandler {
   public static final String ACTION_COMPLETED = "filedownloader.intent.action.completed";
   public static final String KEY_MODEL = "model";

   public static FileDownloadModel parseIntent(Intent var0) {
      if ("filedownloader.intent.action.completed".equals(var0.getAction())) {
         return (FileDownloadModel)var0.getParcelableExtra("model");
      } else {
         throw new IllegalArgumentException(FileDownloadUtils.formatString("can't recognize the intent with action %s, on the current version we only support action [%s]", var0.getAction(), "filedownloader.intent.action.completed"));
      }
   }

   public static void sendCompletedBroadcast(FileDownloadModel var0) {
      if (var0 != null) {
         if (var0.getStatus() == -3) {
            Intent var1 = new Intent("filedownloader.intent.action.completed");
            var1.putExtra("model", var0);
            FileDownloadHelper.getAppContext().sendBroadcast(var1);
         } else {
            throw new IllegalStateException();
         }
      } else {
         throw new IllegalArgumentException();
      }
   }
}
