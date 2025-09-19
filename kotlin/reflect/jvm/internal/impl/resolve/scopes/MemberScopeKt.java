package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class MemberScopeKt {
   public static final Set<Name> flatMapClassifierNamesOrNull(Iterable<? extends MemberScope> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Collection var1 = (Collection)(new HashSet());
      Iterator var2 = var0.iterator();

      Collection var3;
      while(true) {
         var3 = var1;
         if (!var2.hasNext()) {
            break;
         }

         var0 = (Iterable)((MemberScope)var2.next()).getClassifierNames();
         if (var0 == null) {
            var3 = null;
            break;
         }

         CollectionsKt.addAll(var1, var0);
      }

      return (Set)var3;
   }
}
