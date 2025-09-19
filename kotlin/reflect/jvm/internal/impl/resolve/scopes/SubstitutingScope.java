package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Substitutable;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

public final class SubstitutingScope implements MemberScope {
   private final Lazy _allDescriptors$delegate;
   private Map<DeclarationDescriptor, DeclarationDescriptor> substitutedDescriptors;
   private final TypeSubstitutor substitutor;
   private final MemberScope workerScope;

   public SubstitutingScope(MemberScope var1, TypeSubstitutor var2) {
      Intrinsics.checkNotNullParameter(var1, "workerScope");
      Intrinsics.checkNotNullParameter(var2, "givenSubstitutor");
      super();
      this.workerScope = var1;
      TypeSubstitution var3 = var2.getSubstitution();
      Intrinsics.checkNotNullExpressionValue(var3, "givenSubstitutor.substitution");
      this.substitutor = CapturedTypeConstructorKt.wrapWithCapturingSubstitution$default(var3, false, 1, (Object)null).buildSubstitutor();
      this._allDescriptors$delegate = LazyKt.lazy((Function0)(new Function0<Collection<? extends DeclarationDescriptor>>(this) {
         final SubstitutingScope this$0;

         {
            this.this$0 = var1;
         }

         public final Collection<DeclarationDescriptor> invoke() {
            SubstitutingScope var1 = this.this$0;
            return var1.substitute(ResolutionScope.DefaultImpls.getContributedDescriptors$default((ResolutionScope)var1.workerScope, (DescriptorKindFilter)null, (Function1)null, 3, (Object)null));
         }
      }));
   }

   private final Collection<DeclarationDescriptor> get_allDescriptors() {
      return (Collection)this._allDescriptors$delegate.getValue();
   }

   private final <D extends DeclarationDescriptor> Collection<D> substitute(Collection<? extends D> var1) {
      if (this.substitutor.isEmpty()) {
         return var1;
      } else if (var1.isEmpty()) {
         return var1;
      } else {
         LinkedHashSet var2 = CollectionsKt.newLinkedHashSetWithExpectedSize(var1.size());
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            var2.add(this.substitute((DeclarationDescriptor)var3.next()));
         }

         return (Collection)var2;
      }
   }

   private final <D extends DeclarationDescriptor> D substitute(D var1) {
      if (this.substitutor.isEmpty()) {
         return var1;
      } else {
         if (this.substitutedDescriptors == null) {
            this.substitutedDescriptors = (Map)(new HashMap());
         }

         Map var4 = this.substitutedDescriptors;
         Intrinsics.checkNotNull(var4);
         Object var3 = var4.get(var1);
         Object var2 = var3;
         if (var3 == null) {
            StringBuilder var6;
            if (!(var1 instanceof Substitutable)) {
               var6 = new StringBuilder();
               var6.append("Unknown descriptor in scope: ");
               var6.append(var1);
               throw new IllegalStateException(var6.toString().toString());
            }

            DeclarationDescriptorNonRoot var5 = ((Substitutable)var1).substitute(this.substitutor);
            if (var5 == null) {
               var6 = new StringBuilder();
               var6.append("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but ");
               var6.append(var1);
               var6.append(" substitution fails");
               throw new AssertionError(var6.toString());
            }

            var2 = (DeclarationDescriptor)var5;
            var4.put(var1, var2);
         }

         var1 = (DeclarationDescriptor)var2;
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
         return var1;
      }
   }

   public Set<Name> getClassifierNames() {
      return this.workerScope.getClassifierNames();
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      ClassifierDescriptor var3 = this.workerScope.getContributedClassifier(var1, var2);
      if (var3 != null) {
         var3 = (ClassifierDescriptor)this.substitute((DeclarationDescriptor)var3);
      } else {
         var3 = null;
      }

      return var3;
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return this.get_allDescriptors();
   }

   public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.substitute(this.workerScope.getContributedFunctions(var1, var2));
   }

   public Collection<? extends PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.substitute(this.workerScope.getContributedVariables(var1, var2));
   }

   public Set<Name> getFunctionNames() {
      return this.workerScope.getFunctionNames();
   }

   public Set<Name> getVariableNames() {
      return this.workerScope.getVariableNames();
   }

   public void recordLookup(Name var1, LookupLocation var2) {
      MemberScope.DefaultImpls.recordLookup(this, var1, var2);
   }
}
