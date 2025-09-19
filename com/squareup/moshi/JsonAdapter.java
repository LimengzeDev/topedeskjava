package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;

public abstract class JsonAdapter<T> {
   @CheckReturnValue
   public final JsonAdapter<T> failOnUnknown() {
      return new JsonAdapter<T>(this, this) {
         final JsonAdapter this$0;
         final JsonAdapter val$delegate;

         {
            this.this$0 = var1;
            this.val$delegate = var2;
         }

         @Nullable
         public T fromJson(JsonReader var1) throws IOException {
            boolean var2 = var1.failOnUnknown();
            var1.setFailOnUnknown(true);

            Object var3;
            try {
               var3 = this.val$delegate.fromJson(var1);
            } finally {
               var1.setFailOnUnknown(var2);
            }

            return var3;
         }

         boolean isLenient() {
            return this.val$delegate.isLenient();
         }

         public void toJson(JsonWriter var1, @Nullable T var2) throws IOException {
            this.val$delegate.toJson(var1, var2);
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.val$delegate);
            var1.append(".failOnUnknown()");
            return var1.toString();
         }
      };
   }

   @CheckReturnValue
   @Nullable
   public abstract T fromJson(JsonReader var1) throws IOException;

   @CheckReturnValue
   @Nullable
   public final T fromJson(String var1) throws IOException {
      JsonReader var2 = JsonReader.of((new Buffer()).writeUtf8(var1));
      Object var3 = this.fromJson(var2);
      if (!this.isLenient() && var2.peek() != JsonReader.Token.END_DOCUMENT) {
         throw new JsonDataException("JSON document was not fully consumed.");
      } else {
         return var3;
      }
   }

   @CheckReturnValue
   @Nullable
   public final T fromJson(BufferedSource var1) throws IOException {
      return this.fromJson(JsonReader.of(var1));
   }

   @CheckReturnValue
   @Nullable
   public final T fromJsonValue(@Nullable Object var1) {
      JsonValueReader var3 = new JsonValueReader(var1);

      try {
         var1 = this.fromJson((JsonReader)var3);
         return var1;
      } catch (IOException var2) {
         throw new AssertionError(var2);
      }
   }

   @CheckReturnValue
   public JsonAdapter<T> indent(String var1) {
      Objects.requireNonNull(var1, "indent == null");
      return new JsonAdapter<T>(this, this, var1) {
         final JsonAdapter this$0;
         final JsonAdapter val$delegate;
         final String val$indent;

         {
            this.this$0 = var1;
            this.val$delegate = var2;
            this.val$indent = var3;
         }

         @Nullable
         public T fromJson(JsonReader var1) throws IOException {
            return this.val$delegate.fromJson(var1);
         }

         boolean isLenient() {
            return this.val$delegate.isLenient();
         }

         public void toJson(JsonWriter var1, @Nullable T var2) throws IOException {
            String var3 = var1.getIndent();
            var1.setIndent(this.val$indent);

            try {
               this.val$delegate.toJson(var1, var2);
            } finally {
               var1.setIndent(var3);
            }

         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.val$delegate);
            var1.append(".indent(\"");
            var1.append(this.val$indent);
            var1.append("\")");
            return var1.toString();
         }
      };
   }

   boolean isLenient() {
      return false;
   }

   @CheckReturnValue
   public final JsonAdapter<T> lenient() {
      return new JsonAdapter<T>(this, this) {
         final JsonAdapter this$0;
         final JsonAdapter val$delegate;

         {
            this.this$0 = var1;
            this.val$delegate = var2;
         }

         @Nullable
         public T fromJson(JsonReader var1) throws IOException {
            boolean var2 = var1.isLenient();
            var1.setLenient(true);

            Object var3;
            try {
               var3 = this.val$delegate.fromJson(var1);
            } finally {
               var1.setLenient(var2);
            }

            return var3;
         }

         boolean isLenient() {
            return true;
         }

         public void toJson(JsonWriter var1, @Nullable T var2) throws IOException {
            boolean var3 = var1.isLenient();
            var1.setLenient(true);

            try {
               this.val$delegate.toJson(var1, var2);
            } finally {
               var1.setLenient(var3);
            }

         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.val$delegate);
            var1.append(".lenient()");
            return var1.toString();
         }
      };
   }

   @CheckReturnValue
   public final JsonAdapter<T> nonNull() {
      return new JsonAdapter<T>(this, this) {
         final JsonAdapter this$0;
         final JsonAdapter val$delegate;

         {
            this.this$0 = var1;
            this.val$delegate = var2;
         }

         @Nullable
         public T fromJson(JsonReader var1) throws IOException {
            if (var1.peek() != JsonReader.Token.NULL) {
               return this.val$delegate.fromJson(var1);
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unexpected null at ");
               var2.append(var1.getPath());
               throw new JsonDataException(var2.toString());
            }
         }

         boolean isLenient() {
            return this.val$delegate.isLenient();
         }

         public void toJson(JsonWriter var1, @Nullable T var2) throws IOException {
            if (var2 != null) {
               this.val$delegate.toJson(var1, var2);
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("Unexpected null at ");
               var3.append(var1.getPath());
               throw new JsonDataException(var3.toString());
            }
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.val$delegate);
            var1.append(".nonNull()");
            return var1.toString();
         }
      };
   }

   @CheckReturnValue
   public final JsonAdapter<T> nullSafe() {
      return new JsonAdapter<T>(this, this) {
         final JsonAdapter this$0;
         final JsonAdapter val$delegate;

         {
            this.this$0 = var1;
            this.val$delegate = var2;
         }

         @Nullable
         public T fromJson(JsonReader var1) throws IOException {
            return var1.peek() == JsonReader.Token.NULL ? var1.nextNull() : this.val$delegate.fromJson(var1);
         }

         boolean isLenient() {
            return this.val$delegate.isLenient();
         }

         public void toJson(JsonWriter var1, @Nullable T var2) throws IOException {
            if (var2 == null) {
               var1.nullValue();
            } else {
               this.val$delegate.toJson(var1, var2);
            }

         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.val$delegate);
            var1.append(".nullSafe()");
            return var1.toString();
         }
      };
   }

   @CheckReturnValue
   public final JsonAdapter<T> serializeNulls() {
      return new JsonAdapter<T>(this, this) {
         final JsonAdapter this$0;
         final JsonAdapter val$delegate;

         {
            this.this$0 = var1;
            this.val$delegate = var2;
         }

         @Nullable
         public T fromJson(JsonReader var1) throws IOException {
            return this.val$delegate.fromJson(var1);
         }

         boolean isLenient() {
            return this.val$delegate.isLenient();
         }

         public void toJson(JsonWriter var1, @Nullable T var2) throws IOException {
            boolean var3 = var1.getSerializeNulls();
            var1.setSerializeNulls(true);

            try {
               this.val$delegate.toJson(var1, var2);
            } finally {
               var1.setSerializeNulls(var3);
            }

         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.val$delegate);
            var1.append(".serializeNulls()");
            return var1.toString();
         }
      };
   }

   @CheckReturnValue
   public final String toJson(@Nullable T var1) {
      Buffer var2 = new Buffer();

      try {
         this.toJson((BufferedSink)var2, var1);
      } catch (IOException var3) {
         throw new AssertionError(var3);
      }

      return var2.readUtf8();
   }

   public abstract void toJson(JsonWriter var1, @Nullable T var2) throws IOException;

   public final void toJson(BufferedSink var1, @Nullable T var2) throws IOException {
      this.toJson(JsonWriter.of(var1), var2);
   }

   @CheckReturnValue
   @Nullable
   public final Object toJsonValue(@Nullable T var1) {
      JsonValueWriter var2 = new JsonValueWriter();

      try {
         this.toJson((JsonWriter)var2, var1);
         var1 = var2.root();
         return var1;
      } catch (IOException var3) {
         throw new AssertionError(var3);
      }
   }

   public interface Factory {
      @CheckReturnValue
      @Nullable
      JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3);
   }
}
