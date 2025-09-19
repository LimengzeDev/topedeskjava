package com.tpln.clauncher;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015¨\u0006\u001f"},
   d2 = {"Lcom/tpln/clauncher/ComponentInfo;", "", "()V", "icon", "", "getIcon", "()I", "setIcon", "(I)V", "isCanUpdate", "", "()Z", "setCanUpdate", "(Z)V", "isPlugin", "setPlugin", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "packageName", "getPackageName", "setPackageName", "pluginName", "getPluginName", "setPluginName", "startActivity", "getStartActivity", "setStartActivity", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ComponentInfo {
   private int icon;
   private boolean isCanUpdate;
   private boolean isPlugin;
   private String name;
   private String packageName;
   private String pluginName;
   private String startActivity;

   public final int getIcon() {
      return this.icon;
   }

   public final String getName() {
      return this.name;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final String getPluginName() {
      return this.pluginName;
   }

   public final String getStartActivity() {
      return this.startActivity;
   }

   public final boolean isCanUpdate() {
      return this.isCanUpdate;
   }

   public final boolean isPlugin() {
      return this.isPlugin;
   }

   public final void setCanUpdate(boolean var1) {
      this.isCanUpdate = var1;
   }

   public final void setIcon(int var1) {
      this.icon = var1;
   }

   public final void setName(String var1) {
      this.name = var1;
   }

   public final void setPackageName(String var1) {
      this.packageName = var1;
   }

   public final void setPlugin(boolean var1) {
      this.isPlugin = var1;
   }

   public final void setPluginName(String var1) {
      this.pluginName = var1;
   }

   public final void setStartActivity(String var1) {
      this.startActivity = var1;
   }
}
