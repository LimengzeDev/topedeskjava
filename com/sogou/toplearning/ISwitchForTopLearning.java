package com.sogou.toplearning;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface ISwitchForTopLearning extends IInterface {
   void restoreDefaultSettings() throws RemoteException;

   void setAssociationEnable(boolean var1) throws RemoteException;

   void setClipboardEnable(boolean var1) throws RemoteException;

   void setCloudInputEnable(boolean var1) throws RemoteException;

   void setCnEnKeyboardSwitchEnable(boolean var1) throws RemoteException;

   void setCombineWordEnable(boolean var1) throws RemoteException;

   void setEmojiShowInCandidateSwitch(boolean var1) throws RemoteException;

   void setErrorCorrectionEnable(boolean var1) throws RemoteException;

   void setKeyboardCalculatorEnable(boolean var1) throws RemoteException;

   void setKeyboardSwitchEnable(boolean var1) throws RemoteException;

   void setKeyboardWritingEnable(boolean var1) throws RemoteException;

   void setMoreLanguageEnable(boolean var1) throws RemoteException;

   void setNumberKeyboardEnable(boolean var1) throws RemoteException;

   void setQuickTranslationEnable(boolean var1) throws RemoteException;

   void setShowAlternativeCloudSwitch(boolean var1) throws RemoteException;

   void setSpecificKeyboardEnableByType(boolean var1, int var2) throws RemoteException;

   void setSymbolJapaneseSwitch(boolean var1) throws RemoteException;

   void setSymbolKeyboardEnable(boolean var1) throws RemoteException;

   void setToolBoxEnable(boolean var1) throws RemoteException;

   void setTraditionalInputEnable(boolean var1) throws RemoteException;

   void setVoiceInputEnable(boolean var1) throws RemoteException;

   void setVoiceLanguageSwitchEnable(boolean var1) throws RemoteException;

   public static class Default implements ISwitchForTopLearning {
      public IBinder asBinder() {
         return null;
      }

      public void restoreDefaultSettings() throws RemoteException {
      }

      public void setAssociationEnable(boolean var1) throws RemoteException {
      }

      public void setClipboardEnable(boolean var1) throws RemoteException {
      }

      public void setCloudInputEnable(boolean var1) throws RemoteException {
      }

      public void setCnEnKeyboardSwitchEnable(boolean var1) throws RemoteException {
      }

      public void setCombineWordEnable(boolean var1) throws RemoteException {
      }

      public void setEmojiShowInCandidateSwitch(boolean var1) throws RemoteException {
      }

      public void setErrorCorrectionEnable(boolean var1) throws RemoteException {
      }

      public void setKeyboardCalculatorEnable(boolean var1) throws RemoteException {
      }

      public void setKeyboardSwitchEnable(boolean var1) throws RemoteException {
      }

      public void setKeyboardWritingEnable(boolean var1) throws RemoteException {
      }

      public void setMoreLanguageEnable(boolean var1) throws RemoteException {
      }

      public void setNumberKeyboardEnable(boolean var1) throws RemoteException {
      }

      public void setQuickTranslationEnable(boolean var1) throws RemoteException {
      }

      public void setShowAlternativeCloudSwitch(boolean var1) throws RemoteException {
      }

      public void setSpecificKeyboardEnableByType(boolean var1, int var2) throws RemoteException {
      }

      public void setSymbolJapaneseSwitch(boolean var1) throws RemoteException {
      }

      public void setSymbolKeyboardEnable(boolean var1) throws RemoteException {
      }

      public void setToolBoxEnable(boolean var1) throws RemoteException {
      }

      public void setTraditionalInputEnable(boolean var1) throws RemoteException {
      }

      public void setVoiceInputEnable(boolean var1) throws RemoteException {
      }

      public void setVoiceLanguageSwitchEnable(boolean var1) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements ISwitchForTopLearning {
      private static final String DESCRIPTOR = "com.sogou.toplearning.ISwitchForTopLearning";
      static final int TRANSACTION_restoreDefaultSettings = 19;
      static final int TRANSACTION_setAssociationEnable = 5;
      static final int TRANSACTION_setClipboardEnable = 11;
      static final int TRANSACTION_setCloudInputEnable = 7;
      static final int TRANSACTION_setCnEnKeyboardSwitchEnable = 9;
      static final int TRANSACTION_setCombineWordEnable = 4;
      static final int TRANSACTION_setEmojiShowInCandidateSwitch = 2;
      static final int TRANSACTION_setErrorCorrectionEnable = 6;
      static final int TRANSACTION_setKeyboardCalculatorEnable = 17;
      static final int TRANSACTION_setKeyboardSwitchEnable = 10;
      static final int TRANSACTION_setKeyboardWritingEnable = 15;
      static final int TRANSACTION_setMoreLanguageEnable = 14;
      static final int TRANSACTION_setNumberKeyboardEnable = 21;
      static final int TRANSACTION_setQuickTranslationEnable = 12;
      static final int TRANSACTION_setShowAlternativeCloudSwitch = 3;
      static final int TRANSACTION_setSpecificKeyboardEnableByType = 18;
      static final int TRANSACTION_setSymbolJapaneseSwitch = 1;
      static final int TRANSACTION_setSymbolKeyboardEnable = 8;
      static final int TRANSACTION_setToolBoxEnable = 22;
      static final int TRANSACTION_setTraditionalInputEnable = 13;
      static final int TRANSACTION_setVoiceInputEnable = 20;
      static final int TRANSACTION_setVoiceLanguageSwitchEnable = 16;

      public Stub() {
         this.attachInterface(this, "com.sogou.toplearning.ISwitchForTopLearning");
      }

      public static ISwitchForTopLearning asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.sogou.toplearning.ISwitchForTopLearning");
            return (ISwitchForTopLearning)(var1 != null && var1 instanceof ISwitchForTopLearning ? (ISwitchForTopLearning)var1 : new Proxy(var0));
         }
      }

      public static ISwitchForTopLearning getDefaultImpl() {
         return ISwitchForTopLearning.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(ISwitchForTopLearning var0) {
         if (ISwitchForTopLearning.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               ISwitchForTopLearning.Stub.Proxy.sDefaultImpl = var0;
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
            boolean var18 = false;
            boolean var10 = false;
            boolean var20 = false;
            boolean var16 = false;
            boolean var15 = false;
            boolean var22 = false;
            boolean var13 = false;
            boolean var14 = false;
            boolean var17 = false;
            boolean var8 = false;
            boolean var9 = false;
            boolean var23 = false;
            boolean var19 = false;
            boolean var12 = false;
            boolean var24 = false;
            boolean var25 = false;
            boolean var7 = false;
            boolean var5 = false;
            boolean var11 = false;
            boolean var6 = false;
            boolean var21 = false;
            switch (var1) {
               case 1:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var6;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setSymbolJapaneseSwitch(var5);
                  var3.writeNoException();
                  return true;
               case 2:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var11;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setEmojiShowInCandidateSwitch(var5);
                  var3.writeNoException();
                  return true;
               case 3:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setShowAlternativeCloudSwitch(var5);
                  var3.writeNoException();
                  return true;
               case 4:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var7;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setCombineWordEnable(var5);
                  var3.writeNoException();
                  return true;
               case 5:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var25;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setAssociationEnable(var5);
                  var3.writeNoException();
                  return true;
               case 6:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var24;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setErrorCorrectionEnable(var5);
                  var3.writeNoException();
                  return true;
               case 7:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var12;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setCloudInputEnable(var5);
                  var3.writeNoException();
                  return true;
               case 8:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var19;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setSymbolKeyboardEnable(var5);
                  var3.writeNoException();
                  return true;
               case 9:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var23;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setCnEnKeyboardSwitchEnable(var5);
                  var3.writeNoException();
                  return true;
               case 10:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var9;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setKeyboardSwitchEnable(var5);
                  var3.writeNoException();
                  return true;
               case 11:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var8;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setClipboardEnable(var5);
                  var3.writeNoException();
                  return true;
               case 12:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var17;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setQuickTranslationEnable(var5);
                  var3.writeNoException();
                  return true;
               case 13:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var14;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setTraditionalInputEnable(var5);
                  var3.writeNoException();
                  return true;
               case 14:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var13;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setMoreLanguageEnable(var5);
                  var3.writeNoException();
                  return true;
               case 15:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var22;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setKeyboardWritingEnable(var5);
                  var3.writeNoException();
                  return true;
               case 16:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var15;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setVoiceLanguageSwitchEnable(var5);
                  var3.writeNoException();
                  return true;
               case 17:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var16;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setKeyboardCalculatorEnable(var5);
                  var3.writeNoException();
                  return true;
               case 18:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var20;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setSpecificKeyboardEnableByType(var5, var2.readInt());
                  var3.writeNoException();
                  return true;
               case 19:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  this.restoreDefaultSettings();
                  var3.writeNoException();
                  return true;
               case 20:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var10;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setVoiceInputEnable(var5);
                  var3.writeNoException();
                  return true;
               case 21:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var18;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setNumberKeyboardEnable(var5);
                  var3.writeNoException();
                  return true;
               case 22:
                  var2.enforceInterface("com.sogou.toplearning.ISwitchForTopLearning");
                  var5 = var21;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setToolBoxEnable(var5);
                  var3.writeNoException();
                  return true;
               default:
                  return super.onTransact(var1, var2, var3, var4);
            }
         } else {
            var3.writeString("com.sogou.toplearning.ISwitchForTopLearning");
            return true;
         }
      }

      private static class Proxy implements ISwitchForTopLearning {
         public static ISwitchForTopLearning sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public String getInterfaceDescriptor() {
            return "com.sogou.toplearning.ISwitchForTopLearning";
         }

         public void restoreDefaultSettings() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
               if (this.mRemote.transact(19, var2, var3, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                  var3.readException();
                  return;
               }

               ISwitchForTopLearning.Stub.getDefaultImpl().restoreDefaultSettings();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public void setAssociationEnable(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(5, var3, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setAssociationEnable(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var5.recycle();
                  var3.recycle();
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
               var3.recycle();
               return;
            }

            Throwable var4 = var10000;
            var5.recycle();
            var3.recycle();
            throw var4;
         }

         public void setClipboardEnable(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(11, var4, var3, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setClipboardEnable(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var3.recycle();
                  var4.recycle();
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
               var4.recycle();
               return;
            }

            Throwable var5 = var10000;
            var3.recycle();
            var4.recycle();
            throw var5;
         }

         public void setCloudInputEnable(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(7, var5, var3, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setCloudInputEnable(var1);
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

         public void setCnEnKeyboardSwitchEnable(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(9, var4, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setCnEnKeyboardSwitchEnable(var1);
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

         public void setCombineWordEnable(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(4, var4, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setCombineWordEnable(var1);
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

         public void setEmojiShowInCandidateSwitch(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(2, var3, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setEmojiShowInCandidateSwitch(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var5.recycle();
                  var3.recycle();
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
               var3.recycle();
               return;
            }

            Throwable var4 = var10000;
            var5.recycle();
            var3.recycle();
            throw var4;
         }

         public void setErrorCorrectionEnable(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(6, var5, var3, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setErrorCorrectionEnable(var1);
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

         public void setKeyboardCalculatorEnable(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(17, var3, var4, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setKeyboardCalculatorEnable(var1);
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

         public void setKeyboardSwitchEnable(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(10, var4, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setKeyboardSwitchEnable(var1);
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

         public void setKeyboardWritingEnable(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(15, var3, var4, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setKeyboardWritingEnable(var1);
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

         public void setMoreLanguageEnable(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(14, var3, var4, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setMoreLanguageEnable(var1);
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

         public void setNumberKeyboardEnable(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(21, var3, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setNumberKeyboardEnable(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var5.recycle();
                  var3.recycle();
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
               var3.recycle();
               return;
            }

            Throwable var4 = var10000;
            var5.recycle();
            var3.recycle();
            throw var4;
         }

         public void setQuickTranslationEnable(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(12, var4, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setQuickTranslationEnable(var1);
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

         public void setShowAlternativeCloudSwitch(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(3, var5, var3, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setShowAlternativeCloudSwitch(var1);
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

         public void setSpecificKeyboardEnableByType(boolean var1, int var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label167;
               }

               byte var3;
               if (var1) {
                  var3 = 1;
               } else {
                  var3 = 0;
               }

               label161: {
                  try {
                     var4.writeInt(var3);
                     var4.writeInt(var2);
                     if (this.mRemote.transact(18, var4, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setSpecificKeyboardEnableByType(var1, var2);
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label167;
                  }

                  var5.recycle();
                  var4.recycle();
                  return;
               }

               try {
                  var5.readException();
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               var5.recycle();
               var4.recycle();
               return;
            }

            Throwable var6 = var10000;
            var5.recycle();
            var4.recycle();
            throw var6;
         }

         public void setSymbolJapaneseSwitch(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(1, var3, var4, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setSymbolJapaneseSwitch(var1);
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

         public void setSymbolKeyboardEnable(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(8, var5, var3, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setSymbolKeyboardEnable(var1);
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

         public void setToolBoxEnable(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(22, var3, var5, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setToolBoxEnable(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var5.recycle();
                  var3.recycle();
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
               var3.recycle();
               return;
            }

            Throwable var4 = var10000;
            var5.recycle();
            var3.recycle();
            throw var4;
         }

         public void setTraditionalInputEnable(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(13, var3, var4, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setTraditionalInputEnable(var1);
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

         public void setVoiceInputEnable(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(20, var3, var4, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setVoiceInputEnable(var1);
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

         public void setVoiceLanguageSwitchEnable(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("com.sogou.toplearning.ISwitchForTopLearning");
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
                     if (this.mRemote.transact(16, var5, var3, 0) || ISwitchForTopLearning.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     ISwitchForTopLearning.Stub.getDefaultImpl().setVoiceLanguageSwitchEnable(var1);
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
