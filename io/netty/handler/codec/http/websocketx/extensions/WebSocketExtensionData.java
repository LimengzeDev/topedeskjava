package io.netty.handler.codec.http.websocketx.extensions;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;

public final class WebSocketExtensionData {
   private final String name;
   private final Map<String, String> parameters;

   public WebSocketExtensionData(String var1, Map<String, String> var2) {
      Objects.requireNonNull(var1, "name");
      Objects.requireNonNull(var2, "parameters");
      this.name = var1;
      this.parameters = Collections.unmodifiableMap(var2);
   }

   public String name() {
      return this.name;
   }

   public Map<String, String> parameters() {
      return this.parameters;
   }
}
