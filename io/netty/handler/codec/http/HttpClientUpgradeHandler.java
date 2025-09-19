package io.netty.handler.codec.http;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.util.AsciiString;
import io.netty.util.ReferenceCountUtil;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

public class HttpClientUpgradeHandler extends HttpObjectAggregator implements ChannelOutboundHandler {
   static final boolean $assertionsDisabled = false;
   private final SourceCodec sourceCodec;
   private final UpgradeCodec upgradeCodec;
   private boolean upgradeRequested;

   public HttpClientUpgradeHandler(SourceCodec var1, UpgradeCodec var2, int var3) {
      super(var3);
      Objects.requireNonNull(var1, "sourceCodec");
      Objects.requireNonNull(var2, "upgradeCodec");
      this.sourceCodec = var1;
      this.upgradeCodec = var2;
   }

   private static void removeThisHandler(ChannelHandlerContext var0) {
      var0.pipeline().remove(var0.name());
   }

   private void setUpgradeRequestHeaders(ChannelHandlerContext var1, HttpRequest var2) {
      var2.headers().set((CharSequence)HttpHeaderNames.UPGRADE, (Object)this.upgradeCodec.protocol());
      LinkedHashSet var3 = new LinkedHashSet(2);
      var3.addAll(this.upgradeCodec.setUpgradeHeaders(var1, var2));
      StringBuilder var4 = new StringBuilder();
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         var4.append((CharSequence)var5.next());
         var4.append(',');
      }

