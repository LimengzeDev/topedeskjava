package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.protocol.User;
import io.sentry.util.SampleRateUtils;
import io.sentry.util.StringUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;

public final class Baggage {
   static final String CHARSET = "UTF-8";
   static final Integer MAX_BAGGAGE_LIST_MEMBER_COUNT = 64;
   static final Integer MAX_BAGGAGE_STRING_LENGTH = 8192;
   static final String SENTRY_BAGGAGE_PREFIX = "sentry-";
   final Map<String, String> keyValues;
   final ILogger logger;
   private boolean mutable;
   final String thirdPartyHeader;

   public Baggage(ILogger var1) {
      this(new HashMap(), (String)null, true, var1);
   }

   public Baggage(Map<String, String> var1, String var2, boolean var3, ILogger var4) {
      this.keyValues = var1;
      this.logger = var4;
      this.mutable = var3;
      this.thirdPartyHeader = var2;
   }

   private static String decode(String var0) throws UnsupportedEncodingException {
      return URLDecoder.decode(var0, "UTF-8");
   }

   private String encode(String var1) throws UnsupportedEncodingException {
      return URLEncoder.encode(var1, "UTF-8").replaceAll("\\+", "%20");
   }

   public static Baggage fromHeader(String var0) {
      return fromHeader(var0, false, HubAdapter.getInstance().getOptions().getLogger());
   }

   public static Baggage fromHeader(String var0, ILogger var1) {
      return fromHeader(var0, false, var1);
   }

   public static Baggage fromHeader(String var0, boolean var1, ILogger var2) {
      HashMap var9 = new HashMap();
      ArrayList var10 = new ArrayList();
      boolean var6 = true;
      if (var0 != null) {
         int var4;
         String[] var8;
         try {
            var8 = var0.split(",", -1);
            var4 = var8.length;
         } finally {
            ;
         }

         int var3 = 0;
         var6 = true;

         boolean var7;
         while(true) {
            var7 = var6;
            if (var3 >= var4) {
               break;
            }

            String var11 = var8[var3];

            label424: {
               Throwable var10000;
               label412: {
                  boolean var10001;
                  try {
                     var7 = var11.trim().startsWith("sentry-");
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label412;
                  }

                  if (var7) {
                     label404: {
                        try {
                           int var5 = var11.indexOf("=");
                           var9.put(decode(var11.substring(0, var5).trim()), decode(var11.substring(var5 + 1).trim()));
                        } catch (Throwable var40) {
                           Throwable var12 = var40;

                           try {
                              var2.log(SentryLevel.ERROR, var12, "Unable to decode baggage key value pair %s", var11);
                           } catch (Throwable var39) {
                              var10000 = var39;
                              var10001 = false;
                              break label404;
                           }

                           var7 = var6;
                           break label424;
                        }

                        var7 = false;
                     }
                  } else {
                     label426: {
                        var7 = var6;
                        if (!var1) {
                           break label424;
                        }

                        try {
                           var10.add(var11.trim());
                        } catch (Throwable var41) {
                           var10000 = var41;
                           var10001 = false;
                           break label426;
                        }

                        var7 = var6;
                     }
                  }
                  break label424;
               }

               Throwable var43 = var10000;
               var2.log(SentryLevel.ERROR, var43, "Unable to decode baggage header %s", var0);
               var7 = var6;
               break;
            }

            ++var3;
            var6 = var7;
         }

         var6 = var7;
      }

      if (var10.isEmpty()) {
         var0 = null;
      } else {
         var0 = Baggage$$ExternalSyntheticBackport0.m(",", var10);
      }

      return new Baggage(var9, var0, var6, var2);
   }

   public static Baggage fromHeader(List<String> var0) {
      return fromHeader(var0, false, HubAdapter.getInstance().getOptions().getLogger());
   }

   public static Baggage fromHeader(List<String> var0, ILogger var1) {
      return fromHeader(var0, false, var1);
   }

   public static Baggage fromHeader(List<String> var0, boolean var1, ILogger var2) {
      if (var0 != null) {
         return fromHeader(Baggage$$ExternalSyntheticBackport0.m(",", var0), var1, var2);
      } else {
         String var3 = (String)null;
         return fromHeader((String)null, var1, var2);
      }
   }

