package com.squareup.wire.internal;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 C*\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0002*\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005:\u0001CBS\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u0015\u0010\u001f\u001a\u00028\u00002\u0006\u0010 \u001a\u00020!H\u0016¢\u0006\u0002\u0010\"J\u001d\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010(J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0096\u0002J\b\u0010/\u001a\u00020\u000bH\u0016J9\u00100\u001a\b\u0012\u0004\u0012\u0002H10\u001a\"\u0004\b\u0002\u00102\"\u0004\b\u0003\u001012\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u0002H2\u0012\u0004\u0012\u0002H1042\u0006\u00105\u001a\u0002H2¢\u0006\u0002\u00106J\u000b\u00107\u001a\u00028\u0001¢\u0006\u0002\u00108J\u0015\u00109\u001a\u00028\u00002\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010:J\u0015\u0010;\u001a\u00020\u000e2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010<JK\u0010=\u001a\u00020$\"\u0004\b\u0002\u001012\b\u0010>\u001a\u0004\u0018\u00018\u00002\f\u00100\u001a\b\u0012\u0004\u0012\u0002H10\u001a2 \u0010?\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0004\u0012\u0002H1\u0012\u0004\u0012\u00020$0@¢\u0006\u0002\u0010AJ\u0018\u0010B\u001a\u00020,*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fH\u0002R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R%\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\u0015¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"},
   d2 = {"Lcom/squareup/wire/internal/RuntimeMessageAdapter;", "M", "Lcom/squareup/wire/Message;", "B", "Lcom/squareup/wire/Message$Builder;", "Lcom/squareup/wire/ProtoAdapter;", "messageType", "Ljava/lang/Class;", "builderType", "fieldBindings", "", "", "Lcom/squareup/wire/internal/FieldBinding;", "typeUrl", "", "syntax", "Lcom/squareup/wire/Syntax;", "(Ljava/lang/Class;Ljava/lang/Class;Ljava/util/Map;Ljava/lang/String;Lcom/squareup/wire/Syntax;)V", "getFieldBindings", "()Ljava/util/Map;", "fieldBindingsArray", "", "getFieldBindingsArray", "()[Lcom/squareup/wire/internal/FieldBinding;", "[Lcom/squareup/wire/internal/FieldBinding;", "jsonAlternateNames", "", "getJsonAlternateNames", "()Ljava/util/List;", "jsonNames", "getJsonNames", "decode", "reader", "Lcom/squareup/wire/ProtoReader;", "(Lcom/squareup/wire/ProtoReader;)Lcom/squareup/wire/Message;", "encode", "", "writer", "Lcom/squareup/wire/ProtoWriter;", "value", "(Lcom/squareup/wire/ProtoWriter;Lcom/squareup/wire/Message;)V", "encodedSize", "(Lcom/squareup/wire/Message;)I", "equals", "", "other", "", "hashCode", "jsonAdapters", "A", "F", "jsonIntegration", "Lcom/squareup/wire/internal/JsonIntegration;", "framework", "(Lcom/squareup/wire/internal/JsonIntegration;Ljava/lang/Object;)Ljava/util/List;", "newBuilder", "()Lcom/squareup/wire/Message$Builder;", "redact", "(Lcom/squareup/wire/Message;)Lcom/squareup/wire/Message;", "toString", "(Lcom/squareup/wire/Message;)Ljava/lang/String;", "writeAllFields", "message", "encodeValue", "Lkotlin/Function3;", "(Lcom/squareup/wire/Message;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "omitIdentity", "Companion", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class RuntimeMessageAdapter<M extends Message<M, B>, B extends Message.Builder<M, B>> extends ProtoAdapter<M> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String REDACTED = "██";
   private final Class<B> builderType;
   private final Map<Integer, FieldBinding<M, B>> fieldBindings;
   private final FieldBinding<M, B>[] fieldBindingsArray;
   private final List<String> jsonAlternateNames;
   private final List<String> jsonNames;
   private final Class<M> messageType;

   public RuntimeMessageAdapter(Class<M> var1, Class<B> var2, Map<Integer, FieldBinding<M, B>> var3, String var4, Syntax var5) {
      Intrinsics.checkNotNullParameter(var1, "messageType");
      Intrinsics.checkNotNullParameter(var2, "builderType");
      Intrinsics.checkNotNullParameter(var3, "fieldBindings");
      Intrinsics.checkNotNullParameter(var5, "syntax");
      super(FieldEncoding.LENGTH_DELIMITED, JvmClassMappingKt.getKotlinClass(var1), var4, var5);
      this.messageType = var1;
      this.builderType = var2;
      this.fieldBindings = var3;
      Collection var9 = var3.values();
      byte var7 = 0;
      Object[] var10 = var9.toArray(new FieldBinding[0]);
      Objects.requireNonNull(var10, "null cannot be cast to non-null type kotlin.Array<T>");
      FieldBinding[] var11 = (FieldBinding[])var10;
      this.fieldBindingsArray = var11;
      Collection var12 = (Collection)(new ArrayList(var11.length));
      int var8 = var11.length;

      int var6;
      for(var6 = 0; var6 < var8; ++var6) {
         var12.add(var11[var6].getJsonName());
      }

      this.jsonNames = (List)var12;
      FieldBinding[] var15 = this.fieldBindingsArray;
      var12 = (Collection)(new ArrayList(var15.length));
      var8 = var15.length;

      for(var6 = var7; var6 < var8; ++var6) {
         FieldBinding var13 = var15[var6];
         String var14;
         if (Intrinsics.areEqual(var13.getJsonName(), var13.getDeclaredName()) ^ true) {
            var14 = var13.getDeclaredName();
         } else if (Intrinsics.areEqual(var13.getJsonName(), var13.getName()) ^ true) {
            var14 = var13.getName();
         } else {
            var14 = null;
         }

         var12.add(var14);
      }

      this.jsonAlternateNames = (List)var12;
   }

   @JvmStatic
   public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> var0) {
      return Companion.create(var0);
   }

   @JvmStatic
   public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> var0, String var1, Syntax var2) {
      return Companion.create(var0, var1, var2);
   }

   private final boolean omitIdentity(FieldBinding<M, B> var1) {
      if (var1.getLabel() == WireField.Label.OMIT_IDENTITY) {
         return true;
      } else if (var1.getLabel().isRepeated() && this.getSyntax() == Syntax.PROTO_3) {
         return true;
      } else {
         return var1.isMap() && this.getSyntax() == Syntax.PROTO_3;
      }
   }

   public M decode(ProtoReader var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "reader");
      Message.Builder var6 = this.newBuilder();
      long var3 = var1.beginMessage();

      while(true) {
         int var2 = var1.nextTag();
         if (var2 == -1) {
            var1.endMessageAndGetUnknownFields(var3);
            return var6.build();
         }

         FieldBinding var7 = (FieldBinding)this.fieldBindings.get(var2);
         ProtoAdapter.EnumConstantNotFoundException var10000;
         boolean var10001;
         if (var7 != null) {
            label40: {
               ProtoAdapter var5;
               label49: {
                  try {
                     if (var7.isMap()) {
                        var5 = var7.adapter$wire_runtime();
                        break label49;
                     }
                  } catch (ProtoAdapter.EnumConstantNotFoundException var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label40;
                  }

                  try {
                     var5 = var7.singleAdapter();
                  } catch (ProtoAdapter.EnumConstantNotFoundException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label40;
                  }
               }

               try {
                  Object var12 = var5.decode(var1);
                  Intrinsics.checkNotNull(var12);
                  var7.value$wire_runtime(var6, var12);
                  continue;
               } catch (ProtoAdapter.EnumConstantNotFoundException var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            }
         } else {
            try {
               FieldEncoding var14 = var1.peekFieldEncoding();
               Intrinsics.checkNotNull(var14);
               var6.addUnknownField(var2, var14, var14.rawProtoAdapter().decode(var1));
               continue;
            } catch (ProtoAdapter.EnumConstantNotFoundException var11) {
               var10000 = var11;
               var10001 = false;
            }
         }

         ProtoAdapter.EnumConstantNotFoundException var13 = var10000;
         var6.addUnknownField(var2, FieldEncoding.VARINT, (long)var13.value);
      }
   }

   public void encode(ProtoWriter var1, M var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "writer");
      Intrinsics.checkNotNullParameter(var2, "value");
      Iterator var5 = this.fieldBindings.values().iterator();

      while(var5.hasNext()) {
         FieldBinding var4 = (FieldBinding)var5.next();
         Object var3 = var4.get(var2);
         if (var3 != null) {
            var4.adapter$wire_runtime().encodeWithTag(var1, var4.getTag(), var3);
         }
      }

      var1.writeBytes(var2.unknownFields());
   }

   public int encodedSize(M var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      int var2 = var1.getCachedSerializedSize$wire_runtime();
      if (var2 != 0) {
         return var2;
      } else {
         var2 = 0;
         Iterator var5 = this.fieldBindings.values().iterator();

         while(var5.hasNext()) {
            FieldBinding var4 = (FieldBinding)var5.next();
            Object var3 = var4.get(var1);
            if (var3 != null) {
               var2 += var4.adapter$wire_runtime().encodedSizeWithTag(var4.getTag(), var3);
            }
         }

         var2 += var1.unknownFields().size();
         var1.setCachedSerializedSize$wire_runtime(var2);
         return var2;
      }
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof RuntimeMessageAdapter && Intrinsics.areEqual(((RuntimeMessageAdapter)var1).messageType, this.messageType)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final Map<Integer, FieldBinding<M, B>> getFieldBindings() {
      return this.fieldBindings;
   }

   public final FieldBinding<M, B>[] getFieldBindingsArray() {
      return this.fieldBindingsArray;
   }

   public final List<String> getJsonAlternateNames() {
      return this.jsonAlternateNames;
   }

   public final List<String> getJsonNames() {
      return this.jsonNames;
   }

   public int hashCode() {
      return this.messageType.hashCode();
   }

   public final <F, A> List<A> jsonAdapters(JsonIntegration<F, A> var1, F var2) {
      Intrinsics.checkNotNullParameter(var1, "jsonIntegration");
      Collection var5 = this.fieldBindings.values();
      int var3 = 0;
      Object[] var8 = var5.toArray(new FieldBinding[0]);
      Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Array<T>");
      FieldBinding[] var7 = (FieldBinding[])var8;
      var5 = (Collection)(new ArrayList(var7.length));

      for(int var4 = var7.length; var3 < var4; ++var3) {
         FieldBinding var6 = var7[var3];
         var5.add(var1.jsonAdapter(var2, this.getSyntax(), var6));
      }

      return (List)var5;
   }

   public final B newBuilder() {
      Object var1 = this.builderType.newInstance();
      Intrinsics.checkNotNullExpressionValue(var1, "builderType.newInstance()");
      return (Message.Builder)var1;
   }

   public M redact(M var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      Message.Builder var6 = var1.newBuilder();
      Iterator var5 = this.fieldBindings.values().iterator();

      while(true) {
         while(var5.hasNext()) {
            FieldBinding var4 = (FieldBinding)var5.next();
            boolean var2 = var4.getRedacted();
            Class var7 = null;
            KClass var3 = null;
            if (var2 && var4.getLabel() == WireField.Label.REQUIRED) {
               StringBuilder var14 = new StringBuilder();
               var14.append("Field '");
               var14.append(var4.getName());
               var14.append("' in ");
               KClass var12 = this.getType();
               String var10 = var3;
               if (var12 != null) {
                  Class var13 = JvmClassMappingKt.getJavaObjectType(var12);
                  var10 = var3;
                  if (var13 != null) {
                     var10 = var13.getName();
                  }
               }

               var14.append(var10);
               var14.append(" is required and ");
               var14.append("cannot be redacted.");
               throw (Throwable)(new UnsupportedOperationException(var14.toString()));
            }

            var3 = var4.singleAdapter().getType();
            if (var3 != null) {
               var7 = JvmClassMappingKt.getJavaObjectType(var3);
            }

            var2 = Message.class.isAssignableFrom(var7);
            Object var8;
            if (!var4.getRedacted() && (!var2 || var4.getLabel().isRepeated())) {
               if (var2 && var4.getLabel().isRepeated()) {
                  var8 = var4.getFromBuilder$wire_runtime(var6);
                  Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                  List var11 = (List)var8;
                  ProtoAdapter var9 = var4.singleAdapter();
                  Objects.requireNonNull(var9, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                  var4.set(var6, Internal.-redactElements(var11, var9));
               }
            } else {
               var8 = var4.getFromBuilder$wire_runtime(var6);
               if (var8 != null) {
                  var4.set(var6, var4.adapter$wire_runtime().redact(var8));
               }
            }
         }

         var6.clearUnknownFields();
         return var6.build();
      }
   }

   public String toString(M var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      StringBuilder var3 = new StringBuilder();
      Iterator var4 = this.fieldBindings.values().iterator();

      while(var4.hasNext()) {
         FieldBinding var5 = (FieldBinding)var4.next();
         Object var2 = var5.get(var1);
         if (var2 != null) {
            var3.append(", ");
            var3.append(var5.getName());
            var3.append('=');
            if (var5.getRedacted()) {
               var2 = "██";
            }

            var3.append(var2);
         }
      }

      StringBuilder var6 = new StringBuilder();
      var6.append(this.messageType.getSimpleName());
      var6.append('{');
      var3.replace(0, 2, var6.toString());
      String var7 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var7, "StringBuilder().apply(builderAction).toString()");
      return var7;
   }

   public final <A> void writeAllFields(M var1, List<? extends A> var2, Function3<? super String, Object, ? super A, Unit> var3) {
      Intrinsics.checkNotNullParameter(var2, "jsonAdapters");
      Intrinsics.checkNotNullParameter(var3, "encodeValue");
      int var5 = this.fieldBindingsArray.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         FieldBinding var7 = this.fieldBindingsArray[var4];
         Intrinsics.checkNotNull(var1);
         Object var6 = var7.get(var1);
         if (!this.omitIdentity(var7) || !Intrinsics.areEqual(var6, var7.adapter$wire_runtime().getIdentity())) {
            var3.invoke(this.jsonNames.get(var4), var6, var2.get(var4));
         }
      }

   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JN\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u0006\"\u0014\b\u0002\u0010\u0007*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\t\"\u0014\b\u0003\u0010\b*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00070\fH\u0007J`\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u0006\"\u0014\b\u0002\u0010\u0007*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\t\"\u0014\b\u0003\u0010\b*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00070\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0007JH\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\b0\f\"\u0014\b\u0002\u0010\u0007*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\t\"\u0014\b\u0003\u0010\b*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00070\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lcom/squareup/wire/internal/RuntimeMessageAdapter$Companion;", "", "()V", "REDACTED", "", "create", "Lcom/squareup/wire/internal/RuntimeMessageAdapter;", "M", "B", "Lcom/squareup/wire/Message;", "Lcom/squareup/wire/Message$Builder;", "messageType", "Ljava/lang/Class;", "typeUrl", "syntax", "Lcom/squareup/wire/Syntax;", "getBuilderType", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final <M extends Message<M, B>, B extends Message.Builder<M, B>> Class<B> getBuilderType(Class<M> param1) {
         // $FF: Couldn't be decompiled
      }

      @JvmStatic
      public final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> var1) {
         Intrinsics.checkNotNullParameter(var1, "messageType");
         ProtoAdapter var2 = ProtoAdapter.Companion.get(var1);
         Companion var3 = (Companion)this;
         return this.create(var1, var2.getTypeUrl(), var2.getSyntax());
      }

      @JvmStatic
      public final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> var1, String var2, Syntax var3) {
         Intrinsics.checkNotNullParameter(var1, "messageType");
         Intrinsics.checkNotNullParameter(var3, "syntax");
         Companion var7 = (Companion)this;
         Class var13 = this.getBuilderType(var1);
         LinkedHashMap var12 = new LinkedHashMap();
         Field[] var9 = var1.getDeclaredFields();
         int var5 = var9.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            Field var8 = var9[var4];
            WireField var11 = (WireField)var8.getAnnotation(WireField.class);
            if (var11 != null) {
               Map var10 = (Map)var12;
               int var6 = var11.tag();
               Intrinsics.checkNotNullExpressionValue(var8, "messageField");
               var10.put(var6, new FieldBinding(var11, var8, var13));
            }
         }

         Map var14 = Collections.unmodifiableMap((Map)var12);
         Intrinsics.checkNotNullExpressionValue(var14, "Collections.unmodifiableMap(fieldBindings)");
         return new RuntimeMessageAdapter(var1, var13, var14, var2, var3);
      }
   }
}
