package com.android.deskclock;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.android.deskclock.provider.Alarm;
import com.android.deskclock.provider.Ringtone;
import java.util.ArrayList;
import java.util.List;

public interface Clock extends IInterface {
   void addAlarm(Alarm var1, int var2) throws RemoteException;

   void checkVersion() throws RemoteException;

   void deleteAlarm(long var1, Callback var3) throws RemoteException;

   void deleteAlarmByType(int var1, Callback var2) throws RemoteException;

   void deleteAlarms(Callback var1) throws RemoteException;

   List<Ringtone> getRingtone() throws RemoteException;

   void ignoreScreenOffShowLearnClockDialog(boolean var1) throws RemoteException;

   void isLogin(boolean var1) throws RemoteException;

   void setAppId(String var1) throws RemoteException;

   void setImei(String var1) throws RemoteException;

   void setSnoozeLength(int var1) throws RemoteException;

   void setToken(String var1) throws RemoteException;

   void showLearnClockDialog(boolean var1) throws RemoteException;

   void skipAlarm(long var1) throws RemoteException;

   void startPlayingRingtone(String var1) throws RemoteException;

   void stopPlayingRingtone() throws RemoteException;

   void updateAlarm(Alarm var1, int var2) throws RemoteException;

   public static class Default implements Clock {
      public void addAlarm(Alarm var1, int var2) throws RemoteException {
      }

      public IBinder asBinder() {
         return null;
      }

      public void checkVersion() throws RemoteException {
      }

      public void deleteAlarm(long var1, Callback var3) throws RemoteException {
      }

      public void deleteAlarmByType(int var1, Callback var2) throws RemoteException {
      }

      public void deleteAlarms(Callback var1) throws RemoteException {
      }

      public List<Ringtone> getRingtone() throws RemoteException {
         return null;
      }

      public void ignoreScreenOffShowLearnClockDialog(boolean var1) throws RemoteException {
      }

      public void isLogin(boolean var1) throws RemoteException {
      }

      public void setAppId(String var1) throws RemoteException {
      }

      public void setImei(String var1) throws RemoteException {
      }

      public void setSnoozeLength(int var1) throws RemoteException {
      }

      public void setToken(String var1) throws RemoteException {
      }

      public void showLearnClockDialog(boolean var1) throws RemoteException {
      }

      public void skipAlarm(long var1) throws RemoteException {
      }

      public void startPlayingRingtone(String var1) throws RemoteException {
      }

      public void stopPlayingRingtone() throws RemoteException {
      }

      public void updateAlarm(Alarm var1, int var2) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements Clock {
      private static final String DESCRIPTOR = "com.android.deskclock.Clock";
      static final int TRANSACTION_addAlarm = 1;
      static final int TRANSACTION_checkVersion = 12;
      static final int TRANSACTION_deleteAlarm = 4;
      static final int TRANSACTION_deleteAlarmByType = 15;
      static final int TRANSACTION_deleteAlarms = 5;
      static final int TRANSACTION_getRingtone = 9;
      static final int TRANSACTION_ignoreScreenOffShowLearnClockDialog = 17;
      static final int TRANSACTION_isLogin = 7;
      static final int TRANSACTION_setAppId = 14;
      static final int TRANSACTION_setImei = 3;
      static final int TRANSACTION_setSnoozeLength = 8;
      static final int TRANSACTION_setToken = 2;
      static final int TRANSACTION_showLearnClockDialog = 16;
      static final int TRANSACTION_skipAlarm = 13;
      static final int TRANSACTION_startPlayingRingtone = 10;
      static final int TRANSACTION_stopPlayingRingtone = 11;
      static final int TRANSACTION_updateAlarm = 6;

      public Stub() {
         this.attachInterface(this, "com.android.deskclock.Clock");
      }

      public static Clock asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.android.deskclock.Clock");
            return (Clock)(var1 != null && var1 instanceof Clock ? (Clock)var1 : new Proxy(var0));
         }
      }

