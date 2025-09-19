package io.netty.handler.codec.http2;

public interface StreamByteDistributor {
   boolean distribute(int var1, Writer var2) throws Http2Exception;

   void updateDependencyTree(int var1, int var2, short var3, boolean var4);

   void updateStreamableBytes(StreamState var1);

   public interface StreamState {
      boolean hasFrame();

      long pendingBytes();

      Http2Stream stream();

      int windowSize();
   }

   public interface Writer {
      void write(Http2Stream var1, int var2);
   }
}
