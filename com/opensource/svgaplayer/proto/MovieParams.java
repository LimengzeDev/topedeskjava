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

public final class MovieParams extends Message<MovieParams, Builder> {
   public static final ProtoAdapter<MovieParams> ADAPTER = new ProtoAdapter_MovieParams();
   public static final Integer DEFAULT_FPS;
   public static final Integer DEFAULT_FRAMES;
   public static final Float DEFAULT_VIEWBOXHEIGHT;
   public static final Float DEFAULT_VIEWBOXWIDTH;
   private static final long serialVersionUID = 0L;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#INT32",
      tag = 3
   )
   public final Integer fps;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#INT32",
      tag = 4
   )
   public final Integer frames;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 2
   )
   public final Float viewBoxHeight;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#FLOAT",
      tag = 1
   )
   public final Float viewBoxWidth;

   static {
      Float var0 = 0.0F;
      DEFAULT_VIEWBOXWIDTH = var0;
      DEFAULT_VIEWBOXHEIGHT = var0;
      Integer var1 = 0;
      DEFAULT_FPS = var1;
      DEFAULT_FRAMES = var1;
   }

   public MovieParams(Float var1, Float var2, Integer var3, Integer var4) {
      this(var1, var2, var3, var4, ByteString.EMPTY);
   }

   public MovieParams(Float var1, Float var2, Integer var3, Integer var4, ByteString var5) {
      super(ADAPTER, var5);
      this.viewBoxWidth = var1;
      this.viewBoxHeight = var2;
      this.fps = var3;
      this.frames = var4;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof MovieParams)) {
         return false;
      } else {
         MovieParams var3 = (MovieParams)var1;
         if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.viewBoxWidth, var3.viewBoxWidth) || !Internal.equals(this.viewBoxHeight, var3.viewBoxHeight) || !Internal.equals(this.fps, var3.fps) || !Internal.equals(this.frames, var3.frames)) {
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
         Float var6 = this.viewBoxWidth;
         int var4 = 0;
         if (var6 != null) {
            var1 = var6.hashCode();
         } else {
            var1 = 0;
         }

         var6 = this.viewBoxHeight;
         if (var6 != null) {
            var2 = var6.hashCode();
         } else {
            var2 = 0;
         }

         Integer var7 = this.fps;
         int var3;
         if (var7 != null) {
            var3 = var7.hashCode();
         } else {
            var3 = 0;
         }

         var7 = this.frames;
         if (var7 != null) {
            var4 = var7.hashCode();
         }

         var1 = (((var5 * 37 + var1) * 37 + var2) * 37 + var3) * 37 + var4;
         super.hashCode = var1;
      }

      return var1;
   }

   public Builder newBuilder() {
      Builder var1 = new Builder();
      var1.viewBoxWidth = this.viewBoxWidth;
      var1.viewBoxHeight = this.viewBoxHeight;
      var1.fps = this.fps;
      var1.frames = this.frames;
      var1.addUnknownFields(this.unknownFields());
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.viewBoxWidth != null) {
         var1.append(", viewBoxWidth=");
         var1.append(this.viewBoxWidth);
      }

      if (this.viewBoxHeight != null) {
         var1.append(", viewBoxHeight=");
         var1.append(this.viewBoxHeight);
      }

      if (this.fps != null) {
         var1.append(", fps=");
         var1.append(this.fps);
      }

      if (this.frames != null) {
         var1.append(", frames=");
         var1.append(this.frames);
      }

      var1 = var1.replace(0, 2, "MovieParams{");
      var1.append('}');
      return var1.toString();
   }

   public static final class Builder extends Message.Builder<MovieParams, Builder> {
      public Integer fps;
      public Integer frames;
      public Float viewBoxHeight;
      public Float viewBoxWidth;

      public MovieParams build() {
         return new MovieParams(this.viewBoxWidth, this.viewBoxHeight, this.fps, this.frames, super.buildUnknownFields());
      }

      public Builder fps(Integer var1) {
         this.fps = var1;
         return this;
      }

      public Builder frames(Integer var1) {
         this.frames = var1;
         return this;
      }

      public Builder viewBoxHeight(Float var1) {
         this.viewBoxHeight = var1;
         return this;
      }

      public Builder viewBoxWidth(Float var1) {
         this.viewBoxWidth = var1;
         return this;
      }
   }

   private static final class ProtoAdapter_MovieParams extends ProtoAdapter<MovieParams> {
      ProtoAdapter_MovieParams() {
         super(FieldEncoding.LENGTH_DELIMITED, MovieParams.class);
      }

      public MovieParams decode(ProtoReader var1) throws IOException {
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
                        var5.frames((Integer)ProtoAdapter.INT32.decode(var1));
                     }
                  } else {
                     var5.fps((Integer)ProtoAdapter.INT32.decode(var1));
                  }
               } else {
                  var5.viewBoxHeight((Float)ProtoAdapter.FLOAT.decode(var1));
               }
            } else {
               var5.viewBoxWidth((Float)ProtoAdapter.FLOAT.decode(var1));
            }
         }
      }

      public void encode(ProtoWriter var1, MovieParams var2) throws IOException {
         if (var2.viewBoxWidth != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 1, var2.viewBoxWidth);
         }

         if (var2.viewBoxHeight != null) {
            ProtoAdapter.FLOAT.encodeWithTag(var1, 2, var2.viewBoxHeight);
         }

         if (var2.fps != null) {
            ProtoAdapter.INT32.encodeWithTag(var1, 3, var2.fps);
         }

         if (var2.frames != null) {
            ProtoAdapter.INT32.encodeWithTag(var1, 4, var2.frames);
         }

         var1.writeBytes(var2.unknownFields());
      }

      public int encodedSize(MovieParams var1) {
         Float var6 = var1.viewBoxWidth;
         int var5 = 0;
         int var2;
         if (var6 != null) {
            var2 = ProtoAdapter.FLOAT.encodedSizeWithTag(1, var1.viewBoxWidth);
         } else {
            var2 = 0;
         }

         int var3;
         if (var1.viewBoxHeight != null) {
            var3 = ProtoAdapter.FLOAT.encodedSizeWithTag(2, var1.viewBoxHeight);
         } else {
            var3 = 0;
         }

         int var4;
         if (var1.fps != null) {
            var4 = ProtoAdapter.INT32.encodedSizeWithTag(3, var1.fps);
         } else {
            var4 = 0;
         }

         if (var1.frames != null) {
            var5 = ProtoAdapter.INT32.encodedSizeWithTag(4, var1.frames);
         }

         return var2 + var3 + var4 + var5 + var1.unknownFields().size();
      }

      public MovieParams redact(MovieParams var1) {
         Builder var2 = var1.newBuilder();
         var2.clearUnknownFields();
         return var2.build();
      }
   }
}
