package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class LazyWrappedType extends WrappedType {
   private final Function0<KotlinType> computation;
   private final NotNullLazyValue<KotlinType> lazyValue;
   private final StorageManager storageManager;

   public LazyWrappedType(StorageManager var1, Function0<? extends KotlinType> var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "computation");
      super();
      this.storageManager = var1;
      this.computation = var2;
      this.lazyValue = var1.createLazyValue(var2);
   }

   protected KotlinType getDelegate() {
      return (KotlinType)this.lazyValue.invoke();
   }

   public boolean isComputed() {
      return this.lazyValue.isComputed();
   }

   public LazyWrappedType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return new LazyWrappedType(this.storageManager, (Function0)(new Function0<KotlinType>(var1, this) {
         final KotlinTypeRefiner $kotlinTypeRefiner;
         final LazyWrappedType this$0;

         {
            this.$kotlinTypeRefiner = var1;
            this.this$0 = var2;
         }

         public final KotlinType invoke() {
            return this.$kotlinTypeRefiner.refineType((KotlinTypeMarker)this.this$0.computation.invoke());
         }
      }));
   }
}
