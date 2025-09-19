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

public final class AudioEntity extends Message<AudioEntity, Builder> {
   public static final ProtoAdapter<AudioEntity> ADAPTER = new ProtoAdapter_AudioEntity();
   public static final String DEFAULT_AUDIOKEY = "";
   public static final Integer DEFAULT_ENDFRAME;
   public static final Integer DEFAULT_STARTFRAME;
   public static final Integer DEFAULT_STARTTIME;
   public static final Integer DEFAULT_TOTALTIME;
   private static final long serialVersionUID = 0L;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#STRING",
      tag = 1
   )
   public final String audioKey;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#INT32",
      tag = 3
   )
   public final Integer endFrame;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#INT32",
      tag = 2
   )
   public final Integer startFrame;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#INT32",
      tag = 4
   )
   public final Integer startTime;
   @WireField(
      adapter = "com.squareup.wire.ProtoAdapter#INT32",
      tag = 5
   )
   public final Integer totalTime;

   static {
      Integer var0 = 0;
      DEFAULT_STARTFRAME = var0;
      DEFAULT_ENDFRAME = var0;
      DEFAULT_STARTTIME = var0;
      DEFAULT_TOTALTIME = var0;
   }

   public AudioEntity(String var1, Integer var2, Integer var3, Integer var4, Integer var5) {
      this(var1, var2, var3, var4, var5, ByteString.EMPTY);
   }

   public AudioEntity(String var1, Integer var2, Integer var3, Integer var4, Integer var5, ByteString var6) {
      super(ADAPTER, var6);
      this.audioKey = var1;
      this.startFrame = var2;
      this.endFrame = var3;
      this.startTime = var4;
      this.totalTime = var5;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof AudioEntity)) {
         return false;
      } else {
         AudioEntity var3 = (AudioEntity)var1;
         if (!this.unknownFields().equals(var3.unknownFields()) || !Internal.equals(this.audioKey, var3.audioKey) || !Internal.equals(this.startFrame, var3.startFrame) || !Internal.equals(this.endFrame, var3.endFrame) || !Internal.equals(this.startTime, var3.startTime) || !Internal.equals(this.totalTime, var3.totalTime)) {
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
         String var7 = this.audioKey;
         int var5 = 0;
         if (var7 != null) {
            var1 = var7.hashCode();
         } else {
            var1 = 0;
         }

         Integer var8 = this.startFrame;
         if (var8 != null) {
            var2 = var8.hashCode();
         } else {
            var2 = 0;
         }

         var8 = this.endFrame;
         int var3;
         if (var8 != null) {
            var3 = var8.hashCode();
         } else {
            var3 = 0;
         }

         var8 = this.startTime;
         int var4;
         if (var8 != null) {
            var4 = var8.hashCode();
         } else {
            var4 = 0;
         }

         var8 = this.totalTime;
         if (var8 != null) {
            var5 = var8.hashCode();
         }

         var1 = ((((var6 * 37 + var1) * 37 + var2) * 37 + var3) * 37 + var4) * 37 + var5;
         super.hashCode = var1;
      }

      return var1;
   }

   public Builder newBuilder() {
      Builder var1 = new Builder();
      var1.audioKey = this.audioKey;
      var1.startFrame = this.startFrame;
      var1.endFrame = this.endFrame;
      var1.startTime = this.startTime;
      var1.totalTime = this.totalTime;
      var1.addUnknownFields(this.unknownFields());
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.audioKey != null) {
         var1.append(", audioKey=");
         var1.append(this.audioKey);
      }

      if (this.startFrame != null) {
         var1.append(", startFrame=");
         var1.append(this.startFrame);
      }

      if (this.endFrame != null) {
         var1.append(", endFrame=");
         var1.append(this.endFrame);
      }

      if (this.startTime != null) {
         var1.append(", startTime=");
         var1.append(this.startTime);
      }

      if (this.totalTime != null) {
         var1.append(", totalTime=");
         var1.append(this.totalTime);
      }

      var1 = var1.replace(0, 2, "AudioEntity{");
      var1.append('}');
      return var1.toString();
   }

   public static final class Builder extends Message.Builder<AudioEntity, Builder> {
      public String audioKey;
      public Integer endFrame;
      public Integer startFrame;
      public Integer startTime;
      public Integer totalTime;

      public Builder audioKey(String var1) {
         this.audioKey = var1;
         return this;
      }

      public AudioEntity build() {
         return new AudioEntity(this.audioKey, this.startFrame, this.endFrame, this.startTime, this.totalTime, super.buildUnknownFields());
      }

      public Builder endFrame(Integer var1) {
         this.endFrame = var1;
         return this;
      }

      public Builder startFrame(Integer var1) {
         this.startFrame = var1;
         return this;
      }

      public Builder startTime(Integer var1) {
         this.startTime = var1;
         return this;
      }

      public Builder totalTime(Integer var1) {
         this.totalTime = var1;
         return this;
      }
   }

   private static final class ProtoAdapter_AudioEntity extends ProtoAdapter<AudioEntity> {
      ProtoAdapter_AudioEntity() {
         super(FieldEncoding.LENGTH_DELIMITED, AudioEntity.class);
      }

      public AudioEntity decode(ProtoReader var1) throws IOException {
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
                           var6.totalTime((Integer)ProtoAdapter.INT32.decode(var1));
                        }
                     } else {
                        var6.startTime((Integer)ProtoAdapter.INT32.decode(var1));
                     }
                  } else {
                     var6.endFrame((Integer)ProtoAdapter.INT32.decode(var1));
                  }
               } else {
                  var6.startFrame((Integer)ProtoAdapter.INT32.decode(var1));
               }
            } else {
               var6.audioKey((String)ProtoAdapter.STRING.decode(var1));
            }
         }
      }

      public void encode(ProtoWriter var1, AudioEntity var2) throws IOException {
         if (var2.audioKey != null) {
            ProtoAdapter.STRING.encodeWithTag(var1, 1, var2.audioKey);
         }

         if (var2.startFrame != null) {
            ProtoAdapter.INT32.encodeWithTag(var1, 2, var2.startFrame);
         }

         if (var2.endFrame != null) {
            ProtoAdapter.INT32.encodeWithTag(var1, 3, var2.endFrame);
         }

         if (var2.startTime != null) {
            ProtoAdapter.INT32.encodeWithTag(var1, 4, var2.startTime);
         }

         if (var2.totalTime != null) {
            ProtoAdapter.INT32.encodeWithTag(var1, 5, var2.totalTime);
         }

         var1.writeBytes(var2.unknownFields());
      }

      public int encodedSize(AudioEntity var1) {
         String var7 = var1.audioKey;
         int var6 = 0;
         int var2;
         if (var7 != null) {
            var2 = ProtoAdapter.STRING.encodedSizeWithTag(1, var1.audioKey);
         } else {
            var2 = 0;
         }

         int var3;
         if (var1.startFrame != null) {
            var3 = ProtoAdapter.INT32.encodedSizeWithTag(2, var1.startFrame);
         } else {
            var3 = 0;
         }

         int var4;
         if (var1.endFrame != null) {
            var4 = ProtoAdapter.INT32.encodedSizeWithTag(3, var1.endFrame);
         } else {
            var4 = 0;
         }

         int var5;
         if (var1.startTime != null) {
            var5 = ProtoAdapter.INT32.encodedSizeWithTag(4, var1.startTime);
         } else {
            var5 = 0;
         }

         if (var1.totalTime != null) {
            var6 = ProtoAdapter.INT32.encodedSizeWithTag(5, var1.totalTime);
         }

         return var2 + var3 + var4 + var5 + var6 + var1.unknownFields().size();
      }

      public AudioEntity redact(AudioEntity var1) {
         Builder var2 = var1.newBuilder();
         var2.clearUnknownFields();
         return var2.build();
      }
   }
}
