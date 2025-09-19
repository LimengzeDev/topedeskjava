package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lkotlin/sequences/TakeSequence;", "T", "Lkotlin/sequences/Sequence;", "Lkotlin/sequences/DropTakeSequence;", "sequence", "count", "", "(Lkotlin/sequences/Sequence;I)V", "drop", "n", "iterator", "", "take", "kotlin-stdlib"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TakeSequence<T> implements Sequence<T>, DropTakeSequence<T> {
   private final int count;
   private final Sequence<T> sequence;

   public TakeSequence(Sequence<? extends T> var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "sequence");
      super();
      this.sequence = var1;
      this.count = var2;
      boolean var3;
      if (var2 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("count must be non-negative, but was ");
         var4.append(var2);
         var4.append('.');
         throw new IllegalArgumentException(var4.toString().toString());
      }
   }

   public Sequence<T> drop(int var1) {
      int var2 = this.count;
      Sequence var3;
      if (var1 >= var2) {
         var3 = SequencesKt.emptySequence();
      } else {
         var3 = (Sequence)(new SubSequence(this.sequence, var1, var2));
      }

      return var3;
   }

   public Iterator<T> iterator() {
      return (Iterator)(new Iterator<T>(this) {
         private final Iterator<T> iterator;
         private int left;

         {
            this.left = var1.count;
            this.iterator = var1.sequence.iterator();
         }

         public final Iterator<T> getIterator() {
            return this.iterator;
         }

         public final int getLeft() {
            return this.left;
         }

         public boolean hasNext() {
            boolean var1;
            if (this.left > 0 && this.iterator.hasNext()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public T next() {
            int var1 = this.left;
            if (var1 != 0) {
               this.left = var1 - 1;
               return this.iterator.next();
            } else {
               throw new NoSuchElementException();
            }
         }

         public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
         }

         public final void setLeft(int var1) {
            this.left = var1;
         }
      });
   }

   public Sequence<T> take(int var1) {
      Sequence var2;
      if (var1 >= this.count) {
         var2 = (Sequence)this;
      } else {
         var2 = (Sequence)(new TakeSequence(this.sequence, var1));
      }

      return var2;
   }
}
