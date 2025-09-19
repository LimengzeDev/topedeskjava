package org.mockito.internal.framework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.MockitoSession;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.exceptions.misusing.RedundantListenerException;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.junit.UniversalTestListener;
import org.mockito.plugins.MockitoLogger;
import org.mockito.quality.Strictness;

public class DefaultMockitoSession implements MockitoSession {
   private final List<AutoCloseable> closeables = new ArrayList();
   private final UniversalTestListener listener;
   private final String name;

   public DefaultMockitoSession(List<Object> var1, String var2, Strictness var3, MockitoLogger var4) {
      this.name = var2;
      UniversalTestListener var14 = new UniversalTestListener(var3, var4);
      this.listener = var14;

      try {
         Mockito.framework().addListener(var14);
      } catch (RedundantListenerException var9) {
         Reporter.unfinishedMockingSession();
      }

      RuntimeException var10000;
      label80: {
         Iterator var13;
         boolean var10001;
         try {
            var13 = var1.iterator();
         } catch (RuntimeException var12) {
            var10000 = var12;
            var10001 = false;
            break label80;
         }

         while(true) {
            try {
               if (!var13.hasNext()) {
                  return;
               }

               Object var16 = var13.next();
               this.closeables.add(MockitoAnnotations.openMocks(var16));
            } catch (RuntimeException var11) {
               var10000 = var11;
               var10001 = false;
               break;
            }
         }
      }

      RuntimeException var15 = var10000;

      label66:
      try {
         this.release();
      } catch (Throwable var10) {
         var15.addSuppressed(var10);
         break label66;
      }

      this.listener.setListenerDirty();
      throw var15;
   }

   private void release() {
      Iterator var2 = this.closeables.iterator();

      while(var2.hasNext()) {
         AutoCloseable var1 = (AutoCloseable)var2.next();

         try {
            var1.close();
         } catch (Exception var4) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Failed to release ");
            var3.append(var1);
            throw new MockitoException(var3.toString(), var4);
         }
      }

   }

   public void finishMocking() {
      this.finishMocking((Throwable)null);
   }

   public void finishMocking(Throwable param1) {
      // $FF: Couldn't be decompiled
   }

   public void setStrictness(Strictness var1) {
      this.listener.setStrictness(var1);
   }
}
