package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

abstract class CollectionJsonAdapter<C extends Collection<T>, T> extends JsonAdapter<C> {
   public static final JsonAdapter.Factory FACTORY = new JsonAdapter.Factory() {
      @Nullable
      public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
         Class var4 = Types.getRawType(var1);
         if (!var2.isEmpty()) {
            return null;
         } else if (var4 != List.class && var4 != Collection.class) {
            return var4 == Set.class ? CollectionJsonAdapter.newLinkedHashSetAdapter(var1, var3).nullSafe() : null;
         } else {
            return CollectionJsonAdapter.newArrayListAdapter(var1, var3).nullSafe();
         }
      }
   };
   private final JsonAdapter<T> elementAdapter;

   private CollectionJsonAdapter(JsonAdapter<T> var1) {
      this.elementAdapter = var1;
   }

   // $FF: synthetic method
   CollectionJsonAdapter(JsonAdapter var1, Object var2) {
      this(var1);
   }

   static <T> JsonAdapter<Collection<T>> newArrayListAdapter(Type var0, Moshi var1) {
      return new CollectionJsonAdapter<Collection<T>, T>(var1.adapter(Types.collectionElementType(var0, Collection.class))) {
         Collection<T> newCollection() {
            return new ArrayList();
         }
      };
   }

   static <T> JsonAdapter<Set<T>> newLinkedHashSetAdapter(Type var0, Moshi var1) {
      return new CollectionJsonAdapter<Set<T>, T>(var1.adapter(Types.collectionElementType(var0, Collection.class))) {
         Set<T> newCollection() {
            return new LinkedHashSet();
         }
      };
   }

   public C fromJson(JsonReader var1) throws IOException {
      Collection var2 = this.newCollection();
      var1.beginArray();

      while(var1.hasNext()) {
         var2.add(this.elementAdapter.fromJson(var1));
      }

      var1.endArray();
      return var2;
   }

   abstract C newCollection();

   public void toJson(JsonWriter var1, C var2) throws IOException {
      var1.beginArray();
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var3 = var4.next();
         this.elementAdapter.toJson(var1, var3);
      }

      var1.endArray();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.elementAdapter);
      var1.append(".collection()");
      return var1.toString();
   }
}
