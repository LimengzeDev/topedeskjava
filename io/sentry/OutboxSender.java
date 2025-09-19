package io.sentry;

import io.sentry.hints.Flushable;
import io.sentry.hints.Resettable;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.CollectionUtils;
import io.sentry.util.HintUtils;
import io.sentry.util.LogUtils;
import io.sentry.util.Objects;
import io.sentry.util.SampleRateUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Iterator;

public final class OutboxSender extends DirectoryProcessor implements IEnvelopeSender {
   private static final Charset UTF_8 = Charset.forName("UTF-8");
   private final IEnvelopeReader envelopeReader;
   private final IHub hub;
   private final ILogger logger;
   private final ISerializer serializer;

   public OutboxSender(IHub var1, IEnvelopeReader var2, ISerializer var3, ILogger var4, long var5) {
      super(var4, var5);
      this.hub = (IHub)Objects.requireNonNull(var1, "Hub is required.");
      this.envelopeReader = (IEnvelopeReader)Objects.requireNonNull(var2, "Envelope reader is required.");
      this.serializer = (ISerializer)Objects.requireNonNull(var3, "Serializer is required.");
      this.logger = (ILogger)Objects.requireNonNull(var4, "Logger is required.");
   }

   private TracesSamplingDecision extractSamplingDecision(TraceContext var1) {
      Boolean var2 = true;
      if (var1 != null) {
         String var5 = var1.getSampleRate();
         if (var5 != null) {
            try {
               Double var3 = Double.parseDouble(var5);
               if (SampleRateUtils.isValidTracesSampleRate(var3, false)) {
                  TracesSamplingDecision var6 = new TracesSamplingDecision(var2, var3);
                  return var6;
               }

               this.logger.log(SentryLevel.ERROR, "Invalid sample rate parsed from TraceContext: %s", var5);
            } catch (Exception var4) {
               this.logger.log(SentryLevel.ERROR, "Unable to parse sample rate from TraceContext: %s", var5);
            }
         }
      }

      return new TracesSamplingDecision(var2);
   }

   // $FF: synthetic method
   static void lambda$processEnvelope$1(Resettable var0) {
      var0.reset();
   }

   private void logEnvelopeItemNull(SentryEnvelopeItem var1, int var2) {
      this.logger.log(SentryLevel.ERROR, "Item %d of type %s returned null by the parser.", var2, var1.getHeader().getType());
   }

   private void logItemCaptured(int var1) {
      this.logger.log(SentryLevel.DEBUG, "Item %d is being captured.", var1);
   }

   private void logTimeout(SentryId var1) {
      this.logger.log(SentryLevel.WARNING, "Timed out waiting for event id submission: %s", var1);
   }

