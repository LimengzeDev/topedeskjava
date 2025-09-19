package com.tpln.core.utils.gson;

import android.os.Build.VERSION;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.tpln.core.exts.UtilExtsKt;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0012\u001a\u0004\u0018\u0001H\u0013\"\u0006\b\u0000\u0010\u0013\u0018\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0086\b¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015J \u0010\u0019\u001a\u0004\u0018\u0001H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0086\b¢\u0006\u0002\u0010\u0016J)\u0010\u0019\u001a\u0004\u0018\u0001H\u001a\"\u0004\b\u0000\u0010\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001c¢\u0006\u0002\u0010\u001dJ*\u0010\u001e\u001a\n\u0012\u0004\u0012\u0002H\u001a\u0018\u00010\u001f\"\u0004\b\u0000\u0010\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001cJ#\u0010 \u001a\u0004\u0018\u0001H\u001a\"\u0004\b\u0000\u0010\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"¢\u0006\u0002\u0010#J+\u0010$\u001a\u0004\u0018\u0001H\u001a\"\u0004\b\u0000\u0010\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010%\u001a\u0002H\u001a¢\u0006\u0002\u0010&J\n\u0010'\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010(\u001a\u0004\u0018\u00010\u0004J\n\u0010)\u001a\u0004\u0018\u00010\u0004H\u0002J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0015J \u0010-\u001a\u0004\u0018\u0001H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0086\b¢\u0006\u0002\u0010\u0016J(\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150/2\b\u00100\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u00101\u001a\u00020+H\u0007J\u0010\u00102\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u00010\u0001J\u0010\u00104\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u00010\u0001R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u00065"},
   d2 = {"Lcom/tpln/core/utils/gson/JsonUtil;", "", "()V", "mDisableHtmlGson", "Lcom/google/gson/Gson;", "mGson", "mMapGson", "getMMapGson", "()Lcom/google/gson/Gson;", "setMMapGson", "(Lcom/google/gson/Gson;)V", "addIndentBlank", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "indent", "", "convert", "O", "json", "", "(Ljava/lang/String;)Ljava/lang/Object;", "formatJson", "jsonStr", "fromJson", "T", "cls", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "fromJsonList", "", "fromJsonMap", "typeOfT", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "fromJsonT", "t", "(Ljava/lang/String;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;", "getDisableHtmlGson", "getGson", "getMapGson", "isJson", "", "str", "jsonToT", "toHashMap", "Ljava/util/HashMap;", "data", "isCleanNull", "toJson", "src", "toJsonDisableHtml", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class JsonUtil {
   public static final JsonUtil INSTANCE;
   private static Gson mDisableHtmlGson;
   private static Gson mGson;
   private static Gson mMapGson;

   static {
      JsonUtil var0 = new JsonUtil();
      INSTANCE = var0;
      mGson = new Gson();
      mMapGson = var0.getMapGson();
      mDisableHtmlGson = (new GsonBuilder()).disableHtmlEscaping().create();
   }

   private JsonUtil() {
   }

   private final void addIndentBlank(StringBuilder var1, int var2) {
      for(int var3 = 0; var3 < var2; ++var3) {
         var1.append('\t');
      }

   }

   private final Gson getDisableHtmlGson() {
      if (mDisableHtmlGson == null) {
         mDisableHtmlGson = (new GsonBuilder()).disableHtmlEscaping().create();
      }

      return mDisableHtmlGson;
   }

   private final Gson getMapGson() {
      Gson var3 = (new GsonBuilder()).create();
      if (VERSION.SDK_INT < 31) {
         Exception var10000;
         label58: {
            Class[] var5;
            Object var12;
            boolean var10001;
            try {
               Field var4 = Gson.class.getDeclaredField("factories");
               var4.setAccessible(true);
               var12 = var4.get(var3);
               var5 = Collections.class.getDeclaredClasses();
               Intrinsics.checkNotNullExpressionValue(var5, "declaredClasses");
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label58;
            }

            int var1 = 0;

            int var2;
            try {
               var2 = var5.length;
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label58;
            }

            while(true) {
               if (var1 >= var2) {
                  return var3;
               }

               Class var6 = var5[var1];

               try {
                  if (Intrinsics.areEqual("java.util.Collections$UnmodifiableList", var6.getName())) {
                     Field var15 = var6.getDeclaredField("list");
                     var15.setAccessible(true);
                     var12 = var15.get(var12);
                     break;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label58;
               }

               ++var1;
            }

            if (var12 != null) {
               try {
                  List var13 = TypeIntrinsics.asMutableList(var12);
                  var13.set(var13.indexOf(ObjectTypeAdapter.FACTORY), GsonTypeAdapter.Companion.getFACTORY());
                  return var3;
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            } else {
               try {
                  NullPointerException var16 = new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.google.gson.TypeAdapterFactory>");
                  throw var16;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }
         }

         Exception var14 = var10000;
         var14.printStackTrace();
      }

      return var3;
   }

   // $FF: synthetic method
   public static HashMap toHashMap$default(JsonUtil var0, Object var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return var0.toHashMap(var1, var2);
   }

   // $FF: synthetic method
   public final <O> O convert(String var1) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Gson var2 = this.getMMapGson();
      Object var3;
      if (var2 != null) {
         Intrinsics.needClassReification();
         var3 = var2.fromJson(var1, (new TypeToken<O>() {
         }).getType());
      } else {
         var3 = null;
      }

      return var3;
   }

   public final String formatJson(String var1) {
      StringBuilder var2 = new StringBuilder();
      if (var1 != null) {
         Unit var3 = (Unit)UtilExtsKt.notnullTo((CharSequence)var1, (Function0)(new Function0<Unit>(var1, var2) {
            final String $jsonStr;
            final StringBuilder $sb;

            {
               this.$jsonStr = var1;
               this.$sb = var2;
            }

            public final void invoke() {
               String var8 = this.$jsonStr;
               int var5 = 0;
               char var6 = 0;
               boolean var2 = false;

               int var9;
               for(int var3 = 0; var5 < var8.length(); var3 = var9) {
                  char var1 = var8.charAt(var5);
                  boolean var4;
                  boolean var7;
                  if (var1 == '"') {
                     var4 = var2;
                     if (var6 != '\\') {
                        var4 = var2 ^ true;
                     }

                     this.$sb.append(var1);
                     var7 = var4;
                     var9 = var3;
                  } else {
                     var7 = true;
                     if (var1 != '{' && var1 != '[') {
                        var4 = false;
                     } else {
                        var4 = true;
                     }

                     if (var4) {
                        this.$sb.append(var1);
                        var7 = var2;
                        var9 = var3;
                        if (!var2) {
                           this.$sb.append('\n');
                           var9 = var3 + 1;
                           JsonUtil.INSTANCE.addIndentBlank(this.$sb, var9);
                           var7 = var2;
                        }
                     } else {
                        if (var1 == '}') {
                           var4 = var7;
                        } else if (var1 == ']') {
                           var4 = var7;
                        } else {
                           var4 = false;
                        }

                        if (var4) {
                           var9 = var3;
                           if (!var2) {
                              this.$sb.append('\n');
                              var9 = var3 - 1;
                              JsonUtil.INSTANCE.addIndentBlank(this.$sb, var9);
                           }

                           this.$sb.append(var1);
                           var7 = var2;
                        } else if (var1 == ',') {
                           this.$sb.append(var1);
                           var7 = var2;
                           var9 = var3;
                           if (var6 != '\\') {
                              var7 = var2;
                              var9 = var3;
                              if (!var2) {
                                 this.$sb.append('\n');
                                 JsonUtil.INSTANCE.addIndentBlank(this.$sb, var3);
                                 var7 = var2;
                                 var9 = var3;
                              }
                           }
                        } else {
                           this.$sb.append(var1);
                           var9 = var3;
                           var7 = var2;
                        }
                     }
                  }

                  ++var5;
                  var6 = var1;
                  var2 = var7;
               }

            }
         }));
      }

      var1 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var1, "sb.toString()");
      return var1;
   }

   // $FF: synthetic method
   public final <T> T fromJson(String var1) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Gson var2 = this.getMMapGson();
      Object var3;
      if (var2 != null) {
         Intrinsics.needClassReification();
         var3 = var2.fromJson(var1, (new TypeToken<T>() {
         }).getType());
      } else {
         var3 = null;
      }

      return var3;
   }

   public final <T> T fromJson(String var1, Class<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Intrinsics.checkNotNullParameter(var2, "cls");
      Object var4 = null;

      Object var3;
      label48: {
         JsonSyntaxException var10000;
         label38: {
            boolean var10001;
            try {
               if (TextUtils.isEmpty((CharSequence)var1)) {
                  break label48;
               }
            } catch (JsonSyntaxException var8) {
               var10000 = var8;
               var10001 = false;
               break label38;
            }

            Gson var5;
            try {
               var5 = this.getGson();
            } catch (JsonSyntaxException var7) {
               var10000 = var7;
               var10001 = false;
               break label38;
            }

            var3 = var4;
            if (var5 == null) {
               return var3;
            }

            try {
               var3 = var5.fromJson(var1, var2);
               return var3;
            } catch (JsonSyntaxException var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         JsonSyntaxException var9 = var10000;
         var9.getStackTrace();
         var3 = var4;
         return var3;
      }

      var3 = var4;
      return var3;
   }

   public final <T> List<T> fromJsonList(String var1, Class<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Intrinsics.checkNotNullParameter(var2, "cls");
      Object var3 = null;

      List var17;
      label83: {
         label74: {
            boolean var10001;
            try {
               if (TextUtils.isEmpty((CharSequence)var1)) {
                  var17 = (List)null;
                  break label83;
               }
            } catch (JsonSyntaxException var13) {
               var10001 = false;
               break label74;
            }

            ArrayList var4;
            JsonArray var14;
            try {
               var4 = new ArrayList();
               JsonParser var5 = new JsonParser();
               var14 = var5.parse(var1).getAsJsonArray();
            } catch (JsonSyntaxException var12) {
               var10001 = false;
               break label74;
            }

            if (var14 != null) {
               label56: {
                  Iterator var15;
                  try {
                     if (var14.size() <= 0) {
                        break label56;
                     }

                     var15 = var14.iterator();
                     Intrinsics.checkNotNullExpressionValue(var15, "array.iterator()");
                  } catch (JsonSyntaxException var11) {
                     var10001 = false;
                     break label74;
                  }

                  while(true) {
                     Object var18;
                     try {
                        if (!var15.hasNext()) {
                           break;
                        }

                        var18 = var15.next();
                     } catch (JsonSyntaxException var10) {
                        var10001 = false;
                        break label74;
                     }

                     if (var18 == null) {
                        try {
                           NullPointerException var16 = new NullPointerException("null cannot be cast to non-null type com.google.gson.JsonElement");
                           throw var16;
                        } catch (JsonSyntaxException var7) {
                           var10001 = false;
                           break label74;
                        }
                     }

                     try {
                        JsonElement var6 = (JsonElement)var18;
                        Gson var19 = this.getGson();
                        Intrinsics.checkNotNull(var19);
                        var18 = var19.fromJson(var6, var2);
                        Intrinsics.checkNotNull(var18);
                        var4.add(var18);
                     } catch (JsonSyntaxException var9) {
                        var10001 = false;
                        break label74;
                     }
                  }
               }
            }

            try {
               var17 = (List)var4;
               return var17;
            } catch (JsonSyntaxException var8) {
               var10001 = false;
            }
         }

         var17 = (List)var3;
         return var17;
      }

      var17 = (List)var3;
      return var17;
   }

   public final <T> T fromJsonMap(String var1, Type var2) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Intrinsics.checkNotNullParameter(var2, "typeOfT");
      Gson var3 = mMapGson;
      Object var4;
      if (var3 != null) {
         var4 = var3.fromJson(var1, var2);
      } else {
         var4 = null;
      }

      return var4;
   }

   public final <T> T fromJsonT(String var1, Type var2, T var3) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Intrinsics.checkNotNullParameter(var2, "typeOfT");
      Object var4 = null;

      label47: {
         label37: {
            boolean var10001;
            try {
               if (TextUtils.isEmpty((CharSequence)var1)) {
                  break label47;
               }
            } catch (JsonSyntaxException var8) {
               var10001 = false;
               break label37;
            }

            Gson var5;
            try {
               var5 = this.getGson();
            } catch (JsonSyntaxException var7) {
               var10001 = false;
               break label37;
            }

            var3 = var4;
            if (var5 == null) {
               return var3;
            }

            try {
               var3 = var5.fromJson(var1, var2);
               return var3;
            } catch (JsonSyntaxException var6) {
               var10001 = false;
            }
         }

         var3 = var4;
         return var3;
      }

      var3 = var4;
      return var3;
   }

   public final Gson getGson() {
      if (mGson == null) {
         mGson = new Gson();
      }

      return mGson;
   }

   public final Gson getMMapGson() {
      return mMapGson;
   }

   public final boolean isJson(String var1) {
      Intrinsics.checkNotNullParameter(var1, "str");
      boolean var4 = TextUtils.isEmpty((CharSequence)var1);
      boolean var3 = false;
      boolean var2 = var3;
      if (!var4) {
         if (!StringsKt.startsWith$default(var1, "{", false, 2, (Object)null) || !StringsKt.endsWith$default(var1, "}", false, 2, (Object)null)) {
            var2 = var3;
            if (!StringsKt.startsWith$default(var1, "[", false, 2, (Object)null)) {
               return var2;
            }

            var2 = var3;
            if (!StringsKt.endsWith$default(var1, "]", false, 2, (Object)null)) {
               return var2;
            }
         }

         var2 = true;
      }

      return var2;
   }

   // $FF: synthetic method
   public final <T> T jsonToT(String var1) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Gson var2 = this.getGson();
      Object var3;
      if (var2 != null) {
         Intrinsics.needClassReification();
         var3 = var2.fromJson(var1, (new TypeToken<T>() {
         }).getType());
      } else {
         var3 = null;
      }

      return var3;
   }

   public final void setMMapGson(Gson var1) {
      mMapGson = var1;
   }

   public final HashMap<String, String> toHashMap(Object var1) {
      return toHashMap$default(this, var1, false, 2, (Object)null);
   }

   public final HashMap<String, String> toHashMap(Object var1, boolean var2) {
      if (var1 == null) {
         return new HashMap();
      } else {
         HashMap var13;
         Exception var10000;
         label53: {
            HashMap var4;
            JSONObject var5;
            Iterator var6;
            boolean var10001;
            try {
               var5 = new JSONObject(this.toJson(var1));
               var6 = var5.keys();
               var4 = new HashMap();
               Intrinsics.checkNotNullExpressionValue(var6, "keys");
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label53;
            }

            while(true) {
               var13 = var4;

               boolean var3;
               String var14;
               try {
                  if (!var6.hasNext()) {
                     return var13;
                  }

                  var14 = (String)var6.next();
                  var3 = TextUtils.isEmpty((CharSequence)var14);
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break;
               }

               Map var7;
               label60: {
                  if (!var3) {
                     try {
                        if (!Intrinsics.areEqual(var14, "null")) {
                           break label60;
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break;
                     }
                  }

                  if (var2) {
                     continue;
                  }

                  try {
                     var7 = (Map)var4;
                     Intrinsics.checkNotNullExpressionValue(var14, "key");
                     var7.put(var14, "");
                     continue;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var7 = (Map)var4;
                  Intrinsics.checkNotNullExpressionValue(var14, "key");
                  var7.put(var14, var5.get(var14).toString());
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var15 = var10000;
         var15.printStackTrace();
         var13 = new HashMap();
         return var13;
      }
   }

   public final String toJson(Object var1) {
      String var3;
      if (var1 == null) {
         var3 = "";
      } else {
         Gson var2 = this.getGson();
         Intrinsics.checkNotNull(var2);
         var3 = var2.toJson(var1);
         Intrinsics.checkNotNullExpressionValue(var3, "getGson()!!.toJson(src)");
      }

      return var3;
   }

   public final String toJsonDisableHtml(Object var1) {
      String var3;
      if (var1 == null) {
         var3 = "";
      } else {
         Gson var2 = this.getDisableHtmlGson();
         Intrinsics.checkNotNull(var2);
         var3 = var2.toJson(var1);
         Intrinsics.checkNotNullExpressionValue(var3, "getDisableHtmlGson()!!.toJson(src)");
      }

      return var3;
   }
}
