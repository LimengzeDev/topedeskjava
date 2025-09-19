package com.bumptech.glide.integration.sqljournaldiskcache;

final class DefaultClock implements Clock {
   public long currentTimeMillis() {
      return System.currentTimeMillis();
   }
}
