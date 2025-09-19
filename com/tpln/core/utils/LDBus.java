package com.tpln.core.utils;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Lifecycle.Event;
import com.qihoo360.replugin.RePlugin;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u00011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J.\u0010\u001a\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\rJ \u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001e0\u001d\"\u0004\b\u0000\u0010\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001e0 J\"\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\rJ.\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001e0\u001d\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u0017\u001a\u00020\u00072\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u0002H\u001e\u0018\u00010\"H\u0002J\u0019\u0010#\u001a\u0004\u0018\u00010\u00142\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 ¢\u0006\u0002\u0010$J\u001c\u0010%\u001a\u00020\u00142\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 2\b\b\u0002\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0007J\u0018\u0010)\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0016H\u0002J\u0014\u0010+\u001a\u0004\u0018\u00010\u00012\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 J\u0016\u0010,\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0001J\"\u0010.\u001a\u00020/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R:\u0010\u0005\u001a.\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u0006j\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\f\u001a6\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\r0\u0006j\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\r`\tX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u000e\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00062"},
   d2 = {"Lcom/tpln/core/utils/LDBus;", "", "()V", "async", "", "events", "Ljava/util/HashMap;", "", "Lcom/tpln/core/utils/EventMutableLiveData;", "Lkotlin/collections/HashMap;", "handler", "Landroid/os/Handler;", "map", "Lkotlin/Function1;", "multiKey", "", "Lcom/tpln/core/utils/LDBus$MultiKeyEntity;", "separator", "sync", "addLifecycleObserver", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "key", "getHostClassLoader", "Ljava/lang/ClassLoader;", "multiObservers", "block", "observer", "Landroidx/lifecycle/MutableLiveData;", "T", "event", "Lcom/tpln/core/utils/LDBusEvent;", "type", "Ljava/lang/Class;", "post", "(Lcom/tpln/core/utils/LDBusEvent;)Lkotlin/Unit;", "postDelay", "delayTime", "", "remove", "removeForLifecycleOwner", "source", "send", "sendSpecial", "data", "sendSpecialPlugin", "", "packageName", "MultiKeyEntity", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LDBus {
   public static final LDBus INSTANCE = new LDBus();
   private static final int async = 2;
   private static final HashMap<String, EventMutableLiveData<Object>> events = new HashMap();
   private static final Handler handler = (Handler)(new Handler(Looper.getMainLooper()) {
      public void handleMessage(Message var1) {
         Intrinsics.checkNotNullParameter(var1, "msg");
         super.handleMessage(var1);

         Exception var10000;
         label59: {
            int var2;
            boolean var10001;
            try {
               var2 = var1.what;
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label59;
            }

            Object var11;
            NullPointerException var12;
            if (var2 != 1) {
               label64: {
                  if (var2 != 2) {
                     return;
                  }

                  LDBus var3;
                  try {
                     var3 = LDBus.INSTANCE;
                     var11 = var1.obj;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label64;
                  }

                  if (var11 != null) {
                     try {
                        var3.send((LDBusEvent)var11);
                        return;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                     }
                  } else {
                     try {
                        var12 = new NullPointerException("null cannot be cast to non-null type com.tpln.core.utils.LDBusEvent<*>");
                        throw var12;
                     } catch (Exception var4) {
                        var10000 = var4;
                        var10001 = false;
                     }
                  }
               }
            } else {
               label55: {
                  try {
                     var11 = var1.obj;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label55;
                  }

                  if (var11 != null) {
                     try {
                        LDBusEventMessage var13 = (LDBusEventMessage)var11;
                        var13.getObserver().setValue(var13.getData());
                        return;
                     } catch (Exception var6) {
                        var10000 = var6;
                        var10001 = false;
                     }
                  } else {
                     try {
                        var12 = new NullPointerException("null cannot be cast to non-null type com.tpln.core.utils.LDBusEventMessage<*>");
                        throw var12;
                     } catch (Exception var5) {
                        var10000 = var5;
                        var10001 = false;
                     }
                  }
               }
            }
         }

         Exception var14 = var10000;
         var14.getStackTrace();
      }
   });
   private static final HashMap<String, Function1<Object, Object>> map = new HashMap();
   private static final HashMap<String, List<MultiKeyEntity>> multiKey = new HashMap();
   public static final String separator = "#";
   private static final int sync = 1;

   private LDBus() {
   }

   private final void addLifecycleObserver(LifecycleOwner var1, String var2) {
      if (var1 != null) {
         Lifecycle var3 = var1.getLifecycle();
         if (var3 != null) {
            var3.addObserver((LifecycleObserver)(new LifecycleEventObserver(var2) {
               final String $key;

               {
                  this.$key = var1;
               }

               public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
                  Intrinsics.checkNotNullParameter(var1, "source");
                  Intrinsics.checkNotNullParameter(var2, "event");
                  if (var2 == Event.ON_DESTROY) {
                     LDBus.INSTANCE.removeForLifecycleOwner(this.$key, var1);
                  }

               }
            }));
         }
      }

   }

   // $FF: synthetic method
   static void addLifecycleObserver$default(LDBus var0, LifecycleOwner var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      var0.addLifecycleObserver(var1, var2);
   }

   private final ClassLoader getHostClassLoader() {
      ClassLoader var1;
      if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
         var1 = RePlugin.getHostClassLoader();
      } else {
         Application var2 = AppManagerKt.getApplication();
         if (var2 != null) {
            Context var3 = var2.getApplicationContext();
            if (var3 != null) {
               var1 = var3.getClassLoader();
               return var1;
            }
         }

         var1 = null;
      }

      return var1;
   }

   // $FF: synthetic method
   public static void multiObservers$default(LDBus var0, LifecycleOwner var1, String var2, Function1 var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      var0.multiObservers(var1, var2, var3);
   }

   private final <T> MutableLiveData<T> observer(String var1, Class<T> var2) {
      HashMap var4 = events;
      if (!var4.containsKey(var1)) {
         ((Map)var4).put(var1, new EventMutableLiveData());
      }

      Object var3 = var4.get(var1);
      Objects.requireNonNull(var3, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.tpln.core.utils.LDBus.observer>");
      return (MutableLiveData)var3;
   }

   // $FF: synthetic method
   static MutableLiveData observer$default(LDBus var0, String var1, Class var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      return var0.observer(var1, var2);
   }

   // $FF: synthetic method
   public static void postDelay$default(LDBus var0, LDBusEvent var1, long var2, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = 0L;
      }

      var0.postDelay(var1, var2);
   }

   private final void removeForLifecycleOwner(String var1, LifecycleOwner var2) {
      List var3 = (List)multiKey.get(var1);
      if (var3 != null) {
         Iterator var4 = var3.iterator();
         if (var4 != null) {
            while(var4.hasNext()) {
               if (Intrinsics.areEqual(((MultiKeyEntity)var4.next()).getLifecycleOwner(), var2)) {
                  var4.remove();
               }
            }
         }
      }

   }

   // $FF: synthetic method
   public static boolean sendSpecialPlugin$default(LDBus var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      return var0.sendSpecialPlugin(var1, var2, var3);
   }

   public final void multiObservers(LifecycleOwner var1, String var2, Function1<Object, Unit> var3) {
      Intrinsics.checkNotNullParameter(var2, "key");
      Intrinsics.checkNotNullParameter(var3, "block");
      HashMap var4 = multiKey;
      List var7;
      if (!var4.containsKey(var2)) {
         ((Map)var4).put(var2, (List)(new ArrayList()));
         this.addLifecycleObserver(var1, var2);
         var7 = (List)var4.get(var2);
         if (var7 != null) {
            var7.add(new MultiKeyEntity(var1, var3));
         }
      } else {
         List var6 = (List)var4.get(var2);
         MultiKeyEntity var8 = null;
         Object var5 = null;
         if (var6 != null) {
            Iterator var10 = ((Iterable)var6).iterator();

            Object var9;
            do {
               var9 = var5;
               if (!var10.hasNext()) {
                  break;
               }

               var9 = var10.next();
            } while(!Intrinsics.areEqual(((MultiKeyEntity)var9).getLifecycleOwner(), var1));

            var8 = (MultiKeyEntity)var9;
         }

         if (var8 == null) {
            this.addLifecycleObserver(var1, var2);
            var7 = (List)multiKey.get(var2);
            if (var7 != null) {
               var7.add(new MultiKeyEntity(var1, var3));
            }
         }
      }

   }

   public final <T> MutableLiveData<T> observer(LDBusEvent<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      HashMap var2 = events;
      if (!var2.containsKey(var1.getKey())) {
         ((Map)var2).put(var1.getKey(), new EventMutableLiveData());
      }

      Object var3 = var2.get(var1.getKey());
      Objects.requireNonNull(var3, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.tpln.core.utils.LDBus.observer>");
      return (MutableLiveData)var3;
   }

   public final void observer(String var1, Function1<Object, Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Intrinsics.checkNotNullParameter(var2, "block");
      HashMap var3 = map;
      if (var3.containsKey(var1)) {
         var3.remove(var1);
      }

      ((Map)var3).put(var1, var2);
   }

   public final Unit post(LDBusEvent<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      MutableLiveData var2 = this.observer(var1.getKey(), Object.class);
      Unit var3;
      if (var1.getData() != null) {
         var2.postValue(var1.getData());
         var3 = Unit.INSTANCE;
      } else {
         var3 = null;
      }

      return var3;
   }

   public final void postDelay(LDBusEvent<?> var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "event");
      Handler var5 = handler;
      Message var4 = Message.obtain();
      var4.what = 2;
      var4.obj = var1;
      var5.sendMessageDelayed(var4, var2);
   }

   public final void remove(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      map.remove(var1);
      multiKey.remove(var1);
   }

   public final Object send(LDBusEvent<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      MutableLiveData var2 = this.observer(var1.getKey(), Object.class);
      Object var5;
      if (var1.getData() != null) {
         if (LDBusKt.isMainThread()) {
            var2.setValue(var1.getData());
            var5 = Unit.INSTANCE;
         } else {
            Handler var4 = handler;
            Message var3 = Message.obtain();
            var3.what = 1;
            var3.obj = new LDBusEventMessage(var2, var1.getData());
            var5 = var4.sendMessage(var3);
         }
      } else {
         var5 = null;
      }

      return var5;
   }

   public final void sendSpecial(String var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Intrinsics.checkNotNullParameter(var2, "data");
      CharSequence var3 = (CharSequence)var1;
      if (StringsKt.contains$default(var3, (CharSequence)"#", false, 2, (Object)null)) {
         var1 = var1.substring(0, StringsKt.indexOf$default(var3, "#", 0, false, 6, (Object)null) + 1);
         Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
         Iterator var7 = ((Map)map).entrySet().iterator();

         Map.Entry var4;
         while(var7.hasNext()) {
            var4 = (Map.Entry)var7.next();
            if (StringsKt.startsWith$default((String)var4.getKey(), var1, false, 2, (Object)null)) {
               ((Function1)var4.getValue()).invoke(var2);
            }
         }

         var7 = ((Map)multiKey).entrySet().iterator();

         while(true) {
            do {
               if (!var7.hasNext()) {
                  return;
               }

               var4 = (Map.Entry)var7.next();
            } while(!StringsKt.startsWith$default((String)var4.getKey(), var1, false, 2, (Object)null));

            Iterator var9 = ((Iterable)var4.getValue()).iterator();

            while(var9.hasNext()) {
               ((MultiKeyEntity)var9.next()).getFunc().invoke(var2);
            }
         }
      } else {
         Function1 var8 = (Function1)map.get(var1);
         if (var8 != null) {
            var8.invoke(var2);
         }

         List var5 = (List)multiKey.get(var1);
         if (var5 != null) {
            Iterator var6 = ((Iterable)var5).iterator();

            while(var6.hasNext()) {
               ((MultiKeyEntity)var6.next()).getFunc().invoke(var2);
            }
         }
      }

   }

   public final boolean sendSpecialPlugin(String var1, String var2, String var3) {
      ClassLoader var4;
      Object var5;
      Exception var10000;
      boolean var10001;
      Exception var17;
      label103: {
         label110: {
            Intrinsics.checkNotNullParameter(var2, "key");
            Intrinsics.checkNotNullParameter(var3, "data");
            var5 = null;
            if (var1 != null) {
               ClassLoader var15;
               label107: {
                  try {
                     if (RePlugin.isPluginInstalled(var1) && RePlugin.isPluginUsed(var1)) {
                        var15 = RePlugin.fetchClassLoader(var1);
                        break label107;
                     }
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label110;
                  }

                  try {
                     var15 = (ClassLoader)null;
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label110;
                  }

                  var15 = null;
               }

               var4 = var15;
               if (var15 != null) {
                  break label103;
               }
            }

            try {
               var4 = this.getHostClassLoader();
               break label103;
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
            }
         }

         var17 = var10000;
         var17.printStackTrace();
         var4 = this.getHostClassLoader();
      }

      label108: {
         Class var18;
         if (var4 != null) {
            try {
               var18 = var4.loadClass("com.tpln.core.bean.PluginMsgEntity");
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label108;
            }
         } else {
            var18 = null;
         }

         Constructor var20;
         if (var18 != null) {
            try {
               var20 = var18.getConstructor(String.class, String.class);
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label108;
            }
         } else {
            var20 = null;
         }

         Object var16;
         if (var20 != null) {
            try {
               var16 = var20.newInstance(var2, var3);
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label108;
            }
         } else {
            var16 = null;
         }

         Method var19 = (Method)var5;
         if (var18 != null) {
            try {
               var19 = var18.getDeclaredMethod("sendHostEvent");
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label108;
            }
         }

         if (var19 != null) {
            try {
               var19.setAccessible(true);
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label108;
            }
         }

         if (var19 == null) {
            return true;
         }

         try {
            var19.invoke(var16);
            return true;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      var17 = var10000;
      var17.printStackTrace();
      return false;
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"},
      d2 = {"Lcom/tpln/core/utils/LDBus$MultiKeyEntity;", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "func", "Lkotlin/Function1;", "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;)V", "getFunc", "()Lkotlin/jvm/functions/Function1;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class MultiKeyEntity {
      private final Function1<Object, Object> func;
      private final LifecycleOwner lifecycleOwner;

      public MultiKeyEntity(LifecycleOwner var1, Function1<Object, ? extends Object> var2) {
         Intrinsics.checkNotNullParameter(var2, "func");
         super();
         this.lifecycleOwner = var1;
         this.func = var2;
      }

      // $FF: synthetic method
      public MultiKeyEntity(LifecycleOwner var1, Function1 var2, int var3, DefaultConstructorMarker var4) {
         if ((var3 & 1) != 0) {
            var1 = null;
         }

         this(var1, var2);
      }

      public final Function1<Object, Object> getFunc() {
         return this.func;
      }

      public final LifecycleOwner getLifecycleOwner() {
         return this.lifecycleOwner;
      }
   }
}
