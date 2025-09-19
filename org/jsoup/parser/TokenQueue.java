package org.jsoup.parser;

import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;

public class TokenQueue {
   private static final char ESC = '\\';
   private int pos = 0;
   private String queue;

   public TokenQueue(String var1) {
      Validate.notNull(var1);
      this.queue = var1;
   }

   private int remainingLength() {
      return this.queue.length() - this.pos;
   }

   public static String unescape(String var0) {
      StringBuilder var5 = StringUtil.stringBuilder();
      char[] var6 = var0.toCharArray();
      int var4 = var6.length;
      int var2 = 0;

      char var1;
      for(char var3 = 0; var2 < var4; var3 = var1) {
         var1 = var6[var2];
         if (var1 == '\\') {
            if (var3 != 0 && var3 == '\\') {
               var5.append(var1);
            }
         } else {
            var5.append(var1);
         }

         ++var2;
      }

      return var5.toString();
   }

   public void addFirst(Character var1) {
      this.addFirst(var1.toString());
   }

   public void addFirst(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append(this.queue.substring(this.pos));
      this.queue = var2.toString();
      this.pos = 0;
   }

   public void advance() {
      if (!this.isEmpty()) {
         ++this.pos;
      }

   }

   public String chompBalanced(char var1, char var2) {
      char var15 = 0;
      boolean var10 = false;
      boolean var9 = false;
      int var5 = 0;
      int var4 = -1;
      int var3 = -1;

      while(!this.isEmpty()) {
         int var8;
         int var13;
         int var14;
         char var19;
         label77: {
            boolean var11;
            boolean var12;
            Character var16;
            label79: {
               var16 = this.consume();
               if (var15 != 0) {
                  var11 = var10;
                  var12 = var9;
                  var8 = var5;
                  var14 = var4;
                  if (var15 == '\\') {
                     break label79;
                  }
               }

               boolean var6;
               boolean var7;
               if (var16.equals('\'') && var16 != var1 && !var10) {
                  var7 = var9 ^ true;
                  var6 = var10;
               } else {
                  var6 = var10;
                  var7 = var9;
                  if (var16.equals('"')) {
                     var6 = var10;
                     var7 = var9;
                     if (var16 != var1) {
                        var6 = var10;
                        var7 = var9;
                        if (!var9) {
                           var6 = var10 ^ true;
                           var7 = var9;
                        }
                     }
                  }
               }

               var19 = var15;
               var10 = var6;
               var9 = var7;
               var8 = var5;
               var14 = var4;
               var13 = var3;
               if (var7) {
                  break label77;
               }

               if (var6) {
                  var19 = var15;
                  var10 = var6;
                  var9 = var7;
                  var8 = var5;
                  var14 = var4;
                  var13 = var3;
                  break label77;
               }

               if (var16.equals(var1)) {
                  ++var5;
                  var11 = var6;
                  var12 = var7;
                  var8 = var5;
                  var14 = var4;
                  if (var4 == -1) {
                     var14 = this.pos;
                     var11 = var6;
                     var12 = var7;
                     var8 = var5;
                  }
               } else {
                  var11 = var6;
                  var12 = var7;
                  var8 = var5;
                  var14 = var4;
                  if (var16.equals(var2)) {
                     var8 = var5 - 1;
                     var14 = var4;
                     var12 = var7;
                     var11 = var6;
                  }
               }
            }

            var13 = var3;
            if (var8 > 0) {
               var13 = var3;
               if (var15 != 0) {
                  var13 = this.pos;
               }
            }

            char var18 = var16;
            var9 = var12;
            var10 = var11;
            var19 = var18;
         }

         var15 = var19;
         var5 = var8;
         var4 = var14;
         var3 = var13;
         if (var8 <= 0) {
            var3 = var13;
            var4 = var14;
            var5 = var8;
            break;
         }
      }

      String var20;
      if (var3 >= 0) {
         var20 = this.queue.substring(var4, var3);
      } else {
         var20 = "";
      }

      if (var5 > 0) {
         StringBuilder var17 = new StringBuilder();
         var17.append("Did not find balanced marker at '");
         var17.append(var20);
         var17.append("'");
         Validate.fail(var17.toString());
      }

      return var20;
   }

   public String chompTo(String var1) {
      String var2 = this.consumeTo(var1);
      this.matchChomp(var1);
      return var2;
   }

   public String chompToIgnoreCase(String var1) {
      String var2 = this.consumeToIgnoreCase(var1);
      this.matchChomp(var1);
      return var2;
   }

   public char consume() {
      String var2 = this.queue;
      int var1 = this.pos++;
      return var2.charAt(var1);
   }

