package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;

public final class MemberSignature {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final String signature;

   private MemberSignature(String var1) {
      this.signature = var1;
   }

   // $FF: synthetic method
   public MemberSignature(String var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MemberSignature)) {
         return false;
      } else {
         MemberSignature var2 = (MemberSignature)var1;
         return Intrinsics.areEqual(this.signature, var2.signature);
      }
   }

   public final String getSignature() {
      return this.signature;
   }

   public int hashCode() {
      return this.signature.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MemberSignature(signature=");
      var1.append(this.signature);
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

      @JvmStatic
      public final MemberSignature fromFieldNameAndDesc(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "desc");
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append('#');
         var3.append(var2);
         return new MemberSignature(var3.toString(), (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final MemberSignature fromJvmMemberSignature(JvmMemberSignature var1) {
         Intrinsics.checkNotNullParameter(var1, "signature");
         MemberSignature var2;
         if (var1 instanceof JvmMemberSignature.Method) {
            var2 = this.fromMethodNameAndDesc(var1.getName(), var1.getDesc());
         } else {
            if (!(var1 instanceof JvmMemberSignature.Field)) {
               throw new NoWhenBranchMatchedException();
            }

            var2 = this.fromFieldNameAndDesc(var1.getName(), var1.getDesc());
         }

         return var2;
      }

      @JvmStatic
      public final MemberSignature fromMethod(NameResolver var1, JvmProtoBuf.JvmMethodSignature var2) {
         Intrinsics.checkNotNullParameter(var1, "nameResolver");
         Intrinsics.checkNotNullParameter(var2, "signature");
         return this.fromMethodNameAndDesc(var1.getString(var2.getName()), var1.getString(var2.getDesc()));
      }

      @JvmStatic
      public final MemberSignature fromMethodNameAndDesc(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "desc");
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(var2);
         return new MemberSignature(var3.toString(), (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final MemberSignature fromMethodSignatureAndParameterIndex(MemberSignature var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "signature");
         StringBuilder var3 = new StringBuilder();
         var3.append(var1.getSignature());
         var3.append('@');
         var3.append(var2);
         return new MemberSignature(var3.toString(), (DefaultConstructorMarker)null);
      }
   }
}
