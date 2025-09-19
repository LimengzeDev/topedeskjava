package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultHttp2SettingsFrame implements Http2SettingsFrame {
   private final Http2Settings settings;

   public DefaultHttp2SettingsFrame(Http2Settings var1) {
      this.settings = (Http2Settings)ObjectUtil.checkNotNull(var1, "settings");
   }

   public String name() {
      return "SETTINGS";
   }

   public Http2Settings settings() {
      return this.settings;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(settings=");
      var1.append(this.settings);
      var1.append(')');
      return var1.toString();
   }
}
