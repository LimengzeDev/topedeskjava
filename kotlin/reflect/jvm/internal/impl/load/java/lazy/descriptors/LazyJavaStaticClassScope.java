package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

public final class LazyJavaStaticClassScope extends LazyJavaStaticScope {
   private final JavaClass jClass;
   private final LazyJavaClassDescriptor ownerDescriptor;

   public LazyJavaStaticClassScope(LazyJavaResolverContext var1, JavaClass var2, LazyJavaClassDescriptor var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "jClass");
      Intrinsics.checkNotNullParameter(var3, "ownerDescriptor");
      super(var1);
      this.jClass = var2;
      this.ownerDescriptor = var3;
   }

   private final <R> Set<R> flatMapJavaStaticSupertypesScopes(ClassDescriptor var1, Set<R> var2, Function1<? super MemberScope, ? extends Collection<? extends R>> var3) {
      DFS.dfs((Collection)CollectionsKt.listOf(var1), (DFS.Neighbors)null.INSTANCE, (DFS.NodeHandler)(new DFS.AbstractNodeHandler<ClassDescriptor, Unit>(var1, var2, var3) {
         final Function1<MemberScope, Collection<R>> $onJavaStaticScope;
         final Set<R> $result;
         final ClassDescriptor $root;

         {
            this.$root = var1;
            this.$result = var2;
            this.$onJavaStaticScope = var3;
         }

         public boolean beforeChildren(ClassDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "current");
            if (var1 == this.$root) {
               return true;
            } else {
               MemberScope var2 = var1.getStaticScope();
               Intrinsics.checkNotNullExpressionValue(var2, "current.staticScope");
               if (var2 instanceof LazyJavaStaticScope) {
                  this.$result.addAll((Collection)this.$onJavaStaticScope.invoke(var2));
                  return false;
               } else {
                  return true;
               }
            }
         }

         public void result() {
         }
      }));
      return var2;
   }

   private final PropertyDescriptor getRealOriginal(PropertyDescriptor var1) {
      if (var1.getKind().isReal()) {
         return var1;
      } else {
         Collection var4 = var1.getOverriddenDescriptors();
         Intrinsics.checkNotNullExpressionValue(var4, "this.overriddenDescriptors");
         Iterable var2 = (Iterable)var4;
         var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            PropertyDescriptor var5 = (PropertyDescriptor)var3.next();
            Intrinsics.checkNotNullExpressionValue(var5, "it");
            var4.add(this.getRealOriginal(var5));
         }

         return (PropertyDescriptor)CollectionsKt.single(CollectionsKt.distinct((Iterable)((List)var4)));
      }
   }

   private final Set<SimpleFunctionDescriptor> getStaticFunctionsFromJavaSuperClasses(Name var1, ClassDescriptor var2) {
      LazyJavaStaticClassScope var3 = UtilKt.getParentJavaStaticClassScope(var2);
      return var3 == null ? SetsKt.emptySet() : CollectionsKt.toSet((Iterable)var3.getContributedFunctions(var1, (LookupLocation)NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
   }

   protected Set<Name> computeClassNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      return SetsKt.emptySet();
   }

   protected Set<Name> computeFunctionNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Set var3 = CollectionsKt.toMutableSet((Iterable)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).getMethodNames());
      LazyJavaStaticClassScope var4 = UtilKt.getParentJavaStaticClassScope((ClassDescriptor)this.getOwnerDescriptor());
      Set var5;
      if (var4 != null) {
         var5 = var4.getFunctionNames();
      } else {
         var5 = null;
      }

      Set var6 = var5;
      if (var5 == null) {
         var6 = SetsKt.emptySet();
      }

      var3.addAll((Collection)var6);
      if (this.jClass.isEnum()) {
         var3.addAll((Collection)CollectionsKt.listOf(new Name[]{StandardNames.ENUM_VALUE_OF, StandardNames.ENUM_VALUES}));
      }

      var3.addAll((Collection)this.getC().getComponents().getSyntheticPartsProvider().getStaticFunctionNames((ClassDescriptor)this.getOwnerDescriptor()));
      return var3;
   }

   protected void computeImplicitlyDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
      this.getC().getComponents().getSyntheticPartsProvider().generateStaticFunctions((ClassDescriptor)this.getOwnerDescriptor(), var2, var1);
   }

   protected ClassDeclaredMemberIndex computeMemberIndex() {
      return new ClassDeclaredMemberIndex(this.jClass, (Function1)null.INSTANCE);
   }

   protected void computeNonDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
      Collection var3 = DescriptorResolverUtils.resolveOverridesForStaticMembers(var2, (Collection)this.getStaticFunctionsFromJavaSuperClasses(var2, (ClassDescriptor)this.getOwnerDescriptor()), var1, (ClassDescriptor)this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter(), this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil());
      Intrinsics.checkNotNullExpressionValue(var3, "resolveOverridesForStati….overridingUtil\n        )");
      var1.addAll(var3);
      if (this.jClass.isEnum()) {
         SimpleFunctionDescriptor var4;
         if (Intrinsics.areEqual(var2, StandardNames.ENUM_VALUE_OF)) {
            var4 = DescriptorFactory.createEnumValueOfMethod((ClassDescriptor)this.getOwnerDescriptor());
            Intrinsics.checkNotNullExpressionValue(var4, "createEnumValueOfMethod(ownerDescriptor)");
            var1.add(var4);
         } else if (Intrinsics.areEqual(var2, StandardNames.ENUM_VALUES)) {
            var4 = DescriptorFactory.createEnumValuesMethod((ClassDescriptor)this.getOwnerDescriptor());
            Intrinsics.checkNotNullExpressionValue(var4, "createEnumValuesMethod(ownerDescriptor)");
            var1.add(var4);
         }
      }

   }

   protected void computeNonDeclaredProperties(Name var1, Collection<PropertyDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "result");
      Set var3 = this.flatMapJavaStaticSupertypesScopes((ClassDescriptor)this.getOwnerDescriptor(), (Set)(new LinkedHashSet()), (Function1)(new Function1<MemberScope, Collection<? extends PropertyDescriptor>>(var1) {
         final Name $name;

         {
            this.$name = var1;
         }

         public final Collection<? extends PropertyDescriptor> invoke(MemberScope var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return var1.getContributedVariables(this.$name, (LookupLocation)NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
         }
      }));
      if (var2.isEmpty() ^ true) {
         Collection var9 = DescriptorResolverUtils.resolveOverridesForStaticMembers(var1, (Collection)var3, var2, (ClassDescriptor)this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter(), this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil());
         Intrinsics.checkNotNullExpressionValue(var9, "resolveOverridesForStati…ingUtil\n                )");
         var2.addAll(var9);
      } else {
         Iterable var10 = (Iterable)var3;
         Map var5 = (Map)(new LinkedHashMap());

         Object var8;
         Object var11;
         for(Iterator var6 = var10.iterator(); var6.hasNext(); ((List)var11).add(var8)) {
            var8 = var6.next();
            PropertyDescriptor var7 = this.getRealOriginal((PropertyDescriptor)var8);
            Object var4 = var5.get(var7);
            var11 = var4;
            if (var4 == null) {
               var11 = (List)(new ArrayList());
               var5.put(var7, var11);
            }
         }

         Collection var13 = (Collection)(new ArrayList());
         Iterator var14 = var5.entrySet().iterator();

         while(var14.hasNext()) {
            Collection var12 = DescriptorResolverUtils.resolveOverridesForStaticMembers(var1, (Collection)((Map.Entry)var14.next()).getValue(), var2, (ClassDescriptor)this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter(), this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil());
            Intrinsics.checkNotNullExpressionValue(var12, "resolveOverridesForStati…ingUtil\n                )");
            CollectionsKt.addAll(var13, (Iterable)var12);
         }

         var2.addAll((Collection)((List)var13));
      }

   }

   protected Set<Name> computePropertyNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Set var3 = CollectionsKt.toMutableSet((Iterable)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).getFieldNames());
      this.flatMapJavaStaticSupertypesScopes((ClassDescriptor)this.getOwnerDescriptor(), var3, (Function1)null.INSTANCE);
      return var3;
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return null;
   }

   protected LazyJavaClassDescriptor getOwnerDescriptor() {
      return this.ownerDescriptor;
   }
}
