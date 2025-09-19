package com.tpln.core.utils.function;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"},
   d2 = {"Lcom/tpln/core/utils/function/IChineseAgeStage;", "", "stage", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getStage", "()Ljava/lang/String;", "getAgeStage", "POPULAR", "CHILD", "PRIMARY_SCHOOL", "MIDDLE_SCHOOL", "HIGH_SCHOOL", "PAY_BOOK", "CN_LIVE", "TEXTWINS_PRIMARY", "TEXTWINS_MIDDLE", "CN_PROMOTION", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
enum IChineseAgeStage {
   private static final IChineseAgeStage[] $VALUES = $values();
   CHILD("201"),
   CN_LIVE("206"),
   CN_PROMOTION("209"),
   HIGH_SCHOOL("204"),
   MIDDLE_SCHOOL("203"),
   PAY_BOOK("205"),
   POPULAR("2"),
   PRIMARY_SCHOOL("202"),
   TEXTWINS_MIDDLE("208"),
   TEXTWINS_PRIMARY("207");

   private final String stage;

   // $FF: synthetic method
   private static final IChineseAgeStage[] $values() {
      return new IChineseAgeStage[]{POPULAR, CHILD, PRIMARY_SCHOOL, MIDDLE_SCHOOL, HIGH_SCHOOL, PAY_BOOK, CN_LIVE, TEXTWINS_PRIMARY, TEXTWINS_MIDDLE, CN_PROMOTION};
   }

   private IChineseAgeStage(String var3) {
      this.stage = var3;
   }

   public final String getAgeStage() {
      return this.stage;
   }

   public final String getStage() {
      return this.stage;
   }
}
