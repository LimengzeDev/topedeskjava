package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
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
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;

public final class ThrowingScope extends ErrorScope {
   public ThrowingScope(ErrorScopeKind var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "formatParams");
      super(var1, (String[])Arrays.copyOf(var2, var2.length));
   }

   public Set<Name> getClassifierNames() {
      throw new IllegalStateException();
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getDebugMessage());
      var3.append(", required name: ");
      var3.append(var1);
      throw new IllegalStateException(var3.toString());
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      throw new IllegalStateException(this.getDebugMessage());
   }

   public Set<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getDebugMessage());
      var3.append(", required name: ");
      var3.append(var1);
      throw new IllegalStateException(var3.toString());
   }

   public Set<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getDebugMessage());
      var3.append(", required name: ");
      var3.append(var1);
      throw new IllegalStateException(var3.toString());
   }

   public Set<Name> getFunctionNames() {
      throw new IllegalStateException();
   }

   public Set<Name> getVariableNames() {
      throw new IllegalStateException();
   }

   public Void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      throw new IllegalStateException();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ThrowingScope{");
      var1.append(this.getDebugMessage());
      var1.append('}');
      return var1.toString();
   }
}
