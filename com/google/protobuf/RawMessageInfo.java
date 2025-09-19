package com.google.protobuf;

final class RawMessageInfo implements MessageInfo {
   private final MessageLite defaultInstance;
   private final int flags;
   private final String info;
   private final Object[] objects;

   RawMessageInfo(MessageLite var1, String var2, Object[] var3) {
      this.defaultInstance = var1;
      this.info = var2;
      this.objects = var3;
      int var6 = 1;

      int var4;
      try {
         var4 = var2.charAt(0);
      } catch (StringIndexOutOfBoundsException var14) {
         char[] var8 = var2.toCharArray();
         var2 = new String(var8);

         try {
            var4 = var2.charAt(0);
         } catch (StringIndexOutOfBoundsException var13) {
            String var17;
            label65: {
               Object var15;
               try {
                  char[] var16 = new char[var2.length()];
                  var2.getChars(0, var2.length(), var16, 0);
                  var17 = new String(var16);
               } catch (StringIndexOutOfBoundsException var11) {
                  var15 = var11;
                  throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", var2, var8.length), (Throwable)var15);
               } catch (ArrayIndexOutOfBoundsException var12) {
                  var15 = var12;
                  throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", var2, var8.length), (Throwable)var15);
               }

               try {
                  var4 = var17.charAt(0);
                  break label65;
               } catch (StringIndexOutOfBoundsException var9) {
                  var15 = var9;
                  var2 = var17;
               } catch (ArrayIndexOutOfBoundsException var10) {
                  var15 = var10;
                  var2 = var17;
               }

               throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", var2, var8.length), (Throwable)var15);
            }

            var2 = var17;
         }
      }

      if (var4 < 55296) {
         this.flags = var4;
      } else {
         int var5 = var4 & 8191;
         char var7 = '\r';
         var4 = var6;
         var6 = var7;

         while(true) {
            var7 = var2.charAt(var4);
            if (var7 < '\ud800') {
               this.flags = var7 << var6 | var5;
               break;
            }

            var5 |= (var7 & 8191) << var6;
            var6 += 13;
            ++var4;
         }
      }

   }

   public MessageLite getDefaultInstance() {
      return this.defaultInstance;
   }

   Object[] getObjects() {
      return this.objects;
   }

   String getStringInfo() {
      return this.info;
   }

   public ProtoSyntax getSyntax() {
      ProtoSyntax var1;
      if ((this.flags & 1) == 1) {
         var1 = ProtoSyntax.PROTO2;
      } else {
         var1 = ProtoSyntax.PROTO3;
      }

      return var1;
   }

   public boolean isMessageSetWireFormat() {
      boolean var1;
      if ((this.flags & 2) == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
