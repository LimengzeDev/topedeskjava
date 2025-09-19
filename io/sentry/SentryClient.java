package io.sentry;

import io.sentry.clientreport.DiscardReason;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.hints.DiskFlushNotification;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.ITransport;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class SentryClient implements ISentryClient {
   static final String SENTRY_PROTOCOL_VERSION = "7";
   private boolean enabled;
   private final SentryOptions options;
   private final SecureRandom random;
   private final SortBreadcrumbsByDate sortBreadcrumbsByDate;
   private final ITransport transport;

   SentryClient(SentryOptions var1) {
      Object var3 = null;
      this.sortBreadcrumbsByDate = new SortBreadcrumbsByDate();
      this.options = (SentryOptions)Objects.requireNonNull(var1, "SentryOptions is required.");
      this.enabled = true;
      ITransportFactory var4 = var1.getTransportFactory();
      Object var2 = var4;
      if (var4 instanceof NoOpTransportFactory) {
         var2 = new AsyncHttpTransportFactory();
         var1.setTransportFactory((ITransportFactory)var2);
      }

      this.transport = ((ITransportFactory)var2).create(var1, (new RequestDetailsResolver(var1)).resolve());
      SecureRandom var5;
      if (var1.getSampleRate() == null) {
         var5 = (SecureRandom)var3;
      } else {
         var5 = new SecureRandom();
      }

      this.random = var5;
   }

   private void addScopeAttachmentsToHint(Scope var1, Hint var2) {
      if (var1 != null) {
         var2.addAttachments(var1.getAttachments());
      }

   }

   private <T extends SentryBaseEvent> T applyScope(T var1, Scope var2) {
      if (var2 != null) {
         if (var1.getRequest() == null) {
            var1.setRequest(var2.getRequest());
         }

         if (var1.getUser() == null) {
            var1.setUser(var2.getUser());
         }

         if (var1.getTags() == null) {
            var1.setTags(new HashMap(var2.getTags()));
         } else {
            Iterator var4 = var2.getTags().entrySet().iterator();

            while(var4.hasNext()) {
               Map.Entry var3 = (Map.Entry)var4.next();
               if (!var1.getTags().containsKey(var3.getKey())) {
                  var1.getTags().put((String)var3.getKey(), (String)var3.getValue());
               }
            }
         }

         if (var1.getBreadcrumbs() == null) {
            var1.setBreadcrumbs(new ArrayList(var2.getBreadcrumbs()));
         } else {
            this.sortBreadcrumbsByDate(var1, var2.getBreadcrumbs());
         }

         Map.Entry var8;
         if (var1.getExtras() == null) {
            var1.setExtras(new HashMap(var2.getExtras()));
         } else {
            Iterator var6 = var2.getExtras().entrySet().iterator();

            while(var6.hasNext()) {
               var8 = (Map.Entry)var6.next();
               if (!var1.getExtras().containsKey(var8.getKey())) {
                  var1.getExtras().put((String)var8.getKey(), var8.getValue());
               }
            }
         }

         Contexts var7 = var1.getContexts();
         Iterator var5 = (new Contexts(var2.getContexts())).entrySet().iterator();

         while(var5.hasNext()) {
            var8 = (Map.Entry)var5.next();
            if (!var7.containsKey(var8.getKey())) {
               var7.put((String)var8.getKey(), var8.getValue());
            }
         }
      }

      return var1;
   }

   private SentryEvent applyScope(SentryEvent var1, Scope var2, Hint var3) {
      SentryEvent var4 = var1;
      if (var2 != null) {
         this.applyScope(var1, var2);
         if (var1.getTransaction() == null) {
            var1.setTransaction(var2.getTransactionName());
         }

         if (var1.getFingerprints() == null) {
            var1.setFingerprints(var2.getFingerprint());
         }

         if (var2.getLevel() != null) {
            var1.setLevel(var2.getLevel());
         }

         ISpan var5 = var2.getSpan();
         if (var1.getContexts().getTrace() == null && var5 != null) {
            var1.getContexts().setTrace(var5.getSpanContext());
         }

         var4 = this.processEvent(var1, var3, var2.getEventProcessors());
      }

      return var4;
   }

   private SentryEnvelope buildEnvelope(SentryBaseEvent var1, List<Attachment> var2, Session var3, TraceContext var4, ProfilingTraceData var5) throws IOException, SentryEnvelopeException {
      ArrayList var6 = new ArrayList();
      SentryId var7;
      if (var1 != null) {
         var6.add(SentryEnvelopeItem.fromEvent(this.options.getSerializer(), var1));
         var7 = var1.getEventId();
      } else {
         var7 = null;
      }

      if (var3 != null) {
         var6.add(SentryEnvelopeItem.fromSession(this.options.getSerializer(), var3));
      }

      SentryId var9 = var7;
      if (var5 != null) {
         var6.add(SentryEnvelopeItem.fromProfilingTrace(var5, this.options.getMaxTraceFileSize(), this.options.getSerializer()));
         var9 = var7;
         if (var7 == null) {
            var9 = new SentryId(var5.getProfileId());
         }
      }

      if (var2 != null) {
         Iterator var8 = var2.iterator();

         while(var8.hasNext()) {
            var6.add(SentryEnvelopeItem.fromAttachment((Attachment)var8.next(), this.options.getMaxAttachmentSize()));
         }
      }

      return !var6.isEmpty() ? new SentryEnvelope(new SentryEnvelopeHeader(var9, this.options.getSdkVersion(), var4), var6) : null;
   }

   private SentryEnvelope buildEnvelope(UserFeedback var1) {
      ArrayList var2 = new ArrayList();
      var2.add(SentryEnvelopeItem.fromUserFeedback(this.options.getSerializer(), var1));
      return new SentryEnvelope(new SentryEnvelopeHeader(var1.getEventId(), this.options.getSdkVersion()), var2);
   }

   private SentryEvent executeBeforeSend(SentryEvent var1, Hint var2) {
      SentryOptions.BeforeSendCallback var4 = this.options.getBeforeSend();
      SentryEvent var3 = var1;
      if (var4 != null) {
         try {
            var3 = var4.execute(var1, var2);
         } catch (Throwable var6) {
            this.options.getLogger().log(SentryLevel.ERROR, "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue.", var6);
            Breadcrumb var7 = new Breadcrumb();
            var7.setMessage("BeforeSend callback failed.");
            var7.setCategory("SentryClient");
            var7.setLevel(SentryLevel.ERROR);
            if (var6.getMessage() != null) {
               var7.setData("sentry:message", var6.getMessage());
            }

            var1.addBreadcrumb(var7);
            var3 = var1;
            return var3;
         }
      }

      return var3;
   }

   private List<Attachment> filterForTransaction(List<Attachment> var1) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            Attachment var4 = (Attachment)var3.next();
            if (var4.isAddToTransactions()) {
               var2.add(var4);
            }
         }

         return var2;
      }
   }

   private List<Attachment> getAttachments(Hint var1) {
      List var2 = var1.getAttachments();
      Attachment var3 = var1.getScreenshot();
      if (var3 != null) {
         var2.add(var3);
      }

      return var2;
   }

   // $FF: synthetic method
   static void lambda$captureEvent$0(Session var0) {
   }

   private SentryEvent processEvent(SentryEvent var1, Hint var2, List<EventProcessor> var3) {
      Iterator var4 = var3.iterator();

      SentryEvent var8;
      while(true) {
         var8 = var1;
         if (!var4.hasNext()) {
            break;
         }

         EventProcessor var5 = (EventProcessor)var4.next();

         label46:
         try {
            var8 = var5.process(var1, var2);
         } catch (Throwable var7) {
            this.options.getLogger().log(SentryLevel.ERROR, var7, "An exception occurred while processing event by processor: %s", var5.getClass().getName());
            var8 = var1;
            break label46;
         }

         var1 = var8;
         if (var8 == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Event was dropped by a processor: %s", var5.getClass().getName());
            this.options.getClientReportRecorder().recordLostEvent(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
            break;
         }
      }

      return var8;
   }

   private SentryTransaction processTransaction(SentryTransaction var1, Hint var2, List<EventProcessor> var3) {
      Iterator var4 = var3.iterator();

      SentryTransaction var8;
      while(true) {
         var8 = var1;
         if (!var4.hasNext()) {
            break;
         }

         EventProcessor var5 = (EventProcessor)var4.next();

         label46:
         try {
            var8 = var5.process(var1, var2);
         } catch (Throwable var7) {
            this.options.getLogger().log(SentryLevel.ERROR, var7, "An exception occurred while processing transaction by processor: %s", var5.getClass().getName());
            var8 = var1;
            break label46;
         }

         var1 = var8;
         if (var8 == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Transaction was dropped by a processor: %s", var5.getClass().getName());
            this.options.getClientReportRecorder().recordLostEvent(DiscardReason.EVENT_PROCESSOR, DataCategory.Transaction);
            break;
         }
      }

      return var8;
   }

   private boolean sample() {
      Double var3 = this.options.getSampleRate();
      boolean var2 = true;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (this.random != null) {
            if (!(this.options.getSampleRate() < this.random.nextDouble())) {
               var1 = var2;
            } else {
               var1 = false;
            }
         }
      }

      return var1;
   }

   private boolean shouldApplyScopeData(SentryBaseEvent var1, Hint var2) {
      if (HintUtils.shouldApplyScopeData(var2)) {
         return true;
      } else {
         this.options.getLogger().log(SentryLevel.DEBUG, "Event was cached so not applying scope: %s", var1.getEventId());
         return false;
      }
   }

   private boolean shouldSendSessionUpdateForDroppedEvent(Session var1, Session var2) {
      if (var2 == null) {
         return false;
      } else if (var1 == null) {
         return true;
      } else {
         boolean var3;
         if (var2.getStatus() == Session.State.Crashed && var1.getStatus() != Session.State.Crashed) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            return true;
         } else {
            if (var2.errorCount() > 0 && var1.errorCount() <= 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }
      }
   }

   private void sortBreadcrumbsByDate(SentryBaseEvent var1, Collection<Breadcrumb> var2) {
      List var3 = var1.getBreadcrumbs();
      if (var3 != null && !var2.isEmpty()) {
         var3.addAll(var2);
         Collections.sort(var3, this.sortBreadcrumbsByDate);
      }

   }

   // $FF: synthetic method
   public SentryId captureEnvelope(SentryEnvelope var1) {
      return ISentryClient$-CC.$default$captureEnvelope(this, var1);
   }

   public SentryId captureEnvelope(SentryEnvelope var1, Hint var2) {
      Objects.requireNonNull(var1, "SentryEnvelope is required.");
      Hint var3 = var2;
      if (var2 == null) {
         var3 = new Hint();
      }

      try {
         this.transport.send(var1, var3);
      } catch (IOException var4) {
         this.options.getLogger().log(SentryLevel.ERROR, "Failed to capture envelope.", (Throwable)var4);
         return SentryId.EMPTY_ID;
      }

      SentryId var5 = var1.getHeader().getEventId();
      return var5 != null ? var5 : SentryId.EMPTY_ID;
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1) {
      return ISentryClient$-CC.$default$captureEvent(this, var1);
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1, Hint var2) {
      return ISentryClient$-CC.$default$captureEvent(this, var1, (Hint)var2);
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1, Scope var2) {
      return ISentryClient$-CC.$default$captureEvent(this, var1, (Scope)var2);
   }

   public SentryId captureEvent(SentryEvent var1, Scope var2, Hint var3) {
      Objects.requireNonNull(var1, "SentryEvent is required.");
      if (var3 == null) {
         var3 = new Hint();
      }

      if (this.shouldApplyScopeData(var1, var3)) {
         this.addScopeAttachmentsToHint(var2, var3);
      }

      this.options.getLogger().log(SentryLevel.DEBUG, "Capturing event: %s", var1.getEventId());
      if (var1 != null) {
         Throwable var6 = var1.getThrowable();
         if (var6 != null && this.options.containsIgnoredExceptionForType(var6)) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Event was dropped as the exception %s is ignored", var6.getClass());
            this.options.getClientReportRecorder().recordLostEvent(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
            return SentryId.EMPTY_ID;
         }
      }

      SentryEvent var22;
      if (this.shouldApplyScopeData(var1, var3)) {
         var22 = this.applyScope(var1, var2, var3);
         var1 = var22;
         if (var22 == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Event was dropped by applyScope");
            return SentryId.EMPTY_ID;
         }
      }

      var22 = this.processEvent(var1, var3, this.options.getEventProcessors());
      var1 = var22;
      if (var22 != null) {
         var22 = this.executeBeforeSend(var22, var3);
         var1 = var22;
         if (var22 == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Event was dropped by beforeSend");
            this.options.getClientReportRecorder().recordLostEvent(DiscardReason.BEFORE_SEND, DataCategory.Error);
            var1 = var22;
         }
      }

      if (var1 == null) {
         return SentryId.EMPTY_ID;
      } else {
         Session var8;
         if (var2 != null) {
            var8 = var2.withSession(SentryClient$$ExternalSyntheticLambda1.INSTANCE);
         } else {
            var8 = null;
         }

         Session var7;
         if (var1 != null) {
            Session var9 = this.updateSessionData(var1, var3, var2);
            var22 = var1;
            var7 = var9;
            if (!this.sample()) {
               this.options.getLogger().log(SentryLevel.DEBUG, "Event %s was dropped due to sampling decision.", var1.getEventId());
               this.options.getClientReportRecorder().recordLostEvent(DiscardReason.SAMPLE_RATE, DataCategory.Error);
               var22 = null;
               var7 = var9;
            }
         } else {
            var7 = null;
            var22 = var1;
         }

         boolean var5 = this.shouldSendSessionUpdateForDroppedEvent(var8, var7);
         if (var22 == null && !var5) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Not sending session update for dropped event as it did not cause the session health to change.");
            return SentryId.EMPTY_ID;
         } else {
            SentryId var24 = SentryId.EMPTY_ID;
            SentryId var19 = var24;
            if (var22 != null) {
               var19 = var24;
               if (var22.getEventId() != null) {
                  var19 = var22.getEventId();
               }
            }

            SentryId var20;
            label137: {
               Object var21;
               label110: {
                  IOException var26;
                  label109: {
                     SentryEnvelopeException var10000;
                     label128: {
                        boolean var10001;
                        TraceContext var18;
                        label107: {
                           if (var2 != null) {
                              try {
                                 if (var2.getTransaction() != null) {
                                    var18 = var2.getTransaction().traceContext();
                                    break label107;
                                 }
                              } catch (IOException var16) {
                                 var26 = var16;
                                 var10001 = false;
                                 break label109;
                              } catch (SentryEnvelopeException var17) {
                                 var10000 = var17;
                                 var10001 = false;
                                 break label128;
                              }
                           }

                           var18 = null;
                        }

                        boolean var4;
                        if (var22 != null) {
                           var4 = true;
                        } else {
                           var4 = false;
                        }

                        List var25;
                        if (var4) {
                           try {
                              var25 = this.getAttachments(var3);
                           } catch (IOException var14) {
                              var26 = var14;
                              var10001 = false;
                              break label109;
                           } catch (SentryEnvelopeException var15) {
                              var10000 = var15;
                              var10001 = false;
                              break label128;
                           }
                        } else {
                           var25 = null;
                        }

                        SentryEnvelope var23;
                        try {
                           var23 = this.buildEnvelope(var22, var25, var7, var18, (ProfilingTraceData)null);
                        } catch (IOException var12) {
                           var26 = var12;
                           var10001 = false;
                           break label109;
                        } catch (SentryEnvelopeException var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label128;
                        }

                        var20 = var19;
                        if (var23 == null) {
                           return var20;
                        }

                        try {
                           this.transport.send(var23, var3);
                           break label137;
                        } catch (IOException var10) {
                           var26 = var10;
                           var10001 = false;
                           break label109;
                        } catch (SentryEnvelopeException var11) {
                           var10000 = var11;
                           var10001 = false;
                        }
                     }

                     var21 = var10000;
                     break label110;
                  }

                  var21 = var26;
               }

               this.options.getLogger().log(SentryLevel.WARNING, (Throwable)var21, "Capturing event %s failed.", var19);
               var20 = SentryId.EMPTY_ID;
               return var20;
            }

            var20 = var19;
            return var20;
         }
      }
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1) {
      return ISentryClient$-CC.$default$captureException(this, var1);
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1, Hint var2) {
      return ISentryClient$-CC.$default$captureException(this, var1, (Hint)var2);
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1, Scope var2) {
      return ISentryClient$-CC.$default$captureException(this, var1, (Scope)var2);
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1, Scope var2, Hint var3) {
      return ISentryClient$-CC.$default$captureException(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public SentryId captureMessage(String var1, SentryLevel var2) {
      return ISentryClient$-CC.$default$captureMessage(this, var1, var2);
   }

   // $FF: synthetic method
   public SentryId captureMessage(String var1, SentryLevel var2, Scope var3) {
      return ISentryClient$-CC.$default$captureMessage(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public void captureSession(Session var1) {
      ISentryClient$-CC.$default$captureSession(this, var1);
   }

   public void captureSession(Session var1, Hint var2) {
      Objects.requireNonNull(var1, "Session is required.");
      if (var1.getRelease() != null && !var1.getRelease().isEmpty()) {
         SentryEnvelope var4;
         try {
            var4 = SentryEnvelope.from(this.options.getSerializer(), var1, this.options.getSdkVersion());
         } catch (IOException var3) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to capture session.", (Throwable)var3);
            return;
         }

         this.captureEnvelope(var4, var2);
      } else {
         this.options.getLogger().log(SentryLevel.WARNING, "Sessions can't be captured without setting a release.");
      }
   }

   // $FF: synthetic method
   public SentryId captureTransaction(SentryTransaction var1) {
      return ISentryClient$-CC.$default$captureTransaction(this, var1);
   }

   // $FF: synthetic method
   public SentryId captureTransaction(SentryTransaction var1, Scope var2, Hint var3) {
      return ISentryClient$-CC.$default$captureTransaction(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2) {
      return ISentryClient$-CC.$default$captureTransaction(this, var1, var2);
   }

   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2, Scope var3, Hint var4) {
      Objects.requireNonNull(var1, "Transaction is required.");
      Hint var6;
      if (var4 == null) {
         var6 = new Hint();
      } else {
         var6 = var4;
      }

      if (this.shouldApplyScopeData(var1, var6)) {
         this.addScopeAttachmentsToHint(var3, var6);
      }

      this.options.getLogger().log(SentryLevel.DEBUG, "Capturing transaction: %s", var1.getEventId());
      SentryId var16 = SentryId.EMPTY_ID;
      if (var1.getEventId() != null) {
         var16 = var1.getEventId();
      }

      SentryId var5 = var16;
      SentryTransaction var18 = var1;
      if (this.shouldApplyScopeData(var1, var6)) {
         var18 = (SentryTransaction)this.applyScope(var1, var3);
         var1 = var18;
         if (var18 != null) {
            var1 = var18;
            if (var3 != null) {
               var1 = this.processTransaction(var18, var6, var3.getEventProcessors());
            }
         }

         var18 = var1;
         if (var1 == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Transaction was dropped by applyScope");
            var18 = var1;
         }
      }

      var1 = var18;
      if (var18 != null) {
         var1 = this.processTransaction(var18, var6, this.options.getEventProcessors());
      }

      if (var1 == null) {
         this.options.getLogger().log(SentryLevel.DEBUG, "Transaction was dropped by Event processors.");
         return SentryId.EMPTY_ID;
      } else {
         SentryId var15;
         label86: {
            Object var17;
            label64: {
               IOException var19;
               label63: {
                  SentryEnvelopeException var10000;
                  label62: {
                     SentryEnvelope var14;
                     boolean var10001;
                     try {
                        var14 = this.buildEnvelope(var1, this.filterForTransaction(this.getAttachments(var6)), (Session)null, var2, (ProfilingTraceData)null);
                     } catch (IOException var12) {
                        var19 = var12;
                        var10001 = false;
                        break label63;
                     } catch (SentryEnvelopeException var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label62;
                     }

                     if (var14 != null) {
                        try {
                           this.transport.send(var14, var6);
                           break label86;
                        } catch (IOException var8) {
                           var19 = var8;
                           var10001 = false;
                           break label63;
                        } catch (SentryEnvelopeException var9) {
                           var10000 = var9;
                           var10001 = false;
                        }
                     } else {
                        try {
                           var15 = SentryId.EMPTY_ID;
                           return var15;
                        } catch (IOException var10) {
                           var19 = var10;
                           var10001 = false;
                           break label63;
                        } catch (SentryEnvelopeException var11) {
                           var10000 = var11;
                           var10001 = false;
                        }
                     }
                  }

                  var17 = var10000;
                  break label64;
               }

               var17 = var19;
            }

            this.options.getLogger().log(SentryLevel.WARNING, (Throwable)var17, "Capturing transaction %s failed.", var5);
            var15 = SentryId.EMPTY_ID;
            return var15;
         }

         var15 = var5;
         return var15;
      }
   }

   @Deprecated
   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2, Scope var3, Hint var4, ProfilingTraceData var5) {
      if (var5 != null) {
         try {
            this.captureEnvelope(SentryEnvelope.from(this.options.getSerializer(), var5, this.options.getMaxTraceFileSize(), this.options.getSdkVersion()));
         } catch (SentryEnvelopeException var6) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to capture profile.", (Throwable)var6);
         }
      }

      return this.captureTransaction(var1, var2, var3, var4);
   }

   public void captureUserFeedback(UserFeedback var1) {
      Objects.requireNonNull(var1, "SentryEvent is required.");
      if (SentryId.EMPTY_ID.equals(var1.getEventId())) {
         this.options.getLogger().log(SentryLevel.WARNING, "Capturing userFeedback without a Sentry Id.");
      } else {
         this.options.getLogger().log(SentryLevel.DEBUG, "Capturing userFeedback: %s", var1.getEventId());

         try {
            SentryEnvelope var2 = this.buildEnvelope(var1);
            this.transport.send(var2);
         } catch (IOException var3) {
            this.options.getLogger().log(SentryLevel.WARNING, var3, "Capturing user feedback %s failed.", var1.getEventId());
         }

      }
   }

   public void close() {
      this.options.getLogger().log(SentryLevel.INFO, "Closing SentryClient.");

      try {
         this.flush(this.options.getShutdownTimeoutMillis());
         this.transport.close();
      } catch (IOException var5) {
         this.options.getLogger().log(SentryLevel.WARNING, "Failed to close the connection to the Sentry Server.", (Throwable)var5);
      }

      Iterator var3 = this.options.getEventProcessors().iterator();

      while(var3.hasNext()) {
         EventProcessor var2 = (EventProcessor)var3.next();
         if (var2 instanceof Closeable) {
            try {
               ((Closeable)var2).close();
            } catch (IOException var4) {
               this.options.getLogger().log(SentryLevel.WARNING, "Failed to close the event processor {}.", var2, var4);
            }
         }
      }

      this.enabled = false;
   }

   public void flush(long var1) {
      this.transport.flush(var1);
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   // $FF: synthetic method
   public void lambda$updateSessionData$1$io_sentry_SentryClient/* $FF was: lambda$updateSessionData$1$io-sentry-SentryClient*/(SentryEvent var1, Hint var2, Session var3) {
      boolean var4 = false;
      if (var3 != null) {
         boolean var5 = var1.isCrashed();
         Object var8 = null;
         Session.State var6;
         if (var5) {
            var6 = Session.State.Crashed;
         } else {
            var6 = null;
         }

         if (Session.State.Crashed == var6 || var1.isErrored()) {
            var4 = true;
         }

         String var7 = (String)var8;
         if (var1.getRequest() != null) {
            var7 = (String)var8;
            if (var1.getRequest().getHeaders() != null) {
               var7 = (String)var8;
               if (var1.getRequest().getHeaders().containsKey("user-agent")) {
                  var7 = (String)var1.getRequest().getHeaders().get("user-agent");
               }
            }
         }

         if (var3.update(var6, var7, var4) && HintUtils.hasType(var2, DiskFlushNotification.class)) {
            var3.end();
         }
      } else {
         this.options.getLogger().log(SentryLevel.INFO, "Session is null on scope.withSession");
      }

   }

   Session updateSessionData(SentryEvent var1, Hint var2, Scope var3) {
      Session var4;
      if (HintUtils.shouldApplyScopeData(var2)) {
         if (var3 != null) {
            var4 = var3.withSession(new SentryClient$$ExternalSyntheticLambda0(this, var1, var2));
            return var4;
         }

         this.options.getLogger().log(SentryLevel.INFO, "Scope is null on client.captureEvent");
      }

      var4 = null;
      return var4;
   }

   private static final class SortBreadcrumbsByDate implements Comparator<Breadcrumb> {
      private SortBreadcrumbsByDate() {
      }

      // $FF: synthetic method
      SortBreadcrumbsByDate(Object var1) {
         this();
      }

      public int compare(Breadcrumb var1, Breadcrumb var2) {
         return var1.getTimestamp().compareTo(var2.getTimestamp());
      }
   }
}
