package io.sentry;

import java.util.Date;

public final class TransactionOptions {
   private boolean bindToScope = false;
   private CustomSamplingContext customSamplingContext = null;
   private Long idleTimeout = null;
   private Date startTimestamp = null;
   private TransactionFinishedCallback transactionFinishedCallback = null;
   private boolean trimEnd = false;
   private boolean waitForChildren = false;

   public CustomSamplingContext getCustomSamplingContext() {
      return this.customSamplingContext;
   }

   public Long getIdleTimeout() {
      return this.idleTimeout;
   }

   public Date getStartTimestamp() {
      return this.startTimestamp;
   }

   public TransactionFinishedCallback getTransactionFinishedCallback() {
      return this.transactionFinishedCallback;
   }

   public boolean isBindToScope() {
      return this.bindToScope;
   }

   public boolean isTrimEnd() {
      return this.trimEnd;
   }

   public boolean isWaitForChildren() {
      return this.waitForChildren;
   }

   public void setBindToScope(boolean var1) {
      this.bindToScope = var1;
   }

   public void setCustomSamplingContext(CustomSamplingContext var1) {
      this.customSamplingContext = var1;
   }

   public void setIdleTimeout(Long var1) {
      this.idleTimeout = var1;
   }

   public void setStartTimestamp(Date var1) {
      this.startTimestamp = var1;
   }

   public void setTransactionFinishedCallback(TransactionFinishedCallback var1) {
      this.transactionFinishedCallback = var1;
   }

   public void setTrimEnd(boolean var1) {
      this.trimEnd = var1;
   }

   public void setWaitForChildren(boolean var1) {
      this.waitForChildren = var1;
   }
}
