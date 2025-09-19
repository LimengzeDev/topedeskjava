package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class InnerClassesScopeWrapper extends MemberScopeImpl {
   private final MemberScope workerScope;

   public InnerClassesScopeWrapper(MemberScope var1) {
      Intrinsics.checkNotNullParameter(var1, "workerScope");
      super();
      this.workerScope = var1;
   }

   public Set<Name> getClassifierNames() {
      return this.workerScope.getClassifierNames();
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      ClassifierDescriptor var3 = this.workerScope.getContributedClassifier(var1, var2);
      ClassifierDescriptorWithTypeParameters var4 = null;
      var2 = null;
      if (var3 != null) {
         ClassDescriptor var5;
         if (var3 instanceof ClassDescriptor) {
            var5 = (ClassDescriptor)var3;
         } else {
            var5 = null;
         }

         if (var5 != null) {
            var4 = (ClassifierDescriptorWithTypeParameters)var5;
         } else {
            TypeAliasDescriptor var6 = var2;
            if (var3 instanceof TypeAliasDescriptor) {
               var6 = (TypeAliasDescriptor)var3;
            }

            var4 = (ClassifierDescriptorWithTypeParameters)var6;
         }
      }

      return (ClassifierDescriptor)var4;
   }

   public List<ClassifierDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      var1 = var1.restrictedToKindsOrNull(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK());
      if (var1 == null) {
         return CollectionsKt.emptyList();
      } else {
         Iterable var5 = (Iterable)this.workerScope.getContributedDescriptors(var1, var2);
         Collection var4 = (Collection)(new ArrayList());
         Iterator var3 = var5.iterator();

         while(var3.hasNext()) {
            Object var6 = var3.next();
            if (var6 instanceof ClassifierDescriptorWithTypeParameters) {
               var4.add(var6);
            }
         }

         return (List)var4;
      }
   }

   public Set<Name> getFunctionNames() {
      return this.workerScope.getFunctionNames();
   }

   public Set<Name> getVariableNames() {
      return this.workerScope.getVariableNames();
   }

   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.workerScope.recordLookup(var1, var2);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Classes from ");
      var1.append(this.workerScope);
      return var1.toString();
   }
}
