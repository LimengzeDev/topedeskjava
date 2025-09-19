package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

abstract class ParameterHandler<T> {
   abstract void apply(RequestBuilder var1, @Nullable T var2) throws IOException;

   final ParameterHandler<Object> array() {
      return new ParameterHandler<Object>(this) {
         final ParameterHandler this$0;

         {
            this.this$0 = var1;
         }

         void apply(RequestBuilder var1, @Nullable Object var2) throws IOException {
            if (var2 != null) {
               int var3 = 0;

               for(int var4 = Array.getLength(var2); var3 < var4; ++var3) {
                  this.this$0.apply(var1, Array.get(var2, var3));
               }

            }
         }
      };
   }

   final ParameterHandler<Iterable<T>> iterable() {
      return new ParameterHandler<Iterable<T>>(this) {
         final ParameterHandler this$0;

         {
            this.this$0 = var1;
         }

         void apply(RequestBuilder var1, @Nullable Iterable<T> var2) throws IOException {
            if (var2 != null) {
               Iterator var4 = var2.iterator();

               while(var4.hasNext()) {
                  Object var3 = var4.next();
                  this.this$0.apply(var1, var3);
               }

            }
         }
      };
   }

   static final class Body<T> extends ParameterHandler<T> {
      private final Converter<T, RequestBody> converter;
      private final Method method;
      private final int p;

      Body(Method var1, int var2, Converter<T, RequestBody> var3) {
         this.method = var1;
         this.p = var2;
         this.converter = var3;
      }

      void apply(RequestBuilder var1, @Nullable T var2) {
         if (var2 != null) {
            RequestBody var4;
            try {
               var4 = (RequestBody)this.converter.convert(var2);
            } catch (IOException var6) {
               Method var5 = this.method;
               int var3 = this.p;
               StringBuilder var7 = new StringBuilder();
               var7.append("Unable to convert ");
               var7.append(var2);
               var7.append(" to RequestBody");
               throw Utils.parameterError(var5, var6, var3, var7.toString());
            }

            var1.setBody(var4);
         } else {
            throw Utils.parameterError(this.method, this.p, "Body parameter value must not be null.");
         }
      }
   }

   static final class Field<T> extends ParameterHandler<T> {
      private final boolean encoded;
      private final String name;
      private final Converter<T, String> valueConverter;

      Field(String var1, Converter<T, String> var2, boolean var3) {
         this.name = (String)Utils.checkNotNull(var1, "name == null");
         this.valueConverter = var2;
         this.encoded = var3;
      }

      void apply(RequestBuilder var1, @Nullable T var2) throws IOException {
         if (var2 != null) {
            String var3 = (String)this.valueConverter.convert(var2);
            if (var3 != null) {
               var1.addFormField(this.name, var3, this.encoded);
            }
         }
      }
   }

   static final class FieldMap<T> extends ParameterHandler<Map<String, T>> {
      private final boolean encoded;
      private final Method method;
      private final int p;
      private final Converter<T, String> valueConverter;

      FieldMap(Method var1, int var2, Converter<T, String> var3, boolean var4) {
         this.method = var1;
         this.p = var2;
         this.valueConverter = var3;
         this.encoded = var4;
      }

      void apply(RequestBuilder var1, @Nullable Map<String, T> var2) throws IOException {
         if (var2 != null) {
            Iterator var5 = var2.entrySet().iterator();

            while(var5.hasNext()) {
               Map.Entry var4 = (Map.Entry)var5.next();
               String var9 = (String)var4.getKey();
               if (var9 == null) {
                  throw Utils.parameterError(this.method, this.p, "Field map contained null key.");
               }

               Object var10 = var4.getValue();
               int var3;
               if (var10 == null) {
                  Method var8 = this.method;
                  var3 = this.p;
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Field map contained null value for key '");
                  var11.append(var9);
                  var11.append("'.");
                  throw Utils.parameterError(var8, var3, var11.toString());
               }

               String var6 = (String)this.valueConverter.convert(var10);
               if (var6 == null) {
                  Method var12 = this.method;
                  var3 = this.p;
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Field map value '");
                  var7.append(var10);
                  var7.append("' converted to null by ");
                  var7.append(this.valueConverter.getClass().getName());
                  var7.append(" for key '");
                  var7.append(var9);
                  var7.append("'.");
                  throw Utils.parameterError(var12, var3, var7.toString());
               }

               var1.addFormField(var9, var6, this.encoded);
            }

         } else {
            throw Utils.parameterError(this.method, this.p, "Field map was null.");
         }
      }
   }

   static final class Header<T> extends ParameterHandler<T> {
      private final String name;
      private final Converter<T, String> valueConverter;

      Header(String var1, Converter<T, String> var2) {
         this.name = (String)Utils.checkNotNull(var1, "name == null");
         this.valueConverter = var2;
      }

