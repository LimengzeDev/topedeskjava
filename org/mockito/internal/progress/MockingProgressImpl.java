package org.mockito.internal.progress;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;
import org.mockito.internal.configuration.GlobalConfiguration;
import org.mockito.internal.debugging.Localized;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.listeners.AutoCleanableListener;
import org.mockito.invocation.Location;
import org.mockito.listeners.MockCreationListener;
import org.mockito.listeners.MockitoListener;
import org.mockito.listeners.VerificationListener;
import org.mockito.mock.MockCreationSettings;
import org.mockito.stubbing.OngoingStubbing;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationStrategy;

public class MockingProgressImpl implements MockingProgress {
   private final ArgumentMatcherStorage argumentMatcherStorage = new ArgumentMatcherStorageImpl();
   private final Set<MockitoListener> listeners = new LinkedHashSet();
   private OngoingStubbing<?> ongoingStubbing;
   private Location stubbingInProgress = null;
   private Localized<VerificationMode> verificationMode;
   private VerificationStrategy verificationStrategy = getDefaultVerificationStrategy();

   static void addListener(MockitoListener var0, Set<MockitoListener> var1) {
      LinkedList var3 = new LinkedList();
      Iterator var4 = var1.iterator();

      while(true) {
         while(true) {
            MockitoListener var2;
            do {
               if (!var4.hasNext()) {
                  var1.removeAll(var3);
                  var1.add(var0);
                  return;
               }

               var2 = (MockitoListener)var4.next();
            } while(!var2.getClass().equals(var0.getClass()));

            if (var2 instanceof AutoCleanableListener && ((AutoCleanableListener)var2).isListenerDirty()) {
               var3.add(var2);
            } else {
               Reporter.redundantMockitoListener(var0.getClass().getSimpleName());
            }
         }
      }
   }

   public static VerificationStrategy getDefaultVerificationStrategy() {
      return new VerificationStrategy() {
         public VerificationMode maybeVerifyLazily(VerificationMode var1) {
            return var1;
         }
      };
   }

   private void validateMostStuff() {
      GlobalConfiguration.validate();
      Localized var1 = this.verificationMode;
      if (var1 == null) {
         this.getArgumentMatcherStorage().validateState();
      } else {
         Location var2 = var1.getLocation();
         this.verificationMode = null;
         throw Reporter.unfinishedVerificationException(var2);
      }
   }

   public void addListener(MockitoListener var1) {
      addListener(var1, this.listeners);
   }

   public void clearListeners() {
      this.listeners.clear();
   }

   public ArgumentMatcherStorage getArgumentMatcherStorage() {
      return this.argumentMatcherStorage;
   }

   public VerificationMode maybeVerifyLazily(VerificationMode var1) {
      return this.verificationStrategy.maybeVerifyLazily(var1);
   }

   public void mockingStarted(Class<?> var1, MockCreationSettings var2) {
      Iterator var4 = this.listeners.iterator();

      while(var4.hasNext()) {
         MockitoListener var3 = (MockitoListener)var4.next();
         if (var3 instanceof MockCreationListener) {
            ((MockCreationListener)var3).onStaticMockCreated(var1, var2);
         }
      }

      this.validateMostStuff();
   }

   public void mockingStarted(Object var1, MockCreationSettings var2) {
      Iterator var3 = this.listeners.iterator();

      while(var3.hasNext()) {
         MockitoListener var4 = (MockitoListener)var3.next();
         if (var4 instanceof MockCreationListener) {
            ((MockCreationListener)var4).onMockCreated(var1, var2);
         }
      }

      this.validateMostStuff();
   }

   public OngoingStubbing<?> pullOngoingStubbing() {
      OngoingStubbing var1 = this.ongoingStubbing;
      this.ongoingStubbing = null;
      return var1;
   }

   public VerificationMode pullVerificationMode() {
      Localized var1 = this.verificationMode;
      if (var1 == null) {
         return null;
      } else {
         VerificationMode var2 = (VerificationMode)var1.getObject();
         this.verificationMode = null;
         return var2;
      }
   }

   public void removeListener(MockitoListener var1) {
      this.listeners.remove(var1);
   }

   public void reportOngoingStubbing(OngoingStubbing var1) {
      this.ongoingStubbing = var1;
   }

   public void reset() {
      this.stubbingInProgress = null;
      this.verificationMode = null;
      this.getArgumentMatcherStorage().reset();
   }

   public void resetOngoingStubbing() {
      this.ongoingStubbing = null;
   }

   public void setVerificationStrategy(VerificationStrategy var1) {
      this.verificationStrategy = var1;
   }

   public void stubbingCompleted() {
      this.stubbingInProgress = null;
   }

   public void stubbingStarted() {
      this.validateState();
      this.stubbingInProgress = LocationFactory.create();
   }

   public String toString() {
      OngoingStubbing var2 = this.ongoingStubbing;
      Localized var1 = this.verificationMode;
      Location var3 = this.stubbingInProgress;
      StringBuilder var4 = new StringBuilder();
      var4.append("ongoingStubbing: ");
      var4.append(var2);
      var4.append(", verificationMode: ");
      var4.append(var1);
      var4.append(", stubbingInProgress: ");
      var4.append(var3);
      return var4.toString();
   }

   public void validateState() {
      this.validateMostStuff();
      Location var1 = this.stubbingInProgress;
      if (var1 != null) {
         this.stubbingInProgress = null;
         throw Reporter.unfinishedStubbing(var1);
      }
   }

   public Set<VerificationListener> verificationListeners() {
      LinkedHashSet var2 = new LinkedHashSet();
      Iterator var1 = this.listeners.iterator();

      while(var1.hasNext()) {
         MockitoListener var3 = (MockitoListener)var1.next();
         if (var3 instanceof VerificationListener) {
            var2.add((VerificationListener)var3);
         }
      }

      return var2;
   }

   public void verificationStarted(VerificationMode var1) {
      this.validateState();
      this.resetOngoingStubbing();
      this.verificationMode = new Localized(var1);
   }
}
