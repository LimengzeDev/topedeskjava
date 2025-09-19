package androidx.core.util;

import android.util.SparseArray;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010(\n\u0000\u001a!\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\b\u001a\u00020\u0001H\u0086\n\u001a!\u0010\t\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\b\u001a\u00020\u0001H\u0086\b\u001a&\u0010\n\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u000b\u001a\u0002H\u0002H\u0086\b¢\u0006\u0002\u0010\f\u001aT\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000326\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\b\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0086\bø\u0001\u0000\u001a.\u0010\u0013\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002H\u0002H\u0086\b¢\u0006\u0002\u0010\u0015\u001a7\u0010\u0016\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\b\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0017H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a\u0019\u0010\u0019\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086\b\u001a\u0019\u0010\u001a\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086\b\u001a\u0016\u0010\u001b\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a-\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086\u0002\u001a$\u0010\u001f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a+\u0010 \u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u0002H\u0002¢\u0006\u0002\u0010!\u001a.\u0010\"\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u0002H\u0002H\u0086\n¢\u0006\u0002\u0010#\u001a\u001c\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00020%\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\"\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006&"},
   d2 = {"size", "", "T", "Landroid/util/SparseArray;", "getSize", "(Landroid/util/SparseArray;)I", "contains", "", "key", "containsKey", "containsValue", "value", "(Landroid/util/SparseArray;Ljava/lang/Object;)Z", "forEach", "", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "getOrDefault", "defaultValue", "(Landroid/util/SparseArray;ILjava/lang/Object;)Ljava/lang/Object;", "getOrElse", "Lkotlin/Function0;", "(Landroid/util/SparseArray;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isEmpty", "isNotEmpty", "keyIterator", "Lkotlin/collections/IntIterator;", "plus", "other", "putAll", "remove", "(Landroid/util/SparseArray;ILjava/lang/Object;)Z", "set", "(Landroid/util/SparseArray;ILjava/lang/Object;)V", "valueIterator", "", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class SparseArrayKt {
   public static final <T> boolean contains(SparseArray<T> var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var2;
      if (var0.indexOfKey(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static final <T> boolean containsKey(SparseArray<T> var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var2;
      if (var0.indexOfKey(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static final <T> boolean containsValue(SparseArray<T> var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var2;
      if (var0.indexOfValue(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static final <T> void forEach(SparseArray<T> var0, Function2<? super Integer, ? super T, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      int var4 = var0.size();
      if (var4 > 0) {
         int var2 = 0;

         while(true) {
            int var3 = var2 + 1;
            var1.invoke(var0.keyAt(var2), var0.valueAt(var2));
            if (var3 >= var4) {
               break;
            }

            var2 = var3;
         }
      }

   }

   public static final <T> T getOrDefault(SparseArray<T> var0, int var1, T var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Object var3 = var0.get(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public static final <T> T getOrElse(SparseArray<T> var0, int var1, Function0<? extends T> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "defaultValue");
      Object var3 = var0.get(var1);
      Object var4 = var3;
      if (var3 == null) {
         var4 = var2.invoke();
      }

      return var4;
   }

   public static final <T> int getSize(SparseArray<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.size();
   }

   public static final <T> boolean isEmpty(SparseArray<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final <T> boolean isNotEmpty(SparseArray<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.size() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final <T> IntIterator keyIterator(SparseArray<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (IntIterator)(new IntIterator(var0) {
         final SparseArray<T> $this_keyIterator;
         private int index;

         {
            this.$this_keyIterator = var1;
         }

         public final int getIndex() {
            return this.index;
         }

         public boolean hasNext() {
            boolean var1;
            if (this.index < this.$this_keyIterator.size()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public int nextInt() {
            SparseArray var2 = this.$this_keyIterator;
            int var1 = this.index++;
            return var2.keyAt(var1);
         }

         public final void setIndex(int var1) {
            this.index = var1;
         }
      });
   }

   public static final <T> SparseArray<T> plus(SparseArray<T> var0, SparseArray<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      SparseArray var2 = new SparseArray(var0.size() + var1.size());
      putAll(var2, var0);
      putAll(var2, var1);
      return var2;
   }

   public static final <T> void putAll(SparseArray<T> var0, SparseArray<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      int var4 = var1.size();
      if (var4 > 0) {
         int var2 = 0;

         while(true) {
            int var3 = var2 + 1;
            var0.put(var1.keyAt(var2), var1.valueAt(var2));
            if (var3 >= var4) {
               break;
            }

            var2 = var3;
         }
      }

   }

   public static final <T> boolean remove(SparseArray<T> var0, int var1, T var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var1 = var0.indexOfKey(var1);
      if (var1 >= 0 && Intrinsics.areEqual(var2, var0.valueAt(var1))) {
         var0.removeAt(var1);
         return true;
      } else {
         return false;
      }
   }

   public static final <T> void set(SparseArray<T> var0, int var1, T var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.put(var1, var2);
   }

   public static final <T> Iterator<T> valueIterator(SparseArray<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Iterator)(new Iterator<T>(var0) {
         final SparseArray<T> $this_valueIterator;
         private int index;

         {
            this.$this_valueIterator = var1;
         }

         public final int getIndex() {
            return this.index;
         }

         public boolean hasNext() {
            boolean var1;
            if (this.index < this.$this_valueIterator.size()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public T next() {
            SparseArray var2 = this.$this_valueIterator;
            int var1 = this.index++;
            return var2.valueAt(var1);
         }

         public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
         }

         public final void setIndex(int var1) {
            this.index = var1;
         }
      });
   }
}
