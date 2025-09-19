package kotlin.reflect.jvm.internal.impl.incremental.components;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class Position implements Serializable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Position NO_POSITION = new Position(-1, -1);
   private final int column;
   private final int line;

   public Position(int var1, int var2) {
      this.line = var1;
      this.column = var2;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Position)) {
         return false;
      } else {
         Position var2 = (Position)var1;
         if (this.line != var2.line) {
            return false;
         } else {
            return this.column == var2.column;
         }
      }
   }

   public int hashCode() {
      return this.line * 31 + this.column;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Position(line=");
      var1.append(this.line);
      var1.append(", column=");
      var1.append(this.column);
      var1.append(')');
      return var1.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final Position getNO_POSITION() {
         return Position.NO_POSITION;
      }
   }
}
