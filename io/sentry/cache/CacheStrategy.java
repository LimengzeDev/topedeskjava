package io.sentry.cache;

import io.sentry.ISerializer;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.clientreport.DiscardReason;
import io.sentry.util.Objects;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

abstract class CacheStrategy {
   protected static final Charset UTF_8 = Charset.forName("UTF-8");
   protected final File directory;
   private final int maxSize;
   protected final SentryOptions options;
   protected final ISerializer serializer;

   CacheStrategy(SentryOptions var1, String var2, int var3) {
      Objects.requireNonNull(var2, "Directory is required.");
      this.options = (SentryOptions)Objects.requireNonNull(var1, "SentryOptions is required.");
      this.serializer = var1.getSerializer();
      this.directory = new File(var2);
      this.maxSize = var3;
   }

   private SentryEnvelope buildNewEnvelope(SentryEnvelope var1, SentryEnvelopeItem var2) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = var1.getItems().iterator();

      while(var4.hasNext()) {
         var3.add((SentryEnvelopeItem)var4.next());
      }

      var3.add(var2);
      return new SentryEnvelope(var1.getHeader(), var3);
   }

   private Session getFirstSession(SentryEnvelope var1) {
      Iterator var2 = var1.getItems().iterator();

      SentryEnvelopeItem var3;
      do {
         if (!var2.hasNext()) {
            return null;
         }

         var3 = (SentryEnvelopeItem)var2.next();
      } while(!this.isSessionType(var3));

      return this.readSession(var3);
   }

   private boolean isSessionType(SentryEnvelopeItem var1) {
      return var1 == null ? false : var1.getHeader().getType().equals(SentryItemType.Session);
   }

   private boolean isValidEnvelope(SentryEnvelope var1) {
      return var1.getItems().iterator().hasNext();
   }

   private boolean isValidSession(Session var1) {
      boolean var3 = var1.getStatus().equals(Session.State.Ok);
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (var1.getSessionId() != null) {
            var2 = true;
         }

         return var2;
      }
   }

   // $FF: synthetic method
   static int lambda$sortFilesOldestToNewest$0(File var0, File var1) {
      return Long.compare(var0.lastModified(), var1.lastModified());
   }

   private void moveInitFlagIfNecessary(File var1, File[] var2) {
      SentryEnvelope var16 = this.readEnvelope(var1);
      if (var16 != null && this.isValidEnvelope(var16)) {
         this.options.getClientReportRecorder().recordLostEnvelope(DiscardReason.CACHE_OVERFLOW, var16);
         Session var10 = this.getFirstSession(var16);
         if (var10 != null && this.isValidSession(var10)) {
            Boolean var17 = var10.getInit();
            if (var17 != null && var17) {
               int var4 = var2.length;

               for(int var3 = 0; var3 < var4; ++var3) {
                  File var9 = var2[var3];
                  SentryEnvelope var11 = this.readEnvelope(var9);
                  if (var11 != null && this.isValidEnvelope(var11)) {
                     Object var8 = null;
                     SentryEnvelopeItem var7 = null;
                     Iterator var12 = var11.getItems().iterator();

                     SentryEnvelopeItem var18;
                     while(true) {
                        var18 = (SentryEnvelopeItem)var8;
                        if (!var12.hasNext()) {
                           break;
                        }

                        var18 = (SentryEnvelopeItem)var12.next();
                        if (this.isSessionType(var18)) {
                           Session var13 = this.readSession(var18);
                           if (var13 != null && this.isValidSession(var13)) {
                              var17 = var13.getInit();
                              if (var17 != null && var17) {
                                 this.options.getLogger().log(SentryLevel.ERROR, "Session %s has 2 times the init flag.", var10.getSessionId());
                                 return;
                              }

                              if (var10.getSessionId() != null && var10.getSessionId().equals(var13.getSessionId())) {
                                 var13.setInitAsTrue();
                                 var18 = var7;

                                 label68: {
                                    IOException var10000;
                                    label100: {
                                       boolean var10001;
                                       try {
                                          var7 = SentryEnvelopeItem.fromSession(this.serializer, var13);
                                       } catch (IOException var15) {
                                          var10000 = var15;
                                          var10001 = false;
                                          break label100;
                                       }

                                       var18 = var7;

                                       try {
                                          var12.remove();
                                          break label68;
                                       } catch (IOException var14) {
                                          var10000 = var14;
                                          var10001 = false;
                                       }
                                    }

                                    IOException var19 = var10000;
                                    this.options.getLogger().log(SentryLevel.ERROR, var19, "Failed to create new envelope item for the session %s", var10.getSessionId());
                                    break;
                                 }

                                 var18 = var7;
                                 break;
                              }
                           }
                        }
                     }

                     if (var18 != null) {
                        var16 = this.buildNewEnvelope(var11, var18);
                        long var5 = var9.lastModified();
                        if (!var9.delete()) {
                           this.options.getLogger().log(SentryLevel.WARNING, "File can't be deleted: %s", var9.getAbsolutePath());
                        }

                        this.saveNewEnvelope(var16, var9, var5);
                        break;
                     }
                  }
               }
            }
         }
      }

   }

   private SentryEnvelope readEnvelope(File var1) {
      IOException var10000;
      label116: {
         BufferedInputStream var2;
         boolean var10001;
         try {
            FileInputStream var3 = new FileInputStream(var1);
            var2 = new BufferedInputStream(var3);
         } catch (IOException var21) {
            var10000 = var21;
            var10001 = false;
            break label116;
         }

         SentryEnvelope var23;
         try {
            var23 = this.serializer.deserializeEnvelope(var2);
         } catch (Throwable var20) {
            Throwable var22 = var20;

            try {
               var2.close();
            } catch (Throwable var18) {
               Throwable var25 = var18;

               label101:
               try {
                  var22.addSuppressed(var25);
                  break label101;
               } catch (IOException var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label116;
               }
            }

            try {
               throw var22;
            } catch (IOException var16) {
               var10000 = var16;
               var10001 = false;
               break label116;
            }
         }

         try {
            var2.close();
            return var23;
         } catch (IOException var19) {
            var10000 = var19;
            var10001 = false;
         }
      }

      IOException var24 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, "Failed to deserialize the envelope.", (Throwable)var24);
      return null;
   }

   private Session readSession(SentryEnvelopeItem var1) {
      Throwable var47;
      Throwable var10000;
      label260: {
         BufferedReader var2;
         boolean var10001;
         try {
            ByteArrayInputStream var4 = new ByteArrayInputStream(var1.getData());
            InputStreamReader var3 = new InputStreamReader(var4, UTF_8);
            var2 = new BufferedReader(var3);
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label260;
         }

         Session var48;
         try {
            var48 = (Session)this.serializer.deserialize(var2, Session.class);
         } catch (Throwable var45) {
            var47 = var45;

            try {
               var2.close();
            } catch (Throwable var43) {
               Throwable var49 = var43;

               label245:
               try {
                  var47.addSuppressed(var49);
                  break label245;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label260;
               }
            }

            try {
               throw var47;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label260;
            }
         }

         label252:
         try {
            var2.close();
            return var48;
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label252;
         }
      }

      var47 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, "Failed to deserialize the session.", var47);
      return null;
   }

   private void saveNewEnvelope(SentryEnvelope var1, File var2, long var3) {
      Throwable var10000;
      Throwable var48;
      label281: {
         FileOutputStream var5;
         boolean var10001;
         try {
            var5 = new FileOutputStream(var2);
         } catch (Throwable var47) {
            var10000 = var47;
            var10001 = false;
            break label281;
         }

         try {
            this.serializer.serialize((SentryEnvelope)var1, (OutputStream)var5);
            var2.setLastModified(var3);
         } catch (Throwable var46) {
            var48 = var46;

            try {
               var5.close();
            } catch (Throwable var44) {
               Throwable var49 = var44;

               label265:
               try {
                  var48.addSuppressed(var49);
                  break label265;
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label281;
               }
            }

            try {
               throw var48;
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label281;
            }
         }

         label272:
         try {
            var5.close();
            return;
         } catch (Throwable var45) {
            var10000 = var45;
            var10001 = false;
            break label272;
         }
      }

      var48 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, "Failed to serialize the new envelope to the disk.", var48);
   }

   private void sortFilesOldestToNewest(File[] var1) {
      if (var1.length > 1) {
         Arrays.sort(var1, CacheStrategy$$ExternalSyntheticLambda0.INSTANCE);
      }

   }

   protected boolean isDirectoryValid() {
      if (this.directory.isDirectory() && this.directory.canWrite() && this.directory.canRead()) {
         return true;
      } else {
         this.options.getLogger().log(SentryLevel.ERROR, "The directory for caching files is inaccessible.: %s", this.directory.getAbsolutePath());
         return false;
      }
   }

   protected void rotateCacheIfNeeded(File[] var1) {
      int var2 = var1.length;
      if (var2 >= this.maxSize) {
         this.options.getLogger().log(SentryLevel.WARNING, "Cache folder if full (respecting maxSize). Rotating files");
         int var3 = var2 - this.maxSize + 1;
         this.sortFilesOldestToNewest(var1);
         File[] var5 = (File[])Arrays.copyOfRange(var1, var3, var2);

         for(var2 = 0; var2 < var3; ++var2) {
            File var4 = var1[var2];
            this.moveInitFlagIfNecessary(var4, var5);
            if (!var4.delete()) {
               this.options.getLogger().log(SentryLevel.WARNING, "File can't be deleted: %s", var4.getAbsolutePath());
            }
         }
      }

   }
}
