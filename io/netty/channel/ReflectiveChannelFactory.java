package io.netty.channel;

import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class ReflectiveChannelFactory<T extends Channel> implements ChannelFactory<T> {
   private final Class<? extends T> clazz;

   public ReflectiveChannelFactory(Class<? extends T> var1) {
      Objects.requireNonNull(var1, "clazz");
      this.clazz = var1;
   }

   public T newChannel() {
      try {
         Channel var1 = (Channel)this.clazz.getConstructor().newInstance();
         return var1;
      } catch (Throwable var4) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unable to create Channel from class ");
         var2.append(this.clazz);
         throw new ChannelException(var2.toString(), var4);
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName(this.clazz));
      var1.append(".class");
      return var1.toString();
   }
}
