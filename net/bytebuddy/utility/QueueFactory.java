package net.bytebuddy.utility;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class QueueFactory {
   private static final boolean ACCESS_CONTROLLER;
   private static final QueueFactory INSTANCE;
   private final Dispatcher dispatcher = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));

   static {
      boolean var0 = false;

      label16: {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
            break label16;
         } catch (ClassNotFoundException var2) {
         } catch (SecurityException var3) {
            var0 = true;
         }

         ACCESS_CONTROLLER = var0;
      }

      INSTANCE = new QueueFactory();
   }

   private QueueFactory() {
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static <T> Queue<T> make() {
      Queue var1 = INSTANCE.dispatcher.arrayDeque();
      Object var0 = var1;
      if (var1 == null) {
         var0 = new LinkedList();
      }

      return (Queue)var0;
   }

   public static <T> Queue<T> make(Collection<? extends T> var0) {
      Queue var2 = INSTANCE.dispatcher.arrayDeque(var0);
      Object var1 = var2;
      if (var2 == null) {
         var1 = new LinkedList(var0);
      }

      return (Queue)var1;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.dispatcher.equals(((QueueFactory)var1).dispatcher);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.dispatcher.hashCode();
   }

   @JavaDispatcher.Defaults
   @JavaDispatcher.Proxied("java.util.ArrayDeque")
   protected interface Dispatcher {
      @JavaDispatcher.IsConstructor
      @JavaDispatcher.Proxied("arrayDeque")
      @MaybeNull
      <T> Queue<T> arrayDeque();

      @JavaDispatcher.IsConstructor
      @JavaDispatcher.Proxied("arrayDeque")
      @MaybeNull
      <T> Queue<T> arrayDeque(Collection<? extends T> var1);
   }
}
