package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleFragment;

public abstract class DialogRedirect implements DialogInterface.OnClickListener {
   public static DialogRedirect getInstance(Activity var0, Intent var1, int var2) {
      return new zac(var1, var0, var2);
   }

   public static DialogRedirect getInstance(Fragment var0, Intent var1, int var2) {
      return new zad(var1, var0, var2);
   }

   public static DialogRedirect getInstance(LifecycleFragment var0, Intent var1, int var2) {
      return new zae(var1, var0, var2);
   }

   public void onClick(DialogInterface var1, int var2) {
      try {
         this.redirect();
         return;
      } catch (ActivityNotFoundException var6) {
         Log.e("DialogRedirect", "Failed to start resolution intent", var6);
      } finally {
         var1.dismiss();
      }

   }

   protected abstract void redirect();
}
