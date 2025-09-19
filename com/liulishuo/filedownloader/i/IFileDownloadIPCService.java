package com.liulishuo.filedownloader.i;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.model.FileDownloadHeader;

public interface IFileDownloadIPCService extends IInterface {
   boolean checkDownloading(String var1, String var2) throws RemoteException;

   void clearAllTaskData() throws RemoteException;

   boolean clearTaskData(int var1) throws RemoteException;

   long getSofar(int var1) throws RemoteException;

   byte getStatus(int var1) throws RemoteException;

   long getTotal(int var1) throws RemoteException;

   boolean isIdle() throws RemoteException;

   boolean pause(int var1) throws RemoteException;

   void pauseAllTasks() throws RemoteException;

   void registerCallback(IFileDownloadIPCCallback var1) throws RemoteException;

   boolean setMaxNetworkThreadCount(int var1) throws RemoteException;

   void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) throws RemoteException;

   void startForeground(int var1, Notification var2) throws RemoteException;

   void stopForeground(boolean var1) throws RemoteException;

   void unregisterCallback(IFileDownloadIPCCallback var1) throws RemoteException;

   public static class Default implements IFileDownloadIPCService {
      public IBinder asBinder() {
         return null;
      }

      public boolean checkDownloading(String var1, String var2) throws RemoteException {
         return false;
      }

      public void clearAllTaskData() throws RemoteException {
      }

      public boolean clearTaskData(int var1) throws RemoteException {
         return false;
      }

      public long getSofar(int var1) throws RemoteException {
         return 0L;
      }

      public byte getStatus(int var1) throws RemoteException {
         return 0;
      }

      public long getTotal(int var1) throws RemoteException {
         return 0L;
      }

      public boolean isIdle() throws RemoteException {
         return false;
      }

      public boolean pause(int var1) throws RemoteException {
         return false;
      }

      public void pauseAllTasks() throws RemoteException {
      }

      public void registerCallback(IFileDownloadIPCCallback var1) throws RemoteException {
      }

      public boolean setMaxNetworkThreadCount(int var1) throws RemoteException {
         return false;
      }

      public void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) throws RemoteException {
      }

      public void startForeground(int var1, Notification var2) throws RemoteException {
      }

      public void stopForeground(boolean var1) throws RemoteException {
      }

      public void unregisterCallback(IFileDownloadIPCCallback var1) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements IFileDownloadIPCService {
      private static final String DESCRIPTOR = "com.liulishuo.filedownloader.i.IFileDownloadIPCService";
      static final int TRANSACTION_checkDownloading = 3;
      static final int TRANSACTION_clearAllTaskData = 15;
      static final int TRANSACTION_clearTaskData = 14;
      static final int TRANSACTION_getSofar = 8;
      static final int TRANSACTION_getStatus = 10;
      static final int TRANSACTION_getTotal = 9;
      static final int TRANSACTION_isIdle = 11;
      static final int TRANSACTION_pause = 5;
      static final int TRANSACTION_pauseAllTasks = 6;
      static final int TRANSACTION_registerCallback = 1;
      static final int TRANSACTION_setMaxNetworkThreadCount = 7;
      static final int TRANSACTION_start = 4;
      static final int TRANSACTION_startForeground = 12;
      static final int TRANSACTION_stopForeground = 13;
      static final int TRANSACTION_unregisterCallback = 2;

      public Stub() {
         this.attachInterface(this, "com.liulishuo.filedownloader.i.IFileDownloadIPCService");
      }

      public static IFileDownloadIPCService asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
            return (IFileDownloadIPCService)(var1 != null && var1 instanceof IFileDownloadIPCService ? (IFileDownloadIPCService)var1 : new Proxy(var0));
         }
      }

      public static IFileDownloadIPCService getDefaultImpl() {
         return IFileDownloadIPCService.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(IFileDownloadIPCService var0) {
         if (IFileDownloadIPCService.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               IFileDownloadIPCService.Stub.Proxy.sDefaultImpl = var0;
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
         if (var1 != 1598968902) {
            FileDownloadHeader var12 = null;
            boolean var9 = false;
            long var7;
            byte var15;
            switch (var1) {
               case 1:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  this.registerCallback(IFileDownloadIPCCallback.Stub.asInterface(var2.readStrongBinder()));
                  return true;
               case 2:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  this.unregisterCallback(IFileDownloadIPCCallback.Stub.asInterface(var2.readStrongBinder()));
                  return true;
               case 3:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var15 = this.checkDownloading(var2.readString(), var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var15);
                  return true;
               case 4:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  String var13 = var2.readString();
                  String var14 = var2.readString();
                  if (var2.readInt() != 0) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  var4 = var2.readInt();
                  int var6 = var2.readInt();
                  var1 = var2.readInt();
                  boolean var10;
                  if (var2.readInt() != 0) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  if (var2.readInt() != 0) {
                     var12 = (FileDownloadHeader)FileDownloadHeader.CREATOR.createFromParcel(var2);
                  } else {
                     var12 = null;
                  }

                  boolean var11;
                  if (var2.readInt() != 0) {
                     var11 = true;
                  } else {
                     var11 = false;
                  }

                  this.start(var13, var14, var9, var4, var6, var1, var10, var12, var11);
                  var3.writeNoException();
                  return true;
               case 5:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var15 = this.pause(var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var15);
                  return true;
               case 6:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  this.pauseAllTasks();
                  var3.writeNoException();
                  return true;
               case 7:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var15 = this.setMaxNetworkThreadCount(var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var15);
                  return true;
               case 8:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var7 = this.getSofar(var2.readInt());
                  var3.writeNoException();
                  var3.writeLong(var7);
                  return true;
               case 9:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var7 = this.getTotal(var2.readInt());
                  var3.writeNoException();
                  var3.writeLong(var7);
                  return true;
               case 10:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  byte var5 = this.getStatus(var2.readInt());
                  var3.writeNoException();
                  var3.writeByte(var5);
                  return true;
               case 11:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var15 = this.isIdle();
                  var3.writeNoException();
                  var3.writeInt(var15);
                  return true;
               case 12:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var1 = var2.readInt();
                  Notification var16 = var12;
                  if (var2.readInt() != 0) {
                     var16 = (Notification)Notification.CREATOR.createFromParcel(var2);
                  }

                  this.startForeground(var1, var16);
                  return true;
               case 13:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  if (var2.readInt() != 0) {
                     var9 = true;
                  }

                  this.stopForeground(var9);
                  return true;
               case 14:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var15 = this.clearTaskData(var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var15);
                  return true;
               case 15:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  this.clearAllTaskData();
                  var3.writeNoException();
                  return true;
               default:
                  return super.onTransact(var1, var2, var3, var4);
            }
         } else {
            var3.writeString("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
            return true;
         }
      }

      private static class Proxy implements IFileDownloadIPCService {
         public static IFileDownloadIPCService sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public boolean checkDownloading(String var1, String var2) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var7;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var5.writeString(var1);
                  var5.writeString(var2);
                  var7 = this.mRemote;
               } catch (Throwable var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label171;
               }

               boolean var4 = false;

               label172: {
                  try {
                     if (!var7.transact(3, var5, var6, 0) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        var4 = IFileDownloadIPCService.Stub.getDefaultImpl().checkDownloading(var1, var2);
                        break label172;
                     }
                  } catch (Throwable var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label171;
                  }

                  int var3;
                  try {
                     var6.readException();
                     var3 = var6.readInt();
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  if (var3 != 0) {
                     var4 = true;
                  }

                  var6.recycle();
                  var5.recycle();
                  return var4;
               }

               var6.recycle();
               var5.recycle();
               return var4;
            }

            Throwable var20 = var10000;
            var6.recycle();
            var5.recycle();
            throw var20;
         }

         public void clearAllTaskData() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var1.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               if (!this.mRemote.transact(15, var1, var2, 0) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                  IFileDownloadIPCService.Stub.getDefaultImpl().clearAllTaskData();
                  return;
               }

               var2.readException();
            } finally {
               var2.recycle();
               var1.recycle();
            }

         }

         public boolean clearTaskData(int var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var4.writeInt(var1);
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(14, var4, var3, 0) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        var2 = IFileDownloadIPCService.Stub.getDefaultImpl().clearTaskData(var1);
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public String getInterfaceDescriptor() {
            return "com.liulishuo.filedownloader.i.IFileDownloadIPCService";
         }

         public long getSofar(int var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            long var2;
            try {
               var5.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               var5.writeInt(var1);
               if (this.mRemote.transact(8, var5, var4, 0) || IFileDownloadIPCService.Stub.getDefaultImpl() == null) {
                  var4.readException();
                  var2 = var4.readLong();
                  return var2;
               }

               var2 = IFileDownloadIPCService.Stub.getDefaultImpl().getSofar(var1);
            } finally {
               var4.recycle();
               var5.recycle();
            }

            return var2;
         }

         public byte getStatus(int var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            byte var2;
            try {
               var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               var3.writeInt(var1);
               if (this.mRemote.transact(10, var3, var4, 0) || IFileDownloadIPCService.Stub.getDefaultImpl() == null) {
                  var4.readException();
                  var2 = var4.readByte();
                  return var2;
               }

               var2 = IFileDownloadIPCService.Stub.getDefaultImpl().getStatus(var1);
            } finally {
               var4.recycle();
               var3.recycle();
            }

            return var2;
         }

         public long getTotal(int var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            long var2;
            try {
               var4.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               var4.writeInt(var1);
               if (this.mRemote.transact(9, var4, var6, 0) || IFileDownloadIPCService.Stub.getDefaultImpl() == null) {
                  var6.readException();
                  var2 = var6.readLong();
                  return var2;
               }

               var2 = IFileDownloadIPCService.Stub.getDefaultImpl().getTotal(var1);
            } finally {
               var6.recycle();
               var4.recycle();
            }

            return var2;
         }

         public boolean isIdle() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(11, var3, var4, 0) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        var2 = IFileDownloadIPCService.Stub.getDefaultImpl().isIdle();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean pause(int var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var3.writeInt(var1);
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(5, var3, var4, 0) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        var2 = IFileDownloadIPCService.Stub.getDefaultImpl().pause(var1);
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public void pauseAllTasks() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var1.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               if (!this.mRemote.transact(6, var1, var3, 0) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                  IFileDownloadIPCService.Stub.getDefaultImpl().pauseAllTasks();
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var1.recycle();
            }

         }

         public void registerCallback(IFileDownloadIPCCallback var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label164: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label164;
               }

               IBinder var2;
               if (var1 != null) {
                  try {
                     var2 = var1.asBinder();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label164;
                  }
               } else {
                  var2 = null;
               }

               label151: {
                  try {
                     var3.writeStrongBinder(var2);
                     if (!this.mRemote.transact(1, var3, (Parcel)null, 1) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        IFileDownloadIPCService.Stub.getDefaultImpl().registerCallback(var1);
                        break label151;
                     }
                  } catch (Throwable var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label164;
                  }

                  var3.recycle();
                  return;
               }

               var3.recycle();
               return;
            }

            Throwable var16 = var10000;
            var3.recycle();
            throw var16;
         }

         public boolean setMaxNetworkThreadCount(int var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var3.writeInt(var1);
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(7, var3, var4, 0) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        var2 = IFileDownloadIPCService.Stub.getDefaultImpl().setMaxNetworkThreadCount(var1);
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) throws RemoteException {
            Parcel var12 = Parcel.obtain();
            Parcel var13 = Parcel.obtain();

            label760: {
               Throwable var86;
               label764: {
                  Throwable var10000;
                  boolean var10001;
                  label758: {
                     label765: {
                        try {
                           var12.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                           var12.writeString(var1);
                           var12.writeString(var2);
                        } catch (Throwable var85) {
                           var10000 = var85;
                           var10001 = false;
                           break label765;
                        }

                        byte var11 = 1;
                        byte var10;
                        if (var3) {
                           var10 = 1;
                        } else {
                           var10 = 0;
                        }

                        try {
                           var12.writeInt(var10);
                           var12.writeInt(var4);
                           var12.writeInt(var5);
                           var12.writeInt(var6);
                        } catch (Throwable var84) {
                           var10000 = var84;
                           var10001 = false;
                           break label765;
                        }

                        if (var7) {
                           var10 = 1;
                        } else {
                           var10 = 0;
                        }

                        try {
                           var12.writeInt(var10);
                        } catch (Throwable var83) {
                           var10000 = var83;
                           var10001 = false;
                           break label765;
                        }

                        if (var8 != null) {
                           try {
                              var12.writeInt(1);
                              var8.writeToParcel(var12, 0);
                           } catch (Throwable var82) {
                              var10000 = var82;
                              var10001 = false;
                              break label765;
                           }
                        } else {
                           try {
                              var12.writeInt(0);
                           } catch (Throwable var81) {
                              var10000 = var81;
                              var10001 = false;
                              break label765;
                           }
                        }

                        if (var9) {
                           var10 = var11;
                        } else {
                           var10 = 0;
                        }

                        label740:
                        try {
                           var12.writeInt(var10);
                           break label758;
                        } catch (Throwable var80) {
                           var10000 = var80;
                           var10001 = false;
                           break label740;
                        }
                     }

                     var86 = var10000;
                     break label764;
                  }

                  label766: {
                     try {
                        if (!this.mRemote.transact(4, var12, var13, 0) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                           IFileDownloadIPCService.Stub.getDefaultImpl().start(var1, var2, var3, var4, var5, var6, var7, var8, var9);
                           break label760;
                        }
                     } catch (Throwable var79) {
                        var10000 = var79;
                        var10001 = false;
                        break label766;
                     }

                     try {
                        var13.readException();
                     } catch (Throwable var78) {
                        var10000 = var78;
                        var10001 = false;
                        break label766;
                     }

                     var13.recycle();
                     var12.recycle();
                     return;
                  }

                  var86 = var10000;
               }

               var13.recycle();
               var12.recycle();
               throw var86;
            }

            var13.recycle();
            var12.recycle();
         }

         public void startForeground(int var1, Notification var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label215: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var3.writeInt(var1);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label215;
               }

               if (var2 != null) {
                  try {
                     var3.writeInt(1);
                     var2.writeToParcel(var3, 0);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label215;
                  }
               } else {
                  try {
                     var3.writeInt(0);
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label215;
                  }
               }

               label201: {
                  try {
                     if (!this.mRemote.transact(12, var3, (Parcel)null, 1) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        IFileDownloadIPCService.Stub.getDefaultImpl().startForeground(var1, var2);
                        break label201;
                     }
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label215;
                  }

                  var3.recycle();
                  return;
               }

               var3.recycle();
               return;
            }

            Throwable var24 = var10000;
            var3.recycle();
            throw var24;
         }

         public void stopForeground(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label108: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label108;
               }

               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label99: {
                  try {
                     var4.writeInt(var2);
                     if (!this.mRemote.transact(13, var4, (Parcel)null, 1) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        IFileDownloadIPCService.Stub.getDefaultImpl().stopForeground(var1);
                        break label99;
                     }
                  } catch (Throwable var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label108;
                  }

                  var4.recycle();
                  return;
               }

               var4.recycle();
               return;
            }

            Throwable var3 = var10000;
            var4.recycle();
            throw var3;
         }

         public void unregisterCallback(IFileDownloadIPCCallback var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label164: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label164;
               }

               IBinder var2;
               if (var1 != null) {
                  try {
                     var2 = var1.asBinder();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label164;
                  }
               } else {
                  var2 = null;
               }

               label151: {
                  try {
                     var3.writeStrongBinder(var2);
                     if (!this.mRemote.transact(2, var3, (Parcel)null, 1) && IFileDownloadIPCService.Stub.getDefaultImpl() != null) {
                        IFileDownloadIPCService.Stub.getDefaultImpl().unregisterCallback(var1);
                        break label151;
                     }
                  } catch (Throwable var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label164;
                  }

                  var3.recycle();
                  return;
               }

               var3.recycle();
               return;
            }

            Throwable var16 = var10000;
            var3.recycle();
            throw var16;
         }
      }
   }
}
