package okhttp3.internal;

import java.util.concurrent.ThreadFactory;

// $FF: synthetic class
public final class Util$$ExternalSyntheticLambda0 implements ThreadFactory {
   public final String f$0;
   public final boolean f$1;

   // $FF: synthetic method
   public Util$$ExternalSyntheticLambda0(String var1, boolean var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Thread newThread(Runnable var1) {
      return Util.$r8$lambda$TFmLugqSOE7yNjbs-8gncc5DTI4(this.f$0, this.f$1, var1);
   }
}
