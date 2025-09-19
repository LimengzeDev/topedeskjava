package com.squareup.wire;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"},
   d2 = {"Lcom/squareup/wire/FieldEncoding;", "", "value", "", "(Ljava/lang/String;II)V", "getValue$wire_runtime", "()I", "rawProtoAdapter", "Lcom/squareup/wire/ProtoAdapter;", "VARINT", "FIXED64", "LENGTH_DELIMITED", "FIXED32", "Companion", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public enum FieldEncoding {
   private static final FieldEncoding[] $VALUES;
   public static final Companion Companion;
   FIXED32,
   FIXED64,
   LENGTH_DELIMITED,
   VARINT;

   private final int value;

   static {
      FieldEncoding var3 = new FieldEncoding("VARINT", 0, 0);
      VARINT = var3;
      FieldEncoding var0 = new FieldEncoding("FIXED64", 1, 1);
      FIXED64 = var0;
      FieldEncoding var1 = new FieldEncoding("LENGTH_DELIMITED", 2, 2);
      LENGTH_DELIMITED = var1;
      FieldEncoding var2 = new FieldEncoding("FIXED32", 3, 5);
      FIXED32 = var2;
      $VALUES = new FieldEncoding[]{var3, var0, var1, var2};
      Companion = new Companion((DefaultConstructorMarker)null);
   }

   private FieldEncoding(int var3) {
      this.value = var3;
   }

   @JvmStatic
   public static final FieldEncoding get$wire_runtime(int var0) throws IOException {
      return Companion.get$wire_runtime(var0);
   }

   public final int getValue$wire_runtime() {
      return this.value;
   }

   public final ProtoAdapter<?> rawProtoAdapter() {
      int var1 = FieldEncoding$WhenMappings.$EnumSwitchMapping$0[this.ordinal()];
      ProtoAdapter var2;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  throw new NoWhenBranchMatchedException();
               }

               var2 = ProtoAdapter.BYTES;
            } else {
               var2 = ProtoAdapter.FIXED64;
            }
         } else {
            var2 = ProtoAdapter.FIXED32;
         }
      } else {
         var2 = ProtoAdapter.UINT64;
      }

      return var2;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0081\u0002¢\u0006\u0002\b\u0007¨\u0006\b"},
      d2 = {"Lcom/squareup/wire/FieldEncoding$Companion;", "", "()V", "get", "Lcom/squareup/wire/FieldEncoding;", "value", "", "get$wire_runtime", "wire-runtime"},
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

      @JvmStatic
      public final FieldEncoding get$wire_runtime(int var1) throws IOException {
         FieldEncoding var2;
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 != 5) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Unexpected FieldEncoding: ");
                     var3.append(var1);
                     throw (Throwable)(new ProtocolException(var3.toString()));
                  }

                  var2 = FieldEncoding.FIXED32;
               } else {
                  var2 = FieldEncoding.LENGTH_DELIMITED;
               }
            } else {
               var2 = FieldEncoding.FIXED64;
            }
         } else {
            var2 = FieldEncoding.VARINT;
         }

         return var2;
      }
   }
}
