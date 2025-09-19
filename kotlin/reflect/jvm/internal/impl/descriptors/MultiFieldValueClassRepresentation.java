package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

public final class MultiFieldValueClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type> {
   private final Map<Name, Type> map;
   private final List<Pair<Name, Type>> underlyingPropertyNamesToTypes;

   public MultiFieldValueClassRepresentation(List<? extends Pair<Name, ? extends Type>> var1) {
      Intrinsics.checkNotNullParameter(var1, "underlyingPropertyNamesToTypes");
      super((DefaultConstructorMarker)null);
      this.underlyingPropertyNamesToTypes = var1;
      Map var3 = MapsKt.toMap((Iterable)this.getUnderlyingPropertyNamesToTypes());
      boolean var2;
      if (var3.size() == this.getUnderlyingPropertyNamesToTypes().size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         this.map = var3;
      } else {
         throw new IllegalArgumentException("Some properties have the same names".toString());
      }
   }

   public List<Pair<Name, Type>> getUnderlyingPropertyNamesToTypes() {
      return this.underlyingPropertyNamesToTypes;
   }
}
