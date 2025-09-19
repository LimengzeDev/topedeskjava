package okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\rH\u0016R\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform;", "Lokhttp3/internal/platform/Platform;", "putMethod", "Ljava/lang/reflect/Method;", "getMethod", "removeMethod", "clientProviderClass", "Ljava/lang/Class;", "serverProviderClass", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Class;)V", "afterHandshake", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "configureTlsExtensions", "hostname", "", "protocols", "", "Lokhttp3/Protocol;", "getSelectedProtocol", "AlpnProvider", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Jdk8WithJettyBootPlatform extends Platform {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Class<?> clientProviderClass;
   private final Method getMethod;
   private final Method putMethod;
   private final Method removeMethod;
   private final Class<?> serverProviderClass;

   public Jdk8WithJettyBootPlatform(Method var1, Method var2, Method var3, Class<?> var4, Class<?> var5) {
      Intrinsics.checkNotNullParameter(var1, "putMethod");
      Intrinsics.checkNotNullParameter(var2, "getMethod");
      Intrinsics.checkNotNullParameter(var3, "removeMethod");
      Intrinsics.checkNotNullParameter(var4, "clientProviderClass");
      Intrinsics.checkNotNullParameter(var5, "serverProviderClass");
      super();
      this.putMethod = var1;
      this.getMethod = var2;
      this.removeMethod = var3;
      this.clientProviderClass = var4;
      this.serverProviderClass = var5;
   }

   public void afterHandshake(SSLSocket var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");

      try {
         this.removeMethod.invoke((Object)null, var1);
      } catch (IllegalAccessException var2) {
         throw new AssertionError("failed to remove ALPN", (Throwable)var2);
      } catch (InvocationTargetException var3) {
         throw new AssertionError("failed to remove ALPN", (Throwable)var3);
      }
   }

   public void configureTlsExtensions(SSLSocket var1, String var2, List<? extends Protocol> var3) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      Intrinsics.checkNotNullParameter(var3, "protocols");
      List var5 = Platform.Companion.alpnProtocolNames(var3);

      try {
         ClassLoader var4 = Platform.class.getClassLoader();
         Class var11 = this.clientProviderClass;
         Class var9 = this.serverProviderClass;
         AlpnProvider var6 = new AlpnProvider(var5);
         InvocationHandler var12 = (InvocationHandler)var6;
         Object var10 = Proxy.newProxyInstance(var4, new Class[]{var11, var9}, var12);
         this.putMethod.invoke((Object)null, var1, var10);
      } catch (InvocationTargetException var7) {
         throw new AssertionError("failed to set ALPN", (Throwable)var7);
      } catch (IllegalAccessException var8) {
         throw new AssertionError("failed to set ALPN", (Throwable)var8);
      }
   }

   public String getSelectedProtocol(SSLSocket var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");

      InvocationTargetException var22;
      label71: {
         IllegalAccessException var10000;
         label75: {
            Method var3;
            boolean var10001;
            try {
               var3 = this.getMethod;
            } catch (InvocationTargetException var14) {
               var22 = var14;
               var10001 = false;
               break label71;
            } catch (IllegalAccessException var15) {
               var10000 = var15;
               var10001 = false;
               break label75;
            }

            Object var2 = null;

            InvocationHandler var16;
            try {
               var16 = Proxy.getInvocationHandler(var3.invoke((Object)null, var1));
            } catch (InvocationTargetException var12) {
               var22 = var12;
               var10001 = false;
               break label71;
            } catch (IllegalAccessException var13) {
               var10000 = var13;
               var10001 = false;
               break label75;
            }

            if (var16 != null) {
               label80: {
                  AlpnProvider var17;
                  try {
                     var17 = (AlpnProvider)var16;
                     if (!var17.getUnsupported() && var17.getSelected() == null) {
                        Platform.log$default((Platform)this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, (Throwable)null, 6, (Object)null);
                        return null;
                     }
                  } catch (InvocationTargetException var8) {
                     var22 = var8;
                     var10001 = false;
                     break label71;
                  } catch (IllegalAccessException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label80;
                  }

                  String var18;
                  label81: {
                     try {
                        if (!var17.getUnsupported()) {
                           break label81;
                        }
                     } catch (InvocationTargetException var6) {
                        var22 = var6;
                        var10001 = false;
                        break label71;
                     } catch (IllegalAccessException var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label80;
                     }

                     var18 = (String)var2;
                     return var18;
                  }

                  try {
                     var18 = var17.getSelected();
                  } catch (InvocationTargetException var4) {
                     var22 = var4;
                     var10001 = false;
                     break label71;
                  } catch (IllegalAccessException var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label80;
                  }

                  return var18;
               }
            } else {
               try {
                  NullPointerException var21 = new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
                  throw var21;
               } catch (InvocationTargetException var10) {
                  var22 = var10;
                  var10001 = false;
                  break label71;
               } catch (IllegalAccessException var11) {
                  var10000 = var11;
                  var10001 = false;
               }
            }
         }

         IllegalAccessException var19 = var10000;
         throw new AssertionError("failed to get ALPN selected protocol", (Throwable)var19);
      }

      InvocationTargetException var20 = var22;
      throw new AssertionError("failed to get ALPN selected protocol", (Throwable)var20);
   }

   @Metadata(
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J0\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0002\u0010\u0018R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0019"},
      d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform$AlpnProvider;", "Ljava/lang/reflect/InvocationHandler;", "protocols", "", "", "(Ljava/util/List;)V", "selected", "getSelected", "()Ljava/lang/String;", "setSelected", "(Ljava/lang/String;)V", "unsupported", "", "getUnsupported", "()Z", "setUnsupported", "(Z)V", "invoke", "", "proxy", "method", "Ljava/lang/reflect/Method;", "args", "", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class AlpnProvider implements InvocationHandler {
      private final List<String> protocols;
      private String selected;
      private boolean unsupported;

      public AlpnProvider(List<String> var1) {
         Intrinsics.checkNotNullParameter(var1, "protocols");
         super();
         this.protocols = var1;
      }

      public final String getSelected() {
         return this.selected;
      }

      public final boolean getUnsupported() {
         return this.unsupported;
      }

      public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
         Intrinsics.checkNotNullParameter(var1, "proxy");
         Intrinsics.checkNotNullParameter(var2, "method");
         Object[] var7 = var3;
         if (var3 == null) {
            var7 = new Object[0];
         }

         String var10 = var2.getName();
         Class var6 = var2.getReturnType();
         if (Intrinsics.areEqual(var10, "supports") && Intrinsics.areEqual(Boolean.TYPE, var6)) {
            return true;
         } else if (Intrinsics.areEqual(var10, "unsupported") && Intrinsics.areEqual(Void.TYPE, var6)) {
            this.unsupported = true;
            return null;
         } else {
            if (Intrinsics.areEqual(var10, "protocols")) {
               boolean var4;
               if (var7.length == 0) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (var4) {
                  return this.protocols;
               }
            }

            if ((Intrinsics.areEqual(var10, "selectProtocol") || Intrinsics.areEqual(var10, "select")) && Intrinsics.areEqual(String.class, var6) && var7.length == 1 && var7[0] instanceof List) {
               var1 = var7[0];
               Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.collections.List<*>");
               List var11 = (List)var1;
               int var5 = var11.size();
               if (var5 >= 0) {
                  int var13 = 0;

                  while(true) {
                     Object var8 = var11.get(var13);
                     Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.String");
                     String var9 = (String)var8;
                     if (this.protocols.contains(var9)) {
                        this.selected = var9;
                        return var9;
                     }

                     if (var13 == var5) {
                        break;
                     }

                     ++var13;
                  }
               }

               String var12 = (String)this.protocols.get(0);
               this.selected = var12;
               return var12;
            } else if ((Intrinsics.areEqual(var10, "protocolSelected") || Intrinsics.areEqual(var10, "selected")) && var7.length == 1) {
               var1 = var7[0];
               Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.String");
               this.selected = (String)var1;
               return null;
            } else {
               return var2.invoke(this, Arrays.copyOf(var7, var7.length));
            }
         }
      }

      public final void setSelected(String var1) {
         this.selected = var1;
      }

      public final void setUnsupported(boolean var1) {
         this.unsupported = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"},
      d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform$Companion;", "", "()V", "buildIfSupported", "Lokhttp3/internal/platform/Platform;", "okhttp"},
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

      public final Platform buildIfSupported() {
         String var2 = System.getProperty("java.specification.version", "unknown");

         label19: {
            int var1;
            try {
               Intrinsics.checkNotNullExpressionValue(var2, "jvmVersion");
               var1 = Integer.parseInt(var2);
            } catch (NumberFormatException var9) {
               break label19;
            }

            if (var1 >= 9) {
               return null;
            }
         }

         try {
            Class var6 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, (ClassLoader)null);
            Class var4 = Class.forName(Intrinsics.stringPlus("org.eclipse.jetty.alpn.ALPN", "$Provider"), true, (ClassLoader)null);
            Class var10 = Class.forName(Intrinsics.stringPlus("org.eclipse.jetty.alpn.ALPN", "$ClientProvider"), true, (ClassLoader)null);
            Class var3 = Class.forName(Intrinsics.stringPlus("org.eclipse.jetty.alpn.ALPN", "$ServerProvider"), true, (ClassLoader)null);
            Method var5 = var6.getMethod("put", SSLSocket.class, var4);
            Method var12 = var6.getMethod("get", SSLSocket.class);
            Method var13 = var6.getMethod("remove", SSLSocket.class);
            Intrinsics.checkNotNullExpressionValue(var5, "putMethod");
            Intrinsics.checkNotNullExpressionValue(var12, "getMethod");
            Intrinsics.checkNotNullExpressionValue(var13, "removeMethod");
            Intrinsics.checkNotNullExpressionValue(var10, "clientProviderClass");
            Intrinsics.checkNotNullExpressionValue(var3, "serverProviderClass");
            Jdk8WithJettyBootPlatform var7 = new Jdk8WithJettyBootPlatform(var5, var12, var13, var10, var3);
            Platform var11 = (Platform)var7;
            return var11;
         } catch (NoSuchMethodException | ClassNotFoundException var8) {
            return null;
         }
      }
   }
}
