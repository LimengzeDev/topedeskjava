package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

public abstract class AttributeArrayOwner<K, T> extends AbstractArrayMapOwner<K, T> {
   private ArrayMap<T> arrayMap;

   public AttributeArrayOwner() {
      EmptyArrayMap var1 = EmptyArrayMap.INSTANCE;
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
      this((ArrayMap)var1);
   }

   protected AttributeArrayOwner(ArrayMap<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "arrayMap");
      super();
      this.arrayMap = var1;
   }

   protected final ArrayMap<T> getArrayMap() {
      return this.arrayMap;
   }

   protected final void registerComponent(KClass<? extends K> var1, T var2) {
      Intrinsics.checkNotNullParameter(var1, "tClass");
      Intrinsics.checkNotNullParameter(var2, "value");
      int var4 = this.getTypeRegistry().getId(var1);
      int var3 = this.arrayMap.getSize();
      if (var3 != 0) {
         if (var3 == 1) {
            ArrayMap var6 = this.arrayMap;
            Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            OneElementArrayMap var5 = (OneElementArrayMap)var6;
            if (var5.getIndex() == var4) {
               this.arrayMap = (ArrayMap)(new OneElementArrayMap(var2, var4));
               return;
            }

            var6 = (ArrayMap)(new ArrayMapImpl());
            this.arrayMap = var6;
            var6.set(var5.getIndex(), var5.getValue());
         }

         this.arrayMap.set(var4, var2);
      } else {
         this.arrayMap = (ArrayMap)(new OneElementArrayMap(var2, var4));
      }
   }
}
