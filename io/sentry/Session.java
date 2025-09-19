package io.sentry;

import io.sentry.protocol.User;
import io.sentry.util.StringUtils;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public final class Session implements JsonUnknown, JsonSerializable {
   private final String distinctId;
   private Double duration;
   private final String environment;
   private final AtomicInteger errorCount;
   private Boolean init;
   private final String ipAddress;
   private final String release;
   private Long sequence;
   private final UUID sessionId;
   private final Object sessionLock;
   private final Date started;
   private State status;
   private Date timestamp;
   private Map<String, Object> unknown;
   private String userAgent;

   public Session(State var1, Date var2, Date var3, int var4, String var5, UUID var6, Boolean var7, Long var8, Double var9, String var10, String var11, String var12, String var13) {
      this.sessionLock = new Object();
      this.status = var1;
      this.started = var2;
      this.timestamp = var3;
      this.errorCount = new AtomicInteger(var4);
      this.distinctId = var5;
      this.sessionId = var6;
      this.init = var7;
      this.sequence = var8;
      this.duration = var9;
      this.ipAddress = var10;
      this.userAgent = var11;
      this.environment = var12;
      this.release = var13;
   }

   public Session(String var1, User var2, String var3, String var4) {
      State var5 = Session.State.Ok;
      Date var8 = DateUtils.getCurrentDateTime();
      Date var6 = DateUtils.getCurrentDateTime();
      UUID var7 = UUID.randomUUID();
      String var9;
      if (var2 != null) {
         var9 = var2.getIpAddress();
      } else {
         var9 = null;
      }

      this(var5, var8, var6, 0, var1, var7, true, (Long)null, (Double)null, var9, (String)null, var3, var4);
   }

   private double calculateDurationTime(Date var1) {
      return (double)Math.abs(var1.getTime() - this.started.getTime()) / 1000.0;
   }

   private long getSequenceTimestamp(Date var1) {
      long var4 = var1.getTime();
      long var2 = var4;
      if (var4 < 0L) {
         var2 = Math.abs(var4);
      }

      return var2;
   }

   public Session clone() {
      return new Session(this.status, this.started, this.timestamp, this.errorCount.get(), this.distinctId, this.sessionId, this.init, this.sequence, this.duration, this.ipAddress, this.userAgent, this.environment, this.release);
   }

   public void end() {
      this.end(DateUtils.getCurrentDateTime());
   }

   public void end(Date var1) {
      Object var2 = this.sessionLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label433: {
         try {
            this.init = null;
            if (this.status == Session.State.Ok) {
               this.status = Session.State.Exited;
            }
         } catch (Throwable var58) {
            var10000 = var58;
            var10001 = false;
            break label433;
         }

         if (var1 != null) {
            try {
               this.timestamp = var1;
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label433;
            }
         } else {
            try {
               this.timestamp = DateUtils.getCurrentDateTime();
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label433;
            }
         }

         try {
            var1 = this.timestamp;
         } catch (Throwable var55) {
            var10000 = var55;
            var10001 = false;
            break label433;
         }

         if (var1 != null) {
            try {
               this.duration = this.calculateDurationTime(var1);
               this.sequence = this.getSequenceTimestamp(this.timestamp);
            } catch (Throwable var54) {
               var10000 = var54;
               var10001 = false;
               break label433;
            }
         }

         label413:
         try {
            return;
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            break label413;
         }
      }

      while(true) {
         Throwable var59 = var10000;

         try {
            throw var59;
         } catch (Throwable var52) {
            var10000 = var52;
            var10001 = false;
            continue;
         }
      }
   }

   public int errorCount() {
      return this.errorCount.get();
   }

   public String getDistinctId() {
      return this.distinctId;
   }

   public Double getDuration() {
      return this.duration;
   }

   public String getEnvironment() {
      return this.environment;
   }

   public Boolean getInit() {
      return this.init;
   }

   public String getIpAddress() {
      return this.ipAddress;
   }

   public String getRelease() {
      return this.release;
   }

   public Long getSequence() {
      return this.sequence;
   }

   public UUID getSessionId() {
      return this.sessionId;
   }

   public Date getStarted() {
      Date var1 = this.started;
      return var1 == null ? null : (Date)var1.clone();
   }

   public State getStatus() {
      return this.status;
   }

   public Date getTimestamp() {
      Date var1 = this.timestamp;
      if (var1 != null) {
         var1 = (Date)var1.clone();
      } else {
         var1 = null;
      }

      return var1;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public String getUserAgent() {
      return this.userAgent;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.sessionId != null) {
         var1.name("sid").value(this.sessionId.toString());
      }

      if (this.distinctId != null) {
         var1.name("did").value(this.distinctId);
      }

      if (this.init != null) {
         var1.name("init").value(this.init);
      }

      var1.name("started").value(var2, this.started);
      var1.name("status").value(var2, this.status.name().toLowerCase(Locale.ROOT));
      if (this.sequence != null) {
         var1.name("seq").value(this.sequence);
      }

      var1.name("errors").value((long)this.errorCount.intValue());
      if (this.duration != null) {
         var1.name("duration").value(this.duration);
      }

      if (this.timestamp != null) {
         var1.name("timestamp").value(var2, this.timestamp);
      }

      var1.name("attrs");
      var1.beginObject();
      var1.name("release").value(var2, this.release);
      if (this.environment != null) {
         var1.name("environment").value(var2, this.environment);
      }

      if (this.ipAddress != null) {
         var1.name("ip_address").value(var2, this.ipAddress);
      }

      if (this.userAgent != null) {
         var1.name("user_agent").value(var2, this.userAgent);
      }

      var1.endObject();
      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var4 = var3.keySet().iterator();

         while(var4.hasNext()) {
            String var5 = (String)var4.next();
            Object var6 = this.unknown.get(var5);
            var1.name(var5);
            var1.value(var2, var6);
         }
      }

      var1.endObject();
   }

   public void setInitAsTrue() {
      this.init = true;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public boolean update(State var1, String var2, boolean var3) {
      Throwable var10000;
      boolean var10001;
      label481: {
         Object var6 = this.sessionLock;
         synchronized(var6){}
         boolean var4 = false;
         boolean var5 = true;
         if (var1 != null) {
            try {
               this.status = var1;
            } catch (Throwable var62) {
               var10000 = var62;
               var10001 = false;
               break label481;
            }

            var4 = true;
         }

         if (var2 != null) {
            try {
               this.userAgent = var2;
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break label481;
            }

            var4 = true;
         }

         if (var3) {
            try {
               this.errorCount.addAndGet(1);
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break label481;
            }

            var4 = var5;
         }

         if (var4) {
            Date var63;
            try {
               this.init = null;
               var63 = DateUtils.getCurrentDateTime();
               this.timestamp = var63;
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label481;
            }

            if (var63 != null) {
               try {
                  this.sequence = this.getSequenceTimestamp(var63);
               } catch (Throwable var58) {
                  var10000 = var58;
                  var10001 = false;
                  break label481;
               }
            }
         }

         label456:
         try {
            return var4;
         } catch (Throwable var57) {
            var10000 = var57;
            var10001 = false;
            break label456;
         }
      }

      while(true) {
         Throwable var64 = var10000;

         try {
            throw var64;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            continue;
         }
      }
   }

   public static final class Deserializer implements JsonDeserializer<Session> {
      private Exception missingRequiredFieldException(String var1, ILogger var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Missing required field \"");
         var3.append(var1);
         var3.append("\"");
         String var5 = var3.toString();
         IllegalStateException var4 = new IllegalStateException(var5);
         var2.log(SentryLevel.ERROR, var5, (Throwable)var4);
         return var4;
      }

      public Session deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         var1.beginObject();
         Integer var14 = null;
         State var13 = null;
         Date var12 = null;
         Date var11 = null;
         ConcurrentHashMap var4 = null;
         String var10 = null;
         UUID var9 = null;
         Boolean var7 = null;
         Long var17 = null;
         Double var16 = null;
         String var5 = null;
         String var6 = null;
         String var15 = null;
         String var8 = null;

         while(true) {
            JsonToken var18 = var1.peek();
            JsonToken var19 = JsonToken.NAME;
            if (var18 != var19) {
               if (var13 != null) {
                  if (var12 != null) {
                     if (var14 != null) {
                        if (var8 != null) {
                           Session var28 = new Session(var13, var12, var11, var14, var10, var9, var7, var17, var16, var5, var6, var15, var8);
                           var28.setUnknown(var4);
                           var1.endObject();
                           return var28;
                        }

                        throw this.missingRequiredFieldException("release", var2);
                     }

                     throw this.missingRequiredFieldException("errors", var2);
                  }

                  throw this.missingRequiredFieldException("started", var2);
               }

               throw this.missingRequiredFieldException("status", var2);
            }

            byte var3;
            String var35;
            label123: {
               var35 = var1.nextName();
               var35.hashCode();
               switch (var35) {
                  case "duration":
                     var3 = 0;
                     break label123;
                  case "started":
                     var3 = 1;
                     break label123;
                  case "errors":
                     var3 = 2;
                     break label123;
                  case "status":
                     var3 = 3;
                     break label123;
                  case "did":
                     var3 = 4;
                     break label123;
                  case "seq":
                     var3 = 5;
                     break label123;
                  case "sid":
                     var3 = 6;
                     break label123;
                  case "init":
                     var3 = 7;
                     break label123;
                  case "timestamp":
                     var3 = 8;
                     break label123;
                  case "attrs":
                     var3 = 9;
                     break label123;
               }

               var3 = -1;
            }

            ConcurrentHashMap var21;
            UUID var38;
            Boolean var39;
            label164: {
               String var29;
               Double var30;
               Boolean var32;
               UUID var33;
               label176: {
                  label161: {
                     Date var20;
                     String var22;
                     UUID var23;
                     Boolean var24;
                     Date var36;
                     Integer var37;
                     switch (var3) {
                        case 0:
                           Double var40 = var1.nextDoubleOrNull();
                           String var34 = var15;
                           var35 = var6;
                           var21 = var4;
                           var33 = var9;
                           var32 = var7;
                           var30 = var40;
                           var6 = var5;
                           var5 = var35;
                           var29 = var34;
                           break label176;
                        case 1:
                           var36 = var1.nextDateOrNull(var2);
                           var37 = var14;
                           var20 = var11;
                           var21 = var4;
                           var22 = var10;
                           var23 = var9;
                           var24 = var7;
                           break;
                        case 2:
                           var37 = var1.nextIntegerOrNull();
                           var36 = var12;
                           var20 = var11;
                           var21 = var4;
                           var22 = var10;
                           var23 = var9;
                           var24 = var7;
                           break;
                        case 3:
                           String var25 = StringUtils.capitalize(var1.nextStringOrNull());
                           var37 = var14;
                           var36 = var12;
                           var20 = var11;
                           var21 = var4;
                           var22 = var10;
                           var23 = var9;
                           var24 = var7;
                           if (var25 != null) {
                              var13 = Session.State.valueOf(var25);
                              var37 = var14;
                              var36 = var12;
                              var20 = var11;
                              var21 = var4;
                              var22 = var10;
                              var23 = var9;
                              var24 = var7;
                           }
                           break;
                        case 4:
                           var22 = var1.nextStringOrNull();
                           var24 = var7;
                           var23 = var9;
                           var21 = var4;
                           var20 = var11;
                           var36 = var12;
                           var37 = var14;
                           break;
                        case 5:
                           var17 = var1.nextLongOrNull();
                           var35 = var15;
                           var15 = var6;
                           var21 = var4;
                           var38 = var9;
                           var39 = var7;
                           var6 = var5;
                           break label164;
                        case 6:
                           label154: {
                              label153: {
                                 try {
                                    var35 = var1.nextStringOrNull();
                                 } catch (IllegalArgumentException var27) {
                                    var35 = null;
                                    break label153;
                                 }

                                 try {
                                    var23 = UUID.fromString(var35);
                                    break label154;
                                 } catch (IllegalArgumentException var26) {
                                 }
                              }

                              var2.log(SentryLevel.ERROR, "%s sid is not valid.", var35);
                              var37 = var14;
                              var36 = var12;
                              var20 = var11;
                              var21 = var4;
                              var22 = var10;
                              var23 = var9;
                              var24 = var7;
                              break;
                           }

                           var37 = var14;
                           var36 = var12;
                           var20 = var11;
                           var21 = var4;
                           var22 = var10;
                           var24 = var7;
                           break;
                        case 7:
                           var24 = var1.nextBooleanOrNull();
                           var37 = var14;
                           var36 = var12;
                           var20 = var11;
                           var21 = var4;
                           var22 = var10;
                           var23 = var9;
                           break;
                        case 8:
                           var20 = var1.nextDateOrNull(var2);
                           var37 = var14;
                           var36 = var12;
                           var21 = var4;
                           var22 = var10;
                           var23 = var9;
                           var24 = var7;
                           break;
                        case 9:
                           var1.beginObject();
                           var35 = var6;
                           var6 = var5;
                           var5 = var35;

                           while(var1.peek() == JsonToken.NAME) {
                              label139: {
                                 var35 = var1.nextName();
                                 var35.hashCode();
                                 switch (var35) {
                                    case "environment":
                                       var3 = 0;
                                       break label139;
                                    case "release":
                                       var3 = 1;
                                       break label139;
                                    case "ip_address":
                                       var3 = 2;
                                       break label139;
                                    case "user_agent":
                                       var3 = 3;
                                       break label139;
                                 }

                                 var3 = -1;
                              }

                              switch (var3) {
                                 case 0:
                                    var15 = var1.nextStringOrNull();
                                    break;
                                 case 1:
                                    var8 = var1.nextStringOrNull();
                                    break;
                                 case 2:
                                    var6 = var1.nextStringOrNull();
                                    break;
                                 case 3:
                                    var5 = var1.nextStringOrNull();
                                    break;
                                 default:
                                    var1.skipValue();
                              }
                           }

                           var1.endObject();
                           var35 = var15;
                           var21 = var4;
                           var33 = var9;
                           var32 = var7;
                           var29 = var35;
                           break label161;
                        default:
                           var21 = var4;
                           if (var4 == null) {
                              var21 = new ConcurrentHashMap();
                           }

                           var1.nextUnknown(var2, var21, var35);
                           var37 = var14;
                           var36 = var12;
                           var20 = var11;
                           var22 = var10;
                           var23 = var9;
                           var24 = var7;
                     }

                     var29 = var15;
                     String var31 = var6;
                     var6 = var5;
                     var5 = var31;
                     var32 = var24;
                     var33 = var23;
                     var10 = var22;
                     var11 = var20;
                     var12 = var36;
                     var14 = var37;
                  }

                  var30 = var16;
               }

               var38 = var33;
               var39 = var32;
               var16 = var30;
               var15 = var5;
               var35 = var29;
            }

            var4 = var21;
            var9 = var38;
            var7 = var39;
            var5 = var6;
            var6 = var15;
            var15 = var35;
         }
      }
   }

   public static final class JsonKeys {
      public static final String ATTRS = "attrs";
      public static final String DID = "did";
      public static final String DURATION = "duration";
      public static final String ENVIRONMENT = "environment";
      public static final String ERRORS = "errors";
      public static final String INIT = "init";
      public static final String IP_ADDRESS = "ip_address";
      public static final String RELEASE = "release";
      public static final String SEQ = "seq";
      public static final String SID = "sid";
      public static final String STARTED = "started";
      public static final String STATUS = "status";
      public static final String TIMESTAMP = "timestamp";
      public static final String USER_AGENT = "user_agent";
   }

   public static enum State {
      private static final State[] $VALUES;
      Abnormal,
      Crashed,
      Exited,
      Ok;

      static {
         State var0 = new State("Ok", 0);
         Ok = var0;
         State var3 = new State("Exited", 1);
         Exited = var3;
         State var2 = new State("Crashed", 2);
         Crashed = var2;
         State var1 = new State("Abnormal", 3);
         Abnormal = var1;
         $VALUES = new State[]{var0, var3, var2, var1};
      }
   }
}
