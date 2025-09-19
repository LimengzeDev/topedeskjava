package io.sentry;

public interface JsonDeserializer<T> {
   T deserialize(JsonObjectReader var1, ILogger var2) throws Exception;
}
