package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import java.util.Map;

public class DefaultSpdyHeadersFrame extends DefaultSpdyStreamFrame implements SpdyHeadersFrame {
   private final SpdyHeaders headers;
   private boolean invalid;
   private boolean truncated;

   public DefaultSpdyHeadersFrame(int var1) {
      this(var1, true);
   }

   public DefaultSpdyHeadersFrame(int var1, boolean var2) {
      super(var1);
      this.headers = new DefaultSpdyHeaders(var2);
   }

   protected void appendHeaders(StringBuilder var1) {
      Iterator var2 = this.headers().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         var1.append("    ");
         var1.append((CharSequence)var3.getKey());
         var1.append(": ");
         var1.append((CharSequence)var3.getValue());
         var1.append(StringUtil.NEWLINE);
      }

   }

   public SpdyHeaders headers() {
      return this.headers;
   }

   public boolean isInvalid() {
      return this.invalid;
   }

   public boolean isTruncated() {
      return this.truncated;
   }

   public SpdyHeadersFrame setInvalid() {
      this.invalid = true;
      return this;
   }

   public SpdyHeadersFrame setLast(boolean var1) {
      super.setLast(var1);
      return this;
   }

   public SpdyHeadersFrame setStreamId(int var1) {
      super.setStreamId(var1);
      return this;
   }

   public SpdyHeadersFrame setTruncated() {
      this.truncated = true;
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(last: ");
      var1.append(this.isLast());
      var1.append(')');
      var1.append(StringUtil.NEWLINE);
      var1.append("--> Stream-ID = ");
      var1.append(this.streamId());
      var1.append(StringUtil.NEWLINE);
      var1.append("--> Headers:");
      var1.append(StringUtil.NEWLINE);
      this.appendHeaders(var1);
      var1.setLength(var1.length() - StringUtil.NEWLINE.length());
      return var1.toString();
   }
}
