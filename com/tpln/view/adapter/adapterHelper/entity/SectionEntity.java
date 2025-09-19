package com.tpln.view.adapter.adapterHelper.entity;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/entity/SectionEntity;", "Lcom/tpln/view/adapter/adapterHelper/entity/MultiItemEntity;", "isHeader", "", "()Z", "itemType", "", "getItemType", "()I", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface SectionEntity extends MultiItemEntity {
   Companion Companion = SectionEntity.Companion.$$INSTANCE;
   int HEADER_TYPE = -99;
   int NORMAL_TYPE = -100;

   int getItemType();

   boolean isHeader();

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"},
      d2 = {"Lcom/tpln/view/adapter/adapterHelper/entity/SectionEntity$Companion;", "", "()V", "HEADER_TYPE", "", "NORMAL_TYPE", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();
      public static final int HEADER_TYPE = -99;
      public static final int NORMAL_TYPE = -100;

      private Companion() {
      }
   }

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      public static int getItemType(SectionEntity var0) {
         byte var1;
         if (var0.isHeader()) {
            var1 = -99;
         } else {
            var1 = -100;
         }

         return var1;
      }
   }
}
