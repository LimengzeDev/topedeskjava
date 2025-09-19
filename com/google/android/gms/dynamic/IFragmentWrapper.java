package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

public interface IFragmentWrapper extends IInterface {
   Bundle getArguments() throws RemoteException;

   int getId() throws RemoteException;

   boolean getRetainInstance() throws RemoteException;

   String getTag() throws RemoteException;

   int getTargetRequestCode() throws RemoteException;

   boolean getUserVisibleHint() throws RemoteException;

   boolean isAdded() throws RemoteException;

   boolean isDetached() throws RemoteException;

   boolean isHidden() throws RemoteException;

   boolean isInLayout() throws RemoteException;

   boolean isRemoving() throws RemoteException;

   boolean isResumed() throws RemoteException;

   boolean isVisible() throws RemoteException;

   void setHasOptionsMenu(boolean var1) throws RemoteException;

   void setMenuVisibility(boolean var1) throws RemoteException;

   void setRetainInstance(boolean var1) throws RemoteException;

   void setUserVisibleHint(boolean var1) throws RemoteException;

   void startActivity(Intent var1) throws RemoteException;

   void startActivityForResult(Intent var1, int var2) throws RemoteException;

   void zza(IObjectWrapper var1) throws RemoteException;

   IObjectWrapper zzae() throws RemoteException;

   IFragmentWrapper zzaf() throws RemoteException;

   IObjectWrapper zzag() throws RemoteException;

   IFragmentWrapper zzah() throws RemoteException;

   IObjectWrapper zzai() throws RemoteException;

   void zzb(IObjectWrapper var1) throws RemoteException;

   public abstract static class Stub extends zzb implements IFragmentWrapper {
      public Stub() {
         super("com.google.android.gms.dynamic.IFragmentWrapper");
      }

