package com.squareup.wire;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okio.ByteString;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0002H\u0017J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\u001f\u0010\u0015\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018¢\u0006\u0002\u0010\u0019J!\u0010\u001a\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018¢\u0006\u0002\u0010\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"},
   d2 = {"Lcom/squareup/wire/AnyMessage;", "Lcom/squareup/wire/Message;", "", "typeUrl", "", "value", "Lokio/ByteString;", "(Ljava/lang/String;Lokio/ByteString;)V", "getTypeUrl", "()Ljava/lang/String;", "getValue", "()Lokio/ByteString;", "copy", "equals", "", "other", "", "hashCode", "", "newBuilder", "toString", "unpack", "T", "adapter", "Lcom/squareup/wire/ProtoAdapter;", "(Lcom/squareup/wire/ProtoAdapter;)Ljava/lang/Object;", "unpackOrNull", "Companion", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class AnyMessage extends Message {
   public static final ProtoAdapter<AnyMessage> ADAPTER;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final String typeUrl;
   private final ByteString value;

   static {
      ADAPTER = (ProtoAdapter)(new ProtoAdapter<AnyMessage>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(AnyMessage.class), "type.googleapis.com/google.protobuf.Any", Syntax.PROTO_3) {
         public AnyMessage decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            ByteString var6 = ByteString.EMPTY;
            long var3 = var1.beginMessage();
            String var5 = "";

            while(true) {
               int var2 = var1.nextTag();
               if (var2 == -1) {
                  var1.endMessageAndGetUnknownFields(var3);
                  return new AnyMessage(var5, var6);
               }

               if (var2 != 1) {
                  if (var2 != 2) {
                     var1.readUnknownField(var2);
                  } else {
                     var6 = (ByteString)ProtoAdapter.BYTES.decode(var1);
                  }
               } else {
                  var5 = (String)ProtoAdapter.STRING.decode(var1);
               }
            }
         }

         public void encode(ProtoWriter var1, AnyMessage var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            Intrinsics.checkNotNullParameter(var2, "value");
            ProtoAdapter.STRING.encodeWithTag(var1, 1, var2.getTypeUrl());
            ProtoAdapter.BYTES.encodeWithTag(var1, 2, var2.getValue());
         }

         public int encodedSize(AnyMessage var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            return ProtoAdapter.STRING.encodedSizeWithTag(1, var1.getTypeUrl()) + ProtoAdapter.BYTES.encodedSizeWithTag(2, var1.getValue());
         }

         public AnyMessage redact(AnyMessage var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            return new AnyMessage("square.github.io/wire/redacted", ByteString.EMPTY);
         }
      });
   }

   public AnyMessage(String var1, ByteString var2) {
      Intrinsics.checkNotNullParameter(var1, "typeUrl");
      Intrinsics.checkNotNullParameter(var2, "value");
      super(ADAPTER, ByteString.EMPTY);
      this.typeUrl = var1;
      this.value = var2;
   }

   // $FF: synthetic method
   public AnyMessage(String var1, ByteString var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = ByteString.EMPTY;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static AnyMessage copy$default(AnyMessage var0, String var1, ByteString var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.typeUrl;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.value;
      }

      return var0.copy(var1, var2);
   }

   public final AnyMessage copy(String var1, ByteString var2) {
      Intrinsics.checkNotNullParameter(var1, "typeUrl");
      Intrinsics.checkNotNullParameter(var2, "value");
      return new AnyMessage(var1, var2);
   }

   public boolean equals(Object var1) {
      AnyMessage var3 = (AnyMessage)this;
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof AnyMessage)) {
         return false;
      } else {
         String var5 = this.typeUrl;
         AnyMessage var4 = (AnyMessage)var1;
         if (!Intrinsics.areEqual(var5, var4.typeUrl) || !Intrinsics.areEqual(this.value, var4.value)) {
            var2 = false;
         }

         return var2;
      }
   }

   public final String getTypeUrl() {
      return this.typeUrl;
   }

   public final ByteString getValue() {
      return this.value;
   }

   public int hashCode() {
      int var2 = super.hashCode;
      int var1 = var2;
      if (var2 == 0) {
         var1 = (var2 * 37 + this.typeUrl.hashCode()) * 37 + this.value.hashCode();
         super.hashCode = var1;
      }

      return var1;
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Shouldn't be used in Kotlin"
   )
   public Void newBuilder() {
      throw (Throwable)(new AssertionError());
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Any{type_url=");
      var1.append(this.typeUrl);
      var1.append(", value=");
      var1.append(this.value);
      var1.append('}');
      return var1.toString();
   }

   public final <T> T unpack(ProtoAdapter<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "adapter");
      if (Intrinsics.areEqual(this.typeUrl, var1.getTypeUrl())) {
         return var1.decode(this.value);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("type mismatch: ");
         var2.append(this.typeUrl);
         var2.append(" != ");
         var2.append(var1.getTypeUrl());
         throw (Throwable)(new IllegalStateException(var2.toString().toString()));
      }
   }

   public final <T> T unpackOrNull(ProtoAdapter<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "adapter");
      Object var2;
      if (Intrinsics.areEqual(this.typeUrl, var1.getTypeUrl())) {
         var2 = var1.decode(this.value);
      } else {
         var2 = null;
      }

      return var2;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
      d2 = {"Lcom/squareup/wire/AnyMessage$Companion;", "", "()V", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/squareup/wire/AnyMessage;", "pack", "message", "Lcom/squareup/wire/Message;", "wire-runtime"},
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

      public final AnyMessage pack(Message<?, ?> var1) {
         Intrinsics.checkNotNullParameter(var1, "message");
         String var2 = var1.adapter().getTypeUrl();
         if (var2 != null) {
            return new AnyMessage(var2, var1.encodeByteString());
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("recompile ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            var3.append(" to use it with AnyMessage");
            throw (Throwable)(new IllegalStateException(var3.toString().toString()));
         }
      }
   }
}
