package com.liulishuo.filedownloader.i;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;

public interface IFileDownloadIPCCallback extends IInterface {
   void callback(MessageSnapshot var1) throws RemoteException;

   public static class Default implements IFileDownloadIPCCallback {
      public IBinder asBinder() {
         return null;
      }

      public void callback(MessageSnapshot var1) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements IFileDownloadIPCCallback {
      private static final String DESCRIPTOR = "com.liulishuo.filedownloader.i.IFileDownloadIPCCallback";
      static final int TRANSACTION_callback = 1;

      public Stub() {
         this.attachInterface(this, "com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
      }

      public static IFileDownloadIPCCallback asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
            return (IFileDownloadIPCCallback)(var1 != null && var1 instanceof IFileDownloadIPCCallback ? (IFileDownloadIPCCallback)var1 : new Proxy(var0));
         }
      }

      public static IFileDownloadIPCCallback getDefaultImpl() {
         return IFileDownloadIPCCallback.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(IFileDownloadIPCCallback var0) {
         if (IFileDownloadIPCCallback.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               IFileDownloadIPCCallback.Stub.Proxy.sDefaultImpl = var0;
               return true;
            } else {
               return false;
            }
         } else {
            throw new IllegalStateException("setDefaultImpl() called twice");
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1) {
            if (var1 != 1598968902) {
               return super.onTransact(var1, var2, var3, var4);
            } else {
               var3.writeString("com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
               return true;
            }
         } else {
            var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
            MessageSnapshot var5;
            if (var2.readInt() != 0) {
               var5 = (MessageSnapshot)MessageSnapshot.CREATOR.createFromParcel(var2);
            } else {
               var5 = null;
            }

            this.callback(var5);
            return true;
         }
      }

      private static class Proxy implements IFileDownloadIPCCallback {
         public static IFileDownloadIPCCallback sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public void callback(MessageSnapshot var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();

            Throwable var10000;
            label215: {
               boolean var10001;
               try {
                  var2.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label215;
               }

               if (var1 != null) {
                  try {
                     var2.writeInt(1);
                     var1.writeToParcel(var2, 0);
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label215;
                  }
               } else {
                  try {
                     var2.writeInt(0);
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label215;
                  }
               }

               label201: {
                  try {
                     if (!this.mRemote.transact(1, var2, (Parcel)null, 1) && IFileDownloadIPCCallback.Stub.getDefaultImpl() != null) {
                        IFileDownloadIPCCallback.Stub.getDefaultImpl().callback(var1);
                        break label201;
                     }
                  } catch (Throwable var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label215;
                  }

                  var2.recycle();
                  return;
               }

               var2.recycle();
               return;
            }

            Throwable var23 = var10000;
            var2.recycle();
            throw var23;
         }

         public String getInterfaceDescriptor() {
            return "com.liulishuo.filedownloader.i.IFileDownloadIPCCallback";
         }
      }
   }
}
