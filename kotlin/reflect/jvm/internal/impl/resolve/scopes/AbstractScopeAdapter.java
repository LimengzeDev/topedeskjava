package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class AbstractScopeAdapter implements MemberScope {
   public final MemberScope getActualScope() {
      MemberScope var1;
      if (this.getWorkerScope() instanceof AbstractScopeAdapter) {
         var1 = this.getWorkerScope();
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
         var1 = ((AbstractScopeAdapter)var1).getActualScope();
      } else {
         var1 = this.getWorkerScope();
      }

      return var1;
   }

   public Set<Name> getClassifierNames() {
      return this.getWorkerScope().getClassifierNames();
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.getWorkerScope().getContributedClassifier(var1, var2);
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return this.getWorkerScope().getContributedDescriptors(var1, var2);
   }

   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.getWorkerScope().getContributedFunctions(var1, var2);
   }

   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.getWorkerScope().getContributedVariables(var1, var2);
   }

   public Set<Name> getFunctionNames() {
      return this.getWorkerScope().getFunctionNames();
   }

   public Set<Name> getVariableNames() {
      return this.getWorkerScope().getVariableNames();
   }

   protected abstract MemberScope getWorkerScope();

   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.getWorkerScope().recordLookup(var1, var2);
   }
}
