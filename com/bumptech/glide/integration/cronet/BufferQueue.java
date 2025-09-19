package com.bumptech.glide.integration.cronet;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlResponseInfo;

final class BufferQueue {
   public static final String CONTENT_ENCODING = "content-encoding";
   public static final String CONTENT_LENGTH = "content-length";
   private final Queue<ByteBuffer> buffers;
   private final AtomicBoolean isCoalesced;

   private BufferQueue(Queue<ByteBuffer> var1) {
      this.isCoalesced = new AtomicBoolean(false);
      this.buffers = var1;
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         ((ByteBuffer)var2.next()).flip();
      }

   }

   // $FF: synthetic method
   BufferQueue(Queue var1, Object var2) {
      this(var1);
   }

   public static Builder builder() {
      return new Builder();
   }

   private void markCoalesced() {
      if (!this.isCoalesced.compareAndSet(false, true)) {
         throw new IllegalStateException("This BufferQueue has already been consumed");
      }
   }

   public ByteBuffer coalesceToBuffer() {
      this.markCoalesced();
      int var2 = this.buffers.size();
      int var1 = 0;
      if (var2 == 0) {
         return ByteBuffer.allocateDirect(0);
      } else if (this.buffers.size() == 1) {
         return (ByteBuffer)this.buffers.remove();
      } else {
         for(Iterator var3 = this.buffers.iterator(); var3.hasNext(); var1 += ((ByteBuffer)var3.next()).remaining()) {
         }

         ByteBuffer var4 = ByteBuffer.allocateDirect(var1);

         while(!this.buffers.isEmpty()) {
            var4.put((ByteBuffer)this.buffers.remove());
         }

         var4.flip();
         return var4;
      }
   }

   public static final class Builder {
      private ArrayDeque<ByteBuffer> buffers;
      private RuntimeException whenClosed;

      private Builder() {
         this.buffers = new ArrayDeque();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private static long bufferSizeHeuristic(UrlResponseInfo var0) {
         Map var6 = var0.getAllHeaders();
         if (!var6.containsKey("content-length")) {
            return 8192L;
         } else {
            List var5 = (List)var6.get("content-length");
            boolean var2 = false;
            long var3 = Long.parseLong((String)var5.get(0));
            boolean var1;
            if (var6.containsKey("content-encoding")) {
               var1 = var2;
               if (((List)var6.get("content-encoding")).size() != 1) {
                  return var1 ? var3 * 2L : var3 + 1L;
               }

               var1 = var2;
               if (!"identity".equals(((List)var6.get("content-encoding")).get(0))) {
                  return var1 ? var3 * 2L : var3 + 1L;
               }
            }

            var1 = true;
            return var1 ? var3 * 2L : var3 + 1L;
         }
      }

      public BufferQueue build() {
         this.whenClosed = new RuntimeException();
         ArrayDeque var1 = this.buffers;
         this.buffers = null;
         return new BufferQueue(var1);
      }

      public ByteBuffer getFirstBuffer(UrlResponseInfo var1) {
         return ByteBuffer.allocateDirect((int)Math.min(bufferSizeHeuristic(var1), 524288L));
      }

      public ByteBuffer getNextBuffer(ByteBuffer var1) {
         ArrayDeque var2 = this.buffers;
         if (var2 != null) {
            if (var1 != var2.peekLast()) {
               this.buffers.addLast(var1);
            }

            return var1.hasRemaining() ? var1 : ByteBuffer.allocateDirect(8096);
         } else {
            throw new RuntimeException(this.whenClosed);
         }
      }
   }
}
