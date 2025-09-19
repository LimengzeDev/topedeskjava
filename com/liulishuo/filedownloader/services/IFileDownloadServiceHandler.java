package com.liulishuo.filedownloader.services;

import android.content.Intent;
import android.os.IBinder;

interface IFileDownloadServiceHandler {
   IBinder onBind(Intent var1);

   void onDestroy();

   void onStartCommand(Intent var1, int var2, int var3);
}
