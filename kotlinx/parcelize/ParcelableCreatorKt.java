package kotlinx.parcelize;

import android.os.Parcelable;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b¨\u0006\u0004"},
   d2 = {"parcelableCreator", "Landroid/os/Parcelable$Creator;", "T", "Landroid/os/Parcelable;", "parcelize-runtime"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class ParcelableCreatorKt {
   // $FF: synthetic method
   public static final <T extends Parcelable> Parcelable.Creator<T> parcelableCreator() {
      Intrinsics.reifiedOperationMarker(4, "T");
      Class var0 = Parcelable.class;
      Class var1 = (Class)var0;
      Field var3 = var0.getDeclaredField("CREATOR");
      Parcelable.Creator var2 = null;
      Object var5 = var3.get((Object)null);
      if (var5 instanceof Parcelable.Creator) {
         var2 = (Parcelable.Creator)var5;
      }

      if (var2 != null) {
         Parcelable.Creator var6 = (Parcelable.Creator)var2;
         return var2;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Could not access CREATOR field in class ");
         Intrinsics.reifiedOperationMarker(4, "T");
         var4.append(Reflection.getOrCreateKotlinClass(Parcelable.class).getSimpleName());
         throw new IllegalArgumentException(var4.toString());
      }
   }
}
