package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class ChainedMemberScope implements MemberScope {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final String debugName;
   private final MemberScope[] scopes;

   private ChainedMemberScope(String var1, MemberScope[] var2) {
      this.debugName = var1;
      this.scopes = var2;
   }

   // $FF: synthetic method
   public ChainedMemberScope(String var1, MemberScope[] var2, DefaultConstructorMarker var3) {
      this(var1, var2);
   }

   public Set<Name> getClassifierNames() {
      return MemberScopeKt.flatMapClassifierNamesOrNull(ArraysKt.asIterable(this.scopes));
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      MemberScope[] var8 = this.scopes;
      int var4 = var8.length;
      ClassifierDescriptor var5 = null;
      int var3 = 0;

      ClassifierDescriptor var6;
      while(true) {
         var6 = var5;
         if (var3 >= var4) {
            break;
         }

         var6 = var8[var3].getContributedClassifier(var1, var2);
         ClassifierDescriptor var7 = var5;
         if (var6 != null) {
            if (!(var6 instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters)var6).isExpect()) {
               break;
            }

            var7 = var5;
            if (var5 == null) {
               var7 = var6;
            }
         }

         ++var3;
         var5 = var7;
      }

      return var6;
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      MemberScope[] var6 = this.scopes;
      int var4 = var6.length;
      Collection var7;
      if (var4 != 0) {
         int var3 = 0;
         if (var4 != 1) {
            Collection var5 = null;

            for(var4 = var6.length; var3 < var4; ++var3) {
               var5 = ScopeUtilsKt.concat(var5, var6[var3].getContributedDescriptors(var1, var2));
            }

            var7 = var5;
            if (var5 == null) {
               var7 = (Collection)SetsKt.emptySet();
            }
         } else {
            var7 = var6[0].getContributedDescriptors(var1, var2);
         }
      } else {
         var7 = (Collection)CollectionsKt.emptyList();
      }

      return var7;
   }

   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      MemberScope[] var6 = this.scopes;
      int var4 = var6.length;
      Collection var7;
      if (var4 != 0) {
         int var3 = 0;
         if (var4 != 1) {
            Collection var5 = null;

            for(var4 = var6.length; var3 < var4; ++var3) {
               var5 = ScopeUtilsKt.concat(var5, var6[var3].getContributedFunctions(var1, var2));
            }

            var7 = var5;
            if (var5 == null) {
               var7 = (Collection)SetsKt.emptySet();
            }
         } else {
            var7 = var6[0].getContributedFunctions(var1, var2);
         }
      } else {
         var7 = (Collection)CollectionsKt.emptyList();
      }

      return var7;
   }

   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      MemberScope[] var6 = this.scopes;
      int var4 = var6.length;
      Collection var7;
      if (var4 != 0) {
         int var3 = 0;
         if (var4 != 1) {
            Collection var5 = null;

            for(var4 = var6.length; var3 < var4; ++var3) {
               var5 = ScopeUtilsKt.concat(var5, var6[var3].getContributedVariables(var1, var2));
            }

            var7 = var5;
            if (var5 == null) {
               var7 = (Collection)SetsKt.emptySet();
            }
         } else {
            var7 = var6[0].getContributedVariables(var1, var2);
         }
      } else {
         var7 = (Collection)CollectionsKt.emptyList();
      }

      return var7;
   }

   public Set<Name> getFunctionNames() {
      MemberScope[] var3 = this.scopes;
      Collection var4 = (Collection)((Set)(new LinkedHashSet()));
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         CollectionsKt.addAll(var4, (Iterable)var3[var1].getFunctionNames());
      }

      return (Set)var4;
   }

   public Set<Name> getVariableNames() {
      MemberScope[] var3 = this.scopes;
      Collection var4 = (Collection)((Set)(new LinkedHashSet()));
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         CollectionsKt.addAll(var4, (Iterable)var3[var1].getVariableNames());
      }

      return (Set)var4;
   }

   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      MemberScope[] var5 = this.scopes;
      int var4 = var5.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var5[var3].recordLookup(var1, var2);
      }

   }

   public String toString() {
      return this.debugName;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final MemberScope create(String var1, Iterable<? extends MemberScope> var2) {
         Intrinsics.checkNotNullParameter(var1, "debugName");
         Intrinsics.checkNotNullParameter(var2, "scopes");
         SmartList var3 = new SmartList();
         Iterator var4 = var2.iterator();

         while(var4.hasNext()) {
            MemberScope var5 = (MemberScope)var4.next();
            if (var5 != MemberScope.Empty.INSTANCE) {
               if (var5 instanceof ChainedMemberScope) {
                  CollectionsKt.addAll((Collection)var3, ((ChainedMemberScope)var5).scopes);
               } else {
                  var3.add(var5);
               }
            }
         }

         return this.createOrSingle$descriptors(var1, (List)var3);
      }

      public final MemberScope createOrSingle$descriptors(String var1, List<? extends MemberScope> var2) {
         Intrinsics.checkNotNullParameter(var1, "debugName");
         Intrinsics.checkNotNullParameter(var2, "scopes");
         int var3 = var2.size();
         MemberScope var4;
         if (var3 != 0) {
            if (var3 != 1) {
               Object[] var5 = ((Collection)var2).toArray(new MemberScope[0]);
               Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               var4 = (MemberScope)(new ChainedMemberScope(var1, (MemberScope[])var5, (DefaultConstructorMarker)null));
            } else {
               var4 = (MemberScope)var2.get(0);
            }
         } else {
            var4 = (MemberScope)MemberScope.Empty.INSTANCE;
         }

         return var4;
      }
   }
}
