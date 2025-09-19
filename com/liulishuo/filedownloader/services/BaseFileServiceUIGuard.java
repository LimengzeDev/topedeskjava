package com.liulishuo.filedownloader.services;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.Build.VERSION;
import com.liulishuo.filedownloader.FileDownloadEventPool;
import com.liulishuo.filedownloader.IFileDownloadServiceProxy;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public abstract class BaseFileServiceUIGuard<CALLBACK extends Binder, INTERFACE extends IInterface> implements IFileDownloadServiceProxy, ServiceConnection {
   private final List<Context> bindContexts = new ArrayList();
   private final CALLBACK callback;
   private final ArrayList<Runnable> connectedRunnableList = new ArrayList();
   protected boolean runServiceForeground = false;
   private volatile INTERFACE service;
   private final Class<?> serviceClass;
   private final HashMap<String, Object> uiCacheMap = new HashMap();

   protected BaseFileServiceUIGuard(Class<?> var1) {
      this.serviceClass = var1;
      this.callback = this.createCallback();
   }

   private void releaseConnect(boolean var1) {
      if (!var1 && this.service != null) {
         try {
            this.unregisterCallback(this.service, this.callback);
         } catch (RemoteException var4) {
            var4.printStackTrace();
         }
      }

      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "release connect resources %s", this.service);
      }

      this.service = null;
      FileDownloadEventPool var3 = FileDownloadEventPool.getImpl();
      DownloadServiceConnectChangedEvent.ConnectStatus var2;
      if (var1) {
         var2 = DownloadServiceConnectChangedEvent.ConnectStatus.lost;
      } else {
         var2 = DownloadServiceConnectChangedEvent.ConnectStatus.disconnected;
      }

      var3.asyncPublishInNewThread(new DownloadServiceConnectChangedEvent(var2, this.serviceClass));
   }

   protected abstract INTERFACE asInterface(IBinder var1);

   public void bindStartByContext(Context var1) {
      this.bindStartByContext(var1, (Runnable)null);
   }

   public void bindStartByContext(Context var1, Runnable var2) {
      if (!FileDownloadUtils.isDownloaderProcess(var1)) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "bindStartByContext %s", var1.getClass().getSimpleName());
         }

         Intent var4 = new Intent(var1, this.serviceClass);
         if (var2 != null && !this.connectedRunnableList.contains(var2)) {
            this.connectedRunnableList.add(var2);
         }

         if (!this.bindContexts.contains(var1)) {
            this.bindContexts.add(var1);
         }

         boolean var3 = FileDownloadUtils.needMakeServiceForeground(var1);
         this.runServiceForeground = var3;
         var4.putExtra("is_foreground", var3);
         var1.bindService(var4, this, 1);
         if (this.runServiceForeground) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "start foreground service");
            }

            if (VERSION.SDK_INT >= 26) {
               var1.startForegroundService(var4);
            }
         } else {
            var1.startService(var4);
         }

      } else {
         throw new IllegalStateException("Fatal-Exception: You can't bind the FileDownloadService in :filedownloader process.\n It's the invalid operation and is likely to cause unexpected problems.\n Maybe you want to use non-separate process mode for FileDownloader, More detail about non-separate mode, please move to wiki manually: https://github.com/lingochamp/FileDownloader/wiki/filedownloader.properties");
      }
   }

   protected abstract CALLBACK createCallback();

   protected CALLBACK getCallback() {
      return this.callback;
   }

   protected INTERFACE getService() {
      return this.service;
   }

   public boolean isConnected() {
      boolean var1;
      if (this.getService() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isRunServiceForeground() {
      return this.runServiceForeground;
   }

   public void onServiceConnected(ComponentName var1, IBinder var2) {
      this.service = this.asInterface(var2);
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "onServiceConnected %s %s", var1, this.service);
      }

      try {
         this.registerCallback(this.service, this.callback);
      } catch (RemoteException var3) {
         var3.printStackTrace();
      }

      List var4 = (List)this.connectedRunnableList.clone();
      this.connectedRunnableList.clear();
      Iterator var5 = var4.iterator();

      while(var5.hasNext()) {
         ((Runnable)var5.next()).run();
      }

      FileDownloadEventPool.getImpl().asyncPublishInNewThread(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, this.serviceClass));
   }

   public void onServiceDisconnected(ComponentName var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "onServiceDisconnected %s %s", var1, this.service);
      }

      this.releaseConnect(true);
   }

   protected Object popCache(String var1) {
      return this.uiCacheMap.remove(var1);
   }

   protected String putCache(Object var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.toString();
         this.uiCacheMap.put(var2, var1);
         return var2;
      }
   }

   protected abstract void registerCallback(INTERFACE var1, CALLBACK var2) throws RemoteException;

   public void unbindByContext(Context var1) {
      if (this.bindContexts.contains(var1)) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "unbindByContext %s", var1);
         }

         this.bindContexts.remove(var1);
         if (this.bindContexts.isEmpty()) {
            this.releaseConnect(false);
         }

         Intent var2 = new Intent(var1, this.serviceClass);
         var1.unbindService(this);
         var1.stopService(var2);
      }
   }

   protected abstract void unregisterCallback(INTERFACE var1, CALLBACK var2) throws RemoteException;
}
