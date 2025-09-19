package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public abstract class AbstractIterator<T> extends UnmodifiableIterator<T> {
   @NullableDecl
   private T next;
   private State state;

   protected AbstractIterator() {
      this.state = AbstractIterator.State.NOT_READY;
   }

   private boolean tryToComputeNext() {
      this.state = AbstractIterator.State.FAILED;
      this.next = this.computeNext();
      if (this.state != AbstractIterator.State.DONE) {
         this.state = AbstractIterator.State.READY;
         return true;
      } else {
         return false;
      }
   }

   protected abstract T computeNext();

   protected final T endOfData() {
      this.state = AbstractIterator.State.DONE;
      return null;
   }

   public final boolean hasNext() {
      boolean var2;
      if (this.state != AbstractIterator.State.FAILED) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2);
      int var1 = null.$SwitchMap$com$google$common$collect$AbstractIterator$State[this.state.ordinal()];
      if (var1 != 1) {
         return var1 != 2 ? this.tryToComputeNext() : true;
      } else {
         return false;
      }
   }

   public final T next() {
      if (this.hasNext()) {
         this.state = AbstractIterator.State.NOT_READY;
         Object var1 = this.next;
         this.next = null;
         return var1;
      } else {
         throw new NoSuchElementException();
      }
   }

   public final T peek() {
      if (this.hasNext()) {
         return this.next;
      } else {
         throw new NoSuchElementException();
      }
   }

   private static enum State {
      private static final State[] $VALUES;
      DONE,
      FAILED,
      NOT_READY,
      READY;

      static {
         State var2 = new State("READY", 0);
         READY = var2;
         State var0 = new State("NOT_READY", 1);
         NOT_READY = var0;
         State var3 = new State("DONE", 2);
         DONE = var3;
         State var1 = new State("FAILED", 3);
         FAILED = var1;
         $VALUES = new State[]{var2, var0, var3, var1};
      }
   }
}
