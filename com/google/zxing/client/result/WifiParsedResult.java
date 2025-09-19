package com.google.zxing.client.result;

public final class WifiParsedResult extends ParsedResult {
   private final String anonymousIdentity;
   private final String eapMethod;
   private final boolean hidden;
   private final String identity;
   private final String networkEncryption;
   private final String password;
   private final String phase2Method;
   private final String ssid;

   public WifiParsedResult(String var1, String var2, String var3) {
      this(var1, var2, var3, false);
   }

   public WifiParsedResult(String var1, String var2, String var3, boolean var4) {
      this(var1, var2, var3, var4, (String)null, (String)null, (String)null, (String)null);
   }

   public WifiParsedResult(String var1, String var2, String var3, boolean var4, String var5, String var6, String var7, String var8) {
      super(ParsedResultType.WIFI);
      this.ssid = var2;
      this.networkEncryption = var1;
      this.password = var3;
      this.hidden = var4;
      this.identity = var5;
      this.anonymousIdentity = var6;
      this.eapMethod = var7;
      this.phase2Method = var8;
   }

   public String getAnonymousIdentity() {
      return this.anonymousIdentity;
   }

   public String getDisplayResult() {
      StringBuilder var1 = new StringBuilder(80);
      maybeAppend(this.ssid, var1);
      maybeAppend(this.networkEncryption, var1);
      maybeAppend(this.password, var1);
      maybeAppend(Boolean.toString(this.hidden), var1);
      return var1.toString();
   }

   public String getEapMethod() {
      return this.eapMethod;
   }

   public String getIdentity() {
      return this.identity;
   }

   public String getNetworkEncryption() {
      return this.networkEncryption;
   }

   public String getPassword() {
      return this.password;
   }

   public String getPhase2Method() {
      return this.phase2Method;
   }

   public String getSsid() {
      return this.ssid;
   }

   public boolean isHidden() {
      return this.hidden;
   }
}
