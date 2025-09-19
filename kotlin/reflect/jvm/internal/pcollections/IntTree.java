package kotlin.reflect.jvm.internal.pcollections;

final class IntTree<V> {
   static final IntTree<Object> EMPTYNODE = new IntTree();
   private final long key;
   private final IntTree<V> left;
   private final IntTree<V> right;
   private final int size;
   private final V value;

   private IntTree() {
      this.size = 0;
      this.key = 0L;
      this.value = null;
      this.left = null;
      this.right = null;
   }

   private IntTree(long var1, V var3, IntTree<V> var4, IntTree<V> var5) {
      this.key = var1;
      this.value = var3;
      this.left = var4;
      this.right = var5;
      this.size = var4.size + 1 + var5.size;
   }

   private long minKey() {
      IntTree var1 = this.left;
      return var1.size == 0 ? this.key : var1.minKey() + this.key;
   }

   private static <V> IntTree<V> rebalanced(long var0, V var2, IntTree<V> var3, IntTree<V> var4) {
      int var6 = var3.size;
      int var5 = var4.size;
      if (var6 + var5 > 1) {
         long var7;
         long var9;
         long var11;
         long var13;
         long var15;
         IntTree var17;
         IntTree var18;
         IntTree var19;
         Object var20;
         IntTree var21;
         if (var6 >= var5 * 5) {
            var19 = var3.left;
            var17 = var3.right;
            if (var17.size < var19.size * 2) {
               var9 = var3.key;
               Object var23 = var3.value;
               var7 = var3.key;
               return new IntTree(var9 + var0, var23, var19, new IntTree(-var7, var2, var17.withKey(var17.key + var7), var4));
            }

            var21 = var17.left;
            var18 = var17.right;
            var9 = var17.key;
            var7 = var3.key;
            var20 = var17.value;
            var11 = var17.key;
            var19 = new IntTree(-var11, var3.value, var19, var21.withKey(var21.key + var11));
            var13 = var3.key;
            var15 = -var13;
            var11 = var17.key;
            return new IntTree(var9 + var7 + var0, var20, var19, new IntTree(var15 - var11, var2, var18.withKey(var18.key + var11 + var13), var4));
         }

         if (var5 >= var6 * 5) {
            var18 = var4.left;
            var17 = var4.right;
            if (var18.size < var17.size * 2) {
               var7 = var4.key;
               Object var24 = var4.value;
               var9 = var4.key;
               return new IntTree(var7 + var0, var24, new IntTree(-var9, var2, var3, var18.withKey(var18.key + var9)), var17);
            }

            var21 = var18.left;
            var19 = var18.right;
            var7 = var18.key;
            var9 = var4.key;
            var20 = var18.value;
            var13 = var4.key;
            var15 = -var13;
            var11 = var18.key;
            IntTree var22 = new IntTree(var15 - var11, var2, var3, var21.withKey(var21.key + var11 + var13));
            var11 = var18.key;
            return new IntTree(var7 + var9 + var0, var20, var22, new IntTree(-var11, var4.value, var19.withKey(var19.key + var11), var17));
         }
      }

      return new IntTree(var0, var2, var3, var4);
   }

   private IntTree<V> rebalanced(IntTree<V> var1, IntTree<V> var2) {
      return var1 == this.left && var2 == this.right ? this : rebalanced(this.key, this.value, var1, var2);
   }

   private IntTree<V> withKey(long var1) {
      return this.size != 0 && var1 != this.key ? new IntTree(var1, this.value, this.left, this.right) : this;
   }

   V get(long var1) {
      if (this.size == 0) {
         return null;
      } else {
         long var3 = this.key;
         if (var1 < var3) {
            return this.left.get(var1 - var3);
         } else {
            return var1 > var3 ? this.right.get(var1 - var3) : this.value;
         }
      }
   }

   IntTree<V> minus(long var1) {
      if (this.size == 0) {
         return this;
      } else {
         long var3 = this.key;
         if (var1 < var3) {
            return this.rebalanced(this.left.minus(var1 - var3), this.right);
         } else if (var1 > var3) {
            return this.rebalanced(this.left, this.right.minus(var1 - var3));
         } else {
            IntTree var6 = this.left;
            IntTree var5;
            if (var6.size == 0) {
               var5 = this.right;
               return var5.withKey(var5.key + var3);
            } else {
               var5 = this.right;
               if (var5.size == 0) {
                  return var6.withKey(var6.key + var3);
               } else {
                  var3 = var5.minKey();
                  var1 = this.key;
                  var3 += var1;
                  Object var8 = this.right.get(var3 - var1);
                  var6 = this.right.minus(var3 - this.key);
                  var6 = var6.withKey(var6.key + this.key - var3);
                  IntTree var7 = this.left;
                  return rebalanced(var3, var8, var7.withKey(var7.key + this.key - var3), var6);
               }
            }
         }
      }
   }

   IntTree<V> plus(long var1, V var3) {
      if (this.size == 0) {
         return new IntTree(var1, var3, this, this);
      } else {
         long var4 = this.key;
         if (var1 < var4) {
            return this.rebalanced(this.left.plus(var1 - var4, var3), this.right);
         } else if (var1 > var4) {
            return this.rebalanced(this.left, this.right.plus(var1 - var4, var3));
         } else {
            return var3 == this.value ? this : new IntTree(var1, var3, this.left, this.right);
         }
      }
   }
}
