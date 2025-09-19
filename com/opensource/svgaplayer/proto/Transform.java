package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class Transform extends Message<Transform, Builder> {
   public static final ProtoAdapter<Transform> ADAPTER = new ProtoAdapter_Transform();
   public static final Float DEFAULT_A;
   public static final Float DEFAULT_B;
   public static final Float DEFAULT_C;
   public static final Float DEFAULT_D;
   public static final Float DEFAULT_TX;
   public static final Float DEFAULT_TY;
   private static final long serialVersionUID = 0L;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 1
   )
   public final Float a;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 2
   )
   public final Float b;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 3
   )
   public final Float c;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 4
   )
   public final Float d;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 5
   )
   public final Float tx;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 6
   )
   public final Float ty;

   static {
      Float var0 = 0.0F;
      DEFAULT_A = var0;
      DEFAULT_B = var0;
      DEFAULT_C = var0;
      DEFAULT_D = var0;
      DEFAULT_TX = var0;
      DEFAULT_TY = var0;
   }

   public Transform(Float var1, Float var2, Float var3, Float var4, Float var5, Float var6) {
      this(var1, var2, var3, var4, var5, var6, ByteString.EMPTY);
   }

   public Transform(Float var1, Float var2, Float var3, Float var4, Float var5, Float var6, ByteString var7) {
      super(ADAPTER, var7);
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.tx = var5;
      this.ty = var6;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Transform)) {
         return false;
      } else {
         Transform var3 = (Transform)var1;
         if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.a, var3.a) || !Internal.equals(this.b, var3.b) || !Internal.equals(this.c, var3.c) || !Internal.equals(this.d, var3.d) || !Internal.equals(this.tx, var3.tx) || !Internal.equals(this.ty, var3.ty)) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      int var2 = super.hashCode;
      int var1 = var2;
      if (var2 == 0) {
         int var7 = this.unknownFields().hashCode();
         Float var8 = this.a;
         int var6 = 0;
         if (var8 != null) {
            var1 = var8.hashCode();
         } else {
            var1 = 0;
         }

         var8 = this.b;
         if (var8 != null) {
            var2 = var8.hashCode();
         } else {
            var2 = 0;
         }

         var8 = this.c;
         int var3;
         if (var8 != null) {
            var3 = var8.hashCode();
         } else {
            var3 = 0;
         }

         var8 = this.d;
         int var4;
         if (var8 != null) {
            var4 = var8.hashCode();
         } else {
            var4 = 0;
         }

         var8 = this.tx;
         int var5;
         if (var8 != null) {
            var5 = var8.hashCode();
         } else {
            var5 = 0;
         }

         var8 = this.ty;
         if (var8 != null) {
            var6 = var8.hashCode();
         }

         var1 = (((((var7 * 37 + var1) * 37 + var2) * 37 + var3) * 37 + var4) * 37 + var5) * 37 + var6;
         super.hashCode = var1;
      }

      return var1;
   }

   public Builder newBuilder() {
      Builder var1 = new Builder();
      var1.a = this.a;
      var1.b = this.b;
      var1.c = this.c;
      var1.d = this.d;
      var1.tx = this.tx;
      var1.ty = this.ty;
      var1.addUnknownFields(this.unknownFields());
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.a != null) {
         var1.append(", a=");
         var1.append(this.a);
      }

      if (this.b != null) {
         var1.append(", b=");
         var1.append(this.b);
      }

      if (this.c != null) {
         var1.append(", c=");
         var1.append(this.c);
      }

      if (this.d != null) {
         var1.append(", d=");
         var1.append(this.d);
      }

      if (this.tx != null) {
         var1.append(", tx=");
         var1.append(this.tx);
      }

      if (this.ty != null) {
         var1.append(", ty=");
         var1.append(this.ty);
      }

      var1 = var1.replace(0, 2, "Transform{");
      var1.append('}');
      return var1.toString();
   }

   public static final class Builder extends Message.Builder<Transform, Builder> {
      public Float a;
      public Float b;
      public Float c;
      public Float d;
      public Float tx;
      public Float ty;

      public Builder a(Float var1) {
         this.a = var1;
         return this;
      }

      public Builder b(Float var1) {
         this.b = var1;
         return this;
      }

      public Transform build() {
         return new Transform(this.a, this.b, this.c, this.d, this.tx, this.ty, super.buildUnknownFields());
      }

      public Builder c(Float var1) {
         this.c = var1;
         return this;
      }

      public Builder d(Float var1) {
         this.d = var1;
         return this;
      }

      public Builder tx(Float var1) {
         this.tx = var1;
         return this;
      }

      public Builder ty(Float var1) {
         this.ty = var1;
         return this;
      }
   }

   private static final class ProtoAdapter_Transform extends ProtoAdapter<Transform> {
      ProtoAdapter_Transform() {
         super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
      }

      public Transform decode(ProtoReader var1) throws IOException {
         Builder var6 = new Builder();
         long var3 = var1.beginMessage();

         while(true) {
            int var2 = var1.nextTag();
            if (var2 == -1) {
               var1.endMessage(var3);
               return var6.build();
            }

            switch (var2) {
               case 1:
                  var6.a((Float)ProtoAdapter.FLOAT.decode(var1));
                  break;
               case 2:
                  var6.b((Float)ProtoAdapter.FLOAT.decode(var1));
                  break;
               case 3:
                  var6.c((Float)ProtoAdapter.FLOAT.decode(var1));
                  break;
               case 4:
                  var6.d((Float)ProtoAdapter.FLOAT.decode(var1));
                  break;
               case 5:
                  var6.tx((Float)ProtoAdapter.FLOAT.decode(var1));
                  break;
               case 6:
                  var6.ty((Float)ProtoAdapter.FLOAT.decode(var1));
                  break;
               default:
                  FieldEncoding var5 = var1.peekFieldEncoding();
                  var6.addUnknownField(var2, var5, var5.rawProtoAdapter().decode(var1));
            }
         }
      }

      public void encode(ProtoWriter var1, Transform var2) throws IOException {
         if (var2.a != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 1, var2.a);
         }

         if (var2.b != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 2, var2.b);
         }

         if (var2.c != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 3, var2.c);
         }

         if (var2.d != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 4, var2.d);
         }

         if (var2.tx != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 5, var2.tx);
         }

         if (var2.ty != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 6, var2.ty);
         }

         var1.writeBytes(var2.unknownFields());
      }

      public int encodedSize(Transform var1) {
         Float var8 = var1.a;
         int var7 = 0;
         int var2;
         if (var8 != null) {
            var2 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, var1.a);
         } else {
            var2 = 0;
         }

         int var3;
         if (var1.b != null) {
            var3 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, var1.b);
         } else {
            var3 = 0;
         }

         int var4;
         if (var1.c != null) {
            var4 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, var1.c);
         } else {
            var4 = 0;
         }

         int var5;
         if (var1.d != null) {
            var5 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, var1.d);
         } else {
            var5 = 0;
         }

         int var6;
         if (var1.tx != null) {
            var6 = ProtoAdapter.FLOAT.encodedSizeWithTag(5, var1.tx);
         } else {
            var6 = 0;
         }

         if (var1.ty != null) {
            var7 = ProtoAdapter.FLOAT.encodedSizeWithTag(6, var1.ty);
         }

         return var2 + var3 + var4 + var5 + var6 + var7 + var1.unknownFields().size();
      }

      public Transform redact(Transform var1) {
         Builder var2 = var1.newBuilder();
         var2.clearUnknownFields();
         return var2.build();
      }
   }
}
