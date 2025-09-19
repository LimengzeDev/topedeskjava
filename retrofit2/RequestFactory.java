package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import kotlin.coroutines.Continuation;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.QueryName;
import retrofit2.http.Tag;
import retrofit2.http.Url;

final class RequestFactory {
   private final HttpUrl baseUrl;
   @Nullable
   private final MediaType contentType;
   private final boolean hasBody;
   @Nullable
   private final Headers headers;
   final String httpMethod;
   private final boolean isFormEncoded;
   final boolean isKotlinSuspendFunction;
   private final boolean isMultipart;
   private final Method method;
   private final ParameterHandler<?>[] parameterHandlers;
   @Nullable
   private final String relativeUrl;

   RequestFactory(Builder var1) {
      this.method = var1.method;
      this.baseUrl = var1.retrofit.baseUrl;
      this.httpMethod = var1.httpMethod;
      this.relativeUrl = var1.relativeUrl;
      this.headers = var1.headers;
      this.contentType = var1.contentType;
      this.hasBody = var1.hasBody;
      this.isFormEncoded = var1.isFormEncoded;
      this.isMultipart = var1.isMultipart;
      this.parameterHandlers = var1.parameterHandlers;
      this.isKotlinSuspendFunction = var1.isKotlinSuspendFunction;
   }

   static RequestFactory parseAnnotations(Retrofit var0, Method var1) {
      return (new Builder(var0, var1)).build();
   }

   Request create(Object[] var1) throws IOException {
      ParameterHandler[] var4 = this.parameterHandlers;
      int var3 = var1.length;
      if (var3 != var4.length) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Argument count (");
         var7.append(var3);
         var7.append(") doesn't match expected count (");
         var7.append(var4.length);
         var7.append(")");
         throw new IllegalArgumentException(var7.toString());
      } else {
         RequestBuilder var5 = new RequestBuilder(this.httpMethod, this.baseUrl, this.relativeUrl, this.headers, this.contentType, this.hasBody, this.isFormEncoded, this.isMultipart);
         int var2 = var3;
         if (this.isKotlinSuspendFunction) {
            var2 = var3 - 1;
         }

         ArrayList var6 = new ArrayList(var2);

         for(var3 = 0; var3 < var2; ++var3) {
            var6.add(var1[var3]);
            var4[var3].apply(var5, var1[var3]);
         }

         return var5.get().tag(Invocation.class, new Invocation(this.method, var6)).build();
      }
   }

   static final class Builder {
      private static final String PARAM = "[a-zA-Z][a-zA-Z0-9_-]*";
      private static final Pattern PARAM_NAME_REGEX = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
      private static final Pattern PARAM_URL_REGEX = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
      @Nullable
      MediaType contentType;
      boolean gotBody;
      boolean gotField;
      boolean gotPart;
      boolean gotPath;
      boolean gotQuery;
      boolean gotQueryMap;
      boolean gotQueryName;
      boolean gotUrl;
      boolean hasBody;
      @Nullable
      Headers headers;
      @Nullable
      String httpMethod;
      boolean isFormEncoded;
      boolean isKotlinSuspendFunction;
      boolean isMultipart;
      final Method method;
      final Annotation[] methodAnnotations;
      final Annotation[][] parameterAnnotationsArray;
      @Nullable
      ParameterHandler<?>[] parameterHandlers;
      final Type[] parameterTypes;
      @Nullable
      String relativeUrl;
      @Nullable
      Set<String> relativeUrlParamNames;
      final Retrofit retrofit;

      Builder(Retrofit var1, Method var2) {
         this.retrofit = var1;
         this.method = var2;
         this.methodAnnotations = var2.getAnnotations();
         this.parameterTypes = var2.getGenericParameterTypes();
         this.parameterAnnotationsArray = var2.getParameterAnnotations();
      }

