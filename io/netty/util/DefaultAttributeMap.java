package io.netty.util;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class DefaultAttributeMap implements AttributeMap {
   private static final int BUCKET_SIZE = 4;
   private static final int MASK = 3;
   private static final AtomicReferenceFieldUpdater<DefaultAttributeMap, AtomicReferenceArray> updater = AtomicReferenceFieldUpdater.newUpdater(DefaultAttributeMap.class, AtomicReferenceArray.class, "attributes");
   private volatile AtomicReferenceArray<DefaultAttribute<?>> attributes;

   private static int index(AttributeKey<?> var0) {
      return var0.id() & 3;
   }

   public <T> Attribute<T> attr(AttributeKey<T> var1) {
      Objects.requireNonNull(var1, "key");
      AtomicReferenceArray var3 = this.attributes;
      AtomicReferenceArray var4 = var3;
      if (var3 == null) {
         var3 = new AtomicReferenceArray(4);
         var4 = var3;
         if (!ExternalSyntheticBackportWithForwarding0.m(updater, this, (Object)null, var3)) {
            var4 = this.attributes;
         }
      }

      int var2 = index(var1);
      DefaultAttribute var5 = (DefaultAttribute)var4.get(var2);
      DefaultAttribute var27 = var5;
      if (var5 == null) {
         var5 = new DefaultAttribute();
         var27 = new DefaultAttribute(var5, var1);
         var5.next = var27;
         var27.prev = var5;
         if (var4.compareAndSet(var2, (Object)null, var5)) {
            return var27;
         }

         var27 = (DefaultAttribute)var4.get(var2);
      }

      synchronized(var27){}
      DefaultAttribute var28 = var27;

      Throwable var10000;
      boolean var10001;
      while(true) {
         try {
            var5 = var28.next;
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break;
         }

         if (var5 == null) {
            try {
               var5 = new DefaultAttribute(var27, var1);
               var28.next = var5;
               var5.prev = var28;
               return var5;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break;
            }
         } else {
            try {
               if (var5.key == var1 && !var5.removed) {
                  return var5;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            var28 = var5;
         }
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            continue;
         }
      }
   }

   public <T> boolean hasAttr(AttributeKey<T> var1) {
      Objects.requireNonNull(var1, "key");
      AtomicReferenceArray var2 = this.attributes;
      if (var2 == null) {
         return false;
      } else {
         DefaultAttribute var3 = (DefaultAttribute)var2.get(index(var1));
         if (var3 == null) {
            return false;
         } else {
            synchronized(var3){}

            Throwable var10000;
            boolean var10001;
            label320: {
               DefaultAttribute var35;
               try {
                  var35 = var3.next;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label320;
               }

               while(true) {
                  if (var35 == null) {
                     try {
                        return false;
                     } catch (Throwable var30) {
                        var10000 = var30;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     if (var35.key == var1 && !var35.removed) {
                        return true;
                     }
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break;
                  }

                  try {
                     var35 = var35.next;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break;
                  }
               }
            }

            while(true) {
               Throwable var34 = var10000;

               try {
                  throw var34;
               } catch (Throwable var29) {
                  var10000 = var29;
                  var10001 = false;
                  continue;
               }
            }
         }
      }
   }

   private static final class DefaultAttribute<T> extends AtomicReference<T> implements Attribute<T> {
      private static final long serialVersionUID = -2661411462200283011L;
      private final DefaultAttribute<?> head;
      private final AttributeKey<T> key;
      private DefaultAttribute<?> next;
      private DefaultAttribute<?> prev;
      private volatile boolean removed;

      DefaultAttribute() {
         this.head = this;
         this.key = null;
      }

      DefaultAttribute(DefaultAttribute<?> var1, AttributeKey<T> var2) {
         this.head = var1;
         this.key = var2;
      }

      private void remove0() {
         DefaultAttribute var1 = this.head;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label320: {
            DefaultAttribute var3;
            try {
               var3 = this.prev;
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label320;
            }

            if (var3 == null) {
               label307:
               try {
                  return;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label307;
               }
            } else {
               label324: {
                  DefaultAttribute var2;
                  try {
                     var3.next = this.next;
                     var2 = this.next;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break label324;
                  }

                  if (var2 != null) {
                     try {
                        var2.prev = var3;
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label324;
                     }
                  }

                  label309:
                  try {
                     this.prev = null;
                     this.next = null;
                     return;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label309;
                  }
               }
            }
         }

         while(true) {
            Throwable var46 = var10000;

            try {
               throw var46;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               continue;
            }
         }
      }

      public T getAndRemove() {
         this.removed = true;
         Object var1 = this.getAndSet((Object)null);
         this.remove0();
         return var1;
      }

      public AttributeKey<T> key() {
         return this.key;
      }

      public void remove() {
         this.removed = true;
         this.set((Object)null);
         this.remove0();
      }

      public T setIfAbsent(T var1) {
         while(true) {
            Object var2 = null;
            if (!this.compareAndSet((Object)null, var1)) {
               var2 = this.get();
               if (var2 == null) {
                  continue;
               }
            }

            return var2;
         }
      }
   }
}
