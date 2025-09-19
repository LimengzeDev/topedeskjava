package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.AbstractIterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ArrayMapImpl<T> extends ArrayMap<T> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private Object[] data;
   private int size;

   public ArrayMapImpl() {
      this(new Object[20], 0);
   }

   private ArrayMapImpl(Object[] var1, int var2) {
      super((DefaultConstructorMarker)null);
      this.data = var1;
      this.size = var2;
   }

   private final void ensureCapacity(int var1) {
      Object[] var2 = this.data;
      if (var2.length <= var1) {
         var2 = Arrays.copyOf(var2, var2.length * 2);
         Intrinsics.checkNotNullExpressionValue(var2, "copyOf(this, newSize)");
         this.data = var2;
      }

   }

   public T get(int var1) {
      return ArraysKt.getOrNull(this.data, var1);
   }

   public int getSize() {
      return this.size;
   }

   public Iterator<T> iterator() {
      return (Iterator)(new AbstractIterator<T>(this) {
         private int index;
         final ArrayMapImpl<T> this$0;

         {
            this.this$0 = var1;
            this.index = -1;
         }

         protected void computeNext() {
            int var1;
            do {
               var1 = this.index + 1;
               this.index = var1;
            } while(var1 < this.this$0.data.length && this.this$0.data[this.index] == null);

            if (this.index >= this.this$0.data.length) {
               this.done();
            } else {
               Object var2 = this.this$0.data[this.index];
               Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
               this.setNext(var2);
            }

         }
      });
   }

   public void set(int var1, T var2) {
      Intrinsics.checkNotNullParameter(var2, "value");
      this.ensureCapacity(var1);
      if (this.data[var1] == null) {
         this.size = this.getSize() + 1;
      }

      this.data[var1] = var2;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
