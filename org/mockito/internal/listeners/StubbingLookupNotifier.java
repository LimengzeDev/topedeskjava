package org.mockito.internal.listeners;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.mockito.internal.creation.settings.CreationSettings;
import org.mockito.invocation.Invocation;
import org.mockito.listeners.StubbingLookupEvent;
import org.mockito.listeners.StubbingLookupListener;
import org.mockito.mock.MockCreationSettings;
import org.mockito.stubbing.Stubbing;

public final class StubbingLookupNotifier {
   private StubbingLookupNotifier() {
   }

   public static void notifyStubbedAnswerLookup(Invocation var0, Stubbing var1, Collection<Stubbing> var2, CreationSettings var3) {
      List var4 = var3.getStubbingLookupListeners();
      if (!var4.isEmpty()) {
         Event var5 = new Event(var0, var1, var2, var3);
         Iterator var6 = var4.iterator();

         while(var6.hasNext()) {
            ((StubbingLookupListener)var6.next()).onStubbingLookup(var5);
         }

      }
   }

   static class Event implements StubbingLookupEvent {
      private final Collection<Stubbing> allStubbings;
      private final Invocation invocation;
      private final MockCreationSettings mockSettings;
      private final Stubbing stubbing;

      public Event(Invocation var1, Stubbing var2, Collection<Stubbing> var3, MockCreationSettings var4) {
         this.invocation = var1;
         this.stubbing = var2;
         this.allStubbings = var3;
         this.mockSettings = var4;
      }

      public Collection<Stubbing> getAllStubbings() {
         return this.allStubbings;
      }

      public Invocation getInvocation() {
         return this.invocation;
      }

      public MockCreationSettings getMockSettings() {
         return this.mockSettings;
      }

      public Stubbing getStubbingFound() {
         return this.stubbing;
      }
   }
}
