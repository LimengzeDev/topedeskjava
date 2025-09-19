package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class ArrayMap<T> implements Iterable<T>, KMappedMarker {
   private ArrayMap() {
   }

   // $FF: synthetic method
   public ArrayMap(DefaultConstructorMarker var1) {
      this();
   }

   public abstract T get(int var1);

   public abstract int getSize();

   public Iterator<T> iterator() {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   public abstract void set(int var1, T var2);
}