   private static String getSegment(User var0) {
      if (var0.getSegment() != null) {
         return var0.getSegment();
      } else {
         Map var1 = var0.getData();
         return var1 != null ? (String)var1.get("segment") : null;
      }
   }

   private static boolean isHighQualityTransactionName(TransactionNameSource var0) {
      boolean var1;
      if (var0 != null && !TransactionNameSource.URL.equals(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static Double sampleRate(TracesSamplingDecision var0) {
      return var0 == null ? null : var0.getSampleRate();
   }

   private static String sampleRateToString(Double var0) {
      return !SampleRateUtils.isValidTracesSampleRate(var0, false) ? null : (new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT))).format(var0);
   }

   public void freeze() {
      this.mutable = false;
   }

   public String get(String var1) {
      return var1 == null ? null : (String)this.keyValues.get(var1);
   }

   public String getEnvironment() {
      return this.get("sentry-environment");
   }

   public String getPublicKey() {
      return this.get("sentry-public_key");
   }

   public String getRelease() {
      return this.get("sentry-release");
   }

   public String getSampleRate() {
      return this.get("sentry-sample_rate");
   }

   public Double getSampleRateDouble() {
      String var3 = this.getSampleRate();
      if (var3 != null) {
         try {
            double var1 = Double.parseDouble(var3);
            if (SampleRateUtils.isValidTracesSampleRate(var1, false)) {
               return var1;
            }
         } catch (NumberFormatException var4) {
         }
      }

      return null;
   }

   public String getThirdPartyHeader() {
      return this.thirdPartyHeader;
   }

   public String getTraceId() {
      return this.get("sentry-trace_id");
   }

   public String getTransaction() {
      return this.get("sentry-transaction");
   }

   public String getUserId() {
      return this.get("sentry-user_id");
   }

   public String getUserSegment() {
      return this.get("sentry-user_segment");
   }

   public boolean isMutable() {
      return this.mutable;
   }

   public void set(String var1, String var2) {
      if (this.mutable) {
         this.keyValues.put(var1, var2);
      }

   }

   public void setEnvironment(String var1) {
      this.set("sentry-environment", var1);
   }

   public void setPublicKey(String var1) {
      this.set("sentry-public_key", var1);
   }

   public void setRelease(String var1) {
      this.set("sentry-release", var1);
   }

   public void setSampleRate(String var1) {
      this.set("sentry-sample_rate", var1);
   }

   public void setTraceId(String var1) {
      this.set("sentry-trace_id", var1);
   }

   public void setTransaction(String var1) {
      this.set("sentry-transaction", var1);
   }

   public void setUserId(String var1) {
      this.set("sentry-user_id", var1);
   }

   public void setUserSegment(String var1) {
      this.set("sentry-user_segment", var1);
   }

   public void setValuesFromTransaction(ITransaction var1, User var2, SentryOptions var3, TracesSamplingDecision var4) {
      this.setTraceId(var1.getSpanContext().getTraceId().toString());
      this.setPublicKey((new Dsn(var3.getDsn())).getPublicKey());
      this.setRelease(var3.getRelease());
      this.setEnvironment(var3.getEnvironment());
      var3 = null;
      String var5;
      if (var2 != null) {
         var5 = getSegment(var2);
      } else {
         var5 = null;
      }

      this.setUserSegment(var5);
      var5 = var3;
      if (isHighQualityTransactionName(var1.getTransactionNameSource())) {
         var5 = var1.getName();
      }

      this.setTransaction(var5);
      this.setSampleRate(sampleRateToString(sampleRate(var4)));
   }

   public String toHeaderString(String var1) {
      StringBuilder var6 = new StringBuilder();
      int var2;
      if (var1 != null && !var1.isEmpty()) {
         var6.append(var1);
         var2 = StringUtils.countOf(var1, ',') + 1;
         var1 = ",";
      } else {
         var1 = "";
         var2 = 0;
      }

      Iterator var7 = (new TreeSet(this.keyValues.keySet())).iterator();

      while(true) {
         while(true) {
            String var8;
            String var9;
            do {
               if (!var7.hasNext()) {
                  return var6.toString();
               }

               var8 = (String)var7.next();
               var9 = (String)this.keyValues.get(var8);
            } while(var9 == null);

            Integer var10 = MAX_BAGGAGE_LIST_MEMBER_COUNT;
            if (var2 >= var10) {
               this.logger.log(SentryLevel.ERROR, "Not adding baggage value %s as the total number of list members would exceed the maximum of %s.", var8, var10);
            } else {
               int var3 = var2;

               Throwable var10000;
               label2352: {
                  String var12;
                  boolean var10001;
                  try {
                     var12 = this.encode(var8);
                  } catch (Throwable var252) {
                     var10000 = var252;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  String var253;
                  try {
                     var253 = this.encode(var9);
                  } catch (Throwable var251) {
                     var10000 = var251;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  StringBuilder var11;
                  try {
                     var11 = new StringBuilder;
                  } catch (Throwable var250) {
                     var10000 = var250;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  try {
                     var11.<init>();
                  } catch (Throwable var249) {
                     var10000 = var249;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  try {
                     var11.append(var1);
                  } catch (Throwable var248) {
                     var10000 = var248;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  try {
                     var11.append(var12);
                  } catch (Throwable var247) {
                     var10000 = var247;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  try {
                     var11.append("=");
                  } catch (Throwable var246) {
                     var10000 = var246;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  try {
                     var11.append(var253);
                  } catch (Throwable var245) {
                     var10000 = var245;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  String var255;
                  try {
                     var255 = var11.toString();
                  } catch (Throwable var244) {
                     var10000 = var244;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  int var4;
                  try {
                     var4 = var255.length();
                  } catch (Throwable var243) {
                     var10000 = var243;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  int var5;
                  try {
                     var5 = var6.length();
                  } catch (Throwable var242) {
                     var10000 = var242;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  try {
                     var10 = MAX_BAGGAGE_STRING_LENGTH;
                  } catch (Throwable var241) {
                     var10000 = var241;
                     var10001 = false;
                     break label2352;
                  }

                  var3 = var2;

                  label2353: {
                     try {
                        if (var5 + var4 > var10) {
                           break label2353;
                        }
                     } catch (Throwable var240) {
                        var10000 = var240;
                        var10001 = false;
                        break label2352;
                     }

                     ++var2;
                     var3 = var2;

                     try {
                        var6.append(var255);
                     } catch (Throwable var239) {
                        var10000 = var239;
                        var10001 = false;
                        break label2352;
                     }

                     var1 = ",";
                     continue;
                  }

                  var3 = var2;

                  label2279:
                  try {
                     this.logger.log(SentryLevel.ERROR, "Not adding baggage value %s as the total header value length would exceed the maximum of %s.", var8, var10);
                     continue;
                  } catch (Throwable var238) {
                     var10000 = var238;
                     var10001 = false;
                     break label2279;
                  }
               }

               Throwable var254 = var10000;
               this.logger.log(SentryLevel.ERROR, var254, "Unable to encode baggage key value pair (key=%s,value=%s).", var8, var9);
               var2 = var3;
            }
         }
      }
   }

   public TraceContext toTraceContext() {
      String var1 = this.getTraceId();
      String var2 = this.getPublicKey();
      return var1 != null && var2 != null ? new TraceContext(new SentryId(var1), var2, this.getRelease(), this.getEnvironment(), this.getUserId(), this.getUserSegment(), this.getTransaction(), this.getSampleRate()) : null;
   }

   public static final class DSCKeys {
      public static final String ENVIRONMENT = "sentry-environment";
      public static final String PUBLIC_KEY = "sentry-public_key";
      public static final String RELEASE = "sentry-release";
      public static final String SAMPLE_RATE = "sentry-sample_rate";
      public static final String TRACE_ID = "sentry-trace_id";
      public static final String TRANSACTION = "sentry-transaction";
      public static final String USER_ID = "sentry-user_id";
      public static final String USER_SEGMENT = "sentry-user_segment";
   }
}
