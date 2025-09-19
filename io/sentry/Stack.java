package io.sentry;

import io.sentry.util.Objects;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;

final class Stack {
   private final Deque<StackItem> items;
   private final ILogger logger;

   public Stack(ILogger var1, StackItem var2) {
      LinkedBlockingDeque var3 = new LinkedBlockingDeque();
      this.items = var3;
      this.logger = (ILogger)Objects.requireNonNull(var1, "logger is required");
      var3.push((StackItem)Objects.requireNonNull(var2, "rootStackItem is required"));
   }

   public Stack(Stack var1) {
      this(var1.logger, new StackItem((StackItem)var1.items.getLast()));
      Iterator var2 = var1.items.descendingIterator();
      if (var2.hasNext()) {
         var2.next();
      }

      while(var2.hasNext()) {
         this.push(new StackItem((StackItem)var2.next()));
      }

   }

   StackItem peek() {
      return (StackItem)this.items.peek();
   }

   void pop() {
      Deque var2 = this.items;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label195: {
         label189: {
            try {
               if (this.items.size() != 1) {
                  this.items.pop();
                  break label189;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label195;
            }

            try {
               this.logger.log(SentryLevel.WARNING, "Attempt to pop the root scope.");
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label195;
            }
         }

         label180:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label180;
         }
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   void push(StackItem var1) {
      this.items.push(var1);
   }

   int size() {
      return this.items.size();
   }

   static final class StackItem {
      private volatile ISentryClient client;
      private final SentryOptions options;
      private volatile Scope scope;

      StackItem(SentryOptions var1, ISentryClient var2, Scope var3) {
         this.client = (ISentryClient)Objects.requireNonNull(var2, "ISentryClient is required.");
         this.scope = (Scope)Objects.requireNonNull(var3, "Scope is required.");
         this.options = (SentryOptions)Objects.requireNonNull(var1, "Options is required");
      }

      StackItem(StackItem var1) {
         this.options = var1.options;
         this.client = var1.client;
         this.scope = new Scope(var1.scope);
      }

      public ISentryClient getClient() {
         return this.client;
      }

      public SentryOptions getOptions() {
         return this.options;
      }

      public Scope getScope() {
         return this.scope;
      }

      public void setClient(ISentryClient var1) {
         this.client = var1;
      }
   }
}