   private void logUnexpectedEventId(SentryEnvelope var1, SentryId var2, int var3) {
      this.logger.log(SentryLevel.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", var3, var1.getHeader().getEventId(), var2);
   }

   private void processEnvelope(SentryEnvelope var1, Hint var2) throws IOException {
      this.logger.log(SentryLevel.DEBUG, "Processing Envelope with %d item(s)", CollectionUtils.size(var1.getItems()));
      Iterator var4 = var1.getItems().iterator();
      int var3 = 0;

      while(var4.hasNext()) {
         SentryEnvelopeItem var5 = (SentryEnvelopeItem)var4.next();
         ++var3;
         if (var5.getHeader() == null) {
            this.logger.log(SentryLevel.ERROR, "Item %d has no header", var3);
         } else {
            BufferedReader var6;
            Throwable var10000;
            boolean var10001;
            Throwable var561;
            Throwable var563;
            if (SentryItemType.Event.equals(var5.getHeader().getType())) {
               label4476: {
                  label4485: {
                     try {
                        ByteArrayInputStream var8 = new ByteArrayInputStream(var5.getData());
                        InputStreamReader var7 = new InputStreamReader(var8, UTF_8);
                        var6 = new BufferedReader(var7);
                     } catch (Throwable var560) {
                        var10000 = var560;
                        var10001 = false;
                        break label4485;
                     }

                     label4486: {
                        SentryEvent var566;
                        try {
                           var566 = (SentryEvent)this.serializer.deserialize(var6, SentryEvent.class);
                        } catch (Throwable var559) {
                           var10000 = var559;
                           var10001 = false;
                           break label4486;
                        }

                        label4467: {
                           if (var566 == null) {
                              try {
                                 this.logEnvelopeItemNull(var5, var3);
                              } catch (Throwable var556) {
                                 var10000 = var556;
                                 var10001 = false;
                                 break label4486;
                              }
                           } else {
                              label4464: {
                                 try {
                                    if (var1.getHeader().getEventId() == null || var1.getHeader().getEventId().equals(var566.getEventId())) {
                                       break label4464;
                                    }

                                    this.logUnexpectedEventId(var1, var566.getEventId(), var3);
                                 } catch (Throwable var558) {
                                    var10000 = var558;
                                    var10001 = false;
                                    break label4486;
                                 }

                                 try {
                                    var6.close();
                                    continue;
                                 } catch (Throwable var543) {
                                    var10000 = var543;
                                    var10001 = false;
                                    break label4485;
                                 }
                              }

                              try {
                                 this.hub.captureEvent(var566, var2);
                                 this.logItemCaptured(var3);
                                 if (!this.waitFlush(var2)) {
                                    this.logTimeout(var566.getEventId());
                                    break label4467;
                                 }
                              } catch (Throwable var557) {
                                 var10000 = var557;
                                 var10001 = false;
                                 break label4486;
                              }
                           }

                           try {
                              var6.close();
                              break label4476;
                           } catch (Throwable var555) {
                              var10000 = var555;
                              var10001 = false;
                              break label4485;
                           }
                        }

                        try {
                           var6.close();
                           break;
                        } catch (Throwable var542) {
                           var10000 = var542;
                           var10001 = false;
                           break label4485;
                        }
                     }

                     var561 = var10000;

                     try {
                        var6.close();
                     } catch (Throwable var554) {
                        var563 = var554;

                        label4444:
                        try {
                           var561.addSuppressed(var563);
                           break label4444;
                        } catch (Throwable var553) {
                           var10000 = var553;
                           var10001 = false;
                           break label4485;
                        }
                     }

                     label4399:
                     try {
                        throw var561;
                     } catch (Throwable var541) {
                        var10000 = var541;
                        var10001 = false;
                        break label4399;
                     }
                  }

                  var561 = var10000;
                  this.logger.log(SentryLevel.ERROR, "Item failed to process.", var561);
               }
            } else if (SentryItemType.Transaction.equals(var5.getHeader().getType())) {
               label4440: {
                  label4488: {
                     try {
                        ByteArrayInputStream var567 = new ByteArrayInputStream(var5.getData());
                        InputStreamReader var569 = new InputStreamReader(var567, UTF_8);
                        var6 = new BufferedReader(var569);
                     } catch (Throwable var552) {
                        var10000 = var552;
                        var10001 = false;
                        break label4488;
                     }

                     label4489: {
                        SentryTransaction var568;
                        try {
                           var568 = (SentryTransaction)this.serializer.deserialize(var6, SentryTransaction.class);
                        } catch (Throwable var551) {
                           var10000 = var551;
                           var10001 = false;
                           break label4489;
                        }

                        label4431: {
                           label4430: {
                              if (var568 == null) {
                                 try {
                                    this.logEnvelopeItemNull(var5, var3);
                                 } catch (Throwable var548) {
                                    var10000 = var548;
                                    var10001 = false;
                                    break label4489;
                                 }
                              } else {
                                 try {
                                    if (var1.getHeader().getEventId() != null && !var1.getHeader().getEventId().equals(var568.getEventId())) {
                                       this.logUnexpectedEventId(var1, var568.getEventId(), var3);
                                       break label4431;
                                    }
                                 } catch (Throwable var550) {
                                    var10000 = var550;
                                    var10001 = false;
                                    break label4489;
                                 }

                                 TraceContext var562;
                                 try {
                                    var562 = var1.getHeader().getTraceContext();
                                    if (var568.getContexts().getTrace() != null) {
                                       var568.getContexts().getTrace().setSamplingDecision(this.extractSamplingDecision(var562));
                                    }
                                 } catch (Throwable var547) {
                                    var10000 = var547;
                                    var10001 = false;
                                    break label4489;
                                 }

                                 try {
                                    this.hub.captureTransaction(var568, var562, var2);
                                    this.logItemCaptured(var3);
                                    if (!this.waitFlush(var2)) {
                                       this.logTimeout(var568.getEventId());
                                       break label4430;
                                    }
                                 } catch (Throwable var549) {
                                    var10000 = var549;
                                    var10001 = false;
                                    break label4489;
                                 }
                              }

                              try {
                                 var6.close();
                                 break label4440;
                              } catch (Throwable var546) {
                                 var10000 = var546;
                                 var10001 = false;
                                 break label4488;
                              }
                           }

                           try {
                              var6.close();
                              break;
                           } catch (Throwable var540) {
                              var10000 = var540;
                              var10001 = false;
                              break label4488;
                           }
                        }

                        try {
                           var6.close();
                           continue;
                        } catch (Throwable var539) {
                           var10000 = var539;
                           var10001 = false;
                           break label4488;
                        }
                     }

                     var561 = var10000;

                     try {
                        var6.close();
                     } catch (Throwable var545) {
                        var563 = var545;

                        label4406:
                        try {
                           var561.addSuppressed(var563);
                           break label4406;
                        } catch (Throwable var544) {
                           var10000 = var544;
                           var10001 = false;
                           break label4488;
                        }
                     }

                     label4393:
                     try {
                        throw var561;
                     } catch (Throwable var538) {
                        var10000 = var538;
                        var10001 = false;
                        break label4393;
                     }
                  }

                  var561 = var10000;
                  this.logger.log(SentryLevel.ERROR, "Item failed to process.", var561);
               }
            } else {
               SentryEnvelope var565 = new SentryEnvelope(var1.getHeader().getEventId(), var1.getHeader().getSdkVersion(), var5);
               this.hub.captureEnvelope(var565, var2);
               this.logger.log(SentryLevel.DEBUG, "%s item %d is being captured.", var5.getHeader().getType().getItemType(), var3);
               if (!this.waitFlush(var2)) {
                  this.logger.log(SentryLevel.WARNING, "Timed out waiting for item type submission: %s", var5.getHeader().getType().getItemType());
                  break;
               }
            }

            Object var564 = HintUtils.getSentrySdkHint(var2);
            if (var564 instanceof SubmissionResult && !((SubmissionResult)var564).isSuccess()) {
               this.logger.log(SentryLevel.WARNING, "Envelope had a failed capture at item %d. No more items will be sent.", var3);
               break;
            }

            HintUtils.runIfHasType(var2, Resettable.class, OutboxSender$$ExternalSyntheticLambda1.INSTANCE);
         }
      }

   }

   private boolean waitFlush(Hint var1) {
      Object var2 = HintUtils.getSentrySdkHint(var1);
      if (var2 instanceof Flushable) {
         return ((Flushable)var2).waitFlush();
      } else {
         LogUtils.logNotInstanceOf(Flushable.class, var2, this.logger);
         return true;
      }
   }

   protected boolean isRelevantFileName(String var1) {
      boolean var2;
      if (var1 != null && !var1.startsWith("session") && !var1.startsWith("startup_crash")) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   // $FF: synthetic method
   public void lambda$processFile$0$io_sentry_OutboxSender/* $FF was: lambda$processFile$0$io-sentry-OutboxSender*/(File var1, Retryable var2) {
      if (!var2.isRetry()) {
         try {
            if (!var1.delete()) {
               this.logger.log(SentryLevel.ERROR, "Failed to delete: %s", var1.getAbsolutePath());
            }
         } catch (RuntimeException var3) {
            this.logger.log(SentryLevel.ERROR, var3, "Failed to delete: %s", var1.getAbsolutePath());
         }
      }

   }

   public void processEnvelopeFile(String var1, Hint var2) {
      Objects.requireNonNull(var1, "Path is required.");
      this.processFile(new File(var1), var2);
   }

   protected void processFile(File param1, Hint param2) {
      // $FF: Couldn't be decompiled
   }
}
