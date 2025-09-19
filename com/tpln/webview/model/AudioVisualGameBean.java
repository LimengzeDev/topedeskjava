package com.tpln.webview.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\bW\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bã\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010R\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u0010U\u001a\u00020\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\bHÆ\u0003J\u008a\u0002\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010]J\u0013\u0010^\u001a\u00020\u00052\b\u0010_\u001a\u0004\u0018\u00010`HÖ\u0003J\t\u0010a\u001a\u00020\u0003HÖ\u0001J\t\u0010b\u001a\u00020\bHÖ\u0001R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010\u001fR\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010)\"\u0004\b/\u00100R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u00101R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010)\"\u0004\b3\u00100R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b7\u0010\u001d\"\u0004\b8\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\"\"\u0004\b;\u0010<R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b=\u0010$\"\u0004\b>\u0010&R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010\u001fR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\bA\u0010\u001d\"\u0004\bB\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u00101¨\u0006c"},
   d2 = {"Lcom/tpln/webview/model/AudioVisualGameBean;", "Ljava/io/Serializable;", "prePageOrientation", "", "comeFromRecommend", "", "isDeductionAllowed", "preloadResMd5", "", "cocosPreRemoteUrl", "stepId", "sourceType", "seasonId", "resourceId", "friendId", "gameId", "recordId", "failClipIndex", "videoClipFailed", "homePageOrientation", "resourceType", "singleSkip", "skipAll", "showSkipGuide", "seasonName", "buriedPointReadingLevel", "hardnessLevel", "(ILjava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getBuriedPointReadingLevel", "()Ljava/lang/Integer;", "setBuriedPointReadingLevel", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCocosPreRemoteUrl", "()Ljava/lang/String;", "getComeFromRecommend", "()Ljava/lang/Boolean;", "setComeFromRecommend", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getFailClipIndex", "()I", "getFriendId", "getGameId", "getHardnessLevel", "setHardnessLevel", "getHomePageOrientation", "setHomePageOrientation", "(I)V", "()Z", "getPrePageOrientation", "setPrePageOrientation", "getPreloadResMd5", "getRecordId", "getResourceId", "getResourceType", "setResourceType", "getSeasonId", "getSeasonName", "setSeasonName", "(Ljava/lang/String;)V", "getShowSkipGuide", "setShowSkipGuide", "getSingleSkip", "setSingleSkip", "getSkipAll", "setSkipAll", "getSourceType", "getStepId", "getVideoClipFailed", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tpln/webview/model/AudioVisualGameBean;", "equals", "other", "", "hashCode", "toString", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AudioVisualGameBean implements Serializable {
   private Integer buriedPointReadingLevel;
   private final String cocosPreRemoteUrl;
   private Boolean comeFromRecommend;
   private final int failClipIndex;
   private final String friendId;
   private final int gameId;
   private Integer hardnessLevel;
   private int homePageOrientation;
   private final boolean isDeductionAllowed;
   private int prePageOrientation;
   private final String preloadResMd5;
   private final String recordId;
   private final String resourceId;
   private Integer resourceType;
   private final String seasonId;
   private String seasonName;
   private Boolean showSkipGuide;
   private Integer singleSkip;
   private Integer skipAll;
   private final String sourceType;
   private final String stepId;
   private final boolean videoClipFailed;

   public AudioVisualGameBean(int var1, Boolean var2, boolean var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, int var11, String var12, int var13, boolean var14, int var15, Integer var16, Integer var17, Integer var18, Boolean var19, String var20, Integer var21, Integer var22) {
      this.prePageOrientation = var1;
      this.comeFromRecommend = var2;
      this.isDeductionAllowed = var3;
      this.preloadResMd5 = var4;
      this.cocosPreRemoteUrl = var5;
      this.stepId = var6;
      this.sourceType = var7;
      this.seasonId = var8;
      this.resourceId = var9;
      this.friendId = var10;
      this.gameId = var11;
      this.recordId = var12;
      this.failClipIndex = var13;
      this.videoClipFailed = var14;
      this.homePageOrientation = var15;
      this.resourceType = var16;
      this.singleSkip = var17;
      this.skipAll = var18;
      this.showSkipGuide = var19;
      this.seasonName = var20;
      this.buriedPointReadingLevel = var21;
      this.hardnessLevel = var22;
   }

   // $FF: synthetic method
   public AudioVisualGameBean(int var1, Boolean var2, boolean var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, int var11, String var12, int var13, boolean var14, int var15, Integer var16, Integer var17, Integer var18, Boolean var19, String var20, Integer var21, Integer var22, int var23, DefaultConstructorMarker var24) {
      if ((var23 & '耀') != 0) {
         var16 = null;
      }

      if ((var23 & 65536) != 0) {
         var17 = null;
      }

      if ((var23 & 131072) != 0) {
         var18 = null;
      }

      if ((var23 & 262144) != 0) {
         var19 = false;
      }

      if ((var23 & 524288) != 0) {
         var20 = null;
      }

      if ((var23 & 1048576) != 0) {
         var21 = null;
      }

      if ((var23 & 2097152) != 0) {
         var22 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22);
   }

   // $FF: synthetic method
   public static AudioVisualGameBean copy$default(AudioVisualGameBean var0, int var1, Boolean var2, boolean var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, int var11, String var12, int var13, boolean var14, int var15, Integer var16, Integer var17, Integer var18, Boolean var19, String var20, Integer var21, Integer var22, int var23, Object var24) {
      if ((var23 & 1) != 0) {
         var1 = var0.prePageOrientation;
      }

      if ((var23 & 2) != 0) {
         var2 = var0.comeFromRecommend;
      }

      if ((var23 & 4) != 0) {
         var3 = var0.isDeductionAllowed;
      }

      if ((var23 & 8) != 0) {
         var4 = var0.preloadResMd5;
      }

      if ((var23 & 16) != 0) {
         var5 = var0.cocosPreRemoteUrl;
      }

      if ((var23 & 32) != 0) {
         var6 = var0.stepId;
      }

      if ((var23 & 64) != 0) {
         var7 = var0.sourceType;
      }

      if ((var23 & 128) != 0) {
         var8 = var0.seasonId;
      }

      if ((var23 & 256) != 0) {
         var9 = var0.resourceId;
      }

      if ((var23 & 512) != 0) {
         var10 = var0.friendId;
      }

      if ((var23 & 1024) != 0) {
         var11 = var0.gameId;
      }

      if ((var23 & 2048) != 0) {
         var12 = var0.recordId;
      }

      if ((var23 & 4096) != 0) {
         var13 = var0.failClipIndex;
      }

      if ((var23 & 8192) != 0) {
         var14 = var0.videoClipFailed;
      }

      if ((var23 & 16384) != 0) {
         var15 = var0.homePageOrientation;
      }

      if ((var23 & '耀') != 0) {
         var16 = var0.resourceType;
      }

      if ((var23 & 65536) != 0) {
         var17 = var0.singleSkip;
      }

      if ((var23 & 131072) != 0) {
         var18 = var0.skipAll;
      }

      if ((var23 & 262144) != 0) {
         var19 = var0.showSkipGuide;
      }

      if ((var23 & 524288) != 0) {
         var20 = var0.seasonName;
      }

      if ((var23 & 1048576) != 0) {
         var21 = var0.buriedPointReadingLevel;
      }

      if ((var23 & 2097152) != 0) {
         var22 = var0.hardnessLevel;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22);
   }

   public final int component1() {
      return this.prePageOrientation;
   }

   public final String component10() {
      return this.friendId;
   }

   public final int component11() {
      return this.gameId;
   }

   public final String component12() {
      return this.recordId;
   }

   public final int component13() {
      return this.failClipIndex;
   }

   public final boolean component14() {
      return this.videoClipFailed;
   }

   public final int component15() {
      return this.homePageOrientation;
   }

   public final Integer component16() {
      return this.resourceType;
   }

   public final Integer component17() {
      return this.singleSkip;
   }

   public final Integer component18() {
      return this.skipAll;
   }

   public final Boolean component19() {
      return this.showSkipGuide;
   }

   public final Boolean component2() {
      return this.comeFromRecommend;
   }

   public final String component20() {
      return this.seasonName;
   }

   public final Integer component21() {
      return this.buriedPointReadingLevel;
   }

   public final Integer component22() {
      return this.hardnessLevel;
   }

   public final boolean component3() {
      return this.isDeductionAllowed;
   }

   public final String component4() {
      return this.preloadResMd5;
   }

   public final String component5() {
      return this.cocosPreRemoteUrl;
   }

   public final String component6() {
      return this.stepId;
   }

   public final String component7() {
      return this.sourceType;
   }

   public final String component8() {
      return this.seasonId;
   }

   public final String component9() {
      return this.resourceId;
   }

   public final AudioVisualGameBean copy(int var1, Boolean var2, boolean var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, int var11, String var12, int var13, boolean var14, int var15, Integer var16, Integer var17, Integer var18, Boolean var19, String var20, Integer var21, Integer var22) {
      return new AudioVisualGameBean(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AudioVisualGameBean)) {
         return false;
      } else {
         AudioVisualGameBean var2 = (AudioVisualGameBean)var1;
         if (this.prePageOrientation != var2.prePageOrientation) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.comeFromRecommend, (Object)var2.comeFromRecommend)) {
            return false;
         } else if (this.isDeductionAllowed != var2.isDeductionAllowed) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.preloadResMd5, (Object)var2.preloadResMd5)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.cocosPreRemoteUrl, (Object)var2.cocosPreRemoteUrl)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.stepId, (Object)var2.stepId)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.sourceType, (Object)var2.sourceType)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.seasonId, (Object)var2.seasonId)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.resourceId, (Object)var2.resourceId)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.friendId, (Object)var2.friendId)) {
            return false;
         } else if (this.gameId != var2.gameId) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.recordId, (Object)var2.recordId)) {
            return false;
         } else if (this.failClipIndex != var2.failClipIndex) {
            return false;
         } else if (this.videoClipFailed != var2.videoClipFailed) {
            return false;
         } else if (this.homePageOrientation != var2.homePageOrientation) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.resourceType, (Object)var2.resourceType)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.singleSkip, (Object)var2.singleSkip)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.skipAll, (Object)var2.skipAll)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.showSkipGuide, (Object)var2.showSkipGuide)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.seasonName, (Object)var2.seasonName)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.buriedPointReadingLevel, (Object)var2.buriedPointReadingLevel)) {
            return false;
         } else {
            return Intrinsics.areEqual((Object)this.hardnessLevel, (Object)var2.hardnessLevel);
         }
      }
   }

   public final Integer getBuriedPointReadingLevel() {
      return this.buriedPointReadingLevel;
   }

   public final String getCocosPreRemoteUrl() {
      return this.cocosPreRemoteUrl;
   }

   public final Boolean getComeFromRecommend() {
      return this.comeFromRecommend;
   }

   public final int getFailClipIndex() {
      return this.failClipIndex;
   }

   public final String getFriendId() {
      return this.friendId;
   }

   public final int getGameId() {
      return this.gameId;
   }

   public final Integer getHardnessLevel() {
      return this.hardnessLevel;
   }

   public final int getHomePageOrientation() {
      return this.homePageOrientation;
   }

   public final int getPrePageOrientation() {
      return this.prePageOrientation;
   }

   public final String getPreloadResMd5() {
      return this.preloadResMd5;
   }

   public final String getRecordId() {
      return this.recordId;
   }

   public final String getResourceId() {
      return this.resourceId;
   }

   public final Integer getResourceType() {
      return this.resourceType;
   }

   public final String getSeasonId() {
      return this.seasonId;
   }

   public final String getSeasonName() {
      return this.seasonName;
   }

   public final Boolean getShowSkipGuide() {
      return this.showSkipGuide;
   }

   public final Integer getSingleSkip() {
      return this.singleSkip;
   }

   public final Integer getSkipAll() {
      return this.skipAll;
   }

   public final String getSourceType() {
      return this.sourceType;
   }

   public final String getStepId() {
      return this.stepId;
   }

   public final boolean getVideoClipFailed() {
      return this.videoClipFailed;
   }

   public int hashCode() {
      int var19 = this.prePageOrientation;
      Boolean var23 = this.comeFromRecommend;
      int var18 = 0;
      int var1;
      if (var23 == null) {
         var1 = 0;
      } else {
         var1 = var23.hashCode();
      }

      int var3 = this.isDeductionAllowed;
      byte var11 = 1;
      byte var2 = (byte)var3;
      if (var3 != 0) {
         var2 = 1;
      }

      String var24 = this.preloadResMd5;
      if (var24 == null) {
         var3 = 0;
      } else {
         var3 = var24.hashCode();
      }

      var24 = this.cocosPreRemoteUrl;
      int var4;
      if (var24 == null) {
         var4 = 0;
      } else {
         var4 = var24.hashCode();
      }

      var24 = this.stepId;
      int var5;
      if (var24 == null) {
         var5 = 0;
      } else {
         var5 = var24.hashCode();
      }

      var24 = this.sourceType;
      int var6;
      if (var24 == null) {
         var6 = 0;
      } else {
         var6 = var24.hashCode();
      }

      var24 = this.seasonId;
      int var7;
      if (var24 == null) {
         var7 = 0;
      } else {
         var7 = var24.hashCode();
      }

      var24 = this.resourceId;
      int var8;
      if (var24 == null) {
         var8 = 0;
      } else {
         var8 = var24.hashCode();
      }

      var24 = this.friendId;
      int var9;
      if (var24 == null) {
         var9 = 0;
      } else {
         var9 = var24.hashCode();
      }

      int var20 = this.gameId;
      var24 = this.recordId;
      int var10;
      if (var24 == null) {
         var10 = 0;
      } else {
         var10 = var24.hashCode();
      }

      int var21 = this.failClipIndex;
      int var12 = this.videoClipFailed;
      if (var12 == 0) {
         var11 = (byte)var12;
      }

      int var22 = this.homePageOrientation;
      Integer var25 = this.resourceType;
      if (var25 == null) {
         var12 = 0;
      } else {
         var12 = var25.hashCode();
      }

      var25 = this.singleSkip;
      int var13;
      if (var25 == null) {
         var13 = 0;
      } else {
         var13 = var25.hashCode();
      }

      var25 = this.skipAll;
      int var14;
      if (var25 == null) {
         var14 = 0;
      } else {
         var14 = var25.hashCode();
      }

      var23 = this.showSkipGuide;
      int var15;
      if (var23 == null) {
         var15 = 0;
      } else {
         var15 = var23.hashCode();
      }

      var24 = this.seasonName;
      int var16;
      if (var24 == null) {
         var16 = 0;
      } else {
         var16 = var24.hashCode();
      }

      var25 = this.buriedPointReadingLevel;
      int var17;
      if (var25 == null) {
         var17 = 0;
      } else {
         var17 = var25.hashCode();
      }

      var25 = this.hardnessLevel;
      if (var25 != null) {
         var18 = var25.hashCode();
      }

      return ((((((((((((((((((((var19 * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9) * 31 + var20) * 31 + var10) * 31 + var21) * 31 + var11) * 31 + var22) * 31 + var12) * 31 + var13) * 31 + var14) * 31 + var15) * 31 + var16) * 31 + var17) * 31 + var18;
   }

   public final boolean isDeductionAllowed() {
      return this.isDeductionAllowed;
   }

   public final void setBuriedPointReadingLevel(Integer var1) {
      this.buriedPointReadingLevel = var1;
   }

   public final void setComeFromRecommend(Boolean var1) {
      this.comeFromRecommend = var1;
   }

   public final void setHardnessLevel(Integer var1) {
      this.hardnessLevel = var1;
   }

   public final void setHomePageOrientation(int var1) {
      this.homePageOrientation = var1;
   }

   public final void setPrePageOrientation(int var1) {
      this.prePageOrientation = var1;
   }

   public final void setResourceType(Integer var1) {
      this.resourceType = var1;
   }

   public final void setSeasonName(String var1) {
      this.seasonName = var1;
   }

   public final void setShowSkipGuide(Boolean var1) {
      this.showSkipGuide = var1;
   }

   public final void setSingleSkip(Integer var1) {
      this.singleSkip = var1;
   }

   public final void setSkipAll(Integer var1) {
      this.skipAll = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AudioVisualGameBean(prePageOrientation=");
      var1.append(this.prePageOrientation);
      var1.append(", comeFromRecommend=");
      var1.append(this.comeFromRecommend);
      var1.append(", isDeductionAllowed=");
      var1.append(this.isDeductionAllowed);
      var1.append(", preloadResMd5=");
      var1.append(this.preloadResMd5);
      var1.append(", cocosPreRemoteUrl=");
      var1.append(this.cocosPreRemoteUrl);
      var1.append(", stepId=");
      var1.append(this.stepId);
      var1.append(", sourceType=");
      var1.append(this.sourceType);
      var1.append(", seasonId=");
      var1.append(this.seasonId);
      var1.append(", resourceId=");
      var1.append(this.resourceId);
      var1.append(", friendId=");
      var1.append(this.friendId);
      var1.append(", gameId=");
      var1.append(this.gameId);
      var1.append(", recordId=");
      var1.append(this.recordId);
      var1.append(", failClipIndex=");
      var1.append(this.failClipIndex);
      var1.append(", videoClipFailed=");
      var1.append(this.videoClipFailed);
      var1.append(", homePageOrientation=");
      var1.append(this.homePageOrientation);
      var1.append(", resourceType=");
      var1.append(this.resourceType);
      var1.append(", singleSkip=");
      var1.append(this.singleSkip);
      var1.append(", skipAll=");
      var1.append(this.skipAll);
      var1.append(", showSkipGuide=");
      var1.append(this.showSkipGuide);
      var1.append(", seasonName=");
      var1.append(this.seasonName);
      var1.append(", buriedPointReadingLevel=");
      var1.append(this.buriedPointReadingLevel);
      var1.append(", hardnessLevel=");
      var1.append(this.hardnessLevel);
      var1.append(')');
      return var1.toString();
   }
}
