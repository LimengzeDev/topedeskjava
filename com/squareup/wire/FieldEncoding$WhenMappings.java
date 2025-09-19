package com.squareup.wire;

import kotlin.Metadata;

// $FF: synthetic class
@Metadata(
   bv = {1, 0, 3},
   k = 3,
   mv = {1, 4, 0}
)
public final class FieldEncoding$WhenMappings {
   public static final int[] $EnumSwitchMapping$0;

   static {
      int[] var0 = new int[FieldEncoding.values().length];
      $EnumSwitchMapping$0 = var0;
      var0[FieldEncoding.VARINT.ordinal()] = 1;
      var0[FieldEncoding.FIXED32.ordinal()] = 2;
      var0[FieldEncoding.FIXED64.ordinal()] = 3;
      var0[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 4;
   }
}
