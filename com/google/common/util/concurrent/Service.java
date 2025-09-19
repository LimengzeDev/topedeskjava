package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public interface Service {
   void addListener(Listener var1, Executor var2);

   void awaitRunning();

   void awaitRunning(long var1, TimeUnit var3) throws TimeoutException;

   void awaitTerminated();

   void awaitTerminated(long var1, TimeUnit var3) throws TimeoutException;

   Throwable failureCause();

   boolean isRunning();

   Service startAsync();

   State state();

   Service stopAsync();

   public abstract static class Listener {
      public void failed(State var1, Throwable var2) {
      }

      public void running() {
      }

      public void starting() {
      }

      public void stopping(State var1) {
      }

      public void terminated(State var1) {
      }
   }

   public static enum State {
      private static final State[] $VALUES;
      FAILED,
      NEW,
      RUNNING,
      STARTING,
      STOPPING,
      TERMINATED;

      static {
         State var0 = new State("NEW", 0) {
            boolean isTerminal() {
               return false;
            }
         };
         NEW = var0;
         State var5 = new State("STARTING", 1) {
            boolean isTerminal() {
               return false;
            }
         };
         STARTING = var5;
         State var4 = new State("RUNNING", 2) {
            boolean isTerminal() {
               return false;
            }
         };
         RUNNING = var4;
         State var2 = new State("STOPPING", 3) {
            boolean isTerminal() {
               return false;
            }
         };
         STOPPING = var2;
         State var1 = new State("TERMINATED", 4) {
            boolean isTerminal() {
               return true;
            }
         };
         TERMINATED = var1;
         State var3 = new State("FAILED", 5) {
            boolean isTerminal() {
               return true;
            }
         };
         FAILED = var3;
         $VALUES = new State[]{var0, var5, var4, var2, var1, var3};
      }

      private State() {
      }

      // $FF: synthetic method
      State(Object var3) {
         this();
      }

      abstract boolean isTerminal();
   }
}
