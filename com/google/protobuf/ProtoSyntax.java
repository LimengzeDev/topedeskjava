package com.google.protobuf;

public enum ProtoSyntax {
   private static final ProtoSyntax[] $VALUES;
   PROTO2,
   PROTO3;

   static {
      ProtoSyntax var0 = new ProtoSyntax("PROTO2", 0);
      PROTO2 = var0;
      ProtoSyntax var1 = new ProtoSyntax("PROTO3", 1);
      PROTO3 = var1;
      $VALUES = new ProtoSyntax[]{var0, var1};
   }
}
