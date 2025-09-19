package com.tpln.clauncher.bean;

import android.graphics.drawable.Drawable;
import java.util.UUID;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("},
   d2 = {"Lcom/tpln/clauncher/bean/AppInfo;", "", "()V", "cacheBytes", "", "getCacheBytes", "()Ljava/lang/Long;", "setCacheBytes", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "label", "", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "memory", "getMemory", "setMemory", "packageName", "getPackageName", "setPackageName", "storageUuid", "Ljava/util/UUID;", "getStorageUuid", "()Ljava/util/UUID;", "setStorageUuid", "(Ljava/util/UUID;)V", "uid", "", "getUid", "()I", "setUid", "(I)V", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AppInfo {
   private Long cacheBytes;
   private Drawable icon;
   private String label;
   private String memory;
   private String packageName;
   private UUID storageUuid;
   private int uid;

   public final Long getCacheBytes() {
      return this.cacheBytes;
   }

   public final Drawable getIcon() {
      return this.icon;
   }

   public final String getLabel() {
      return this.label;
   }

   public final String getMemory() {
      return this.memory;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final UUID getStorageUuid() {
      return this.storageUuid;
   }

   public final int getUid() {
      return this.uid;
   }

   public final void setCacheBytes(Long var1) {
      this.cacheBytes = var1;
   }

   public final void setIcon(Drawable var1) {
      this.icon = var1;
   }

   public final void setLabel(String var1) {
      this.label = var1;
   }

   public final void setMemory(String var1) {
      this.memory = var1;
   }

   public final void setPackageName(String var1) {
      this.packageName = var1;
   }

   public final void setStorageUuid(UUID var1) {
      this.storageUuid = var1;
   }

   public final void setUid(int var1) {
      this.uid = var1;
   }
}
