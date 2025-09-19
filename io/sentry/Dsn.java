package io.sentry;

import io.sentry.util.Objects;
import java.net.URI;

final class Dsn {
   private final String path;
   private final String projectId;
   private final String publicKey;
   private final String secretKey;
   private final URI sentryUri;

   Dsn(String var1) throws IllegalArgumentException {
      Throwable var10000;
      label1354: {
         URI var3;
         URI var5;
         boolean var10001;
         try {
            Objects.requireNonNull(var1, "The DSN is required.");
            var3 = new URI(var1);
            var5 = var3.normalize();
            var1 = var5.getUserInfo();
         } catch (Throwable var160) {
            var10000 = var160;
            var10001 = false;
            break label1354;
         }

         IllegalArgumentException var167;
         if (var1 != null) {
            label1355: {
               String[] var164;
               try {
                  if (var1.isEmpty()) {
                     break label1355;
                  }

                  var164 = var1.split(":", -1);
               } catch (Throwable var163) {
                  var10000 = var163;
                  var10001 = false;
                  break label1354;
               }

               var1 = var164[0];

               try {
                  this.publicKey = var1;
               } catch (Throwable var159) {
                  var10000 = var159;
                  var10001 = false;
                  break label1354;
               }

               if (var1 != null) {
                  label1353: {
                     label1331: {
                        label1330: {
                           try {
                              if (var1.isEmpty()) {
                                 break label1353;
                              }

                              if (var164.length > 1) {
                                 break label1330;
                              }
                           } catch (Throwable var162) {
                              var10000 = var162;
                              var10001 = false;
                              break label1354;
                           }

                           var1 = null;
                           break label1331;
                        }

                        var1 = var164[1];
                     }

                     try {
                        this.secretKey = var1;
                        var1 = var5.getPath();
                     } catch (Throwable var158) {
                        var10000 = var158;
                        var10001 = false;
                        break label1354;
                     }

                     String var165 = var1;

                     try {
                        if (var1.endsWith("/")) {
                           var165 = var1.substring(0, var1.length() - 1);
                        }
                     } catch (Throwable var157) {
                        var10000 = var157;
                        var10001 = false;
                        break label1354;
                     }

                     int var2;
                     String var4;
                     try {
                        var2 = var165.lastIndexOf("/") + 1;
                        var4 = var165.substring(0, var2);
                     } catch (Throwable var156) {
                        var10000 = var156;
                        var10001 = false;
                        break label1354;
                     }

                     var1 = var4;

                     try {
                        if (!var4.endsWith("/")) {
                           StringBuilder var166 = new StringBuilder();
                           var166.append(var4);
                           var166.append("/");
                           var1 = var166.toString();
                        }
                     } catch (Throwable var155) {
                        var10000 = var155;
                        var10001 = false;
                        break label1354;
                     }

                     try {
                        this.path = var1;
                        String var7 = var165.substring(var2);
                        this.projectId = var7;
                        if (!var7.isEmpty()) {
                           String var6 = var5.getScheme();
                           var4 = var5.getHost();
                           var2 = var5.getPort();
                           StringBuilder var169 = new StringBuilder();
                           var169.append(var1);
                           var169.append("api/");
                           var169.append(var7);
                           var3 = new URI(var6, (String)null, var4, var2, var169.toString(), (String)null, (String)null);
                           this.sentryUri = var3;
                           return;
                        }
                     } catch (Throwable var161) {
                        var10000 = var161;
                        var10001 = false;
                        break label1354;
                     }

                     try {
                        var167 = new IllegalArgumentException("Invalid DSN: A Project Id is required.");
                        throw var167;
                     } catch (Throwable var152) {
                        var10000 = var152;
                        var10001 = false;
                        break label1354;
                     }
                  }
               }

               try {
                  var167 = new IllegalArgumentException("Invalid DSN: No public key provided.");
                  throw var167;
               } catch (Throwable var153) {
                  var10000 = var153;
                  var10001 = false;
                  break label1354;
               }
            }
         }

         label1300:
         try {
            var167 = new IllegalArgumentException("Invalid DSN: No public key provided.");
            throw var167;
         } catch (Throwable var154) {
            var10000 = var154;
            var10001 = false;
            break label1300;
         }
      }

      Throwable var168 = var10000;
      throw new IllegalArgumentException(var168);
   }

   public String getPath() {
      return this.path;
   }

   public String getProjectId() {
      return this.projectId;
   }

   public String getPublicKey() {
      return this.publicKey;
   }

   public String getSecretKey() {
      return this.secretKey;
   }

   URI getSentryUri() {
      return this.sentryUri;
   }
}
