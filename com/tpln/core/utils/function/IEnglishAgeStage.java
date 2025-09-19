package com.tpln.core.utils.function;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"},
   d2 = {"Lcom/tpln/core/utils/function/IEnglishAgeStage;", "", "stage", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getStage", "()Ljava/lang/String;", "getAgeStage", "POPULAR", "CHILD", "PRIMARY_SCHOOL", "MIDDLE_SCHOOL", "HIGH_SCHOOL", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
enum IEnglishAgeStage {
   private static final IEnglishAgeStage[] $VALUES = $values();
   CHILD("101"),
   HIGH_SCHOOL("104"),
   MIDDLE_SCHOOL("103"),
   POPULAR("1"),
   PRIMARY_SCHOOL("102");

   private final String stage;

   // $FF: synthetic method
   private static final IEnglishAgeStage[] $values() {
      return new IEnglishAgeStage[]{POPULAR, CHILD, PRIMARY_SCHOOL, MIDDLE_SCHOOL, HIGH_SCHOOL};
   }

   private IEnglishAgeStage(String var3) {
      this.stage = var3;
   }

   public final String getAgeStage() {
      return this.stage;
   }

   public final String getStage() {
      return this.stage;
   }
}
