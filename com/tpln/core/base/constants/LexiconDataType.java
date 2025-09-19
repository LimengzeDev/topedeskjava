package com.tpln.core.base.constants;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"},
   d2 = {"Lcom/tpln/core/base/constants/LexiconDataType;", "", "serverName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getServerName", "APPEAR_BOOK", "APPEAR_SYNTOPICAL_READ", "APPEAR_CHINA_READ", "APPEAR_SYNC_TEXTBOOK", "APPEAR_AMERICA_READ", "APPEAR_AUDIO_VISUAL", "APPEAR_SPRINT_LISTEN", "APPEAR_LISTEN_MODEL", "APPEAR_LISTEN_AND_WRITE", "APPEAR_ETP2", "APPEAR_VIDEO", "CHECK_FLASH_CARD", "CHECK_FLASH_CARD_IMP", "CHECK_AUDIO_VISUAL2", "CHECK_INIT_EVALUATION", "CHECK_ETP2", "CHECK_TEST_WORD", "CHECK_SPRINT_TEST_WORD", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum LexiconDataType {
   private static final LexiconDataType[] $VALUES = $values();
   APPEAR_AMERICA_READ("appear_america_read"),
   APPEAR_AUDIO_VISUAL("appear_audio_visual"),
   APPEAR_BOOK("appear_book"),
   APPEAR_CHINA_READ("appear_china_read"),
   APPEAR_ETP2("appear_etp2"),
   APPEAR_LISTEN_AND_WRITE("appear_listen_and_write"),
   APPEAR_LISTEN_MODEL("appear_listen_model"),
   APPEAR_SPRINT_LISTEN("appear_sprint_listen"),
   APPEAR_SYNC_TEXTBOOK("appear_sync_textbook"),
   APPEAR_SYNTOPICAL_READ("appear_syntopical_read"),
   APPEAR_VIDEO("appear_video"),
   CHECK_AUDIO_VISUAL2("check_audio_visual2"),
   CHECK_ETP2("check_etp2"),
   CHECK_FLASH_CARD("check_flash_card"),
   CHECK_FLASH_CARD_IMP("check_flash_card_imp"),
   CHECK_INIT_EVALUATION("check_init_evaluation"),
   CHECK_SPRINT_TEST_WORD("check_sprint_test_word"),
   CHECK_TEST_WORD("check_test_word");

   private final String serverName;

   // $FF: synthetic method
   private static final LexiconDataType[] $values() {
      return new LexiconDataType[]{APPEAR_BOOK, APPEAR_SYNTOPICAL_READ, APPEAR_CHINA_READ, APPEAR_SYNC_TEXTBOOK, APPEAR_AMERICA_READ, APPEAR_AUDIO_VISUAL, APPEAR_SPRINT_LISTEN, APPEAR_LISTEN_MODEL, APPEAR_LISTEN_AND_WRITE, APPEAR_ETP2, APPEAR_VIDEO, CHECK_FLASH_CARD, CHECK_FLASH_CARD_IMP, CHECK_AUDIO_VISUAL2, CHECK_INIT_EVALUATION, CHECK_ETP2, CHECK_TEST_WORD, CHECK_SPRINT_TEST_WORD};
   }

   private LexiconDataType(String var3) {
      this.serverName = var3;
   }

   public final String getServerName() {
      return this.serverName;
   }
}
