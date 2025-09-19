package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;

public class GetBucketRefererResult extends OSSResult {
   private String mAllowEmpty;
   private ArrayList<String> mReferers;

   public void addReferer(String var1) {
      if (this.mReferers == null) {
         this.mReferers = new ArrayList();
      }

      this.mReferers.add(var1);
   }

   public String getAllowEmpty() {
      return this.mAllowEmpty;
   }

   public ArrayList<String> getReferers() {
      return this.mReferers;
   }

   public void setAllowEmpty(String var1) {
      this.mAllowEmpty = var1;
   }

   public void setReferers(ArrayList<String> var1) {
      this.mReferers = var1;
   }
}
