package io.netty.util;

import java.util.concurrent.atomic.AtomicLong;

public abstract class AbstractConstant<T extends AbstractConstant<T>> implements Constant<T> {
   private static final AtomicLong uniqueIdGenerator = new AtomicLong();
   private final int id;
   private final String name;
   private final long uniquifier;

   protected AbstractConstant(int var1, String var2) {
      this.id = var1;
      this.name = var2;
      this.uniquifier = uniqueIdGenerator.getAndIncrement();
   }

   public final int compareTo(T var1) {
      if (this == var1) {
         return 0;
      } else {
         int var2 = this.hashCode() - var1.hashCode();
         if (var2 != 0) {
            return var2;
         } else {
            long var5 = this.uniquifier;
            long var3 = var1.uniquifier;
            if (var5 < var3) {
               return -1;
            } else if (var5 > var3) {
               return 1;
            } else {
               throw new Error("failed to compare two different constants");
            }
         }
      }
   }

   public final boolean equals(Object var1) {
      return super.equals(var1);
   }

   public final int hashCode() {
      return super.hashCode();
   }

   public final int id() {
      return this.id;
   }

   public final String name() {
      return this.name;
   }

   public final String toString() {
      return this.name();
   }
}