      void apply(RequestBuilder var1, @Nullable T var2) throws IOException {
         if (var2 != null) {
            String var3 = (String)this.valueConverter.convert(var2);
            if (var3 != null) {
               var1.addHeader(this.name, var3);
            }
         }
      }
   }

   static final class HeaderMap<T> extends ParameterHandler<Map<String, T>> {
      private final Method method;
      private final int p;
      private final Converter<T, String> valueConverter;

      HeaderMap(Method var1, int var2, Converter<T, String> var3) {
         this.method = var1;
         this.p = var2;
         this.valueConverter = var3;
      }

      void apply(RequestBuilder var1, @Nullable Map<String, T> var2) throws IOException {
         if (var2 != null) {
            Iterator var4 = var2.entrySet().iterator();

            while(var4.hasNext()) {
               Map.Entry var5 = (Map.Entry)var4.next();
               String var7 = (String)var5.getKey();
               if (var7 == null) {
                  throw Utils.parameterError(this.method, this.p, "Header map contained null key.");
               }

               Object var9 = var5.getValue();
               if (var9 == null) {
                  Method var8 = this.method;
                  int var3 = this.p;
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Header map contained null value for key '");
                  var6.append(var7);
                  var6.append("'.");
                  throw Utils.parameterError(var8, var3, var6.toString());
               }

               var1.addHeader(var7, (String)this.valueConverter.convert(var9));
            }

         } else {
            throw Utils.parameterError(this.method, this.p, "Header map was null.");
         }
      }
   }

   static final class Headers extends ParameterHandler<okhttp3.Headers> {
      private final Method method;
      private final int p;

      Headers(Method var1, int var2) {
         this.method = var1;
         this.p = var2;
      }

      void apply(RequestBuilder var1, @Nullable okhttp3.Headers var2) {
         if (var2 != null) {
            var1.addHeaders(var2);
         } else {
            throw Utils.parameterError(this.method, this.p, "Headers parameter must not be null.");
         }
      }
   }

   static final class Part<T> extends ParameterHandler<T> {
      private final Converter<T, RequestBody> converter;
      private final okhttp3.Headers headers;
      private final Method method;
      private final int p;

      Part(Method var1, int var2, okhttp3.Headers var3, Converter<T, RequestBody> var4) {
         this.method = var1;
         this.p = var2;
         this.headers = var3;
         this.converter = var4;
      }

      void apply(RequestBuilder var1, @Nullable T var2) {
         if (var2 != null) {
            RequestBody var7;
            try {
               var7 = (RequestBody)this.converter.convert(var2);
            } catch (IOException var6) {
               Method var4 = this.method;
               int var3 = this.p;
               StringBuilder var5 = new StringBuilder();
               var5.append("Unable to convert ");
               var5.append(var2);
               var5.append(" to RequestBody");
               throw Utils.parameterError(var4, var3, var5.toString(), var6);
            }

            var1.addPart(this.headers, var7);
         }
      }
   }

   static final class PartMap<T> extends ParameterHandler<Map<String, T>> {
      private final Method method;
      private final int p;
      private final String transferEncoding;
      private final Converter<T, RequestBody> valueConverter;

      PartMap(Method var1, int var2, Converter<T, RequestBody> var3, String var4) {
         this.method = var1;
         this.p = var2;
         this.valueConverter = var3;
         this.transferEncoding = var4;
      }

      void apply(RequestBuilder var1, @Nullable Map<String, T> var2) throws IOException {
         if (var2 != null) {
            Iterator var4 = var2.entrySet().iterator();

            while(var4.hasNext()) {
               Map.Entry var5 = (Map.Entry)var4.next();
               String var8 = (String)var5.getKey();
               if (var8 == null) {
                  throw Utils.parameterError(this.method, this.p, "Part map contained null key.");
               }

               Object var10 = var5.getValue();
               if (var10 == null) {
                  Method var9 = this.method;
                  int var3 = this.p;
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Part map contained null value for key '");
                  var7.append(var8);
                  var7.append("'.");
                  throw Utils.parameterError(var9, var3, var7.toString());
               }

               StringBuilder var6 = new StringBuilder();
               var6.append("form-data; name=\"");
               var6.append(var8);
               var6.append("\"");
               var1.addPart(okhttp3.Headers.of("Content-Disposition", var6.toString(), "Content-Transfer-Encoding", this.transferEncoding), (RequestBody)this.valueConverter.convert(var10));
            }

         } else {
            throw Utils.parameterError(this.method, this.p, "Part map was null.");
         }
      }
   }

   static final class Path<T> extends ParameterHandler<T> {
      private final boolean encoded;
      private final Method method;
      private final String name;
      private final int p;
      private final Converter<T, String> valueConverter;

