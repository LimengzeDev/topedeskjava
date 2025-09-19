package com.tpln.netty.util;

import android.util.Log;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.LDBus;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.ByteString;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0012J(\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u001f"},
   d2 = {"Lcom/tpln/netty/util/NetUti;", "", "()V", "connectHead", "", "connectMsg", "connectPing", "needSendLogByLDbus", "", "getNeedSendLogByLDbus", "()Z", "setNeedSendLogByLDbus", "(Z)V", "byteBit", "", "b", "", "getAppId", "", "nettLog", "msg", "packMsg", "type", "Lcom/tpln/netty/util/MsgType;", "messageSource", "", "messageDest", "unPackHeaders", "headArr", "unPackMsg", "resp", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NetUti {
   public static final NetUti INSTANCE = new NetUti();
   private static final byte[] connectHead = new byte[]{1, 9, 1, 1, 1};
   private static final byte[] connectMsg = new byte[]{3, 9, 1, 1, 3};
   private static final byte[] connectPing = new byte[]{5, 9, 1, 1, 3};
   private static boolean needSendLogByLDbus;

   private NetUti() {
   }

   // $FF: synthetic method
   public static byte[] packMsg$default(NetUti var0, byte[] var1, MsgType var2, int var3, int var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = 1;
      }

      return var0.packMsg(var1, var2, var3, var4);
   }

   public final void byteBit(byte var1) {
      System.out.println(var1 >> 7 & 1);
      StringBuffer var3 = new StringBuffer();

      for(int var2 = 0; var2 < 8; ++var2) {
         var3.append(var1 >> var2 & 1);
      }

      var3 = var3.reverse();
      System.out.println(var3);
   }

   public final String getAppId() {
      int var1 = AppManagerKt.getMetaDataByInt("APP_ID");
      String var2;
      if (var1 == 0) {
         var2 = "2";
      } else {
         var2 = StringsKt.trim((CharSequence)String.valueOf(var1)).toString();
      }

      return var2;
   }

   public final boolean getNeedSendLogByLDbus() {
      return needSendLogByLDbus;
   }

   public final void nettLog(String var1) {
      Intrinsics.checkNotNullParameter(var1, "msg");
      Log.e("netty", var1);
      if (needSendLogByLDbus) {
         LDBus var3 = LDBus.INSTANCE;
         StringBuilder var2 = new StringBuilder();
         var2.append(DateUtil.INSTANCE.format24Time(System.currentTimeMillis()));
         var2.append(' ');
         var2.append(var1);
         var3.sendSpecial("netty-log", var2.toString());
      }

   }

   public final byte[] packMsg(byte[] var1, MsgType var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "msg");
      Intrinsics.checkNotNullParameter(var2, "type");
      String var13 = TPSKV.INSTANCE.getImei();
      int var5 = ((CharSequence)var13).length();
      boolean var6 = false;
      boolean var19;
      if (var5 == 0) {
         var19 = true;
      } else {
         var19 = false;
      }

      String var14 = "-1";
      if (var19) {
         var13 = "-1";
      }

      String var15 = TPSKV.INSTANCE.getStudentId();
      var19 = var6;
      if (((CharSequence)var15).length() == 0) {
         var19 = true;
      }

      if (!var19) {
         var14 = var15;
      }

      Long var20 = StringsKt.toLongOrNull(var13);
      long var9 = -1L;
      long var7;
      if (var20 != null) {
         var7 = var20;
      } else {
         var7 = -1L;
      }

      var20 = StringsKt.toLongOrNull(var14);
      if (var20 != null) {
         var9 = var20;
      }

      var5 = NetUti.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
      byte[] var18;
      if (var5 != 1) {
         if (var5 != 2) {
            if (var5 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var18 = connectMsg;
         } else {
            var18 = connectPing;
         }
      } else {
         var18 = connectHead;
      }

      var18[1] = (byte)var3;
      var18[2] = (byte)var4;
      NetUti var21 = INSTANCE;
      StringBuilder var22 = new StringBuilder();
      var22.append("当前messageSource = ");
      var22.append(var18[1]);
      var21.nettLog(var22.toString());
      var22 = new StringBuilder();
      var22.append("当前messageDest = ");
      var22.append(var18[2]);
      var21.nettLog(var22.toString());
      long var11 = System.currentTimeMillis();
      byte[] var16 = ByteBuffer.allocate(4).putInt(var1.length + 29).array();
      byte[] var25 = ByteBuffer.allocate(8).putLong(var11).array();
      byte[] var17 = ByteBuffer.allocate(8).putLong(var7).array();
      byte[] var24 = ByteBuffer.allocate(8).putLong(var9).array();
      ByteArrayOutputStream var23 = new ByteArrayOutputStream();
      var23.write(var16);
      var23.write(var18);
      var23.write(var25);
      var23.write(var17);
      var23.write(var24);
      var23.write(var1);
      var1 = var23.toByteArray();
      var23.close();
      Intrinsics.checkNotNullExpressionValue(var1, "res");
      return var1;
   }

   public final void setNeedSendLogByLDbus(boolean var1) {
      needSendLogByLDbus = var1;
   }

   public final void unPackHeaders(byte[] var1) {
      Intrinsics.checkNotNullParameter(var1, "headArr");
      if (var1.length == 33) {
         ByteBuffer var15 = ByteBuffer.wrap(var1);
         int var4 = var15.getInt();
         byte var7 = var15.get();
         byte var5 = var15.get();
         byte var6 = var15.get();
         byte var3 = var15.get();
         byte var2 = var15.get();
         long var8 = var15.getLong();
         long var10 = var15.getLong();
         long var12 = var15.getLong();
         NetUti var14 = INSTANCE;
         StringBuilder var16 = new StringBuilder();
         var16.append("解包结果：总长=");
         var16.append(var4);
         var16.append(" h1=");
         var16.append(var7);
         var16.append(" h=");
         var16.append(var5);
         var16.append(" h3=");
         var16.append(var6);
         var16.append(" h4=");
         var16.append(var3);
         var16.append(" h5=");
         var16.append(var2);
         var16.append(" time=");
         var16.append(var8);
         var16.append(" deviceId=");
         var16.append(var10);
         var16.append(" userId = ");
         var16.append(var12);
         var14.nettLog(var16.toString());
      }
   }

   public final void unPackMsg(byte[] var1) {
      Intrinsics.checkNotNullParameter(var1, "resp");
      ByteBuffer var2 = ByteBuffer.wrap(var1);
      var2.getInt();
      var2.get();
      var2.get();
      var2.get();
      var2.get();
      var2.get();
      var2.getLong();
      var2.getLong();
      var2.getLong();
      ByteString.Companion var3 = ByteString.Companion;
      Intrinsics.checkNotNullExpressionValue(var2, "buffer");
      var3.of(var2).utf8();
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[MsgType.values().length];
         var0[MsgType.TYPE_CONNECT.ordinal()] = 1;
         var0[MsgType.TYPE_PING.ordinal()] = 2;
         var0[MsgType.TYPE_MSG.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
