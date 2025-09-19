package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IMultiInstanceInvalidationCallback extends IInterface {
   void onInvalidation(String[] var1) throws RemoteException;

   public static class Default implements IMultiInstanceInvalidationCallback {
      public IBinder asBinder() {
         return null;
      }

      public void onInvalidation(String[] var1) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements IMultiInstanceInvalidationCallback {
      private static final String DESCRIPTOR = "androidx.room.IMultiInstanceInvalidationCallback";
      static final int TRANSACTION_onInvalidation = 1;

      public Stub() {
         this.attachInterface(this, "androidx.room.IMultiInstanceInvalidationCallback");
      }

      public static IMultiInstanceInvalidationCallback asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            return (IMultiInstanceInvalidationCallback)(var1 != null && var1 instanceof IMultiInstanceInvalidationCallback ? (IMultiInstanceInvalidationCallback)var1 : new Proxy(var0));
         }
      }

      public static IMultiInstanceInvalidationCallback getDefaultImpl() {
         return IMultiInstanceInvalidationCallback.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(IMultiInstanceInvalidationCallback var0) {
         if (IMultiInstanceInvalidationCallback.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               IMultiInstanceInvalidationCallback.Stub.Proxy.sDefaultImpl = var0;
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
               var3.writeString("androidx.room.IMultiInstanceInvalidationCallback");
               return true;
            }
         } else {
            var2.enforceInterface("androidx.room.IMultiInstanceInvalidationCallback");
            this.onInvalidation(var2.createStringArray());
            return true;
         }
      }

      private static class Proxy implements IMultiInstanceInvalidationCallback {
         public static IMultiInstanceInvalidationCallback sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public String getInterfaceDescriptor() {
            return "androidx.room.IMultiInstanceInvalidationCallback";
         }

         public void onInvalidation(String[] var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
               var2.writeStringArray(var1);
               if (this.mRemote.transact(1, var2, (Parcel)null, 1) || IMultiInstanceInvalidationCallback.Stub.getDefaultImpl() == null) {
                  return;
               }

               IMultiInstanceInvalidationCallback.Stub.getDefaultImpl().onInvalidation(var1);
            } finally {
               var2.recycle();
            }

         }
      }
   }
}
