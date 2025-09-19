package com.tpln.desktop_login.bean;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"},
   d2 = {"Lcom/tpln/desktop_login/bean/SecurityPatternQuestion;", "", "questionId", "", "question", "", "(JLjava/lang/String;)V", "getQuestion", "()Ljava/lang/String;", "setQuestion", "(Ljava/lang/String;)V", "getQuestionId", "()J", "setQuestionId", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SecurityPatternQuestion {
   private String question;
   private long questionId;

   public SecurityPatternQuestion() {
      this(0L, (String)null, 3, (DefaultConstructorMarker)null);
   }

   public SecurityPatternQuestion(long var1, String var3) {
      Intrinsics.checkNotNullParameter(var3, "question");
      super();
      this.questionId = var1;
      this.question = var3;
   }

   // $FF: synthetic method
   public SecurityPatternQuestion(long var1, String var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = 0L;
      }

      if ((var4 & 2) != 0) {
         var3 = "";
      }

      this(var1, var3);
   }

   // $FF: synthetic method
   public static SecurityPatternQuestion copy$default(SecurityPatternQuestion var0, long var1, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.questionId;
      }

      if ((var4 & 2) != 0) {
         var3 = var0.question;
      }

      return var0.copy(var1, var3);
   }

   public final long component1() {
      return this.questionId;
   }

   public final String component2() {
      return this.question;
   }

   public final SecurityPatternQuestion copy(long var1, String var3) {
      Intrinsics.checkNotNullParameter(var3, "question");
      return new SecurityPatternQuestion(var1, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SecurityPatternQuestion)) {
         return false;
      } else {
         SecurityPatternQuestion var2 = (SecurityPatternQuestion)var1;
         if (this.questionId != var2.questionId) {
            return false;
         } else {
            return Intrinsics.areEqual(this.question, var2.question);
         }
      }
   }

   public final String getQuestion() {
      return this.question;
   }

   public final long getQuestionId() {
      return this.questionId;
   }

   public int hashCode() {
      return ExternalSyntheticBackport0.m(this.questionId) * 31 + this.question.hashCode();
   }

   public final void setQuestion(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.question = var1;
   }

   public final void setQuestionId(long var1) {
      this.questionId = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SecurityPatternQuestion(questionId=");
      var1.append(this.questionId);
      var1.append(", question=");
      var1.append(this.question);
      var1.append(')');
      return var1.toString();
   }
}
