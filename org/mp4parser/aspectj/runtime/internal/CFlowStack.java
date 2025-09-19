package org.mp4parser.aspectj.runtime.internal;

import java.util.Stack;
import org.mp4parser.aspectj.lang.NoAspectBoundException;
import org.mp4parser.aspectj.runtime.CFlow;
import org.mp4parser.aspectj.runtime.internal.cflowstack.ThreadStack;
import org.mp4parser.aspectj.runtime.internal.cflowstack.ThreadStackFactory;
import org.mp4parser.aspectj.runtime.internal.cflowstack.ThreadStackFactoryImpl;
import org.mp4parser.aspectj.runtime.internal.cflowstack.ThreadStackFactoryImpl11;

public class CFlowStack {
   private static ThreadStackFactory tsFactory;
   private ThreadStack stackProxy;

   static {
      selectFactoryForVMVersion();
   }

   public CFlowStack() {
      this.stackProxy = tsFactory.getNewThreadStack();
   }

   private static String getSystemPropertyWithoutSecurityException(String var0, String var1) {
      try {
         var0 = System.getProperty(var0, var1);
         return var0;
      } catch (SecurityException var2) {
         return var1;
      }
   }

   private static ThreadStackFactory getThreadLocalStackFactory() {
      return new ThreadStackFactoryImpl();
   }

   private static ThreadStackFactory getThreadLocalStackFactoryFor11() {
      return new ThreadStackFactoryImpl11();
   }

   private Stack getThreadStack() {
      return this.stackProxy.getThreadStack();
   }

   public static String getThreadStackFactoryClassName() {
      return tsFactory.getClass().getName();
   }

   private static void selectFactoryForVMVersion() {
      boolean var0;
      label21: {
         String var2 = getSystemPropertyWithoutSecurityException("aspectj.runtime.cflowstack.usethreadlocal", "unspecified");
         boolean var1 = var2.equals("unspecified");
         var0 = false;
         if (var1) {
            if (System.getProperty("java.class.version", "0.0").compareTo("46.0") < 0) {
               break label21;
            }
         } else if (!var2.equals("yes") && !var2.equals("true")) {
            break label21;
         }

         var0 = true;
      }

      if (var0) {
         tsFactory = getThreadLocalStackFactory();
      } else {
         tsFactory = getThreadLocalStackFactoryFor11();
      }

   }

   public Object get(int var1) {
      CFlow var2 = this.peekCFlow();
      Object var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.get(var1);
      }

      return var3;
   }

   public boolean isValid() {
      return this.getThreadStack().isEmpty() ^ true;
   }

   public Object peek() {
      Stack var1 = this.getThreadStack();
      if (!var1.isEmpty()) {
         return var1.peek();
      } else {
         throw new NoAspectBoundException();
      }
   }

   public CFlow peekCFlow() {
      Stack var1 = this.getThreadStack();
      return var1.isEmpty() ? null : (CFlow)var1.peek();
   }

   public Object peekInstance() {
      CFlow var1 = this.peekCFlow();
      if (var1 != null) {
         return var1.getAspect();
      } else {
         throw new NoAspectBoundException();
      }
   }

   public CFlow peekTopCFlow() {
      Stack var1 = this.getThreadStack();
      return var1.isEmpty() ? null : (CFlow)var1.elementAt(0);
   }

   public void pop() {
      Stack var1 = this.getThreadStack();
      var1.pop();
      if (var1.isEmpty()) {
         this.stackProxy.removeThreadStack();
      }

   }

   public void push(Object var1) {
      this.getThreadStack().push(var1);
   }

   public void push(Object[] var1) {
      this.getThreadStack().push(new CFlowPlusState(var1));
   }

   public void pushInstance(Object var1) {
      this.getThreadStack().push(new CFlow(var1));
   }
}
