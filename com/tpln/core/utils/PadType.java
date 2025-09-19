package com.tpln.core.utils;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"},
   d2 = {"Lcom/tpln/core/utils/PadType;", "", "(Ljava/lang/String;I)V", "QCH", "P80", "I3", "I4", "I4IEnglish", "I4IChinese", "I4International", "I5", "I5KUBI", "I5NORMAL", "Other", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum PadType {
   private static final PadType[] $VALUES = $values();
   I3,
   I4,
   I4IChinese,
   I4IEnglish,
   I4International,
   I5,
   I5KUBI,
   I5NORMAL,
   Other,
   P80,
   QCH;

   // $FF: synthetic method
   private static final PadType[] $values() {
      return new PadType[]{QCH, P80, I3, I4, I4IEnglish, I4IChinese, I4International, I5, I5KUBI, I5NORMAL, Other};
   }
}
