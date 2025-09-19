package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\b\u001a\u00020\u0004J\u0018\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0002\u0010\u000bJ\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lkotlinx/coroutines/internal/ResizableAtomicArray;", "T", "", "initialLength", "", "(I)V", "array", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "currentLength", "get", "index", "(I)Ljava/lang/Object;", "setSynchronized", "", "value", "(ILjava/lang/Object;)V", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ResizableAtomicArray<T> {
   private volatile AtomicReferenceArray<T> array;

   public ResizableAtomicArray(int var1) {
      this.array = new AtomicReferenceArray(var1);
   }

   public final int currentLength() {
      return this.array.length();
   }

   public final T get(int var1) {
      AtomicReferenceArray var2 = this.array;
      Object var3;
      if (var1 < var2.length()) {
         var3 = var2.get(var1);
      } else {
         var3 = null;
      }

      return var3;
   }

   public final void setSynchronized(int var1, T var2) {
      AtomicReferenceArray var6 = this.array;
      int var4 = var6.length();
      if (var1 < var4) {
         var6.set(var1, var2);
      } else {
         AtomicReferenceArray var5 = new AtomicReferenceArray(RangesKt.coerceAtLeast(var1 + 1, var4 * 2));

         for(int var3 = 0; var3 < var4; ++var3) {
            var5.set(var3, var6.get(var3));
         }

         var5.set(var1, var2);
         this.array = var5;
      }

   }
}
