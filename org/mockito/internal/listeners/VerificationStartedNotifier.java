package org.mockito.internal.listeners;

import java.util.Iterator;
import java.util.List;
import org.mockito.MockingDetails;
import org.mockito.Mockito;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.matchers.text.ValuePrinter;
import org.mockito.listeners.VerificationStartedEvent;
import org.mockito.listeners.VerificationStartedListener;
import org.mockito.mock.MockCreationSettings;

public final class VerificationStartedNotifier {
   private VerificationStartedNotifier() {
   }

   static void assertCompatibleTypes(Object var0, MockCreationSettings var1) {
      Class var3 = var1.getTypeToMock();
      String var2;
      String var6;
      if (var3.isInstance(var0)) {
         Iterator var7 = var1.getExtraInterfaces().iterator();

         Class var8;
         do {
            if (!var7.hasNext()) {
               return;
            }

            var8 = (Class)var7.next();
         } while(var8.isInstance(var0));

         var6 = var3.getName();
         var2 = var8.getName();
         String var5 = ValuePrinter.print(var0);
         StringBuilder var9 = new StringBuilder();
         var9.append("parameter which does not implement all extra interfaces of the original mock.\n  Required type: ");
         var9.append(var6);
         var9.append("\n  Required extra interface: ");
         var9.append(var2);
         var9.append("\n  Received parameter: ");
         var9.append(var5);
         var9.append(".\n ");
         throw Reporter.methodDoesNotAcceptParameter("VerificationStartedEvent.setMock", var9.toString());
      } else {
         var6 = var3.getName();
         var2 = ValuePrinter.print(var0);
         StringBuilder var4 = new StringBuilder();
         var4.append("parameter which is not the same type as the original mock.\n  Required type: ");
         var4.append(var6);
         var4.append("\n  Received parameter: ");
         var4.append(var2);
         var4.append(".\n ");
         throw Reporter.methodDoesNotAcceptParameter("VerificationStartedEvent.setMock", var4.toString());
      }
   }

   public static Object notifyVerificationStarted(List<VerificationStartedListener> var0, MockingDetails var1) {
      if (var0.isEmpty()) {
         return var1.getMock();
      } else {
         Event var3 = new Event(var1);
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            ((VerificationStartedListener)var2.next()).onVerificationStarted(var3);
         }

         return var3.getMock();
      }
   }

   static class Event implements VerificationStartedEvent {
      private Object mock;
      private final MockingDetails originalMockingDetails;

      public Event(MockingDetails var1) {
         this.originalMockingDetails = var1;
         this.mock = var1.getMock();
      }

      public Object getMock() {
         return this.mock;
      }

      public void setMock(Object var1) {
         if (var1 != null) {
            if (Mockito.mockingDetails(var1).isMock()) {
               VerificationStartedNotifier.assertCompatibleTypes(var1, this.originalMockingDetails.getMockCreationSettings());
               this.mock = var1;
            } else {
               String var2 = ValuePrinter.print(var1);
               StringBuilder var3 = new StringBuilder();
               var3.append("parameter which is not a Mockito mock.\n  Received parameter: ");
               var3.append(var2);
               var3.append(".\n ");
               throw Reporter.methodDoesNotAcceptParameter("VerificationStartedEvent.setMock", var3.toString());
            }
         } else {
            throw Reporter.methodDoesNotAcceptParameter("VerificationStartedEvent.setMock", "null parameter.");
         }
      }
   }
}
