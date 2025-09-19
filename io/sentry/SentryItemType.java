package io.sentry;

import io.sentry.clientreport.ClientReport;
import io.sentry.protocol.SentryTransaction;
import java.io.IOException;
import java.util.Locale;

public enum SentryItemType implements JsonSerializable {
   private static final SentryItemType[] $VALUES;
   Attachment,
   ClientReport,
   Event,
   Profile,
   Session,
   Transaction,
   Unknown,
   UserFeedback;

   private final String itemType;

   static {
      SentryItemType var0 = new SentryItemType("Session", 0, "session");
      Session = var0;
      SentryItemType var6 = new SentryItemType("Event", 1, "event");
      Event = var6;
      SentryItemType var1 = new SentryItemType("UserFeedback", 2, "user_report");
      UserFeedback = var1;
      SentryItemType var2 = new SentryItemType("Attachment", 3, "attachment");
      Attachment = var2;
      SentryItemType var7 = new SentryItemType("Transaction", 4, "transaction");
      Transaction = var7;
      SentryItemType var3 = new SentryItemType("Profile", 5, "profile");
      Profile = var3;
      SentryItemType var5 = new SentryItemType("ClientReport", 6, "client_report");
      ClientReport = var5;
      SentryItemType var4 = new SentryItemType("Unknown", 7, "__unknown__");
      Unknown = var4;
      $VALUES = new SentryItemType[]{var0, var6, var1, var2, var7, var3, var5, var4};
   }

   private SentryItemType(String var3) {
      this.itemType = var3;
   }

   public static SentryItemType resolve(Object var0) {
      if (var0 instanceof SentryEvent) {
         return Event;
      } else if (var0 instanceof SentryTransaction) {
         return Transaction;
      } else if (var0 instanceof Session) {
         return Session;
      } else {
         return var0 instanceof ClientReport ? ClientReport : Attachment;
      }
   }

   public static SentryItemType valueOfLabel(String var0) {
      SentryItemType[] var3 = values();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         SentryItemType var4 = var3[var1];
         if (var4.itemType.equals(var0)) {
            return var4;
         }
      }

      return Unknown;
   }

   public String getItemType() {
      return this.itemType;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.value(this.itemType);
   }

   static final class Deserializer implements JsonDeserializer<SentryItemType> {
      public SentryItemType deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         return SentryItemType.valueOfLabel(var1.nextString().toLowerCase(Locale.ROOT));
      }
   }
}
