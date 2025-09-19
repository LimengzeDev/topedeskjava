package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public final class OverridingUtilsKt {
   public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(Collection<? extends H> var0, Function1<? super H, ? extends CallableDescriptor> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "descriptorByHandle");
      if (var0.size() <= 1) {
         return var0;
      } else {
         LinkedList var2 = new LinkedList(var0);
         SmartSet var8 = SmartSet.Companion.create();

         while(true) {
            while(true) {
               Collection var4 = (Collection)var2;
               if (!(var4.isEmpty() ^ true)) {
                  return (Collection)var8;
               }

               Object var5 = CollectionsKt.first((List)var2);
               SmartSet var3 = SmartSet.Companion.create();
               Collection var6 = OverridingUtil.extractMembersOverridableInBothWays(var5, var4, var1, (Function1)(new Function1<H, Unit>(var3) {
                  final SmartSet<H> $conflictedHandles;

                  {
                     this.$conflictedHandles = var1;
                  }

                  public final void invoke(H var1) {
                     SmartSet var2 = this.$conflictedHandles;
                     Intrinsics.checkNotNullExpressionValue(var1, "it");
                     var2.add(var1);
                  }
               }));
               Intrinsics.checkNotNullExpressionValue(var6, "val conflictedHandles = …nflictedHandles.add(it) }");
               if (var6.size() == 1 && var3.isEmpty()) {
                  Object var10 = CollectionsKt.single((Iterable)var6);
                  Intrinsics.checkNotNullExpressionValue(var10, "overridableGroup.single()");
                  var8.add(var10);
               } else {
                  Object var11 = OverridingUtil.selectMostSpecificMember(var6, var1);
                  Intrinsics.checkNotNullExpressionValue(var11, "selectMostSpecificMember…roup, descriptorByHandle)");
                  CallableDescriptor var12 = (CallableDescriptor)var1.invoke(var11);
                  Iterator var7 = ((Iterable)var6).iterator();

                  while(var7.hasNext()) {
                     Object var13 = var7.next();
                     Intrinsics.checkNotNullExpressionValue(var13, "it");
                     if (!OverridingUtil.isMoreSpecific(var12, (CallableDescriptor)var1.invoke(var13))) {
                        ((Collection)var3).add(var13);
                     }
                  }

                  Collection var9 = (Collection)var3;
                  if (var9.isEmpty() ^ true) {
                     var8.addAll(var9);
                  }

                  var8.add(var11);
               }
            }
         }
      }
   }
}
