package kotlin.reflect.jvm.internal.impl.platform;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public class TargetPlatform implements Collection<SimplePlatform>, KMappedMarker {
   private final Set<SimplePlatform> componentPlatforms;

   public boolean addAll(Collection<? extends SimplePlatform> var1) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   public void clear() {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   public boolean contains(SimplePlatform var1) {
      Intrinsics.checkNotNullParameter(var1, "element");
      return this.componentPlatforms.contains(var1);
   }

   public boolean containsAll(Collection<? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "elements");
      return this.componentPlatforms.containsAll(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TargetPlatform)) {
         return false;
      } else {
         return Intrinsics.areEqual(this.componentPlatforms, ((TargetPlatform)var1).componentPlatforms);
      }
   }

   public final Set<SimplePlatform> getComponentPlatforms() {
      return this.componentPlatforms;
   }

   public int getSize() {
      return this.componentPlatforms.size();
   }

   public int hashCode() {
      return this.componentPlatforms.hashCode();
   }

   public boolean isEmpty() {
      return this.componentPlatforms.isEmpty();
   }

   public Iterator<SimplePlatform> iterator() {
      return this.componentPlatforms.iterator();
   }

   public boolean remove(Object var1) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   public boolean removeAll(Collection<? extends Object> var1) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   public boolean retainAll(Collection<? extends Object> var1) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   public Object[] toArray() {
      return CollectionToArray.toArray((Collection)this);
   }

   public <T> T[] toArray(T[] var1) {
      Intrinsics.checkNotNullParameter(var1, "array");
      return CollectionToArray.toArray((Collection)this, var1);
   }

   public String toString() {
      return PlatformUtilKt.getPresentableDescription(this);
   }
}
