package com.squareup.moshi;

import com.squareup.moshi.internal.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

public final class Moshi {
   static final List<JsonAdapter.Factory> BUILT_IN_FACTORIES;
   private final Map<Object, JsonAdapter<?>> adapterCache = new LinkedHashMap();
   private final List<JsonAdapter.Factory> factories;
   private final ThreadLocal<LookupChain> lookupChainThreadLocal = new ThreadLocal();

   static {
      ArrayList var0 = new ArrayList(5);
      BUILT_IN_FACTORIES = var0;
      var0.add(StandardJsonAdapters.FACTORY);
      var0.add(CollectionJsonAdapter.FACTORY);
      var0.add(MapJsonAdapter.FACTORY);
      var0.add(ArrayJsonAdapter.FACTORY);
      var0.add(ClassJsonAdapter.FACTORY);
   }

   Moshi(Builder var1) {
      int var2 = var1.factories.size();
      List var4 = BUILT_IN_FACTORIES;
      ArrayList var3 = new ArrayList(var2 + var4.size());
      var3.addAll(var1.factories);
      var3.addAll(var4);
      this.factories = Collections.unmodifiableList(var3);
   }

   private Object cacheKey(Type var1, Set<? extends Annotation> var2) {
      return var2.isEmpty() ? var1 : Arrays.asList(var1, var2);
   }

   @CheckReturnValue
   public <T> JsonAdapter<T> adapter(Class<T> var1) {
      return this.adapter(var1, (Set)Util.NO_ANNOTATIONS);
   }

   @CheckReturnValue
   public <T> JsonAdapter<T> adapter(Type var1) {
      return this.adapter(var1, Util.NO_ANNOTATIONS);
   }

   @CheckReturnValue
   public <T> JsonAdapter<T> adapter(Type var1, Class<? extends Annotation> var2) {
      Objects.requireNonNull(var2, "annotationType == null");
      return this.adapter(var1, Collections.singleton(Types.createJsonQualifierImplementation(var2)));
   }

   @CheckReturnValue
   public <T> JsonAdapter<T> adapter(Type var1, Set<? extends Annotation> var2) {
      return this.adapter(var1, var2, (String)null);
   }

   @CheckReturnValue
   public <T> JsonAdapter<T> adapter(Type param1, Set<? extends Annotation> param2, @Nullable String param3) {
      // $FF: Couldn't be decompiled
   }

   @CheckReturnValue
   public <T> JsonAdapter<T> adapter(Type var1, Class<? extends Annotation>... var2) {
      int var4 = var2.length;
      int var3 = 0;
      if (var4 == 1) {
         return this.adapter(var1, var2[0]);
      } else {
         LinkedHashSet var5 = new LinkedHashSet(var2.length);

         for(var4 = var2.length; var3 < var4; ++var3) {
            var5.add(Types.createJsonQualifierImplementation(var2[var3]));
         }

         return this.adapter(var1, Collections.unmodifiableSet(var5));
      }
   }

   @CheckReturnValue
   public Builder newBuilder() {
      int var2 = this.factories.size();
      int var1 = BUILT_IN_FACTORIES.size();
      List var3 = this.factories.subList(0, var2 - var1);
      return (new Builder()).addAll(var3);
   }

   @CheckReturnValue
   public <T> JsonAdapter<T> nextAdapter(JsonAdapter.Factory var1, Type var2, Set<? extends Annotation> var3) {
      Objects.requireNonNull(var3, "annotations == null");
      var2 = Util.canonicalize(var2);
      int var4 = this.factories.indexOf(var1);
      if (var4 != -1) {
         ++var4;

         for(int var5 = this.factories.size(); var4 < var5; ++var4) {
            JsonAdapter var6 = ((JsonAdapter.Factory)this.factories.get(var4)).create(var2, var3, this);
            if (var6 != null) {
               return var6;
            }
         }

         StringBuilder var7 = new StringBuilder();
         var7.append("No next JsonAdapter for ");
         var7.append(Util.typeAnnotatedWithAnnotations(var2, var3));
         throw new IllegalArgumentException(var7.toString());
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("Unable to skip past unknown factory ");
         var8.append(var1);
         throw new IllegalArgumentException(var8.toString());
      }
   }

