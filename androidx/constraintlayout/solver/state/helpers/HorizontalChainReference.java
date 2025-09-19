package androidx.constraintlayout.solver.state.helpers;

import androidx.constraintlayout.solver.state.ConstraintReference;
import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

public class HorizontalChainReference extends ChainReference {
   private Object mEndToEnd;
   private Object mEndToStart;
   private Object mStartToEnd;
   private Object mStartToStart;

   public HorizontalChainReference(State var1) {
      super(var1, State.Helper.HORIZONTAL_CHAIN);
   }

   public void apply() {
      Iterator var2 = this.mReferences.iterator();

      Object var3;
      while(var2.hasNext()) {
         var3 = var2.next();
         this.mState.constraints(var3).clearHorizontal();
      }

      Iterator var6 = this.mReferences.iterator();
      ConstraintReference var7 = null;

      Object var4;
      ConstraintReference var5;
      ConstraintReference var8;
      for(var8 = null; var6.hasNext(); var8 = var5) {
         var4 = var6.next();
         ConstraintReference var9 = this.mState.constraints(var4);
         var5 = var8;
         if (var8 == null) {
            var3 = this.mStartToStart;
            if (var3 != null) {
               var9.startToStart(var3);
            } else {
               var3 = this.mStartToEnd;
               if (var3 != null) {
                  var9.startToEnd(var3);
               } else {
                  var9.startToStart(State.PARENT);
               }
            }

            var5 = var9;
         }

         if (var7 != null) {
            var7.endToStart(var9.getKey());
            var9.startToEnd(var7.getKey());
         }

         var7 = var9;
      }

      if (var7 != null) {
         var4 = this.mEndToStart;
         if (var4 != null) {
            var7.endToStart(var4);
         } else {
            var4 = this.mEndToEnd;
            if (var4 != null) {
               var7.endToEnd(var4);
            } else {
               var7.endToEnd(State.PARENT);
            }
         }
      }

      if (var8 != null && this.mBias != 0.5F) {
         var8.horizontalBias(this.mBias);
      }

      int var1 = null.$SwitchMap$androidx$constraintlayout$solver$state$State$Chain[this.mStyle.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 == 3) {
               var8.setHorizontalChainStyle(2);
            }
         } else {
            var8.setHorizontalChainStyle(1);
         }
      } else {
         var8.setHorizontalChainStyle(0);
      }

   }

   public void endToEnd(Object var1) {
      this.mEndToEnd = var1;
   }

   public void endToStart(Object var1) {
      this.mEndToStart = var1;
   }

   public void startToEnd(Object var1) {
      this.mStartToEnd = var1;
   }

   public void startToStart(Object var1) {
      this.mStartToStart = var1;
   }
}
