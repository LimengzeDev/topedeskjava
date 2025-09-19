package org.mockito.internal.stubbing;

import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.stubbing.answers.CallsRealMethods;
import org.mockito.internal.stubbing.answers.Returns;
import org.mockito.internal.stubbing.answers.ThrowsException;
import org.mockito.internal.stubbing.answers.ThrowsExceptionForClassType;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.OngoingStubbing;

public abstract class BaseStubbing<T> implements OngoingStubbing<T> {
   private final Object strongMockRef;

   BaseStubbing(Object var1) {
      this.strongMockRef = var1;
   }

   private OngoingStubbing<T> thenThrow(Throwable var1) {
      return this.thenAnswer(new ThrowsException(var1));
   }

   public <M> M getMock() {
      return this.strongMockRef;
   }

   public OngoingStubbing<T> then(Answer<?> var1) {
      return this.thenAnswer(var1);
   }

   public OngoingStubbing<T> thenCallRealMethod() {
      return this.thenAnswer(new CallsRealMethods());
   }

   public OngoingStubbing<T> thenReturn(T var1) {
      return this.thenAnswer(new Returns(var1));
   }

   public OngoingStubbing<T> thenReturn(T var1, T... var2) {
      OngoingStubbing var5 = this.thenReturn(var1);
      if (var2 == null) {
         return var5.thenReturn((Object)null);
      } else {
         int var4 = var2.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            var5 = var5.thenReturn(var2[var3]);
         }

         return var5;
      }
   }

   public OngoingStubbing<T> thenThrow(Class<? extends Throwable> var1) {
      if (var1 != null) {
         return this.thenAnswer(new ThrowsExceptionForClassType(var1));
      } else {
         ThreadSafeMockingProgress.mockingProgress().reset();
         throw Reporter.notAnException();
      }
   }

   public OngoingStubbing<T> thenThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2) {
      if (var2 == null) {
         var1 = (Class)null;
         return this.thenThrow((Class)null);
      } else {
         OngoingStubbing var5 = this.thenThrow(var1);
         int var4 = var2.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            var5 = var5.thenThrow(var2[var3]);
         }

         return var5;
      }
   }

   public OngoingStubbing<T> thenThrow(Throwable... var1) {
      OngoingStubbing var4 = null;
      if (var1 == null) {
         Throwable var6 = (Throwable)null;
         return this.thenThrow((Throwable)null);
      } else {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Throwable var5 = var1[var2];
            if (var4 == null) {
               var4 = this.thenThrow(var5);
            } else {
               var4 = var4.thenThrow(var5);
            }
         }

         return var4;
      }
   }
}
