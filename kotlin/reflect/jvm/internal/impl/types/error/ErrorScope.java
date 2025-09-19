package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public class ErrorScope implements MemberScope {
   private final String debugMessage;
   private final ErrorScopeKind kind;

   public ErrorScope(ErrorScopeKind var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "formatParams");
      super();
      this.kind = var1;
      String var3 = var1.getDebugMessage();
      Object[] var4 = Arrays.copyOf(var2, var2.length);
      var3 = String.format(var3, Arrays.copyOf(var4, var4.length));
      Intrinsics.checkNotNullExpressionValue(var3, "format(this, *args)");
      this.debugMessage = var3;
   }

   public Set<Name> getClassifierNames() {
      return SetsKt.emptySet();
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      String var3 = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{var1}, 1));
      Intrinsics.checkNotNullExpressionValue(var3, "format(this, *args)");
      var1 = Name.special(var3);
      Intrinsics.checkNotNullExpressionValue(var1, "special(ErrorEntity.ERRO…S.debugText.format(name))");
      return (ClassifierDescriptor)(new ErrorClassDescriptor(var1));
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return (Collection)CollectionsKt.emptyList();
   }

   public Set<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return SetsKt.setOf(new ErrorFunctionDescriptor((ClassDescriptor)ErrorUtils.INSTANCE.getErrorClass()));
   }

   public Set<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return ErrorUtils.INSTANCE.getErrorPropertyGroup();
   }

   protected final String getDebugMessage() {
      return this.debugMessage;
   }

   public Set<Name> getFunctionNames() {
      return SetsKt.emptySet();
   }

   public Set<Name> getVariableNames() {
      return SetsKt.emptySet();
   }

   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ErrorScope{");
      var1.append(this.debugMessage);
      var1.append('}');
      return var1.toString();
   }
}
