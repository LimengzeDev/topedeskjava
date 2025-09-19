package androidx.work;

public abstract class InputMergerFactory {
   public static InputMergerFactory getDefaultInputMergerFactory() {
      return new InputMergerFactory() {
         public InputMerger createInputMerger(String var1) {
            return null;
         }
      };
   }

   public abstract InputMerger createInputMerger(String var1);

   public final InputMerger createInputMergerWithDefaultFallback(String var1) {
      InputMerger var3 = this.createInputMerger(var1);
      InputMerger var2 = var3;
      if (var3 == null) {
         var2 = InputMerger.fromClassName(var1);
      }

      return var2;
   }
}