      private static Class<?> boxIfPrimitive(Class<?> var0) {
         if (Boolean.TYPE == var0) {
            return Boolean.class;
         } else if (Byte.TYPE == var0) {
            return Byte.class;
         } else if (Character.TYPE == var0) {
            return Character.class;
         } else if (Double.TYPE == var0) {
            return Double.class;
         } else if (Float.TYPE == var0) {
            return Float.class;
         } else if (Integer.TYPE == var0) {
            return Integer.class;
         } else if (Long.TYPE == var0) {
            return Long.class;
         } else {
            Class var1 = var0;
            if (Short.TYPE == var0) {
               var1 = Short.class;
            }

            return var1;
         }
      }

      private Headers parseHeaders(String[] var1) {
         Headers.Builder var5 = new Headers.Builder();
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            String var6 = var1[var2];
            int var4 = var6.indexOf(58);
            if (var4 == -1 || var4 == 0 || var4 == var6.length() - 1) {
               throw Utils.methodError(this.method, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", var6);
            }

            String var7 = var6.substring(0, var4);
            var6 = var6.substring(var4 + 1).trim();
            if ("Content-Type".equalsIgnoreCase(var7)) {
               try {
                  this.contentType = MediaType.get(var6);
               } catch (IllegalArgumentException var8) {
                  throw Utils.methodError(this.method, var8, "Malformed content type: %s", var6);
               }
            } else {
               var5.add(var7, var6);
            }
         }

         return var5.build();
      }

