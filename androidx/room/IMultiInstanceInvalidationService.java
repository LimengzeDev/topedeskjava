package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IMultiInstanceInvalidationService extends IInterface {
   void broadcastInvalidation(int var1, String[] var2) throws RemoteException;

   int registerCallback(IMultiInstanceInvalidationCallback var1, String var2) throws RemoteException;

   void unregisterCallback(IMultiInstanceInvalidationCallback var1, int var2) throws RemoteException;

   public static class Default implements IMultiInstanceInvalidationService {
      public IBinder asBinder() {
         return null;
      }

      public void broadcastInvalidation(int var1, String[] var2) throws RemoteException {
      }

      public int registerCallback(IMultiInstanceInvalidationCallback var1, String var2) throws RemoteException {
         return 0;
      }

      public void unregisterCallback(IMultiInstanceInvalidationCallback var1, int var2) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements IMultiInstanceInvalidationService {
      private static final String DESCRIPTOR = "androidx.room.IMultiInstanceInvalidationService";
      static final int TRANSACTION_broadcastInvalidation = 3;
      static final int TRANSACTION_registerCallback = 1;
      static final int TRANSACTION_unregisterCallback = 2;

      public Stub() {
         this.attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
      }

      public static IMultiInstanceInvalidationService asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
            return (IMultiInstanceInvalidationService)(var1 != null && var1 instanceof IMultiInstanceInvalidationService ? (IMultiInstanceInvalidationService)var1 : new Proxy(var0));
         }
      }

      public static IMultiInstanceInvalidationService getDefaultImpl() {
         return IMultiInstanceInvalidationService.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(IMultiInstanceInvalidationService var0) {
         if (IMultiInstanceInvalidationService.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               IMultiInstanceInvalidationService.Stub.Proxy.sDefaultImpl = var0;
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
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 1598968902) {
                     return super.onTransact(var1, var2, var3, var4);
                  } else {
                     var3.writeString("androidx.room.IMultiInstanceInvalidationService");
                     return true;
                  }
               } else {
                  var2.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                  this.broadcastInvalidation(var2.readInt(), var2.createStringArray());
                  return true;
               }
            } else {
               var2.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
               this.unregisterCallback(IMultiInstanceInvalidationCallback.Stub.asInterface(var2.readStrongBinder()), var2.readInt());
               var3.writeNoException();
               return true;
            }
         } else {
            var2.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            var1 = this.registerCallback(IMultiInstanceInvalidationCallback.Stub.asInterface(var2.readStrongBinder()), var2.readString());
            var3.writeNoException();
            var3.writeInt(var1);
            return true;
         }
      }

      private static class Proxy implements IMultiInstanceInvalidationService {
         public static IMultiInstanceInvalidationService sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public void broadcastInvalidation(int var1, String[] var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
               var3.writeInt(var1);
               var3.writeStringArray(var2);
               if (this.mRemote.transact(3, var3, (Parcel)null, 1) || IMultiInstanceInvalidationService.Stub.getDefaultImpl() == null) {
                  return;
               }

               IMultiInstanceInvalidationService.Stub.getDefaultImpl().broadcastInvalidation(var1, var2);
            } finally {
               var3.recycle();
            }

         }

         public String getInterfaceDescriptor() {
            return "androidx.room.IMultiInstanceInvalidationService";
         }

         public int registerCallback(IMultiInstanceInvalidationCallback var1, String var2) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            Throwable var10000;
            label229: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label229;
               }

               IBinder var4;
               if (var1 != null) {
                  try {
                     var4 = var1.asBinder();
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label229;
                  }
               } else {
                  var4 = null;
               }

               int var3;
               label223: {
                  try {
                     var5.writeStrongBinder(var4);
                     var5.writeString(var2);
                     if (this.mRemote.transact(1, var5, var6, 0) || IMultiInstanceInvalidationService.Stub.getDefaultImpl() == null) {
                        break label223;
                     }

                     var3 = IMultiInstanceInvalidationService.Stub.getDefaultImpl().registerCallback(var1, var2);
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label229;
                  }

                  var6.recycle();
                  var5.recycle();
                  return var3;
               }

               try {
                  var6.readException();
                  var3 = var6.readInt();
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label229;
               }

               var6.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var27 = var10000;
            var6.recycle();
            var5.recycle();
            throw var27;
         }

         public void unregisterCallback(IMultiInstanceInvalidationCallback var1, int var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label229: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label229;
               }

               IBinder var3;
               if (var1 != null) {
                  try {
                     var3 = var1.asBinder();
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label229;
                  }
               } else {
                  var3 = null;
               }

               label223: {
                  try {
                     var4.writeStrongBinder(var3);
                     var4.writeInt(var2);
                     if (this.mRemote.transact(2, var4, var5, 0) || IMultiInstanceInvalidationService.Stub.getDefaultImpl() == null) {
                        break label223;
                     }

                     IMultiInstanceInvalidationService.Stub.getDefaultImpl().unregisterCallback(var1, var2);
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label229;
                  }

                  var5.recycle();
                  var4.recycle();
                  return;
               }

               try {
                  var5.readException();
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label229;
               }

               var5.recycle();
               var4.recycle();
               return;
            }

            Throwable var26 = var10000;
            var5.recycle();
            var4.recycle();
            throw var26;
         }
      }
   }
}
