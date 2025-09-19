package org.mockito.internal;

import java.util.Collections;
import java.util.List;
import org.mockito.MockedConstruction;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.util.StringUtil;
import org.mockito.invocation.Location;
import org.mockito.plugins.MockMaker;

public final class MockedConstructionImpl<T> implements MockedConstruction<T> {
   private boolean closed;
   private final MockMaker.ConstructionMockControl<T> control;
   private final Location location = LocationFactory.create();

   protected MockedConstructionImpl(MockMaker.ConstructionMockControl<T> var1) {
      this.control = var1;
   }

   private void assertNotClosed() {
      if (this.closed) {
         throw new MockitoException(StringUtil.join("The static mock created at", this.location.toString(), "is already resolved and cannot longer be used"));
      }
   }

   public void close() {
      this.assertNotClosed();
      this.closed = true;
      this.control.disable();
   }

   public void closeOnDemand() {
      if (!this.closed) {
         this.close();
      }

   }

   public List<T> constructed() {
      return Collections.unmodifiableList(this.control.getMocks());
   }

   public boolean isClosed() {
      return this.closed;
   }
}
