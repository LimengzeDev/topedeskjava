package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.List;

public final class ApplicationProtocolConfig {
   public static final ApplicationProtocolConfig DISABLED = new ApplicationProtocolConfig();
   private final Protocol protocol;
   private final SelectedListenerFailureBehavior selectedBehavior;
   private final SelectorFailureBehavior selectorBehavior;
   private final List<String> supportedProtocols;

   private ApplicationProtocolConfig() {
      this.supportedProtocols = Collections.emptyList();
      this.protocol = ApplicationProtocolConfig.Protocol.NONE;
      this.selectorBehavior = ApplicationProtocolConfig.SelectorFailureBehavior.CHOOSE_MY_LAST_PROTOCOL;
      this.selectedBehavior = ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT;
   }

   public ApplicationProtocolConfig(Protocol var1, SelectorFailureBehavior var2, SelectedListenerFailureBehavior var3, Iterable<String> var4) {
      this(var1, var2, var3, ApplicationProtocolUtil.toList(var4));
   }

   private ApplicationProtocolConfig(Protocol var1, SelectorFailureBehavior var2, SelectedListenerFailureBehavior var3, List<String> var4) {
      this.supportedProtocols = Collections.unmodifiableList((List)ObjectUtil.checkNotNull(var4, "supportedProtocols"));
      this.protocol = (Protocol)ObjectUtil.checkNotNull(var1, "protocol");
      this.selectorBehavior = (SelectorFailureBehavior)ObjectUtil.checkNotNull(var2, "selectorBehavior");
      this.selectedBehavior = (SelectedListenerFailureBehavior)ObjectUtil.checkNotNull(var3, "selectedBehavior");
      if (var1 != ApplicationProtocolConfig.Protocol.NONE) {
         if (var4.isEmpty()) {
            throw new IllegalArgumentException("supportedProtocols must be not empty");
         }
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("protocol (");
         var5.append(ApplicationProtocolConfig.Protocol.NONE);
         var5.append(") must not be ");
         var5.append(ApplicationProtocolConfig.Protocol.NONE);
         var5.append('.');
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public ApplicationProtocolConfig(Protocol var1, SelectorFailureBehavior var2, SelectedListenerFailureBehavior var3, String... var4) {
      this(var1, var2, var3, ApplicationProtocolUtil.toList(var4));
   }

   public Protocol protocol() {
      return this.protocol;
   }

   public SelectedListenerFailureBehavior selectedListenerFailureBehavior() {
      return this.selectedBehavior;
   }

   public SelectorFailureBehavior selectorFailureBehavior() {
      return this.selectorBehavior;
   }

   public List<String> supportedProtocols() {
      return this.supportedProtocols;
   }

   public static enum Protocol {
      private static final Protocol[] $VALUES;
      ALPN,
      NONE,
      NPN,
      NPN_AND_ALPN;

      static {
         Protocol var3 = new Protocol("NONE", 0);
         NONE = var3;
         Protocol var1 = new Protocol("NPN", 1);
         NPN = var1;
         Protocol var2 = new Protocol("ALPN", 2);
         ALPN = var2;
         Protocol var0 = new Protocol("NPN_AND_ALPN", 3);
         NPN_AND_ALPN = var0;
         $VALUES = new Protocol[]{var3, var1, var2, var0};
      }
   }

   public static enum SelectedListenerFailureBehavior {
      private static final SelectedListenerFailureBehavior[] $VALUES;
      ACCEPT,
      CHOOSE_MY_LAST_PROTOCOL,
      FATAL_ALERT;

      static {
         SelectedListenerFailureBehavior var1 = new SelectedListenerFailureBehavior("ACCEPT", 0);
         ACCEPT = var1;
         SelectedListenerFailureBehavior var2 = new SelectedListenerFailureBehavior("FATAL_ALERT", 1);
         FATAL_ALERT = var2;
         SelectedListenerFailureBehavior var0 = new SelectedListenerFailureBehavior("CHOOSE_MY_LAST_PROTOCOL", 2);
         CHOOSE_MY_LAST_PROTOCOL = var0;
         $VALUES = new SelectedListenerFailureBehavior[]{var1, var2, var0};
      }
   }

   public static enum SelectorFailureBehavior {
      private static final SelectorFailureBehavior[] $VALUES;
      CHOOSE_MY_LAST_PROTOCOL,
      FATAL_ALERT,
      NO_ADVERTISE;

      static {
         SelectorFailureBehavior var0 = new SelectorFailureBehavior("FATAL_ALERT", 0);
         FATAL_ALERT = var0;
         SelectorFailureBehavior var2 = new SelectorFailureBehavior("NO_ADVERTISE", 1);
         NO_ADVERTISE = var2;
         SelectorFailureBehavior var1 = new SelectorFailureBehavior("CHOOSE_MY_LAST_PROTOCOL", 2);
         CHOOSE_MY_LAST_PROTOCOL = var1;
         $VALUES = new SelectorFailureBehavior[]{var0, var2, var1};
      }
   }
}
