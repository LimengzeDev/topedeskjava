package org.mp4parser.aspectj.runtime.internal;

import org.mp4parser.aspectj.lang.ProceedingJoinPoint;

public abstract class AroundClosure {
   protected int bitflags = 1048576;
   protected Object[] preInitializationState;
   protected Object[] state;

   public AroundClosure() {
   }

   public AroundClosure(Object[] var1) {
      this.state = var1;
   }

   public int getFlags() {
      return this.bitflags;
   }

   public Object[] getPreInitializationState() {
      return this.preInitializationState;
   }

   public Object[] getState() {
      return this.state;
   }

   public ProceedingJoinPoint linkClosureAndJoinPoint() {
      Object[] var1 = this.state;
      ProceedingJoinPoint var2 = (ProceedingJoinPoint)var1[var1.length - 1];
      var2.set$AroundClosure(this);
      return var2;
   }

   public ProceedingJoinPoint linkClosureAndJoinPoint(int var1) {
      Object[] var2 = this.state;
      ProceedingJoinPoint var3 = (ProceedingJoinPoint)var2[var2.length - 1];
      var3.set$AroundClosure(this);
      this.bitflags = var1;
      return var3;
   }

   public abstract Object run(Object[] var1) throws Throwable;
}
