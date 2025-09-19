package com.google.protobuf;

public final class RpcUtil {
   private RpcUtil() {
   }

   private static <Type extends Message> Type copyAsType(Type var0, Message var1) {
      return var0.newBuilderForType().mergeFrom(var1).build();
   }

   public static <Type extends Message> RpcCallback<Message> generalizeCallback(RpcCallback<Type> var0, Class<Type> var1, Type var2) {
      return new RpcCallback<Message>(var1, var2, var0) {
         final Message val$defaultInstance;
         final RpcCallback val$originalCallback;
         final Class val$originalClass;

         {
            this.val$originalClass = var1;
            this.val$defaultInstance = var2;
            this.val$originalCallback = var3;
         }

         public void run(Message var1) {
            label12: {
               Message var2;
               try {
                  var2 = (Message)this.val$originalClass.cast(var1);
               } catch (ClassCastException var3) {
                  var1 = RpcUtil.copyAsType(this.val$defaultInstance, var1);
                  break label12;
               }

               var1 = var2;
            }

            this.val$originalCallback.run(var1);
         }
      };
   }

   public static <ParameterType> RpcCallback<ParameterType> newOneTimeCallback(RpcCallback<ParameterType> var0) {
      return new RpcCallback<ParameterType>(var0) {
         private boolean alreadyCalled;
         final RpcCallback val$originalCallback;

         {
            this.val$originalCallback = var1;
            this.alreadyCalled = false;
         }

         public void run(ParameterType var1) {
            synchronized(this){}

            label140: {
               Throwable var10000;
               boolean var10001;
               label135: {
                  try {
                     if (!this.alreadyCalled) {
                        this.alreadyCalled = true;
                        break label140;
                     }
                  } catch (Throwable var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label135;
                  }

                  label128:
                  try {
                     AlreadyCalledException var15 = new AlreadyCalledException();
                     throw var15;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label128;
                  }
               }

               while(true) {
                  Throwable var14 = var10000;

                  try {
                     throw var14;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     var10001 = false;
                     continue;
                  }
               }
            }

            this.val$originalCallback.run(var1);
         }
      };
   }

   public static <Type extends Message> RpcCallback<Type> specializeCallback(RpcCallback<Message> var0) {
      return var0;
   }

   public static final class AlreadyCalledException extends RuntimeException {
      private static final long serialVersionUID = 5469741279507848266L;

      public AlreadyCalledException() {
         super("This RpcCallback was already called and cannot be called multiple times.");
      }
   }
}
