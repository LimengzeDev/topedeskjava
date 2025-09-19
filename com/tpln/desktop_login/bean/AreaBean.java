package com.tpln.desktop_login.bean;

import com.contrarywind.interfaces.IPickerViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0006H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"},
   d2 = {"Lcom/tpln/desktop_login/bean/AreaBean;", "Lcom/contrarywind/interfaces/IPickerViewData;", "parentID", "", "regionID", "regionName", "", "(IILjava/lang/String;)V", "getParentID", "()I", "setParentID", "(I)V", "getRegionID", "setRegionID", "getRegionName", "()Ljava/lang/String;", "setRegionName", "(Ljava/lang/String;)V", "getPickerViewText", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AreaBean implements IPickerViewData {
   private int parentID;
   private int regionID;
   private String regionName;

   public AreaBean(int var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var3, "regionName");
      super();
      this.parentID = var1;
      this.regionID = var2;
      this.regionName = var3;
   }

   public final int getParentID() {
      return this.parentID;
   }

   public String getPickerViewText() {
      return this.regionName;
   }

   public final int getRegionID() {
      return this.regionID;
   }

   public final String getRegionName() {
      return this.regionName;
   }

   public final void setParentID(int var1) {
      this.parentID = var1;
   }

   public final void setRegionID(int var1) {
      this.regionID = var1;
   }

   public final void setRegionName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.regionName = var1;
   }
}
