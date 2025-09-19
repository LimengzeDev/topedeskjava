package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class StaticScopeForKotlinEnum extends MemberScopeImpl {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(StaticScopeForKotlinEnum.class), "functions", "getFunctions()Ljava/util/List;")))};
   private final ClassDescriptor containingClass;
   private final NotNullLazyValue functions$delegate;

   public StaticScopeForKotlinEnum(StorageManager var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingClass");
      super();
      this.containingClass = var2;
      var2.getKind();
      ClassKind var3 = ClassKind.ENUM_CLASS;
      this.functions$delegate = var1.createLazyValue((Function0)(new Function0<List<? extends SimpleFunctionDescriptor>>(this) {
         final StaticScopeForKotlinEnum this$0;

         {
            this.this$0 = var1;
         }

         public final List<SimpleFunctionDescriptor> invoke() {
            return CollectionsKt.listOf(new SimpleFunctionDescriptor[]{DescriptorFactory.createEnumValueOfMethod(this.this$0.containingClass), DescriptorFactory.createEnumValuesMethod(this.this$0.containingClass)});
         }
      }));
   }

   private final List<SimpleFunctionDescriptor> getFunctions() {
      return (List)StorageKt.getValue((NotNullLazyValue)this.functions$delegate, this, $$delegatedProperties[0]);
   }

   public Void getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return null;
   }

   public List<SimpleFunctionDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return this.getFunctions();
   }

   public SmartList<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      Iterable var3 = (Iterable)this.getFunctions();
      Collection var5 = (Collection)(new SmartList());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         Object var6 = var4.next();
         if (Intrinsics.areEqual(((SimpleFunctionDescriptor)var6).getName(), var1)) {
            var5.add(var6);
         }
      }

      return (SmartList)var5;
   }
}
