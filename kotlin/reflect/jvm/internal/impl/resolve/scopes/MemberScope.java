package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface MemberScope extends ResolutionScope {
   Companion Companion = MemberScope.Companion.$$INSTANCE;

   Set<Name> getClassifierNames();

   Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2);

   Collection<? extends PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2);

   Set<Name> getFunctionNames();

   Set<Name> getVariableNames();

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();
      private static final Function1<Name, Boolean> ALL_NAME_FILTER;

      static {
         ALL_NAME_FILTER = (Function1)null.INSTANCE;
      }

      private Companion() {
      }

      public final Function1<Name, Boolean> getALL_NAME_FILTER() {
         return ALL_NAME_FILTER;
      }
   }

   public static final class DefaultImpls {
      public static void recordLookup(MemberScope var0, Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         ResolutionScope.DefaultImpls.recordLookup((ResolutionScope)var0, var1, var2);
      }
   }

   public static final class Empty extends MemberScopeImpl {
      public static final Empty INSTANCE = new Empty();

      private Empty() {
      }

      public Set<Name> getClassifierNames() {
         return SetsKt.emptySet();
      }

      public Set<Name> getFunctionNames() {
         return SetsKt.emptySet();
      }

      public Set<Name> getVariableNames() {
         return SetsKt.emptySet();
      }
   }
}
