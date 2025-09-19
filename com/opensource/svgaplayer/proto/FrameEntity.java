package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class FrameEntity extends Message<FrameEntity, Builder> {
   public static final ProtoAdapter<FrameEntity> ADAPTER = new ProtoAdapter_FrameEntity();
   public static final Float DEFAULT_ALPHA = 0.0F;
   public static final String DEFAULT_CLIPPATH = "";
   private static final long serialVersionUID = 0L;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 1
   )
   public final Float alpha;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#STRING",
      tag = 4
   )
   public final String clipPath;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.Layout#ADAPTER",
      tag = 2
   )
   public final Layout layout;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.ShapeEntity#ADAPTER",
      label = WireField.Label.REPEATED,
      tag = 5
   )
   public final List<ShapeEntity> shapes;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.Transform#ADAPTER",
      tag = 3
   )
   public final Transform transform;

   public FrameEntity(Float var1, Layout var2, Transform var3, String var4, List<ShapeEntity> var5) {
      this(var1, var2, var3, var4, var5, ByteString.EMPTY);
   }

   public FrameEntity(Float var1, Layout var2, Transform var3, String var4, List<ShapeEntity> var5, ByteString var6) {
      super(ADAPTER, var6);
      this.alpha = var1;
      this.layout = var2;
      this.transform = var3;
      this.clipPath = var4;
      this.shapes = Internal.immutableCopyOf("shapes", var5);
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof FrameEntity)) {
         return false;
      } else {
         FrameEntity var3 = (FrameEntity)var1;
         if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.alpha, var3.alpha) || !Internal.equals(this.layout, var3.layout) || !Internal.equals(this.transform, var3.transform) || !Internal.equals(this.clipPath, var3.clipPath) || !this.shapes.equals(var3.shapes)) {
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
         Float var6 = this.alpha;
         int var4 = 0;
         if (var6 != null) {
            var1 = var6.hashCode();
         } else {
            var1 = 0;
         }

         Layout var7 = this.layout;
         if (var7 != null) {
            var2 = var7.hashCode();
         } else {
            var2 = 0;
         }

         Transform var8 = this.transform;
         int var3;
         if (var8 != null) {
            var3 = var8.hashCode();
         } else {
            var3 = 0;
         }

         String var9 = this.clipPath;
         if (var9 != null) {
            var4 = var9.hashCode();
         }

         var1 = ((((var5 * 37 + var1) * 37 + var2) * 37 + var3) * 37 + var4) * 37 + this.shapes.hashCode();
         super.hashCode = var1;
      }

      return var1;
   }

   public Builder newBuilder() {
      Builder var1 = new Builder();
      var1.alpha = this.alpha;
      var1.layout = this.layout;
      var1.transform = this.transform;
      var1.clipPath = this.clipPath;
      var1.shapes = Internal.copyOf("shapes", this.shapes);
      var1.addUnknownFields(this.unknownFields());
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.alpha != null) {
         var1.append(", alpha=");
         var1.append(this.alpha);
      }

      if (this.layout != null) {
         var1.append(", layout=");
         var1.append(this.layout);
      }

      if (this.transform != null) {
         var1.append(", transform=");
         var1.append(this.transform);
      }

      if (this.clipPath != null) {
         var1.append(", clipPath=");
         var1.append(this.clipPath);
      }

      if (!this.shapes.isEmpty()) {
         var1.append(", shapes=");
         var1.append(this.shapes);
      }

      var1 = var1.replace(0, 2, "FrameEntity{");
      var1.append('}');
      return var1.toString();
   }

   public static final class Builder extends Message.Builder<FrameEntity, Builder> {
      public Float alpha;
      public String clipPath;
      public Layout layout;
      public List<ShapeEntity> shapes = Internal.newMutableList();
      public Transform transform;

      public Builder alpha(Float var1) {
         this.alpha = var1;
         return this;
      }

      public FrameEntity build() {
         return new FrameEntity(this.alpha, this.layout, this.transform, this.clipPath, this.shapes, super.buildUnknownFields());
      }

      public Builder clipPath(String var1) {
         this.clipPath = var1;
         return this;
      }

      public Builder layout(Layout var1) {
         this.layout = var1;
         return this;
      }

      public Builder shapes(List<ShapeEntity> var1) {
         Internal.checkElementsNotNull(var1);
         this.shapes = var1;
         return this;
      }

      public Builder transform(Transform var1) {
         this.transform = var1;
         return this;
      }
   }

   private static final class ProtoAdapter_FrameEntity extends ProtoAdapter<FrameEntity> {
      ProtoAdapter_FrameEntity() {
         super(FieldEncoding.LENGTH_DELIMITED, FrameEntity.class);
      }

      public FrameEntity decode(ProtoReader var1) throws IOException {
         Builder var5 = new Builder();
         long var3 = var1.beginMessage();

         while(true) {
            int var2 = var1.nextTag();
            if (var2 == -1) {
               var1.endMessage(var3);
               return var5.build();
            }

            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        if (var2 != 5) {
                           FieldEncoding var6 = var1.peekFieldEncoding();
                           var5.addUnknownField(var2, var6, var6.rawProtoAdapter().decode(var1));
                        } else {
                           var5.shapes.add(ShapeEntity.ADAPTER.decode(var1));
                        }
                     } else {
                        var5.clipPath((String)ProtoAdapter.STRING.decode(var1));
                     }
                  } else {
                     var5.transform((Transform)Transform.ADAPTER.decode(var1));
                  }
               } else {
                  var5.layout((Layout)Layout.ADAPTER.decode(var1));
               }
            } else {
               var5.alpha((Float)ProtoAdapter.FLOAT.decode(var1));
            }
         }
      }

      public void encode(ProtoWriter var1, FrameEntity var2) throws IOException {
         if (var2.alpha != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 1, var2.alpha);
         }

         if (var2.layout != null) {
            Layout.ADAPTER.encodeWithTag(var1, 2, var2.layout);
         }

         if (var2.transform != null) {
            Transform.ADAPTER.encodeWithTag(var1, 3, var2.transform);
         }

         if (var2.clipPath != null) {
            ProtoAdapter.STRING.encodeWithTag(var1, 4, var2.clipPath);
         }

         ShapeEntity.ADAPTER.asRepeated().encodeWithTag(var1, 5, var2.shapes);
         var1.writeBytes(var2.unknownFields());
      }

      public int encodedSize(FrameEntity var1) {
         Float var6 = var1.alpha;
         int var5 = 0;
         int var2;
         if (var6 != null) {
            var2 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, var1.alpha);
         } else {
            var2 = 0;
         }

         int var3;
         if (var1.layout != null) {
            var3 = Layout.ADAPTER.encodedSizeWithTag(2, var1.layout);
         } else {
            var3 = 0;
         }

         int var4;
         if (var1.transform != null) {
            var4 = Transform.ADAPTER.encodedSizeWithTag(3, var1.transform);
         } else {
            var4 = 0;
         }

         if (var1.clipPath != null) {
            var5 = ProtoAdapter.STRING.encodedSizeWithTag(4, var1.clipPath);
         }

         return var2 + var3 + var4 + var5 + ShapeEntity.ADAPTER.asRepeated().encodedSizeWithTag(5, var1.shapes) + var1.unknownFields().size();
      }

      public FrameEntity redact(FrameEntity var1) {
         Builder var2 = var1.newBuilder();
         if (var2.layout != null) {
            var2.layout = (Layout)Layout.ADAPTER.redact(var2.layout);
         }

         if (var2.transform != null) {
            var2.transform = (Transform)Transform.ADAPTER.redact(var2.transform);
         }

         Internal.redactElements(var2.shapes, ShapeEntity.ADAPTER);
         var2.clearUnknownFields();
         return var2.build();
      }
   }
}
