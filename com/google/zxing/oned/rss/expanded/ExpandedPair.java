package com.google.zxing.oned.rss.expanded;

import com.google.zxing.oned.rss.DataCharacter;
import com.google.zxing.oned.rss.FinderPattern;
import java.util.Objects;

final class ExpandedPair {
   private final FinderPattern finderPattern;
   private final DataCharacter leftChar;
   private final DataCharacter rightChar;

   ExpandedPair(DataCharacter var1, DataCharacter var2, FinderPattern var3) {
      this.leftChar = var1;
      this.rightChar = var2;
      this.finderPattern = var3;
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof ExpandedPair)) {
         return false;
      } else {
         ExpandedPair var2 = (ExpandedPair)var1;
         return Objects.equals(this.leftChar, var2.leftChar) && Objects.equals(this.rightChar, var2.rightChar) && Objects.equals(this.finderPattern, var2.finderPattern);
      }
   }

   FinderPattern getFinderPattern() {
      return this.finderPattern;
   }

   DataCharacter getLeftChar() {
      return this.leftChar;
   }

   DataCharacter getRightChar() {
      return this.rightChar;
   }

   public int hashCode() {
      return Objects.hashCode(this.leftChar) ^ Objects.hashCode(this.rightChar) ^ Objects.hashCode(this.finderPattern);
   }

   boolean mustBeLast() {
      return this.rightChar == null;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder("[ ");
      var2.append(this.leftChar);
      var2.append(" , ");
      var2.append(this.rightChar);
      var2.append(" : ");
      FinderPattern var1 = this.finderPattern;
      Object var3;
      if (var1 == null) {
         var3 = "null";
      } else {
         var3 = var1.getValue();
      }

      var2.append(var3);
      var2.append(" ]");
      return var2.toString();
   }
}
