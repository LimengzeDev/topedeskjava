package kotlin.reflect.jvm.internal.impl.util.collectionUtils;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class ScopeUtilsKt {
   public static final <T> Collection<T> concat(Collection<? extends T> var0, Collection<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "collection");
      if (var1.isEmpty()) {
         return var0;
      } else if (var0 == null) {
         return var1;
      } else if (var0 instanceof LinkedHashSet) {
         ((LinkedHashSet)var0).addAll(var1);
         return var0;
      } else {
         LinkedHashSet var2 = new LinkedHashSet(var0);
         var2.addAll(var1);
         return (Collection)var2;
      }
   }

   public static final SmartList<MemberScope> listOfNonEmptyScopes(Iterable<? extends MemberScope> var0) {
      Intrinsics.checkNotNullParameter(var0, "scopes");
      Collection var2 = (Collection)(new SmartList());
      Iterator var4 = var0.iterator();

      while(var4.hasNext()) {
         Object var5 = var4.next();
         MemberScope var3 = (MemberScope)var5;
         boolean var1;
         if (var3 != null && var3 != MemberScope.Empty.INSTANCE) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var2.add(var5);
         }
      }

      return (SmartList)var2;
   }
}
