package com.android.deskclock.provider;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B!\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J+\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\b\u0010\u001e\u001a\u00020\u0006H\u0016J\u0013\u0010\u001f\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0002\u001a\u00020\u0003J\t\u0010%\u001a\u00020\bHÖ\u0001J\u0018\u0010&\u001a\u00020$2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0006H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006)"},
   d2 = {"Lcom/android/deskclock/provider/Ringtone;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "id", "", "title", "", "uri", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "isPlaying", "", "()Z", "setPlaying", "(Z)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getUri", "setUri", "component1", "component2", "component3", "copy", "describeContents", "equals", "other", "", "hashCode", "readFromParcel", "", "toString", "writeToParcel", "flags", "CREATOR", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Ringtone implements Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private int id;
   private boolean isPlaying;
   private String title;
   private String uri;

   public Ringtone(int var1, String var2, String var3) {
      this.id = var1;
      this.title = var2;
      this.uri = var3;
   }

   public Ringtone(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      this(var1.readInt(), var1.readString(), var1.readString());
   }

   // $FF: synthetic method
   public static Ringtone copy$default(Ringtone var0, int var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.title;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.uri;
      }

      return var0.copy(var1, var2, var3);
   }

   public final int component1() {
      return this.id;
   }

   public final String component2() {
      return this.title;
   }

   public final String component3() {
      return this.uri;
   }

   public final Ringtone copy(int var1, String var2, String var3) {
      return new Ringtone(var1, var2, var3);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Ringtone)) {
         return false;
      } else {
         Ringtone var2 = (Ringtone)var1;
         if (this.id != var2.id) {
            return false;
         } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.uri, var2.uri);
         }
      }
   }

   public final int getId() {
      return this.id;
   }

   public final String getTitle() {
      return this.title;
   }

   public final String getUri() {
      return this.uri;
   }

   public int hashCode() {
      int var3 = this.id;
      String var4 = this.title;
      int var2 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      var4 = this.uri;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return (var3 * 31 + var1) * 31 + var2;
   }

   public final boolean isPlaying() {
      return this.isPlaying;
   }

   public final void readFromParcel(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      this.id = var1.readInt();
      this.title = var1.readString();
      this.uri = var1.readString();
   }

   public final void setId(int var1) {
      this.id = var1;
   }

   public final void setPlaying(boolean var1) {
      this.isPlaying = var1;
   }

   public final void setTitle(String var1) {
      this.title = var1;
   }

   public final void setUri(String var1) {
      this.uri = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Ringtone(id=");
      var1.append(this.id);
      var1.append(", title=");
      var1.append(this.title);
      var1.append(", uri=");
      var1.append(this.uri);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeInt(this.id);
      var1.writeString(this.title);
      var1.writeString(this.uri);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/android/deskclock/provider/Ringtone$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/android/deskclock/provider/Ringtone;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/android/deskclock/provider/Ringtone;", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<Ringtone> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public Ringtone createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new Ringtone(var1);
      }

      public Ringtone[] newArray(int var1) {
         return new Ringtone[var1];
      }
   }
}