   public static final class Builder {
      final List<JsonAdapter.Factory> factories = new ArrayList();

      public Builder add(JsonAdapter.Factory var1) {
         if (var1 != null) {
            this.factories.add(var1);
            return this;
         } else {
            throw new IllegalArgumentException("factory == null");
         }
      }

      public Builder add(Object var1) {
         if (var1 != null) {
            return this.add((JsonAdapter.Factory)AdapterMethodsFactory.get(var1));
         } else {
            throw new IllegalArgumentException("adapter == null");
         }
      }

      public <T> Builder add(Type var1, JsonAdapter<T> var2) {
         if (var1 != null) {
            if (var2 != null) {
               return this.add(new JsonAdapter.Factory(this, var1, var2) {
                  final Builder this$0;
                  final JsonAdapter val$jsonAdapter;
                  final Type val$type;

                  {
                     this.this$0 = var1;
                     this.val$type = var2;
                     this.val$jsonAdapter = var3;
                  }

                  @Nullable
                  public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
                     JsonAdapter var4;
                     if (var2.isEmpty() && Util.typesMatch(this.val$type, var1)) {
                        var4 = this.val$jsonAdapter;
                     } else {
                        var4 = null;
                     }

                     return var4;
                  }
               });
            } else {
               throw new IllegalArgumentException("jsonAdapter == null");
            }
         } else {
            throw new IllegalArgumentException("type == null");
         }
      }

