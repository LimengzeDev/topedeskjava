package io.sentry;

import io.sentry.clientreport.ClientReport;
import io.sentry.protocol.App;
import io.sentry.protocol.Browser;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Device;
import io.sentry.protocol.Gpu;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.Message;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkInfo;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryPackage;
import io.sentry.protocol.SentryRuntime;
import io.sentry.protocol.SentrySpan;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.Objects;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

public final class JsonSerializer implements ISerializer {
   private static final Charset UTF_8 = Charset.forName("UTF-8");
   private final Map<Class<?>, JsonDeserializer<?>> deserializersByClass;
   private final SentryOptions options;

   public JsonSerializer(SentryOptions var1) {
      this.options = var1;
      HashMap var2 = new HashMap();
      this.deserializersByClass = var2;
      var2.put(App.class, new App.Deserializer());
      var2.put(Breadcrumb.class, new Breadcrumb.Deserializer());
      var2.put(Browser.class, new Browser.Deserializer());
      var2.put(Contexts.class, new Contexts.Deserializer());
      var2.put(DebugImage.class, new DebugImage.Deserializer());
      var2.put(DebugMeta.class, new DebugMeta.Deserializer());
      var2.put(Device.class, new Device.Deserializer());
      var2.put(Device.DeviceOrientation.class, new Device.DeviceOrientation.Deserializer());
      var2.put(Gpu.class, new Gpu.Deserializer());
      var2.put(MeasurementValue.class, new MeasurementValue.Deserializer());
      var2.put(Mechanism.class, new Mechanism.Deserializer());
      var2.put(Message.class, new Message.Deserializer());
      var2.put(OperatingSystem.class, new OperatingSystem.Deserializer());
      var2.put(ProfilingTraceData.class, new ProfilingTraceData.Deserializer());
      var2.put(Request.class, new Request.Deserializer());
      var2.put(SdkInfo.class, new SdkInfo.Deserializer());
      var2.put(SdkVersion.class, new SdkVersion.Deserializer());
      var2.put(SentryEnvelopeHeader.class, new SentryEnvelopeHeader.Deserializer());
      var2.put(SentryEnvelopeItemHeader.class, new SentryEnvelopeItemHeader.Deserializer());
      var2.put(SentryEvent.class, new SentryEvent.Deserializer());
      var2.put(SentryException.class, new SentryException.Deserializer());
      var2.put(SentryItemType.class, new SentryItemType.Deserializer());
      var2.put(SentryLevel.class, new SentryLevel.Deserializer());
      var2.put(SentryPackage.class, new SentryPackage.Deserializer());
      var2.put(SentryRuntime.class, new SentryRuntime.Deserializer());
      var2.put(SentrySpan.class, new SentrySpan.Deserializer());
      var2.put(SentryStackFrame.class, new SentryStackFrame.Deserializer());
      var2.put(SentryStackTrace.class, new SentryStackTrace.Deserializer());
      var2.put(SentryThread.class, new SentryThread.Deserializer());
      var2.put(SentryTransaction.class, new SentryTransaction.Deserializer());
      var2.put(Session.class, new Session.Deserializer());
      var2.put(SpanContext.class, new SpanContext.Deserializer());
      var2.put(SpanId.class, new SpanId.Deserializer());
      var2.put(SpanStatus.class, new SpanStatus.Deserializer());
      var2.put(User.class, new User.Deserializer());
      var2.put(UserFeedback.class, new UserFeedback.Deserializer());
      var2.put(ClientReport.class, new ClientReport.Deserializer());
   }

   private String serializeToString(Object var1, boolean var2) throws IOException {
      StringWriter var4 = new StringWriter();
      JsonObjectWriter var3 = new JsonObjectWriter(var4, this.options.getMaxDepth());
      if (var2) {
         var3.setIndent("\t");
      }

      var3.value(this.options.getLogger(), var1);
      return var4.toString();
   }

   public <T> T deserialize(Reader param1, Class<T> param2) {
      // $FF: Couldn't be decompiled
   }

   public SentryEnvelope deserializeEnvelope(InputStream var1) {
      Objects.requireNonNull(var1, "The InputStream object is required.");

      try {
         SentryEnvelope var3 = this.options.getEnvelopeReader().read(var1);
         return var3;
      } catch (IOException var2) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error deserializing envelope.", (Throwable)var2);
         return null;
      }
   }

   public String serialize(Map<String, Object> var1) throws Exception {
      return this.serializeToString(var1, false);
   }

   public void serialize(SentryEnvelope param1, OutputStream param2) throws Exception {
      // $FF: Couldn't be decompiled
   }

   public <T> void serialize(T var1, Writer var2) throws IOException {
      Objects.requireNonNull(var1, "The entity is required.");
      Objects.requireNonNull(var2, "The Writer object is required.");
      if (this.options.getLogger().isEnabled(SentryLevel.DEBUG)) {
         String var3 = this.serializeToString(var1, true);
         this.options.getLogger().log(SentryLevel.DEBUG, "Serializing object: %s", var3);
      }

      (new JsonObjectWriter(var2, this.options.getMaxDepth())).value(this.options.getLogger(), var1);
      var2.flush();
   }
}
