package com.tpln.desktop_login.utils;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jsoup.Jsoup;

@Metadata(
   d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\b\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"},
   d2 = {"mListener", "Lcom/tpln/desktop_login/utils/OnNetListener;", "getDataByJsoup", "", "setNetListener", "listener", "desktop_login_release"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class NetCheckUtilsKt {
   private static OnNetListener mListener;

   private static final void getDataByJsoup() {
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               Ref.ObjectRef var4 = new Ref.ObjectRef();

               try {
                  var4.element = Jsoup.connect(Jsoup.connect("http://xx.nstool.netease.com").timeout(5000).get().select("iframe").attr("src")).timeout(5000).get().body().text();
               } catch (Exception var6) {
                  var6.printStackTrace();
               }

               CoroutineContext var7 = (CoroutineContext)Dispatchers.getMain();
               Function2 var8 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, (Continuation)null) {
                  final Ref.ObjectRef<String> $dns;
                  private Object L$0;
                  int label;

                  {
                     this.$dns = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     Function2 var3 = new <anonymous constructor>(this.$dns, var2);
                     var3.L$0 = var1;
                     return (Continuation)var3;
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
                        CoroutineScope var9 = (CoroutineScope)this.L$0;
                        String var10 = (String)this.$dns.element;
                        Unit var13;
                        if (var10 != null) {
                           Object var2 = null;

                           label44: {
                              label53: {
                                 String[] var12;
                                 boolean var10001;
                                 try {
                                    Object[] var11 = ((Collection)StringsKt.split$default((CharSequence)var10, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
                                    Intrinsics.checkNotNull(var11, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                                    var12 = (String[])var11;
                                 } catch (Exception var8) {
                                    var10001 = false;
                                    break label53;
                                 }

                                 String var3 = var12[2];
                                 String var4 = var12[5];

                                 OnNetListener var5;
                                 try {
                                    var5 = NetCheckUtilsKt.mListener;
                                 } catch (Exception var7) {
                                    var10001 = false;
                                    break label53;
                                 }

                                 var13 = (Unit)var2;
                                 if (var5 == null) {
                                    break label44;
                                 }

                                 try {
                                    var5.onResult(var3, var4);
                                    var13 = Unit.INSTANCE;
                                    break label44;
                                 } catch (Exception var6) {
                                    var10001 = false;
                                 }
                              }

                              OnNetListener var14 = NetCheckUtilsKt.mListener;
                              var13 = (Unit)var2;
                              if (var14 != null) {
                                 var14.onResult("ip解析失败1", "dns解析失败1");
                                 var13 = Unit.INSTANCE;
                              }
                           }

                           if (var13 != null) {
                              return Unit.INSTANCE;
                           }
                        }

                        OnNetListener var15 = NetCheckUtilsKt.mListener;
                        if (var15 != null) {
                           var15.onResult("ip解析失败,网址返回空", "dns解析失败,网址返回空");
                           var13 = Unit.INSTANCE;
                        }

                        return Unit.INSTANCE;
                     }
                  }
               });
               Continuation var5 = (Continuation)this;
               this.label = 1;
               if (BuildersKt.withContext(var7, var8, var5) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   public static final void setNetListener(OnNetListener var0) {
      Intrinsics.checkNotNullParameter(var0, "listener");
      mListener = var0;
      getDataByJsoup();
   }
}
