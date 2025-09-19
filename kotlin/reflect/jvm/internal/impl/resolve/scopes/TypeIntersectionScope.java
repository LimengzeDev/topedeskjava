package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class TypeIntersectionScope extends AbstractScopeAdapter {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final String debugName;
   private final MemberScope workerScope;

   private TypeIntersectionScope(String var1, MemberScope var2) {
      this.debugName = var1;
      this.workerScope = var2;
   }

   // $FF: synthetic method
   public TypeIntersectionScope(String var1, MemberScope var2, DefaultConstructorMarker var3) {
      this(var1, var2);
   }

   @JvmStatic
   public static final MemberScope create(String var0, Collection<? extends KotlinType> var1) {
      return Companion.create(var0, var1);
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      Iterable var3 = (Iterable)super.getContributedDescriptors(var1, var2);
      ArrayList var5 = new ArrayList();
      ArrayList var7 = new ArrayList();
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         Object var10 = var4.next();
         if ((DeclarationDescriptor)var10 instanceof CallableDescriptor) {
            var5.add(var10);
         } else {
            var7.add(var10);
         }
      }

      Pair var8 = new Pair(var5, var7);
      List var6 = (List)var8.component1();
      List var9 = (List)var8.component2();
      Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
      return (Collection)CollectionsKt.plus(OverridingUtilsKt.selectMostSpecificInEachOverridableGroup((Collection)var6, (Function1)null.INSTANCE), (Iterable)var9);
   }

   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(super.getContributedFunctions(var1, var2), (Function1)null.INSTANCE);
   }

   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(super.getContributedVariables(var1, var2), (Function1)null.INSTANCE);
   }

   protected MemberScope getWorkerScope() {
      return this.workerScope;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final MemberScope create(String var1, Collection<? extends KotlinType> var2) {
         Intrinsics.checkNotNullParameter(var1, "message");
         Intrinsics.checkNotNullParameter(var2, "types");
         Iterable var3 = (Iterable)var2;
         var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var5 = var3.iterator();

         while(var5.hasNext()) {
            var2.add(((KotlinType)var5.next()).getMemberScope());
         }

         SmartList var6 = ScopeUtilsKt.listOfNonEmptyScopes((Iterable)((List)var2));
         MemberScope var4 = ChainedMemberScope.Companion.createOrSingle$descriptors(var1, (List)var6);
         return var6.size() <= 1 ? var4 : (MemberScope)(new TypeIntersectionScope(var1, var4, (DefaultConstructorMarker)null));
      }
   }
}
