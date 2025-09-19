package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class EmptyArrayMap extends ArrayMap {
   public static final EmptyArrayMap INSTANCE = new EmptyArrayMap();

   private EmptyArrayMap() {
      super((DefaultConstructorMarker)null);
   }

   public Void get(int var1) {
      return null;
   }

   public int getSize() {
      return 0;
   }

   public Iterator iterator() {
      return (Iterator)(new Iterator() {
         public boolean hasNext() {
            return false;
         }

         public Void next() {
            throw new NoSuchElementException();
         }

         public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
         }
      });
   }

   public void set(int var1, Void var2) {
      Intrinsics.checkNotNullParameter(var2, "value");
      throw new IllegalStateException();
   }
}
