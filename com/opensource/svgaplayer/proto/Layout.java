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

public final class Layout extends Message<Layout, Builder> {
   public static final ProtoAdapter<Layout> ADAPTER = new ProtoAdapter_Layout();
   public static final Float DEFAULT_HEIGHT;
   public static final Float DEFAULT_WIDTH;
   public static final Float DEFAULT_X;
   public static final Float DEFAULT_Y;
   private static final long serialVersionUID = 0L;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 4
   )
   public final Float height;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 3
   )
   public final Float width;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 1
   )
   public final Float x;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 2
   )
   public final Float y;

   static {
      Float var0 = 0.0F;
      DEFAULT_X = var0;
      DEFAULT_Y = var0;
      DEFAULT_WIDTH = var0;
      DEFAULT_HEIGHT = var0;
   }

   public Layout(Float var1, Float var2, Float var3, Float var4) {
      this(var1, var2, var3, var4, ByteString.EMPTY);
   }

   public Layout(Float var1, Float var2, Float var3, Float var4, ByteString var5) {
      super(ADAPTER, var5);
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Layout)) {
         return false;
      } else {
         Layout var3 = (Layout)var1;
         if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.x, var3.x) || !Internal.equals(this.y, var3.y) || !Internal.equals(this.width, var3.width) || !Internal.equals(this.height, var3.height)) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      int var2 = super.hashCode;
      int var1 = var2;
      if (var2 == 0) {
         int var5 = this.unknownFields().hashCode();
         Float var6 = this.x;
         int var4 = 0;
         if (var6 != null) {
            var1 = var6.hashCode();
         } else {
            var1 = 0;
         }

         var6 = this.y;
         if (var6 != null) {
            var2 = var6.hashCode();
         } else {
            var2 = 0;
         }

         var6 = this.width;
         int var3;
         if (var6 != null) {
            var3 = var6.hashCode();
         } else {
            var3 = 0;
         }

         var6 = this.height;
         if (var6 != null) {
            var4 = var6.hashCode();
         }

         var1 = (((var5 * 37 + var1) * 37 + var2) * 37 + var3) * 37 + var4;
         super.hashCode = var1;
      }

      return var1;
   }

   public Builder newBuilder() {
      Builder var1 = new Builder();
      var1.x = this.x;
      var1.y = this.y;
      var1.width = this.width;
      var1.height = this.height;
      var1.addUnknownFields(this.unknownFields());
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.x != null) {
         var1.append(", x=");
         var1.append(this.x);
      }

      if (this.y != null) {
         var1.append(", y=");
         var1.append(this.y);
      }

      if (this.width != null) {
         var1.append(", width=");
         var1.append(this.width);
      }

      if (this.height != null) {
         var1.append(", height=");
         var1.append(this.height);
      }

      var1 = var1.replace(0, 2, "Layout{");
      var1.append('}');
      return var1.toString();
   }

   public static final class Builder extends Message.Builder<Layout, Builder> {
      public Float height;
      public Float width;
      public Float x;
      public Float y;

      public Layout build() {
         return new Layout(this.x, this.y, this.width, this.height, super.buildUnknownFields());
      }

      public Builder height(Float var1) {
         this.height = var1;
         return this;
      }

      public Builder width(Float var1) {
         this.width = var1;
         return this;
      }

      public Builder x(Float var1) {
         this.x = var1;
         return this;
      }

      public Builder y(Float var1) {
         this.y = var1;
         return this;
      }
   }

   private static final class ProtoAdapter_Layout extends ProtoAdapter<Layout> {
      ProtoAdapter_Layout() {
         super(FieldEncoding.LENGTH_DELIMITED, Layout.class);
      }

      public Layout decode(ProtoReader var1) throws IOException {
         Builder var6 = new Builder();
         long var3 = var1.beginMessage();

         while(true) {
            int var2 = var1.nextTag();
            if (var2 == -1) {
               var1.endMessage(var3);
               return var6.build();
            }

            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        FieldEncoding var5 = var1.peekFieldEncoding();
                        var6.addUnknownField(var2, var5, var5.rawProtoAdapter().decode(var1));
                     } else {
                        var6.height((Float)ProtoAdapter.FLOAT.decode(var1));
                     }
                  } else {
                     var6.width((Float)ProtoAdapter.FLOAT.decode(var1));
                  }
               } else {
                  var6.y((Float)ProtoAdapter.FLOAT.decode(var1));
               }
            } else {
               var6.x((Float)ProtoAdapter.FLOAT.decode(var1));
            }
         }
      }

      public void encode(ProtoWriter var1, Layout var2) throws IOException {
         if (var2.x != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 1, var2.x);
         }

         if (var2.y != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 2, var2.y);
         }

         if (var2.width != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 3, var2.width);
         }

         if (var2.height != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 4, var2.height);
         }

         var1.writeBytes(var2.unknownFields());
      }

      public int encodedSize(Layout var1) {
         Float var6 = var1.x;
         int var5 = 0;
         int var2;
         if (var6 != null) {
            var2 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, var1.x);
         } else {
            var2 = 0;
         }

         int var3;
         if (var1.y != null) {
            var3 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, var1.y);
         } else {
            var3 = 0;
         }

         int var4;
         if (var1.width != null) {
            var4 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, var1.width);
         } else {
            var4 = 0;
         }

         if (var1.height != null) {
            var5 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, var1.height);
         }

         return var2 + var3 + var4 + var5 + var1.unknownFields().size();
      }

      public Layout redact(Layout var1) {
         Builder var2 = var1.newBuilder();
         var2.clearUnknownFields();
         return var2.build();
      }
   }
}
