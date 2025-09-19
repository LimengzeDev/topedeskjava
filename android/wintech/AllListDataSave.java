package android.wintech;

import android.content.Context;
import android.wintech.sql.SqliteOperational;
import java.util.ArrayList;
import java.util.List;

public class AllListDataSave {
   private SqliteOperational mysql;

   public AllListDataSave(Context var1) {
      this.mysql = new SqliteOperational(var1);
   }

   public void addBlackUrlList(List<String> var1) {
      this.addDataList("black_urls", var1);
   }

   public void addBlackipList(List<String> var1) {
      this.addDataList("black_ips", var1);
   }

   public void addDataList(String var1, List<String> var2) {
      if (var2 != null && var2.size() > 0) {
         for(int var3 = 0; var3 < var2.size(); ++var3) {
            this.mysql.wintech_inset_data(var1, (String)var2.get(var3));
         }
      }

   }

   public void deleteAllUrlIpData() {
      this.mysql.wintech_delete_data("black_urls");
      this.mysql.wintech_delete_data("black_ips");
   }

   public List<String> getBlackUrlList() {
      return this.getDataList("black_urls");
   }

   public List<String> getBlackipList() {
      return this.getDataList("black_ips");
   }

   public boolean getDataBoolean(String var1) {
      List var4 = this.mysql.wintech_query_data(var1);
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         if (((String)var4.get(0)).equals("0")) {
            var2 = var3;
         } else {
            var2 = true;
         }
      }

      return var2;
   }

   public List<String> getDataList(String var1) {
      ArrayList var3 = new ArrayList();
      List var4 = this.mysql.wintech_query_data(var1);
      if (var4 != null && var4.size() > 0) {
         for(int var2 = 0; var2 < var4.size(); ++var2) {
            if (((String)var4.get(var2)).length() > 0) {
               var3.add((String)var4.get(var2));
            }
         }
      }

      return var3;
   }

   public List<String> getDisRunAppList() {
      return this.getDataList("dis_run_apps");
   }

   public List<String> getKeepAliveList() {
      return this.getDataList("alive_apps");
   }

   public List<String> getNetBlackAppList() {
      return this.getDataList("black_net_apps");
   }

   public boolean getNetFirWall() {
      return this.getDataBoolean("fire_wall");
   }

   public List<String> getNetWhiteAppList() {
      return this.getDataList("white_net_apps");
   }

   public List<String> getNotificationWhiteList() {
      return this.getDataList("notification_white_apps");
   }

   public List<String> getPackageBalckList() {
      return this.getDataList("uninstall_apps");
   }

   public List<String> getPackageWhiteList() {
      return this.getDataList("white_apps");
   }

   public List<String> getPermissionAppList() {
      return this.getDataList("permission_apps");
   }

   public List<String> getUrlWhiteList() {
      return this.getDataList("white_urls");
   }

   public List<String> getipWhiteList() {
      return this.getDataList("white_ips");
   }

   public void setBlackUrlList(List<String> var1) {
      this.setDataList("black_urls", var1);
   }

   public void setBlackipList(List<String> var1) {
      this.setDataList("black_ips", var1);
   }

   public void setDataBoolean(String var1, boolean var2) {
      this.mysql.wintech_delete_data(var1);
      String var3;
      if (var2) {
         var3 = "1";
      } else {
         var3 = "0";
      }

      this.mysql.wintech_inset_data(var1, var3);
   }

   public void setDataList(String var1, List<String> var2) {
      this.mysql.wintech_delete_data(var1);
      if (var2 != null && var2.size() > 0) {
         for(int var3 = 0; var3 < var2.size(); ++var3) {
            this.mysql.wintech_inset_data(var1, (String)var2.get(var3));
         }
      }

   }

   public void setDisRunAppList(List<String> var1) {
      this.setDataList("dis_run_apps", var1);
   }

   public void setKeepAliveList(List<String> var1) {
      this.setDataList("alive_apps", var1);
   }

   public void setNetBlackAppList(List<String> var1) {
      this.setDataList("black_net_apps", var1);
   }

   public void setNetFirWall(boolean var1) {
      this.setDataBoolean("fire_wall", var1);
      if (!var1) {
         this.deleteAllUrlIpData();
      }

   }

   public void setNetWhiteAppList(List<String> var1) {
      this.setDataList("white_net_apps", var1);
   }

   public void setNotificationWhiteList(List<String> var1) {
      this.setDataList("notification_white_apps", var1);
   }

   public void setPackageBalckList(List<String> var1) {
      this.setDataList("uninstall_apps", var1);
   }

   public void setPackageWhiteList(List<String> var1) {
      this.setDataList("white_apps", var1);
   }

   public void setPermissionAppList(List<String> var1) {
      this.setDataList("permission_apps", var1);
   }

   public void setUrlWhiteList(List<String> var1) {
      this.setDataList("white_urls", var1);
   }

   public void setipWhiteList(List<String> var1) {
      this.setDataList("white_ips", var1);
   }
}
