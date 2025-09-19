package com.opensource.svgaplayer.entities;

import com.opensource.svgaplayer.proto.AudioEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u0011\u0010\u0018\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\fR\u0011\u0010\u001a\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"},
   d2 = {"Lcom/opensource/svgaplayer/entities/SVGAAudioEntity;", "", "audioItem", "Lcom/opensource/svgaplayer/proto/AudioEntity;", "(Lcom/opensource/svgaplayer/proto/AudioEntity;)V", "audioKey", "", "getAudioKey", "()Ljava/lang/String;", "endFrame", "", "getEndFrame", "()I", "playID", "getPlayID", "()Ljava/lang/Integer;", "setPlayID", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "soundID", "getSoundID", "setSoundID", "startFrame", "getStartFrame", "startTime", "getStartTime", "totalTime", "getTotalTime", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGAAudioEntity {
   private final String audioKey;
   private final int endFrame;
   private Integer playID;
   private Integer soundID;
   private final int startFrame;
   private final int startTime;
   private final int totalTime;

   public SVGAAudioEntity(AudioEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "audioItem");
      super();
      this.audioKey = var1.audioKey;
      Integer var4 = var1.startFrame;
      byte var3 = 0;
      int var2;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4;
      }

      this.startFrame = var2;
      var4 = var1.endFrame;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4;
      }

      this.endFrame = var2;
      var4 = var1.startTime;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4;
      }

      this.startTime = var2;
      Integer var5 = var1.totalTime;
      if (var5 == null) {
         var2 = var3;
      } else {
         var2 = var5;
      }

      this.totalTime = var2;
   }

   public final String getAudioKey() {
      return this.audioKey;
   }

   public final int getEndFrame() {
      return this.endFrame;
   }

   public final Integer getPlayID() {
      return this.playID;
   }

   public final Integer getSoundID() {
      return this.soundID;
   }

   public final int getStartFrame() {
      return this.startFrame;
   }

   public final int getStartTime() {
      return this.startTime;
   }

   public final int getTotalTime() {
      return this.totalTime;
   }

   public final void setPlayID(Integer var1) {
      this.playID = var1;
   }

   public final void setSoundID(Integer var1) {
      this.soundID = var1;
   }
}
