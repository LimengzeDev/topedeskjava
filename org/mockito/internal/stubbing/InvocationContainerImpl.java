package org.mockito.internal.stubbing;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mockito.internal.invocation.StubInfoImpl;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.verification.DefaultRegisteredInvocations;
import org.mockito.internal.verification.RegisteredInvocations;
import org.mockito.internal.verification.SingleRegisteredInvocation;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationContainer;
import org.mockito.invocation.MatchableInvocation;
import org.mockito.mock.MockCreationSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.Stubbing;
import org.mockito.stubbing.ValidableAnswer;

public class InvocationContainerImpl implements InvocationContainer, Serializable {
   static final boolean $assertionsDisabled = false;
   private static final long serialVersionUID = -5334301962749537177L;
   private final DoAnswerStyleStubbing doAnswerStyleStubbing;
   private MatchableInvocation invocationForStubbing;
   private final Strictness mockStrictness;
   private final RegisteredInvocations registeredInvocations;
   private final LinkedList<StubbedInvocationMatcher> stubbed = new LinkedList();

   public InvocationContainerImpl(MockCreationSettings<?> var1) {
      this.registeredInvocations = this.createRegisteredInvocations(var1);
      this.mockStrictness = var1.getStrictness();
      this.doAnswerStyleStubbing = new DoAnswerStyleStubbing();
   }

   private RegisteredInvocations createRegisteredInvocations(MockCreationSettings<?> var1) {
      Object var2;
      if (var1.isStubOnly()) {
         var2 = new SingleRegisteredInvocation();
      } else {
         var2 = new DefaultRegisteredInvocations();
      }

      return (RegisteredInvocations)var2;
   }

   public StubbedInvocationMatcher addAnswer(Answer<?> var1, boolean var2, Strictness var3) {
      Invocation var4 = this.invocationForStubbing.getInvocation();
      ThreadSafeMockingProgress.mockingProgress().stubbingCompleted();
      if (var1 instanceof ValidableAnswer) {
         ((ValidableAnswer)var1).validateFor(var4);
      }

      Throwable var10000;
      boolean var10001;
      label251: {
         LinkedList var39 = this.stubbed;
         synchronized(var39){}
         if (var2) {
            try {
               ((StubbedInvocationMatcher)this.stubbed.getFirst()).addAnswer(var1);
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label251;
            }
         } else {
            if (var3 == null) {
               try {
                  var3 = this.mockStrictness;
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label251;
               }
            }

            try {
               LinkedList var5 = this.stubbed;
               StubbedInvocationMatcher var6 = new StubbedInvocationMatcher(var1, this.invocationForStubbing, var3);
               var5.addFirst(var6);
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label251;
            }
         }

         label242:
         try {
            StubbedInvocationMatcher var38 = (StubbedInvocationMatcher)this.stubbed.getFirst();
            return var38;
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label242;
         }
      }

      while(true) {
         Throwable var37 = var10000;

         try {
            throw var37;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            continue;
         }
      }
   }

   public void addAnswer(Answer<?> var1, Strictness var2) {
      this.registeredInvocations.removeLast();
      this.addAnswer(var1, false, var2);
   }

   public void addConsecutiveAnswer(Answer<?> var1) {
      this.addAnswer(var1, true, (Strictness)null);
   }

   Object answerTo(Invocation var1) throws Throwable {
      return this.findAnswerFor(var1).answer(var1);
   }

   public void clearInvocations() {
      this.registeredInvocations.clear();
   }

   public StubbedInvocationMatcher findAnswerFor(Invocation var1) {
      LinkedList var2 = this.stubbed;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label202: {
         Iterator var4;
         try {
            var4 = this.stubbed.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label202;
         }

         try {
            while(var4.hasNext()) {
               StubbedInvocationMatcher var3 = (StubbedInvocationMatcher)var4.next();
               if (var3.matches(var1)) {
                  var3.markStubUsed(var1);
                  StubInfoImpl var26 = new StubInfoImpl(var3);
                  var1.markStubbed(var26);
                  return var3;
               }
            }
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label202;
         }

         label192:
         try {
            return null;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label192;
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public Answer<?> findStubbedAnswer() {
      LinkedList var1 = this.stubbed;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label202: {
         Iterator var3;
         try {
            var3 = this.stubbed.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label202;
         }

         try {
            while(var3.hasNext()) {
               StubbedInvocationMatcher var2 = (StubbedInvocationMatcher)var3.next();
               if (this.invocationForStubbing.matches(var2.getInvocation())) {
                  return var2;
               }
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label202;
         }

         label192:
         try {
            return null;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label192;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public List<Invocation> getInvocations() {
      return this.registeredInvocations.getAll();
   }

   public Collection<Stubbing> getStubbingsAscending() {
      // $FF: Couldn't be decompiled
   }

   public boolean hasAnswersForStubbing() {
      return this.doAnswerStyleStubbing.isSet() ^ true;
   }

   public boolean hasInvocationForPotentialStubbing() {
      return this.registeredInvocations.isEmpty() ^ true;
   }

   public Object invokedMock() {
      return this.invocationForStubbing.getInvocation().getMock();
   }

   public void resetInvocationForPotentialStubbing(MatchableInvocation var1) {
      this.invocationForStubbing = var1;
   }

   public void setAnswersForStubbing(List<Answer<?>> var1, Strictness var2) {
      this.doAnswerStyleStubbing.setAnswers(var1, var2);
   }

   public void setInvocationForPotentialStubbing(MatchableInvocation var1) {
      this.registeredInvocations.add(var1.getInvocation());
      this.invocationForStubbing = var1;
   }

   public void setMethodForStubbing(MatchableInvocation var1) {
      this.invocationForStubbing = var1;

      for(int var2 = 0; var2 < this.doAnswerStyleStubbing.getAnswers().size(); ++var2) {
         Answer var4 = (Answer)this.doAnswerStyleStubbing.getAnswers().get(var2);
         boolean var3;
         if (var2 != 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.addAnswer(var4, var3, this.doAnswerStyleStubbing.getStubbingStrictness());
      }

      this.doAnswerStyleStubbing.clear();
   }

   public String toString() {
      MatchableInvocation var1 = this.invocationForStubbing;
      StringBuilder var2 = new StringBuilder();
      var2.append("invocationForStubbing: ");
      var2.append(var1);
      return var2.toString();
   }
}
