package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;

public class DefaultSpdySynStreamFrame extends DefaultSpdyHeadersFrame implements SpdySynStreamFrame {
   private int associatedStreamId;
   private byte priority;
   private boolean unidirectional;

   public DefaultSpdySynStreamFrame(int var1, int var2, byte var3) {
      this(var1, var2, var3, true);
   }

   public DefaultSpdySynStreamFrame(int var1, int var2, byte var3, boolean var4) {
      super(var1, var4);
      this.setAssociatedStreamId(var2);
      this.setPriority(var3);
   }

   public int associatedStreamId() {
      return this.associatedStreamId;
   }

   public boolean isUnidirectional() {
      return this.unidirectional;
   }

   public byte priority() {
      return this.priority;
   }

   public SpdySynStreamFrame setAssociatedStreamId(int var1) {
      if (var1 >= 0) {
         this.associatedStreamId = var1;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Associated-To-Stream-ID cannot be negative: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public SpdySynStreamFrame setInvalid() {
      super.setInvalid();
      return this;
   }

   public SpdySynStreamFrame setLast(boolean var1) {
      super.setLast(var1);
      return this;
   }

   public SpdySynStreamFrame setPriority(byte var1) {
      if (var1 >= 0 && var1 <= 7) {
         this.priority = var1;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Priority must be between 0 and 7 inclusive: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public SpdySynStreamFrame setStreamId(int var1) {
      super.setStreamId(var1);
      return this;
   }

   public SpdySynStreamFrame setUnidirectional(boolean var1) {
      this.unidirectional = var1;
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(last: ");
      var1.append(this.isLast());
      var1.append("; unidirectional: ");
      var1.append(this.isUnidirectional());
      var1.append(')');
      var1.append(StringUtil.NEWLINE);
      var1.append("--> Stream-ID = ");
      var1.append(this.streamId());
      var1.append(StringUtil.NEWLINE);
      if (this.associatedStreamId != 0) {
         var1.append("--> Associated-To-Stream-ID = ");
         var1.append(this.associatedStreamId());
         var1.append(StringUtil.NEWLINE);
      }

      var1.append("--> Priority = ");
      var1.append(this.priority());
      var1.append(StringUtil.NEWLINE);
      var1.append("--> Headers:");
      var1.append(StringUtil.NEWLINE);
      this.appendHeaders(var1);
      var1.setLength(var1.length() - StringUtil.NEWLINE.length());
      return var1.toString();
   }
}