      public <T> Builder add(Type var1, Class<? extends Annotation> var2, JsonAdapter<T> var3) {
         if (var1 != null) {
            if (var2 != null) {
               if (var3 != null) {
                  if (var2.isAnnotationPresent(JsonQualifier.class)) {
                     if (var2.getDeclaredMethods().length <= 0) {
                        return this.add(new JsonAdapter.Factory(this, var1, var2, var3) {
                           final Builder this$0;
                           final Class val$annotation;
                           final JsonAdapter val$jsonAdapter;
                           final Type val$type;

                           {
                              this.this$0 = var1;
                              this.val$type = var2;
                              this.val$annotation = var3;
                              this.val$jsonAdapter = var4;
                           }

                           @Nullable
                           public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
                              return Util.typesMatch(this.val$type, var1) && var2.size() == 1 && Util.isAnnotationPresent(var2, this.val$annotation) ? this.val$jsonAdapter : null;
                           }
                        });
                     } else {
                        throw new IllegalArgumentException("Use JsonAdapter.Factory for annotations with elements");
                     }
                  } else {
                     StringBuilder var4 = new StringBuilder();
                     var4.append(var2);
                     var4.append(" does not have @JsonQualifier");
                     throw new IllegalArgumentException(var4.toString());
                  }
               } else {
                  throw new IllegalArgumentException("jsonAdapter == null");
               }
            } else {
               throw new IllegalArgumentException("annotation == null");
            }
         } else {
            throw new IllegalArgumentException("type == null");
         }
      }

      Builder addAll(List<JsonAdapter.Factory> var1) {
         this.factories.addAll(var1);
         return this;
      }

      @CheckReturnValue
      public Moshi build() {
         return new Moshi(this);
      }
   }

   static final class Lookup<T> extends JsonAdapter<T> {
      @Nullable
      JsonAdapter<T> adapter;
      final Object cacheKey;
      @Nullable
      final String fieldName;
      final Type type;

      Lookup(Type var1, @Nullable String var2, Object var3) {
         this.type = var1;
         this.fieldName = var2;
         this.cacheKey = var3;
      }

      public T fromJson(JsonReader var1) throws IOException {
         JsonAdapter var2 = this.adapter;
         if (var2 != null) {
            return var2.fromJson(var1);
         } else {
            throw new IllegalStateException("JsonAdapter isn't ready");
         }
      }

      public void toJson(JsonWriter var1, T var2) throws IOException {
         JsonAdapter var3 = this.adapter;
         if (var3 != null) {
            var3.toJson(var1, var2);
         } else {
            throw new IllegalStateException("JsonAdapter isn't ready");
         }
      }

      public String toString() {
         JsonAdapter var1 = this.adapter;
         String var2;
         if (var1 != null) {
            var2 = var1.toString();
         } else {
            var2 = super.toString();
         }

         return var2;
      }
   }

   final class LookupChain {
      final List<Lookup<?>> callLookups;
      boolean exceptionAnnotated;
      final Deque<Lookup<?>> stack;
      final Moshi this$0;

      LookupChain(Moshi var1) {
         this.this$0 = var1;
         this.callLookups = new ArrayList();
         this.stack = new ArrayDeque();
      }

      <T> void adapterFound(JsonAdapter<T> var1) {
         ((Lookup)this.stack.getLast()).adapter = var1;
      }

      IllegalArgumentException exceptionWithLookupStack(IllegalArgumentException var1) {
         if (this.exceptionAnnotated) {
            return var1;
         } else {
            this.exceptionAnnotated = true;
            if (this.stack.size() == 1 && ((Lookup)this.stack.getFirst()).fieldName == null) {
               return var1;
            } else {
               StringBuilder var2 = new StringBuilder(var1.getMessage());
               Iterator var4 = this.stack.descendingIterator();

               while(var4.hasNext()) {
                  Lookup var3 = (Lookup)var4.next();
                  var2.append("\nfor ");
                  var2.append(var3.type);
                  if (var3.fieldName != null) {
                     var2.append(' ');
                     var2.append(var3.fieldName);
                  }
               }

               return new IllegalArgumentException(var2.toString(), var1);
            }
         }
      }

      void pop(boolean var1) {
         this.stack.removeLast();
         if (this.stack.isEmpty()) {
            this.this$0.lookupChainThreadLocal.remove();
            if (var1) {
               Map var4 = this.this$0.adapterCache;
               synchronized(var4){}
               int var2 = 0;

               Throwable var10000;
               boolean var10001;
               label324: {
                  int var3;
                  try {
                     var3 = this.callLookups.size();
                  } catch (Throwable var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label324;
                  }

                  while(true) {
                     if (var2 >= var3) {
                        try {
                           return;
                        } catch (Throwable var33) {
                           var10000 = var33;
                           var10001 = false;
                           break;
                        }
                     }

                     Lookup var5;
                     JsonAdapter var6;
                     try {
                        var5 = (Lookup)this.callLookups.get(var2);
                        var6 = (JsonAdapter)this.this$0.adapterCache.put(var5.cacheKey, var5.adapter);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break;
                     }

                     if (var6 != null) {
                        try {
                           var5.adapter = var6;
                           this.this$0.adapterCache.put(var5.cacheKey, var6);
                        } catch (Throwable var34) {
                           var10000 = var34;
                           var10001 = false;
                           break;
                        }
                     }

                     ++var2;
                  }
               }

               while(true) {
                  Throwable var37 = var10000;

                  try {
                     throw var37;
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     continue;
                  }
               }
            }
         }
      }

      <T> JsonAdapter<T> push(Type var1, @Nullable String var2, Object var3) {
         int var5 = this.callLookups.size();

         for(int var4 = 0; var4 < var5; ++var4) {
            Lookup var6 = (Lookup)this.callLookups.get(var4);
            if (var6.cacheKey.equals(var3)) {
               this.stack.add(var6);
               Object var7 = var6;
               if (var6.adapter != null) {
                  var7 = var6.adapter;
               }

               return (JsonAdapter)var7;
            }
         }

         Lookup var8 = new Lookup(var1, var2, var3);
         this.callLookups.add(var8);
         this.stack.add(var8);
         return null;
      }
   }
}
