package io.netty.util.internal;

import io.netty.util.Recycler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;

public final class RecyclableArrayList extends ArrayList<Object> {
   private static final int DEFAULT_INITIAL_CAPACITY = 8;
   private static final Recycler<RecyclableArrayList> RECYCLER = new Recycler<RecyclableArrayList>() {
      protected RecyclableArrayList newObject(Recycler.Handle<RecyclableArrayList> var1) {
         return new RecyclableArrayList(var1);
      }
   };
   private static final long serialVersionUID = -8605125654176467947L;
   private final Recycler.Handle<RecyclableArrayList> handle;
   private boolean insertSinceRecycled;

   private RecyclableArrayList(Recycler.Handle<RecyclableArrayList> var1) {
      this(var1, 8);
   }

   private RecyclableArrayList(Recycler.Handle<RecyclableArrayList> var1, int var2) {
      super(var2);
      this.handle = var1;
   }

   // $FF: synthetic method
   RecyclableArrayList(Recycler.Handle var1, Object var2) {
      this(var1);
   }

   private static void checkNullElements(Collection<?> var0) {
      if (var0 instanceof RandomAccess && var0 instanceof List) {
         List var4 = (List)var0;
         int var2 = var4.size();

         for(int var1 = 0; var1 < var2; ++var1) {
            if (var4.get(var1) == null) {
               throw new IllegalArgumentException("c contains null values");
            }
         }
      } else {
         Iterator var3 = var0.iterator();

         while(var3.hasNext()) {
            if (var3.next() == null) {
               throw new IllegalArgumentException("c contains null values");
            }
         }
      }

   }

   public static RecyclableArrayList newInstance() {
      return newInstance(8);
   }

   public static RecyclableArrayList newInstance(int var0) {
      RecyclableArrayList var1 = (RecyclableArrayList)RECYCLER.get();
      var1.ensureCapacity(var0);
      return var1;
   }

   public void add(int var1, Object var2) {
      Objects.requireNonNull(var2, "element");
      super.add(var1, var2);
      this.insertSinceRecycled = true;
   }

   public boolean add(Object var1) {
      Objects.requireNonNull(var1, "element");
      if (super.add(var1)) {
         this.insertSinceRecycled = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean addAll(int var1, Collection<?> var2) {
      checkNullElements(var2);
      if (super.addAll(var1, var2)) {
         this.insertSinceRecycled = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean addAll(Collection<?> var1) {
      checkNullElements(var1);
      if (super.addAll(var1)) {
         this.insertSinceRecycled = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean insertSinceRecycled() {
      return this.insertSinceRecycled;
   }

   public boolean recycle() {
      this.clear();
      this.insertSinceRecycled = false;
      this.handle.recycle(this);
      return true;
   }

   public Object set(int var1, Object var2) {
      Objects.requireNonNull(var2, "element");
      var2 = super.set(var1, var2);
      this.insertSinceRecycled = true;
      return var2;
   }
}
