package androidx.room;

public class FtsOptions {
   public static final String TOKENIZER_ICU = "icu";
   public static final String TOKENIZER_PORTER = "porter";
   public static final String TOKENIZER_SIMPLE = "simple";
   public static final String TOKENIZER_UNICODE61 = "unicode61";

   private FtsOptions() {
   }

   public static enum MatchInfo {
      private static final MatchInfo[] $VALUES;
      FTS3,
      FTS4;

      static {
         MatchInfo var1 = new MatchInfo("FTS3", 0);
         FTS3 = var1;
         MatchInfo var0 = new MatchInfo("FTS4", 1);
         FTS4 = var0;
         $VALUES = new MatchInfo[]{var1, var0};
      }
   }

   public static enum Order {
      private static final Order[] $VALUES;
      ASC,
      DESC;

      static {
         Order var0 = new Order("ASC", 0);
         ASC = var0;
         Order var1 = new Order("DESC", 1);
         DESC = var1;
         $VALUES = new Order[]{var0, var1};
      }
   }
}
