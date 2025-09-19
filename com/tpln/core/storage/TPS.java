package com.tpln.core.storage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.getkeepsafe.relinker.ReLinker;
import com.tencent.mmkv.MMKV;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bJ+\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u0002H\r¢\u0006\u0002\u0010\u0010J3\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u0002H\r¢\u0006\u0002\u0010\u0012J#\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u0002H\r¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u0004J\b\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004J \u0010\"\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010$\u001a\u00020\u001cH\u0002J\u001a\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\u0006\u0010\n\u001a\u00020\u000bH\u0002J;\u0010)\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u0002H\r2\b\b\u0002\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010*JC\u0010)\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u0002H\r2\b\b\u0002\u0010$\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010+J\u0006\u0010,\u001a\u00020\tJ\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0.2\u0006\u0010'\u001a\u00020(J\u0016\u0010/\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0006J\u0016\u00101\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0016J\u001a\u00102\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010\u0001H\u0002J\u0016\u00103\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0018J\u0016\u00104\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u001aJ\u0016\u00105\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u001cJ\u0016\u00106\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u001eJ\u0018\u00107\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010\u0004J\u0016\u00108\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u00108\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0004J\u001e\u00109\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0001J&\u00109\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004J\u0016\u00109\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0001J.\u0010:\u001a\u00020\t2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00012\b\b\u0002\u0010$\u001a\u00020\u001cH\u0002J6\u0010:\u001a\u00020\t2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00012\b\b\u0002\u0010$\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"},
   d2 = {"Lcom/tpln/core/storage/TPS;", "", "()V", "SPACE", "", "isInit", "", "selfDir", "clearKey", "", "spType", "Lcom/tpln/core/storage/SPType;", "get", "T", "key", "defValue", "(Lcom/tpln/core/storage/SPType;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "relativePath", "(Lcom/tpln/core/storage/SPType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getCommonBoolean", "getCommonByteArray", "", "getCommonDouble", "", "getCommonFloat", "", "getCommonInt", "", "getCommonLong", "", "getCommonMMKV", "Lcom/tencent/mmkv/MMKV;", "getCommonString", "getMMKV", "mmapId", "mode", "getSharedPreferences", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "getValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;I)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ILjava/lang/String;)Ljava/lang/Object;", "initMMKV", "migrationDataAsync", "Lkotlinx/coroutines/Deferred;", "putBoolean", "value", "putByteArray", "putCommonValue", "putDouble", "putFloat", "putInt", "putLong", "putString", "remove", "set", "setValue", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPS {
   public static final TPS INSTANCE;
   private static final String SPACE = "tpln_mmkv_common_space";
   private static boolean isInit;
   private static final String selfDir;

   // $FF: synthetic method
   public static void $r8$lambda$6dRiYX4_8DC2U5OeOPHi6Da_J5g(String var0) {
      initMMKV$lambda-0(var0);
   }

   static {
      StringBuilder var1;
      String var4;
      label14: {
         INSTANCE = new TPS();
         var1 = new StringBuilder();
         Application var0 = AppManagerKt.getApplication();
         if (var0 != null) {
            Context var2 = var0.getApplicationContext();
            if (var2 != null) {
               File var3 = var2.getObbDir();
               if (var3 != null) {
                  var4 = var3.getAbsolutePath();
                  break label14;
               }
            }
         }

         var4 = null;
      }

      var1.append(var4);
      var1.append("/mmkv");
      selfDir = var1.toString();
   }

   private TPS() {
   }

   // $FF: synthetic method
   public static void clearKey$default(TPS var0, SPType var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.clearKey(var1);
   }

   private final MMKV getCommonMMKV() {
      try {
         StringBuilder var3 = new StringBuilder();
         String var1 = selfDir;
         var3.append(var1);
         var3.append("/tpln_mmkv_common_space");
         File var2 = new File(var3.toString());
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("/tpln_mmkv_common_space.crc");
         File var9 = new File(var4.toString());
         if (var2.exists()) {
            var2.delete();
         }

         if (var9.exists()) {
            var9.delete();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(ConstantsKt.getEnvMMKVPath());
         var5.append("/tpln_mmkv_common_space");
         File var10 = new File(var5.toString());
         StringBuilder var6 = new StringBuilder();
         var6.append(ConstantsKt.getEnvMMKVPath());
         var6.append("/tpln_mmkv_common_space.crc");
         File var11 = new File(var6.toString());
         File var12 = new File(var1);
         if (!var12.exists()) {
            var12.mkdirs();
         }

         FileUtilKt.copyFileUsingFileStreams(var10, var2);
         FileUtilKt.copyFileUsingFileStreams(var11, var9);
      } catch (Exception var7) {
         var7.printStackTrace();
      }

      MMKV var8 = MMKV.mmkvWithID("tpln_mmkv_common_space", 2);
      Intrinsics.checkNotNullExpressionValue(var8, "mmkvWithID(SPACE, MMKV.MULTI_PROCESS_MODE)");
      return var8;
   }

   private final MMKV getMMKV(String var1, int var2) {
      return (MMKV)UtilExtsKt.todo(var1, (Function0)null.INSTANCE, (Function0)(new Function0<MMKV>(var1, var2) {
         final String $mmapId;
         final int $mode;

         {
            this.$mmapId = var1;
            this.$mode = var2;
         }

         public final MMKV invoke() {
            return MMKV.mmkvWithID(this.$mmapId, this.$mode);
         }
      }));
   }

   // $FF: synthetic method
   static MMKV getMMKV$default(TPS var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = 0;
      }

      return var0.getMMKV(var1, var2);
   }

   private final SharedPreferences getSharedPreferences(Context var1, SPType var2) {
      return var1.getSharedPreferences(var2.getKey(), var2.getMode());
   }

   private final <T> T getValue(String var1, String var2, T var3, int var4) {
      if (isInit) {
         MMKV var13 = this.getMMKV(var1, var4);
         Ref.ObjectRef var12 = new Ref.ObjectRef();
         boolean var5 = var3 instanceof Integer;
         Object var7 = null;
         Object var8 = null;
         Object var6 = null;
         Object var9 = null;
         Object var10 = null;
         byte[] var14 = null;
         Object var11 = null;
         if (var5) {
            Integer var15 = (Integer)var11;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Int");
               var15 = var13.decodeInt(var2, (Integer)var3);
            }

            var12.element = var15;
         } else if (var3 instanceof Long) {
            Long var16 = (Long)var7;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Long");
               var16 = var13.decodeLong(var2, (Long)var3);
            }

            var12.element = var16;
         } else if (var3 instanceof Float) {
            Float var17 = (Float)var8;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Float");
               var17 = var13.decodeFloat(var2, (Float)var3);
            }

            var12.element = var17;
         } else if (var3 instanceof Double) {
            Double var18 = (Double)var6;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Double");
               var18 = var13.decodeDouble(var2, (Double)var3);
            }

            var12.element = var18;
         } else if (var3 instanceof Boolean) {
            Boolean var19 = (Boolean)var9;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
               var19 = var13.decodeBool(var2, (Boolean)var3);
            }

            var12.element = var19;
         } else if (var3 instanceof String) {
            var1 = (String)var10;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.String");
               var1 = var13.decodeString(var2, (String)var3);
            }

            var12.element = var1;
         } else if (var3 instanceof byte[]) {
            if (var13 != null) {
               var14 = var13.decodeBytes(var2);
            }

            var12.element = var14;
         }

         UtilExtsKt.nullTo(var12.element, (Function0)(new Function0<Object>(var12, var3) {
            final T $defValue;
            final Ref.ObjectRef<Object> $result;

            {
               this.$result = var1;
               this.$defValue = var2;
            }

            public final Object invoke() {
               this.$result.element = this.$defValue;
               return this.$result.element;
            }
         }));
         return var12.element;
      } else {
         throw new IllegalArgumentException("please init mmkv -> TPS initMMKV()");
      }
   }

   private final <T> T getValue(String var1, String var2, T var3, int var4, String var5) {
      if (isInit) {
         Object var12 = null;
         Object var10 = null;
         Object var11 = null;
         Object var8 = null;
         Object var9 = null;
         Object var6 = null;
         Object var7 = null;
         MMKV var13 = MMKV.mmkvWithID(var1, var4, (String)null, var5);
         Ref.ObjectRef var18 = new Ref.ObjectRef();
         if (var3 instanceof Integer) {
            Integer var14 = (Integer)var7;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Int");
               var14 = var13.decodeInt(var2, (Integer)var3);
            }

            var18.element = var14;
         } else if (var3 instanceof Long) {
            Long var15 = (Long)var12;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Long");
               var15 = var13.decodeLong(var2, (Long)var3);
            }

            var18.element = var15;
         } else if (var3 instanceof Float) {
            Float var16 = (Float)var10;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Float");
               var16 = var13.decodeFloat(var2, (Float)var3);
            }

            var18.element = var16;
         } else if (var3 instanceof Double) {
            Double var17 = (Double)var11;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Double");
               var17 = var13.decodeDouble(var2, (Double)var3);
            }

            var18.element = var17;
         } else if (var3 instanceof Boolean) {
            Boolean var19 = (Boolean)var8;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
               var19 = var13.decodeBool(var2, (Boolean)var3);
            }

            var18.element = var19;
         } else if (var3 instanceof String) {
            var1 = (String)var9;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.String");
               var1 = var13.decodeString(var2, (String)var3);
            }

            var18.element = var1;
         } else if (var3 instanceof byte[]) {
            byte[] var20 = (byte[])var6;
            if (var13 != null) {
               var20 = var13.decodeBytes(var2);
            }

            var18.element = var20;
         }

         UtilExtsKt.nullTo(var18.element, (Function0)(new Function0<Object>(var18, var3) {
            final T $defValue;
            final Ref.ObjectRef<Object> $result;

            {
               this.$result = var1;
               this.$defValue = var2;
            }

            public final Object invoke() {
               this.$result.element = this.$defValue;
               return this.$result.element;
            }
         }));
         return var18.element;
      } else {
         throw new IllegalArgumentException("please init mmkv -> TPS initMMKV()");
      }
   }

   // $FF: synthetic method
   static Object getValue$default(TPS var0, String var1, String var2, Object var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = 0;
      }

      return var0.getValue(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   static Object getValue$default(TPS var0, String var1, String var2, Object var3, int var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = 0;
      }

      return var0.getValue(var1, var2, var3, var4, var5);
   }

   private static final void initMMKV$lambda_0/* $FF was: initMMKV$lambda-0*/(String var0) {
      Application var1 = AppManagerKt.getApplication();
      Context var2;
      if (var1 != null) {
         var2 = var1.getApplicationContext();
      } else {
         var2 = null;
      }

      ReLinker.loadLibrary(var2, var0);
   }

   private final void putCommonValue(String var1, Object var2) {
      MMKV.initialize(ConstantsKt.getEnvMMKVPath());
      MMKV var3 = MMKV.mmkvWithID("tpln_mmkv_common_space", 2);
      if (var2 instanceof String) {
         var3.encode(var1, (String)var2);
      } else if (var2 instanceof Integer) {
         var3.encode(var1, ((Number)var2).intValue());
      } else if (var2 instanceof Float) {
         var3.encode(var1, ((Number)var2).floatValue());
      } else if (var2 instanceof Double) {
         var3.encode(var1, ((Number)var2).doubleValue());
      } else if (var2 instanceof Long) {
         var3.encode(var1, ((Number)var2).longValue());
      } else if (var2 instanceof Boolean) {
         var3.encode(var1, (Boolean)var2);
      } else if (var2 instanceof byte[]) {
         var3.encode(var1, (byte[])var2);
      } else {
         var3.encode(var1, "");
      }

      MMKV.initialize(selfDir);
   }

   private final void setValue(String var1, String var2, Object var3, int var4) {
      if (isInit) {
         MMKV var6 = this.getMMKV(var1, var4);
         boolean var5 = var3 instanceof Integer;
         Boolean var7 = null;
         if (var5) {
            if (var6 != null) {
               var7 = var6.encode(var2, ((Number)var3).intValue());
            }
         } else if (var3 instanceof Long) {
            if (var6 != null) {
               var7 = var6.encode(var2, ((Number)var3).longValue());
            }
         } else if (var3 instanceof Float) {
            if (var6 != null) {
               var7 = var6.encode(var2, ((Number)var3).floatValue());
            }
         } else if (var3 instanceof Double) {
            if (var6 != null) {
               var7 = var6.encode(var2, ((Number)var3).doubleValue());
            }
         } else if (var3 instanceof Boolean) {
            if (var6 != null) {
               var7 = var6.encode(var2, (Boolean)var3);
            }
         } else if (var3 instanceof String) {
            if (var6 != null) {
               var7 = var6.encode(var2, (String)var3);
            }
         } else if (var3 instanceof byte[]) {
            if (var6 != null) {
               var7 = var6.encode(var2, (byte[])var3);
            }
         } else {
            var7 = false;
         }

         StringBuilder var8 = new StringBuilder();
         var8.append("tps-set-");
         var8.append(var7);
         L.d(var8.toString());
      } else {
         throw new IllegalArgumentException("please init mmkv -> TPS initMMKV()");
      }
   }

   private final void setValue(String var1, String var2, Object var3, int var4, String var5) {
      if (isInit) {
         Object var6 = null;
         MMKV var9 = MMKV.mmkvWithID(var1, var4, (String)null, var5);
         Boolean var7;
         if (var3 instanceof Integer) {
            var7 = (Boolean)var6;
            if (var9 != null) {
               var7 = var9.encode(var2, ((Number)var3).intValue());
            }
         } else if (var3 instanceof Long) {
            var7 = (Boolean)var6;
            if (var9 != null) {
               var7 = var9.encode(var2, ((Number)var3).longValue());
            }
         } else if (var3 instanceof Float) {
            var7 = (Boolean)var6;
            if (var9 != null) {
               var7 = var9.encode(var2, ((Number)var3).floatValue());
            }
         } else if (var3 instanceof Double) {
            var7 = (Boolean)var6;
            if (var9 != null) {
               var7 = var9.encode(var2, ((Number)var3).doubleValue());
            }
         } else if (var3 instanceof Boolean) {
            var7 = (Boolean)var6;
            if (var9 != null) {
               var7 = var9.encode(var2, (Boolean)var3);
            }
         } else if (var3 instanceof String) {
            var7 = (Boolean)var6;
            if (var9 != null) {
               var7 = var9.encode(var2, (String)var3);
            }
         } else if (var3 instanceof byte[]) {
            var7 = (Boolean)var6;
            if (var9 != null) {
               var7 = var9.encode(var2, (byte[])var3);
            }
         } else {
            var7 = false;
         }

         StringBuilder var8 = new StringBuilder();
         var8.append("tps-set-");
         var8.append(var7);
         L.d(var8.toString());
      } else {
         throw new IllegalArgumentException("please init mmkv -> TPS initMMKV()");
      }
   }

   // $FF: synthetic method
   static void setValue$default(TPS var0, String var1, String var2, Object var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = 0;
      }

      var0.setValue(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   static void setValue$default(TPS var0, String var1, String var2, Object var3, int var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = 0;
      }

      var0.setValue(var1, var2, var3, var4, var5);
   }

   public final void clearKey(SPType var1) {
      MMKV var2 = (MMKV)UtilExtsKt.todo(var1, (Function0)null.INSTANCE, (Function0)(new Function0<MMKV>(var1) {
         final SPType $spType;

         {
            this.$spType = var1;
         }

         public final MMKV invoke() {
            TPS var3 = TPS.INSTANCE;
            SPType var2 = this.$spType;
            String var5;
            if (var2 != null) {
               var5 = var2.getKey();
            } else {
               var5 = null;
            }

            SPType var4 = this.$spType;
            int var1;
            if (var4 != null) {
               var1 = var4.getMode();
            } else {
               var1 = 0;
            }

            return var3.getMMKV(var5, var1);
         }
      }));
      if (var2 != null) {
         var2.clearAll();
      }

   }

   public final <T> T get(SPType var1, String var2, T var3) {
      Intrinsics.checkNotNullParameter(var1, "spType");
      return this.getValue(var1.getKey(), var2, var3, var1.getMode());
   }

   public final <T> T get(SPType var1, String var2, String var3, T var4) {
      Intrinsics.checkNotNullParameter(var1, "spType");
      Intrinsics.checkNotNullParameter(var3, "relativePath");
      return this.getValue(var1.getKey(), var2, var4, var1.getMode(), var3);
   }

   public final <T> T get(String var1, T var2) {
      return getValue$default(this, (String)null, var1, var2, 0, 9, (Object)null);
   }

   public final boolean getCommonBoolean(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      boolean var2 = this.getCommonMMKV().decodeBool(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public final byte[] getCommonByteArray(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      byte[] var2 = this.getCommonMMKV().decodeBytes(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public final double getCommonDouble(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      double var2 = this.getCommonMMKV().decodeDouble(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public final float getCommonFloat(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      float var2 = this.getCommonMMKV().decodeFloat(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public final int getCommonInt(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      int var2 = this.getCommonMMKV().decodeInt(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public final long getCommonLong(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      long var2 = this.getCommonMMKV().decodeLong(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public final String getCommonString(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      var1 = this.getCommonMMKV().decodeString(var1);
      MMKV.initialize(selfDir);
      return var1;
   }

   public final void initMMKV() {
      MMKV.initialize(selfDir, TPS$$ExternalSyntheticLambda0.INSTANCE);
      isInit = true;
   }

   public final Deferred<Unit> migrationDataAsync(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      return BuildersKt.async$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final Context $context;
         int label;

         {
            this.$context = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$context, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
               ResultKt.throwOnFailure(var1);
               SPType[] var12 = SPType.values();
               int var3 = var12.length;

               for(int var2 = 0; var2 < var3; ++var2) {
                  SPType var5 = var12[var2];

                  Exception var10000;
                  label68: {
                     SharedPreferences var4;
                     boolean var10001;
                     try {
                        var4 = TPS.INSTANCE.getSharedPreferences(this.$context, var5);
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label68;
                     }

                     if (var4 == null) {
                        continue;
                     }

                     Map var6;
                     try {
                        var6 = var4.getAll();
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label68;
                     }

                     if (var6 == null) {
                        continue;
                     }

                     MMKV var14;
                     try {
                        Intrinsics.checkNotNullExpressionValue(var6, "all");
                        if (!(var6.isEmpty() ^ true)) {
                           continue;
                        }

                        var14 = TPS.getMMKV$default(TPS.INSTANCE, var5.getKey(), 0, 2, (Object)null);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label68;
                     }

                     if (var14 != null) {
                        try {
                           Boxing.boxInt(var14.importFromSharedPreferences(var4));
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label68;
                        }
                     }

                     try {
                        var4.edit().clear().apply();
                        continue;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                     }
                  }

                  Exception var13 = var10000;
                  var13.printStackTrace();
               }

               return Unit.INSTANCE;
            }
         }
      }), 3, (Object)null);
   }

   public final void putBoolean(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public final void putByteArray(String var1, byte[] var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Intrinsics.checkNotNullParameter(var2, "value");
      this.putCommonValue(var1, var2);
   }

   public final void putDouble(String var1, double var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public final void putFloat(String var1, float var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public final void putInt(String var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public final void putLong(String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public final void putString(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public final void remove(SPType var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "spType");
      Intrinsics.checkNotNullParameter(var2, "key");
      MMKV var3 = this.getMMKV(var1.getKey(), var1.getMode());
      if (var3 != null) {
         var3.removeValueForKey(var2);
      }

   }

   public final void remove(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      MMKV var2 = getMMKV$default(this, (String)null, 0, 3, (Object)null);
      if (var2 != null) {
         var2.removeValueForKey(var1);
      }

   }

   public final void set(SPType var1, String var2, Object var3) {
      Intrinsics.checkNotNullParameter(var1, "spType");
      Intrinsics.checkNotNullParameter(var2, "key");
      Intrinsics.checkNotNullParameter(var3, "value");
      if (!isInit) {
         this.initMMKV();
      }

      this.setValue(var1.getKey(), var2, var3, var1.getMode());
   }

   public final void set(SPType var1, String var2, Object var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "spType");
      Intrinsics.checkNotNullParameter(var2, "key");
      Intrinsics.checkNotNullParameter(var3, "value");
      Intrinsics.checkNotNullParameter(var4, "relativePath");
      if (!isInit) {
         this.initMMKV();
      }

      this.setValue(var1.getKey(), var2, var3, var1.getMode(), var4);
   }

   public final void set(String var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Intrinsics.checkNotNullParameter(var2, "value");
      if (!isInit) {
         this.initMMKV();
      }

      setValue$default(this, (String)null, var1, var2, 0, 9, (Object)null);
   }
}
