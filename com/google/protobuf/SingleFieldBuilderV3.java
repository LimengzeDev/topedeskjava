package com.google.protobuf;

public class SingleFieldBuilderV3<MType extends AbstractMessage, BType extends AbstractMessage.Builder, IType extends MessageOrBuilder> implements AbstractMessage.BuilderParent {
   private BType builder;
   private boolean isClean;
   private MType message;
   private AbstractMessage.BuilderParent parent;

   public SingleFieldBuilderV3(MType var1, AbstractMessage.BuilderParent var2, boolean var3) {
      this.message = (AbstractMessage)Internal.checkNotNull(var1);
      this.parent = var2;
      this.isClean = var3;
   }

   private void onChanged() {
      if (this.builder != null) {
         this.message = null;
      }

      if (this.isClean) {
         AbstractMessage.BuilderParent var1 = this.parent;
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

   public SingleFieldBuilderV3<MType, BType, IType> clear() {
      AbstractMessage var1 = this.message;
      Message var3;
      if (var1 != null) {
         var3 = var1.getDefaultInstanceForType();
      } else {
         var3 = this.builder.getDefaultInstanceForType();
      }

      var1 = (AbstractMessage)var3;
      AbstractMessage var2 = (AbstractMessage)var1;
      this.message = var1;
      AbstractMessage.Builder var4 = this.builder;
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
         AbstractMessage.Builder var1 = (AbstractMessage.Builder)this.message.newBuilderForType(this);
         this.builder = var1;
         var1.mergeFrom((Message)this.message);
         this.builder.markClean();
      }

      return this.builder;
   }

   public MType getMessage() {
      if (this.message == null) {
         this.message = (AbstractMessage)this.builder.buildPartial();
      }

      return this.message;
   }

   public IType getMessageOrBuilder() {
      AbstractMessage.Builder var1 = this.builder;
      return (MessageOrBuilder)(var1 != null ? var1 : this.message);
   }

   public void markDirty() {
      this.onChanged();
   }

   public SingleFieldBuilderV3<MType, BType, IType> mergeFrom(MType var1) {
      label12: {
         if (this.builder == null) {
            AbstractMessage var2 = this.message;
            if (var2 == var2.getDefaultInstanceForType()) {
               this.message = var1;
               break label12;
            }
         }

         this.getBuilder().mergeFrom((Message)var1);
      }

      this.onChanged();
      return this;
   }

   public SingleFieldBuilderV3<MType, BType, IType> setMessage(MType var1) {
      this.message = (AbstractMessage)Internal.checkNotNull(var1);
      AbstractMessage.Builder var2 = this.builder;
      if (var2 != null) {
         var2.dispose();
         this.builder = null;
      }

      this.onChanged();
      return this;
   }
}
