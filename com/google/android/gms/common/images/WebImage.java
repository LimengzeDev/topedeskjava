package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

public final class WebImage extends AbstractSafeParcelable {
   public static final Parcelable.Creator<WebImage> CREATOR = new zae();
   private final int zalf;
   private final int zane;
   private final int zanf;
   private final Uri zang;

   WebImage(int var1, Uri var2, int var3, int var4) {
      this.zalf = var1;
      this.zang = var2;
      this.zane = var3;
      this.zanf = var4;
   }

   public WebImage(Uri var1) throws IllegalArgumentException {
      this(var1, 0, 0);
   }

   public WebImage(Uri var1, int var2, int var3) throws IllegalArgumentException {
      this(1, var1, var2, var3);
      if (var1 != null) {
         if (var2 < 0 || var3 < 0) {
            throw new IllegalArgumentException("width and height must not be negative");
         }
      } else {
         throw new IllegalArgumentException("url cannot be null");
      }
   }

   public WebImage(JSONObject var1) throws IllegalArgumentException {
      this(zaa(var1), var1.optInt("width", 0), var1.optInt("height", 0));
   }

   private static Uri zaa(JSONObject var0) {
      Uri var2;
      if (var0.has("url")) {
         try {
            var2 = Uri.parse(var0.getString("url"));
            return var2;
         } catch (JSONException var1) {
         }
      }

      var2 = null;
      return var2;
   }

   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         if (var1 != null && var1 instanceof WebImage) {
            WebImage var2 = (WebImage)var1;
            if (Objects.equal(this.zang, var2.zang) && this.zane == var2.zane && this.zanf == var2.zanf) {
               return true;
            }
         }

         return false;
      }
   }

   public final int getHeight() {
      return this.zanf;
   }

   public final Uri getUrl() {
      return this.zang;
   }

   public final int getWidth() {
      return this.zane;
   }

   public final int hashCode() {
      return Objects.hashCode(this.zang, this.zane, this.zanf);
   }

   public final JSONObject toJson() {
      JSONObject var2 = new JSONObject();

      try {
         var2.put("url", this.zang.toString());
         var2.put("width", this.zane);
         var2.put("height", this.zanf);
      } catch (JSONException var3) {
      }

      return var2;
   }

   public final String toString() {
      return String.format(Locale.US, "Image %dx%d %s", this.zane, this.zanf, this.zang.toString());
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeParcelable(var1, 2, this.getUrl(), var2, false);
      SafeParcelWriter.writeInt(var1, 3, this.getWidth());
      SafeParcelWriter.writeInt(var1, 4, this.getHeight());
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
