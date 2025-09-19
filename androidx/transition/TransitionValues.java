package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class TransitionValues {
   final ArrayList<Transition> mTargetedTransitions = new ArrayList();
   public final Map<String, Object> values = new HashMap();
   public View view;

   @Deprecated
   public TransitionValues() {
   }

   public TransitionValues(View var1) {
      this.view = var1;
   }

   public boolean equals(Object var1) {
      if (var1 instanceof TransitionValues) {
         View var2 = this.view;
         TransitionValues var3 = (TransitionValues)var1;
         if (var2 == var3.view && this.values.equals(var3.values)) {
            return true;
         }
      }

      return false;
   }

   public int hashCode() {
      return this.view.hashCode() * 31 + this.values.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TransitionValues@");
      var1.append(Integer.toHexString(this.hashCode()));
      var1.append(":\n");
      String var2 = var1.toString();
      var1 = new StringBuilder();
      var1.append(var2);
      var1.append("    view = ");
      var1.append(this.view);
      var1.append("\n");
      String var5 = var1.toString();
      StringBuilder var6 = new StringBuilder();
      var6.append(var5);
      var6.append("    values:");
      var5 = var6.toString();

      StringBuilder var3;
      for(Iterator var7 = this.values.keySet().iterator(); var7.hasNext(); var5 = var3.toString()) {
         String var4 = (String)var7.next();
         var3 = new StringBuilder();
         var3.append(var5);
         var3.append("    ");
         var3.append(var4);
         var3.append(": ");
         var3.append(this.values.get(var4));
         var3.append("\n");
      }

      return var5;
   }
}
