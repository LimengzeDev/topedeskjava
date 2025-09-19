package com.google.common.util.concurrent;

import com.google.common.primitives.ImmutableLongArray;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;

public class AtomicDoubleArray implements Serializable {
   private static final long serialVersionUID = 0L;
   private transient AtomicLongArray longs;

   public AtomicDoubleArray(int var1) {
      this.longs = new AtomicLongArray(var1);
   }

   public AtomicDoubleArray(double[] var1) {
      int var3 = var1.length;
      long[] var4 = new long[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2] = Double.doubleToRawLongBits(var1[var2]);
      }

      this.longs = new AtomicLongArray(var4);
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var3 = var1.readInt();
      ImmutableLongArray.Builder var4 = ImmutableLongArray.builder();

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(Double.doubleToRawLongBits(var1.readDouble()));
      }

      this.longs = new AtomicLongArray(var4.build().toArray());
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      int var3 = this.length();
      var1.writeInt(var3);

      for(int var2 = 0; var2 < var3; ++var2) {
         var1.writeDouble(this.get(var2));
      }

   }

   public double addAndGet(int var1, double var2) {
      double var4;
      long var6;
      long var8;
      do {
         var6 = this.longs.get(var1);
         var4 = Double.longBitsToDouble(var6) + var2;
         var8 = Double.doubleToRawLongBits(var4);
      } while(!this.longs.compareAndSet(var1, var6, var8));

      return var4;
   }

   public final boolean compareAndSet(int var1, double var2, double var4) {
      return this.longs.compareAndSet(var1, Double.doubleToRawLongBits(var2), Double.doubleToRawLongBits(var4));
   }

   public final double get(int var1) {
      return Double.longBitsToDouble(this.longs.get(var1));
   }

   public final double getAndAdd(int var1, double var2) {
      double var4;
      long var6;
      long var8;
      do {
         var6 = this.longs.get(var1);
         var4 = Double.longBitsToDouble(var6);
         var8 = Double.doubleToRawLongBits(var4 + var2);
      } while(!this.longs.compareAndSet(var1, var6, var8));

      return var4;
   }

   public final double getAndSet(int var1, double var2) {
      long var4 = Double.doubleToRawLongBits(var2);
      return Double.longBitsToDouble(this.longs.getAndSet(var1, var4));
   }

   public final void lazySet(int var1, double var2) {
      long var4 = Double.doubleToRawLongBits(var2);
      this.longs.lazySet(var1, var4);
   }

   public final int length() {
      return this.longs.length();
   }

   public final void set(int var1, double var2) {
      long var4 = Double.doubleToRawLongBits(var2);
      this.longs.set(var1, var4);
   }

   public String toString() {
      int var2 = this.length() - 1;
      if (var2 == -1) {
         return "[]";
      } else {
         StringBuilder var3 = new StringBuilder((var2 + 1) * 19);
         var3.append('[');
         int var1 = 0;

         while(true) {
            var3.append(Double.longBitsToDouble(this.longs.get(var1)));
            if (var1 == var2) {
               var3.append(']');
               return var3.toString();
            }

            var3.append(',');
            var3.append(' ');
            ++var1;
         }
      }
   }

   public final boolean weakCompareAndSet(int var1, double var2, double var4) {
      return this.longs.weakCompareAndSet(var1, Double.doubleToRawLongBits(var2), Double.doubleToRawLongBits(var4));
   }
}