      public static Clock getDefaultImpl() {
         return Clock.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(Clock var0) {
         if (Clock.Stub.Proxy.sDefaultImpl == null && var0 != null) {
            Clock.Stub.Proxy.sDefaultImpl = var0;
            return true;
         } else {
            return false;
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1598968902) {
            Object var9 = null;
            Alarm var8 = null;
            boolean var7 = false;
            boolean var6 = false;
            boolean var5 = false;
            switch (var1) {
               case 1:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  var8 = (Alarm)var9;
                  if (var2.readInt() != 0) {
                     var8 = (Alarm)Alarm.CREATOR.createFromParcel(var2);
                  }

                  this.addAlarm(var8, var2.readInt());
                  var3.writeNoException();
                  return true;
               case 2:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.setToken(var2.readString());
                  var3.writeNoException();
                  return true;
               case 3:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.setImei(var2.readString());
                  var3.writeNoException();
                  return true;
               case 4:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.deleteAlarm(var2.readLong(), Callback.Stub.asInterface(var2.readStrongBinder()));
                  var3.writeNoException();
                  return true;
               case 5:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.deleteAlarms(Callback.Stub.asInterface(var2.readStrongBinder()));
                  var3.writeNoException();
                  return true;
               case 6:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  if (var2.readInt() != 0) {
                     var8 = (Alarm)Alarm.CREATOR.createFromParcel(var2);
                  }

                  this.updateAlarm(var8, var2.readInt());
                  var3.writeNoException();
                  return true;
               case 7:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  var5 = var6;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.isLogin(var5);
                  var3.writeNoException();
                  return true;
               case 8:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.setSnoozeLength(var2.readInt());
                  var3.writeNoException();
                  return true;
               case 9:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  List var10 = this.getRingtone();
                  var3.writeNoException();
                  var3.writeTypedList(var10);
                  return true;
               case 10:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.startPlayingRingtone(var2.readString());
                  var3.writeNoException();
                  return true;
               case 11:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.stopPlayingRingtone();
                  var3.writeNoException();
                  return true;
               case 12:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.checkVersion();
                  var3.writeNoException();
                  return true;
               case 13:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.skipAlarm(var2.readLong());
                  var3.writeNoException();
                  return true;
               case 14:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.setAppId(var2.readString());
                  var3.writeNoException();
                  return true;
               case 15:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  this.deleteAlarmByType(var2.readInt(), Callback.Stub.asInterface(var2.readStrongBinder()));
                  var3.writeNoException();
                  return true;
               case 16:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  var5 = var7;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.showLearnClockDialog(var5);
                  var3.writeNoException();
                  return true;
               case 17:
                  var2.enforceInterface("com.android.deskclock.Clock");
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.ignoreScreenOffShowLearnClockDialog(var5);
                  var3.writeNoException();
                  return true;
               default:
                  return super.onTransact(var1, var2, var3, var4);
            }
         } else {
            var3.writeString("com.android.deskclock.Clock");
            return true;
         }
      }

      private static class Proxy implements Clock {
         public static Clock sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public void addAlarm(Alarm var1, int var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label287: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.android.deskclock.Clock");
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label287;
               }

               if (var1 != null) {
                  try {
                     var4.writeInt(1);
                     var1.writeToParcel(var4, 0);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label287;
                  }
               } else {
                  try {
                     var4.writeInt(0);
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label287;
                  }
               }

               label281: {
                  try {
                     var4.writeInt(var2);
                     if (this.mRemote.transact(1, var4, var3, 0) || Clock.Stub.getDefaultImpl() == null) {
                        break label281;
                     }

                     Clock.Stub.getDefaultImpl().addAlarm(var1, var2);
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label287;
                  }

                  var3.recycle();
                  var4.recycle();
                  return;
               }

               try {
                  var3.readException();
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label287;
               }

               var3.recycle();
               var4.recycle();
               return;
            }

            Throwable var35 = var10000;
            var3.recycle();
            var4.recycle();
            throw var35;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public void checkVersion() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.android.deskclock.Clock");
               if (this.mRemote.transact(12, var3, var2, 0) || Clock.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               Clock.Stub.getDefaultImpl().checkVersion();
            } finally {
               var2.recycle();
               var3.recycle();
            }

         }

