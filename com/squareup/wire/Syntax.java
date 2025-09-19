package com.squareup.wire;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"},
   d2 = {"Lcom/squareup/wire/Syntax;", "", "string", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "PROTO_2", "PROTO_3", "Companion", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public enum Syntax {
   private static final Syntax[] $VALUES;
   public static final Companion Companion;
   PROTO_2,
   PROTO_3;

   private final String string;

   static {
      Syntax var0 = new Syntax("PROTO_2", 0, "proto2");
      PROTO_2 = var0;
      Syntax var1 = new Syntax("PROTO_3", 1, "proto3");
      PROTO_3 = var1;
      $VALUES = new Syntax[]{var0, var1};
      Companion = new Companion((DefaultConstructorMarker)null);
   }

   private Syntax(String var3) {
      this.string = var3;
   }

   public String toString() {
      return this.string;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086\u0002¨\u0006\u0007"},
      d2 = {"Lcom/squareup/wire/Syntax$Companion;", "", "()V", "get", "Lcom/squareup/wire/Syntax;", "string", "", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final Syntax get(String var1) {
         Intrinsics.checkNotNullParameter(var1, "string");
         Syntax[] var4 = Syntax.values();
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Syntax var5 = var4[var2];
            if (Intrinsics.areEqual(var5.string, var1)) {
               return var5;
            }
         }

         StringBuilder var6 = new StringBuilder();
         var6.append("unexpected syntax: ");
         var6.append(var1);
         throw (Throwable)(new IllegalArgumentException(var6.toString()));
      }
   }
}
