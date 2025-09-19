package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleExceptionKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class ModuleDescriptorImpl extends DeclarationDescriptorImpl implements ModuleDescriptor {
   private final KotlinBuiltIns builtIns;
   private final Map<ModuleCapability<?>, Object> capabilities;
   private ModuleDependencies dependencies;
   private boolean isValid;
   private PackageFragmentProvider packageFragmentProviderForModuleContent;
   private final Lazy packageFragmentProviderForWholeModuleWithDependencies$delegate;
   private final PackageViewDescriptorFactory packageViewDescriptorFactory;
   private final MemoizedFunctionToNotNull<FqName, PackageViewDescriptor> packages;
   private final TargetPlatform platform;
   private final Name stableName;
   private final StorageManager storageManager;

   public ModuleDescriptorImpl(Name var1, StorageManager var2, KotlinBuiltIns var3, TargetPlatform var4) {
      Intrinsics.checkNotNullParameter(var1, "moduleName");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "builtIns");
      this(var1, var2, var3, var4, (Map)null, (Name)null, 48, (DefaultConstructorMarker)null);
   }

   public ModuleDescriptorImpl(Name var1, StorageManager var2, KotlinBuiltIns var3, TargetPlatform var4, Map<ModuleCapability<?>, ? extends Object> var5, Name var6) {
      Intrinsics.checkNotNullParameter(var1, "moduleName");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "builtIns");
      Intrinsics.checkNotNullParameter(var5, "capabilities");
      super(Annotations.Companion.getEMPTY(), var1);
      this.storageManager = var2;
      this.builtIns = var3;
      this.platform = var4;
      this.stableName = var6;
      if (var1.isSpecial()) {
         this.capabilities = var5;
         PackageViewDescriptorFactory var9 = (PackageViewDescriptorFactory)this.getCapability(PackageViewDescriptorFactory.Companion.getCAPABILITY());
         PackageViewDescriptorFactory var7 = var9;
         if (var9 == null) {
            var7 = (PackageViewDescriptorFactory)PackageViewDescriptorFactory.Default.INSTANCE;
         }

         this.packageViewDescriptorFactory = var7;
         this.isValid = true;
         this.packages = var2.createMemoizedFunction((Function1)(new Function1<FqName, PackageViewDescriptor>(this) {
            final ModuleDescriptorImpl this$0;

            {
               this.this$0 = var1;
            }

            public final PackageViewDescriptor invoke(FqName var1) {
               Intrinsics.checkNotNullParameter(var1, "fqName");
               PackageViewDescriptorFactory var3 = this.this$0.packageViewDescriptorFactory;
               ModuleDescriptorImpl var2 = this.this$0;
               return var3.compute(var2, var1, var2.storageManager);
            }
         }));
         this.packageFragmentProviderForWholeModuleWithDependencies$delegate = LazyKt.lazy((Function0)(new Function0<CompositePackageFragmentProvider>(this) {
            final ModuleDescriptorImpl this$0;

            {
               this.this$0 = var1;
            }

            public final CompositePackageFragmentProvider invoke() {
               ModuleDependencies var2 = this.this$0.dependencies;
               ModuleDescriptorImpl var1 = this.this$0;
               StringBuilder var9;
               if (var2 == null) {
                  var9 = new StringBuilder();
                  var9.append("Dependencies of module ");
                  var9.append(var1.getId());
                  var9.append(" were not set before querying module content");
                  throw new AssertionError(var9.toString());
               } else {
                  List var4 = var2.getAllDependencies();
                  this.this$0.assertValid();
                  var4.contains(this.this$0);
                  Iterable var7 = (Iterable)var4;
                  Iterator var5 = var7.iterator();

                  while(var5.hasNext()) {
                     ((ModuleDescriptorImpl)var5.next()).isInitialized();
                  }

                  Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
                  Iterator var8 = var7.iterator();

                  while(var8.hasNext()) {
                     PackageFragmentProvider var3 = ((ModuleDescriptorImpl)var8.next()).packageFragmentProviderForModuleContent;
                     Intrinsics.checkNotNull(var3);
                     var6.add(var3);
                  }

                  var4 = (List)var6;
                  var9 = new StringBuilder();
                  var9.append("CompositeProvider@ModuleDescriptor for ");
                  var9.append(this.this$0.getName());
                  return new CompositePackageFragmentProvider(var4, var9.toString());
               }
            }
         }));
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("Module name must be special: ");
         var8.append(var1);
         throw new IllegalArgumentException(var8.toString());
      }
   }

   // $FF: synthetic method
   public ModuleDescriptorImpl(Name var1, StorageManager var2, KotlinBuiltIns var3, TargetPlatform var4, Map var5, Name var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 8) != 0) {
         var4 = null;
      }

      if ((var7 & 16) != 0) {
         var5 = MapsKt.emptyMap();
      }

      if ((var7 & 32) != 0) {
         var6 = null;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   private final String getId() {
      String var1 = this.getName().toString();
      Intrinsics.checkNotNullExpressionValue(var1, "name.toString()");
      return var1;
   }

   private final CompositePackageFragmentProvider getPackageFragmentProviderForWholeModuleWithDependencies() {
      return (CompositePackageFragmentProvider)this.packageFragmentProviderForWholeModuleWithDependencies$delegate.getValue();
   }

   private final boolean isInitialized() {
      boolean var1;
      if (this.packageFragmentProviderForModuleContent != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return ModuleDescriptor.DefaultImpls.accept(this, var1, var2);
   }

   public void assertValid() {
      if (!this.isValid()) {
         InvalidModuleExceptionKt.moduleInvalidated((ModuleDescriptor)this);
      }

   }

   public KotlinBuiltIns getBuiltIns() {
      return this.builtIns;
   }

   public <T> T getCapability(ModuleCapability<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "capability");
      Object var2 = this.capabilities.get(var1);
      Object var3 = var2;
      if (var2 == null) {
         var3 = null;
      }

      return var3;
   }

   public DeclarationDescriptor getContainingDeclaration() {
      return ModuleDescriptor.DefaultImpls.getContainingDeclaration(this);
   }

   public List<ModuleDescriptor> getExpectedByModules() {
      ModuleDependencies var1 = this.dependencies;
      if (var1 != null) {
         return var1.getDirectExpectedByDependencies();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Dependencies of module ");
         var2.append(this.getId());
         var2.append(" were not set");
         throw new AssertionError(var2.toString());
      }
   }

   public PackageViewDescriptor getPackage(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      this.assertValid();
      return (PackageViewDescriptor)this.packages.invoke(var1);
   }

   public final PackageFragmentProvider getPackageFragmentProvider() {
      this.assertValid();
      return (PackageFragmentProvider)this.getPackageFragmentProviderForWholeModuleWithDependencies();
   }

   public Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      this.assertValid();
      return this.getPackageFragmentProvider().getSubPackagesOf(var1, var2);
   }

   public final void initialize(PackageFragmentProvider var1) {
      Intrinsics.checkNotNullParameter(var1, "providerForModuleContent");
      this.isInitialized();
      this.packageFragmentProviderForModuleContent = var1;
   }

   public boolean isValid() {
      return this.isValid;
   }

   public final void setDependencies(List<ModuleDescriptorImpl> var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptors");
      this.setDependencies(var1, SetsKt.emptySet());
   }

   public final void setDependencies(List<ModuleDescriptorImpl> var1, Set<ModuleDescriptorImpl> var2) {
      Intrinsics.checkNotNullParameter(var1, "descriptors");
      Intrinsics.checkNotNullParameter(var2, "friends");
      this.setDependencies((ModuleDependencies)(new ModuleDependenciesImpl(var1, var2, CollectionsKt.emptyList(), SetsKt.emptySet())));
   }

   public final void setDependencies(ModuleDependencies var1) {
      Intrinsics.checkNotNullParameter(var1, "dependencies");
      this.dependencies = var1;
   }

   public final void setDependencies(ModuleDescriptorImpl... var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptors");
      this.setDependencies(ArraysKt.toList(var1));
   }

   public boolean shouldSeeInternalsOf(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "targetModule");
      if (Intrinsics.areEqual(this, var1)) {
         return true;
      } else {
         ModuleDependencies var2 = this.dependencies;
         Intrinsics.checkNotNull(var2);
         if (CollectionsKt.contains((Iterable)var2.getModulesWhoseInternalsAreVisible(), var1)) {
            return true;
         } else if (this.getExpectedByModules().contains(var1)) {
            return true;
         } else {
            return var1.getExpectedByModules().contains(this);
         }
      }
   }
}
