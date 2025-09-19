package org.mockito.internal.junit;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.plugins.MockitoLogger;
import org.mockito.stubbing.Stubbing;

public class UnusedStubbings {
   private final Collection<? extends Stubbing> unused;

   UnusedStubbings(Collection<? extends Stubbing> var1) {
      this.unused = var1;
   }

   void format(String var1, MockitoLogger var2) {
      if (!this.unused.isEmpty()) {
         StubbingHint var6 = new StubbingHint(var1);
         Iterator var5 = this.unused.iterator();
         int var3 = 1;

         while(var5.hasNext()) {
            Stubbing var4 = (Stubbing)var5.next();
            if (!var4.wasUsed()) {
               var6.appendLine(var3, ". Unused ", var4.getInvocation().getLocation());
               ++var3;
            }
         }

         var2.log(var6.toString());
      }
   }

   void reportUnused() {
      if (!this.unused.isEmpty()) {
         LinkedList var1 = new LinkedList();
         Iterator var2 = this.unused.iterator();

         while(var2.hasNext()) {
            var1.add(((Stubbing)var2.next()).getInvocation());
         }

         if (!var1.isEmpty()) {
            Reporter.unncessaryStubbingException(var1);
         }
      }
   }

   public int size() {
      return this.unused.size();
   }

   public String toString() {
      return this.unused.toString();
   }
}
