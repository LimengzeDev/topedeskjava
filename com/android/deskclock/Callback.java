package com.android.deskclock;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface Callback extends IInterface {
   void onFail() throws RemoteException;

   void onSuccess() throws RemoteException;

   public static class Default implements Callback {
      public IBinder asBinder() {
         return null;
      }

      public void onFail() throws RemoteException {
      }

      public void onSuccess() throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements Callback {
      private static final String DESCRIPTOR = "com.android.deskclock.Callback";
      static final int TRANSACTION_onFail = 2;
      static final int TRANSACTION_onSuccess = 1;

      public Stub() {
         this.attachInterface(this, "com.android.deskclock.Callback");
      }

      public static Callback asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.android.deskclock.Callback");
            return (Callback)(var1 != null && var1 instanceof Callback ? (Callback)var1 : new Proxy(var0));
         }
      }

      public static Callback getDefaultImpl() {
         return Callback.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(Callback var0) {
         if (Callback.Stub.Proxy.sDefaultImpl == null && var0 != null) {
            Callback.Stub.Proxy.sDefaultImpl = var0;
            return true;
         } else {
            return false;
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 1598968902) {
                  return super.onTransact(var1, var2, var3, var4);
               } else {
                  var3.writeString("com.android.deskclock.Callback");
                  return true;
               }
            } else {
               var2.enforceInterface("com.android.deskclock.Callback");
               this.onFail();
               var3.writeNoException();
               return true;
            }
         } else {
            var2.enforceInterface("com.android.deskclock.Callback");
            this.onSuccess();
            var3.writeNoException();
            return true;
         }
      }

      private static class Proxy implements Callback {
         public static Callback sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public String getInterfaceDescriptor() {
            return "com.android.deskclock.Callback";
         }

         public void onFail() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.android.deskclock.Callback");
               if (!this.mRemote.transact(2, var3, var1, 0) && Callback.Stub.getDefaultImpl() != null) {
                  Callback.Stub.getDefaultImpl().onFail();
                  return;
               }

               var1.readException();
            } finally {
               var1.recycle();
               var3.recycle();
            }

         }

         public void onSuccess() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("com.android.deskclock.Callback");
               if (!this.mRemote.transact(1, var2, var3, 0) && Callback.Stub.getDefaultImpl() != null) {
                  Callback.Stub.getDefaultImpl().onSuccess();
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }
      }
   }
}
