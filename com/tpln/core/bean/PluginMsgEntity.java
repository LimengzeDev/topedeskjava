package com.tpln.core.bean;

import com.tpln.core.utils.LDBus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000b"},
   d2 = {"Lcom/tpln/core/bean/PluginMsgEntity;", "", "key", "", "params", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getParams", "sendHostEvent", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class PluginMsgEntity {
   private final String key;
   private final String params;

   public PluginMsgEntity(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Intrinsics.checkNotNullParameter(var2, "params");
      super();
      this.key = var1;
      this.params = var2;
   }

   private final void sendHostEvent() {
      LDBus.INSTANCE.sendSpecial(this.key, this);
   }

   public final String getKey() {
      return this.key;
   }

   public final String getParams() {
      return this.params;
   }
}
