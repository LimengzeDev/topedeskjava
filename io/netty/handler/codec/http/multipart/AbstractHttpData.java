package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelException;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.AbstractReferenceCounted;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;
import java.util.regex.Pattern;

public abstract class AbstractHttpData extends AbstractReferenceCounted implements HttpData {
   private static final Pattern REPLACE_PATTERN = Pattern.compile("[\\r\\t]");
   private static final Pattern STRIP_PATTERN = Pattern.compile("(?:^\\s+|\\s+$|\\n)");
   private Charset charset;
   private boolean completed;
   protected long definedSize;
   private long maxSize;
   private final String name;
   protected long size;

   protected AbstractHttpData(String var1, Charset var2, long var3) {
      this.charset = HttpConstants.DEFAULT_CHARSET;
      this.maxSize = -1L;
      Objects.requireNonNull(var1, "name");
      var1 = REPLACE_PATTERN.matcher(var1).replaceAll(" ");
      var1 = STRIP_PATTERN.matcher(var1).replaceAll("");
      if (!var1.isEmpty()) {
         this.name = var1;
         if (var2 != null) {
            this.setCharset(var2);
         }

         this.definedSize = var3;
      } else {
         throw new IllegalArgumentException("empty name");
      }
   }

   public void checkSize(long var1) throws IOException {
      long var3 = this.maxSize;
      if (var3 >= 0L && var1 > var3) {
         throw new IOException("Size exceed allowed maximum capacity");
      }
   }

   public ByteBuf content() {
      try {
         ByteBuf var1 = this.getByteBuf();
         return var1;
      } catch (IOException var2) {
         throw new ChannelException(var2);
      }
   }

   protected void deallocate() {
      this.delete();
   }

   public long definedLength() {
      return this.definedSize;
   }

   public Charset getCharset() {
      return this.charset;
   }

   public long getMaxSize() {
      return this.maxSize;
   }

   public String getName() {
      return this.name;
   }

   public boolean isCompleted() {
      return this.completed;
   }

   public long length() {
      return this.size;
   }

   public HttpData retain() {
      super.retain();
      return this;
   }

   public HttpData retain(int var1) {
      super.retain(var1);
      return this;
   }

   public void setCharset(Charset var1) {
      Objects.requireNonNull(var1, "charset");
      this.charset = var1;
   }

   protected void setCompleted() {
      this.completed = true;
   }

   public void setMaxSize(long var1) {
      this.maxSize = var1;
   }

   public abstract HttpData touch();

   public abstract HttpData touch(Object var1);
}
