package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class ConstantPool<T extends Constant<T>> {
   private final ConcurrentMap<String, T> constants = PlatformDependent.newConcurrentHashMap();
   private final AtomicInteger nextId = new AtomicInteger(1);

   private static String checkNotNullAndNotEmpty(String var0) {
      ObjectUtil.checkNotNull(var0, "name");
      if (!var0.isEmpty()) {
         return var0;
      } else {
         throw new IllegalArgumentException("empty name");
      }
   }

   private T createOrThrow(String var1) {
      if ((Constant)this.constants.get(var1) == null) {
         Constant var2 = this.newConstant(this.nextId(), var1);
         if ((Constant)this.constants.putIfAbsent(var1, var2) == null) {
            return var2;
         }
      }

      throw new IllegalArgumentException(String.format("'%s' is already in use", var1));
   }

   private T getOrCreate(String var1) {
      Constant var3 = (Constant)this.constants.get(var1);
      Constant var2 = var3;
      if (var3 == null) {
         var3 = this.newConstant(this.nextId(), var1);
         var2 = (Constant)this.constants.putIfAbsent(var1, var3);
         if (var2 == null) {
            return var3;
         }
      }

      return var2;
   }

   public boolean exists(String var1) {
      checkNotNullAndNotEmpty(var1);
      return this.constants.containsKey(var1);
   }

   protected abstract T newConstant(int var1, String var2);

   public T newInstance(String var1) {
      checkNotNullAndNotEmpty(var1);
      return this.createOrThrow(var1);
   }

   @Deprecated
   public final int nextId() {
      return this.nextId.getAndIncrement();
   }

   public T valueOf(Class<?> var1, String var2) {
      Objects.requireNonNull(var1, "firstNameComponent");
      Objects.requireNonNull(var2, "secondNameComponent");
      StringBuilder var3 = new StringBuilder();
      var3.append(var1.getName());
      var3.append('#');
      var3.append(var2);
      return this.valueOf(var3.toString());
   }

   public T valueOf(String var1) {
      checkNotNullAndNotEmpty(var1);
      return this.getOrCreate(var1);
   }
}
