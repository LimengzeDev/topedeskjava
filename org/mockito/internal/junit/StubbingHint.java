package org.mockito.internal.junit;

class StubbingHint {
   private final StringBuilder hint;

   StubbingHint(String var1) {
      StringBuilder var2 = new StringBuilder("[MockitoHint] ");
      var2.append(var1);
      var2.append(" (see javadoc for MockitoHint):");
      this.hint = var2;
   }

   void appendLine(Object... var1) {
      this.hint.append("\n[MockitoHint] ");
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Object var4 = var1[var2];
         this.hint.append(var4);
      }

   }

   public String toString() {
      StringBuilder var1 = this.hint;
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("\n");
      return var2.toString();
   }
}
