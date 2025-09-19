package org.mp4parser.aspectj.runtime.internal;

import org.mp4parser.aspectj.runtime.CFlow;

public class CFlowPlusState extends CFlow {
   private Object[] state;

   public CFlowPlusState(Object[] var1) {
      this.state = var1;
   }

   public CFlowPlusState(Object[] var1, Object var2) {
      super(var2);
      this.state = var1;
   }

   public Object get(int var1) {
      return this.state[var1];
   }
}
