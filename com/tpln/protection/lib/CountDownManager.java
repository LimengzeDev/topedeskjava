package com.tpln.protection.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface CountDownManager extends IInterface {
   void setFrom(int var1) throws RemoteException;

   void setToken(String var1) throws RemoteException;

   void show(boolean var1) throws RemoteException;

   void showDistanceAlert(boolean var1) throws RemoteException;

   void showEyeProtectionTime(boolean var1) throws RemoteException;

   public static class Default implements CountDownManager {
      public IBinder asBinder() {
         return null;
      }

      public void setFrom(int var1) throws RemoteException {
      }

      public void setToken(String var1) throws RemoteException {
      }

      public void show(boolean var1) throws RemoteException {
      }

      public void showDistanceAlert(boolean var1) throws RemoteException {
      }

      public void showEyeProtectionTime(boolean var1) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements CountDownManager {
      private static final String DESCRIPTOR = "com.tpln.protection.lib.CountDownManager";
      static final int TRANSACTION_setFrom = 5;
      static final int TRANSACTION_setToken = 4;
      static final int TRANSACTION_show = 2;
      static final int TRANSACTION_showDistanceAlert = 1;
      static final int TRANSACTION_showEyeProtectionTime = 3;

      public Stub() {
         this.attachInterface(this, "com.tpln.protection.lib.CountDownManager");
      }

      public static CountDownManager asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.tpln.protection.lib.CountDownManager");
            return (CountDownManager)(var1 != null && var1 instanceof CountDownManager ? (CountDownManager)var1 : new Proxy(var0));
         }
      }

      public static CountDownManager getDefaultImpl() {
         return CountDownManager.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(CountDownManager var0) {
         if (CountDownManager.Stub.Proxy.sDefaultImpl == null && var0 != null) {
            CountDownManager.Stub.Proxy.sDefaultImpl = var0;
            return true;
         } else {
            return false;
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         boolean var5 = false;
         boolean var7 = false;
         boolean var6 = false;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     if (var1 != 5) {
                        if (var1 != 1598968902) {
                           return super.onTransact(var1, var2, var3, var4);
                        } else {
                           var3.writeString("com.tpln.protection.lib.CountDownManager");
                           return true;
                        }
                     } else {
                        var2.enforceInterface("com.tpln.protection.lib.CountDownManager");
                        this.setFrom(var2.readInt());
                        var3.writeNoException();
                        return true;
                     }
                  } else {
                     var2.enforceInterface("com.tpln.protection.lib.CountDownManager");
                     this.setToken(var2.readString());
                     var3.writeNoException();
                     return true;
                  }
               } else {
                  var2.enforceInterface("com.tpln.protection.lib.CountDownManager");
                  var5 = var6;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.showEyeProtectionTime(var5);
                  var3.writeNoException();
                  return true;
               }
            } else {
               var2.enforceInterface("com.tpln.protection.lib.CountDownManager");
               if (var2.readInt() != 0) {
                  var5 = true;
               }

               this.show(var5);
               var3.writeNoException();
               return true;
            }
         } else {
            var2.enforceInterface("com.tpln.protection.lib.CountDownManager");
            var5 = var7;
            if (var2.readInt() != 0) {
               var5 = true;
            }

            this.showDistanceAlert(var5);
            var3.writeNoException();
            return true;
         }
      }

      private static class Proxy implements CountDownManager {
         public static CountDownManager sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public String getInterfaceDescriptor() {
            return "com.tpln.protection.lib.CountDownManager";
         }

         public void setFrom(int var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.tpln.protection.lib.CountDownManager");
               var3.writeInt(var1);
               if (!this.mRemote.transact(5, var3, var2, 0) && CountDownManager.Stub.getDefaultImpl() != null) {
                  CountDownManager.Stub.getDefaultImpl().setFrom(var1);
                  return;
               }

               var2.readException();
            } finally {
               var2.recycle();
               var3.recycle();
            }

         }

         public void setToken(String var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("com.tpln.protection.lib.CountDownManager");
               var2.writeString(var1);
               if (!this.mRemote.transact(4, var2, var3, 0) && CountDownManager.Stub.getDefaultImpl() != null) {
                  CountDownManager.Stub.getDefaultImpl().setToken(var1);
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public void show(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.tpln.protection.lib.CountDownManager");
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label161: {
                  try {
                     var5.writeInt(var2);
                     if (this.mRemote.transact(2, var5, var3, 0) || CountDownManager.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     CountDownManager.Stub.getDefaultImpl().show(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var3.recycle();
                  var5.recycle();
                  return;
               }

               try {
                  var3.readException();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label167;
               }

               var3.recycle();
               var5.recycle();
               return;
            }

            Throwable var4 = var10000;
            var3.recycle();
            var5.recycle();
            throw var4;
         }

         public void showDistanceAlert(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.tpln.protection.lib.CountDownManager");
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label161: {
                  try {
                     var3.writeInt(var2);
                     if (this.mRemote.transact(1, var3, var4, 0) || CountDownManager.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     CountDownManager.Stub.getDefaultImpl().showDistanceAlert(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var4.recycle();
                  var3.recycle();
                  return;
               }

               try {
                  var4.readException();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label167;
               }

               var4.recycle();
               var3.recycle();
               return;
            }

            Throwable var5 = var10000;
            var4.recycle();
            var3.recycle();
            throw var5;
         }

         public void showEyeProtectionTime(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.tpln.protection.lib.CountDownManager");
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label161: {
                  try {
                     var5.writeInt(var2);
                     if (this.mRemote.transact(3, var5, var3, 0) || CountDownManager.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     CountDownManager.Stub.getDefaultImpl().showEyeProtectionTime(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var3.recycle();
                  var5.recycle();
                  return;
               }

               try {
                  var3.readException();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label167;
               }

               var3.recycle();
               var5.recycle();
               return;
            }

            Throwable var4 = var10000;
            var3.recycle();
            var5.recycle();
            throw var4;
         }
      }
   }
}
