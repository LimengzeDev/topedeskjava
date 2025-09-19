package io.sentry;

public enum DataCategory {
   private static final DataCategory[] $VALUES;
   All,
   Attachment,
   Default,
   Error,
   Security,
   Session,
   Transaction,
   Unknown,
   UserReport;

   private final String category;

   static {
      DataCategory var1 = new DataCategory("All", 0, "__all__");
      All = var1;
      DataCategory var8 = new DataCategory("Default", 1, "default");
      Default = var8;
      DataCategory var0 = new DataCategory("Error", 2, "error");
      Error = var0;
      DataCategory var5 = new DataCategory("Session", 3, "session");
      Session = var5;
      DataCategory var2 = new DataCategory("Attachment", 4, "attachment");
      Attachment = var2;
      DataCategory var3 = new DataCategory("Transaction", 5, "transaction");
      Transaction = var3;
      DataCategory var6 = new DataCategory("Security", 6, "security");
      Security = var6;
      DataCategory var7 = new DataCategory("UserReport", 7, "user_report");
      UserReport = var7;
      DataCategory var4 = new DataCategory("Unknown", 8, "unknown");
      Unknown = var4;
      $VALUES = new DataCategory[]{var1, var8, var0, var5, var2, var3, var6, var7, var4};
   }

   private DataCategory(String var3) {
      this.category = var3;
   }

   public String getCategory() {
      return this.category;
   }
}
