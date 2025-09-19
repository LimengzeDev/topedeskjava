package org.mockito.internal.junit;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.stubbing.StrictnessSelector;
import org.mockito.internal.stubbing.UnusedStubbingReporting;
import org.mockito.invocation.Invocation;
import org.mockito.listeners.StubbingLookupEvent;
import org.mockito.listeners.StubbingLookupListener;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Stubbing;

class DefaultStubbingLookupListener implements StubbingLookupListener, Serializable {
   private static final long serialVersionUID = -6789800638070123629L;
   private Strictness currentStrictness;
   private boolean mismatchesReported;

   DefaultStubbingLookupListener(Strictness var1) {
      this.currentStrictness = var1;
   }

   private static List<Invocation> potentialArgMismatches(Invocation var0, Collection<Stubbing> var1) {
      LinkedList var2 = new LinkedList();
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         Stubbing var4 = (Stubbing)var3.next();
         if (UnusedStubbingReporting.shouldBeReported(var4) && Objects.equals(var4.getInvocation().getMethod().getName(), var0.getMethod().getName()) && !Objects.equals(var4.getInvocation().getLocation().getSourceFile(), var0.getLocation().getSourceFile())) {
            var2.add(var4.getInvocation());
         }
      }

      return var2;
   }

   boolean isMismatchesReported() {
      return this.mismatchesReported;
   }

   public void onStubbingLookup(StubbingLookupEvent var1) {
      if (StrictnessSelector.determineStrictness(var1.getStubbingFound(), var1.getMockSettings(), this.currentStrictness) == Strictness.STRICT_STUBS) {
         if (var1.getStubbingFound() == null) {
            List var2 = potentialArgMismatches(var1.getInvocation(), var1.getAllStubbings());
            if (!var2.isEmpty()) {
               this.mismatchesReported = true;
               Reporter.potentialStubbingProblem(var1.getInvocation(), var2);
            }
         } else {
            var1.getInvocation().markVerified();
         }

      }
   }

   void setCurrentStrictness(Strictness var1) {
      this.currentStrictness = var1;
   }
}
