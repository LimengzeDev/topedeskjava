package com.tpln.desktop_login.bean;

import com.contrarywind.interfaces.IPickerViewData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\b\u0010\"\u001a\u00020\u0006H\u0016J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"},
   d2 = {"Lcom/tpln/desktop_login/bean/ProvinceBean;", "Lcom/contrarywind/interfaces/IPickerViewData;", "parentID", "", "regionID", "regionName", "", "city", "", "Lcom/tpln/desktop_login/bean/CityBean;", "(IILjava/lang/String;Ljava/util/List;)V", "getCity", "()Ljava/util/List;", "setCity", "(Ljava/util/List;)V", "getParentID", "()I", "setParentID", "(I)V", "getRegionID", "setRegionID", "getRegionName", "()Ljava/lang/String;", "setRegionName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "getPickerViewText", "hashCode", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ProvinceBean implements IPickerViewData {
   private List<CityBean> city;
   private int parentID;
   private int regionID;
   private String regionName;

   public ProvinceBean(int var1, int var2, String var3, List<CityBean> var4) {
      Intrinsics.checkNotNullParameter(var3, "regionName");
      Intrinsics.checkNotNullParameter(var4, "city");
      super();
      this.parentID = var1;
      this.regionID = var2;
      this.regionName = var3;
      this.city = var4;
   }

   // $FF: synthetic method
   public static ProvinceBean copy$default(ProvinceBean var0, int var1, int var2, String var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.parentID;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.regionID;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.regionName;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.city;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final int component1() {
      return this.parentID;
   }

   public final int component2() {
      return this.regionID;
   }

   public final String component3() {
      return this.regionName;
   }

   public final List<CityBean> component4() {
      return this.city;
   }

   public final ProvinceBean copy(int var1, int var2, String var3, List<CityBean> var4) {
      Intrinsics.checkNotNullParameter(var3, "regionName");
      Intrinsics.checkNotNullParameter(var4, "city");
      return new ProvinceBean(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ProvinceBean)) {
         return false;
      } else {
         ProvinceBean var2 = (ProvinceBean)var1;
         if (this.parentID != var2.parentID) {
            return false;
         } else if (this.regionID != var2.regionID) {
            return false;
         } else if (!Intrinsics.areEqual(this.regionName, var2.regionName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.city, var2.city);
         }
      }
   }

   public final List<CityBean> getCity() {
      return this.city;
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

   public int hashCode() {
      return ((this.parentID * 31 + this.regionID) * 31 + this.regionName.hashCode()) * 31 + this.city.hashCode();
   }

   public final void setCity(List<CityBean> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.city = var1;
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

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ProvinceBean(parentID=");
      var1.append(this.parentID);
      var1.append(", regionID=");
      var1.append(this.regionID);
      var1.append(", regionName=");
      var1.append(this.regionName);
      var1.append(", city=");
      var1.append(this.city);
      var1.append(')');
      return var1.toString();
   }
}
