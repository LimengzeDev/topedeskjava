package com.tpln.view.widget.note;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0011\u001a\u00020\bJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0015\u001a\u00020\fJ\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0018\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0019\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u001b\u001a\u00020\u00172\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001c\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u001e\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\b\u0010\u001f\u001a\u00020\u0004H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "},
   d2 = {"Lcom/tpln/view/widget/note/OssAuthInfo;", "", "()V", "accessId", "", "callback", "dir", "expireTime", "", "host", "policy", "randomFilename", "", "signature", "getAccessId", "getCallback", "getDir", "getExpireTime", "getHost", "getPolicy", "getSignature", "isRandomFilename", "setAccessId", "", "setCallback", "setDir", "setExpireTime", "setHost", "setPolicy", "setRandomFilename", "setSignature", "toString", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class OssAuthInfo {
   private String accessId;
   private String callback;
   private String dir;
   private long expireTime;
   private String host;
   private String policy;
   private boolean randomFilename;
   private String signature;

   public final String getAccessId() {
      return this.accessId;
   }

   public final String getCallback() {
      return this.callback;
   }

   public final String getDir() {
      return this.dir;
   }

   public final long getExpireTime() {
      return this.expireTime;
   }

   public final String getHost() {
      return this.host;
   }

   public final String getPolicy() {
      return this.policy;
   }

   public final String getSignature() {
      return this.signature;
   }

   public final boolean isRandomFilename() {
      return this.randomFilename;
   }

   public final void setAccessId(String var1) {
      this.accessId = var1;
   }

   public final void setCallback(String var1) {
      this.callback = var1;
   }

   public final void setDir(String var1) {
      this.dir = var1;
   }

   public final void setExpireTime(long var1) {
      this.expireTime = var1;
   }

   public final void setHost(String var1) {
      this.host = var1;
   }

   public final void setPolicy(String var1) {
      this.policy = var1;
   }

   public final void setRandomFilename(boolean var1) {
      this.randomFilename = var1;
   }

   public final void setSignature(String var1) {
      this.signature = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("OssAuthInfo{accessId='");
      var1.append(this.accessId);
      var1.append("', policy='");
      var1.append(this.policy);
      var1.append("', signature='");
      var1.append(this.signature);
      var1.append("', dir='");
      var1.append(this.dir);
      var1.append("', host='");
      var1.append(this.host);
      var1.append("', expireTime=");
      var1.append(this.expireTime);
      var1.append(", callback='");
      var1.append(this.callback);
      var1.append("', randomFilename='");
      var1.append(this.randomFilename);
      var1.append("'}");
      return var1.toString();
   }
}
