package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

public class DeleteMultipleObjectResult extends OSSResult {
   private List<String> deletedObjects;
   private List<String> failedObjects;
   private boolean isQuiet;

   public void addDeletedObject(String var1) {
      if (this.deletedObjects == null) {
         this.deletedObjects = new ArrayList();
      }

      this.deletedObjects.add(var1);
   }

   public void addFailedObjects(String var1) {
      if (this.failedObjects == null) {
         this.failedObjects = new ArrayList();
      }

      this.failedObjects.add(var1);
   }

   public void clear() {
      List var1 = this.deletedObjects;
      if (var1 != null) {
         var1.clear();
      }

      var1 = this.failedObjects;
      if (var1 != null) {
         var1.clear();
      }

   }

   public List<String> getDeletedObjects() {
      return this.deletedObjects;
   }

   public List<String> getFailedObjects() {
      return this.failedObjects;
   }

   public boolean getQuiet() {
      return this.isQuiet;
   }

   public void setQuiet(boolean var1) {
      this.isQuiet = var1;
   }
}
