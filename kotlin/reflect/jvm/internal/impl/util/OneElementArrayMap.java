package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class OneElementArrayMap<T> extends ArrayMap<T> {
   private final int index;
   private final T value;

   public OneElementArrayMap(T var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "value");
      super((DefaultConstructorMarker)null);
      this.value = var1;
      this.index = var2;
   }

   public T get(int var1) {
      Object var2;
      if (var1 == this.index) {
         var2 = this.value;
      } else {
         var2 = null;
      }

      return var2;
   }

   public final int getIndex() {
      return this.index;
   }

   public int getSize() {
      return 1;
   }

   public final T getValue() {
      return this.value;
   }

   public Iterator<T> iterator() {
      return (Iterator)(new Iterator<T>(this) {
         private boolean notVisited;
         final OneElementArrayMap<T> this$0;

         {
            this.this$0 = var1;
            this.notVisited = true;
         }

         public boolean hasNext() {
            return this.notVisited;
         }

         public T next() {
            if (this.notVisited) {
               this.notVisited = false;
               return this.this$0.getValue();
            } else {
               throw new NoSuchElementException();
            }
         }

         public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
         }
      });
   }

   public void set(int var1, T var2) {
      Intrinsics.checkNotNullParameter(var2, "value");
      throw new IllegalStateException();
   }
}
