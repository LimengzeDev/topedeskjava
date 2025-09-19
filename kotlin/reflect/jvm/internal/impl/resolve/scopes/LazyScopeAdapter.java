package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class LazyScopeAdapter extends AbstractScopeAdapter {
   private final NotNullLazyValue<MemberScope> lazyScope;

   public LazyScopeAdapter(Function0<? extends MemberScope> var1) {
      Intrinsics.checkNotNullParameter(var1, "getScope");
      this((StorageManager)null, var1, 1, (DefaultConstructorMarker)null);
   }

   public LazyScopeAdapter(StorageManager var1, Function0<? extends MemberScope> var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "getScope");
      super();
      this.lazyScope = var1.createLazyValue((Function0)(new Function0<MemberScope>(var2) {
         final Function0<MemberScope> $getScope;

         {
            this.$getScope = var1;
         }

         public final MemberScope invoke() {
            MemberScope var2 = (MemberScope)this.$getScope.invoke();
            MemberScope var1 = var2;
            if (var2 instanceof AbstractScopeAdapter) {
               var1 = ((AbstractScopeAdapter)var2).getActualScope();
            }

            return var1;
         }
      }));
   }

   // $FF: synthetic method
   public LazyScopeAdapter(StorageManager var1, Function0 var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = LockBasedStorageManager.NO_LOCKS;
         Intrinsics.checkNotNullExpressionValue(var1, "NO_LOCKS");
      }

      this(var1, var2);
   }

   protected MemberScope getWorkerScope() {
      return (MemberScope)this.lazyScope.invoke();
   }
}
