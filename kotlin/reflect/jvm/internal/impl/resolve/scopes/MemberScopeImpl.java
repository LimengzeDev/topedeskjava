package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;

public abstract class MemberScopeImpl implements MemberScope {
   public Set<Name> getClassifierNames() {
      return null;
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return null;
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return (Collection)CollectionsKt.emptyList();
   }

   public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return (Collection)CollectionsKt.emptyList();
   }

   public Collection<? extends PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return (Collection)CollectionsKt.emptyList();
   }

   public Set<Name> getFunctionNames() {
      Iterable var2 = (Iterable)this.getContributedDescriptors(DescriptorKindFilter.FUNCTIONS, FunctionsKt.alwaysTrue());
      Collection var1 = (Collection)((Set)(new LinkedHashSet()));
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var3 = var4.next();
         if (var3 instanceof SimpleFunctionDescriptor) {
            Name var5 = ((SimpleFunctionDescriptor)var3).getName();
            Intrinsics.checkNotNullExpressionValue(var5, "it.name");
            var1.add(var5);
         }
      }

      return (Set)var1;
   }

   public Set<Name> getVariableNames() {
      Iterable var2 = (Iterable)this.getContributedDescriptors(DescriptorKindFilter.VARIABLES, FunctionsKt.alwaysTrue());
      Collection var1 = (Collection)((Set)(new LinkedHashSet()));
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var3 = var4.next();
         if (var3 instanceof SimpleFunctionDescriptor) {
            Name var5 = ((SimpleFunctionDescriptor)var3).getName();
            Intrinsics.checkNotNullExpressionValue(var5, "it.name");
            var1.add(var5);
         }
      }

      return (Set)var1;
   }

   public void recordLookup(Name var1, LookupLocation var2) {
      MemberScope.DefaultImpls.recordLookup(this, var1, var2);
   }
}