         public void deleteAlarm(long var1, Callback var3) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            Throwable var10000;
            label229: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.android.deskclock.Clock");
                  var5.writeLong(var1);
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label229;
               }

               IBinder var4;
               if (var3 != null) {
                  try {
                     var4 = var3.asBinder();
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label229;
                  }
               } else {
                  var4 = null;
               }

               label223: {
                  try {
                     var5.writeStrongBinder(var4);
                     if (this.mRemote.transact(4, var5, var6, 0) || Clock.Stub.getDefaultImpl() == null) {
                        break label223;
                     }

                     Clock.Stub.getDefaultImpl().deleteAlarm(var1, var3);
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label229;
                  }

                  var6.recycle();
                  var5.recycle();
                  return;
               }

               try {
                  var6.readException();
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label229;
               }

               var6.recycle();
               var5.recycle();
               return;
            }

            Throwable var27 = var10000;
            var6.recycle();
            var5.recycle();
            throw var27;
         }

         public void deleteAlarmByType(int var1, Callback var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label229: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.android.deskclock.Clock");
                  var4.writeInt(var1);
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label229;
               }

               IBinder var3;
               if (var2 != null) {
                  try {
                     var3 = var2.asBinder();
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
                     if (this.mRemote.transact(15, var4, var5, 0) || Clock.Stub.getDefaultImpl() == null) {
                        break label223;
                     }

                     Clock.Stub.getDefaultImpl().deleteAlarmByType(var1, var2);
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

         public void deleteAlarms(Callback var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label229: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.android.deskclock.Clock");
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label229;
               }

               IBinder var2;
               if (var1 != null) {
                  try {
                     var2 = var1.asBinder();
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label229;
                  }
               } else {
                  var2 = null;
               }

               label223: {
                  try {
                     var3.writeStrongBinder(var2);
                     if (this.mRemote.transact(5, var3, var4, 0) || Clock.Stub.getDefaultImpl() == null) {
                        break label223;
                     }

                     Clock.Stub.getDefaultImpl().deleteAlarms(var1);
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label229;
                  }

                  var4.recycle();
                  var3.recycle();
                  return;
               }

               try {
                  var4.readException();
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label229;
               }

               var4.recycle();
               var3.recycle();
               return;
            }

            Throwable var25 = var10000;
            var4.recycle();
            var3.recycle();
            throw var25;
         }

         public String getInterfaceDescriptor() {
            return "com.android.deskclock.Clock";
         }

         public List<Ringtone> getRingtone() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            ArrayList var3;
            try {
               var2.writeInterfaceToken("com.android.deskclock.Clock");
               if (!this.mRemote.transact(9, var2, var1, 0) && Clock.Stub.getDefaultImpl() != null) {
                  List var6 = Clock.Stub.getDefaultImpl().getRingtone();
                  return var6;
               }

               var1.readException();
               var3 = var1.createTypedArrayList(Ringtone.CREATOR);
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         public void ignoreScreenOffShowLearnClockDialog(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.android.deskclock.Clock");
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
                     var4.writeInt(var2);
                     if (this.mRemote.transact(17, var4, var5, 0) || Clock.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     Clock.Stub.getDefaultImpl().ignoreScreenOffShowLearnClockDialog(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var5.recycle();
                  var4.recycle();
                  return;
               }

               try {
                  var5.readException();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label167;
               }

               var5.recycle();
               var4.recycle();
               return;
            }

            Throwable var3 = var10000;
            var5.recycle();
            var4.recycle();
            throw var3;
         }

         public void isLogin(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.android.deskclock.Clock");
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
                     if (this.mRemote.transact(7, var3, var4, 0) || Clock.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     Clock.Stub.getDefaultImpl().isLogin(var1);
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

         public void setAppId(String var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.android.deskclock.Clock");
               var3.writeString(var1);
               if (this.mRemote.transact(14, var3, var2, 0) || Clock.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               Clock.Stub.getDefaultImpl().setAppId(var1);
            } finally {
               var2.recycle();
               var3.recycle();
            }

         }

         public void setImei(String var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.android.deskclock.Clock");
               var3.writeString(var1);
               if (this.mRemote.transact(3, var3, var2, 0) || Clock.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               Clock.Stub.getDefaultImpl().setImei(var1);
            } finally {
               var2.recycle();
               var3.recycle();
            }

         }

         public void setSnoozeLength(int var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var4.writeInterfaceToken("com.android.deskclock.Clock");
               var4.writeInt(var1);
               if (this.mRemote.transact(8, var4, var2, 0) || Clock.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               Clock.Stub.getDefaultImpl().setSnoozeLength(var1);
            } finally {
               var2.recycle();
               var4.recycle();
            }

         }

         public void setToken(String var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.android.deskclock.Clock");
               var3.writeString(var1);
               if (!this.mRemote.transact(2, var3, var2, 0) && Clock.Stub.getDefaultImpl() != null) {
                  Clock.Stub.getDefaultImpl().setToken(var1);
                  return;
               }

               var2.readException();
            } finally {
               var2.recycle();
               var3.recycle();
            }

         }

         public void showLearnClockDialog(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.android.deskclock.Clock");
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
                     if (this.mRemote.transact(16, var5, var3, 0) || Clock.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     Clock.Stub.getDefaultImpl().showLearnClockDialog(var1);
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

         public void skipAlarm(long var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.android.deskclock.Clock");
               var3.writeLong(var1);
               if (this.mRemote.transact(13, var3, var5, 0) || Clock.Stub.getDefaultImpl() == null) {
                  var5.readException();
                  return;
               }

               Clock.Stub.getDefaultImpl().skipAlarm(var1);
            } finally {
               var5.recycle();
               var3.recycle();
            }

         }

         public void startPlayingRingtone(String var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("com.android.deskclock.Clock");
               var2.writeString(var1);
               if (!this.mRemote.transact(10, var2, var3, 0) && Clock.Stub.getDefaultImpl() != null) {
                  Clock.Stub.getDefaultImpl().startPlayingRingtone(var1);
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public void stopPlayingRingtone() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var1.writeInterfaceToken("com.android.deskclock.Clock");
               if (this.mRemote.transact(11, var1, var2, 0) || Clock.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               Clock.Stub.getDefaultImpl().stopPlayingRingtone();
            } finally {
               var2.recycle();
               var1.recycle();
            }

         }

         public void updateAlarm(Alarm var1, int var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label287: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.android.deskclock.Clock");
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label287;
               }

               if (var1 != null) {
                  try {
                     var3.writeInt(1);
                     var1.writeToParcel(var3, 0);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label287;
                  }
               } else {
                  try {
                     var3.writeInt(0);
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label287;
                  }
               }

               label288: {
                  try {
                     var3.writeInt(var2);
                     if (!this.mRemote.transact(6, var3, var4, 0) && Clock.Stub.getDefaultImpl() != null) {
                        Clock.Stub.getDefaultImpl().updateAlarm(var1, var2);
                        break label288;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label287;
                  }

                  try {
                     var4.readException();
                  } catch (Throwable var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label287;
                  }

                  var4.recycle();
                  var3.recycle();
                  return;
               }

               var4.recycle();
               var3.recycle();
               return;
            }

            Throwable var35 = var10000;
            var4.recycle();
            var3.recycle();
            throw var35;
         }
      }
   }
}
