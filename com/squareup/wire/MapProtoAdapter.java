package com.squareup.wire;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00040\u0003B#\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0002\u0010\u0007J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016J.\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016J\u001c\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016J&\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016J(\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/squareup/wire/MapProtoAdapter;", "K", "V", "Lcom/squareup/wire/ProtoAdapter;", "", "keyAdapter", "valueAdapter", "(Lcom/squareup/wire/ProtoAdapter;Lcom/squareup/wire/ProtoAdapter;)V", "entryAdapter", "Lcom/squareup/wire/MapEntryProtoAdapter;", "decode", "reader", "Lcom/squareup/wire/ProtoReader;", "encode", "", "writer", "Lcom/squareup/wire/ProtoWriter;", "value", "encodeWithTag", "tag", "", "encodedSize", "encodedSizeWithTag", "redact", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class MapProtoAdapter<K, V> extends ProtoAdapter<Map<K, ? extends V>> {
   private final MapEntryProtoAdapter<K, V> entryAdapter;

   public MapProtoAdapter(ProtoAdapter<K> var1, ProtoAdapter<V> var2) {
      Intrinsics.checkNotNullParameter(var1, "keyAdapter");
      Intrinsics.checkNotNullParameter(var2, "valueAdapter");
      super(FieldEncoding.LENGTH_DELIMITED, (KClass)Reflection.getOrCreateKotlinClass(Map.class), (String)null, var2.getSyntax(), MapsKt.emptyMap());
      this.entryAdapter = new MapEntryProtoAdapter(var1, var2);
   }

   public Map<K, V> decode(ProtoReader var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "reader");
      long var4 = var1.beginMessage();
      Object var7 = null;
      Object var6 = null;

      while(true) {
         int var2 = var1.nextTag();
         boolean var3 = true;
         if (var2 == -1) {
            var1.endMessageAndGetUnknownFields(var4);
            boolean var8;
            if (var7 != null) {
               var8 = true;
            } else {
               var8 = false;
            }

            if (var8) {
               if (var6 != null) {
                  var8 = var3;
               } else {
                  var8 = false;
               }

               if (var8) {
                  return MapsKt.mapOf(TuplesKt.to(var7, var6));
               }

               throw (Throwable)(new IllegalStateException("Map entry with null value".toString()));
            }

            throw (Throwable)(new IllegalStateException("Map entry with null key".toString()));
         }

         if (var2 != 1) {
            if (var2 == 2) {
               var6 = this.entryAdapter.getValueAdapter$wire_runtime().decode(var1);
            }
         } else {
            var7 = this.entryAdapter.getKeyAdapter$wire_runtime().decode(var1);
         }
      }
   }

   public void encode(ProtoWriter var1, Map<K, ? extends V> var2) {
      Intrinsics.checkNotNullParameter(var1, "writer");
      Intrinsics.checkNotNullParameter(var2, "value");
      throw (Throwable)(new UnsupportedOperationException("Repeated values can only be encoded with a tag."));
   }

   public void encodeWithTag(ProtoWriter var1, int var2, Map<K, ? extends V> var3) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "writer");
      if (var3 != null) {
         Iterator var4 = var3.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var5 = (Map.Entry)var4.next();
            this.entryAdapter.encodeWithTag(var1, var2, var5);
         }

      }
   }

   public int encodedSize(Map<K, ? extends V> var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      throw (Throwable)(new UnsupportedOperationException("Repeated values can only be sized with a tag."));
   }

   public int encodedSizeWithTag(int var1, Map<K, ? extends V> var2) {
      int var3 = 0;
      if (var2 == null) {
         return 0;
      } else {
         Map.Entry var5;
         for(Iterator var4 = var2.entrySet().iterator(); var4.hasNext(); var3 += this.entryAdapter.encodedSizeWithTag(var1, var5)) {
            var5 = (Map.Entry)var4.next();
         }

         return var3;
      }
   }

   public Map<K, V> redact(Map<K, ? extends V> var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      return MapsKt.emptyMap();
   }
}
