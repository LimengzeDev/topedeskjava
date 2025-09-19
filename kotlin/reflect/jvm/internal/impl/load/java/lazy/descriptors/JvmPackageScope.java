package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;

public final class JvmPackageScope implements MemberScope {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")))};
   private final LazyJavaResolverContext c;
   private final LazyJavaPackageScope javaScope;
   private final NotNullLazyValue kotlinScopes$delegate;
   private final LazyJavaPackageFragment packageFragment;

   public JvmPackageScope(LazyJavaResolverContext var1, JavaPackage var2, LazyJavaPackageFragment var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "jPackage");
      Intrinsics.checkNotNullParameter(var3, "packageFragment");
      super();
      this.c = var1;
      this.packageFragment = var3;
      this.javaScope = new LazyJavaPackageScope(var1, var2, var3);
      this.kotlinScopes$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<MemberScope[]>(this) {
         final JvmPackageScope this$0;

         {
            this.this$0 = var1;
         }

         public final MemberScope[] invoke() {
            Iterable var3 = (Iterable)this.this$0.packageFragment.getBinaryClasses$descriptors_jvm().values();
            JvmPackageScope var2 = this.this$0;
            Collection var1 = (Collection)(new ArrayList());
            Iterator var6 = var3.iterator();

            while(var6.hasNext()) {
               KotlinJvmBinaryClass var4 = (KotlinJvmBinaryClass)var6.next();
               MemberScope var7 = var2.c.getComponents().getDeserializedDescriptorResolver().createKotlinPackagePartScope((PackageFragmentDescriptor)var2.packageFragment, var4);
               if (var7 != null) {
                  var1.add(var7);
               }
            }

            Object[] var5 = ((Collection)ScopeUtilsKt.listOfNonEmptyScopes((Iterable)((List)var1))).toArray(new MemberScope[0]);
            Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return (MemberScope[])var5;
         }
      }));
   }

   private final MemberScope[] getKotlinScopes() {
      return (MemberScope[])StorageKt.getValue((NotNullLazyValue)this.kotlinScopes$delegate, this, $$delegatedProperties[0]);
   }

   public Set<Name> getClassifierNames() {
      Set var1 = MemberScopeKt.flatMapClassifierNamesOrNull(ArraysKt.asIterable(this.getKotlinScopes()));
      if (var1 != null) {
         var1.addAll((Collection)this.javaScope.getClassifierNames());
      } else {
         var1 = null;
      }

      return var1;
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      ClassDescriptor var5 = this.javaScope.getContributedClassifier(var1, var2);
      if (var5 != null) {
         return (ClassifierDescriptor)var5;
      } else {
         MemberScope[] var8 = this.getKotlinScopes();
         ClassifierDescriptor var9 = null;
         int var3 = 0;
         int var4 = var8.length;

         ClassifierDescriptor var6;
         while(true) {
            var6 = var9;
            if (var3 >= var4) {
               break;
            }

            var6 = var8[var3].getContributedClassifier(var1, var2);
            ClassifierDescriptor var7 = var9;
            if (var6 != null) {
               if (!(var6 instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters)var6).isExpect()) {
                  break;
               }

               var7 = var9;
               if (var9 == null) {
                  var7 = var6;
               }
            }

            ++var3;
            var9 = var7;
         }

         return var6;
      }
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      LazyJavaPackageScope var5 = this.javaScope;
      MemberScope[] var6 = this.getKotlinScopes();
      Collection var7 = ((MemberScope)var5).getContributedDescriptors(var1, var2);
      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var7 = ScopeUtilsKt.concat(var7, var6[var3].getContributedDescriptors(var1, var2));
      }

      Collection var8 = var7;
      if (var7 == null) {
         var8 = (Collection)SetsKt.emptySet();
      }

      return var8;
   }

   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      LazyJavaPackageScope var5 = this.javaScope;
      MemberScope[] var6 = this.getKotlinScopes();
      Collection var7 = ((MemberScope)var5).getContributedFunctions(var1, var2);
      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var7 = ScopeUtilsKt.concat(var7, var6[var3].getContributedFunctions(var1, var2));
      }

      Collection var8 = var7;
      if (var7 == null) {
         var8 = (Collection)SetsKt.emptySet();
      }

      return var8;
   }

   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      LazyJavaPackageScope var5 = this.javaScope;
      MemberScope[] var6 = this.getKotlinScopes();
      Collection var7 = ((MemberScope)var5).getContributedVariables(var1, var2);
      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var7 = ScopeUtilsKt.concat(var7, var6[var3].getContributedVariables(var1, var2));
      }

      Collection var8 = var7;
      if (var7 == null) {
         var8 = (Collection)SetsKt.emptySet();
      }

      return var8;
   }

   public Set<Name> getFunctionNames() {
      MemberScope[] var4 = this.getKotlinScopes();
      Collection var3 = (Collection)((Set)(new LinkedHashSet()));
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         CollectionsKt.addAll(var3, (Iterable)var4[var1].getFunctionNames());
      }

      Set var5 = (Set)var3;
      var5.addAll((Collection)this.javaScope.getFunctionNames());
      return var5;
   }

   public final LazyJavaPackageScope getJavaScope$descriptors_jvm() {
      return this.javaScope;
   }

   public Set<Name> getVariableNames() {
      MemberScope[] var3 = this.getKotlinScopes();
      Collection var4 = (Collection)((Set)(new LinkedHashSet()));
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         CollectionsKt.addAll(var4, (Iterable)var3[var1].getVariableNames());
      }

      Set var5 = (Set)var4;
      var5.addAll((Collection)this.javaScope.getVariableNames());
      return var5;
   }

   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      UtilsKt.record(this.c.getComponents().getLookupTracker(), var2, (PackageFragmentDescriptor)this.packageFragment, var1);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("scope for ");
      var1.append(this.packageFragment);
      return var1.toString();
   }
}
