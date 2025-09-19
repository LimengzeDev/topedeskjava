package com.tpln.view.widget.note;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0003\u0011\u0012\u0013B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0005J5\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00012\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000e\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/tpln/view/widget/note/SynObserver;", "", "()V", "map", "", "Lcom/tpln/view/widget/note/SynObserver$OnSynController;", "registerSynController", "", "type", "controller", "synEvent", "action", "", "o", "", "(ILjava/lang/Object;[Ljava/lang/Object;)V", "unRegisterSynController", "Companion", "Holder", "OnSynController", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SynObserver {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Map<Object, OnSynController> map = (Map)(new ConcurrentHashMap());

   public final void registerSynController(Object var1, OnSynController var2) {
      Intrinsics.checkNotNullParameter(var1, "type");
      this.map.put(var1, var2);
   }

   public final void synEvent(int var1, Object var2, Object... var3) {
      Intrinsics.checkNotNullParameter(var3, "type");
      int var6 = var3.length;
      int var4 = 0;
      int var5 = 0;
      if (var6 > 0) {
         var6 = var3.length;

         for(var4 = var5; var4 < var6; ++var4) {
            Object var7 = var3[var4];
            if (this.map.containsKey(var7)) {
               var7 = this.map.get(var7);
               Intrinsics.checkNotNull(var7);
               ((OnSynController)var7).synEvent(var1, var2);
            }
         }
      } else {
         for(var5 = this.map.size(); var4 < var5; ++var4) {
            Object var8 = this.map.get(var4);
            Intrinsics.checkNotNull(var8);
            ((OnSynController)var8).synEvent(var1, var2);
         }
      }

   }

   public final void unRegisterSynController(Object var1) {
      if (this.map.containsKey(var1)) {
         TypeIntrinsics.asMutableMap(this.map).remove(var1);
      }

   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
      d2 = {"Lcom/tpln/view/widget/note/SynObserver$Companion;", "", "()V", "instance", "Lcom/tpln/view/widget/note/SynObserver;", "getInstance", "()Lcom/tpln/view/widget/note/SynObserver;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final SynObserver getInstance() {
         return SynObserver.Holder.INSTANCE.getInstance();
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"},
      d2 = {"Lcom/tpln/view/widget/note/SynObserver$Holder;", "", "()V", "instance", "Lcom/tpln/view/widget/note/SynObserver;", "getInstance", "()Lcom/tpln/view/widget/note/SynObserver;", "setInstance", "(Lcom/tpln/view/widget/note/SynObserver;)V", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class Holder {
      public static final Holder INSTANCE = new Holder();
      private static SynObserver instance = new SynObserver();

      public final SynObserver getInstance() {
         return instance;
      }

      public final void setInstance(SynObserver var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         instance = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H&¨\u0006\u0007"},
      d2 = {"Lcom/tpln/view/widget/note/SynObserver$OnSynController;", "", "synEvent", "", "action", "", "o", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnSynController {
      void synEvent(int var1, Object var2);
   }
}