   public void consume(String var1) {
      if (this.matches(var1)) {
         int var2 = var1.length();
         if (var2 <= this.remainingLength()) {
            this.pos += var2;
         } else {
            throw new IllegalStateException("Queue not long enough to consume sequence");
         }
      } else {
         throw new IllegalStateException("Queue did not match expected sequence");
      }
   }

   public String consumeAttributeKey() {
      int var1;
      for(var1 = this.pos; !this.isEmpty() && (this.matchesWord() || this.matchesAny('-', '_', ':')); ++this.pos) {
      }

      return this.queue.substring(var1, this.pos);
   }

   public String consumeCssIdentifier() {
      int var1;
      for(var1 = this.pos; !this.isEmpty() && (this.matchesWord() || this.matchesAny('-', '_')); ++this.pos) {
      }

      return this.queue.substring(var1, this.pos);
   }

   public String consumeElementSelector() {
      int var1;
      for(var1 = this.pos; !this.isEmpty() && (this.matchesWord() || this.matchesAny("*|", "|", "_", "-")); ++this.pos) {
      }

      return this.queue.substring(var1, this.pos);
   }

   public String consumeTagName() {
      int var1;
      for(var1 = this.pos; !this.isEmpty() && (this.matchesWord() || this.matchesAny(':', '_', '-')); ++this.pos) {
      }

      return this.queue.substring(var1, this.pos);
   }

   public String consumeTo(String var1) {
      int var2 = this.queue.indexOf(var1, this.pos);
      if (var2 != -1) {
         var1 = this.queue.substring(this.pos, var2);
         this.pos += var1.length();
         return var1;
      } else {
         return this.remainder();
      }
   }

   public String consumeToAny(String... var1) {
      int var2;
      for(var2 = this.pos; !this.isEmpty() && !this.matchesAny(var1); ++this.pos) {
      }

      return this.queue.substring(var2, this.pos);
   }

   public String consumeToIgnoreCase(String var1) {
      int var3 = this.pos;
      String var6 = var1.substring(0, 1);
      boolean var5 = var6.toLowerCase().equals(var6.toUpperCase());

      while(!this.isEmpty() && !this.matches(var1)) {
         if (var5) {
            int var4 = this.queue.indexOf(var6, this.pos);
            int var2 = this.pos;
            var4 -= var2;
            if (var4 == 0) {
               this.pos = var2 + 1;
            } else if (var4 < 0) {
               this.pos = this.queue.length();
            } else {
               this.pos = var2 + var4;
            }
         } else {
            ++this.pos;
         }
      }

      return this.queue.substring(var3, this.pos);
   }

   public boolean consumeWhitespace() {
      boolean var1;
      for(var1 = false; this.matchesWhitespace(); var1 = true) {
         ++this.pos;
      }

      return var1;
   }

   public String consumeWord() {
      int var1;
      for(var1 = this.pos; this.matchesWord(); ++this.pos) {
      }

      return this.queue.substring(var1, this.pos);
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.remainingLength() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean matchChomp(String var1) {
      if (this.matches(var1)) {
         this.pos += var1.length();
         return true;
      } else {
         return false;
      }
   }

   public boolean matches(String var1) {
      return this.queue.regionMatches(true, this.pos, var1, 0, var1.length());
   }

   public boolean matchesAny(char... var1) {
      if (this.isEmpty()) {
         return false;
      } else {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            char var4 = var1[var2];
            if (this.queue.charAt(this.pos) == var4) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean matchesAny(String... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (this.matches(var1[var2])) {
            return true;
         }
      }

      return false;
   }

   public boolean matchesCS(String var1) {
      return this.queue.startsWith(var1, this.pos);
   }

   public boolean matchesStartTag() {
      int var1 = this.remainingLength();
      boolean var2 = true;
      if (var1 < 2 || this.queue.charAt(this.pos) != '<' || !Character.isLetter(this.queue.charAt(this.pos + 1))) {
         var2 = false;
      }

      return var2;
   }

   public boolean matchesWhitespace() {
      boolean var1;
      if (!this.isEmpty() && StringUtil.isWhitespace(this.queue.charAt(this.pos))) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean matchesWord() {
      boolean var1;
      if (!this.isEmpty() && Character.isLetterOrDigit(this.queue.charAt(this.pos))) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public char peek() {
      char var1;
      if (this.isEmpty()) {
         var1 = 0;
      } else {
         var1 = this.queue.charAt(this.pos);
      }

      return var1;
   }

   public String remainder() {
      String var1 = this.queue;
      var1 = var1.substring(this.pos, var1.length());
      this.pos = this.queue.length();
      return var1;
   }

   public String toString() {
      return this.queue.substring(this.pos);
   }
}
