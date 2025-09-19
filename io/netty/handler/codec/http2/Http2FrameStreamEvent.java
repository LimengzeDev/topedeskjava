package io.netty.handler.codec.http2;

public final class Http2FrameStreamEvent {
   private final Http2FrameStream stream;
   private final Type type;

   private Http2FrameStreamEvent(Http2FrameStream var1, Type var2) {
      this.stream = var1;
      this.type = var2;
   }

   static Http2FrameStreamEvent stateChanged(Http2FrameStream var0) {
      return new Http2FrameStreamEvent(var0, Http2FrameStreamEvent.Type.State);
   }

   static Http2FrameStreamEvent writabilityChanged(Http2FrameStream var0) {
      return new Http2FrameStreamEvent(var0, Http2FrameStreamEvent.Type.Writability);
   }

   public Http2FrameStream stream() {
      return this.stream;
   }

   public Type type() {
      return this.type;
   }

   static enum Type {
      private static final Type[] $VALUES;
      State,
      Writability;

      static {
         Type var1 = new Type("State", 0);
         State = var1;
         Type var0 = new Type("Writability", 1);
         Writability = var0;
         $VALUES = new Type[]{var1, var0};
      }
   }
}
