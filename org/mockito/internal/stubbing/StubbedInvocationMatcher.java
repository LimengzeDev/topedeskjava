package org.mockito.internal.stubbing;

import java.io.Serializable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.invocation.DescribedInvocation;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.invocation.MatchableInvocation;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.Stubbing;

public class StubbedInvocationMatcher extends InvocationMatcher implements Serializable, Stubbing {
   private static final long serialVersionUID = 4919105134123672727L;
   private final Queue<Answer> answers;
   private final Strictness strictness;
   private DescribedInvocation usedAt;
   private final Object usedAtLock;

   public StubbedInvocationMatcher(Answer var1, MatchableInvocation var2, Strictness var3) {
      super(var2.getInvocation(), var2.getMatchers());
      ConcurrentLinkedQueue var4 = new ConcurrentLinkedQueue();
      this.answers = var4;
      this.usedAtLock = new Object[0];
      this.strictness = var3;
      var4.add(var1);
   }

   public void addAnswer(Answer var1) {
      this.answers.add(var1);
   }

   public Object answer(InvocationOnMock var1) throws Throwable {
      Queue var3 = this.answers;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label299: {
         Object var2;
         label300: {
            try {
               if (this.answers.size() == 1) {
                  var2 = this.answers.peek();
                  break label300;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label299;
            }

            try {
               var2 = this.answers.poll();
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label299;
            }
         }

         Answer var35;
         try {
            var35 = (Answer)var2;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label299;
         }

         label279:
         try {
            return var35.answer(var1);
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            break label279;
         }
      }

      while(true) {
         Throwable var34 = var10000;

         try {
            throw var34;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            continue;
         }
      }
   }

   public Strictness getStrictness() {
      return this.strictness;
   }

   public void markStubUsed(DescribedInvocation param1) {
      // $FF: Couldn't be decompiled
   }

   public String toString() {
      String var3 = super.toString();
      Queue var1 = this.answers;
      StringBuilder var2 = new StringBuilder();
      var2.append(var3);
      var2.append(" stubbed with: ");
      var2.append(var1);
      return var2.toString();
   }

   public boolean wasUsed() {
      Object var3 = this.usedAtLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.usedAt != null) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }
}
