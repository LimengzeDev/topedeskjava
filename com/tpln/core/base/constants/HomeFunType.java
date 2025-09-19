package com.tpln.core.base.constants;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"},
   d2 = {"Lcom/tpln/core/base/constants/HomeFunType;", "", "bottomKey", "", "topKey", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "RECOMMEND", "ETP", "INITIATION", "MED", "FLASHCARD", "BOOK", "VIDEO", "LISTEN", "WORD", "ETI", "HIGHGRAMMAR", "ISPRINT", "PERSON", "MESSAGE", "AUDIOVISUAL_CHILD_TO_RECOMMEND", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum HomeFunType {
   private static final HomeFunType[] $VALUES = $values();
   AUDIOVISUAL_CHILD_TO_RECOMMEND("study", "study_child_to_recommend"),
   BOOK("study", "study_book"),
   ETI("study", "study_eti"),
   ETP("study", "study_etp"),
   FLASHCARD("study", "study_flashcard"),
   HIGHGRAMMAR("study", "study_highgrammar"),
   INITIATION("study", "study_initiation"),
   ISPRINT("study", "study_isprint"),
   LISTEN("study", "study_listen"),
   MED("study", "study_med"),
   MESSAGE("message", "message_message"),
   PERSON("person", "person_person"),
   RECOMMEND("study", "study_recommend"),
   VIDEO("study", "study_video"),
   WORD("study", "study_word");

   // $FF: synthetic method
   private static final HomeFunType[] $values() {
      return new HomeFunType[]{RECOMMEND, ETP, INITIATION, MED, FLASHCARD, BOOK, VIDEO, LISTEN, WORD, ETI, HIGHGRAMMAR, ISPRINT, PERSON, MESSAGE, AUDIOVISUAL_CHILD_TO_RECOMMEND};
   }

   private HomeFunType(String var3, String var4) {
   }
}
