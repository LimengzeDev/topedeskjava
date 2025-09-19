package com.googlecode.mp4parser.authoring.builder;

import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ByteBufferHelper {
   public static List<ByteBuffer> mergeAdjacentBuffers(List<ByteBuffer> var0) {
      ArrayList var2 = new ArrayList(var0.size());
      Iterator var5 = var0.iterator();

      while(true) {
         while(var5.hasNext()) {
            ByteBuffer var3 = (ByteBuffer)var5.next();
            int var1 = var2.size() - 1;
            ByteBuffer var4;
            if (var1 >= 0 && var3.hasArray() && ((ByteBuffer)var2.get(var1)).hasArray() && var3.array() == ((ByteBuffer)var2.get(var1)).array() && ((ByteBuffer)var2.get(var1)).arrayOffset() + ((ByteBuffer)var2.get(var1)).limit() == var3.arrayOffset()) {
               var4 = (ByteBuffer)var2.remove(var1);
               var2.add(ByteBuffer.wrap(var3.array(), var4.arrayOffset(), var4.limit() + var3.limit()).slice());
            } else if (var1 >= 0 && var3 instanceof MappedByteBuffer && var2.get(var1) instanceof MappedByteBuffer && ((ByteBuffer)var2.get(var1)).limit() == ((ByteBuffer)var2.get(var1)).capacity() - var3.capacity()) {
               var4 = (ByteBuffer)var2.get(var1);
               var4.limit(var3.limit() + var4.limit());
            } else {
               var3.reset();
               var2.add(var3);
            }
         }

         return var2;
      }
   }
}
