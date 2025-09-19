package org.mockito.internal.exceptions.util;

import java.util.Iterator;
import java.util.List;
import org.mockito.internal.exceptions.VerificationAwareInvocation;

public class ScenarioPrinter {
   public String print(List<VerificationAwareInvocation> var1) {
      if (var1.size() == 1) {
         return "Actually, above is the only interaction with this mock.";
      } else {
         StringBuilder var3 = new StringBuilder("***\nFor your reference, here is the list of all invocations ([?] - means unverified).\n");
         int var2 = 0;
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            VerificationAwareInvocation var5 = (VerificationAwareInvocation)var4.next();
            ++var2;
            var3.append(var2);
            var3.append(". ");
            if (!var5.isVerified()) {
               var3.append("[?]");
            }

            var3.append(var5.getLocation());
            var3.append("\n");
         }

         return var3.toString();
      }
   }
}
