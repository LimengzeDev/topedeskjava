package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;

class HpackHeaderField {
   static final int HEADER_ENTRY_OVERHEAD = 32;
   final CharSequence name;
   final CharSequence value;

   HpackHeaderField(CharSequence var1, CharSequence var2) {
      this.name = (CharSequence)ObjectUtil.checkNotNull(var1, "name");
      this.value = (CharSequence)ObjectUtil.checkNotNull(var2, "value");
   }

   static long sizeOf(CharSequence var0, CharSequence var1) {
      return (long)(var0.length() + var1.length() + 32);
   }

   public final boolean equals(Object var1) {
      boolean var3 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof HpackHeaderField)) {
         return false;
      } else {
         HpackHeaderField var4 = (HpackHeaderField)var1;
         int var2 = HpackUtil.equalsConstantTime(this.name, var4.name);
         if ((HpackUtil.equalsConstantTime(this.value, var4.value) & var2) == 0) {
            var3 = false;
         }

         return var3;
      }
   }

   public final int hashCode() {
      return super.hashCode();
   }

   final int size() {
      return this.name.length() + this.value.length() + 32;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.name);
      var1.append(": ");
      var1.append(this.value);
      return var1.toString();
   }
}
