package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class FunctionClassScope extends GivenFunctionsMemberScope {
   public FunctionClassScope(StorageManager var1, FunctionClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingClass");
      super(var1, (ClassDescriptor)var2);
   }

   protected List<FunctionDescriptor> computeDeclaredFunctions() {
      ClassDescriptor var2 = this.getContainingClass();
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
      FunctionClassKind var3 = ((FunctionClassDescriptor)var2).getFunctionKind();
      int var1 = FunctionClassScope.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      List var4;
      if (var1 != 1) {
         if (var1 != 2) {
            var4 = CollectionsKt.emptyList();
         } else {
            var4 = CollectionsKt.listOf(FunctionInvokeDescriptor.Factory.create((FunctionClassDescriptor)this.getContainingClass(), true));
         }
      } else {
         var4 = CollectionsKt.listOf(FunctionInvokeDescriptor.Factory.create((FunctionClassDescriptor)this.getContainingClass(), false));
      }

      return var4;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[FunctionClassKind.values().length];
         var0[FunctionClassKind.Function.ordinal()] = 1;
         var0[FunctionClassKind.SuspendFunction.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
