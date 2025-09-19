package com.google.common.base.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class Finalizer implements Runnable {
   private static final String FINALIZABLE_REFERENCE = "com.google.common.base.FinalizableReference";
   @NullableDecl
   private static final Constructor<Thread> bigThreadConstructor;
   @NullableDecl
   private static final Field inheritableThreadLocals;
   private static final Logger logger = Logger.getLogger(Finalizer.class.getName());
   private final WeakReference<Class<?>> finalizableReferenceClassReference;
   private final PhantomReference<Object> frqReference;
   private final ReferenceQueue<Object> queue;

   static {
      Constructor var0 = getBigThreadConstructor();
      bigThreadConstructor = var0;
      Field var1;
      if (var0 == null) {
         var1 = getInheritableThreadLocalsField();
      } else {
         var1 = null;
      }

      inheritableThreadLocals = var1;
   }

   private Finalizer(Class<?> var1, ReferenceQueue<Object> var2, PhantomReference<Object> var3) {
      this.queue = var2;
      this.finalizableReferenceClassReference = new WeakReference(var1);
      this.frqReference = var3;
   }

   private boolean cleanUp(Reference<?> var1) {
      Method var3 = this.getFinalizeReferentMethod();
      if (var3 == null) {
         return false;
      } else {
         Reference var2;
         do {
            var1.clear();
            if (var1 == this.frqReference) {
               return false;
            }

            label44:
            try {
               var3.invoke(var1);
            } catch (Throwable var5) {
               logger.log(Level.SEVERE, "Error cleaning up after reference.", var5);
               break label44;
            }

            var2 = this.queue.poll();
            var1 = var2;
         } while(var2 != null);

         return true;
      }
   }

   @NullableDecl
   private static Constructor<Thread> getBigThreadConstructor() {
      try {
         Constructor var0 = Thread.class.getConstructor(ThreadGroup.class, Runnable.class, String.class, Long.TYPE, Boolean.TYPE);
         return var0;
      } finally {
         ;
      }
   }

   @NullableDecl
   private Method getFinalizeReferentMethod() {
      Class var1 = (Class)this.finalizableReferenceClassReference.get();
      if (var1 == null) {
         return null;
      } else {
         try {
            Method var3 = var1.getMethod("finalizeReferent");
            return var3;
         } catch (NoSuchMethodException var2) {
            throw new AssertionError(var2);
         }
      }
   }

   @NullableDecl
   private static Field getInheritableThreadLocalsField() {
      try {
         Field var0 = Thread.class.getDeclaredField("inheritableThreadLocals");
         var0.setAccessible(true);
         return var0;
      } finally {
         logger.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
         return null;
      }
   }

   public static void startFinalizer(Class<?> var0, ReferenceQueue<Object> var1, PhantomReference<Object> var2) {
      if (!var0.getName().equals("com.google.common.base.FinalizableReference")) {
         throw new IllegalArgumentException("Expected com.google.common.base.FinalizableReference.");
      } else {
         Finalizer var3;
         Thread var16;
         ThreadGroup var17;
         String var21;
         label170: {
            var3 = new Finalizer(var0, var1, var2);
            var21 = Finalizer.class.getName();
            Constructor var18 = bigThreadConstructor;
            if (var18 != null) {
               label168:
               try {
                  var17 = (ThreadGroup)null;
                  var16 = (Thread)var18.newInstance(null, var3, var21, 0L, false);
                  break label170;
               } catch (Throwable var15) {
                  logger.log(Level.INFO, "Failed to create a thread without inherited thread-local values", var15);
                  break label168;
               }
            }

            var16 = null;
         }

         Thread var19 = var16;
         if (var16 == null) {
            var17 = (ThreadGroup)null;
            var19 = new Thread((ThreadGroup)null, var3, var21);
         }

         var19.setDaemon(true);

         label161: {
            Throwable var10000;
            label174: {
               boolean var10001;
               Field var20;
               try {
                  var20 = inheritableThreadLocals;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label174;
               }

               if (var20 == null) {
                  break label161;
               }

               label156:
               try {
                  var20.set(var19, (Object)null);
                  break label161;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label156;
               }
            }

            Throwable var22 = var10000;
            logger.log(Level.INFO, "Failed to clear thread local values inherited by reference finalizer thread.", var22);
         }

         var19.start();
      }
   }

   public void run() {
      while(true) {
         boolean var1;
         try {
            var1 = this.cleanUp(this.queue.remove());
         } catch (InterruptedException var3) {
            continue;
         }

         if (!var1) {
            return;
         }
      }
   }
}
