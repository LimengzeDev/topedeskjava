package com.googlecode.mp4parser.h264;

public class BTree {
   private BTree one;
   private Object value;
   private BTree zero;

   public void addString(String var1, Object var2) {
      if (var1.length() == 0) {
         this.value = var2;
      } else {
         BTree var3;
         if (var1.charAt(0) == '0') {
            if (this.zero == null) {
               this.zero = new BTree();
            }

            var3 = this.zero;
         } else {
            if (this.one == null) {
               this.one = new BTree();
            }

            var3 = this.one;
         }

         var3.addString(var1.substring(1), var2);
      }
   }

   public BTree down(int var1) {
      return var1 == 0 ? this.zero : this.one;
   }

   public Object getValue() {
      return this.value;
   }
}
