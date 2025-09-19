package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public abstract class JvmMemberSignature {
   private JvmMemberSignature() {
   }

   // $FF: synthetic method
   public JvmMemberSignature(DefaultConstructorMarker var1) {
      this();
   }

   public abstract String asString();

   public abstract String getDesc();

   public abstract String getName();

   public final String toString() {
      return this.asString();
   }

   public static final class Field extends JvmMemberSignature {
      private final String desc;
      private final String name;

      public Field(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "desc");
         super((DefaultConstructorMarker)null);
         this.name = var1;
         this.desc = var2;
      }

      public String asString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getName());
         var1.append(':');
         var1.append(this.getDesc());
         return var1.toString();
      }

      public final String component1() {
         return this.getName();
      }

      public final String component2() {
         return this.getDesc();
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Field)) {
            return false;
         } else {
            Field var2 = (Field)var1;
            if (!Intrinsics.areEqual(this.getName(), var2.getName())) {
               return false;
            } else {
               return Intrinsics.areEqual(this.getDesc(), var2.getDesc());
            }
         }
      }

      public String getDesc() {
         return this.desc;
      }

      public String getName() {
         return this.name;
      }

      public int hashCode() {
         return this.getName().hashCode() * 31 + this.getDesc().hashCode();
      }
   }

   public static final class Method extends JvmMemberSignature {
      private final String desc;
      private final String name;

      public Method(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "desc");
         super((DefaultConstructorMarker)null);
         this.name = var1;
         this.desc = var2;
      }

      public String asString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getName());
         var1.append(this.getDesc());
         return var1.toString();
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Method)) {
            return false;
         } else {
            Method var2 = (Method)var1;
            if (!Intrinsics.areEqual(this.getName(), var2.getName())) {
               return false;
            } else {
               return Intrinsics.areEqual(this.getDesc(), var2.getDesc());
            }
         }
      }

      public String getDesc() {
         return this.desc;
      }

      public String getName() {
         return this.name;
      }

      public int hashCode() {
         return this.getName().hashCode() * 31 + this.getDesc().hashCode();
      }
   }
}
