package io.netty.channel;

public final class WriteBufferWaterMark {
   public static final WriteBufferWaterMark DEFAULT = new WriteBufferWaterMark(32768, 65536, false);
   private static final int DEFAULT_HIGH_WATER_MARK = 65536;
   private static final int DEFAULT_LOW_WATER_MARK = 32768;
   private final int high;
   private final int low;

   public WriteBufferWaterMark(int var1, int var2) {
      this(var1, var2, true);
   }

   WriteBufferWaterMark(int var1, int var2, boolean var3) {
      if (var3) {
         if (var1 < 0) {
            throw new IllegalArgumentException("write buffer's low water mark must be >= 0");
         }

         if (var2 < var1) {
            StringBuilder var4 = new StringBuilder();
            var4.append("write buffer's high water mark cannot be less than  low water mark (");
            var4.append(var1);
            var4.append("): ");
            var4.append(var2);
            throw new IllegalArgumentException(var4.toString());
         }
      }

      this.low = var1;
      this.high = var2;
   }

   public int high() {
      return this.high;
   }

   public int low() {
      return this.low;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(55);
      var1.append("WriteBufferWaterMark(low: ");
      var1.append(this.low);
      var1.append(", high: ");
      var1.append(this.high);
      var1.append(")");
      return var1.toString();
   }
}
