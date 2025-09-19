package org.mockito.internal.junit;

import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Set;
import org.mockito.internal.creation.settings.CreationSettings;
import org.mockito.internal.listeners.AutoCleanableListener;
import org.mockito.listeners.MockCreationListener$-CC;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.MockitoLogger;
import org.mockito.quality.Strictness;

public class UniversalTestListener implements MockitoTestListener, AutoCleanableListener {
   private Strictness currentStrictness;
   private boolean listenerDirty;
   private final MockitoLogger logger;
   private IdentityHashMap mocks = new IdentityHashMap();
   private final DefaultStubbingLookupListener stubbingLookupListener;

   public UniversalTestListener(Strictness var1, MockitoLogger var2) {
      this.currentStrictness = var1;
      this.logger = var2;
      this.stubbingLookupListener = new DefaultStubbingLookupListener(var1);
   }

   private static void emitWarnings(MockitoLogger var0, TestFinishedEvent var1, Collection<Object> var2) {
      if (var1.getFailure() != null) {
         (new ArgMismatchFinder()).getStubbingArgMismatches(var2).format(var1.getTestName(), var0);
      } else {
         (new UnusedStubbingsFinder()).getUnusedStubbings(var2).format(var1.getTestName(), var0);
      }

   }

   private void reportUnusedStubs(TestFinishedEvent var1, Collection<Object> var2) {
      if (var1.getFailure() == null && !this.stubbingLookupListener.isMismatchesReported()) {
         (new UnusedStubbingsFinder()).getUnusedStubbings(var2).reportUnused();
      }

   }

   public boolean isListenerDirty() {
      return this.listenerDirty;
   }

   public void onMockCreated(Object var1, MockCreationSettings var2) {
      this.mocks.put(var1, var2);
      ((CreationSettings)var2).getStubbingLookupListeners().add(this.stubbingLookupListener);
   }

   // $FF: synthetic method
   public void onStaticMockCreated(Class var1, MockCreationSettings var2) {
      MockCreationListener$-CC.$default$onStaticMockCreated(this, var1, var2);
   }

   public void setListenerDirty() {
      this.listenerDirty = true;
   }

   public void setStrictness(Strictness var1) {
      this.currentStrictness = var1;
      this.stubbingLookupListener.setCurrentStrictness(var1);
   }

   public void testFinished(TestFinishedEvent var1) {
      Set var3 = this.mocks.keySet();
      this.mocks = new IdentityHashMap();
      int var2 = null.$SwitchMap$org$mockito$quality$Strictness[this.currentStrictness.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               Strictness var4 = this.currentStrictness;
               StringBuilder var5 = new StringBuilder();
               var5.append("Unknown strictness: ");
               var5.append(var4);
               throw new IllegalStateException(var5.toString());
            }
         } else {
            this.reportUnusedStubs(var1, var3);
         }
      } else {
         emitWarnings(this.logger, var1, var3);
      }

   }
}
