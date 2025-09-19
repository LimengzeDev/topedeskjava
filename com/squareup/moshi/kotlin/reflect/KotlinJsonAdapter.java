package com.squareup.moshi.kotlin.reflect;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.AbstractMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty1;

@Metadata(
   bv = {1, 0, 2},
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\u001e\u001fB9\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u001c\u0010\u0005\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016R'\u0010\u0005\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "},
   d2 = {"Lcom/squareup/moshi/kotlin/reflect/KotlinJsonAdapter;", "T", "Lcom/squareup/moshi/JsonAdapter;", "constructor", "Lkotlin/reflect/KFunction;", "bindings", "", "Lcom/squareup/moshi/kotlin/reflect/KotlinJsonAdapter$Binding;", "", "options", "Lcom/squareup/moshi/JsonReader$Options;", "(Lkotlin/reflect/KFunction;Ljava/util/List;Lcom/squareup/moshi/JsonReader$Options;)V", "getBindings", "()Ljava/util/List;", "getConstructor", "()Lkotlin/reflect/KFunction;", "getOptions", "()Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "(Lcom/squareup/moshi/JsonReader;)Ljava/lang/Object;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value", "(Lcom/squareup/moshi/JsonWriter;Ljava/lang/Object;)V", "toString", "", "Binding", "IndexedParameterMap", "moshi-kotlin"},
   k = 1,
   mv = {1, 1, 11}
)
public final class KotlinJsonAdapter<T> extends JsonAdapter<T> {
   private final List<Binding<T, Object>> bindings;
   private final KFunction<T> constructor;
   private final JsonReader.Options options;

   public KotlinJsonAdapter(KFunction<? extends T> var1, List<Binding<T, Object>> var2, JsonReader.Options var3) {
      Intrinsics.checkParameterIsNotNull(var1, "constructor");
      Intrinsics.checkParameterIsNotNull(var2, "bindings");
      Intrinsics.checkParameterIsNotNull(var3, "options");
      super();
      this.constructor = var1;
      this.bindings = var2;
      this.options = var3;
   }

   public T fromJson(JsonReader var1) {
      Intrinsics.checkParameterIsNotNull(var1, "reader");
      int var3 = this.constructor.getParameters().size();
      int var5 = this.bindings.size();
      Object[] var8 = new Object[var5];
      int var4 = 0;

      int var2;
      for(var2 = 0; var2 < var5; ++var2) {
         var8[var2] = KotlinJsonAdapterKt.access$getABSENT_VALUE$p();
      }

      var1.beginObject();

      while(true) {
         boolean var6 = var1.hasNext();
         Binding var7 = null;
         StringBuilder var10;
         if (!var6) {
            var1.endObject();

            for(var2 = var4; var2 < var3; ++var2) {
               if (var8[var2] == KotlinJsonAdapterKt.access$getABSENT_VALUE$p() && !((KParameter)this.constructor.getParameters().get(var2)).isOptional()) {
                  if (!((KParameter)this.constructor.getParameters().get(var2)).getType().isMarkedNullable()) {
                     var10 = new StringBuilder();
                     var10.append("Required value '");
                     var10.append(((KParameter)this.constructor.getParameters().get(var2)).getName());
                     var10.append("' missing at ");
                     var10.append(var1.getPath());
                     throw (Throwable)(new JsonDataException(var10.toString()));
                  }

                  var8[var2] = null;
               }
            }

            Object var9 = this.constructor.callBy((Map)(new IndexedParameterMap(this.constructor.getParameters(), var8)));
            var4 = this.bindings.size();

            for(var2 = var3; var2 < var4; ++var2) {
               Object var12 = this.bindings.get(var2);
               if (var12 == null) {
                  Intrinsics.throwNpe();
               }

               ((Binding)var12).set(var9, var8[var2]);
            }

            return var9;
         }

         var2 = var1.selectName(this.options);
         if (var2 != -1) {
            var7 = (Binding)this.bindings.get(var2);
         }

         if (var7 == null) {
            var1.skipName();
            var1.skipValue();
         } else {
            if (var8[var2] != KotlinJsonAdapterKt.access$getABSENT_VALUE$p()) {
               var10 = new StringBuilder();
               var10.append("Multiple values for '");
               var10.append(((KParameter)this.constructor.getParameters().get(var2)).getName());
               var10.append("' at ");
               var10.append(var1.getPath());
               throw (Throwable)(new JsonDataException(var10.toString()));
            }

            var8[var2] = var7.getAdapter().fromJson(var1);
            if (var8[var2] == null && !var7.getProperty().getReturnType().isMarkedNullable()) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Non-null value '");
               var11.append(var7.getProperty().getName());
               var11.append("' was null at ");
               var11.append(var1.getPath());
               throw (Throwable)(new JsonDataException(var11.toString()));
            }
         }
      }
   }

   public final List<Binding<T, Object>> getBindings() {
      return this.bindings;
   }

   public final KFunction<T> getConstructor() {
      return this.constructor;
   }

   public final JsonReader.Options getOptions() {
      return this.options;
   }

   public void toJson(JsonWriter var1, T var2) {
      Intrinsics.checkParameterIsNotNull(var1, "writer");
      if (var2 != null) {
         var1.beginObject();
         Iterator var4 = this.bindings.iterator();

         while(var4.hasNext()) {
            Binding var3 = (Binding)var4.next();
            if (var3 != null) {
               var1.name(var3.getName());
               var3.getAdapter().toJson(var1, var3.get(var2));
            }
         }

         var1.endObject();
      } else {
         throw (Throwable)(new NullPointerException("value == null"));
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("KotlinJsonAdapter(");
      var1.append(this.constructor.getReturnType());
      var1.append(')');
      return var1.toString();
   }

   @Metadata(
      bv = {1, 0, 2},
      d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\u00020\u0003B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\tHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003JQ\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\u0013\u0010\u001d\u001a\u00028\u00022\u0006\u0010\u001e\u001a\u00028\u0001¢\u0006\u0002\u0010\u001fJ\t\u0010 \u001a\u00020!HÖ\u0001J\u001b\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00028\u0002¢\u0006\u0002\u0010%J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"},
      d2 = {"Lcom/squareup/moshi/kotlin/reflect/KotlinJsonAdapter$Binding;", "K", "P", "", "name", "", "adapter", "Lcom/squareup/moshi/JsonAdapter;", "property", "Lkotlin/reflect/KProperty1;", "parameter", "Lkotlin/reflect/KParameter;", "(Ljava/lang/String;Lcom/squareup/moshi/JsonAdapter;Lkotlin/reflect/KProperty1;Lkotlin/reflect/KParameter;)V", "getAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "getName", "()Ljava/lang/String;", "getParameter", "()Lkotlin/reflect/KParameter;", "getProperty", "()Lkotlin/reflect/KProperty1;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "get", "value", "(Ljava/lang/Object;)Ljava/lang/Object;", "hashCode", "", "set", "", "result", "(Ljava/lang/Object;Ljava/lang/Object;)V", "toString", "moshi-kotlin"},
      k = 1,
      mv = {1, 1, 11}
   )
   public static final class Binding<K, P> {
      private final JsonAdapter<P> adapter;
      private final String name;
      private final KParameter parameter;
      private final KProperty1<K, P> property;

      public Binding(String var1, JsonAdapter<P> var2, KProperty1<K, ? extends P> var3, KParameter var4) {
         Intrinsics.checkParameterIsNotNull(var1, "name");
         Intrinsics.checkParameterIsNotNull(var2, "adapter");
         Intrinsics.checkParameterIsNotNull(var3, "property");
         super();
         this.name = var1;
         this.adapter = var2;
         this.property = var3;
         this.parameter = var4;
      }

      public final String component1() {
         return this.name;
      }

      public final JsonAdapter<P> component2() {
         return this.adapter;
      }

      public final KProperty1<K, P> component3() {
         return this.property;
      }

      public final KParameter component4() {
         return this.parameter;
      }

      public final Binding<K, P> copy(String var1, JsonAdapter<P> var2, KProperty1<K, ? extends P> var3, KParameter var4) {
         Intrinsics.checkParameterIsNotNull(var1, "name");
         Intrinsics.checkParameterIsNotNull(var2, "adapter");
         Intrinsics.checkParameterIsNotNull(var3, "property");
         return new Binding(var1, var2, var3, var4);
      }

      public boolean equals(Object var1) {
         if (this != var1) {
            if (!(var1 instanceof Binding)) {
               return false;
            }

            Binding var2 = (Binding)var1;
            if (!Intrinsics.areEqual(this.name, var2.name) || !Intrinsics.areEqual(this.adapter, var2.adapter) || !Intrinsics.areEqual(this.property, var2.property) || !Intrinsics.areEqual(this.parameter, var2.parameter)) {
               return false;
            }
         }

         return true;
      }

      public final P get(K var1) {
         return this.property.get(var1);
      }

      public final JsonAdapter<P> getAdapter() {
         return this.adapter;
      }

      public final String getName() {
         return this.name;
      }

      public final KParameter getParameter() {
         return this.parameter;
      }

      public final KProperty1<K, P> getProperty() {
         return this.property;
      }

      public int hashCode() {
         String var5 = this.name;
         int var4 = 0;
         int var1;
         if (var5 != null) {
            var1 = var5.hashCode();
         } else {
            var1 = 0;
         }

         JsonAdapter var6 = this.adapter;
         int var2;
         if (var6 != null) {
            var2 = var6.hashCode();
         } else {
            var2 = 0;
         }

         KProperty1 var7 = this.property;
         int var3;
         if (var7 != null) {
            var3 = var7.hashCode();
         } else {
            var3 = 0;
         }

         KParameter var8 = this.parameter;
         if (var8 != null) {
            var4 = var8.hashCode();
         }

         return ((var1 * 31 + var2) * 31 + var3) * 31 + var4;
      }

      public final void set(K var1, P var2) {
         if (var2 != KotlinJsonAdapterKt.access$getABSENT_VALUE$p()) {
            KProperty1 var3 = this.property;
            if (var3 == null) {
               throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.KMutableProperty1<K, P>");
            }

            ((KMutableProperty1)var3).set(var1, var2);
         }

      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Binding(name=");
         var1.append(this.name);
         var1.append(", adapter=");
         var1.append(this.adapter);
         var1.append(", property=");
         var1.append(this.property);
         var1.append(", parameter=");
         var1.append(this.parameter);
         var1.append(")");
         return var1.toString();
      }
   }

   @Metadata(
      bv = {1, 0, 2},
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0002R(\u0010\t\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"},
      d2 = {"Lcom/squareup/moshi/kotlin/reflect/KotlinJsonAdapter$IndexedParameterMap;", "Lkotlin/collections/AbstractMap;", "Lkotlin/reflect/KParameter;", "", "parameterKeys", "", "parameterValues", "", "(Ljava/util/List;[Ljava/lang/Object;)V", "entries", "", "", "getEntries", "()Ljava/util/Set;", "getParameterKeys", "()Ljava/util/List;", "getParameterValues", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "containsKey", "", "key", "get", "moshi-kotlin"},
      k = 1,
      mv = {1, 1, 11}
   )
   public static final class IndexedParameterMap extends AbstractMap<KParameter, Object> {
      private final List<KParameter> parameterKeys;
      private final Object[] parameterValues;

      public IndexedParameterMap(List<? extends KParameter> var1, Object[] var2) {
         Intrinsics.checkParameterIsNotNull(var1, "parameterKeys");
         Intrinsics.checkParameterIsNotNull(var2, "parameterValues");
         super();
         this.parameterKeys = var1;
         this.parameterValues = var2;
      }

      public boolean containsKey(KParameter var1) {
         Intrinsics.checkParameterIsNotNull(var1, "key");
         boolean var2;
         if (this.parameterValues[var1.getIndex()] != KotlinJsonAdapterKt.access$getABSENT_VALUE$p()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public Object get(KParameter var1) {
         Intrinsics.checkParameterIsNotNull(var1, "key");
         Object var2 = this.parameterValues[var1.getIndex()];
         if (var2 == KotlinJsonAdapterKt.access$getABSENT_VALUE$p()) {
            var2 = null;
         }

         return var2;
      }

      public Set<Map.Entry<KParameter, Object>> getEntries() {
         Iterable var3 = (Iterable)this.parameterKeys;
         Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var6 = var3.iterator();

         for(int var1 = 0; var6.hasNext(); ++var1) {
            var2.add(new java.util.AbstractMap.SimpleEntry((KParameter)var6.next(), this.parameterValues[var1]));
         }

         var3 = (Iterable)((List)var2);
         var2 = (Collection)(new LinkedHashSet());
         var6 = var3.iterator();

         while(var6.hasNext()) {
            Object var4 = var6.next();
            boolean var5;
            if (((java.util.AbstractMap.SimpleEntry)var4).getValue() != KotlinJsonAdapterKt.access$getABSENT_VALUE$p()) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var5) {
               var2.add(var4);
            }
         }

         return (Set)var2;
      }

      public final List<KParameter> getParameterKeys() {
         return this.parameterKeys;
      }

      public final Object[] getParameterValues() {
         return this.parameterValues;
      }
   }
}
