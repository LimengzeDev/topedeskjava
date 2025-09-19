package com.tpln.msgpush.db;

import com.tpln.msgpush.dao.MsgDisturbDao;
import com.tpln.msgpush.dao.MsgPushItemDao;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"},
   d2 = {"Lcom/tpln/msgpush/db/MsgPushDbHelper;", "", "()V", "disturbDao", "Lcom/tpln/msgpush/dao/MsgDisturbDao;", "getDisturbDao", "()Lcom/tpln/msgpush/dao/MsgDisturbDao;", "disturbDao$delegate", "Lkotlin/Lazy;", "msgPushItemDao", "Lcom/tpln/msgpush/dao/MsgPushItemDao;", "getMsgPushItemDao", "()Lcom/tpln/msgpush/dao/MsgPushItemDao;", "msgPushItemDao$delegate", "Companion", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MsgPushDbHelper {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Lazy<MsgPushDbHelper> helper$delegate;
   public static final String name = "tpln_msg_push";
   private final Lazy disturbDao$delegate;
   private final Lazy msgPushItemDao$delegate;

   static {
      helper$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   public MsgPushDbHelper() {
      this.msgPushItemDao$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      this.disturbDao$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   public final MsgDisturbDao getDisturbDao() {
      return (MsgDisturbDao)this.disturbDao$delegate.getValue();
   }

   public final MsgPushItemDao getMsgPushItemDao() {
      return (MsgPushItemDao)this.msgPushItemDao$delegate.getValue();
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lcom/tpln/msgpush/db/MsgPushDbHelper$Companion;", "", "()V", "helper", "Lcom/tpln/msgpush/db/MsgPushDbHelper;", "getHelper", "()Lcom/tpln/msgpush/db/MsgPushDbHelper;", "helper$delegate", "Lkotlin/Lazy;", "name", "", "msgpush_release"},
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

      public final MsgPushDbHelper getHelper() {
         return (MsgPushDbHelper)MsgPushDbHelper.helper$delegate.getValue();
      }
   }
}
