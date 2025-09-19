package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

public final class InlineClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type> {
   private final Name underlyingPropertyName;
   private final Type underlyingType;

   public InlineClassRepresentation(Name var1, Type var2) {
      Intrinsics.checkNotNullParameter(var1, "underlyingPropertyName");
      Intrinsics.checkNotNullParameter(var2, "underlyingType");
      super((DefaultConstructorMarker)null);
      this.underlyingPropertyName = var1;
      this.underlyingType = var2;
   }

   public final Name getUnderlyingPropertyName() {
      return this.underlyingPropertyName;
   }

   public List<Pair<Name, Type>> getUnderlyingPropertyNamesToTypes() {
      return CollectionsKt.listOf(TuplesKt.to(this.underlyingPropertyName, this.underlyingType));
   }

   public final Type getUnderlyingType() {
      return this.underlyingType;
   }
}
