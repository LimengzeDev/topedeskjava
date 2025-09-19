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

public final class SpriteEntity extends Message<SpriteEntity, Builder> {
   public static final ProtoAdapter<SpriteEntity> ADAPTER = new ProtoAdapter_SpriteEntity();
   public static final String DEFAULT_IMAGEKEY = "";
   public static final String DEFAULT_MATTEKEY = "";
   private static final long serialVersionUID = 0L;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.FrameEntity#ADAPTER",
      label = WireField.Label.REPEATED,
      tag = 2
   )
   public final List<FrameEntity> frames;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#STRING",
      tag = 1
   )
   public final String imageKey;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#STRING",
      tag = 3
   )
   public final String matteKey;

   public SpriteEntity(String var1, List<FrameEntity> var2, String var3) {
      this(var1, var2, var3, ByteString.EMPTY);
   }

   public SpriteEntity(String var1, List<FrameEntity> var2, String var3, ByteString var4) {
      super(ADAPTER, var4);
      this.imageKey = var1;
      this.frames = Internal.immutableCopyOf("frames", var2);
      this.matteKey = var3;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof SpriteEntity)) {
         return false;
      } else {
         SpriteEntity var3 = (SpriteEntity)var1;
         if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.imageKey, var3.imageKey) || !this.frames.equals(var3.frames) || !Internal.equals(this.matteKey, var3.matteKey)) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      int var2 = super.hashCode;
      int var1 = var2;
      if (var2 == 0) {
         int var3 = this.unknownFields().hashCode();
         String var5 = this.imageKey;
         var2 = 0;
         if (var5 != null) {
            var1 = var5.hashCode();
         } else {
            var1 = 0;
         }

         int var4 = this.frames.hashCode();
         var5 = this.matteKey;
         if (var5 != null) {
            var2 = var5.hashCode();
         }

         var1 = ((var3 * 37 + var1) * 37 + var4) * 37 + var2;
         super.hashCode = var1;
      }

      return var1;
   }

   public Builder newBuilder() {
      Builder var1 = new Builder();
      var1.imageKey = this.imageKey;
      var1.frames = Internal.copyOf("frames", this.frames);
      var1.matteKey = this.matteKey;
      var1.addUnknownFields(this.unknownFields());
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.imageKey != null) {
         var1.append(", imageKey=");
         var1.append(this.imageKey);
      }

      if (!this.frames.isEmpty()) {
         var1.append(", frames=");
         var1.append(this.frames);
      }

      if (this.matteKey != null) {
         var1.append(", matteKey=");
         var1.append(this.matteKey);
      }

      var1 = var1.replace(0, 2, "SpriteEntity{");
      var1.append('}');
      return var1.toString();
   }

   public static final class Builder extends Message.Builder<SpriteEntity, Builder> {
      public List<FrameEntity> frames = Internal.newMutableList();
      public String imageKey;
      public String matteKey;

      public SpriteEntity build() {
         return new SpriteEntity(this.imageKey, this.frames, this.matteKey, super.buildUnknownFields());
      }

      public Builder frames(List<FrameEntity> var1) {
         Internal.checkElementsNotNull(var1);
         this.frames = var1;
         return this;
      }

      public Builder imageKey(String var1) {
         this.imageKey = var1;
         return this;
      }

      public Builder matteKey(String var1) {
         this.matteKey = var1;
         return this;
      }
   }

   private static final class ProtoAdapter_SpriteEntity extends ProtoAdapter<SpriteEntity> {
      ProtoAdapter_SpriteEntity() {
         super(FieldEncoding.LENGTH_DELIMITED, SpriteEntity.class);
      }

      public SpriteEntity decode(ProtoReader var1) throws IOException {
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
                     FieldEncoding var5 = var1.peekFieldEncoding();
                     var6.addUnknownField(var2, var5, var5.rawProtoAdapter().decode(var1));
                  } else {
                     var6.matteKey((String)ProtoAdapter.STRING.decode(var1));
                  }
               } else {
                  var6.frames.add(FrameEntity.ADAPTER.decode(var1));
               }
            } else {
               var6.imageKey((String)ProtoAdapter.STRING.decode(var1));
            }
         }
      }

      public void encode(ProtoWriter var1, SpriteEntity var2) throws IOException {
         if (var2.imageKey != null) {
            ProtoAdapter.STRING.encodeWithTag(var1, 1, var2.imageKey);
         }

         FrameEntity.ADAPTER.asRepeated().encodeWithTag(var1, 2, var2.frames);
         if (var2.matteKey != null) {
            ProtoAdapter.STRING.encodeWithTag(var1, 3, var2.matteKey);
         }

         var1.writeBytes(var2.unknownFields());
      }

      public int encodedSize(SpriteEntity var1) {
         String var5 = var1.imageKey;
         int var3 = 0;
         int var2;
         if (var5 != null) {
            var2 = ProtoAdapter.STRING.encodedSizeWithTag(1, var1.imageKey);
         } else {
            var2 = 0;
         }

         int var4 = FrameEntity.ADAPTER.asRepeated().encodedSizeWithTag(2, var1.frames);
         if (var1.matteKey != null) {
            var3 = ProtoAdapter.STRING.encodedSizeWithTag(3, var1.matteKey);
         }

         return var2 + var4 + var3 + var1.unknownFields().size();
      }

      public SpriteEntity redact(SpriteEntity var1) {
         Builder var2 = var1.newBuilder();
         Internal.redactElements(var2.frames, FrameEntity.ADAPTER);
         var2.clearUnknownFields();
         return var2.build();
      }
   }
}
