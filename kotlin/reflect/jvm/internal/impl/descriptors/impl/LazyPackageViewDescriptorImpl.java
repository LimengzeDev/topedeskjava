package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public class LazyPackageViewDescriptorImpl extends DeclarationDescriptorImpl implements PackageViewDescriptor {
   static final KProperty<Object>[] $$delegatedProperties;
   private final NotNullLazyValue empty$delegate;
   private final FqName fqName;
   private final NotNullLazyValue fragments$delegate;
   private final MemberScope memberScope;
   private final ModuleDescriptorImpl module;

   static {
      Class var0 = LazyPackageViewDescriptorImpl.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "fragments", "getFragments()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "empty", "getEmpty()Z")))};
   }

   public LazyPackageViewDescriptorImpl(ModuleDescriptorImpl var1, FqName var2, StorageManager var3) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "fqName");
      Intrinsics.checkNotNullParameter(var3, "storageManager");
      super(Annotations.Companion.getEMPTY(), var2.shortNameOrSpecial());
      this.module = var1;
      this.fqName = var2;
      this.fragments$delegate = var3.createLazyValue((Function0)(new Function0<List<? extends PackageFragmentDescriptor>>(this) {
         final LazyPackageViewDescriptorImpl this$0;

         {
            this.this$0 = var1;
         }

         public final List<PackageFragmentDescriptor> invoke() {
            return PackageFragmentProviderKt.packageFragments(this.this$0.getModule().getPackageFragmentProvider(), this.this$0.getFqName());
         }
      }));
      this.empty$delegate = var3.createLazyValue((Function0)(new Function0<Boolean>(this) {
         final LazyPackageViewDescriptorImpl this$0;

         {
            this.this$0 = var1;
         }

         public final Boolean invoke() {
            return PackageFragmentProviderKt.isEmpty(this.this$0.getModule().getPackageFragmentProvider(), this.this$0.getFqName());
         }
      }));
      this.memberScope = (MemberScope)(new LazyScopeAdapter(var3, (Function0)(new Function0<MemberScope>(this) {
         final LazyPackageViewDescriptorImpl this$0;

         {
            this.this$0 = var1;
         }

         public final MemberScope invoke() {
            MemberScope var1;
            if (this.this$0.isEmpty()) {
               var1 = (MemberScope)MemberScope.Empty.INSTANCE;
            } else {
               Iterable var2 = (Iterable)this.this$0.getFragments();
               Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
               Iterator var6 = var2.iterator();

               while(var6.hasNext()) {
                  var4.add(((PackageFragmentDescriptor)var6.next()).getMemberScope());
               }

               List var5 = CollectionsKt.plus((Collection)((List)var4), new SubpackagesScope((ModuleDescriptor)this.this$0.getModule(), this.this$0.getFqName()));
               ChainedMemberScope.Companion var7 = ChainedMemberScope.Companion;
               StringBuilder var3 = new StringBuilder();
               var3.append("package view scope for ");
               var3.append(this.this$0.getFqName());
               var3.append(" in ");
               var3.append(this.this$0.getModule().getName());
               var1 = var7.create(var3.toString(), (Iterable)var5);
            }

            return var1;
         }
      })));
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      return var1.visitPackageViewDescriptor((PackageViewDescriptor)this, var2);
   }

   public boolean equals(Object var1) {
      PackageViewDescriptor var4;
      if (var1 instanceof PackageViewDescriptor) {
         var4 = (PackageViewDescriptor)var1;
      } else {
         var4 = null;
      }

      boolean var3 = false;
      if (var4 == null) {
         return false;
      } else {
         boolean var2 = var3;
         if (Intrinsics.areEqual(this.getFqName(), var4.getFqName())) {
            var2 = var3;
            if (Intrinsics.areEqual(this.getModule(), var4.getModule())) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public PackageViewDescriptor getContainingDeclaration() {
      PackageViewDescriptor var1;
      if (this.getFqName().isRoot()) {
         var1 = null;
      } else {
         ModuleDescriptorImpl var3 = this.getModule();
         FqName var2 = this.getFqName().parent();
         Intrinsics.checkNotNullExpressionValue(var2, "fqName.parent()");
         var1 = var3.getPackage(var2);
      }

      return var1;
   }

   protected final boolean getEmpty() {
      return (Boolean)StorageKt.getValue((NotNullLazyValue)this.empty$delegate, this, $$delegatedProperties[1]);
   }

   public FqName getFqName() {
      return this.fqName;
   }

   public List<PackageFragmentDescriptor> getFragments() {
      return (List)StorageKt.getValue((NotNullLazyValue)this.fragments$delegate, this, $$delegatedProperties[0]);
   }

   public MemberScope getMemberScope() {
      return this.memberScope;
   }

   public ModuleDescriptorImpl getModule() {
      return this.module;
   }

   public int hashCode() {
      return this.getModule().hashCode() * 31 + this.getFqName().hashCode();
   }

   public boolean isEmpty() {
      return this.getEmpty();
   }
}
