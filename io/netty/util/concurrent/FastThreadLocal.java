package io.netty.util.concurrent;

import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectCleaner;
import io.netty.util.internal.PlatformDependent;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public class FastThreadLocal<V> {
   private static final int variablesToRemoveIndex = InternalThreadLocalMap.nextVariableIndex();
   private final int cleanerFlagIndex = InternalThreadLocalMap.nextVariableIndex();
   private final int index = InternalThreadLocalMap.nextVariableIndex();

   private static void addToVariablesToRemove(InternalThreadLocalMap var0, FastThreadLocal<?> var1) {
      int var2 = variablesToRemoveIndex;
      Object var3 = var0.indexedVariable(var2);
      Set var4;
      if (var3 != InternalThreadLocalMap.UNSET && var3 != null) {
         var4 = (Set)var3;
      } else {
         Set var5 = Collections.newSetFromMap(new IdentityHashMap());
         var0.setIndexedVariable(var2, var5);
         var4 = var5;
      }

      var4.add(var1);
   }

   public static void destroy() {
      InternalThreadLocalMap.destroy();
   }

   private V initialize(InternalThreadLocalMap var1) {
      Object var2;
      try {
         var2 = this.initialValue();
      } catch (Exception var3) {
         PlatformDependent.throwException(var3);
         var2 = null;
      }

      var1.setIndexedVariable(this.index, var2);
      addToVariablesToRemove(var1, this);
      return var2;
   }

   private void registerCleaner(InternalThreadLocalMap var1) {
      Thread var2 = Thread.currentThread();
      if (!FastThreadLocalThread.willCleanupFastThreadLocals(var2) && var1.indexedVariable(this.cleanerFlagIndex) == InternalThreadLocalMap.UNSET) {
         var1.setIndexedVariable(this.cleanerFlagIndex, Boolean.TRUE);
         ObjectCleaner.register(var2, new Runnable(this, var1) {
            final FastThreadLocal this$0;
            final InternalThreadLocalMap val$threadLocalMap;

            {
               this.this$0 = var1;
               this.val$threadLocalMap = var2;
            }

            public void run() {
               this.this$0.remove(this.val$threadLocalMap);
            }
         });
      }

   }

   public static void removeAll() {
      InternalThreadLocalMap var2 = InternalThreadLocalMap.getIfSet();
      if (var2 != null) {
         label170: {
            Throwable var10000;
            label175: {
               boolean var10001;
               Object var3;
               try {
                  var3 = var2.indexedVariable(variablesToRemoveIndex);
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label175;
               }

               if (var3 == null) {
                  break label170;
               }

               int var1;
               FastThreadLocal[] var18;
               try {
                  if (var3 == InternalThreadLocalMap.UNSET) {
                     break label170;
                  }

                  Set var17 = (Set)var3;
                  var18 = (FastThreadLocal[])var17.toArray(new FastThreadLocal[var17.size()]);
                  var1 = var18.length;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label175;
               }

               int var0 = 0;

               while(true) {
                  if (var0 >= var1) {
                     break label170;
                  }

                  try {
                     var18[var0].remove(var2);
                  } catch (Throwable var13) {
                     var10000 = var13;
                     var10001 = false;
                     break;
                  }

                  ++var0;
               }
            }

            Throwable var16 = var10000;
            InternalThreadLocalMap.remove();
            throw var16;
         }

         InternalThreadLocalMap.remove();
      }
   }

   private static void removeFromVariablesToRemove(InternalThreadLocalMap var0, FastThreadLocal<?> var1) {
      Object var2 = var0.indexedVariable(variablesToRemoveIndex);
      if (var2 != InternalThreadLocalMap.UNSET && var2 != null) {
         ((Set)var2).remove(var1);
      }

   }

   private boolean setKnownNotUnset(InternalThreadLocalMap var1, V var2) {
      if (var1.setIndexedVariable(this.index, var2)) {
         addToVariablesToRemove(var1, this);
         return true;
      } else {
         return false;
      }
   }

   public static int size() {
      InternalThreadLocalMap var0 = InternalThreadLocalMap.getIfSet();
      return var0 == null ? 0 : var0.size();
   }

   public final V get() {
      InternalThreadLocalMap var1 = InternalThreadLocalMap.get();
      Object var2 = var1.indexedVariable(this.index);
      if (var2 != InternalThreadLocalMap.UNSET) {
         return var2;
      } else {
         var2 = this.initialize(var1);
         this.registerCleaner(var1);
         return var2;
      }
   }

   public final V get(InternalThreadLocalMap var1) {
      Object var2 = var1.indexedVariable(this.index);
      return var2 != InternalThreadLocalMap.UNSET ? var2 : this.initialize(var1);
   }

   protected V initialValue() throws Exception {
      return null;
   }

   public final boolean isSet() {
      return this.isSet(InternalThreadLocalMap.getIfSet());
   }

   public final boolean isSet(InternalThreadLocalMap var1) {
      boolean var2;
      if (var1 != null && var1.isIndexedVariableSet(this.index)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected void onRemoval(V var1) throws Exception {
   }

   public final void remove() {
      this.remove(InternalThreadLocalMap.getIfSet());
   }

   public final void remove(InternalThreadLocalMap var1) {
      if (var1 != null) {
         Object var2 = var1.removeIndexedVariable(this.index);
         removeFromVariablesToRemove(var1, this);
         if (var2 != InternalThreadLocalMap.UNSET) {
            try {
               this.onRemoval(var2);
            } catch (Exception var3) {
               PlatformDependent.throwException(var3);
            }
         }

      }
   }

   public final void set(InternalThreadLocalMap var1, V var2) {
      if (var2 != InternalThreadLocalMap.UNSET) {
         this.setKnownNotUnset(var1, var2);
      } else {
         this.remove(var1);
      }

   }

   public final void set(V var1) {
      if (var1 != InternalThreadLocalMap.UNSET) {
         InternalThreadLocalMap var2 = InternalThreadLocalMap.get();
         if (this.setKnownNotUnset(var2, var1)) {
            this.registerCleaner(var2);
         }
      } else {
         this.remove();
      }

   }
}
