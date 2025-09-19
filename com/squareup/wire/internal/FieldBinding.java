package com.squareup.wire.internal;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0002*\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00042\u00020\u0005B%\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0000¢\u0006\u0002\b+J\u0018\u0010,\u001a\u0004\u0018\u00010\u00052\u0006\u0010-\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010.J\u001c\u0010/\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\"\u001a\u00020\u0010H\u0002J(\u00100\u001a\u00020\u00132\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\"\u001a\u00020\u00102\n\u00101\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0019\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u00103\u001a\u00028\u0001H\u0000¢\u0006\u0004\b4\u00105J\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u000eJ\u001d\u00106\u001a\u0002072\u0006\u00103\u001a\u00028\u00012\b\u00108\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00109J\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\u000eJ\u001f\u00108\u001a\u0002072\u0006\u00103\u001a\u00028\u00012\u0006\u00108\u001a\u00020\u0005H\u0000¢\u0006\u0004\b:\u00109R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010$\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0014\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006;"},
   d2 = {"Lcom/squareup/wire/internal/FieldBinding;", "M", "Lcom/squareup/wire/Message;", "B", "Lcom/squareup/wire/Message$Builder;", "", "wireField", "Lcom/squareup/wire/WireField;", "messageField", "Ljava/lang/reflect/Field;", "builderType", "Ljava/lang/Class;", "(Lcom/squareup/wire/WireField;Ljava/lang/reflect/Field;Ljava/lang/Class;)V", "adapter", "Lcom/squareup/wire/ProtoAdapter;", "adapterString", "", "builderField", "builderMethod", "Ljava/lang/reflect/Method;", "declaredName", "getDeclaredName", "()Ljava/lang/String;", "isMap", "", "()Z", "jsonName", "getJsonName", "keyAdapter", "keyAdapterString", "label", "Lcom/squareup/wire/WireField$Label;", "getLabel", "()Lcom/squareup/wire/WireField$Label;", "name", "getName", "redacted", "getRedacted", "singleAdapter", "tag", "", "getTag", "()I", "adapter$wire_runtime", "get", "message", "(Lcom/squareup/wire/Message;)Ljava/lang/Object;", "getBuilderField", "getBuilderMethod", "type", "getFromBuilder", "builder", "getFromBuilder$wire_runtime", "(Lcom/squareup/wire/Message$Builder;)Ljava/lang/Object;", "set", "", "value", "(Lcom/squareup/wire/Message$Builder;Ljava/lang/Object;)V", "value$wire_runtime", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class FieldBinding<M extends Message<M, B>, B extends Message.Builder<M, B>> {
   private ProtoAdapter<Object> adapter;
   private final String adapterString;
   private final Field builderField;
   private final Method builderMethod;
   private final String declaredName;
   private final String jsonName;
   private ProtoAdapter<?> keyAdapter;
   private final String keyAdapterString;
   private final WireField.Label label;
   private final Field messageField;
   private final String name;
   private final boolean redacted;
   private ProtoAdapter<?> singleAdapter;
   private final int tag;

   public FieldBinding(WireField var1, Field var2, Class<B> var3) {
      Intrinsics.checkNotNullParameter(var1, "wireField");
      Intrinsics.checkNotNullParameter(var2, "messageField");
      Intrinsics.checkNotNullParameter(var3, "builderType");
      super();
      this.messageField = var2;
      this.label = var1.label();
      String var7 = var2.getName();
      Intrinsics.checkNotNullExpressionValue(var7, "messageField.name");
      this.name = var7;
      int var4 = ((CharSequence)var1.declaredName()).length();
      boolean var5 = true;
      boolean var9;
      if (var4 == 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      String var6;
      if (var9) {
         var6 = var2.getName();
         Intrinsics.checkNotNullExpressionValue(var6, "messageField.name");
      } else {
         var6 = var1.declaredName();
      }

      this.declaredName = var6;
      if (((CharSequence)var1.jsonName()).length() == 0) {
         var9 = var5;
      } else {
         var9 = false;
      }

      if (!var9) {
         var6 = var1.jsonName();
      }

      this.jsonName = var6;
      this.tag = var1.tag();
      this.keyAdapterString = var1.keyAdapter();
      this.adapterString = var1.adapter();
      this.redacted = var1.redacted();
      this.builderField = this.getBuilderField(var3, var7);
      Class var8 = var2.getType();
      Intrinsics.checkNotNullExpressionValue(var8, "messageField.type");
      this.builderMethod = this.getBuilderMethod(var3, var7, var8);
   }

   private final Field getBuilderField(Class<?> var1, String var2) {
      try {
         Field var5 = var1.getField(var2);
         Intrinsics.checkNotNullExpressionValue(var5, "builderType.getField(name)");
         return var5;
      } catch (NoSuchFieldException var4) {
         StringBuilder var3 = new StringBuilder();
         var3.append("No builder field ");
         var3.append(var1.getName());
         var3.append('.');
         var3.append(var2);
         throw (Throwable)(new AssertionError(var3.toString()));
      }
   }

   private final Method getBuilderMethod(Class<?> var1, String var2, Class<?> var3) {
      try {
         Method var6 = var1.getMethod(var2, var3);
         Intrinsics.checkNotNullExpressionValue(var6, "builderType.getMethod(name, type)");
         return var6;
      } catch (NoSuchMethodException var5) {
         StringBuilder var4 = new StringBuilder();
         var4.append("No builder method ");
         var4.append(var1.getName());
         var4.append('.');
         var4.append(var2);
         var4.append('(');
         var4.append(var3.getName());
         var4.append(')');
         throw (Throwable)(new AssertionError(var4.toString()));
      }
   }

   public final ProtoAdapter<Object> adapter$wire_runtime() {
      ProtoAdapter var1 = this.adapter;
      if (var1 != null) {
         return var1;
      } else if (this.isMap()) {
         var1 = this.keyAdapter();
         Objects.requireNonNull(var1, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
         ProtoAdapter var2 = this.singleAdapter();
         Objects.requireNonNull(var2, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
         var1 = ProtoAdapter.Companion.newMapAdapter(var1, var2);
         Objects.requireNonNull(var1, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
         this.adapter = var1;
         return var1;
      } else {
         var1 = this.singleAdapter().withLabel$wire_runtime(this.label);
         Objects.requireNonNull(var1, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
         this.adapter = var1;
         return var1;
      }
   }

   public final Object get(M var1) {
      Intrinsics.checkNotNullParameter(var1, "message");
      return this.messageField.get(var1);
   }

   public final String getDeclaredName() {
      return this.declaredName;
   }

   public final Object getFromBuilder$wire_runtime(B var1) {
      Intrinsics.checkNotNullParameter(var1, "builder");
      return this.builderField.get(var1);
   }

   public final String getJsonName() {
      return this.jsonName;
   }

   public final WireField.Label getLabel() {
      return this.label;
   }

   public final String getName() {
      return this.name;
   }

   public final boolean getRedacted() {
      return this.redacted;
   }

   public final int getTag() {
      return this.tag;
   }

   public final boolean isMap() {
      boolean var1;
      if (((CharSequence)this.keyAdapterString).length() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final ProtoAdapter<?> keyAdapter() {
      ProtoAdapter var1 = this.keyAdapter;
      if (var1 == null) {
         var1 = ProtoAdapter.Companion.get(this.keyAdapterString);
         this.keyAdapter = var1;
      }

      return var1;
   }

   public final void set(B var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "builder");
      if (this.label.isOneOf()) {
         this.builderMethod.invoke(var1, var2);
      } else {
         this.builderField.set(var1, var2);
      }

   }

   public final ProtoAdapter<?> singleAdapter() {
      ProtoAdapter var1 = this.singleAdapter;
      if (var1 == null) {
         var1 = ProtoAdapter.Companion.get(this.adapterString);
         this.singleAdapter = var1;
      }

      return var1;
   }

   public final void value$wire_runtime(B var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "builder");
      Intrinsics.checkNotNullParameter(var2, "value");
      boolean var4 = this.label.isRepeated();
      Object var6 = null;
      List var5 = null;
      Class var7;
      StringBuilder var8;
      if (var4) {
         var6 = this.getFromBuilder$wire_runtime(var1);
         if (TypeIntrinsics.isMutableList(var6)) {
            Objects.requireNonNull(var6, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
            TypeIntrinsics.asMutableList(var6).add(var2);
         } else {
            if (!(var6 instanceof List)) {
               var7 = var5;
               if (var6 != null) {
                  var7 = var6.getClass();
               }

               var8 = new StringBuilder();
               var8.append("Expected a list type, got ");
               var8.append(var7);
               var8.append('.');
               throw (Throwable)(new ClassCastException(var8.toString()));
            }

            var5 = CollectionsKt.toMutableList((Collection)var6);
            var5.add(var2);
            this.set(var1, var5);
         }
      } else {
         boolean var3;
         if (((CharSequence)this.keyAdapterString).length() > 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            Object var9 = this.getFromBuilder$wire_runtime(var1);
            if (TypeIntrinsics.isMutableMap(var9)) {
               ((Map)var9).putAll((Map)var2);
            } else {
               if (!(var9 instanceof Map)) {
                  var7 = (Class)var6;
                  if (var9 != null) {
                     var7 = var9.getClass();
                  }

                  var8 = new StringBuilder();
                  var8.append("Expected a map type, got ");
                  var8.append(var7);
                  var8.append('.');
                  throw (Throwable)(new ClassCastException(var8.toString()));
               }

               Map var10 = MapsKt.toMutableMap((Map)var9);
               var10.putAll((Map)var2);
               this.set(var1, var10);
            }
         } else {
            this.set(var1, var2);
         }
      }

   }
}
