package io.netty.handler.codec.rtsp;

import io.netty.handler.codec.http.HttpVersion;
import java.util.Objects;

public final class RtspVersions {
   public static final HttpVersion RTSP_1_0 = new HttpVersion("RTSP", 1, 0, true);

   private RtspVersions() {
   }

   public static HttpVersion valueOf(String var0) {
      Objects.requireNonNull(var0, "text");
      var0 = var0.trim().toUpperCase();
      return "RTSP/1.0".equals(var0) ? RTSP_1_0 : new HttpVersion(var0, true);
   }
}
