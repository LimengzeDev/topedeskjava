package com.tpln.mvvm.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"},
   d2 = {"Lcom/tpln/mvvm/bean/PageState;", "", "()V", "LoadMore", "Refresh", "Start", "Lcom/tpln/mvvm/bean/PageState$Start;", "Lcom/tpln/mvvm/bean/PageState$Refresh;", "Lcom/tpln/mvvm/bean/PageState$LoadMore;", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class PageState {
   private PageState() {
   }

   // $FF: synthetic method
   public PageState(DefaultConstructorMarker var1) {
      this();
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
      d2 = {"Lcom/tpln/mvvm/bean/PageState$LoadMore;", "Lcom/tpln/mvvm/bean/PageState;", "()V", "mvvm_release"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class LoadMore extends PageState {
      public static final LoadMore INSTANCE = new LoadMore();

      private LoadMore() {
         super((DefaultConstructorMarker)null);
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
      d2 = {"Lcom/tpln/mvvm/bean/PageState$Refresh;", "Lcom/tpln/mvvm/bean/PageState;", "()V", "mvvm_release"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Refresh extends PageState {
      public static final Refresh INSTANCE = new Refresh();

      private Refresh() {
         super((DefaultConstructorMarker)null);
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
      d2 = {"Lcom/tpln/mvvm/bean/PageState$Start;", "Lcom/tpln/mvvm/bean/PageState;", "()V", "mvvm_release"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Start extends PageState {
      public static final Start INSTANCE = new Start();

      private Start() {
         super((DefaultConstructorMarker)null);
      }
   }
}