      private void parseHttpMethodAndPath(String var1, String var2, boolean var3) {
         String var5 = this.httpMethod;
         if (var5 == null) {
            this.httpMethod = var1;
            this.hasBody = var3;
            if (!var2.isEmpty()) {
               int var4 = var2.indexOf(63);
               if (var4 != -1 && var4 < var2.length() - 1) {
                  var1 = var2.substring(var4 + 1);
                  if (PARAM_URL_REGEX.matcher(var1).find()) {
                     throw Utils.methodError(this.method, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", var1);
                  }
               }

               this.relativeUrl = var2;
               this.relativeUrlParamNames = parsePathParameters(var2);
            }
         } else {
            throw Utils.methodError(this.method, "Only one HTTP method is allowed. Found: %s and %s.", var5, var1);
         }
      }

      private void parseMethodAnnotation(Annotation var1) {
         if (var1 instanceof DELETE) {
            this.parseHttpMethodAndPath("DELETE", ((DELETE)var1).value(), false);
         } else if (var1 instanceof GET) {
            this.parseHttpMethodAndPath("GET", ((GET)var1).value(), false);
         } else if (var1 instanceof HEAD) {
            this.parseHttpMethodAndPath("HEAD", ((HEAD)var1).value(), false);
         } else if (var1 instanceof PATCH) {
            this.parseHttpMethodAndPath("PATCH", ((PATCH)var1).value(), true);
         } else if (var1 instanceof POST) {
            this.parseHttpMethodAndPath("POST", ((POST)var1).value(), true);
         } else if (var1 instanceof PUT) {
            this.parseHttpMethodAndPath("PUT", ((PUT)var1).value(), true);
         } else if (var1 instanceof OPTIONS) {
            this.parseHttpMethodAndPath("OPTIONS", ((OPTIONS)var1).value(), false);
         } else if (var1 instanceof HTTP) {
            HTTP var2 = (HTTP)var1;
            this.parseHttpMethodAndPath(var2.method(), var2.path(), var2.hasBody());
         } else if (var1 instanceof retrofit2.http.Headers) {
            String[] var3 = ((retrofit2.http.Headers)var1).value();
            if (var3.length == 0) {
               throw Utils.methodError(this.method, "@Headers annotation is empty.");
            }

            this.headers = this.parseHeaders(var3);
         } else if (var1 instanceof Multipart) {
            if (this.isFormEncoded) {
               throw Utils.methodError(this.method, "Only one encoding annotation is allowed.");
            }

            this.isMultipart = true;
         } else if (var1 instanceof FormUrlEncoded) {
            if (this.isMultipart) {
               throw Utils.methodError(this.method, "Only one encoding annotation is allowed.");
            }

            this.isFormEncoded = true;
         }

      }

      @Nullable
      private ParameterHandler<?> parseParameter(int var1, Type var2, @Nullable Annotation[] var3, boolean var4) {
         ParameterHandler var8;
         if (var3 != null) {
            int var6 = var3.length;
            ParameterHandler var7 = null;
            int var5 = 0;

            while(true) {
               var8 = var7;
               if (var5 >= var6) {
                  break;
               }

               var8 = this.parseParameterAnnotation(var1, var2, var3, var3[var5]);
               if (var8 != null) {
                  if (var7 != null) {
                     throw Utils.parameterError(this.method, var1, "Multiple Retrofit annotations found, only one allowed.");
                  }

                  var7 = var8;
               }

               ++var5;
            }
         } else {
            var8 = null;
         }

         if (var8 == null) {
            if (var4) {
               try {
                  if (Utils.getRawType(var2) == Continuation.class) {
                     this.isKotlinSuspendFunction = true;
                     return null;
                  }
               } catch (NoClassDefFoundError var9) {
               }
            }

            throw Utils.parameterError(this.method, var1, "No Retrofit annotation found.");
         } else {
            return var8;
         }
      }

      @Nullable
      private ParameterHandler<?> parseParameterAnnotation(int var1, Type var2, Annotation[] var3, Annotation var4) {
         if (!(var4 instanceof Url)) {
            Converter var14;
            String var22;
            if (var4 instanceof Path) {
               this.validateResolvableType(var1, var2);
               if (!this.gotQuery) {
                  if (!this.gotQueryName) {
                     if (!this.gotQueryMap) {
                        if (!this.gotUrl) {
                           if (this.relativeUrl != null) {
                              this.gotPath = true;
                              Path var30 = (Path)var4;
                              var22 = var30.value();
                              this.validatePathName(var1, var22);
                              var14 = this.retrofit.stringConverter(var2, var3);
                              return new ParameterHandler.Path(this.method, var1, var22, var14, var30.encoded());
                           } else {
                              throw Utils.parameterError(this.method, var1, "@Path can only be used with relative url on @%s", this.httpMethod);
                           }
                        } else {
                           throw Utils.parameterError(this.method, var1, "@Path parameters may not be used with @Url.");
                        }
                     } else {
                        throw Utils.parameterError(this.method, var1, "A @Path parameter must not come after a @QueryMap.");
                     }
                  } else {
                     throw Utils.parameterError(this.method, var1, "A @Path parameter must not come after a @QueryName.");
                  }
               } else {
                  throw Utils.parameterError(this.method, var1, "A @Path parameter must not come after a @Query.");
               }
            } else {
               boolean var6;
               Class var7;
               Class var11;
               Method var19;
               StringBuilder var20;
               if (var4 instanceof Query) {
                  this.validateResolvableType(var1, var2);
                  Query var29 = (Query)var4;
                  var22 = var29.value();
                  var6 = var29.encoded();
                  var7 = Utils.getRawType(var2);
                  this.gotQuery = true;
                  if (Iterable.class.isAssignableFrom(var7)) {
                     if (var2 instanceof ParameterizedType) {
                        var2 = Utils.getParameterUpperBound(0, (ParameterizedType)var2);
                        return (new ParameterHandler.Query(var22, this.retrofit.stringConverter(var2, var3), var6)).iterable();
                     } else {
                        var19 = this.method;
                        var20 = new StringBuilder();
                        var20.append(var7.getSimpleName());
                        var20.append(" must include generic type (e.g., ");
                        var20.append(var7.getSimpleName());
                        var20.append("<String>)");
                        throw Utils.parameterError(var19, var1, var20.toString());
                     }
                  } else if (var7.isArray()) {
                     var11 = boxIfPrimitive(var7.getComponentType());
                     return (new ParameterHandler.Query(var22, this.retrofit.stringConverter(var11, var3), var6)).array();
                  } else {
                     return new ParameterHandler.Query(var22, this.retrofit.stringConverter(var2, var3), var6);
                  }
               } else {
                  StringBuilder var13;
                  Class var18;
                  Method var23;
                  if (var4 instanceof QueryName) {
                     this.validateResolvableType(var1, var2);
                     var6 = ((QueryName)var4).encoded();
                     var18 = Utils.getRawType(var2);
                     this.gotQueryName = true;
                     if (Iterable.class.isAssignableFrom(var18)) {
                        if (var2 instanceof ParameterizedType) {
                           var2 = Utils.getParameterUpperBound(0, (ParameterizedType)var2);
                           return (new ParameterHandler.QueryName(this.retrofit.stringConverter(var2, var3), var6)).iterable();
                        } else {
                           var23 = this.method;
                           var13 = new StringBuilder();
                           var13.append(var18.getSimpleName());
                           var13.append(" must include generic type (e.g., ");
                           var13.append(var18.getSimpleName());
                           var13.append("<String>)");
                           throw Utils.parameterError(var23, var1, var13.toString());
                        }
                     } else if (var18.isArray()) {
                        var11 = boxIfPrimitive(var18.getComponentType());
                        return (new ParameterHandler.QueryName(this.retrofit.stringConverter(var11, var3), var6)).array();
                     } else {
                        return new ParameterHandler.QueryName(this.retrofit.stringConverter(var2, var3), var6);
                     }
                  } else {
                     Method var16;
                     ParameterizedType var25;
                     if (var4 instanceof QueryMap) {
                        this.validateResolvableType(var1, var2);
                        var7 = Utils.getRawType(var2);
                        this.gotQueryMap = true;
                        if (Map.class.isAssignableFrom(var7)) {
                           var2 = Utils.getSupertype(var2, var7, Map.class);
                           if (var2 instanceof ParameterizedType) {
                              var25 = (ParameterizedType)var2;
                              var2 = Utils.getParameterUpperBound(0, var25);
                              if (String.class == var2) {
                                 var2 = Utils.getParameterUpperBound(1, var25);
                                 var14 = this.retrofit.stringConverter(var2, var3);
                                 return new ParameterHandler.QueryMap(this.method, var1, var14, ((QueryMap)var4).encoded());
                              } else {
                                 var16 = this.method;
                                 var13 = new StringBuilder();
                                 var13.append("@QueryMap keys must be of type String: ");
                                 var13.append(var2);
                                 throw Utils.parameterError(var16, var1, var13.toString());
                              }
                           } else {
                              throw Utils.parameterError(this.method, var1, "Map must include generic types (e.g., Map<String, String>)");
                           }
                        } else {
                           throw Utils.parameterError(this.method, var1, "@QueryMap parameter type must be Map.");
                        }
                     } else if (var4 instanceof Header) {
                        this.validateResolvableType(var1, var2);
                        var22 = ((Header)var4).value();
                        var7 = Utils.getRawType(var2);
                        if (Iterable.class.isAssignableFrom(var7)) {
                           if (var2 instanceof ParameterizedType) {
                              var2 = Utils.getParameterUpperBound(0, (ParameterizedType)var2);
                              return (new ParameterHandler.Header(var22, this.retrofit.stringConverter(var2, var3))).iterable();
                           } else {
                              var19 = this.method;
                              var20 = new StringBuilder();
                              var20.append(var7.getSimpleName());
                              var20.append(" must include generic type (e.g., ");
                              var20.append(var7.getSimpleName());
                              var20.append("<String>)");
                              throw Utils.parameterError(var19, var1, var20.toString());
                           }
                        } else if (var7.isArray()) {
                           var11 = boxIfPrimitive(var7.getComponentType());
                           return (new ParameterHandler.Header(var22, this.retrofit.stringConverter(var11, var3))).array();
                        } else {
                           return new ParameterHandler.Header(var22, this.retrofit.stringConverter(var2, var3));
                        }
                     } else {
                        StringBuilder var21;
                        if (var4 instanceof HeaderMap) {
                           if (var2 == Headers.class) {
                              return new ParameterHandler.Headers(this.method, var1);
                           } else {
                              this.validateResolvableType(var1, var2);
                              var18 = Utils.getRawType(var2);
                              if (Map.class.isAssignableFrom(var18)) {
                                 var2 = Utils.getSupertype(var2, var18, Map.class);
                                 if (var2 instanceof ParameterizedType) {
                                    ParameterizedType var24 = (ParameterizedType)var2;
                                    var2 = Utils.getParameterUpperBound(0, var24);
                                    if (String.class == var2) {
                                       var2 = Utils.getParameterUpperBound(1, var24);
                                       var14 = this.retrofit.stringConverter(var2, var3);
                                       return new ParameterHandler.HeaderMap(this.method, var1, var14);
                                    } else {
                                       var19 = this.method;
                                       var21 = new StringBuilder();
                                       var21.append("@HeaderMap keys must be of type String: ");
                                       var21.append(var2);
                                       throw Utils.parameterError(var19, var1, var21.toString());
                                    }
                                 } else {
                                    throw Utils.parameterError(this.method, var1, "Map must include generic types (e.g., Map<String, String>)");
                                 }
                              } else {
                                 throw Utils.parameterError(this.method, var1, "@HeaderMap parameter type must be Map.");
                              }
                           }
                        } else if (var4 instanceof Field) {
                           this.validateResolvableType(var1, var2);
                           if (this.isFormEncoded) {
                              Field var28 = (Field)var4;
                              var22 = var28.value();
                              var6 = var28.encoded();
                              this.gotField = true;
                              var7 = Utils.getRawType(var2);
                              if (Iterable.class.isAssignableFrom(var7)) {
                                 if (var2 instanceof ParameterizedType) {
                                    var2 = Utils.getParameterUpperBound(0, (ParameterizedType)var2);
                                    return (new ParameterHandler.Field(var22, this.retrofit.stringConverter(var2, var3), var6)).iterable();
                                 } else {
                                    var19 = this.method;
                                    var20 = new StringBuilder();
                                    var20.append(var7.getSimpleName());
                                    var20.append(" must include generic type (e.g., ");
                                    var20.append(var7.getSimpleName());
                                    var20.append("<String>)");
                                    throw Utils.parameterError(var19, var1, var20.toString());
                                 }
                              } else if (var7.isArray()) {
                                 var11 = boxIfPrimitive(var7.getComponentType());
                                 return (new ParameterHandler.Field(var22, this.retrofit.stringConverter(var11, var3), var6)).array();
                              } else {
                                 return new ParameterHandler.Field(var22, this.retrofit.stringConverter(var2, var3), var6);
                              }
                           } else {
                              throw Utils.parameterError(this.method, var1, "@Field parameters can only be used with form encoding.");
                           }
                        } else if (var4 instanceof FieldMap) {
                           this.validateResolvableType(var1, var2);
                           if (this.isFormEncoded) {
                              var7 = Utils.getRawType(var2);
                              if (Map.class.isAssignableFrom(var7)) {
                                 var2 = Utils.getSupertype(var2, var7, Map.class);
                                 if (var2 instanceof ParameterizedType) {
                                    var25 = (ParameterizedType)var2;
                                    var2 = Utils.getParameterUpperBound(0, var25);
                                    if (String.class == var2) {
                                       var2 = Utils.getParameterUpperBound(1, var25);
                                       var14 = this.retrofit.stringConverter(var2, var3);
                                       this.gotField = true;
                                       return new ParameterHandler.FieldMap(this.method, var1, var14, ((FieldMap)var4).encoded());
                                    } else {
                                       var19 = this.method;
                                       var21 = new StringBuilder();
                                       var21.append("@FieldMap keys must be of type String: ");
                                       var21.append(var2);
                                       throw Utils.parameterError(var19, var1, var21.toString());
                                    }
                                 } else {
                                    throw Utils.parameterError(this.method, var1, "Map must include generic types (e.g., Map<String, String>)");
                                 }
                              } else {
                                 throw Utils.parameterError(this.method, var1, "@FieldMap parameter type must be Map.");
                              }
                           } else {
                              throw Utils.parameterError(this.method, var1, "@FieldMap parameters can only be used with form encoding.");
                           }
                        } else if (var4 instanceof Part) {
                           this.validateResolvableType(var1, var2);
                           if (this.isMultipart) {
                              Part var9 = (Part)var4;
                              this.gotPart = true;
                              String var8 = var9.value();
                              var18 = Utils.getRawType(var2);
                              if (var8.isEmpty()) {
                                 if (Iterable.class.isAssignableFrom(var18)) {
                                    if (var2 instanceof ParameterizedType) {
                                       if (MultipartBody.Part.class.isAssignableFrom(Utils.getRawType(Utils.getParameterUpperBound(0, (ParameterizedType)var2)))) {
                                          return ParameterHandler.RawPart.INSTANCE.iterable();
                                       } else {
                                          throw Utils.parameterError(this.method, var1, "@Part annotation must supply a name or use MultipartBody.Part parameter type.");
                                       }
                                    } else {
                                       var23 = this.method;
                                       var13 = new StringBuilder();
                                       var13.append(var18.getSimpleName());
                                       var13.append(" must include generic type (e.g., ");
                                       var13.append(var18.getSimpleName());
                                       var13.append("<String>)");
                                       throw Utils.parameterError(var23, var1, var13.toString());
                                    }
                                 } else if (var18.isArray()) {
                                    if (MultipartBody.Part.class.isAssignableFrom(var18.getComponentType())) {
                                       return ParameterHandler.RawPart.INSTANCE.array();
                                    } else {
                                       throw Utils.parameterError(this.method, var1, "@Part annotation must supply a name or use MultipartBody.Part parameter type.");
                                    }
                                 } else if (MultipartBody.Part.class.isAssignableFrom(var18)) {
                                    return ParameterHandler.RawPart.INSTANCE;
                                 } else {
                                    throw Utils.parameterError(this.method, var1, "@Part annotation must supply a name or use MultipartBody.Part parameter type.");
                                 }
                              } else {
                                 StringBuilder var26 = new StringBuilder();
                                 var26.append("form-data; name=\"");
                                 var26.append(var8);
                                 var26.append("\"");
                                 Headers var27 = Headers.of("Content-Disposition", var26.toString(), "Content-Transfer-Encoding", var9.encoding());
                                 if (Iterable.class.isAssignableFrom(var18)) {
                                    if (var2 instanceof ParameterizedType) {
                                       var2 = Utils.getParameterUpperBound(0, (ParameterizedType)var2);
                                       if (!MultipartBody.Part.class.isAssignableFrom(Utils.getRawType(var2))) {
                                          var14 = this.retrofit.requestBodyConverter(var2, var3, this.methodAnnotations);
                                          return (new ParameterHandler.Part(this.method, var1, var27, var14)).iterable();
                                       } else {
                                          throw Utils.parameterError(this.method, var1, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.");
                                       }
                                    } else {
                                       var19 = this.method;
                                       var20 = new StringBuilder();
                                       var20.append(var18.getSimpleName());
                                       var20.append(" must include generic type (e.g., ");
                                       var20.append(var18.getSimpleName());
                                       var20.append("<String>)");
                                       throw Utils.parameterError(var19, var1, var20.toString());
                                    }
                                 } else if (var18.isArray()) {
                                    var11 = boxIfPrimitive(var18.getComponentType());
                                    if (!MultipartBody.Part.class.isAssignableFrom(var11)) {
                                       var14 = this.retrofit.requestBodyConverter(var11, var3, this.methodAnnotations);
                                       return (new ParameterHandler.Part(this.method, var1, var27, var14)).array();
                                    } else {
                                       throw Utils.parameterError(this.method, var1, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.");
                                    }
                                 } else if (!MultipartBody.Part.class.isAssignableFrom(var18)) {
                                    var14 = this.retrofit.requestBodyConverter(var2, var3, this.methodAnnotations);
                                    return new ParameterHandler.Part(this.method, var1, var27, var14);
                                 } else {
                                    throw Utils.parameterError(this.method, var1, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.");
                                 }
                              }
                           } else {
                              throw Utils.parameterError(this.method, var1, "@Part parameters can only be used with multipart encoding.");
                           }
                        } else if (var4 instanceof PartMap) {
                           this.validateResolvableType(var1, var2);
                           if (this.isMultipart) {
                              this.gotPart = true;
                              var7 = Utils.getRawType(var2);
                              if (Map.class.isAssignableFrom(var7)) {
                                 var2 = Utils.getSupertype(var2, var7, Map.class);
                                 if (var2 instanceof ParameterizedType) {
                                    var25 = (ParameterizedType)var2;
                                    var2 = Utils.getParameterUpperBound(0, var25);
                                    if (String.class == var2) {
                                       var2 = Utils.getParameterUpperBound(1, var25);
                                       if (!MultipartBody.Part.class.isAssignableFrom(Utils.getRawType(var2))) {
                                          var14 = this.retrofit.requestBodyConverter(var2, var3, this.methodAnnotations);
                                          PartMap var17 = (PartMap)var4;
                                          return new ParameterHandler.PartMap(this.method, var1, var14, var17.encoding());
                                       } else {
                                          throw Utils.parameterError(this.method, var1, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.");
                                       }
                                    } else {
                                       var16 = this.method;
                                       var13 = new StringBuilder();
                                       var13.append("@PartMap keys must be of type String: ");
                                       var13.append(var2);
                                       throw Utils.parameterError(var16, var1, var13.toString());
                                    }
                                 } else {
                                    throw Utils.parameterError(this.method, var1, "Map must include generic types (e.g., Map<String, String>)");
                                 }
                              } else {
                                 throw Utils.parameterError(this.method, var1, "@PartMap parameter type must be Map.");
                              }
                           } else {
                              throw Utils.parameterError(this.method, var1, "@PartMap parameters can only be used with multipart encoding.");
                           }
                        } else if (var4 instanceof Body) {
                           this.validateResolvableType(var1, var2);
                           if (!this.isFormEncoded && !this.isMultipart) {
                              if (!this.gotBody) {
                                 Converter var15;
                                 try {
                                    var15 = this.retrofit.requestBodyConverter(var2, var3, this.methodAnnotations);
                                 } catch (RuntimeException var10) {
                                    throw Utils.parameterError(this.method, var10, var1, "Unable to create @Body converter for %s", var2);
                                 }

                                 this.gotBody = true;
                                 return new ParameterHandler.Body(this.method, var1, var15);
                              } else {
                                 throw Utils.parameterError(this.method, var1, "Multiple @Body method annotations found.");
                              }
                           } else {
                              throw Utils.parameterError(this.method, var1, "@Body parameters cannot be used with form or multi-part encoding.");
                           }
                        } else if (var4 instanceof Tag) {
                           this.validateResolvableType(var1, var2);
                           var11 = Utils.getRawType(var2);

                           for(int var5 = var1 - 1; var5 >= 0; --var5) {
                              ParameterHandler var12 = this.parameterHandlers[var5];
                              if (var12 instanceof ParameterHandler.Tag && ((ParameterHandler.Tag)var12).cls.equals(var11)) {
                                 var16 = this.method;
                                 var13 = new StringBuilder();
                                 var13.append("@Tag type ");
                                 var13.append(var11.getName());
                                 var13.append(" is duplicate of parameter #");
                                 var13.append(var5 + 1);
                                 var13.append(" and would always overwrite its value.");
                                 throw Utils.parameterError(var16, var1, var13.toString());
                              }
                           }

                           return new ParameterHandler.Tag(var11);
                        } else {
                           return null;
                        }
                     }
                  }
               }
            }
         } else {
            this.validateResolvableType(var1, var2);
            if (!this.gotUrl) {
               if (this.gotPath) {
                  throw Utils.parameterError(this.method, var1, "@Path parameters may not be used with @Url.");
               } else if (!this.gotQuery) {
                  if (this.gotQueryName) {
                     throw Utils.parameterError(this.method, var1, "A @Url parameter must not come after a @QueryName.");
                  } else if (!this.gotQueryMap) {
                     if (this.relativeUrl != null) {
                        throw Utils.parameterError(this.method, var1, "@Url cannot be used with @%s URL", this.httpMethod);
                     } else {
                        this.gotUrl = true;
                        if (var2 == HttpUrl.class || var2 == String.class || var2 == URI.class || var2 instanceof Class && "android.net.Uri".equals(((Class)var2).getName())) {
                           return new ParameterHandler.RelativeUrl(this.method, var1);
                        } else {
                           throw Utils.parameterError(this.method, var1, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.");
                        }
                     }
                  } else {
                     throw Utils.parameterError(this.method, var1, "A @Url parameter must not come after a @QueryMap.");
                  }
               } else {
                  throw Utils.parameterError(this.method, var1, "A @Url parameter must not come after a @Query.");
               }
            } else {
               throw Utils.parameterError(this.method, var1, "Multiple @Url method annotations found.");
            }
         }
      }

      static Set<String> parsePathParameters(String var0) {
         Matcher var1 = PARAM_URL_REGEX.matcher(var0);
         LinkedHashSet var2 = new LinkedHashSet();

         while(var1.find()) {
            var2.add(var1.group(1));
         }

         return var2;
      }

      private void validatePathName(int var1, String var2) {
         if (PARAM_NAME_REGEX.matcher(var2).matches()) {
            if (!this.relativeUrlParamNames.contains(var2)) {
               throw Utils.parameterError(this.method, var1, "URL \"%s\" does not contain \"{%s}\".", this.relativeUrl, var2);
            }
         } else {
            throw Utils.parameterError(this.method, var1, "@Path parameter name must match %s. Found: %s", PARAM_URL_REGEX.pattern(), var2);
         }
      }

      private void validateResolvableType(int var1, Type var2) {
         if (Utils.hasUnresolvableType(var2)) {
            throw Utils.parameterError(this.method, var1, "Parameter type must not include a type variable or wildcard: %s", var2);
         }
      }

      RequestFactory build() {
         Annotation[] var4 = this.methodAnnotations;
         int var2 = var4.length;

         int var1;
         for(var1 = 0; var1 < var2; ++var1) {
            this.parseMethodAnnotation(var4[var1]);
         }

         if (this.httpMethod != null) {
            if (!this.hasBody) {
               if (this.isMultipart) {
                  throw Utils.methodError(this.method, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).");
               }

               if (this.isFormEncoded) {
                  throw Utils.methodError(this.method, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).");
               }
            }

            var2 = this.parameterAnnotationsArray.length;
            this.parameterHandlers = new ParameterHandler[var2];
            var1 = 0;

            while(true) {
               boolean var3 = true;
               if (var1 >= var2) {
                  if (this.relativeUrl == null && !this.gotUrl) {
                     throw Utils.methodError(this.method, "Missing either @%s URL or @Url parameter.", this.httpMethod);
                  }

                  var3 = this.isFormEncoded;
                  if (!var3 && !this.isMultipart && !this.hasBody && this.gotBody) {
                     throw Utils.methodError(this.method, "Non-body HTTP method cannot contain @Body.");
                  }

                  if (var3 && !this.gotField) {
                     throw Utils.methodError(this.method, "Form-encoded method must contain at least one @Field.");
                  }

                  if (this.isMultipart && !this.gotPart) {
                     throw Utils.methodError(this.method, "Multipart method must contain at least one @Part.");
                  }

                  return new RequestFactory(this);
               }

               ParameterHandler[] var5 = this.parameterHandlers;
               Type var6 = this.parameterTypes[var1];
               var4 = this.parameterAnnotationsArray[var1];
               if (var1 != var2 - 1) {
                  var3 = false;
               }

               var5[var1] = this.parseParameter(var1, var6, var4, var3);
               ++var1;
            }
         } else {
            throw Utils.methodError(this.method, "HTTP method annotation is required (e.g., @GET, @POST, etc.).");
         }
      }
   }
}
