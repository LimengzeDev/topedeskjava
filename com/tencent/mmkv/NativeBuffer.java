package com.tencent.mmkv;

public final class NativeBuffer {
   public long pointer;
   public int size;

   public NativeBuffer(long var1, int var3) {
      this.pointer = var1;
      this.size = var3;
   }
}
