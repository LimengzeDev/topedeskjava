package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.SpanContext;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Contexts extends ConcurrentHashMap<String, Object> implements JsonSerializable {
   private static final long serialVersionUID = 252445813254943011L;

   public Contexts() {
   }

   public Contexts(Contexts var1) {
      Iterator var4 = var1.entrySet().iterator();

      while(true) {
         while(true) {
            Map.Entry var3;
            do {
               if (!var4.hasNext()) {
                  return;
               }

               var3 = (Map.Entry)var4.next();
            } while(var3 == null);

            Object var2 = var3.getValue();
            if ("app".equals(var3.getKey()) && var2 instanceof App) {
               this.setApp(new App((App)var2));
            } else if ("browser".equals(var3.getKey()) && var2 instanceof Browser) {
               this.setBrowser(new Browser((Browser)var2));
            } else if ("device".equals(var3.getKey()) && var2 instanceof Device) {
               this.setDevice(new Device((Device)var2));
            } else if ("os".equals(var3.getKey()) && var2 instanceof OperatingSystem) {
               this.setOperatingSystem(new OperatingSystem((OperatingSystem)var2));
            } else if ("runtime".equals(var3.getKey()) && var2 instanceof SentryRuntime) {
               this.setRuntime(new SentryRuntime((SentryRuntime)var2));
            } else if ("gpu".equals(var3.getKey()) && var2 instanceof Gpu) {
               this.setGpu(new Gpu((Gpu)var2));
            } else if ("trace".equals(var3.getKey()) && var2 instanceof SpanContext) {
               this.setTrace(new SpanContext((SpanContext)var2));
            } else if ("response".equals(var3.getKey()) && var2 instanceof Response) {
               this.setResponse(new Response((Response)var2));
            } else {
               this.put((String)var3.getKey(), var2);
            }
         }
      }
   }

   private <T> T toContextType(String var1, Class<T> var2) {
      Object var3 = this.get(var1);
      if (var2.isInstance(var3)) {
         var3 = var2.cast(var3);
      } else {
         var3 = null;
      }

      return var3;
   }

   public App getApp() {
      return (App)this.toContextType("app", App.class);
   }

   public Browser getBrowser() {
      return (Browser)this.toContextType("browser", Browser.class);
   }

   public Device getDevice() {
      return (Device)this.toContextType("device", Device.class);
   }

   public Gpu getGpu() {
      return (Gpu)this.toContextType("gpu", Gpu.class);
   }

   public OperatingSystem getOperatingSystem() {
      return (OperatingSystem)this.toContextType("os", OperatingSystem.class);
   }

   public Response getResponse() {
      return (Response)this.toContextType("response", Response.class);
   }

   public SentryRuntime getRuntime() {
      return (SentryRuntime)this.toContextType("runtime", SentryRuntime.class);
   }

   public SpanContext getTrace() {
      return (SpanContext)this.toContextType("trace", SpanContext.class);
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      ArrayList var3 = Collections.list(this.keys());
      Collections.sort(var3);
      Iterator var6 = var3.iterator();

      while(var6.hasNext()) {
         String var5 = (String)var6.next();
         Object var4 = this.get(var5);
         if (var4 != null) {
            var1.name(var5).value(var2, var4);
         }
      }

      var1.endObject();
   }

   public void setApp(App var1) {
      this.put("app", var1);
   }

   public void setBrowser(Browser var1) {
      this.put("browser", var1);
   }

   public void setDevice(Device var1) {
      this.put("device", var1);
   }

   public void setGpu(Gpu var1) {
      this.put("gpu", var1);
   }

   public void setOperatingSystem(OperatingSystem var1) {
      this.put("os", var1);
   }

   public void setResponse(Response var1) {
      this.put("response", var1);
   }

   public void setRuntime(SentryRuntime var1) {
      this.put("runtime", var1);
   }

   public void setTrace(SpanContext var1) {
      Objects.requireNonNull(var1, "traceContext is required");
      this.put("trace", var1);
   }

   public static final class Deserializer implements JsonDeserializer<Contexts> {
      public Contexts deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         Contexts var4 = new Contexts();
         var1.beginObject();

         while(var1.peek() == JsonToken.NAME) {
            String var6 = var1.nextName();
            var6.hashCode();
            switch (var6) {
               case "device":
                  var4.setDevice((new Device.Deserializer()).deserialize(var1, var2));
                  break;
               case "response":
                  var4.setResponse((new Response.Deserializer()).deserialize(var1, var2));
                  break;
               case "os":
                  var4.setOperatingSystem((new OperatingSystem.Deserializer()).deserialize(var1, var2));
                  break;
               case "app":
                  var4.setApp((new App.Deserializer()).deserialize(var1, var2));
                  break;
               case "gpu":
                  var4.setGpu((new Gpu.Deserializer()).deserialize(var1, var2));
                  break;
               case "trace":
                  var4.setTrace((new SpanContext.Deserializer()).deserialize(var1, var2));
                  break;
               case "browser":
                  var4.setBrowser((new Browser.Deserializer()).deserialize(var1, var2));
                  break;
               case "runtime":
                  var4.setRuntime((new SentryRuntime.Deserializer()).deserialize(var1, var2));
                  break;
               default:
                  Object var5 = var1.nextObjectOrNull();
                  if (var5 != null) {
                     var4.put(var6, var5);
                  }
            }
         }

         var1.endObject();
         return var4;
      }
   }
}
