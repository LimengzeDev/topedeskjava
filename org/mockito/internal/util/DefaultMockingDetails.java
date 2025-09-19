package org.mockito.internal.util;

import java.util.Collection;
import org.mockito.MockingDetails;
import org.mockito.exceptions.misusing.NotAMockException;
import org.mockito.internal.debugging.InvocationsPrinter;
import org.mockito.internal.stubbing.InvocationContainerImpl;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.stubbing.Stubbing;

public class DefaultMockingDetails implements MockingDetails {
   private final Object toInspect;

   public DefaultMockingDetails(Object var1) {
      this.toInspect = var1;
   }

   private void assertGoodMock() {
      if (this.toInspect != null) {
         if (!this.isMock()) {
            Class var1 = this.toInspect.getClass();
            StringBuilder var2 = new StringBuilder();
            var2.append("Argument passed to Mockito.mockingDetails() should be a mock, but is an instance of ");
            var2.append(var1);
            var2.append("!");
            throw new NotAMockException(var2.toString());
         }
      } else {
         throw new NotAMockException("Argument passed to Mockito.mockingDetails() should be a mock, but is null!");
      }
   }

   private InvocationContainerImpl getInvocationContainer() {
      this.assertGoodMock();
      return MockUtil.getInvocationContainer(this.toInspect);
   }

   private MockHandler<?> mockHandler() {
      this.assertGoodMock();
      return MockUtil.getMockHandler(this.toInspect);
   }

   public Collection<Invocation> getInvocations() {
      return this.getInvocationContainer().getInvocations();
   }

   public Object getMock() {
      return this.toInspect;
   }

   public MockCreationSettings<?> getMockCreationSettings() {
      return this.mockHandler().getMockSettings();
   }

   public MockHandler getMockHandler() {
      return this.mockHandler();
   }

   public Collection<Stubbing> getStubbings() {
      return this.getInvocationContainer().getStubbingsAscending();
   }

   public boolean isMock() {
      return MockUtil.isMock(this.toInspect);
   }

   public boolean isSpy() {
      return MockUtil.isSpy(this.toInspect);
   }

   public String printInvocations() {
      this.assertGoodMock();
      return (new InvocationsPrinter()).printInvocations(this.toInspect);
   }
}