      var4.append(HttpHeaderValues.UPGRADE);
      var2.headers().add((CharSequence)HttpHeaderNames.CONNECTION, (Object)var4.toString());
   }

   public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
      var1.bind(var2, var3);
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.close(var2);
   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      var1.connect(var2, var3, var4);
   }

   protected void decode(ChannelHandlerContext var1, HttpObject var2, List<Object> var3) throws Exception {
      String var5 = null;
      FullHttpResponse var4 = var5;

      FullHttpResponse var1063;
      label7763: {
         Throwable var10000;
         label7768: {
            boolean var10001;
            label7769: {
               try {
                  if (!this.upgradeRequested) {
                     break label7769;
                  }
               } catch (Throwable var1062) {
                  var10000 = var1062;
                  var10001 = false;
                  break label7768;
               }

               var4 = var5;

               label7770: {
                  try {
                     if (!(var2 instanceof HttpResponse)) {
                        break label7770;
                     }
                  } catch (Throwable var1061) {
                     var10000 = var1061;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var5;

                  HttpResponse var6;
                  try {
                     var6 = (HttpResponse)var2;
                  } catch (Throwable var1054) {
                     var10000 = var1054;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var5;

                  try {
                     if (HttpResponseStatus.SWITCHING_PROTOCOLS.equals(var6.status())) {
                        break label7770;
                     }
                  } catch (Throwable var1060) {
                     var10000 = var1060;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var5;

                  try {
                     var1.fireUserEventTriggered(HttpClientUpgradeHandler.UpgradeEvent.UPGRADE_REJECTED);
                  } catch (Throwable var1037) {
                     var10000 = var1037;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var5;

                  try {
                     removeThisHandler(var1);
                  } catch (Throwable var1036) {
                     var10000 = var1036;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var5;

                  try {
                     var1.fireChannelRead(var2);
                     return;
                  } catch (Throwable var1032) {
                     var10000 = var1032;
                     var10001 = false;
                     break label7768;
                  }
               }

               var4 = var5;

               label7771: {
                  label7772: {
                     try {
                        if (var2 instanceof FullHttpResponse) {
                           break label7772;
                        }
                     } catch (Throwable var1059) {
                        var10000 = var1059;
                        var10001 = false;
                        break label7768;
                     }

                     var4 = var5;

                     try {
                        super.decode(var1, var2, (List)var3);
                     } catch (Throwable var1053) {
                        var10000 = var1053;
                        var10001 = false;
                        break label7768;
                     }

                     var4 = var5;

                     try {
                        if (((List)var3).isEmpty()) {
                           return;
                        }
                     } catch (Throwable var1058) {
                        var10000 = var1058;
                        var10001 = false;
                        break label7768;
                     }

                     var4 = var5;

                     try {
                        var1063 = (FullHttpResponse)((List)var3).get(0);
                        break label7771;
                     } catch (Throwable var1052) {
                        var10000 = var1052;
                        var10001 = false;
                        break label7768;
                     }
                  }

                  var4 = var5;

                  try {
                     var1063 = (FullHttpResponse)var2;
                  } catch (Throwable var1051) {
                     var10000 = var1051;
                     var10001 = false;
                     break label7768;
                  }

                  try {
                     var1063.retain();
                     ((List)var3).add(var1063);
                  } finally {
                     break label7763;
                  }
               }

               var4 = var1063;

               try {
                  var5 = var1063.headers().get((CharSequence)HttpHeaderNames.UPGRADE);
               } catch (Throwable var1050) {
                  var10000 = var1050;
                  var10001 = false;
                  break label7768;
               }

               label7773: {
                  if (var5 != null) {
                     var4 = var1063;

                     try {
                        if (!AsciiString.contentEqualsIgnoreCase(this.upgradeCodec.protocol(), var5)) {
                           break label7773;
                        }
                     } catch (Throwable var1057) {
                        var10000 = var1057;
                        var10001 = false;
                        break label7768;
                     }
                  }

                  var4 = var1063;

                  try {
                     this.sourceCodec.prepareUpgradeFrom(var1);
                  } catch (Throwable var1049) {
                     var10000 = var1049;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var1063;

                  try {
                     this.upgradeCodec.upgradeTo(var1, var1063);
                  } catch (Throwable var1048) {
                     var10000 = var1048;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var1063;

                  try {
                     var1.fireUserEventTriggered(HttpClientUpgradeHandler.UpgradeEvent.UPGRADE_SUCCESSFUL);
                  } catch (Throwable var1047) {
                     var10000 = var1047;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var1063;

                  try {
                     this.sourceCodec.upgradeFrom(var1);
                  } catch (Throwable var1046) {
                     var10000 = var1046;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var1063;

                  try {
                     var1063.release();
                  } catch (Throwable var1045) {
                     var10000 = var1045;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var1063;

                  try {
                     ((List)var3).clear();
                  } catch (Throwable var1044) {
                     var10000 = var1044;
                     var10001 = false;
                     break label7768;
                  }

                  var4 = var1063;

                  try {
                     removeThisHandler(var1);
                     return;
                  } catch (Throwable var1034) {
                     var10000 = var1034;
                     var10001 = false;
                     break label7768;
                  }
               }

               var4 = var1063;

               IllegalStateException var1066;
               try {
                  var1066 = new IllegalStateException;
               } catch (Throwable var1043) {
                  var10000 = var1043;
                  var10001 = false;
                  break label7768;
               }

               var4 = var1063;

               StringBuilder var1065;
               try {
                  var1065 = new StringBuilder;
               } catch (Throwable var1042) {
                  var10000 = var1042;
                  var10001 = false;
                  break label7768;
               }

               var4 = var1063;

               try {
                  var1065.<init>();
               } catch (Throwable var1041) {
                  var10000 = var1041;
                  var10001 = false;
                  break label7768;
               }

               var4 = var1063;

               try {
                  var1065.append("Switching Protocols response with unexpected UPGRADE protocol: ");
               } catch (Throwable var1040) {
                  var10000 = var1040;
                  var10001 = false;
                  break label7768;
               }

               var4 = var1063;

               try {
                  var1065.append(var5);
               } catch (Throwable var1039) {
                  var10000 = var1039;
                  var10001 = false;
                  break label7768;
               }

               var4 = var1063;

               try {
                  var1066.<init>(var1065.toString());
               } catch (Throwable var1038) {
                  var10000 = var1038;
                  var10001 = false;
                  break label7768;
               }

               var4 = var1063;

               try {
                  throw var1066;
               } catch (Throwable var1031) {
                  var10000 = var1031;
                  var10001 = false;
                  break label7768;
               }
            }

            var4 = var5;

            IllegalStateException var1064;
            try {
               var1064 = new IllegalStateException;
            } catch (Throwable var1056) {
               var10000 = var1056;
               var10001 = false;
               break label7768;
            }

            var4 = var5;

            try {
               var1064.<init>("Read HTTP response without requesting protocol switch");
            } catch (Throwable var1055) {
               var10000 = var1055;
               var10001 = false;
               break label7768;
            }

            var4 = var5;

            label7652:
            try {
               throw var1064;
            } catch (Throwable var1033) {
               var10000 = var1033;
               var10001 = false;
               break label7652;
            }
         }

         var3 = var10000;
         var1063 = var4;
      }

      ReferenceCountUtil.release(var1063);
      var1.fireExceptionCaught((Throwable)var3);
      removeThisHandler(var1);
   }

   public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.deregister(var2);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.disconnect(var2);
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      var1.flush();
   }

   public void read(ChannelHandlerContext var1) throws Exception {
      var1.read();
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (!(var2 instanceof HttpRequest)) {
         var1.write(var2, var3);
      } else if (this.upgradeRequested) {
         var3.setFailure(new IllegalStateException("Attempting to write HTTP request with upgrade in progress"));
      } else {
         this.upgradeRequested = true;
         this.setUpgradeRequestHeaders(var1, (HttpRequest)var2);
         var1.write(var2, var3);
         var1.fireUserEventTriggered(HttpClientUpgradeHandler.UpgradeEvent.UPGRADE_ISSUED);
      }
   }

   public interface SourceCodec {
      void prepareUpgradeFrom(ChannelHandlerContext var1);

      void upgradeFrom(ChannelHandlerContext var1);
   }

   public interface UpgradeCodec {
      CharSequence protocol();

      Collection<CharSequence> setUpgradeHeaders(ChannelHandlerContext var1, HttpRequest var2);

      void upgradeTo(ChannelHandlerContext var1, FullHttpResponse var2) throws Exception;
   }

   public static enum UpgradeEvent {
      private static final UpgradeEvent[] $VALUES;
      UPGRADE_ISSUED,
      UPGRADE_REJECTED,
      UPGRADE_SUCCESSFUL;

      static {
         UpgradeEvent var2 = new UpgradeEvent("UPGRADE_ISSUED", 0);
         UPGRADE_ISSUED = var2;
         UpgradeEvent var0 = new UpgradeEvent("UPGRADE_SUCCESSFUL", 1);
         UPGRADE_SUCCESSFUL = var0;
         UpgradeEvent var1 = new UpgradeEvent("UPGRADE_REJECTED", 2);
         UPGRADE_REJECTED = var1;
         $VALUES = new UpgradeEvent[]{var2, var0, var1};
      }
   }
}