      Path(Method var1, int var2, String var3, Converter<T, String> var4, boolean var5) {
         this.method = var1;
         this.p = var2;
         this.name = (String)Utils.checkNotNull(var3, "name == null");
         this.valueConverter = var4;
         this.encoded = var5;
      }

      void apply(RequestBuilder var1, @Nullable T var2) throws IOException {
         if (var2 != null) {
            var1.addPathParam(this.name, (String)this.valueConverter.convert(var2), this.encoded);
         } else {
            Method var5 = this.method;
            int var3 = this.p;
            StringBuilder var4 = new StringBuilder();
            var4.append("Path parameter \"");
            var4.append(this.name);
            var4.append("\" value must not be null.");
            throw Utils.parameterError(var5, var3, var4.toString());
         }
      }
   }

   static final class Query<T> extends ParameterHandler<T> {
      private final boolean encoded;
      private final String name;
      private final Converter<T, String> valueConverter;

      Query(String var1, Converter<T, String> var2, boolean var3) {
         this.name = (String)Utils.checkNotNull(var1, "name == null");
         this.valueConverter = var2;
         this.encoded = var3;
      }

      void apply(RequestBuilder var1, @Nullable T var2) throws IOException {
         if (var2 != null) {
            String var3 = (String)this.valueConverter.convert(var2);
            if (var3 != null) {
               var1.addQueryParam(this.name, var3, this.encoded);
            }
         }
      }
   }

   static final class QueryMap<T> extends ParameterHandler<Map<String, T>> {
      private final boolean encoded;
      private final Method method;
      private final int p;
      private final Converter<T, String> valueConverter;

      QueryMap(Method var1, int var2, Converter<T, String> var3, boolean var4) {
         this.method = var1;
         this.p = var2;
         this.valueConverter = var3;
         this.encoded = var4;
      }

      void apply(RequestBuilder var1, @Nullable Map<String, T> var2) throws IOException {
         if (var2 != null) {
            Iterator var5 = var2.entrySet().iterator();

            while(var5.hasNext()) {
               Map.Entry var4 = (Map.Entry)var5.next();
               String var8 = (String)var4.getKey();
               if (var8 == null) {
                  throw Utils.parameterError(this.method, this.p, "Query map contained null key.");
               }

               Object var9 = var4.getValue();
               int var3;
               Method var7;
               if (var9 == null) {
                  var7 = this.method;
                  var3 = this.p;
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Query map contained null value for key '");
                  var10.append(var8);
                  var10.append("'.");
                  throw Utils.parameterError(var7, var3, var10.toString());
               }

               String var6 = (String)this.valueConverter.convert(var9);
               if (var6 == null) {
                  var7 = this.method;
                  var3 = this.p;
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Query map value '");
                  var11.append(var9);
                  var11.append("' converted to null by ");
                  var11.append(this.valueConverter.getClass().getName());
                  var11.append(" for key '");
                  var11.append(var8);
                  var11.append("'.");
                  throw Utils.parameterError(var7, var3, var11.toString());
               }

               var1.addQueryParam(var8, var6, this.encoded);
            }

         } else {
            throw Utils.parameterError(this.method, this.p, "Query map was null");
         }
      }
   }

   static final class QueryName<T> extends ParameterHandler<T> {
      private final boolean encoded;
      private final Converter<T, String> nameConverter;

      QueryName(Converter<T, String> var1, boolean var2) {
         this.nameConverter = var1;
         this.encoded = var2;
      }

      void apply(RequestBuilder var1, @Nullable T var2) throws IOException {
         if (var2 != null) {
            var1.addQueryParam((String)this.nameConverter.convert(var2), (String)null, this.encoded);
         }
      }
   }

   static final class RawPart extends ParameterHandler<MultipartBody.Part> {
      static final RawPart INSTANCE = new RawPart();

      private RawPart() {
      }

      void apply(RequestBuilder var1, @Nullable MultipartBody.Part var2) {
         if (var2 != null) {
            var1.addPart(var2);
         }

      }
   }

   static final class RelativeUrl extends ParameterHandler<Object> {
      private final Method method;
      private final int p;

      RelativeUrl(Method var1, int var2) {
         this.method = var1;
         this.p = var2;
      }

      void apply(RequestBuilder var1, @Nullable Object var2) {
         if (var2 != null) {
            var1.setRelativeUrl(var2);
         } else {
            throw Utils.parameterError(this.method, this.p, "@Url parameter is null.");
         }
      }
   }

   static final class Tag<T> extends ParameterHandler<T> {
      final Class<T> cls;

      Tag(Class<T> var1) {
         this.cls = var1;
      }

      void apply(RequestBuilder var1, @Nullable T var2) {
         var1.addTag(this.cls, var2);
      }
   }
}
