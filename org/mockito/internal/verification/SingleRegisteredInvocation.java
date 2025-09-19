package org.mockito.internal.verification;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import org.mockito.invocation.Invocation;

public class SingleRegisteredInvocation implements RegisteredInvocations, Serializable {
   private Invocation invocation;

   public void add(Invocation var1) {
      this.invocation = var1;
   }

   public void clear() {
      this.invocation = null;
   }

   public List<Invocation> getAll() {
      return Collections.emptyList();
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.invocation == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void removeLast() {
      this.invocation = null;
   }
}
