package com.sensorsdata.analytics.android.sdk.visual.model;

import java.io.Serializable;

public class ViewNode implements Serializable {
   private static final long serialVersionUID = -1242947408632673572L;
   private String viewContent;
   private String viewOriginalPath;
   private String viewPath;
   private String viewPosition;
   private String viewType;

   public ViewNode(String var1, String var2) {
      this((String)null, (String)null, (String)null, var1, var2);
   }

   public ViewNode(String var1, String var2, String var3) {
      this(var1, var2, var3, (String)null, (String)null);
   }

   public ViewNode(String var1, String var2, String var3, String var4, String var5) {
      this.viewPosition = var1;
      this.viewOriginalPath = var2;
      this.viewPath = var3;
      this.viewContent = var4;
      this.viewType = var5;
   }

   public String getViewContent() {
      return this.viewContent;
   }

   public String getViewOriginalPath() {
      return this.viewOriginalPath;
   }

   public String getViewPath() {
      return this.viewPath;
   }

   public String getViewPosition() {
      return this.viewPosition;
   }

   public String getViewType() {
      return this.viewType;
   }

   public void setViewContent(String var1) {
      this.viewContent = var1;
   }

   public void setViewOriginalPath(String var1) {
      this.viewOriginalPath = var1;
   }

   public void setViewPath(String var1) {
      this.viewPath = var1;
   }

   public void setViewPosition(String var1) {
      this.viewPosition = var1;
   }

   public void setViewType(String var1) {
      this.viewType = var1;
   }
}
