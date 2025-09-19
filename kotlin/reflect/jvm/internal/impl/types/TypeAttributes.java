package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.util.AttributeArrayOwner;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;

public final class TypeAttributes extends AttributeArrayOwner<TypeAttribute<?>, TypeAttribute<?>> implements Iterable<TypeAttribute<?>>, KMappedMarker {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final TypeAttributes Empty = new TypeAttributes(CollectionsKt.emptyList());

   private TypeAttributes(List<? extends TypeAttribute<?>> var1) {
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         TypeAttribute var3 = (TypeAttribute)var2.next();
         this.registerComponent(var3.getKey(), var3);
      }

   }

   // $FF: synthetic method
   public TypeAttributes(List var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   private TypeAttributes(TypeAttribute<?> var1) {
      this(CollectionsKt.listOf(var1));
   }

   public final TypeAttributes add(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "other");
      if (this.isEmpty() && var1.isEmpty()) {
         var1 = this;
      } else {
         List var4 = (List)(new ArrayList());

         TypeAttribute var3;
         for(Iterator var5 = Companion.getIndices().iterator(); var5.hasNext(); kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull((Collection)var4, var3)) {
            int var2 = ((Number)var5.next()).intValue();
            var3 = (TypeAttribute)this.getArrayMap().get(var2);
            TypeAttribute var6 = (TypeAttribute)var1.getArrayMap().get(var2);
            if (var3 == null) {
               if (var6 != null) {
                  var3 = var6.add(var3);
               } else {
                  var3 = null;
               }
            } else {
               var3 = var3.add(var6);
            }
         }

         var1 = Companion.create(var4);
      }

      return var1;
   }

   public final boolean contains(TypeAttribute<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "attribute");
      int var2 = Companion.getId(var1.getKey());
      boolean var3;
      if (this.getArrayMap().get(var2) != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   protected TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> getTypeRegistry() {
      return (TypeRegistry)Companion;
   }

   public final TypeAttributes intersect(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "other");
      if (this.isEmpty() && var1.isEmpty()) {
         var1 = this;
      } else {
         List var5 = (List)(new ArrayList());

         TypeAttribute var3;
         for(Iterator var4 = Companion.getIndices().iterator(); var4.hasNext(); kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull((Collection)var5, var3)) {
            int var2 = ((Number)var4.next()).intValue();
            var3 = (TypeAttribute)this.getArrayMap().get(var2);
            TypeAttribute var6 = (TypeAttribute)var1.getArrayMap().get(var2);
            if (var3 == null) {
               if (var6 != null) {
                  var3 = var6.intersect(var3);
               } else {
                  var3 = null;
               }
            } else {
               var3 = var3.intersect(var6);
            }
         }

         var1 = Companion.create(var5);
      }

      return var1;
   }

   public final TypeAttributes plus(TypeAttribute<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "attribute");
      if (this.contains(var1)) {
         return this;
      } else if (this.isEmpty()) {
         return new TypeAttributes(var1);
      } else {
         List var2 = CollectionsKt.plus((Collection)CollectionsKt.toList((Iterable)this), var1);
         return Companion.create(var2);
      }
   }

   public final TypeAttributes remove(TypeAttribute<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "attribute");
      if (this.isEmpty()) {
         return this;
      } else {
         Iterable var3 = (Iterable)this.getArrayMap();
         Collection var2 = (Collection)(new ArrayList());
         Iterator var4 = var3.iterator();

         while(var4.hasNext()) {
            Object var6 = var4.next();
            if (Intrinsics.areEqual((TypeAttribute)var6, var1) ^ true) {
               var2.add(var6);
            }
         }

         List var5 = (List)var2;
         if (var5.size() == this.getArrayMap().getSize()) {
            return this;
         } else {
            return Companion.create(var5);
         }
      }
   }

   public static final class Companion extends TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final TypeAttributes create(List<? extends TypeAttribute<?>> var1) {
         Intrinsics.checkNotNullParameter(var1, "attributes");
         TypeAttributes var2;
         if (var1.isEmpty()) {
            var2 = this.getEmpty();
         } else {
            var2 = new TypeAttributes(var1, (DefaultConstructorMarker)null);
         }

         return var2;
      }

      public <T extends TypeAttribute<?>> int customComputeIfAbsent(ConcurrentHashMap<KClass<? extends TypeAttribute<?>>, Integer> var1, KClass<T> var2, Function1<? super KClass<? extends TypeAttribute<?>>, Integer> var3) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "kClass");
         Intrinsics.checkNotNullParameter(var3, "compute");
         Integer var5 = (Integer)var1.get(var2);
         int var4;
         if (var5 == null) {
            synchronized(var1){}

            Throwable var10000;
            label148: {
               Integer var6;
               boolean var10001;
               try {
                  var6 = (Integer)var1.get(var2);
               } catch (Throwable var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label148;
               }

               var5 = var6;
               if (var6 == null) {
                  try {
                     Object var20 = var3.invoke(var2);
                     var1.putIfAbsent(var2, ((Number)var20).intValue());
                     var5 = (Integer)var20;
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label148;
                  }
               }

               label133:
               try {
                  Intrinsics.checkNotNullExpressionValue(var5, "this[kClass] ?: compute(…putIfAbsent(kClass, it) }");
                  var4 = ((Number)var5).intValue();
                  return var4;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label133;
               }
            }

            Throwable var19 = var10000;
            throw var19;
         } else {
            var4 = var5;
            return var4;
         }
      }

      public final TypeAttributes getEmpty() {
         return TypeAttributes.Empty;
      }
   }
}
