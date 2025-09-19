package io.netty.handler.ssl.util;

import io.netty.util.internal.PlatformDependent;
import java.security.SecureRandom;
import java.util.Random;

final class ThreadLocalInsecureRandom extends SecureRandom {
   private static final SecureRandom INSTANCE = new ThreadLocalInsecureRandom();
   private static final long serialVersionUID = -8209473337192526191L;

   private ThreadLocalInsecureRandom() {
   }

   static SecureRandom current() {
      return INSTANCE;
   }

   private static Random random() {
      return PlatformDependent.threadLocalRandom();
   }

   public byte[] generateSeed(int var1) {
      byte[] var2 = new byte[var1];
      random().nextBytes(var2);
      return var2;
   }

   public String getAlgorithm() {
      return "insecure";
   }

   public boolean nextBoolean() {
      return random().nextBoolean();
   }

   public void nextBytes(byte[] var1) {
      random().nextBytes(var1);
   }

   public double nextDouble() {
      return random().nextDouble();
   }

   public float nextFloat() {
      return random().nextFloat();
   }

   public double nextGaussian() {
      return random().nextGaussian();
   }

   public int nextInt() {
      return random().nextInt();
   }

   public int nextInt(int var1) {
      return random().nextInt(var1);
   }

   public long nextLong() {
      return random().nextLong();
   }

   public void setSeed(long var1) {
   }

   public void setSeed(byte[] var1) {
   }
}
