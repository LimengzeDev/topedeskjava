package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

abstract class ListFieldSchema {
   private static final ListFieldSchema FULL_INSTANCE = new ListFieldSchemaFull();
   private static final ListFieldSchema LITE_INSTANCE = new ListFieldSchemaLite();

   private ListFieldSchema() {
   }

   // $FF: synthetic method
   ListFieldSchema(Object var1) {
      this();
   }

   static ListFieldSchema full() {
      return FULL_INSTANCE;
   }

   static ListFieldSchema lite() {
      return LITE_INSTANCE;
   }

   abstract void makeImmutableListAt(Object var1, long var2);

   abstract <L> void mergeListsAt(Object var1, Object var2, long var3);

   abstract <L> List<L> mutableListAt(Object var1, long var2);

   private static final class ListFieldSchemaFull extends ListFieldSchema {
      private static final Class<?> UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.emptyList()).getClass();

      private ListFieldSchemaFull() {
         super(null);
      }

      // $FF: synthetic method
      ListFieldSchemaFull(Object var1) {
         this();
      }

      static <E> List<E> getList(Object var0, long var1) {
         return (List)UnsafeUtil.getObject(var0, var1);
      }

      private static <L> List<L> mutableListAt(Object var0, long var1, int var3) {
         List var5 = getList(var0, var1);
         Object var4;
         if (var5.isEmpty()) {
            if (var5 instanceof LazyStringList) {
               var4 = new LazyStringArrayList(var3);
            } else if (var5 instanceof PrimitiveNonBoxingCollection && var5 instanceof Internal.ProtobufList) {
               var4 = ((Internal.ProtobufList)var5).mutableCopyWithCapacity(var3);
            } else {
               var4 = new ArrayList(var3);
            }

            UnsafeUtil.putObject(var0, var1, var4);
         } else {
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(var5.getClass())) {
               ArrayList var7 = new ArrayList(var5.size() + var3);
               var7.addAll(var5);
               UnsafeUtil.putObject((Object)var0, var1, var7);
               var0 = var7;
            } else {
               if (!(var5 instanceof UnmodifiableLazyStringList)) {
                  var4 = var5;
                  if (var5 instanceof PrimitiveNonBoxingCollection) {
                     var4 = var5;
                     if (var5 instanceof Internal.ProtobufList) {
                        Internal.ProtobufList var6 = (Internal.ProtobufList)var5;
                        var4 = var5;
                        if (!var6.isModifiable()) {
                           var4 = var6.mutableCopyWithCapacity(var5.size() + var3);
                           UnsafeUtil.putObject(var0, var1, var4);
                        }

                        return (List)var4;
                     }
                  }

                  return (List)var4;
               }

               LazyStringArrayList var8 = new LazyStringArrayList(var5.size() + var3);
               var8.addAll((UnmodifiableLazyStringList)var5);
               UnsafeUtil.putObject((Object)var0, var1, var8);
               var0 = var8;
            }

            var4 = var0;
         }

         return (List)var4;
      }

      void makeImmutableListAt(Object var1, long var2) {
         List var4 = (List)UnsafeUtil.getObject(var1, var2);
         Object var6;
         if (var4 instanceof LazyStringList) {
            var6 = ((LazyStringList)var4).getUnmodifiableView();
         } else {
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(var4.getClass())) {
               return;
            }

            if (var4 instanceof PrimitiveNonBoxingCollection && var4 instanceof Internal.ProtobufList) {
               Internal.ProtobufList var5 = (Internal.ProtobufList)var4;
               if (var5.isModifiable()) {
                  var5.makeImmutable();
               }

               return;
            }

            var6 = Collections.unmodifiableList(var4);
         }

         UnsafeUtil.putObject(var1, var2, var6);
      }

      <E> void mergeListsAt(Object var1, Object var2, long var3) {
         List var8 = getList(var2, var3);
         List var7 = mutableListAt(var1, var3, var8.size());
         int var6 = var7.size();
         int var5 = var8.size();
         if (var6 > 0 && var5 > 0) {
            var7.addAll(var8);
         }

         if (var6 > 0) {
            var8 = var7;
         }

         UnsafeUtil.putObject((Object)var1, var3, var8);
      }

      <L> List<L> mutableListAt(Object var1, long var2) {
         return mutableListAt(var1, var2, 10);
      }
   }

   private static final class ListFieldSchemaLite extends ListFieldSchema {
      private ListFieldSchemaLite() {
         super(null);
      }

      // $FF: synthetic method
      ListFieldSchemaLite(Object var1) {
         this();
      }

      static <E> Internal.ProtobufList<E> getProtobufList(Object var0, long var1) {
         return (Internal.ProtobufList)UnsafeUtil.getObject(var0, var1);
      }

      void makeImmutableListAt(Object var1, long var2) {
         getProtobufList(var1, var2).makeImmutable();
      }

      <E> void mergeListsAt(Object var1, Object var2, long var3) {
         Internal.ProtobufList var7 = getProtobufList(var1, var3);
         Internal.ProtobufList var8 = getProtobufList(var2, var3);
         int var6 = var7.size();
         int var5 = var8.size();
         Internal.ProtobufList var9 = var7;
         if (var6 > 0) {
            var9 = var7;
            if (var5 > 0) {
               var9 = var7;
               if (!var7.isModifiable()) {
                  var9 = var7.mutableCopyWithCapacity(var5 + var6);
               }

               var9.addAll(var8);
            }
         }

         var7 = var8;
         if (var6 > 0) {
            var7 = var9;
         }

         UnsafeUtil.putObject((Object)var1, var3, var7);
      }

      <L> List<L> mutableListAt(Object var1, long var2) {
         Internal.ProtobufList var6 = getProtobufList(var1, var2);
         Internal.ProtobufList var5 = var6;
         if (!var6.isModifiable()) {
            int var4 = var6.size();
            if (var4 == 0) {
               var4 = 10;
            } else {
               var4 *= 2;
            }

            var5 = var6.mutableCopyWithCapacity(var4);
            UnsafeUtil.putObject((Object)var1, var2, var5);
         }

         return var5;
      }
   }
}
