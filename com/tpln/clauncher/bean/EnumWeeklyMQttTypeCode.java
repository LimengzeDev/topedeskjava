package com.tpln.clauncher.bean;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"},
   d2 = {"Lcom/tpln/clauncher/bean/EnumWeeklyMQttTypeCode;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NOTIFY_CREATE", "NOTIFY_TOMORROW_START", "NOTIFY_TODAY_END", "NOTIFY_LAST_NO_END", "NOTIFY_TEACHER_COMMENT", "NOTIFY_TEACHER_EDIT", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public enum EnumWeeklyMQttTypeCode {
   private static final EnumWeeklyMQttTypeCode[] $VALUES;
   public static final Companion Companion;
   NOTIFY_CREATE,
   NOTIFY_LAST_NO_END,
   NOTIFY_TEACHER_COMMENT,
   NOTIFY_TEACHER_EDIT,
   NOTIFY_TODAY_END,
   NOTIFY_TOMORROW_START;

   private static final Map<Integer, EnumWeeklyMQttTypeCode> map;
   private final int value;

   // $FF: synthetic method
   private static final EnumWeeklyMQttTypeCode[] $values() {
      return new EnumWeeklyMQttTypeCode[]{NOTIFY_CREATE, NOTIFY_TOMORROW_START, NOTIFY_TODAY_END, NOTIFY_LAST_NO_END, NOTIFY_TEACHER_COMMENT, NOTIFY_TEACHER_EDIT};
   }

   static {
      int var0 = 0;
      NOTIFY_CREATE = new EnumWeeklyMQttTypeCode("NOTIFY_CREATE", 0, 6001);
      NOTIFY_TOMORROW_START = new EnumWeeklyMQttTypeCode("NOTIFY_TOMORROW_START", 1, 6002);
      NOTIFY_TODAY_END = new EnumWeeklyMQttTypeCode("NOTIFY_TODAY_END", 2, 6003);
      NOTIFY_LAST_NO_END = new EnumWeeklyMQttTypeCode("NOTIFY_LAST_NO_END", 3, 6004);
      NOTIFY_TEACHER_COMMENT = new EnumWeeklyMQttTypeCode("NOTIFY_TEACHER_COMMENT", 4, 6005);
      NOTIFY_TEACHER_EDIT = new EnumWeeklyMQttTypeCode("NOTIFY_TEACHER_EDIT", 5, 6006);
      $VALUES = $values();
      Companion = new Companion((DefaultConstructorMarker)null);
      EnumWeeklyMQttTypeCode[] var4 = values();
      Map var2 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(var4.length), 16)));

      for(int var1 = var4.length; var0 < var1; ++var0) {
         EnumWeeklyMQttTypeCode var3 = var4[var0];
         var2.put(var3.value, var3);
      }

      map = var2;
   }

   private EnumWeeklyMQttTypeCode(int var3) {
      this.value = var3;
   }

   public final int getValue() {
      return this.value;
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
      d2 = {"Lcom/tpln/clauncher/bean/EnumWeeklyMQttTypeCode$Companion;", "", "()V", "map", "", "", "Lcom/tpln/clauncher/bean/EnumWeeklyMQttTypeCode;", "fromValue", "value", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final EnumWeeklyMQttTypeCode fromValue(int var1) {
         return (EnumWeeklyMQttTypeCode)EnumWeeklyMQttTypeCode.map.get(var1);
      }
   }
}
