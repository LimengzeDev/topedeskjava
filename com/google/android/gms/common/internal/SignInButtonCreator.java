package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

public final class SignInButtonCreator extends RemoteCreator<ISignInButtonCreator> {
   private static final SignInButtonCreator zapf = new SignInButtonCreator();

   private SignInButtonCreator() {
      super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
   }

   public static View createView(Context var0, int var1, int var2) throws RemoteCreator.RemoteCreatorException {
      return zapf.zaa(var0, var1, var2);
   }

   private final View zaa(Context var1, int var2, int var3) throws RemoteCreator.RemoteCreatorException {
      try {
         SignInButtonConfig var5 = new SignInButtonConfig(var2, var3, (Scope[])null);
         IObjectWrapper var4 = ObjectWrapper.wrap(var1);
         View var8 = (View)ObjectWrapper.unwrap(((ISignInButtonCreator)this.getRemoteCreatorInstance(var1)).newSignInButtonFromConfig(var4, var5));
         return var8;
      } catch (Exception var6) {
         StringBuilder var7 = new StringBuilder(64);
         var7.append("Could not get button with size ");
         var7.append(var2);
         var7.append(" and color ");
         var7.append(var3);
         throw new RemoteCreator.RemoteCreatorException(var7.toString(), var6);
      }
   }

   public final ISignInButtonCreator getRemoteCreator(IBinder var1) {
      if (var1 == null) {
         return null;
      } else {
         IInterface var2 = var1.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
         return (ISignInButtonCreator)(var2 instanceof ISignInButtonCreator ? (ISignInButtonCreator)var2 : new zah(var1));
      }
   }
}
