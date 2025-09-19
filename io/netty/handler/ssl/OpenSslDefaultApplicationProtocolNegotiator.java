package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import java.util.List;

@Deprecated
public final class OpenSslDefaultApplicationProtocolNegotiator implements OpenSslApplicationProtocolNegotiator {
   private final ApplicationProtocolConfig config;

   public OpenSslDefaultApplicationProtocolNegotiator(ApplicationProtocolConfig var1) {
      this.config = (ApplicationProtocolConfig)ObjectUtil.checkNotNull(var1, "config");
   }

   public ApplicationProtocolConfig.Protocol protocol() {
      return this.config.protocol();
   }

   public List<String> protocols() {
      return this.config.supportedProtocols();
   }

   public ApplicationProtocolConfig.SelectedListenerFailureBehavior selectedListenerFailureBehavior() {
      return this.config.selectedListenerFailureBehavior();
   }

   public ApplicationProtocolConfig.SelectorFailureBehavior selectorFailureBehavior() {
      return this.config.selectorFailureBehavior();
   }
}
