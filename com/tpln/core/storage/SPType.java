package com.tpln.core.storage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"},
   d2 = {"Lcom/tpln/core/storage/SPType;", "", "key", "", "mode", "", "(Ljava/lang/String;ILjava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "getMode", "()I", "setMode", "(I)V", "SP_TYPE_USER", "DESKTOP", "SP_TYPE_DEVICE", "EM_LOGIN", "EM_DEFAULT", "CN_DEFAULT", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum SPType {
   private static final SPType[] $VALUES = $values();
   CN_DEFAULT("CN_DEFAULT", 0),
   DESKTOP("desktop", 2),
   EM_DEFAULT("EM_DEFAULT", 0),
   EM_LOGIN("EM_LOGIN", 2),
   SP_TYPE_DEVICE("SP_TYPE_DEVICE", 0),
   SP_TYPE_USER("SP_TYPE_USER", 2);

   private String key;
   private int mode;

   // $FF: synthetic method
   private static final SPType[] $values() {
      return new SPType[]{SP_TYPE_USER, DESKTOP, SP_TYPE_DEVICE, EM_LOGIN, EM_DEFAULT, CN_DEFAULT};
   }

   private SPType(String var3, int var4) {
      this.key = var3;
      this.mode = var4;
   }

   public final String getKey() {
      return this.key;
   }

   public final int getMode() {
      return this.mode;
   }

   public final void setKey(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.key = var1;
   }

   public final void setMode(int var1) {
      this.mode = var1;
   }
}
