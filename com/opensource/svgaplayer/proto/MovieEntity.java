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
import java.util.Map;
import okio.ByteString;

public final class MovieEntity extends Message<MovieEntity, Builder> {
   public static final ProtoAdapter<MovieEntity> ADAPTER = new ProtoAdapter_MovieEntity();
   public static final String DEFAULT_VERSION = "";
   private static final long serialVersionUID = 0L;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.AudioEntity#ADAPTER",
      label = WireField.Label.REPEATED,
      tag = 5
   )
   public final List<AudioEntity> audios;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#BYTES",
      keyAdapter = "com.squareup.wire.ProtoAdapter#STRING",
      tag = 3
   )
   public final Map<String, ByteString> images;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.MovieParams#ADAPTER",
      tag = 2
   )
   public final MovieParams params;
   @WireField(
      adapter = "com.opensource.svgaplayer.proto.SpriteEntity#ADAPTER",
      label = WireField.Label.REPEATED,
      tag = 4
   )
   public final List<SpriteEntity> sprites;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#STRING",
      tag = 1
   )
   public final String version;

   public MovieEntity(String var1, MovieParams var2, Map<String, ByteString> var3, List<SpriteEntity> var4, List<AudioEntity> var5) {
      this(var1, var2, var3, var4, var5, ByteString.EMPTY);
   }

   public MovieEntity(String var1, MovieParams var2, Map<String, ByteString> var3, List<SpriteEntity> var4, List<AudioEntity> var5, ByteString var6) {
      super(ADAPTER, var6);
      this.version = var1;
      this.params = var2;
      this.images = Internal.immutableCopyOf("images", var3);
      this.sprites = Internal.immutableCopyOf("sprites", var4);
      this.audios = Internal.immutableCopyOf("audios", var5);
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof MovieEntity)) {
         return false;
      } else {
         MovieEntity var3 = (MovieEntity)var1;
         if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.version, var3.version) || !Internal.equals(this.params, var3.params) || !this.images.equals(var3.images) || !this.sprites.equals(var3.sprites) || !this.audios.equals(var3.audios)) {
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
         String var4 = this.version;
         var2 = 0;
         if (var4 != null) {
            var1 = var4.hashCode();
         } else {
            var1 = 0;
         }

         MovieParams var5 = this.params;
         if (var5 != null) {
            var2 = var5.hashCode();
         }

         var1 = ((((var3 * 37 + var1) * 37 + var2) * 37 + this.images.hashCode()) * 37 + this.sprites.hashCode()) * 37 + this.audios.hashCode();
         super.hashCode = var1;
      }

      return var1;
   }

   public Builder newBuilder() {
      Builder var1 = new Builder();
      var1.version = this.version;
      var1.params = this.params;
      var1.images = Internal.copyOf("images", this.images);
      var1.sprites = Internal.copyOf("sprites", this.sprites);
      var1.audios = Internal.copyOf("audios", this.audios);
      var1.addUnknownFields(this.unknownFields());
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.version != null) {
         var1.append(", version=");
         var1.append(this.version);
      }

      if (this.params != null) {
         var1.append(", params=");
         var1.append(this.params);
      }

      if (!this.images.isEmpty()) {
         var1.append(", images=");
         var1.append(this.images);
      }

      if (!this.sprites.isEmpty()) {
         var1.append(", sprites=");
         var1.append(this.sprites);
      }

      if (!this.audios.isEmpty()) {
         var1.append(", audios=");
         var1.append(this.audios);
      }

      var1 = var1.replace(0, 2, "MovieEntity{");
      var1.append('}');
      return var1.toString();
   }

   public static final class Builder extends Message.Builder<MovieEntity, Builder> {
      public List<AudioEntity> audios = Internal.newMutableList();
      public Map<String, ByteString> images = Internal.newMutableMap();
      public MovieParams params;
      public List<SpriteEntity> sprites = Internal.newMutableList();
      public String version;

      public Builder audios(List<AudioEntity> var1) {
         Internal.checkElementsNotNull(var1);
         this.audios = var1;
         return this;
      }

      public MovieEntity build() {
         return new MovieEntity(this.version, this.params, this.images, this.sprites, this.audios, super.buildUnknownFields());
      }

      public Builder images(Map<String, ByteString> var1) {
         Internal.checkElementsNotNull(var1);
         this.images = var1;
         return this;
      }

      public Builder params(MovieParams var1) {
         this.params = var1;
         return this;
      }

      public Builder sprites(List<SpriteEntity> var1) {
         Internal.checkElementsNotNull(var1);
         this.sprites = var1;
         return this;
      }

      public Builder version(String var1) {
         this.version = var1;
         return this;
      }
   }

   private static final class ProtoAdapter_MovieEntity extends ProtoAdapter<MovieEntity> {
      private final ProtoAdapter<Map<String, ByteString>> images;

      ProtoAdapter_MovieEntity() {
         super(FieldEncoding.LENGTH_DELIMITED, MovieEntity.class);
         this.images = ProtoAdapter.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BYTES);
      }

      public MovieEntity decode(ProtoReader var1) throws IOException {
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
                           var5.audios.add(AudioEntity.ADAPTER.decode(var1));
                        }
                     } else {
                        var5.sprites.add(SpriteEntity.ADAPTER.decode(var1));
                     }
                  } else {
                     var5.images.putAll((Map)this.images.decode(var1));
                  }
               } else {
                  var5.params((MovieParams)MovieParams.ADAPTER.decode(var1));
               }
            } else {
               var5.version((String)ProtoAdapter.STRING.decode(var1));
            }
         }
      }

      public void encode(ProtoWriter var1, MovieEntity var2) throws IOException {
         if (var2.version != null) {
            ProtoAdapter.STRING.encodeWithTag(var1, 1, var2.version);
         }

         if (var2.params != null) {
            MovieParams.ADAPTER.encodeWithTag(var1, 2, var2.params);
         }

         this.images.encodeWithTag(var1, 3, var2.images);
         SpriteEntity.ADAPTER.asRepeated().encodeWithTag(var1, 4, var2.sprites);
         AudioEntity.ADAPTER.asRepeated().encodeWithTag(var1, 5, var2.audios);
         var1.writeBytes(var2.unknownFields());
      }

      public int encodedSize(MovieEntity var1) {
         String var4 = var1.version;
         int var3 = 0;
         int var2;
         if (var4 != null) {
            var2 = ProtoAdapter.STRING.encodedSizeWithTag(1, var1.version);
         } else {
            var2 = 0;
         }

         if (var1.params != null) {
            var3 = MovieParams.ADAPTER.encodedSizeWithTag(2, var1.params);
         }

         return var2 + var3 + this.images.encodedSizeWithTag(3, var1.images) + SpriteEntity.ADAPTER.asRepeated().encodedSizeWithTag(4, var1.sprites) + AudioEntity.ADAPTER.asRepeated().encodedSizeWithTag(5, var1.audios) + var1.unknownFields().size();
      }

      public MovieEntity redact(MovieEntity var1) {
         Builder var2 = var1.newBuilder();
         if (var2.params != null) {
            var2.params = (MovieParams)MovieParams.ADAPTER.redact(var2.params);
         }

         Internal.redactElements(var2.sprites, SpriteEntity.ADAPTER);
         Internal.redactElements(var2.audios, AudioEntity.ADAPTER);
         var2.clearUnknownFields();
         return var2.build();
      }
   }
}
