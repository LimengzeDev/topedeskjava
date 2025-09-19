package org.mockito.internal.verification;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import org.mockito.internal.util.ObjectMethodsGuru;
import org.mockito.invocation.Invocation;

public class DefaultRegisteredInvocations implements RegisteredInvocations, Serializable {
   private static final long serialVersionUID = -2674402327380736290L;
   private final LinkedList<Invocation> invocations = new LinkedList();

   // $FF: synthetic method
   static boolean lambda$getAll$0(Invocation var0) {
      return ObjectMethodsGuru.isToStringMethod(var0.getMethod()) ^ true;
   }

   public void add(Invocation param1) {
      // $FF: Couldn't be decompiled
   }

   public void clear() {
      // $FF: Couldn't be decompiled
   }

   public List<Invocation> getAll() {
      // $FF: Couldn't be decompiled
   }

   public boolean isEmpty() {
      // $FF: Couldn't be decompiled
   }

   public void removeLast() {
      LinkedList var2 = this.invocations;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.invocations.isEmpty()) {
               this.invocations.removeLast();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }
}
