package com.alibaba.android.arouter.facade;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.core.app.ActivityOptionsCompat;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.launcher.ARouter;
import java.io.Serializable;
import java.util.ArrayList;

public final class Postcard extends RouteMeta {
   private String action;
   private int enterAnim;
   private int exitAnim;
   private int flags;
   private boolean greenChannel;
   private Bundle mBundle;
   private Bundle optionsCompat;
   private IProvider provider;
   private SerializationService serializationService;
   private Object tag;
   private int timeout;
   private Uri uri;

   public Postcard() {
      this((String)null, (String)null);
   }

   public Postcard(String var1, String var2) {
      this(var1, var2, (Uri)null, (Bundle)null);
   }

   public Postcard(String var1, String var2, Uri var3, Bundle var4) {
      this.flags = -1;
      this.timeout = 300;
      this.enterAnim = -1;
      this.exitAnim = -1;
      this.setPath(var1);
      this.setGroup(var2);
      this.setUri(var3);
      Bundle var5 = var4;
      if (var4 == null) {
         var5 = new Bundle();
      }

      this.mBundle = var5;
   }

   public Postcard addFlags(int var1) {
      this.flags |= var1;
      return this;
   }

   public String getAction() {
      return this.action;
   }

   public int getEnterAnim() {
      return this.enterAnim;
   }

   public int getExitAnim() {
      return this.exitAnim;
   }

   public Bundle getExtras() {
      return this.mBundle;
   }

   public int getFlags() {
      return this.flags;
   }

   public Bundle getOptionsBundle() {
      return this.optionsCompat;
   }

   public IProvider getProvider() {
      return this.provider;
   }

   public Object getTag() {
      return this.tag;
   }

   public int getTimeout() {
      return this.timeout;
   }

   public Uri getUri() {
      return this.uri;
   }

   public Postcard greenChannel() {
      this.greenChannel = true;
      return this;
   }

   public boolean isGreenChannel() {
      return this.greenChannel;
   }

   public Object navigation() {
      return this.navigation((Context)null);
   }

   public Object navigation(Context var1) {
      return this.navigation(var1, (NavigationCallback)null);
   }

   public Object navigation(Context var1, NavigationCallback var2) {
      return ARouter.getInstance().navigation(var1, this, -1, var2);
   }

   public void navigation(Activity var1, int var2) {
      this.navigation(var1, var2, (NavigationCallback)null);
   }

   public void navigation(Activity var1, int var2, NavigationCallback var3) {
      ARouter.getInstance().navigation(var1, this, var2, var3);
   }

   public Postcard setProvider(IProvider var1) {
      this.provider = var1;
      return this;
   }

   public Postcard setTag(Object var1) {
      this.tag = var1;
      return this;
   }

   public Postcard setTimeout(int var1) {
      this.timeout = var1;
      return this;
   }

