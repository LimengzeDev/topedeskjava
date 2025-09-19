package org.mockito.internal.handler;

import java.util.Iterator;
import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationContainer;
import org.mockito.invocation.MockHandler;
import org.mockito.listeners.InvocationListener;
import org.mockito.mock.MockCreationSettings;

class InvocationNotifierHandler<T> implements MockHandler<T> {
   private final List<InvocationListener> invocationListeners;
   private final MockHandler<T> mockHandler;

   public InvocationNotifierHandler(MockHandler<T> var1, MockCreationSettings<T> var2) {
      this.mockHandler = var1;
      this.invocationListeners = var2.getInvocationListeners();
   }

   private void notifyMethodCall(Invocation var1, Object var2) {
      Iterator var4 = this.invocationListeners.iterator();

      while(var4.hasNext()) {
         InvocationListener var3 = (InvocationListener)var4.next();

         try {
            NotifiedMethodInvocationReport var5 = new NotifiedMethodInvocationReport(var1, var2);
            var3.reportInvocation(var5);
         } catch (Throwable var7) {
            throw Reporter.invocationListenerThrewException(var3, var7);
         }
      }

   }

   private void notifyMethodCallException(Invocation var1, Throwable var2) {
      Iterator var5 = this.invocationListeners.iterator();

      while(var5.hasNext()) {
         InvocationListener var3 = (InvocationListener)var5.next();

         try {
            NotifiedMethodInvocationReport var4 = new NotifiedMethodInvocationReport(var1, var2);
            var3.reportInvocation(var4);
         } catch (Throwable var7) {
            throw Reporter.invocationListenerThrewException(var3, var7);
         }
      }

   }

   public InvocationContainer getInvocationContainer() {
      return this.mockHandler.getInvocationContainer();
   }

   public MockCreationSettings<T> getMockSettings() {
      return this.mockHandler.getMockSettings();
   }

   public Object handle(Invocation var1) throws Throwable {
      try {
         Object var2 = this.mockHandler.handle(var1);
         this.notifyMethodCall(var1, var2);
         return var2;
      } catch (Throwable var4) {
         this.notifyMethodCallException(var1, var4);
         throw var4;
      }
   }
}
