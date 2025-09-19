package com.airbnb.lottie.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KeyPath {
   public static final KeyPath COMPOSITION = new KeyPath(new String[]{"COMPOSITION"});
   private final List<String> keys;
   private KeyPathElement resolvedElement;

   private KeyPath(KeyPath var1) {
      this.keys = new ArrayList(var1.keys);
      this.resolvedElement = var1.resolvedElement;
   }

   public KeyPath(String... var1) {
      this.keys = Arrays.asList(var1);
   }

   private boolean endsWithGlobstar() {
      List var1 = this.keys;
      return ((String)var1.get(var1.size() - 1)).equals("**");
   }

   private boolean isContainer(String var1) {
      return "__container".equals(var1);
   }

   public KeyPath addKey(String var1) {
      KeyPath var2 = new KeyPath(this);
      var2.keys.add(var1);
      return var2;
   }

   public boolean fullyResolvesTo(String var1, int var2) {
      int var3 = this.keys.size();
      boolean var6 = false;
      boolean var7 = false;
      if (var2 >= var3) {
         return false;
      } else {
         boolean var9;
         if (var2 == this.keys.size() - 1) {
            var9 = true;
         } else {
            var9 = false;
         }

         String var8 = (String)this.keys.get(var2);
         boolean var4;
         boolean var5;
         if (!var8.equals("**")) {
            if (!var8.equals(var1) && !var8.equals("*")) {
               var4 = false;
            } else {
               var4 = true;
            }

            if (!var9) {
               var5 = var7;
               if (var2 != this.keys.size() - 2) {
                  return var5;
               }

               var5 = var7;
               if (!this.endsWithGlobstar()) {
                  return var5;
               }
            }

            var5 = var7;
            if (var4) {
               var5 = true;
            }

            return var5;
         } else {
            if (!var9 && ((String)this.keys.get(var2 + 1)).equals(var1)) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (!var4) {
               if (var9) {
                  return true;
               } else {
                  ++var2;
                  return var2 < this.keys.size() - 1 ? false : ((String)this.keys.get(var2)).equals(var1);
               }
            } else {
               if (var2 != this.keys.size() - 2) {
                  var5 = var6;
                  if (var2 != this.keys.size() - 3) {
                     return var5;
                  }

                  var5 = var6;
                  if (!this.endsWithGlobstar()) {
                     return var5;
                  }
               }

               var5 = true;
               return var5;
            }
         }
      }
   }

   public KeyPathElement getResolvedElement() {
      return this.resolvedElement;
   }

   public int incrementDepthBy(String var1, int var2) {
      if (this.isContainer(var1)) {
         return 0;
      } else if (!((String)this.keys.get(var2)).equals("**")) {
         return 1;
      } else if (var2 == this.keys.size() - 1) {
         return 0;
      } else {
         return ((String)this.keys.get(var2 + 1)).equals(var1) ? 2 : 0;
      }
   }

   public String keysToString() {
      return this.keys.toString();
   }

   public boolean matches(String var1, int var2) {
      if (this.isContainer(var1)) {
         return true;
      } else if (var2 >= this.keys.size()) {
         return false;
      } else {
         return ((String)this.keys.get(var2)).equals(var1) || ((String)this.keys.get(var2)).equals("**") || ((String)this.keys.get(var2)).equals("*");
      }
   }

   public boolean propagateToChildren(String var1, int var2) {
      boolean var3 = "__container".equals(var1);
      boolean var4 = true;
      if (var3) {
         return true;
      } else {
         var3 = var4;
         if (var2 >= this.keys.size() - 1) {
            if (((String)this.keys.get(var2)).equals("**")) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }

         return var3;
      }
   }

   public KeyPath resolve(KeyPathElement var1) {
      KeyPath var2 = new KeyPath(this);
      var2.resolvedElement = var1;
      return var2;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("KeyPath{keys=");
      var2.append(this.keys);
      var2.append(",resolved=");
      boolean var1;
      if (this.resolvedElement != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      var2.append(var1);
      var2.append('}');
      return var2.toString();
   }
}
