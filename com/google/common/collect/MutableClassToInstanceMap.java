package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Primitives;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class MutableClassToInstanceMap<B> extends ForwardingMap<Class<? extends B>, B> implements ClassToInstanceMap<B>, Serializable {
   private final Map<Class<? extends B>, B> delegate;

   private MutableClassToInstanceMap(Map<Class<? extends B>, B> var1) {
      this.delegate = (Map)Preconditions.checkNotNull(var1);
   }

   private static <B, T extends B> T cast(Class<T> var0, B var1) {
      return Primitives.wrap(var0).cast(var1);
   }

   static <B> Map.Entry<Class<? extends B>, B> checkedEntry(Map.Entry<Class<? extends B>, B> var0) {
      return new ForwardingMapEntry<Class<? extends B>, B>(var0) {
         final Map.Entry val$entry;

         {
            this.val$entry = var1;
         }

         protected Map.Entry<Class<? extends B>, B> delegate() {
            return this.val$entry;
         }

         public B setValue(B var1) {
            return super.setValue(MutableClassToInstanceMap.cast((Class)this.getKey(), var1));
         }
      };
   }

   public static <B> MutableClassToInstanceMap<B> create() {
      return new MutableClassToInstanceMap(new HashMap());
   }

   public static <B> MutableClassToInstanceMap<B> create(Map<Class<? extends B>, B> var0) {
      return new MutableClassToInstanceMap(var0);
   }

   private Object writeReplace() {
      return new SerializedForm(this.delegate());
   }

   protected Map<Class<? extends B>, B> delegate() {
      return this.delegate;
   }

   public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
      return new ForwardingSet<Map.Entry<Class<? extends B>, B>>(this) {
         final MutableClassToInstanceMap this$0;

         {
            this.this$0 = var1;
         }

         protected Set<Map.Entry<Class<? extends B>, B>> delegate() {
            return this.this$0.delegate().entrySet();
         }

         public Iterator<Map.Entry<Class<? extends B>, B>> iterator() {
            return new TransformedIterator<Map.Entry<Class<? extends B>, B>, Map.Entry<Class<? extends B>, B>>(this, this.delegate().iterator()) {
               final <undefinedtype> this$1;

               {
                  this.this$1 = var1;
               }

               Map.Entry<Class<? extends B>, B> transform(Map.Entry<Class<? extends B>, B> var1) {
                  return MutableClassToInstanceMap.checkedEntry(var1);
               }
            };
         }

         public Object[] toArray() {
            return this.standardToArray();
         }

         public <T> T[] toArray(T[] var1) {
            return this.standardToArray(var1);
         }
      };
   }

   public <T extends B> T getInstance(Class<T> var1) {
      return cast(var1, this.get(var1));
   }

   public B put(Class<? extends B> var1, B var2) {
      return super.put(var1, cast(var1, var2));
   }

   public void putAll(Map<? extends Class<? extends B>, ? extends B> var1) {
      LinkedHashMap var2 = new LinkedHashMap(var1);
      Iterator var3 = var2.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         cast((Class)var4.getKey(), var4.getValue());
      }

      super.putAll(var2);
   }

   public <T extends B> T putInstance(Class<T> var1, T var2) {
      return cast(var1, this.put(var1, var2));
   }

   private static final class SerializedForm<B> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final Map<Class<? extends B>, B> backingMap;

      SerializedForm(Map<Class<? extends B>, B> var1) {
         this.backingMap = var1;
      }

      Object readResolve() {
         return MutableClassToInstanceMap.create(this.backingMap);
      }
   }
}
