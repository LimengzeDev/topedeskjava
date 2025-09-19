package com.google.zxing.client.result;

public final class SMSParsedResult extends ParsedResult {
   private final String body;
   private final String[] numbers;
   private final String subject;
   private final String[] vias;

   public SMSParsedResult(String var1, String var2, String var3, String var4) {
      super(ParsedResultType.SMS);
      this.numbers = new String[]{var1};
      this.vias = new String[]{var2};
      this.subject = var3;
      this.body = var4;
   }

   public SMSParsedResult(String[] var1, String[] var2, String var3, String var4) {
      super(ParsedResultType.SMS);
      this.numbers = var1;
      this.vias = var2;
      this.subject = var3;
      this.body = var4;
   }

   public String getBody() {
      return this.body;
   }

   public String getDisplayResult() {
      StringBuilder var1 = new StringBuilder(100);
      maybeAppend(this.numbers, var1);
      maybeAppend(this.subject, var1);
      maybeAppend(this.body, var1);
      return var1.toString();
   }

   public String[] getNumbers() {
      return this.numbers;
   }

   public String getSMSURI() {
      StringBuilder var5 = new StringBuilder();
      var5.append("sms:");
      boolean var3 = false;
      int var1 = 0;

      boolean var2;
      for(var2 = true; var1 < this.numbers.length; ++var1) {
         if (var2) {
            var2 = false;
         } else {
            var5.append(',');
         }

         var5.append(this.numbers[var1]);
         String[] var4 = this.vias;
         if (var4 != null && var4[var1] != null) {
            var5.append(";via=");
            var5.append(this.vias[var1]);
         }
      }

      boolean var6;
      if (this.body != null) {
         var6 = true;
      } else {
         var6 = false;
      }

      var2 = var3;
      if (this.subject != null) {
         var2 = true;
      }

      if (var6 || var2) {
         var5.append('?');
         if (var6) {
            var5.append("body=");
            var5.append(this.body);
         }

         if (var2) {
            if (var6) {
               var5.append('&');
            }

            var5.append("subject=");
            var5.append(this.subject);
         }
      }

      return var5.toString();
   }

   public String getSubject() {
      return this.subject;
   }

   public String[] getVias() {
      return this.vias;
   }
}
