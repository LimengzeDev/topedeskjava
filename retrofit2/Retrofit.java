package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

public final class Retrofit {
   final HttpUrl baseUrl;
   final List<CallAdapter.Factory> callAdapterFactories;
   final okhttp3.Call.Factory callFactory;
   @Nullable
   final Executor callbackExecutor;
   final List<Converter.Factory> converterFactories;
   private final Map<Method, ServiceMethod<?>> serviceMethodCache = new ConcurrentHashMap();
   final boolean validateEagerly;

   Retrofit(okhttp3.Call.Factory var1, HttpUrl var2, List<Converter.Factory> var3, List<CallAdapter.Factory> var4, @Nullable Executor var5, boolean var6) {
      this.callFactory = var1;
      this.baseUrl = var2;
      this.converterFactories = var3;
      this.callAdapterFactories = var4;
      this.callbackExecutor = var5;
      this.validateEagerly = var6;
   }

   private void eagerlyValidateMethods(Class<?> var1) {
      Platform var4 = Platform.get();
      Method[] var5 = var1.getDeclaredMethods();
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Method var6 = var5[var2];
         if (!var4.isDefaultMethod(var6) && !Modifier.isStatic(var6.getModifiers())) {
            this.loadServiceMethod(var6);
         }
      }

   }

   public HttpUrl baseUrl() {
      return this.baseUrl;
   }

   public CallAdapter<?, ?> callAdapter(Type var1, Annotation[] var2) {
      return this.nextCallAdapter((CallAdapter.Factory)null, var1, var2);
   }

   public List<CallAdapter.Factory> callAdapterFactories() {
      return this.callAdapterFactories;
   }

   public okhttp3.Call.Factory callFactory() {
      return this.callFactory;
   }

   @Nullable
   public Executor callbackExecutor() {
      return this.callbackExecutor;
   }

   public List<Converter.Factory> converterFactories() {
      return this.converterFactories;
   }

   public <T> T create(Class<T> var1) {
      Utils.validateServiceInterface(var1);
      if (this.validateEagerly) {
         this.eagerlyValidateMethods(var1);
      }

      ClassLoader var3 = var1.getClassLoader();
      InvocationHandler var2 = new InvocationHandler(this, var1) {
         private final Object[] emptyArgs;
         private final Platform platform;
         final Retrofit this$0;
         final Class val$service;

         {
            this.this$0 = var1;
            this.val$service = var2;
            this.platform = Platform.get();
            this.emptyArgs = new Object[0];
         }

         @Nullable
         public Object invoke(Object var1, Method var2, @Nullable Object[] var3) throws Throwable {
            if (var2.getDeclaringClass() == Object.class) {
               return var2.invoke(this, var3);
            } else if (this.platform.isDefaultMethod(var2)) {
               return this.platform.invokeDefaultMethod(var2, this.val$service, var1, var3);
            } else {
               ServiceMethod var4 = this.this$0.loadServiceMethod(var2);
               if (var3 == null) {
                  var3 = this.emptyArgs;
               }

               return var4.invoke(var3);
            }
         }
      };
      return Proxy.newProxyInstance(var3, new Class[]{var1}, var2);
   }

   ServiceMethod<?> loadServiceMethod(Method var1) {
      ServiceMethod var2 = (ServiceMethod)this.serviceMethodCache.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         Map var4 = this.serviceMethodCache;
         synchronized(var4){}

         Throwable var10000;
         boolean var10001;
         label196: {
            ServiceMethod var3;
            try {
               var3 = (ServiceMethod)this.serviceMethodCache.get(var1);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label196;
            }

            var2 = var3;
            if (var3 == null) {
               try {
                  var2 = ServiceMethod.parseAnnotations(this, var1);
                  this.serviceMethodCache.put(var1, var2);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label196;
               }
            }

            label183:
            try {
               return var2;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label183;
            }
         }

         while(true) {
            Throwable var25 = var10000;

            try {
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public Builder newBuilder() {
      return new Builder(this);
   }

   public CallAdapter<?, ?> nextCallAdapter(@Nullable CallAdapter.Factory var1, Type var2, Annotation[] var3) {
      Utils.checkNotNull(var2, "returnType == null");
      Utils.checkNotNull(var3, "annotations == null");
      int var4 = this.callAdapterFactories.indexOf(var1) + 1;
      int var6 = this.callAdapterFactories.size();

      int var5;
      for(var5 = var4; var5 < var6; ++var5) {
         CallAdapter var7 = ((CallAdapter.Factory)this.callAdapterFactories.get(var5)).get(var2, var3, this);
         if (var7 != null) {
            return var7;
         }
      }

      StringBuilder var8 = new StringBuilder("Could not locate call adapter for ");
      var8.append(var2);
      var8.append(".\n");
      if (var1 != null) {
         var8.append("  Skipped:");

         for(var5 = 0; var5 < var4; ++var5) {
            var8.append("\n   * ");
            var8.append(((CallAdapter.Factory)this.callAdapterFactories.get(var5)).getClass().getName());
         }

         var8.append('\n');
      }

      var8.append("  Tried:");

      for(var5 = this.callAdapterFactories.size(); var4 < var5; ++var4) {
         var8.append("\n   * ");
         var8.append(((CallAdapter.Factory)this.callAdapterFactories.get(var4)).getClass().getName());
      }

      throw new IllegalArgumentException(var8.toString());
   }

   public <T> Converter<T, RequestBody> nextRequestBodyConverter(@Nullable Converter.Factory var1, Type var2, Annotation[] var3, Annotation[] var4) {
      Utils.checkNotNull(var2, "type == null");
      Utils.checkNotNull(var3, "parameterAnnotations == null");
      Utils.checkNotNull(var4, "methodAnnotations == null");
      int var5 = this.converterFactories.indexOf(var1) + 1;
      int var7 = this.converterFactories.size();

      int var6;
      for(var6 = var5; var6 < var7; ++var6) {
         Converter var8 = ((Converter.Factory)this.converterFactories.get(var6)).requestBodyConverter(var2, var3, var4, this);
         if (var8 != null) {
            return var8;
         }
      }

      StringBuilder var9 = new StringBuilder("Could not locate RequestBody converter for ");
      var9.append(var2);
      var9.append(".\n");
      if (var1 != null) {
         var9.append("  Skipped:");

         for(var6 = 0; var6 < var5; ++var6) {
            var9.append("\n   * ");
            var9.append(((Converter.Factory)this.converterFactories.get(var6)).getClass().getName());
         }

         var9.append('\n');
      }

      var9.append("  Tried:");

      for(var6 = this.converterFactories.size(); var5 < var6; ++var5) {
         var9.append("\n   * ");
         var9.append(((Converter.Factory)this.converterFactories.get(var5)).getClass().getName());
      }

      throw new IllegalArgumentException(var9.toString());
   }

   public <T> Converter<ResponseBody, T> nextResponseBodyConverter(@Nullable Converter.Factory var1, Type var2, Annotation[] var3) {
      Utils.checkNotNull(var2, "type == null");
      Utils.checkNotNull(var3, "annotations == null");
      int var4 = this.converterFactories.indexOf(var1) + 1;
      int var6 = this.converterFactories.size();

      int var5;
      for(var5 = var4; var5 < var6; ++var5) {
         Converter var7 = ((Converter.Factory)this.converterFactories.get(var5)).responseBodyConverter(var2, var3, this);
         if (var7 != null) {
            return var7;
         }
      }

      StringBuilder var8 = new StringBuilder("Could not locate ResponseBody converter for ");
      var8.append(var2);
      var8.append(".\n");
      if (var1 != null) {
         var8.append("  Skipped:");

         for(var5 = 0; var5 < var4; ++var5) {
            var8.append("\n   * ");
            var8.append(((Converter.Factory)this.converterFactories.get(var5)).getClass().getName());
         }

         var8.append('\n');
      }

      var8.append("  Tried:");

      for(var5 = this.converterFactories.size(); var4 < var5; ++var4) {
         var8.append("\n   * ");
         var8.append(((Converter.Factory)this.converterFactories.get(var4)).getClass().getName());
      }

      throw new IllegalArgumentException(var8.toString());
   }

   public <T> Converter<T, RequestBody> requestBodyConverter(Type var1, Annotation[] var2, Annotation[] var3) {
      return this.nextRequestBodyConverter((Converter.Factory)null, var1, var2, var3);
   }

   public <T> Converter<ResponseBody, T> responseBodyConverter(Type var1, Annotation[] var2) {
      return this.nextResponseBodyConverter((Converter.Factory)null, var1, var2);
   }

   public <T> Converter<T, String> stringConverter(Type var1, Annotation[] var2) {
      Utils.checkNotNull(var1, "type == null");
      Utils.checkNotNull(var2, "annotations == null");
      int var4 = this.converterFactories.size();

      for(int var3 = 0; var3 < var4; ++var3) {
         Converter var5 = ((Converter.Factory)this.converterFactories.get(var3)).stringConverter(var1, var2, this);
         if (var5 != null) {
            return var5;
         }
      }

      return BuiltInConverters.ToStringConverter.INSTANCE;
   }

   public static final class Builder {
      @Nullable
      private HttpUrl baseUrl;
      private final List<CallAdapter.Factory> callAdapterFactories;
      @Nullable
      private okhttp3.Call.Factory callFactory;
      @Nullable
      private Executor callbackExecutor;
      private final List<Converter.Factory> converterFactories;
      private final Platform platform;
      private boolean validateEagerly;

      public Builder() {
         this(Platform.get());
      }

      Builder(Platform var1) {
         this.converterFactories = new ArrayList();
         this.callAdapterFactories = new ArrayList();
         this.platform = var1;
      }

      Builder(Retrofit var1) {
         this.converterFactories = new ArrayList();
         this.callAdapterFactories = new ArrayList();
         Platform var5 = Platform.get();
         this.platform = var5;
         this.callFactory = var1.callFactory;
         this.baseUrl = var1.baseUrl;
         int var3 = var1.converterFactories.size();
         int var4 = var5.defaultConverterFactoriesSize();

         int var2;
         for(var2 = 1; var2 < var3 - var4; ++var2) {
            this.converterFactories.add(var1.converterFactories.get(var2));
         }

         var2 = 0;
         var4 = var1.callAdapterFactories.size();

         for(var3 = this.platform.defaultCallAdapterFactoriesSize(); var2 < var4 - var3; ++var2) {
            this.callAdapterFactories.add(var1.callAdapterFactories.get(var2));
         }

         this.callbackExecutor = var1.callbackExecutor;
         this.validateEagerly = var1.validateEagerly;
      }

      public Builder addCallAdapterFactory(CallAdapter.Factory var1) {
         this.callAdapterFactories.add(Utils.checkNotNull(var1, "factory == null"));
         return this;
      }

      public Builder addConverterFactory(Converter.Factory var1) {
         this.converterFactories.add(Utils.checkNotNull(var1, "factory == null"));
         return this;
      }

      public Builder baseUrl(String var1) {
         Utils.checkNotNull(var1, "baseUrl == null");
         return this.baseUrl(HttpUrl.get(var1));
      }

      public Builder baseUrl(URL var1) {
         Utils.checkNotNull(var1, "baseUrl == null");
         return this.baseUrl(HttpUrl.get(var1.toString()));
      }

      public Builder baseUrl(HttpUrl var1) {
         Utils.checkNotNull(var1, "baseUrl == null");
         List var2 = var1.pathSegments();
         if ("".equals(var2.get(var2.size() - 1))) {
            this.baseUrl = var1;
            return this;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("baseUrl must end in /: ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }
      }

      public Retrofit build() {
         if (this.baseUrl != null) {
            okhttp3.Call.Factory var2 = this.callFactory;
            Object var1 = var2;
            if (var2 == null) {
               var1 = new OkHttpClient();
            }

            Executor var3 = this.callbackExecutor;
            Executor var5 = var3;
            if (var3 == null) {
               var5 = this.platform.defaultCallbackExecutor();
            }

            ArrayList var6 = new ArrayList(this.callAdapterFactories);
            var6.addAll(this.platform.defaultCallAdapterFactories(var5));
            ArrayList var4 = new ArrayList(this.converterFactories.size() + 1 + this.platform.defaultConverterFactoriesSize());
            var4.add(new BuiltInConverters());
            var4.addAll(this.converterFactories);
            var4.addAll(this.platform.defaultConverterFactories());
            return new Retrofit((okhttp3.Call.Factory)var1, this.baseUrl, Collections.unmodifiableList(var4), Collections.unmodifiableList(var6), var5, this.validateEagerly);
         } else {
            throw new IllegalStateException("Base URL required.");
         }
      }

      public List<CallAdapter.Factory> callAdapterFactories() {
         return this.callAdapterFactories;
      }

      public Builder callFactory(okhttp3.Call.Factory var1) {
         this.callFactory = (okhttp3.Call.Factory)Utils.checkNotNull(var1, "factory == null");
         return this;
      }

      public Builder callbackExecutor(Executor var1) {
         this.callbackExecutor = (Executor)Utils.checkNotNull(var1, "executor == null");
         return this;
      }

      public Builder client(OkHttpClient var1) {
         return this.callFactory((okhttp3.Call.Factory)Utils.checkNotNull(var1, "client == null"));
      }

      public List<Converter.Factory> converterFactories() {
         return this.converterFactories;
      }

      public Builder validateEagerly(boolean var1) {
         this.validateEagerly = var1;
         return this;
      }
   }
}
