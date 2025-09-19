package com.google.zxing.oned.rss;

public class DataCharacter {
   private final int checksumPortion;
   private final int value;

   public DataCharacter(int var1, int var2) {
      this.value = var1;
      this.checksumPortion = var2;
   }

   public final boolean equals(Object var1) {
      if (!(var1 instanceof DataCharacter)) {
         return false;
      } else {
         DataCharacter var2 = (DataCharacter)var1;
         return this.value == var2.value && this.checksumPortion == var2.checksumPortion;
      }
   }

   public final int getChecksumPortion() {
      return this.checksumPortion;
   }

   public final int getValue() {
      return this.value;
   }

   public final int hashCode() {
      return this.value ^ this.checksumPortion;
   }

   public final String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.value);
      var1.append("(");
      var1.append(this.checksumPortion);
      var1.append(')');
      return var1.toString();
   }
}
