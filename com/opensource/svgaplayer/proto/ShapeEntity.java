package com.opensource.svgaplayer.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class ShapeEntity extends Message<ShapeEntity, Builder> {
   public static final ProtoAdapter<ShapeEntity> ADAPTER = new ProtoAdapter_ShapeEntity();
   public static final ShapeType DEFAULT_TYPE;
   private static final long serialVersionUID = 0L;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs#ADAPTER",
      tag = 4
   )
   public final EllipseArgs ellipse;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.ShapeEntity$RectArgs#ADAPTER",
      tag = 3
   )
   public final RectArgs rect;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs#ADAPTER",
      tag = 2
   )
   public final ShapeArgs shape;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle#ADAPTER",
      tag = 10
   )
   public final ShapeStyle styles;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.Transform#ADAPTER",
      tag = 11
   )
   public final Transform transform;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeType#ADAPTER",
      tag = 1
   )
   public final ShapeType type;

   static {
      DEFAULT_TYPE = ShapeEntity.ShapeType.SHAPE;
   }

   public ShapeEntity(ShapeType var1, ShapeStyle var2, Transform var3, ShapeArgs var4, RectArgs var5, EllipseArgs var6) {
      this(var1, var2, var3, var4, var5, var6, ByteString.EMPTY);
   }

   public ShapeEntity(ShapeType var1, ShapeStyle var2, Transform var3, ShapeArgs var4, RectArgs var5, EllipseArgs var6, ByteString var7) {
      super(ADAPTER, var7);
      if (Internal.countNonNull(var4, var5, var6) <= 1) {
         this.type = var1;
         this.styles = var2;
         this.transform = var3;
         this.shape = var4;
         this.rect = var5;
         this.ellipse = var6;
      } else {
         throw new IllegalArgumentException("at most one of shape, rect, ellipse may be non-null");
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ShapeEntity)) {
         return false;
      } else {
         ShapeEntity var3 = (ShapeEntity)var1;
         if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.type, var3.type) || !Internal.equals(this.styles, var3.styles) || !Internal.equals(this.transform, var3.transform) || !Internal.equals(this.shape, var3.shape) || !Internal.equals(this.rect, var3.rect) || !Internal.equals(this.ellipse, var3.ellipse)) {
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
         ShapeType var8 = this.type;
         int var6 = 0;
         if (var8 != null) {
            var1 = var8.hashCode();
         } else {
            var1 = 0;
         }

         ShapeStyle var9 = this.styles;
         if (var9 != null) {
            var2 = var9.hashCode();
         } else {
            var2 = 0;
         }

         Transform var10 = this.transform;
         int var3;
         if (var10 != null) {
            var3 = var10.hashCode();
         } else {
            var3 = 0;
         }

         ShapeArgs var11 = this.shape;
         int var4;
         if (var11 != null) {
            var4 = var11.hashCode();
         } else {
            var4 = 0;
         }

         RectArgs var12 = this.rect;
         int var5;
         if (var12 != null) {
            var5 = var12.hashCode();
         } else {
            var5 = 0;
         }

         EllipseArgs var13 = this.ellipse;
         if (var13 != null) {
            var6 = var13.hashCode();
         }

         var1 = (((((var7 * 37 + var1) * 37 + var2) * 37 + var3) * 37 + var4) * 37 + var5) * 37 + var6;
         super.hashCode = var1;
      }

      return var1;
   }

   public Builder newBuilder() {
      Builder var1 = new Builder();
      var1.type = this.type;
      var1.styles = this.styles;
      var1.transform = this.transform;
      var1.shape = this.shape;
      var1.rect = this.rect;
      var1.ellipse = this.ellipse;
      var1.addUnknownFields(this.unknownFields());
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.type != null) {
         var1.append(", type=");
         var1.append(this.type);
      }

      if (this.styles != null) {
         var1.append(", styles=");
         var1.append(this.styles);
      }

      if (this.transform != null) {
         var1.append(", transform=");
         var1.append(this.transform);
      }

      if (this.shape != null) {
         var1.append(", shape=");
         var1.append(this.shape);
      }

      if (this.rect != null) {
         var1.append(", rect=");
         var1.append(this.rect);
      }

      if (this.ellipse != null) {
         var1.append(", ellipse=");
         var1.append(this.ellipse);
      }

      var1 = var1.replace(0, 2, "ShapeEntity{");
      var1.append('}');
      return var1.toString();
   }

   public static final class Builder extends Message.Builder<ShapeEntity, Builder> {
      public EllipseArgs ellipse;
      public RectArgs rect;
      public ShapeArgs shape;
      public ShapeStyle styles;
      public Transform transform;
      public ShapeType type;

      public ShapeEntity build() {
         return new ShapeEntity(this.type, this.styles, this.transform, this.shape, this.rect, this.ellipse, super.buildUnknownFields());
      }

      public Builder ellipse(EllipseArgs var1) {
         this.ellipse = var1;
         this.shape = null;
         this.rect = null;
         return this;
      }

      public Builder rect(RectArgs var1) {
         this.rect = var1;
         this.shape = null;
         this.ellipse = null;
         return this;
      }

      public Builder shape(ShapeArgs var1) {
         this.shape = var1;
         this.rect = null;
         this.ellipse = null;
         return this;
      }

      public Builder styles(ShapeStyle var1) {
         this.styles = var1;
         return this;
      }

      public Builder transform(Transform var1) {
         this.transform = var1;
         return this;
      }

      public Builder type(ShapeType var1) {
         this.type = var1;
         return this;
      }
   }

   public static final class EllipseArgs extends Message<EllipseArgs, Builder> {
      public static final ProtoAdapter<EllipseArgs> ADAPTER = new ProtoAdapter_EllipseArgs();
      public static final Float DEFAULT_RADIUSX;
      public static final Float DEFAULT_RADIUSY;
      public static final Float DEFAULT_X;
      public static final Float DEFAULT_Y;
      private static final long serialVersionUID = 0L;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
         tag = 3
      )
      public final Float radiusX;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
         tag = 4
      )
      public final Float radiusY;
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
         DEFAULT_RADIUSX = var0;
         DEFAULT_RADIUSY = var0;
      }

      public EllipseArgs(Float var1, Float var2, Float var3, Float var4) {
         this(var1, var2, var3, var4, ByteString.EMPTY);
      }

      public EllipseArgs(Float var1, Float var2, Float var3, Float var4, ByteString var5) {
         super(ADAPTER, var5);
         this.x = var1;
         this.y = var2;
         this.radiusX = var3;
         this.radiusY = var4;
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof EllipseArgs)) {
            return false;
         } else {
            EllipseArgs var3 = (EllipseArgs)var1;
            if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.x, var3.x) || !Internal.equals(this.y, var3.y) || !Internal.equals(this.radiusX, var3.radiusX) || !Internal.equals(this.radiusY, var3.radiusY)) {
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

            var6 = this.radiusX;
            int var3;
            if (var6 != null) {
               var3 = var6.hashCode();
            } else {
               var3 = 0;
            }

            var6 = this.radiusY;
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
         var1.radiusX = this.radiusX;
         var1.radiusY = this.radiusY;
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

         if (this.radiusX != null) {
            var1.append(", radiusX=");
            var1.append(this.radiusX);
         }

         if (this.radiusY != null) {
            var1.append(", radiusY=");
            var1.append(this.radiusY);
         }

         var1 = var1.replace(0, 2, "EllipseArgs{");
         var1.append('}');
         return var1.toString();
      }

      public static final class Builder extends Message.Builder<EllipseArgs, Builder> {
         public Float radiusX;
         public Float radiusY;
         public Float x;
         public Float y;

         public EllipseArgs build() {
            return new EllipseArgs(this.x, this.y, this.radiusX, this.radiusY, super.buildUnknownFields());
         }

         public Builder radiusX(Float var1) {
            this.radiusX = var1;
            return this;
         }

         public Builder radiusY(Float var1) {
            this.radiusY = var1;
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

      private static final class ProtoAdapter_EllipseArgs extends ProtoAdapter<EllipseArgs> {
         ProtoAdapter_EllipseArgs() {
            super(FieldEncoding.LENGTH_DELIMITED, EllipseArgs.class);
         }

         public EllipseArgs decode(ProtoReader var1) throws IOException {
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
                           FieldEncoding var6 = var1.peekFieldEncoding();
                           var5.addUnknownField(var2, var6, var6.rawProtoAdapter().decode(var1));
                        } else {
                           var5.radiusY((Float)ProtoAdapter.FLOAT.decode(var1));
                        }
                     } else {
                        var5.radiusX((Float)ProtoAdapter.FLOAT.decode(var1));
                     }
                  } else {
                     var5.y((Float)ProtoAdapter.FLOAT.decode(var1));
                  }
               } else {
                  var5.x((Float)ProtoAdapter.FLOAT.decode(var1));
               }
            }
         }

         public void encode(ProtoWriter var1, EllipseArgs var2) throws IOException {
            if (var2.x != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 1, var2.x);
            }

            if (var2.y != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 2, var2.y);
            }

            if (var2.radiusX != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 3, var2.radiusX);
            }

            if (var2.radiusY != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 4, var2.radiusY);
            }

            var1.writeBytes(var2.unknownFields());
         }

         public int encodedSize(EllipseArgs var1) {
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
            if (var1.radiusX != null) {
               var4 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, var1.radiusX);
            } else {
               var4 = 0;
            }

            if (var1.radiusY != null) {
               var5 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, var1.radiusY);
            }

            return var2 + var3 + var4 + var5 + var1.unknownFields().size();
         }

         public EllipseArgs redact(EllipseArgs var1) {
            Builder var2 = var1.newBuilder();
            var2.clearUnknownFields();
            return var2.build();
         }
      }
   }

   private static final class ProtoAdapter_ShapeEntity extends ProtoAdapter<ShapeEntity> {
      ProtoAdapter_ShapeEntity() {
         super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity.class);
      }

      public ShapeEntity decode(ProtoReader var1) throws IOException {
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
                        if (var2 != 10) {
                           if (var2 != 11) {
                              FieldEncoding var6 = var1.peekFieldEncoding();
                              var5.addUnknownField(var2, var6, var6.rawProtoAdapter().decode(var1));
                           } else {
                              var5.transform((Transform)Transform.ADAPTER.decode(var1));
                           }
                        } else {
                           var5.styles((ShapeStyle)ShapeEntity.ShapeStyle.ADAPTER.decode(var1));
                        }
                     } else {
                        var5.ellipse((EllipseArgs)ShapeEntity.EllipseArgs.ADAPTER.decode(var1));
                     }
                  } else {
                     var5.rect((RectArgs)ShapeEntity.RectArgs.ADAPTER.decode(var1));
                  }
               } else {
                  var5.shape((ShapeArgs)ShapeEntity.ShapeArgs.ADAPTER.decode(var1));
               }
            } else {
               try {
                  var5.type((ShapeType)ShapeEntity.ShapeType.ADAPTER.decode(var1));
               } catch (ProtoAdapter.EnumConstantNotFoundException var7) {
                  var5.addUnknownField(var2, FieldEncoding.VARINT, (long)var7.value);
               }
            }
         }
      }

      public void encode(ProtoWriter var1, ShapeEntity var2) throws IOException {
         if (var2.type != null) {
            ShapeEntity.ShapeType.ADAPTER.encodeWithTag(var1, 1, var2.type);
         }

         if (var2.styles != null) {
            ShapeEntity.ShapeStyle.ADAPTER.encodeWithTag(var1, 10, var2.styles);
         }

         if (var2.transform != null) {
            Transform.ADAPTER.encodeWithTag(var1, 11, var2.transform);
         }

         if (var2.shape != null) {
            ShapeEntity.ShapeArgs.ADAPTER.encodeWithTag(var1, 2, var2.shape);
         }

         if (var2.rect != null) {
            ShapeEntity.RectArgs.ADAPTER.encodeWithTag(var1, 3, var2.rect);
         }

         if (var2.ellipse != null) {
            ShapeEntity.EllipseArgs.ADAPTER.encodeWithTag(var1, 4, var2.ellipse);
         }

         var1.writeBytes(var2.unknownFields());
      }

      public int encodedSize(ShapeEntity var1) {
         ShapeType var8 = var1.type;
         int var7 = 0;
         int var2;
         if (var8 != null) {
            var2 = ShapeEntity.ShapeType.ADAPTER.encodedSizeWithTag(1, var1.type);
         } else {
            var2 = 0;
         }

         int var3;
         if (var1.styles != null) {
            var3 = ShapeEntity.ShapeStyle.ADAPTER.encodedSizeWithTag(10, var1.styles);
         } else {
            var3 = 0;
         }

         int var4;
         if (var1.transform != null) {
            var4 = Transform.ADAPTER.encodedSizeWithTag(11, var1.transform);
         } else {
            var4 = 0;
         }

         int var5;
         if (var1.shape != null) {
            var5 = ShapeEntity.ShapeArgs.ADAPTER.encodedSizeWithTag(2, var1.shape);
         } else {
            var5 = 0;
         }

         int var6;
         if (var1.rect != null) {
            var6 = ShapeEntity.RectArgs.ADAPTER.encodedSizeWithTag(3, var1.rect);
         } else {
            var6 = 0;
         }

         if (var1.ellipse != null) {
            var7 = ShapeEntity.EllipseArgs.ADAPTER.encodedSizeWithTag(4, var1.ellipse);
         }

         return var2 + var3 + var4 + var5 + var6 + var7 + var1.unknownFields().size();
      }

      public ShapeEntity redact(ShapeEntity var1) {
         Builder var2 = var1.newBuilder();
         if (var2.styles != null) {
            var2.styles = (ShapeStyle)ShapeEntity.ShapeStyle.ADAPTER.redact(var2.styles);
         }

         if (var2.transform != null) {
            var2.transform = (Transform)Transform.ADAPTER.redact(var2.transform);
         }

         if (var2.shape != null) {
            var2.shape = (ShapeArgs)ShapeEntity.ShapeArgs.ADAPTER.redact(var2.shape);
         }

         if (var2.rect != null) {
            var2.rect = (RectArgs)ShapeEntity.RectArgs.ADAPTER.redact(var2.rect);
         }

         if (var2.ellipse != null) {
            var2.ellipse = (EllipseArgs)ShapeEntity.EllipseArgs.ADAPTER.redact(var2.ellipse);
         }

         var2.clearUnknownFields();
         return var2.build();
      }
   }

   public static final class RectArgs extends Message<RectArgs, Builder> {
      public static final ProtoAdapter<RectArgs> ADAPTER = new ProtoAdapter_RectArgs();
      public static final Float DEFAULT_CORNERRADIUS;
      public static final Float DEFAULT_HEIGHT;
      public static final Float DEFAULT_WIDTH;
      public static final Float DEFAULT_X;
      public static final Float DEFAULT_Y;
      private static final long serialVersionUID = 0L;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
         tag = 5
      )
      public final Float cornerRadius;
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
         DEFAULT_CORNERRADIUS = var0;
      }

      public RectArgs(Float var1, Float var2, Float var3, Float var4, Float var5) {
         this(var1, var2, var3, var4, var5, ByteString.EMPTY);
      }

      public RectArgs(Float var1, Float var2, Float var3, Float var4, Float var5, ByteString var6) {
         super(ADAPTER, var6);
         this.x = var1;
         this.y = var2;
         this.width = var3;
         this.height = var4;
         this.cornerRadius = var5;
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof RectArgs)) {
            return false;
         } else {
            RectArgs var3 = (RectArgs)var1;
            if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.x, var3.x) || !Internal.equals(this.y, var3.y) || !Internal.equals(this.width, var3.width) || !Internal.equals(this.height, var3.height) || !Internal.equals(this.cornerRadius, var3.cornerRadius)) {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         int var2 = super.hashCode;
         int var1 = var2;
         if (var2 == 0) {
            int var6 = this.unknownFields().hashCode();
            Float var7 = this.x;
            int var5 = 0;
            if (var7 != null) {
               var1 = var7.hashCode();
            } else {
               var1 = 0;
            }

            var7 = this.y;
            if (var7 != null) {
               var2 = var7.hashCode();
            } else {
               var2 = 0;
            }

            var7 = this.width;
            int var3;
            if (var7 != null) {
               var3 = var7.hashCode();
            } else {
               var3 = 0;
            }

            var7 = this.height;
            int var4;
            if (var7 != null) {
               var4 = var7.hashCode();
            } else {
               var4 = 0;
            }

            var7 = this.cornerRadius;
            if (var7 != null) {
               var5 = var7.hashCode();
            }

            var1 = ((((var6 * 37 + var1) * 37 + var2) * 37 + var3) * 37 + var4) * 37 + var5;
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
         var1.cornerRadius = this.cornerRadius;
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

         if (this.cornerRadius != null) {
            var1.append(", cornerRadius=");
            var1.append(this.cornerRadius);
         }

         var1 = var1.replace(0, 2, "RectArgs{");
         var1.append('}');
         return var1.toString();
      }

      public static final class Builder extends Message.Builder<RectArgs, Builder> {
         public Float cornerRadius;
         public Float height;
         public Float width;
         public Float x;
         public Float y;

         public RectArgs build() {
            return new RectArgs(this.x, this.y, this.width, this.height, this.cornerRadius, super.buildUnknownFields());
         }

         public Builder cornerRadius(Float var1) {
            this.cornerRadius = var1;
            return this;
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

      private static final class ProtoAdapter_RectArgs extends ProtoAdapter<RectArgs> {
         ProtoAdapter_RectArgs() {
            super(FieldEncoding.LENGTH_DELIMITED, RectArgs.class);
         }

         public RectArgs decode(ProtoReader var1) throws IOException {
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
                           if (var2 != 5) {
                              FieldEncoding var5 = var1.peekFieldEncoding();
                              var6.addUnknownField(var2, var5, var5.rawProtoAdapter().decode(var1));
                           } else {
                              var6.cornerRadius((Float)ProtoAdapter.FLOAT.decode(var1));
                           }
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

         public void encode(ProtoWriter var1, RectArgs var2) throws IOException {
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

            if (var2.cornerRadius != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 5, var2.cornerRadius);
            }

            var1.writeBytes(var2.unknownFields());
         }

         public int encodedSize(RectArgs var1) {
            Float var7 = var1.x;
            int var6 = 0;
            int var2;
            if (var7 != null) {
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

            int var5;
            if (var1.height != null) {
               var5 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, var1.height);
            } else {
               var5 = 0;
            }

            if (var1.cornerRadius != null) {
               var6 = ProtoAdapter.FLOAT.encodedSizeWithTag(5, var1.cornerRadius);
            }

            return var2 + var3 + var4 + var5 + var6 + var1.unknownFields().size();
         }

         public RectArgs redact(RectArgs var1) {
            Builder var2 = var1.newBuilder();
            var2.clearUnknownFields();
            return var2.build();
         }
      }
   }

   public static final class ShapeArgs extends Message<ShapeArgs, Builder> {
      public static final ProtoAdapter<ShapeArgs> ADAPTER = new ProtoAdapter_ShapeArgs();
      public static final String DEFAULT_D = "";
      private static final long serialVersionUID = 0L;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#STRING",
         tag = 1
      )
      public final String d;

      public ShapeArgs(String var1) {
         this(var1, ByteString.EMPTY);
      }

      public ShapeArgs(String var1, ByteString var2) {
         super(ADAPTER, var2);
         this.d = var1;
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof ShapeArgs)) {
            return false;
         } else {
            ShapeArgs var3 = (ShapeArgs)var1;
            if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.d, var3.d)) {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         int var2 = super.hashCode;
         int var1 = var2;
         if (var2 == 0) {
            var2 = this.unknownFields().hashCode();
            String var3 = this.d;
            if (var3 != null) {
               var1 = var3.hashCode();
            } else {
               var1 = 0;
            }

            var1 += var2 * 37;
            super.hashCode = var1;
         }

         return var1;
      }

      public Builder newBuilder() {
         Builder var1 = new Builder();
         var1.d = this.d;
         var1.addUnknownFields(this.unknownFields());
         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.d != null) {
            var1.append(", d=");
            var1.append(this.d);
         }

         var1 = var1.replace(0, 2, "ShapeArgs{");
         var1.append('}');
         return var1.toString();
      }

      public static final class Builder extends Message.Builder<ShapeArgs, Builder> {
         public String d;

         public ShapeArgs build() {
            return new ShapeArgs(this.d, super.buildUnknownFields());
         }

         public Builder d(String var1) {
            this.d = var1;
            return this;
         }
      }

      private static final class ProtoAdapter_ShapeArgs extends ProtoAdapter<ShapeArgs> {
         ProtoAdapter_ShapeArgs() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeArgs.class);
         }

         public ShapeArgs decode(ProtoReader var1) throws IOException {
            Builder var6 = new Builder();
            long var3 = var1.beginMessage();

            while(true) {
               int var2 = var1.nextTag();
               if (var2 == -1) {
                  var1.endMessage(var3);
                  return var6.build();
               }

               if (var2 != 1) {
                  FieldEncoding var5 = var1.peekFieldEncoding();
                  var6.addUnknownField(var2, var5, var5.rawProtoAdapter().decode(var1));
               } else {
                  var6.d((String)ProtoAdapter.STRING.decode(var1));
               }
            }
         }

         public void encode(ProtoWriter var1, ShapeArgs var2) throws IOException {
            if (var2.d != null) {
               ProtoAdapter.STRING.encodeWithTag(var1, 1, var2.d);
            }

            var1.writeBytes(var2.unknownFields());
         }

         public int encodedSize(ShapeArgs var1) {
            int var2;
            if (var1.d != null) {
               var2 = ProtoAdapter.STRING.encodedSizeWithTag(1, var1.d);
            } else {
               var2 = 0;
            }

            return var2 + var1.unknownFields().size();
         }

         public ShapeArgs redact(ShapeArgs var1) {
            Builder var2 = var1.newBuilder();
            var2.clearUnknownFields();
            return var2.build();
         }
      }
   }

   public static final class ShapeStyle extends Message<ShapeStyle, Builder> {
      public static final ProtoAdapter<ShapeStyle> ADAPTER = new ProtoAdapter_ShapeStyle();
      public static final LineCap DEFAULT_LINECAP;
      public static final Float DEFAULT_LINEDASHI;
      public static final Float DEFAULT_LINEDASHII;
      public static final Float DEFAULT_LINEDASHIII;
      public static final LineJoin DEFAULT_LINEJOIN;
      public static final Float DEFAULT_MITERLIMIT;
      public static final Float DEFAULT_STROKEWIDTH;
      private static final long serialVersionUID = 0L;
      @WireField(
         adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor#ADAPTER",
         tag = 1
      )
      public final RGBAColor fill;
      @WireField(
         adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap#ADAPTER",
         tag = 4
      )
      public final LineCap lineCap;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
         tag = 7
      )
      public final Float lineDashI;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
         tag = 8
      )
      public final Float lineDashII;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
         tag = 9
      )
      public final Float lineDashIII;
      @WireField(
         adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin#ADAPTER",
         tag = 5
      )
      public final LineJoin lineJoin;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
         tag = 6
      )
      public final Float miterLimit;
      @WireField(
         adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor#ADAPTER",
         tag = 2
      )
      public final RGBAColor stroke;
      @WireField(
         adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
         tag = 3
      )
      public final Float strokeWidth;

      static {
         Float var0 = 0.0F;
         DEFAULT_STROKEWIDTH = var0;
         DEFAULT_LINECAP = ShapeEntity.ShapeStyle.LineCap.LineCap_BUTT;
         DEFAULT_LINEJOIN = ShapeEntity.ShapeStyle.LineJoin.LineJoin_MITER;
         DEFAULT_MITERLIMIT = var0;
         DEFAULT_LINEDASHI = var0;
         DEFAULT_LINEDASHII = var0;
         DEFAULT_LINEDASHIII = var0;
      }

      public ShapeStyle(RGBAColor var1, RGBAColor var2, Float var3, LineCap var4, LineJoin var5, Float var6, Float var7, Float var8, Float var9) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, var9, ByteString.EMPTY);
      }

      public ShapeStyle(RGBAColor var1, RGBAColor var2, Float var3, LineCap var4, LineJoin var5, Float var6, Float var7, Float var8, Float var9, ByteString var10) {
         super(ADAPTER, var10);
         this.fill = var1;
         this.stroke = var2;
         this.strokeWidth = var3;
         this.lineCap = var4;
         this.lineJoin = var5;
         this.miterLimit = var6;
         this.lineDashI = var7;
         this.lineDashII = var8;
         this.lineDashIII = var9;
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof ShapeStyle)) {
            return false;
         } else {
            ShapeStyle var3 = (ShapeStyle)var1;
            if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.fill, var3.fill) || !Internal.equals(this.stroke, var3.stroke) || !Internal.equals(this.strokeWidth, var3.strokeWidth) || !Internal.equals(this.lineCap, var3.lineCap) || !Internal.equals(this.lineJoin, var3.lineJoin) || !Internal.equals(this.miterLimit, var3.miterLimit) || !Internal.equals(this.lineDashI, var3.lineDashI) || !Internal.equals(this.lineDashII, var3.lineDashII) || !Internal.equals(this.lineDashIII, var3.lineDashIII)) {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         int var2 = super.hashCode;
         int var1 = var2;
         if (var2 == 0) {
            int var10 = this.unknownFields().hashCode();
            RGBAColor var11 = this.fill;
            int var9 = 0;
            if (var11 != null) {
               var1 = var11.hashCode();
            } else {
               var1 = 0;
            }

            var11 = this.stroke;
            if (var11 != null) {
               var2 = var11.hashCode();
            } else {
               var2 = 0;
            }

            Float var12 = this.strokeWidth;
            int var3;
            if (var12 != null) {
               var3 = var12.hashCode();
            } else {
               var3 = 0;
            }

            LineCap var13 = this.lineCap;
            int var4;
            if (var13 != null) {
               var4 = var13.hashCode();
            } else {
               var4 = 0;
            }

            LineJoin var14 = this.lineJoin;
            int var5;
            if (var14 != null) {
               var5 = var14.hashCode();
            } else {
               var5 = 0;
            }

            var12 = this.miterLimit;
            int var6;
            if (var12 != null) {
               var6 = var12.hashCode();
            } else {
               var6 = 0;
            }

            var12 = this.lineDashI;
            int var7;
            if (var12 != null) {
               var7 = var12.hashCode();
            } else {
               var7 = 0;
            }

            var12 = this.lineDashII;
            int var8;
            if (var12 != null) {
               var8 = var12.hashCode();
            } else {
               var8 = 0;
            }

            var12 = this.lineDashIII;
            if (var12 != null) {
               var9 = var12.hashCode();
            }

            var1 = ((((((((var10 * 37 + var1) * 37 + var2) * 37 + var3) * 37 + var4) * 37 + var5) * 37 + var6) * 37 + var7) * 37 + var8) * 37 + var9;
            super.hashCode = var1;
         }

         return var1;
      }

      public Builder newBuilder() {
         Builder var1 = new Builder();
         var1.fill = this.fill;
         var1.stroke = this.stroke;
         var1.strokeWidth = this.strokeWidth;
         var1.lineCap = this.lineCap;
         var1.lineJoin = this.lineJoin;
         var1.miterLimit = this.miterLimit;
         var1.lineDashI = this.lineDashI;
         var1.lineDashII = this.lineDashII;
         var1.lineDashIII = this.lineDashIII;
         var1.addUnknownFields(this.unknownFields());
         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.fill != null) {
            var1.append(", fill=");
            var1.append(this.fill);
         }

         if (this.stroke != null) {
            var1.append(", stroke=");
            var1.append(this.stroke);
         }

         if (this.strokeWidth != null) {
            var1.append(", strokeWidth=");
            var1.append(this.strokeWidth);
         }

         if (this.lineCap != null) {
            var1.append(", lineCap=");
            var1.append(this.lineCap);
         }

         if (this.lineJoin != null) {
            var1.append(", lineJoin=");
            var1.append(this.lineJoin);
         }

         if (this.miterLimit != null) {
            var1.append(", miterLimit=");
            var1.append(this.miterLimit);
         }

         if (this.lineDashI != null) {
            var1.append(", lineDashI=");
            var1.append(this.lineDashI);
         }

         if (this.lineDashII != null) {
            var1.append(", lineDashII=");
            var1.append(this.lineDashII);
         }

         if (this.lineDashIII != null) {
            var1.append(", lineDashIII=");
            var1.append(this.lineDashIII);
         }

         var1 = var1.replace(0, 2, "ShapeStyle{");
         var1.append('}');
         return var1.toString();
      }

      public static final class Builder extends Message.Builder<ShapeStyle, Builder> {
         public RGBAColor fill;
         public LineCap lineCap;
         public Float lineDashI;
         public Float lineDashII;
         public Float lineDashIII;
         public LineJoin lineJoin;
         public Float miterLimit;
         public RGBAColor stroke;
         public Float strokeWidth;

         public ShapeStyle build() {
            return new ShapeStyle(this.fill, this.stroke, this.strokeWidth, this.lineCap, this.lineJoin, this.miterLimit, this.lineDashI, this.lineDashII, this.lineDashIII, super.buildUnknownFields());
         }

         public Builder fill(RGBAColor var1) {
            this.fill = var1;
            return this;
         }

         public Builder lineCap(LineCap var1) {
            this.lineCap = var1;
            return this;
         }

         public Builder lineDashI(Float var1) {
            this.lineDashI = var1;
            return this;
         }

         public Builder lineDashII(Float var1) {
            this.lineDashII = var1;
            return this;
         }

         public Builder lineDashIII(Float var1) {
            this.lineDashIII = var1;
            return this;
         }

         public Builder lineJoin(LineJoin var1) {
            this.lineJoin = var1;
            return this;
         }

         public Builder miterLimit(Float var1) {
            this.miterLimit = var1;
            return this;
         }

         public Builder stroke(RGBAColor var1) {
            this.stroke = var1;
            return this;
         }

         public Builder strokeWidth(Float var1) {
            this.strokeWidth = var1;
            return this;
         }
      }

      public static enum LineCap implements WireEnum {
         private static final LineCap[] $VALUES = $values();
         public static final ProtoAdapter<LineCap> ADAPTER = ProtoAdapter.newEnumAdapter(LineCap.class);
         LineCap_BUTT(0),
         LineCap_ROUND(1),
         LineCap_SQUARE(2);

         private final int value;

         // $FF: synthetic method
         private static LineCap[] $values() {
            return new LineCap[]{LineCap_BUTT, LineCap_ROUND, LineCap_SQUARE};
         }

         private LineCap(int var3) {
            this.value = var3;
         }

         public static LineCap fromValue(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : LineCap_SQUARE;
               } else {
                  return LineCap_ROUND;
               }
            } else {
               return LineCap_BUTT;
            }
         }

         public int getValue() {
            return this.value;
         }
      }

      public static enum LineJoin implements WireEnum {
         private static final LineJoin[] $VALUES = $values();
         public static final ProtoAdapter<LineJoin> ADAPTER = ProtoAdapter.newEnumAdapter(LineJoin.class);
         LineJoin_BEVEL(2),
         LineJoin_MITER(0),
         LineJoin_ROUND(1);

         private final int value;

         // $FF: synthetic method
         private static LineJoin[] $values() {
            return new LineJoin[]{LineJoin_MITER, LineJoin_ROUND, LineJoin_BEVEL};
         }

         private LineJoin(int var3) {
            this.value = var3;
         }

         public static LineJoin fromValue(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : LineJoin_BEVEL;
               } else {
                  return LineJoin_ROUND;
               }
            } else {
               return LineJoin_MITER;
            }
         }

         public int getValue() {
            return this.value;
         }
      }

      private static final class ProtoAdapter_ShapeStyle extends ProtoAdapter<ShapeStyle> {
         ProtoAdapter_ShapeStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeStyle.class);
         }

         public ShapeStyle decode(ProtoReader var1) throws IOException {
            Builder var5 = new Builder();
            long var3 = var1.beginMessage();

            while(true) {
               int var2 = var1.nextTag();
               if (var2 == -1) {
                  var1.endMessage(var3);
                  return var5.build();
               }

               switch (var2) {
                  case 1:
                     var5.fill((RGBAColor)ShapeEntity.ShapeStyle.RGBAColor.ADAPTER.decode(var1));
                     break;
                  case 2:
                     var5.stroke((RGBAColor)ShapeEntity.ShapeStyle.RGBAColor.ADAPTER.decode(var1));
                     break;
                  case 3:
                     var5.strokeWidth((Float)ProtoAdapter.FLOAT.decode(var1));
                     break;
                  case 4:
                     try {
                        var5.lineCap((LineCap)ShapeEntity.ShapeStyle.LineCap.ADAPTER.decode(var1));
                     } catch (ProtoAdapter.EnumConstantNotFoundException var7) {
                        var5.addUnknownField(var2, FieldEncoding.VARINT, (long)var7.value);
                     }
                     break;
                  case 5:
                     try {
                        var5.lineJoin((LineJoin)ShapeEntity.ShapeStyle.LineJoin.ADAPTER.decode(var1));
                     } catch (ProtoAdapter.EnumConstantNotFoundException var8) {
                        var5.addUnknownField(var2, FieldEncoding.VARINT, (long)var8.value);
                     }
                     break;
                  case 6:
                     var5.miterLimit((Float)ProtoAdapter.FLOAT.decode(var1));
                     break;
                  case 7:
                     var5.lineDashI((Float)ProtoAdapter.FLOAT.decode(var1));
                     break;
                  case 8:
                     var5.lineDashII((Float)ProtoAdapter.FLOAT.decode(var1));
                     break;
                  case 9:
                     var5.lineDashIII((Float)ProtoAdapter.FLOAT.decode(var1));
                     break;
                  default:
                     FieldEncoding var6 = var1.peekFieldEncoding();
                     var5.addUnknownField(var2, var6, var6.rawProtoAdapter().decode(var1));
               }
            }
         }

         public void encode(ProtoWriter var1, ShapeStyle var2) throws IOException {
            if (var2.fill != null) {
               ShapeEntity.ShapeStyle.RGBAColor.ADAPTER.encodeWithTag(var1, 1, var2.fill);
            }

            if (var2.stroke != null) {
               ShapeEntity.ShapeStyle.RGBAColor.ADAPTER.encodeWithTag(var1, 2, var2.stroke);
            }

            if (var2.strokeWidth != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 3, var2.strokeWidth);
            }

            if (var2.lineCap != null) {
               ShapeEntity.ShapeStyle.LineCap.ADAPTER.encodeWithTag(var1, 4, var2.lineCap);
            }

            if (var2.lineJoin != null) {
               ShapeEntity.ShapeStyle.LineJoin.ADAPTER.encodeWithTag(var1, 5, var2.lineJoin);
            }

            if (var2.miterLimit != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 6, var2.miterLimit);
            }

            if (var2.lineDashI != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 7, var2.lineDashI);
            }

            if (var2.lineDashII != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 8, var2.lineDashII);
            }

            if (var2.lineDashIII != null) {
               ProtoAdapter.FLOAT.encodeWithTag(var1, 9, var2.lineDashIII);
            }

            var1.writeBytes(var2.unknownFields());
         }

         public int encodedSize(ShapeStyle var1) {
            RGBAColor var11 = var1.fill;
            int var10 = 0;
            int var2;
            if (var11 != null) {
               var2 = ShapeEntity.ShapeStyle.RGBAColor.ADAPTER.encodedSizeWithTag(1, var1.fill);
            } else {
               var2 = 0;
            }

            int var3;
            if (var1.stroke != null) {
               var3 = ShapeEntity.ShapeStyle.RGBAColor.ADAPTER.encodedSizeWithTag(2, var1.stroke);
            } else {
               var3 = 0;
            }

            int var4;
            if (var1.strokeWidth != null) {
               var4 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, var1.strokeWidth);
            } else {
               var4 = 0;
            }

            int var5;
            if (var1.lineCap != null) {
               var5 = ShapeEntity.ShapeStyle.LineCap.ADAPTER.encodedSizeWithTag(4, var1.lineCap);
            } else {
               var5 = 0;
            }

            int var6;
            if (var1.lineJoin != null) {
               var6 = ShapeEntity.ShapeStyle.LineJoin.ADAPTER.encodedSizeWithTag(5, var1.lineJoin);
            } else {
               var6 = 0;
            }

            int var7;
            if (var1.miterLimit != null) {
               var7 = ProtoAdapter.FLOAT.encodedSizeWithTag(6, var1.miterLimit);
            } else {
               var7 = 0;
            }

            int var8;
            if (var1.lineDashI != null) {
               var8 = ProtoAdapter.FLOAT.encodedSizeWithTag(7, var1.lineDashI);
            } else {
               var8 = 0;
            }

            int var9;
            if (var1.lineDashII != null) {
               var9 = ProtoAdapter.FLOAT.encodedSizeWithTag(8, var1.lineDashII);
            } else {
               var9 = 0;
            }

            if (var1.lineDashIII != null) {
               var10 = ProtoAdapter.FLOAT.encodedSizeWithTag(9, var1.lineDashIII);
            }

            return var2 + var3 + var4 + var5 + var6 + var7 + var8 + var9 + var10 + var1.unknownFields().size();
         }

         public ShapeStyle redact(ShapeStyle var1) {
            Builder var2 = var1.newBuilder();
            if (var2.fill != null) {
               var2.fill = (RGBAColor)ShapeEntity.ShapeStyle.RGBAColor.ADAPTER.redact(var2.fill);
            }

            if (var2.stroke != null) {
               var2.stroke = (RGBAColor)ShapeEntity.ShapeStyle.RGBAColor.ADAPTER.redact(var2.stroke);
            }

            var2.clearUnknownFields();
            return var2.build();
         }
      }

      public static final class RGBAColor extends Message<RGBAColor, Builder> {
         public static final ProtoAdapter<RGBAColor> ADAPTER = new ProtoAdapter_RGBAColor();
         public static final Float DEFAULT_A;
         public static final Float DEFAULT_B;
         public static final Float DEFAULT_G;
         public static final Float DEFAULT_R;
         private static final long serialVersionUID = 0L;
         @WireField(
            adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
            tag = 4
         )
         public final Float a;
         @WireField(
            adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
            tag = 3
         )
         public final Float b;
         @WireField(
            adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
            tag = 2
         )
         public final Float g;
         @WireField(
            adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
            tag = 1
         )
         public final Float r;

         static {
            Float var0 = 0.0F;
            DEFAULT_R = var0;
            DEFAULT_G = var0;
            DEFAULT_B = var0;
            DEFAULT_A = var0;
         }

         public RGBAColor(Float var1, Float var2, Float var3, Float var4) {
            this(var1, var2, var3, var4, ByteString.EMPTY);
         }

         public RGBAColor(Float var1, Float var2, Float var3, Float var4, ByteString var5) {
            super(ADAPTER, var5);
            this.r = var1;
            this.g = var2;
            this.b = var3;
            this.a = var4;
         }

         public boolean equals(Object var1) {
            boolean var2 = true;
            if (var1 == this) {
               return true;
            } else if (!(var1 instanceof RGBAColor)) {
               return false;
            } else {
               RGBAColor var3 = (RGBAColor)var1;
               if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.r, var3.r) || !Internal.equals(this.g, var3.g) || !Internal.equals(this.b, var3.b) || !Internal.equals(this.a, var3.a)) {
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
               Float var6 = this.r;
               int var4 = 0;
               if (var6 != null) {
                  var1 = var6.hashCode();
               } else {
                  var1 = 0;
               }

               var6 = this.g;
               if (var6 != null) {
                  var2 = var6.hashCode();
               } else {
                  var2 = 0;
               }

               var6 = this.b;
               int var3;
               if (var6 != null) {
                  var3 = var6.hashCode();
               } else {
                  var3 = 0;
               }

               var6 = this.a;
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
            var1.r = this.r;
            var1.g = this.g;
            var1.b = this.b;
            var1.a = this.a;
            var1.addUnknownFields(this.unknownFields());
            return var1;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            if (this.r != null) {
               var1.append(", r=");
               var1.append(this.r);
            }

            if (this.g != null) {
               var1.append(", g=");
               var1.append(this.g);
            }

            if (this.b != null) {
               var1.append(", b=");
               var1.append(this.b);
            }

            if (this.a != null) {
               var1.append(", a=");
               var1.append(this.a);
            }

            var1 = var1.replace(0, 2, "RGBAColor{");
            var1.append('}');
            return var1.toString();
         }

         public static final class Builder extends Message.Builder<RGBAColor, Builder> {
            public Float a;
            public Float b;
            public Float g;
            public Float r;

            public Builder a(Float var1) {
               this.a = var1;
               return this;
            }

            public Builder b(Float var1) {
               this.b = var1;
               return this;
            }

            public RGBAColor build() {
               return new RGBAColor(this.r, this.g, this.b, this.a, super.buildUnknownFields());
            }

            public Builder g(Float var1) {
               this.g = var1;
               return this;
            }

            public Builder r(Float var1) {
               this.r = var1;
               return this;
            }
         }

         private static final class ProtoAdapter_RGBAColor extends ProtoAdapter<RGBAColor> {
            ProtoAdapter_RGBAColor() {
               super(FieldEncoding.LENGTH_DELIMITED, RGBAColor.class);
            }

            public RGBAColor decode(ProtoReader var1) throws IOException {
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
                              var6.a((Float)ProtoAdapter.FLOAT.decode(var1));
                           }
                        } else {
                           var6.b((Float)ProtoAdapter.FLOAT.decode(var1));
                        }
                     } else {
                        var6.g((Float)ProtoAdapter.FLOAT.decode(var1));
                     }
                  } else {
                     var6.r((Float)ProtoAdapter.FLOAT.decode(var1));
                  }
               }
            }

            public void encode(ProtoWriter var1, RGBAColor var2) throws IOException {
               if (var2.r != null) {
                  ProtoAdapter.FLOAT.encodeWithTag(var1, 1, var2.r);
               }

               if (var2.g != null) {
                  ProtoAdapter.FLOAT.encodeWithTag(var1, 2, var2.g);
               }

               if (var2.b != null) {
                  ProtoAdapter.FLOAT.encodeWithTag(var1, 3, var2.b);
               }

               if (var2.a != null) {
                  ProtoAdapter.FLOAT.encodeWithTag(var1, 4, var2.a);
               }

               var1.writeBytes(var2.unknownFields());
            }

            public int encodedSize(RGBAColor var1) {
               Float var6 = var1.r;
               int var5 = 0;
               int var2;
               if (var6 != null) {
                  var2 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, var1.r);
               } else {
                  var2 = 0;
               }

               int var3;
               if (var1.g != null) {
                  var3 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, var1.g);
               } else {
                  var3 = 0;
               }

               int var4;
               if (var1.b != null) {
                  var4 = ProtoAdapter.FLOAT.encodedSizeWithTag(3, var1.b);
               } else {
                  var4 = 0;
               }

               if (var1.a != null) {
                  var5 = ProtoAdapter.FLOAT.encodedSizeWithTag(4, var1.a);
               }

               return var2 + var3 + var4 + var5 + var1.unknownFields().size();
            }

            public RGBAColor redact(RGBAColor var1) {
               Builder var2 = var1.newBuilder();
               var2.clearUnknownFields();
               return var2.build();
            }
         }
      }
   }

   public static enum ShapeType implements WireEnum {
      private static final ShapeType[] $VALUES = $values();
      public static final ProtoAdapter<ShapeType> ADAPTER = ProtoAdapter.newEnumAdapter(ShapeType.class);
      ELLIPSE(2),
      KEEP(3),
      RECT(1),
      SHAPE(0);

      private final int value;

      // $FF: synthetic method
      private static ShapeType[] $values() {
         return new ShapeType[]{SHAPE, RECT, ELLIPSE, KEEP};
      }

      private ShapeType(int var3) {
         this.value = var3;
      }

      public static ShapeType fromValue(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  return var0 != 3 ? null : KEEP;
               } else {
                  return ELLIPSE;
               }
            } else {
               return RECT;
            }
         } else {
            return SHAPE;
         }
      }

      public int getValue() {
         return this.value;
      }
   }
}
