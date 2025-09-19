package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
   public final int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!this.getClass().isInstance(var1)) {
         return false;
      } else {
         FastJsonResponse var4 = (FastJsonResponse)var1;
         Iterator var2 = this.getFieldMappings().values().iterator();

         FastJsonResponse.Field var3;
         label33:
         do {
            do {
               if (!var2.hasNext()) {
                  return true;
               }

               var3 = (FastJsonResponse.Field)var2.next();
               if (this.isFieldSet(var3)) {
                  continue label33;
               }
            } while(!var4.isFieldSet(var3));

            return false;
         } while(var4.isFieldSet(var3) && this.getFieldValue(var3).equals(var4.getFieldValue(var3)));

         return false;
      }
   }

   public Object getValueObject(String var1) {
      return null;
   }

   public int hashCode() {
      Iterator var3 = this.getFieldMappings().values().iterator();
      int var1 = 0;

      while(var3.hasNext()) {
         FastJsonResponse.Field var2 = (FastJsonResponse.Field)var3.next();
         if (this.isFieldSet(var2)) {
            var1 = var1 * 31 + this.getFieldValue(var2).hashCode();
         }
      }

      return var1;
   }

   public boolean isPrimitiveFieldSet(String var1) {
      return false;
   }

   public byte[] toByteArray() {
      Parcel var2 = Parcel.obtain();
      this.writeToParcel(var2, 0);
      byte[] var1 = var2.marshall();
      var2.recycle();
      return var1;
   }
}
