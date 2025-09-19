package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class RepeatedFieldBuilderV3<MType extends AbstractMessage, BType extends AbstractMessage.Builder, IType extends MessageOrBuilder> implements AbstractMessage.BuilderParent {
   private List<SingleFieldBuilderV3<MType, BType, IType>> builders;
   private BuilderExternalList<MType, BType, IType> externalBuilderList;
   private MessageExternalList<MType, BType, IType> externalMessageList;
   private MessageOrBuilderExternalList<MType, BType, IType> externalMessageOrBuilderList;
   private boolean isClean;
   private boolean isMessagesListMutable;
   private List<MType> messages;
   private AbstractMessage.BuilderParent parent;

   public RepeatedFieldBuilderV3(List<MType> var1, boolean var2, AbstractMessage.BuilderParent var3, boolean var4) {
      this.messages = var1;
      this.isMessagesListMutable = var2;
      this.parent = var3;
      this.isClean = var4;
   }

   private void ensureBuilders() {
      if (this.builders == null) {
         this.builders = new ArrayList(this.messages.size());

         for(int var1 = 0; var1 < this.messages.size(); ++var1) {
            this.builders.add((Object)null);
         }
      }

   }

   private void ensureMutableMessageList() {
      if (!this.isMessagesListMutable) {
         this.messages = new ArrayList(this.messages);
         this.isMessagesListMutable = true;
      }

   }

   private MType getMessage(int var1, boolean var2) {
      List var3 = this.builders;
      if (var3 == null) {
         return (AbstractMessage)this.messages.get(var1);
      } else {
         SingleFieldBuilderV3 var4 = (SingleFieldBuilderV3)var3.get(var1);
         if (var4 == null) {
            return (AbstractMessage)this.messages.get(var1);
         } else {
            AbstractMessage var5;
            if (var2) {
               var5 = var4.build();
            } else {
               var5 = var4.getMessage();
            }

            return var5;
         }
      }
   }

   private void incrementModCounts() {
      MessageExternalList var1 = this.externalMessageList;
      if (var1 != null) {
         var1.incrementModCount();
      }

      BuilderExternalList var2 = this.externalBuilderList;
      if (var2 != null) {
         var2.incrementModCount();
      }

      MessageOrBuilderExternalList var3 = this.externalMessageOrBuilderList;
      if (var3 != null) {
         var3.incrementModCount();
      }

   }

   private void onChanged() {
      if (this.isClean) {
         AbstractMessage.BuilderParent var1 = this.parent;
         if (var1 != null) {
            var1.markDirty();
            this.isClean = false;
         }
      }

   }

   public RepeatedFieldBuilderV3<MType, BType, IType> addAllMessages(Iterable<? extends MType> var1) {
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         Internal.checkNotNull((AbstractMessage)var3.next());
      }

      int var2 = -1;
      if (var1 instanceof Collection) {
         Collection var5 = (Collection)var1;
         if (var5.isEmpty()) {
            return this;
         }

         var2 = var5.size();
      }

      this.ensureMutableMessageList();
      if (var2 >= 0) {
         List var6 = this.messages;
         if (var6 instanceof ArrayList) {
            ((ArrayList)var6).ensureCapacity(var6.size() + var2);
         }
      }

      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         this.addMessage((AbstractMessage)var4.next());
      }

      this.onChanged();
      this.incrementModCounts();
      return this;
   }

   public BType addBuilder(int var1, MType var2) {
      this.ensureMutableMessageList();
      this.ensureBuilders();
      SingleFieldBuilderV3 var3 = new SingleFieldBuilderV3(var2, this, this.isClean);
      this.messages.add(var1, (Object)null);
      this.builders.add(var1, var3);
      this.onChanged();
      this.incrementModCounts();
      return var3.getBuilder();
   }

   public BType addBuilder(MType var1) {
      this.ensureMutableMessageList();
      this.ensureBuilders();
      SingleFieldBuilderV3 var2 = new SingleFieldBuilderV3(var1, this, this.isClean);
      this.messages.add((Object)null);
      this.builders.add(var2);
      this.onChanged();
      this.incrementModCounts();
      return var2.getBuilder();
   }

   public RepeatedFieldBuilderV3<MType, BType, IType> addMessage(int var1, MType var2) {
      Internal.checkNotNull(var2);
      this.ensureMutableMessageList();
      this.messages.add(var1, var2);
      List var3 = this.builders;
      if (var3 != null) {
         var3.add(var1, (Object)null);
      }

      this.onChanged();
      this.incrementModCounts();
      return this;
   }

   public RepeatedFieldBuilderV3<MType, BType, IType> addMessage(MType var1) {
      Internal.checkNotNull(var1);
      this.ensureMutableMessageList();
      this.messages.add(var1);
      List var2 = this.builders;
      if (var2 != null) {
         var2.add((Object)null);
      }

      this.onChanged();
      this.incrementModCounts();
      return this;
   }

   public List<MType> build() {
      this.isClean = true;
      boolean var2 = this.isMessagesListMutable;
      if (!var2 && this.builders == null) {
         return this.messages;
      } else {
         int var1;
         if (!var2) {
            var1 = 0;

            boolean var5;
            while(true) {
               if (var1 >= this.messages.size()) {
                  var5 = true;
                  break;
               }

               Message var3 = (Message)this.messages.get(var1);
               SingleFieldBuilderV3 var4 = (SingleFieldBuilderV3)this.builders.get(var1);
               if (var4 != null && var4.build() != var3) {
                  var5 = false;
                  break;
               }

               ++var1;
            }

            if (var5) {
               return this.messages;
            }
         }

         this.ensureMutableMessageList();

         for(var1 = 0; var1 < this.messages.size(); ++var1) {
            this.messages.set(var1, this.getMessage(var1, true));
         }

         List var6 = Collections.unmodifiableList(this.messages);
         this.messages = var6;
         this.isMessagesListMutable = false;
         return var6;
      }
   }

   public void clear() {
      this.messages = Collections.emptyList();
      this.isMessagesListMutable = false;
      List var1 = this.builders;
      if (var1 != null) {
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            SingleFieldBuilderV3 var3 = (SingleFieldBuilderV3)var2.next();
            if (var3 != null) {
               var3.dispose();
            }
         }

         this.builders = null;
      }

      this.onChanged();
      this.incrementModCounts();
   }

   public void dispose() {
      this.parent = null;
   }

   public BType getBuilder(int var1) {
      this.ensureBuilders();
      SingleFieldBuilderV3 var3 = (SingleFieldBuilderV3)this.builders.get(var1);
      SingleFieldBuilderV3 var2 = var3;
      if (var3 == null) {
         var2 = new SingleFieldBuilderV3((AbstractMessage)this.messages.get(var1), this, this.isClean);
         this.builders.set(var1, var2);
      }

      return var2.getBuilder();
   }

   public List<BType> getBuilderList() {
      if (this.externalBuilderList == null) {
         this.externalBuilderList = new BuilderExternalList(this);
      }

      return this.externalBuilderList;
   }

   public int getCount() {
      return this.messages.size();
   }

   public MType getMessage(int var1) {
      return this.getMessage(var1, false);
   }

   public List<MType> getMessageList() {
      if (this.externalMessageList == null) {
         this.externalMessageList = new MessageExternalList(this);
      }

      return this.externalMessageList;
   }

   public IType getMessageOrBuilder(int var1) {
      List var2 = this.builders;
      if (var2 == null) {
         return (MessageOrBuilder)this.messages.get(var1);
      } else {
         SingleFieldBuilderV3 var3 = (SingleFieldBuilderV3)var2.get(var1);
         return var3 == null ? (MessageOrBuilder)this.messages.get(var1) : var3.getMessageOrBuilder();
      }
   }

   public List<IType> getMessageOrBuilderList() {
      if (this.externalMessageOrBuilderList == null) {
         this.externalMessageOrBuilderList = new MessageOrBuilderExternalList(this);
      }

      return this.externalMessageOrBuilderList;
   }

   public boolean isEmpty() {
      return this.messages.isEmpty();
   }

   public void markDirty() {
      this.onChanged();
   }

   public void remove(int var1) {
      this.ensureMutableMessageList();
      this.messages.remove(var1);
      List var2 = this.builders;
      if (var2 != null) {
         SingleFieldBuilderV3 var3 = (SingleFieldBuilderV3)var2.remove(var1);
         if (var3 != null) {
            var3.dispose();
         }
      }

      this.onChanged();
      this.incrementModCounts();
   }

   public RepeatedFieldBuilderV3<MType, BType, IType> setMessage(int var1, MType var2) {
      Internal.checkNotNull(var2);
      this.ensureMutableMessageList();
      this.messages.set(var1, var2);
      List var3 = this.builders;
      if (var3 != null) {
         SingleFieldBuilderV3 var4 = (SingleFieldBuilderV3)var3.set(var1, (Object)null);
         if (var4 != null) {
            var4.dispose();
         }
      }

      this.onChanged();
      this.incrementModCounts();
      return this;
   }

   private static class BuilderExternalList<MType extends AbstractMessage, BType extends AbstractMessage.Builder, IType extends MessageOrBuilder> extends AbstractList<BType> implements List<BType> {
      RepeatedFieldBuilderV3<MType, BType, IType> builder;

      BuilderExternalList(RepeatedFieldBuilderV3<MType, BType, IType> var1) {
         this.builder = var1;
      }

      public BType get(int var1) {
         return this.builder.getBuilder(var1);
      }

      void incrementModCount() {
         ++this.modCount;
      }

      public int size() {
         return this.builder.getCount();
      }
   }

   private static class MessageExternalList<MType extends AbstractMessage, BType extends AbstractMessage.Builder, IType extends MessageOrBuilder> extends AbstractList<MType> implements List<MType> {
      RepeatedFieldBuilderV3<MType, BType, IType> builder;

      MessageExternalList(RepeatedFieldBuilderV3<MType, BType, IType> var1) {
         this.builder = var1;
      }

      public MType get(int var1) {
         return this.builder.getMessage(var1);
      }

      void incrementModCount() {
         ++this.modCount;
      }

      public int size() {
         return this.builder.getCount();
      }
   }

   private static class MessageOrBuilderExternalList<MType extends AbstractMessage, BType extends AbstractMessage.Builder, IType extends MessageOrBuilder> extends AbstractList<IType> implements List<IType> {
      RepeatedFieldBuilderV3<MType, BType, IType> builder;

      MessageOrBuilderExternalList(RepeatedFieldBuilderV3<MType, BType, IType> var1) {
         this.builder = var1;
      }

      public IType get(int var1) {
         return this.builder.getMessageOrBuilder(var1);
      }

      void incrementModCount() {
         ++this.modCount;
      }

      public int size() {
         return this.builder.getCount();
      }
   }
}
