package io.sentry;

import java.util.Date;
import java.util.List;

public interface ISpan {
   void finish();

   void finish(SpanStatus var1);

   Object getData(String var1);

   String getDescription();

   String getOperation();

   SpanContext getSpanContext();

   SpanStatus getStatus();

   String getTag(String var1);

   Throwable getThrowable();

   boolean isFinished();

   void setData(String var1, Object var2);

   void setDescription(String var1);

   void setMeasurement(String var1, Number var2);

   void setMeasurement(String var1, Number var2, MeasurementUnit var3);

   void setOperation(String var1);

   void setStatus(SpanStatus var1);

   void setTag(String var1, String var2);

   void setThrowable(Throwable var1);

   ISpan startChild(String var1);

   ISpan startChild(String var1, String var2);

   ISpan startChild(String var1, String var2, Date var3);

   BaggageHeader toBaggageHeader(List<String> var1);

   SentryTraceHeader toSentryTrace();

   TraceContext traceContext();
}