   public Postcard setUri(Uri var1) {
      this.uri = var1;
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Postcard{uri=");
      var1.append(this.uri);
      var1.append(", tag=");
      var1.append(this.tag);
      var1.append(", mBundle=");
      var1.append(this.mBundle);
      var1.append(", flags=");
      var1.append(this.flags);
      var1.append(", timeout=");
      var1.append(this.timeout);
      var1.append(", provider=");
      var1.append(this.provider);
      var1.append(", greenChannel=");
      var1.append(this.greenChannel);
      var1.append(", optionsCompat=");
      var1.append(this.optionsCompat);
      var1.append(", enterAnim=");
      var1.append(this.enterAnim);
      var1.append(", exitAnim=");
      var1.append(this.exitAnim);
      var1.append("}\n");
      var1.append(super.toString());
      return var1.toString();
   }

   public Postcard with(Bundle var1) {
      if (var1 != null) {
         this.mBundle = var1;
      }

      return this;
   }

   public Postcard withAction(String var1) {
      this.action = var1;
      return this;
   }

   public Postcard withBoolean(String var1, boolean var2) {
      this.mBundle.putBoolean(var1, var2);
      return this;
   }

   public Postcard withBundle(String var1, Bundle var2) {
      this.mBundle.putBundle(var1, var2);
      return this;
   }

   public Postcard withByte(String var1, byte var2) {
      this.mBundle.putByte(var1, var2);
      return this;
   }

   public Postcard withByteArray(String var1, byte[] var2) {
      this.mBundle.putByteArray(var1, var2);
      return this;
   }

   public Postcard withChar(String var1, char var2) {
      this.mBundle.putChar(var1, var2);
      return this;
   }

   public Postcard withCharArray(String var1, char[] var2) {
      this.mBundle.putCharArray(var1, var2);
      return this;
   }

   public Postcard withCharSequence(String var1, CharSequence var2) {
      this.mBundle.putCharSequence(var1, var2);
      return this;
   }

   public Postcard withCharSequenceArray(String var1, CharSequence[] var2) {
      this.mBundle.putCharSequenceArray(var1, var2);
      return this;
   }

   public Postcard withCharSequenceArrayList(String var1, ArrayList<CharSequence> var2) {
      this.mBundle.putCharSequenceArrayList(var1, var2);
      return this;
   }

   public Postcard withDouble(String var1, double var2) {
      this.mBundle.putDouble(var1, var2);
      return this;
   }

   public Postcard withFlags(int var1) {
      this.flags = var1;
      return this;
   }

   public Postcard withFloat(String var1, float var2) {
      this.mBundle.putFloat(var1, var2);
      return this;
   }

   public Postcard withFloatArray(String var1, float[] var2) {
      this.mBundle.putFloatArray(var1, var2);
      return this;
   }

   public Postcard withInt(String var1, int var2) {
      this.mBundle.putInt(var1, var2);
      return this;
   }

   public Postcard withIntegerArrayList(String var1, ArrayList<Integer> var2) {
      this.mBundle.putIntegerArrayList(var1, var2);
      return this;
   }

   public Postcard withLong(String var1, long var2) {
      this.mBundle.putLong(var1, var2);
      return this;
   }

   public Postcard withObject(String var1, Object var2) {
      SerializationService var3 = (SerializationService)ARouter.getInstance().navigation(SerializationService.class);
      this.serializationService = var3;
      this.mBundle.putString(var1, var3.object2Json(var2));
      return this;
   }

   public Postcard withOptionsCompat(ActivityOptionsCompat var1) {
      if (var1 != null) {
         this.optionsCompat = var1.toBundle();
      }

      return this;
   }

   public Postcard withParcelable(String var1, Parcelable var2) {
      this.mBundle.putParcelable(var1, var2);
      return this;
   }

   public Postcard withParcelableArray(String var1, Parcelable[] var2) {
      this.mBundle.putParcelableArray(var1, var2);
      return this;
   }

   public Postcard withParcelableArrayList(String var1, ArrayList<? extends Parcelable> var2) {
      this.mBundle.putParcelableArrayList(var1, var2);
      return this;
   }

   public Postcard withSerializable(String var1, Serializable var2) {
      this.mBundle.putSerializable(var1, var2);
      return this;
   }

   public Postcard withShort(String var1, short var2) {
      this.mBundle.putShort(var1, var2);
      return this;
   }

   public Postcard withShortArray(String var1, short[] var2) {
      this.mBundle.putShortArray(var1, var2);
      return this;
   }

   public Postcard withSparseParcelableArray(String var1, SparseArray<? extends Parcelable> var2) {
      this.mBundle.putSparseParcelableArray(var1, var2);
      return this;
   }

   public Postcard withString(String var1, String var2) {
      this.mBundle.putString(var1, var2);
      return this;
   }

   public Postcard withStringArrayList(String var1, ArrayList<String> var2) {
      this.mBundle.putStringArrayList(var1, var2);
      return this;
   }

   public Postcard withTransition(int var1, int var2) {
      this.enterAnim = var1;
      this.exitAnim = var2;
      return this;
   }
}
