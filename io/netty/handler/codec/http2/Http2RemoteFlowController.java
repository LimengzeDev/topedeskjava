package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;

public interface Http2RemoteFlowController extends Http2FlowController {
   void addFlowControlled(Http2Stream var1, FlowControlled var2);

   ChannelHandlerContext channelHandlerContext();

   void channelWritabilityChanged() throws Http2Exception;

   boolean hasFlowControlled(Http2Stream var1);

   boolean isWritable(Http2Stream var1);

   void listener(Listener var1);

   void updateDependencyTree(int var1, int var2, short var3, boolean var4);

   void writePendingBytes() throws Http2Exception;

   public interface FlowControlled {
      void error(ChannelHandlerContext var1, Throwable var2);

      boolean merge(ChannelHandlerContext var1, FlowControlled var2);

      int size();

      void write(ChannelHandlerContext var1, int var2);

      void writeComplete();
   }

   public interface Listener {
      void writabilityChanged(Http2Stream var1);
   }
}