      public static IFragmentWrapper asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            return (IFragmentWrapper)(var1 instanceof IFragmentWrapper ? (IFragmentWrapper)var1 : new zza(var0));
         }
      }

      protected final boolean zza(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         boolean var5;
         IObjectWrapper var6;
         IFragmentWrapper var7;
         switch (var1) {
            case 2:
               var6 = this.zzae();
               var3.writeNoException();
               zzc.zza(var3, (IInterface)var6);
               break;
            case 3:
               Bundle var9 = this.getArguments();
               var3.writeNoException();
               zzc.zzb(var3, var9);
               break;
            case 4:
               var1 = this.getId();
               var3.writeNoException();
               var3.writeInt(var1);
               break;
            case 5:
               var7 = this.zzaf();
               var3.writeNoException();
               zzc.zza(var3, (IInterface)var7);
               break;
            case 6:
               var6 = this.zzag();
               var3.writeNoException();
               zzc.zza(var3, (IInterface)var6);
               break;
            case 7:
               var5 = this.getRetainInstance();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 8:
               String var8 = this.getTag();
               var3.writeNoException();
               var3.writeString(var8);
               break;
            case 9:
               var7 = this.zzah();
               var3.writeNoException();
               zzc.zza(var3, (IInterface)var7);
               break;
            case 10:
               var1 = this.getTargetRequestCode();
               var3.writeNoException();
               var3.writeInt(var1);
               break;
            case 11:
               var5 = this.getUserVisibleHint();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 12:
               var6 = this.zzai();
               var3.writeNoException();
               zzc.zza(var3, (IInterface)var6);
               break;
            case 13:
               var5 = this.isAdded();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 14:
               var5 = this.isDetached();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 15:
               var5 = this.isHidden();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 16:
               var5 = this.isInLayout();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 17:
               var5 = this.isRemoving();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 18:
               var5 = this.isResumed();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 19:
               var5 = this.isVisible();
               var3.writeNoException();
               zzc.writeBoolean(var3, var5);
               break;
            case 20:
               this.zza(IObjectWrapper.Stub.asInterface(var2.readStrongBinder()));
               var3.writeNoException();
               break;
            case 21:
               this.setHasOptionsMenu(zzc.zza(var2));
               var3.writeNoException();
               break;
            case 22:
               this.setMenuVisibility(zzc.zza(var2));
               var3.writeNoException();
               break;
            case 23:
               this.setRetainInstance(zzc.zza(var2));
               var3.writeNoException();
               break;
            case 24:
               this.setUserVisibleHint(zzc.zza(var2));
               var3.writeNoException();
               break;
            case 25:
               this.startActivity((Intent)zzc.zza(var2, Intent.CREATOR));
               var3.writeNoException();
               break;
            case 26:
               this.startActivityForResult((Intent)zzc.zza(var2, Intent.CREATOR), var2.readInt());
               var3.writeNoException();
               break;
            case 27:
               this.zzb(IObjectWrapper.Stub.asInterface(var2.readStrongBinder()));
               var3.writeNoException();
               break;
            default:
               return false;
         }

         return true;
      }

      public static final class zza extends com.google.android.gms.internal.common.zza implements IFragmentWrapper {
         zza(IBinder var1) {
            super(var1, "com.google.android.gms.dynamic.IFragmentWrapper");
         }

         public final Bundle getArguments() throws RemoteException {
            Parcel var1 = this.zza(3, this.zza());
            Bundle var2 = (Bundle)zzc.zza(var1, Bundle.CREATOR);
            var1.recycle();
            return var2;
         }

         public final int getId() throws RemoteException {
            Parcel var2 = this.zza(4, this.zza());
            int var1 = var2.readInt();
            var2.recycle();
            return var1;
         }

         public final boolean getRetainInstance() throws RemoteException {
            Parcel var2 = this.zza(7, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final String getTag() throws RemoteException {
            Parcel var1 = this.zza(8, this.zza());
            String var2 = var1.readString();
            var1.recycle();
            return var2;
         }

         public final int getTargetRequestCode() throws RemoteException {
            Parcel var2 = this.zza(10, this.zza());
            int var1 = var2.readInt();
            var2.recycle();
            return var1;
         }

         public final boolean getUserVisibleHint() throws RemoteException {
            Parcel var2 = this.zza(11, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final boolean isAdded() throws RemoteException {
            Parcel var2 = this.zza(13, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final boolean isDetached() throws RemoteException {
            Parcel var2 = this.zza(14, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final boolean isHidden() throws RemoteException {
            Parcel var2 = this.zza(15, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final boolean isInLayout() throws RemoteException {
            Parcel var2 = this.zza(16, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final boolean isRemoving() throws RemoteException {
            Parcel var2 = this.zza(17, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final boolean isResumed() throws RemoteException {
            Parcel var2 = this.zza(18, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final boolean isVisible() throws RemoteException {
            Parcel var2 = this.zza(19, this.zza());
            boolean var1 = zzc.zza(var2);
            var2.recycle();
            return var1;
         }

         public final void setHasOptionsMenu(boolean var1) throws RemoteException {
            Parcel var2 = this.zza();
            zzc.writeBoolean(var2, var1);
            this.zzb(21, var2);
         }

         public final void setMenuVisibility(boolean var1) throws RemoteException {
            Parcel var2 = this.zza();
            zzc.writeBoolean(var2, var1);
            this.zzb(22, var2);
         }

         public final void setRetainInstance(boolean var1) throws RemoteException {
            Parcel var2 = this.zza();
            zzc.writeBoolean(var2, var1);
            this.zzb(23, var2);
         }

         public final void setUserVisibleHint(boolean var1) throws RemoteException {
            Parcel var2 = this.zza();
            zzc.writeBoolean(var2, var1);
            this.zzb(24, var2);
         }

         public final void startActivity(Intent var1) throws RemoteException {
            Parcel var2 = this.zza();
            zzc.zza(var2, (Parcelable)var1);
            this.zzb(25, var2);
         }

         public final void startActivityForResult(Intent var1, int var2) throws RemoteException {
            Parcel var3 = this.zza();
            zzc.zza(var3, (Parcelable)var1);
            var3.writeInt(var2);
            this.zzb(26, var3);
         }

         public final void zza(IObjectWrapper var1) throws RemoteException {
            Parcel var2 = this.zza();
            zzc.zza(var2, (IInterface)var1);
            this.zzb(20, var2);
         }

         public final IObjectWrapper zzae() throws RemoteException {
            Parcel var2 = this.zza(2, this.zza());
            IObjectWrapper var1 = IObjectWrapper.Stub.asInterface(var2.readStrongBinder());
            var2.recycle();
            return var1;
         }

         public final IFragmentWrapper zzaf() throws RemoteException {
            Parcel var1 = this.zza(5, this.zza());
            IFragmentWrapper var2 = IFragmentWrapper.Stub.asInterface(var1.readStrongBinder());
            var1.recycle();
            return var2;
         }

         public final IObjectWrapper zzag() throws RemoteException {
            Parcel var2 = this.zza(6, this.zza());
            IObjectWrapper var1 = IObjectWrapper.Stub.asInterface(var2.readStrongBinder());
            var2.recycle();
            return var1;
         }

         public final IFragmentWrapper zzah() throws RemoteException {
            Parcel var2 = this.zza(9, this.zza());
            IFragmentWrapper var1 = IFragmentWrapper.Stub.asInterface(var2.readStrongBinder());
            var2.recycle();
            return var1;
         }

         public final IObjectWrapper zzai() throws RemoteException {
            Parcel var1 = this.zza(12, this.zza());
            IObjectWrapper var2 = IObjectWrapper.Stub.asInterface(var1.readStrongBinder());
            var1.recycle();
            return var2;
         }

         public final void zzb(IObjectWrapper var1) throws RemoteException {
            Parcel var2 = this.zza();
            zzc.zza(var2, (IInterface)var1);
            this.zzb(27, var2);
         }
      }
   }
}
