package org.mockito.internal.stubbing;

import java.util.LinkedList;
import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.stubbing.answers.CallsRealMethods;
import org.mockito.internal.stubbing.answers.DoesNothing;
import org.mockito.internal.stubbing.answers.Returns;
import org.mockito.internal.stubbing.answers.ThrowsException;
import org.mockito.internal.stubbing.answers.ThrowsExceptionForClassType;
import org.mockito.internal.util.MockUtil;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.Stubber;

public class StubberImpl implements Stubber {
   private final List<Answer<?>> answers = new LinkedList();
   private final Strictness strictness;

   public StubberImpl(Strictness var1) {
      this.strictness = var1;
   }

   private StubberImpl doReturnValues(Object... var1) {
      if (var1 == null) {
         this.answers.add(new Returns((Object)null));
         return this;
      } else {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Object var4 = var1[var2];
            this.answers.add(new Returns(var4));
         }

         return this;
      }
   }

   public Stubber doAnswer(Answer var1) {
      this.answers.add(var1);
      return this;
   }

   public Stubber doCallRealMethod() {
      this.answers.add(new CallsRealMethods());
      return this;
   }

   public Stubber doNothing() {
      this.answers.add(DoesNothing.doesNothing());
      return this;
   }

   public Stubber doReturn(Object var1) {
      return this.doReturnValues(var1);
   }

   public Stubber doReturn(Object var1, Object... var2) {
      return this.doReturnValues(var1).doReturnValues(var2);
   }

   public Stubber doThrow(Class<? extends Throwable> var1) {
      if (var1 != null) {
         return this.doAnswer(new ThrowsExceptionForClassType(var1));
      } else {
         ThreadSafeMockingProgress.mockingProgress().reset();
         throw Reporter.notAnException();
      }
   }

   public Stubber doThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2) {
      Stubber var5 = this.doThrow(var1);
      if (var2 == null) {
         ThreadSafeMockingProgress.mockingProgress().reset();
         throw Reporter.notAnException();
      } else {
         int var4 = var2.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            var5 = var5.doThrow(var2[var3]);
         }

         return var5;
      }
   }

   public Stubber doThrow(Throwable... var1) {
      if (var1 == null) {
         this.answers.add(new ThrowsException((Throwable)null));
         return this;
      } else {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Throwable var4 = var1[var2];
            this.answers.add(new ThrowsException(var4));
         }

         return this;
      }
   }

   public <T> T when(T var1) {
      if (var1 != null) {
         if (MockUtil.isMock(var1)) {
            MockUtil.getInvocationContainer(var1).setAnswersForStubbing(this.answers, this.strictness);
            return var1;
         } else {
            ThreadSafeMockingProgress.mockingProgress().reset();
            throw Reporter.notAMockPassedToWhenMethod();
         }
      } else {
         ThreadSafeMockingProgress.mockingProgress().reset();
         throw Reporter.nullPassedToWhenMethod();
      }
   }
}
