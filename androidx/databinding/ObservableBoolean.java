package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableBoolean extends BaseObservableField implements Parcelable, Serializable {
   public static final Parcelable.Creator<ObservableBoolean> CREATOR = new Parcelable.Creator<ObservableBoolean>() {
      public ObservableBoolean createFromParcel(Parcel var1) {
         int var2 = var1.readInt();
         boolean var3 = true;
         if (var2 != 1) {
            var3 = false;
         }

         return new ObservableBoolean(var3);
      }

      public ObservableBoolean[] newArray(int var1) {
         return new ObservableBoolean[var1];
      }
   };
   static final long serialVersionUID = 1L;
   private boolean mValue;

   public ObservableBoolean() {
   }

   public ObservableBoolean(boolean var1) {
      this.mValue = var1;
   }

   public ObservableBoolean(Observable... var1) {
      super(var1);
   }

   public int describeContents() {
      return 0;
   }

   public boolean get() {
      return this.mValue;
   }

   public void set(boolean var1) {
      if (var1 != this.mValue) {
         this.mValue = var1;
         this.notifyChange();
      }

   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.mValue);
   }
}
