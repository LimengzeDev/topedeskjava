package androidx.constraintlayout.solver.state.helpers;

import androidx.constraintlayout.solver.state.ConstraintReference;
import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

public class VerticalChainReference extends ChainReference {
   private Object mBottomToBottom;
   private Object mBottomToTop;
   private Object mTopToBottom;
   private Object mTopToTop;

   public VerticalChainReference(State var1) {
      super(var1, State.Helper.VERTICAL_CHAIN);
   }

   public void apply() {
      Iterator var3 = this.mReferences.iterator();

      while(var3.hasNext()) {
         Object var2 = var3.next();
         this.mState.constraints(var2).clearVertical();
      }

      Iterator var6 = this.mReferences.iterator();
      ConstraintReference var7 = null;

      Object var4;
      ConstraintReference var5;
      ConstraintReference var8;
      for(var8 = null; var6.hasNext(); var8 = var5) {
         var4 = var6.next();
         ConstraintReference var10 = this.mState.constraints(var4);
         var5 = var8;
         if (var8 == null) {
            Object var9 = this.mTopToTop;
            if (var9 != null) {
               var10.topToTop(var9);
            } else {
               var9 = this.mTopToBottom;
               if (var9 != null) {
                  var10.topToBottom(var9);
               } else {
                  var10.topToTop(State.PARENT);
               }
            }

            var5 = var10;
         }

         if (var7 != null) {
            var7.bottomToTop(var10.getKey());
            var10.topToBottom(var7.getKey());
         }

         var7 = var10;
      }

      if (var7 != null) {
         var4 = this.mBottomToTop;
         if (var4 != null) {
            var7.bottomToTop(var4);
         } else {
            var4 = this.mBottomToBottom;
            if (var4 != null) {
               var7.bottomToBottom(var4);
            } else {
               var7.bottomToBottom(State.PARENT);
            }
         }
      }

      if (var8 != null && this.mBias != 0.5F) {
         var8.verticalBias(this.mBias);
      }

      int var1 = null.$SwitchMap$androidx$constraintlayout$solver$state$State$Chain[this.mStyle.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 == 3) {
               var8.setVerticalChainStyle(2);
            }
         } else {
            var8.setVerticalChainStyle(1);
         }
      } else {
         var8.setVerticalChainStyle(0);
      }

   }

   public void bottomToBottom(Object var1) {
      this.mBottomToBottom = var1;
   }

   public void bottomToTop(Object var1) {
      this.mBottomToTop = var1;
   }

   public void topToBottom(Object var1) {
      this.mTopToBottom = var1;
   }

   public void topToTop(Object var1) {
      this.mTopToTop = var1;
   }
}
