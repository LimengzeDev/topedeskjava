package net.bytebuddy;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.bytebuddy.build.CachedReturnPlugin.Enhance;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public class TypeCache<T> extends ReferenceQueue<ClassLoader> {
   @AlwaysNull
   private static final Class<?> NOT_FOUND;
   protected final ConcurrentMap<StorageKey, ConcurrentMap<T, Object>> cache;
   protected final Sort sort;

   public TypeCache() {
      this(TypeCache.Sort.STRONG);
   }

   public TypeCache(Sort var1) {
      this.sort = var1;
      this.cache = new ConcurrentHashMap();
   }

   public void clear() {
      this.cache.clear();
   }

   public void expungeStaleEntries() {
      while(true) {
         Reference var1 = this.poll();
         if (var1 == null) {
            return;
         }

         this.cache.remove(var1);
      }
   }

   @MaybeNull
   public Class<?> find(@MaybeNull ClassLoader var1, T var2) {
      ConcurrentMap var3 = (ConcurrentMap)this.cache.get(new LookupKey(var1));
      if (var3 == null) {
         return NOT_FOUND;
      } else {
         Object var4 = var3.get(var2);
         if (var4 == null) {
            return NOT_FOUND;
         } else {
            return var4 instanceof Reference ? (Class)((Reference)var4).get() : (Class)var4;
         }
      }
   }

   public Class<?> findOrInsert(ClassLoader var1, T var2, Callable<Class<?>> var3) {
      Class var4 = this.find(var1, var2);
      if (var4 != null) {
         return var4;
      } else {
         try {
            Class var7 = this.insert(var1, var2, (Class)var3.call());
            return var7;
         } catch (Throwable var6) {
            throw new IllegalArgumentException("Could not create type", var6);
         }
      }
   }

   public Class<?> findOrInsert(@MaybeNull ClassLoader param1, T param2, Callable<Class<?>> param3, Object param4) {
      // $FF: Couldn't be decompiled
   }

   public Class<?> insert(@MaybeNull ClassLoader var1, T var2, Class<?> var3) {
      ConcurrentMap var5 = (ConcurrentMap)this.cache.get(new LookupKey(var1));
      Object var4 = var5;
      if (var5 == null) {
         var4 = new ConcurrentHashMap();
         ConcurrentMap var8 = (ConcurrentMap)this.cache.putIfAbsent(new StorageKey(var1, this), var4);
         if (var8 != null) {
            var4 = var8;
         }
      }

      Object var6 = this.sort.wrap(var3);
      Object var9 = ((ConcurrentMap)var4).putIfAbsent(var2, var6);

      while(var9 != null) {
         Object var10;
         if (var9 instanceof Reference) {
            var10 = ((Reference)var9).get();
         } else {
            var10 = var9;
         }

         Class var7 = (Class)var10;
         Class var11 = (Class)var7;
         if (var7 != null) {
            return var7;
         }

         if (((ConcurrentMap)var4).remove(var2, var9)) {
            var9 = ((ConcurrentMap)var4).putIfAbsent(var2, var6);
         } else {
            var10 = ((ConcurrentMap)var4).get(var2);
            var9 = var10;
            if (var10 == null) {
               var9 = ((ConcurrentMap)var4).putIfAbsent(var2, var6);
            }
         }
      }

      return var3;
   }

   protected static class LookupKey {
      @MaybeNull
      private final ClassLoader classLoader;
      private final int hashCode;

      protected LookupKey(@MaybeNull ClassLoader var1) {
         this.classLoader = var1;
         this.hashCode = System.identityHashCode(var1);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         boolean var3 = true;
         if (this == var1) {
            return true;
         } else if (var1 instanceof LookupKey) {
            if (this.classLoader == ((LookupKey)var1).classLoader) {
               var2 = var3;
            } else {
               var2 = false;
            }

            return var2;
         } else if (!(var1 instanceof StorageKey)) {
            return false;
         } else {
            StorageKey var4 = (StorageKey)var1;
            if (this.hashCode != var4.hashCode || this.classLoader != var4.get()) {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         return this.hashCode;
      }
   }

   public static class SimpleKey {
      private transient int hashCode;
      private final Set<String> types;

      public SimpleKey(Class<?> var1, Collection<? extends Class<?>> var2) {
         this(CompoundList.of(var1, new ArrayList(var2)));
      }

      public SimpleKey(Class<?> var1, Class<?>... var2) {
         this(var1, (Collection)Arrays.asList(var2));
      }

      public SimpleKey(Collection<? extends Class<?>> var1) {
         this.types = new HashSet();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            Class var3 = (Class)var2.next();
            this.types.add(var3.getName());
         }

      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            SimpleKey var2 = (SimpleKey)var1;
            return this.types.equals(var2.types);
         } else {
            return false;
         }
      }

      @Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = this.types.hashCode();
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }
   }

   public static enum Sort {
      private static final Sort[] $VALUES;
      SOFT,
      STRONG,
      WEAK;

      static {
         Sort var1 = new Sort("WEAK", 0) {
            protected Reference<Class<?>> wrap(Class<?> var1) {
               return new WeakReference(var1);
            }
         };
         WEAK = var1;
         Sort var2 = new Sort("SOFT", 1) {
            protected Reference<Class<?>> wrap(Class<?> var1) {
               return new SoftReference(var1);
            }
         };
         SOFT = var2;
         Sort var0 = new Sort("STRONG", 2) {
            protected Class<?> wrap(Class<?> var1) {
               return var1;
            }
         };
         STRONG = var0;
         $VALUES = new Sort[]{var1, var2, var0};
      }

      private Sort() {
      }

      // $FF: synthetic method
      Sort(Object var3) {
         this();
      }

      protected abstract Object wrap(Class<?> var1);
   }

   protected static class StorageKey extends WeakReference<ClassLoader> {
      private final int hashCode;

      protected StorageKey(@MaybeNull ClassLoader var1, ReferenceQueue<? super ClassLoader> var2) {
         super(var1, var2);
         this.hashCode = System.identityHashCode(var1);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         boolean var3 = true;
         if (this == var1) {
            return true;
         } else if (var1 instanceof LookupKey) {
            LookupKey var5 = (LookupKey)var1;
            if (this.hashCode == var5.hashCode && this.get() == var5.classLoader) {
               var2 = var3;
            } else {
               var2 = false;
            }

            return var2;
         } else if (!(var1 instanceof StorageKey)) {
            return false;
         } else {
            StorageKey var4 = (StorageKey)var1;
            if (this.hashCode != var4.hashCode || this.get() != var4.get()) {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         return this.hashCode;
      }
   }

   public static class WithInlineExpunction<S> extends TypeCache<S> {
      public WithInlineExpunction() {
         this(TypeCache.Sort.STRONG);
      }

      public WithInlineExpunction(Sort var1) {
         super(var1);
      }

      public Class<?> find(@MaybeNull ClassLoader var1, S var2) {
         Class var5;
         try {
            var5 = super.find(var1, var2);
         } finally {
            this.expungeStaleEntries();
         }

         return var5;
      }

      public Class<?> findOrInsert(ClassLoader var1, S var2, Callable<Class<?>> var3) {
         Class var6;
         try {
            var6 = super.findOrInsert(var1, var2, var3);
         } finally {
            this.expungeStaleEntries();
         }

         return var6;
      }

      public Class<?> findOrInsert(@MaybeNull ClassLoader var1, S var2, Callable<Class<?>> var3, Object var4) {
         Class var7;
         try {
            var7 = super.findOrInsert(var1, var2, var3, var4);
         } finally {
            this.expungeStaleEntries();
         }

         return var7;
      }

      public Class<?> insert(@MaybeNull ClassLoader var1, S var2, Class<?> var3) {
         Class var6;
         try {
            var6 = super.insert(var1, var2, var3);
         } finally {
            this.expungeStaleEntries();
         }

         return var6;
      }
   }
}
