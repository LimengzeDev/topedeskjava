package com.android.volley;

public class DefaultRetryPolicy implements RetryPolicy {
   public static final float DEFAULT_BACKOFF_MULT = 1.0F;
   public static final int DEFAULT_MAX_RETRIES = 1;
   public static final int DEFAULT_TIMEOUT_MS = 2500;
   private final float mBackoffMultiplier;
   private int mCurrentRetryCount;
   private int mCurrentTimeoutMs;
   private final int mMaxNumRetries;

   public DefaultRetryPolicy() {
      this(2500, 1, 1.0F);
   }

   public DefaultRetryPolicy(int var1, int var2, float var3) {
      this.mCurrentTimeoutMs = var1;
      this.mMaxNumRetries = var2;
      this.mBackoffMultiplier = var3;
   }

   public float getBackoffMultiplier() {
      return this.mBackoffMultiplier;
   }

   public int getCurrentRetryCount() {
      return this.mCurrentRetryCount;
   }

   public int getCurrentTimeout() {
      return this.mCurrentTimeoutMs;
   }

   protected boolean hasAttemptRemaining() {
      boolean var1;
      if (this.mCurrentRetryCount <= this.mMaxNumRetries) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void retry(VolleyError var1) throws VolleyError {
      ++this.mCurrentRetryCount;
      int var2 = this.mCurrentTimeoutMs;
      this.mCurrentTimeoutMs = var2 + (int)((float)var2 * this.mBackoffMultiplier);
      if (!this.hasAttemptRemaining()) {
         throw var1;
      }
   }
}
