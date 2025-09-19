package com.tpln.core.utils.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u000eB\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/tpln/core/utils/gson/GsonTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "read", "jsonReader", "Lcom/google/gson/stream/JsonReader;", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class GsonTypeAdapter extends TypeAdapter<Object> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final TypeAdapterFactory FACTORY = (TypeAdapterFactory)(new TypeAdapterFactory() {
      public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
         Intrinsics.checkNotNullParameter(var1, "gson");
         Intrinsics.checkNotNullParameter(var2, "type");
         TypeAdapter var3;
         if (Intrinsics.areEqual(var2.getRawType(), Object.class)) {
            var3 = (TypeAdapter)(new GsonTypeAdapter(var1));
         } else {
            var3 = null;
         }

         return var3;
      }
   });
   private final Gson gson;

   public GsonTypeAdapter(Gson var1) {
      Intrinsics.checkNotNullParameter(var1, "gson");
      super();
      this.gson = var1;
   }

   public Object read(JsonReader var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "jsonReader");
      JsonToken var3 = var1.peek();
      int var2;
      if (var3 == null) {
         var2 = -1;
      } else {
         var2 = GsonTypeAdapter.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      }

      var3 = null;
      Object var6;
      switch (var2) {
         case 1:
            List var9 = (List)(new ArrayList());
            var1.beginArray();

            while(var1.hasNext()) {
               var9.add(this.read(var1));
            }

            var1.endArray();
            var6 = var9;
            break;
         case 2:
            Map var8 = (Map)(new LinkedTreeMap());
            var1.beginObject();

            while(var1.hasNext()) {
               String var4 = var1.nextName();
               Intrinsics.checkNotNullExpressionValue(var4, "jsonReader.nextName()");
               var8.put(var4, this.read(var1));
            }

            var1.endObject();
            var6 = var8;
            break;
         case 3:
            var6 = var1.nextString();
            break;
         case 4:
            String var7 = var1.nextString();
            Intrinsics.checkNotNullExpressionValue(var7, "s");
            if (StringsKt.contains$default((CharSequence)var7, (CharSequence)".", false, 2, (Object)null)) {
               var6 = Double.valueOf(var7);
            } else {
               try {
                  var6 = Integer.valueOf(var7);
               } catch (Exception var5) {
                  var6 = Long.valueOf(var7);
               }
            }
            break;
         case 5:
            var6 = var1.nextBoolean();
            break;
         case 6:
            var1.nextNull();
            var6 = var3;
            break;
         default:
            throw new IllegalStateException();
      }

      return var6;
   }

   public void write(JsonWriter var1, Object var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "out");
      if (var2 == null) {
         var1.nullValue();
      } else {
         TypeAdapter var3 = this.gson.getAdapter(var2.getClass());
         Objects.requireNonNull(var3, "null cannot be cast to non-null type com.google.gson.TypeAdapter<kotlin.Any>");
         if (var3 instanceof ObjectTypeAdapter) {
            var1.beginObject();
            var1.endObject();
         } else {
            var3.write(var1, var2);
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
      d2 = {"Lcom/tpln/core/utils/gson/GsonTypeAdapter$Companion;", "", "()V", "FACTORY", "Lcom/google/gson/TypeAdapterFactory;", "getFACTORY", "()Lcom/google/gson/TypeAdapterFactory;", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final TypeAdapterFactory getFACTORY() {
         return GsonTypeAdapter.FACTORY;
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[JsonToken.values().length];
         var0[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
         var0[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
         var0[JsonToken.STRING.ordinal()] = 3;
         var0[JsonToken.NUMBER.ordinal()] = 4;
         var0[JsonToken.BOOLEAN.ordinal()] = 5;
         var0[JsonToken.NULL.ordinal()] = 6;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
