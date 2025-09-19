package com.liulishuo.filedownloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class FileDownloadHeader implements Parcelable {
   public static final Parcelable.Creator<FileDownloadHeader> CREATOR = new Parcelable.Creator<FileDownloadHeader>() {
      public FileDownloadHeader createFromParcel(Parcel var1) {
         return new FileDownloadHeader(var1);
      }

      public FileDownloadHeader[] newArray(int var1) {
         return new FileDownloadHeader[var1];
      }
   };
   private HashMap<String, List<String>> mHeaderMap;

   public FileDownloadHeader() {
   }

   protected FileDownloadHeader(Parcel var1) {
      this.mHeaderMap = var1.readHashMap(String.class.getClassLoader());
   }

   public void add(String var1) {
      String[] var2 = var1.split(":");
      this.add(var2[0].trim(), var2[1].trim());
   }

   public void add(String var1, String var2) {
      Objects.requireNonNull(var1, "name == null");
      if (!var1.isEmpty()) {
         Objects.requireNonNull(var2, "value == null");
         if (this.mHeaderMap == null) {
            this.mHeaderMap = new HashMap();
         }

         List var4 = (List)this.mHeaderMap.get(var1);
         Object var3 = var4;
         if (var4 == null) {
            var3 = new ArrayList();
            this.mHeaderMap.put(var1, var3);
         }

         if (!((List)var3).contains(var2)) {
            ((List)var3).add(var2);
         }

      } else {
         throw new IllegalArgumentException("name is empty");
      }
   }

   public int describeContents() {
      return 0;
   }

   public HashMap<String, List<String>> getHeaders() {
      return this.mHeaderMap;
   }

   public void removeAll(String var1) {
      HashMap var2 = this.mHeaderMap;
      if (var2 != null) {
         var2.remove(var1);
      }
   }

   public String toString() {
      return this.mHeaderMap.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeMap(this.mHeaderMap);
   }
}
