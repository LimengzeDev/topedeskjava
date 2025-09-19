package okhttp3.internal.platform.android;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lokhttp3/internal/platform/android/CloseGuard;", "", "getMethod", "Ljava/lang/reflect/Method;", "openMethod", "warnIfOpenMethod", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "createAndOpen", "closer", "", "warnIfOpen", "", "closeGuardInstance", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CloseGuard {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Method getMethod;
   private final Method openMethod;
   private final Method warnIfOpenMethod;

   public CloseGuard(Method var1, Method var2, Method var3) {
      this.getMethod = var1;
      this.openMethod = var2;
      this.warnIfOpenMethod = var3;
   }

   public final Object createAndOpen(String var1) {
      Intrinsics.checkNotNullParameter(var1, "closer");
      Method var2 = this.getMethod;
      if (var2 != null) {
         try {
            Object var3 = var2.invoke((Object)null);
            var2 = this.openMethod;
            Intrinsics.checkNotNull(var2);
            var2.invoke(var3, var1);
            return var3;
         } catch (Exception var4) {
         }
      }

      return null;
   }

   public final boolean warnIfOpen(Object var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 != null) {
         try {
            Method var4 = this.warnIfOpenMethod;
            Intrinsics.checkNotNull(var4);
            var4.invoke(var1);
         } catch (Exception var5) {
            var2 = var3;
            return var2;
         }

         var2 = true;
      }

      return var2;
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"},
      d2 = {"Lokhttp3/internal/platform/android/CloseGuard$Companion;", "", "()V", "get", "Lokhttp3/internal/platform/android/CloseGuard;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final CloseGuard get() {
         Method var1 = null;

         Method var2;
         Method var3;
         Method var4;
         try {
            Class var6 = Class.forName("dalvik.system.CloseGuard");
            var4 = var6.getMethod("get");
            var3 = var6.getMethod("open", String.class);
            var2 = var6.getMethod("warnIfOpen");
         } catch (Exception var5) {
            var2 = null;
            var3 = null;
            return new CloseGuard(var1, var3, var2);
         }

         var1 = var4;
         return new CloseGuard(var1, var3, var2);
      }
   }
}
