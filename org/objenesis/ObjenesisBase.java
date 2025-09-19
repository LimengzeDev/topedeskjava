package org.objenesis;

import java.util.concurrent.ConcurrentHashMap;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.strategy.InstantiatorStrategy;

public class ObjenesisBase implements Objenesis {
   protected ConcurrentHashMap<String, ObjectInstantiator<?>> cache;
   protected final InstantiatorStrategy strategy;

   public ObjenesisBase(InstantiatorStrategy var1) {
      this(var1, true);
   }

   public ObjenesisBase(InstantiatorStrategy var1, boolean var2) {
      if (var1 != null) {
         this.strategy = var1;
         ConcurrentHashMap var3;
         if (var2) {
            var3 = new ConcurrentHashMap();
         } else {
            var3 = null;
         }

         this.cache = var3;
      } else {
         throw new IllegalArgumentException("A strategy can't be null");
      }
   }

   public <T> ObjectInstantiator<T> getInstantiatorOf(Class<T> var1) {
      if (!var1.isPrimitive()) {
         ConcurrentHashMap var2 = this.cache;
         if (var2 == null) {
            return this.strategy.newInstantiatorOf(var1);
         } else {
            ObjectInstantiator var3 = (ObjectInstantiator)var2.get(var1.getName());
            ObjectInstantiator var5 = var3;
            if (var3 == null) {
               var5 = this.strategy.newInstantiatorOf(var1);
               ObjectInstantiator var4 = (ObjectInstantiator)this.cache.putIfAbsent(var1.getName(), var5);
               if (var4 != null) {
                  var5 = var4;
               }
            }

            return var5;
         }
      } else {
         throw new IllegalArgumentException("Primitive types can't be instantiated in Java");
      }
   }

   public <T> T newInstance(Class<T> var1) {
      return this.getInstantiatorOf(var1).newInstance();
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getClass().getName());
      var2.append(" using ");
      var2.append(this.strategy.getClass().getName());
      String var1;
      if (this.cache == null) {
         var1 = " without";
      } else {
         var1 = " with";
      }

      var2.append(var1);
      var2.append(" caching");
      return var2.toString();
   }
}
