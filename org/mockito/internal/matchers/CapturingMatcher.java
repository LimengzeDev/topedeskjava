package org.mockito.internal.matchers;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.Primitives;

public class CapturingMatcher<T> implements ArgumentMatcher<T>, CapturesArguments, Serializable {
   private final List<T> arguments = new ArrayList();
   private final Class<? extends T> clazz;
   private final ReadWriteLock lock;
   private final Lock readLock;
   private final Lock writeLock;

   public CapturingMatcher(Class<? extends T> var1) {
      ReentrantReadWriteLock var2 = new ReentrantReadWriteLock();
      this.lock = var2;
      this.readLock = var2.readLock();
      this.writeLock = var2.writeLock();
      Objects.requireNonNull(var1);
      Class var3 = (Class)var1;
      this.clazz = var1;
   }

   public void captureFrom(Object var1) {
      this.writeLock.lock();

      try {
         this.arguments.add(var1);
      } finally {
         this.writeLock.unlock();
      }

   }

   public List<T> getAllValues() {
      this.readLock.lock();

      ArrayList var1;
      try {
         var1 = new ArrayList(this.arguments);
      } finally {
         this.readLock.unlock();
      }

      return var1;
   }

   public T getLastValue() {
      this.readLock.lock();

      Object var4;
      try {
         if (this.arguments.isEmpty()) {
            throw Reporter.noArgumentValueWasCaptured();
         }

         List var1 = this.arguments;
         var4 = var1.get(var1.size() - 1);
      } finally {
         this.readLock.unlock();
      }

      return var4;
   }

   public boolean matches(Object var1) {
      if (var1 == null) {
         return true;
      } else {
         return Primitives.isPrimitiveOrWrapper(this.clazz) ? Primitives.isAssignableFromWrapper(this.clazz, var1.getClass()) : this.clazz.isAssignableFrom(var1.getClass());
      }
   }

   public String toString() {
      String var2 = this.clazz.getSimpleName();
      StringBuilder var1 = new StringBuilder();
      var1.append("<Capturing argument: ");
      var1.append(var2);
      var1.append(">");
      return var1.toString();
   }

   public Class<?> type() {
      return this.clazz;
   }
}
