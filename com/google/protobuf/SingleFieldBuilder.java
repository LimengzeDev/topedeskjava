package com.google.protobuf;

public class SingleFieldBuilder<MType extends GeneratedMessage, BType extends GeneratedMessage.Builder, IType extends MessageOrBuilder> implements GeneratedMessage.BuilderParent {
   private BType builder;
   private boolean isClean;
   private MType message;
   private GeneratedMessage.BuilderParent parent;

   public SingleFieldBuilder(MType var1, GeneratedMessage.BuilderParent var2, boolean var3) {
      this.message = (GeneratedMessage)Internal.checkNotNull(var1);
      this.parent = var2;
      this.isClean = var3;
   }

   private void onChanged() {
      if (this.builder != null) {
         this.message = null;
      }

      if (this.isClean) {
         GeneratedMessage.BuilderParent var1 = this.parent;
         if (var1 != null) {
            var1.markDirty();
            this.isClean = false;
         }
      }

   }

   public MType build() {
      this.isClean = true;
      return this.getMessage();
   }

   public SingleFieldBuilder<MType, BType, IType> clear() {
      GeneratedMessage var1 = this.message;
      Message var3;
      if (var1 != null) {
         var3 = var1.getDefaultInstanceForType();
      } else {
         var3 = this.builder.getDefaultInstanceForType();
      }

      GeneratedMessage var2 = (GeneratedMessage)var3;
      var1 = (GeneratedMessage)var2;
      this.message = var2;
      GeneratedMessage.Builder var4 = this.builder;
      if (var4 != null) {
         var4.dispose();
         this.builder = null;
      }

      this.onChanged();
      return this;
   }

   public void dispose() {
      this.parent = null;
   }

   public BType getBuilder() {
      if (this.builder == null) {
         GeneratedMessage.Builder var1 = (GeneratedMessage.Builder)this.message.newBuilderForType((GeneratedMessage.BuilderParent)this);
         this.builder = var1;
         var1.mergeFrom(this.message);
         this.builder.markClean();
      }

      return this.builder;
   }

   public MType getMessage() {
      if (this.message == null) {
         this.message = (GeneratedMessage)this.builder.buildPartial();
      }

      return this.message;
   }

   public IType getMessageOrBuilder() {
      GeneratedMessage.Builder var1 = this.builder;
      return (MessageOrBuilder)(var1 != null ? var1 : this.message);
   }

   public void markDirty() {
      this.onChanged();
   }

   public SingleFieldBuilder<MType, BType, IType> mergeFrom(MType var1) {
      label12: {
         if (this.builder == null) {
            GeneratedMessage var2 = this.message;
            if (var2 == var2.getDefaultInstanceForType()) {
               this.message = var1;
               break label12;
            }
         }

         this.getBuilder().mergeFrom(var1);
      }

      this.onChanged();
      return this;
   }

   public SingleFieldBuilder<MType, BType, IType> setMessage(MType var1) {
      this.message = (GeneratedMessage)Internal.checkNotNull(var1);
      GeneratedMessage.Builder var2 = this.builder;
      if (var2 != null) {
         var2.dispose();
         this.builder = null;
      }

      this.onChanged();
      return this;
   }
}
