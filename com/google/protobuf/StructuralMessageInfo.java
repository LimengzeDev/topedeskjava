package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class StructuralMessageInfo implements MessageInfo {
   private final int[] checkInitialized;
   private final MessageLite defaultInstance;
   private final FieldInfo[] fields;
   private final boolean messageSetWireFormat;
   private final ProtoSyntax syntax;

   StructuralMessageInfo(ProtoSyntax var1, boolean var2, int[] var3, FieldInfo[] var4, Object var5) {
      this.syntax = var1;
      this.messageSetWireFormat = var2;
      this.checkInitialized = var3;
      this.fields = var4;
      this.defaultInstance = (MessageLite)Internal.checkNotNull(var5, "defaultInstance");
   }

   public static Builder newBuilder() {
      return new Builder();
   }

   public static Builder newBuilder(int var0) {
      return new Builder(var0);
   }

   public int[] getCheckInitialized() {
      return this.checkInitialized;
   }

   public MessageLite getDefaultInstance() {
      return this.defaultInstance;
   }

   public FieldInfo[] getFields() {
      return this.fields;
   }

   public ProtoSyntax getSyntax() {
      return this.syntax;
   }

   public boolean isMessageSetWireFormat() {
      return this.messageSetWireFormat;
   }

   public static final class Builder {
      private int[] checkInitialized = null;
      private Object defaultInstance;
      private final List<FieldInfo> fields;
      private boolean messageSetWireFormat;
      private ProtoSyntax syntax;
      private boolean wasBuilt;

      public Builder() {
         this.fields = new ArrayList();
      }

      public Builder(int var1) {
         this.fields = new ArrayList(var1);
      }

      public StructuralMessageInfo build() {
         if (!this.wasBuilt) {
            if (this.syntax != null) {
               this.wasBuilt = true;
               Collections.sort(this.fields);
               return new StructuralMessageInfo(this.syntax, this.messageSetWireFormat, this.checkInitialized, (FieldInfo[])this.fields.toArray(new FieldInfo[0]), this.defaultInstance);
            } else {
               throw new IllegalStateException("Must specify a proto syntax");
            }
         } else {
            throw new IllegalStateException("Builder can only build once");
         }
      }

      public void withCheckInitialized(int[] var1) {
         this.checkInitialized = var1;
      }

      public void withDefaultInstance(Object var1) {
         this.defaultInstance = var1;
      }

      public void withField(FieldInfo var1) {
         if (!this.wasBuilt) {
            this.fields.add(var1);
         } else {
            throw new IllegalStateException("Builder can only build once");
         }
      }

      public void withMessageSetWireFormat(boolean var1) {
         this.messageSetWireFormat = var1;
      }

      public void withSyntax(ProtoSyntax var1) {
         this.syntax = (ProtoSyntax)Internal.checkNotNull(var1, "syntax");
      }
   }
}
