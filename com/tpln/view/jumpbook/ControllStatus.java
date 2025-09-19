package com.tpln.view.jumpbook;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"},
   d2 = {"Lcom/tpln/view/jumpbook/ControllStatus;", "", "()V", "CanRead", "Controll", "OffShelf", "Lcom/tpln/view/jumpbook/ControllStatus$CanRead;", "Lcom/tpln/view/jumpbook/ControllStatus$Controll;", "Lcom/tpln/view/jumpbook/ControllStatus$OffShelf;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class ControllStatus {
   private ControllStatus() {
   }

   // $FF: synthetic method
   public ControllStatus(DefaultConstructorMarker var1) {
      this();
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
      d2 = {"Lcom/tpln/view/jumpbook/ControllStatus$CanRead;", "Lcom/tpln/view/jumpbook/ControllStatus;", "()V", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class CanRead extends ControllStatus {
      public static final CanRead INSTANCE = new CanRead();

      private CanRead() {
         super((DefaultConstructorMarker)null);
      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
      d2 = {"Lcom/tpln/view/jumpbook/ControllStatus$Controll;", "Lcom/tpln/view/jumpbook/ControllStatus;", "()V", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Controll extends ControllStatus {
      public static final Controll INSTANCE = new Controll();

      private Controll() {
         super((DefaultConstructorMarker)null);
      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
      d2 = {"Lcom/tpln/view/jumpbook/ControllStatus$OffShelf;", "Lcom/tpln/view/jumpbook/ControllStatus;", "()V", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class OffShelf extends ControllStatus {
      public static final OffShelf INSTANCE = new OffShelf();

      private OffShelf() {
         super((DefaultConstructorMarker)null);
      }
   }
}
