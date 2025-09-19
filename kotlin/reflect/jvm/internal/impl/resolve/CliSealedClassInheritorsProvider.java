package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;

public final class CliSealedClassInheritorsProvider extends SealedClassInheritorsProvider {
   public static final CliSealedClassInheritorsProvider INSTANCE = new CliSealedClassInheritorsProvider();

   private CliSealedClassInheritorsProvider() {
   }

   private static final void computeSealedSubclasses$collectSubclasses(ClassDescriptor var0, LinkedHashSet<ClassDescriptor> var1, MemberScope var2, boolean var3) {
      Iterator var6 = ResolutionScope.DefaultImpls.getContributedDescriptors$default((ResolutionScope)var2, DescriptorKindFilter.CLASSIFIERS, (Function1)null, 2, (Object)null).iterator();

      while(var6.hasNext()) {
         DeclarationDescriptor var4 = (DeclarationDescriptor)var6.next();
         if (var4 instanceof ClassDescriptor) {
            ClassDescriptor var5 = (ClassDescriptor)var4;
            ClassDescriptor var7 = var5;
            if (var5.isExpect()) {
               Name var8 = var5.getName();
               Intrinsics.checkNotNullExpressionValue(var8, "descriptor.name");
               ClassifierDescriptor var9 = var2.getContributedClassifier(var8, (LookupLocation)NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
               if (var9 instanceof ClassDescriptor) {
                  var7 = (ClassDescriptor)var9;
               } else if (var9 instanceof TypeAliasDescriptor) {
                  var7 = ((TypeAliasDescriptor)var9).getClassDescriptor();
               } else {
                  var7 = null;
               }
            }

            if (var7 != null) {
               if (DescriptorUtils.isDirectSubclass(var7, var0)) {
                  var1.add(var7);
               }

               if (var3) {
                  MemberScope var10 = var7.getUnsubstitutedInnerClassesScope();
                  Intrinsics.checkNotNullExpressionValue(var10, "refinedDescriptor.unsubstitutedInnerClassesScope");
                  computeSealedSubclasses$collectSubclasses(var0, var1, var10, var3);
               }
            }
         }
      }

   }

   public Collection<ClassDescriptor> computeSealedSubclasses(ClassDescriptor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "sealedClass");
      if (var1.getModality() != Modality.SEALED) {
         return (Collection)CollectionsKt.emptyList();
      } else {
         LinkedHashSet var4 = new LinkedHashSet();
         DeclarationDescriptor var3;
         if (!var2) {
            var3 = var1.getContainingDeclaration();
         } else {
            Iterator var5 = DescriptorUtilsKt.getParents((DeclarationDescriptor)var1).iterator();

            Object var6;
            do {
               if (!var5.hasNext()) {
                  var6 = null;
                  break;
               }

               var6 = var5.next();
            } while(!((DeclarationDescriptor)var6 instanceof PackageFragmentDescriptor));

            var3 = (DeclarationDescriptor)var6;
         }

         if (var3 instanceof PackageFragmentDescriptor) {
            computeSealedSubclasses$collectSubclasses(var1, var4, ((PackageFragmentDescriptor)var3).getMemberScope(), var2);
         }

         MemberScope var7 = var1.getUnsubstitutedInnerClassesScope();
         Intrinsics.checkNotNullExpressionValue(var7, "sealedClass.unsubstitutedInnerClassesScope");
         computeSealedSubclasses$collectSubclasses(var1, var4, var7, true);
         return (Collection)CollectionsKt.sortedWith((Iterable)var4, (Comparator)(new Comparator() {
            public final int compare(T var1, T var2) {
               return ComparisonsKt.compareValues((Comparable)DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)((ClassDescriptor)var1)).asString(), (Comparable)DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)((ClassDescriptor)var2)).asString());
            }
         }));
      }
   }
}
