package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;")))};
   private final NotNullLazyValue allDescriptors$delegate;
   private final ClassDescriptor containingClass;

   public GivenFunctionsMemberScope(StorageManager var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingClass");
      super();
      this.containingClass = var2;
      this.allDescriptors$delegate = var1.createLazyValue((Function0)(new Function0<List<? extends DeclarationDescriptor>>(this) {
         final GivenFunctionsMemberScope this$0;

         {
            this.this$0 = var1;
         }

         public final List<DeclarationDescriptor> invoke() {
            List var1 = this.this$0.computeDeclaredFunctions();
            return CollectionsKt.plus((Collection)var1, (Iterable)this.this$0.createFakeOverrides(var1));
         }
      }));
   }

   private final List<DeclarationDescriptor> createFakeOverrides(List<? extends FunctionDescriptor> var1) {
      ArrayList var5 = new ArrayList(3);
      Collection var3 = this.containingClass.getTypeConstructor().getSupertypes();
      Intrinsics.checkNotNullExpressionValue(var3, "containingClass.typeConstructor.supertypes");
      Iterable var4 = (Iterable)var3;
      var3 = (Collection)(new ArrayList());
      Iterator var13 = var4.iterator();

      while(var13.hasNext()) {
         CollectionsKt.addAll(var3, (Iterable)ResolutionScope.DefaultImpls.getContributedDescriptors$default((ResolutionScope)((KotlinType)var13.next()).getMemberScope(), (DescriptorKindFilter)null, (Function1)null, 3, (Object)null));
      }

      var4 = (Iterable)((List)var3);
      var3 = (Collection)(new ArrayList());
      var13 = var4.iterator();

      while(var13.hasNext()) {
         Object var6 = var13.next();
         if (var6 instanceof CallableMemberDescriptor) {
            var3.add(var6);
         }
      }

      Iterable var12 = (Iterable)((List)var3);
      Map var17 = (Map)(new LinkedHashMap());

      Name var7;
      Object var9;
      Object var14;
      Object var15;
      for(Iterator var8 = var12.iterator(); var8.hasNext(); ((List)var14).add(var9)) {
         var9 = var8.next();
         var7 = ((CallableMemberDescriptor)var9).getName();
         var15 = var17.get(var7);
         var14 = var15;
         if (var15 == null) {
            var14 = (List)(new ArrayList());
            var17.put(var7, var14);
         }
      }

      Iterator var18 = var17.entrySet().iterator();

      while(var18.hasNext()) {
         Map.Entry var16 = (Map.Entry)var18.next();
         var7 = (Name)var16.getKey();
         var12 = (Iterable)((List)var16.getValue());
         Map var20 = (Map)(new LinkedHashMap());

         Object var11;
         for(Iterator var22 = var12.iterator(); var22.hasNext(); ((List)var14).add(var11)) {
            var11 = var22.next();
            Boolean var10 = (CallableMemberDescriptor)var11 instanceof FunctionDescriptor;
            var15 = var20.get(var10);
            var14 = var15;
            if (var15 == null) {
               var14 = (List)(new ArrayList());
               var20.put(var10, var14);
            }
         }

         List var19;
         OverridingUtil var21;
         Collection var23;
         for(var13 = var20.entrySet().iterator(); var13.hasNext(); var21.generateOverridesInFunctionGroup(var7, var23, (Collection)var19, this.containingClass, (OverridingStrategy)(new NonReportingOverrideStrategy(var5, this) {
            final ArrayList<DeclarationDescriptor> $result;
            final GivenFunctionsMemberScope this$0;

            {
               this.$result = var1;
               this.this$0 = var2;
            }

            public void addFakeOverride(CallableMemberDescriptor var1) {
               Intrinsics.checkNotNullParameter(var1, "fakeOverride");
               OverridingUtil.resolveUnknownVisibilityForMember(var1, (Function1)null);
               this.$result.add(var1);
            }

            protected void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
               Intrinsics.checkNotNullParameter(var1, "fromSuper");
               Intrinsics.checkNotNullParameter(var2, "fromCurrent");
               StringBuilder var3 = new StringBuilder();
               var3.append("Conflict in scope of ");
               var3.append(this.this$0.getContainingClass());
               var3.append(": ");
               var3.append(var1);
               var3.append(" vs ");
               var3.append(var2);
               throw new IllegalStateException(var3.toString().toString());
            }
         }))) {
            var16 = (Map.Entry)var13.next();
            boolean var2 = (Boolean)var16.getKey();
            var19 = (List)var16.getValue();
            var21 = OverridingUtil.DEFAULT;
            var23 = (Collection)var19;
            if (!var2) {
               var19 = CollectionsKt.emptyList();
            } else {
               Iterable var24 = (Iterable)var1;
               var3 = (Collection)(new ArrayList());
               Iterator var26 = var24.iterator();

               while(var26.hasNext()) {
                  Object var25 = var26.next();
                  if (Intrinsics.areEqual(((FunctionDescriptor)var25).getName(), var7)) {
                     var3.add(var25);
                  }
               }

               var19 = (List)var3;
            }
         }
      }

      return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(var5);
   }

   private final List<DeclarationDescriptor> getAllDescriptors() {
      return (List)StorageKt.getValue((NotNullLazyValue)this.allDescriptors$delegate, this, $$delegatedProperties[0]);
   }

   protected abstract List<FunctionDescriptor> computeDeclaredFunctions();

   protected final ClassDescriptor getContainingClass() {
      return this.containingClass;
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return !var1.acceptsKinds(DescriptorKindFilter.CALLABLES.getKindMask()) ? (Collection)CollectionsKt.emptyList() : (Collection)this.getAllDescriptors();
   }

   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      Iterable var3 = (Iterable)this.getAllDescriptors();
      Collection var5 = (Collection)(new SmartList());
      Iterator var6 = var3.iterator();

      while(var6.hasNext()) {
         Object var4 = var6.next();
         if (var4 instanceof SimpleFunctionDescriptor && Intrinsics.areEqual(((SimpleFunctionDescriptor)var4).getName(), var1)) {
            var5.add(var4);
         }
      }

      return var5;
   }

   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      Iterable var3 = (Iterable)this.getAllDescriptors();
      Collection var5 = (Collection)(new SmartList());
      Iterator var6 = var3.iterator();

      while(var6.hasNext()) {
         Object var4 = var6.next();
         if (var4 instanceof PropertyDescriptor && Intrinsics.areEqual(((PropertyDescriptor)var4).getName(), var1)) {
            var5.add(var4);
         }
      }

      return var5;
   }
}
