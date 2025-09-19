package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

public abstract class ValueClassRepresentation<Type extends SimpleTypeMarker> {
   private ValueClassRepresentation() {
   }

   // $FF: synthetic method
   public ValueClassRepresentation(DefaultConstructorMarker var1) {
      this();
   }

   public abstract List<Pair<Name, Type>> getUnderlyingPropertyNamesToTypes();

   public final <Other extends SimpleTypeMarker> ValueClassRepresentation<Other> mapUnderlyingType(Function1<? super Type, ? extends Other> var1) {
      Intrinsics.checkNotNullParameter(var1, "transform");
      ValueClassRepresentation var5;
      if (this instanceof InlineClassRepresentation) {
         InlineClassRepresentation var2 = (InlineClassRepresentation)this;
         var5 = (ValueClassRepresentation)(new InlineClassRepresentation(var2.getUnderlyingPropertyName(), (SimpleTypeMarker)var1.invoke(var2.getUnderlyingType())));
      } else {
         if (!(this instanceof MultiFieldValueClassRepresentation)) {
            throw new NoWhenBranchMatchedException();
         }

         Iterable var3 = (Iterable)this.getUnderlyingPropertyNamesToTypes();
         Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var4 = var3.iterator();

         while(var4.hasNext()) {
            Pair var7 = (Pair)var4.next();
            var6.add(TuplesKt.to((Name)var7.component1(), var1.invoke((SimpleTypeMarker)var7.component2())));
         }

         var5 = (ValueClassRepresentation)(new MultiFieldValueClassRepresentation((List)var6));
      }

      return var5;
   }
}
