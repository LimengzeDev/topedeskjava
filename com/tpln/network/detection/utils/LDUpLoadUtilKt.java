package com.tpln.network.detection.utils;

import com.tpln.core.storage.TPSKV;
import com.tpln.network.detection.service.DetectionService;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.OSSAuthMode;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u001aN\u0010\u0000\u001a\u00020\u00012#\u0010\u0002\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u00032!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0003\u001a$\u0010\u000b\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u000f¨\u0006\u0011"},
   d2 = {"getUploadOssToken", "", "onSuccess", "Lkotlin/Function1;", "Lcom/tpln/network/entity/OSSAuthMode;", "Lkotlin/ParameterName;", "name", "data", "onFailure", "Ljava/lang/Exception;", "e", "uploadData", "log", "", "map", "", "", "network_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class LDUpLoadUtilKt {
   public static final void getUploadOssToken(Function1<? super OSSAuthMode, Unit> var0, Function1<? super Exception, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "onSuccess");
      Intrinsics.checkNotNullParameter(var1, "onFailure");
      DetectionService var2 = (DetectionService)RetrofitToolFactory.Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(DetectionService.class);
      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, var1, var0, (Continuation)null) {
         final Function1<Exception, Unit> $onFailure;
         final Function1<OSSAuthMode, Unit> $onSuccess;
         final DetectionService $service;
         int label;

         {
            this.$service = var1;
            this.$onFailure = var2;
            this.$onSuccess = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$service, this.$onFailure, this.$onSuccess, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label83: {
               Object var4;
               boolean var10001;
               Continuation var17;
               label84: {
                  var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  Object var15;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           } catch (Exception var6) {
                              var10000 = var6;
                              var10001 = false;
                              break label83;
                           }
                        }

                        try {
                           ResultKt.throwOnFailure(var1);
                           break label84;
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label83;
                        }
                     }

                     try {
                        ResultKt.throwOnFailure(var1);
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label83;
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);

                     try {
                        DetectionService var3 = this.$service;
                        Continuation var13 = (Continuation)this;
                        this.label = 1;
                        var15 = var3.getUploadOssToken(var13);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label83;
                     }

                     var1 = var15;
                     if (var15 == var4) {
                        return var4;
                     }
                  }

                  try {
                     BaseModel var14 = (BaseModel)var1;
                     var17 = (Continuation)this;
                     this.label = 2;
                     var15 = BaseModelKt.executeResponse$default(var14, (Function3)null, (Function2)null, var17, 3, (Object)null);
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label83;
                  }

                  var1 = var15;
                  if (var15 == var4) {
                     return var4;
                  }
               }

               try {
                  Result var5 = (Result)var1;
                  if (var5 instanceof Result.Success) {
                     CoroutineContext var19 = (CoroutineContext)Dispatchers.getMain();
                     Function2 var21 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, this.$onSuccess, (Continuation)null) {
                        final Function1<OSSAuthMode, Unit> $onSuccess;
                        final Result<OSSAuthMode> $result;
                        int label;

                        {
                           this.$result = var1;
                           this.$onSuccess = var2;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           return (Continuation)(new <anonymous constructor>(this.$result, this.$onSuccess, var2));
                        }

                        public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label == 0) {
                              ResultKt.throwOnFailure(var1);
                              Unit var2;
                              if ((OSSAuthMode)((Result.Success)this.$result).getData() != null) {
                                 this.$onSuccess.invoke(((Result.Success)this.$result).getData());
                                 var2 = Unit.INSTANCE;
                              } else {
                                 var2 = null;
                              }

                              return var2;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     };
                     Function2 var22 = (Function2)var21;
                     var17 = (Continuation)this;
                     this.label = 3;
                     if (BuildersKt.withContext(var19, var22, var17) == var4) {
                        return var4;
                     }

                     return Unit.INSTANCE;
                  }
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label83;
               }

               try {
                  Function1 var18 = this.$onFailure;
                  Exception var20 = new Exception("获取上传token失败");
                  var18.invoke(var20);
                  return Unit.INSTANCE;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            Exception var16 = var10000;
            var16.printStackTrace();
            this.$onFailure.invoke(var16);
            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   public static final void uploadData(String var0, Map<String, ? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "map");
      DetectionService var2 = (DetectionService)RetrofitToolFactory.Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(DetectionService.class);
      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, var2, (Continuation)null) {
         final String $log;
         final Map<String, Object> $map;
         final DetectionService $service;
         int label;

         {
            this.$log = var1;
            this.$map = var2;
            this.$service = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$log, this.$map, this.$service, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label93: {
               Continuation var3;
               Object var4;
               boolean var10001;
               label78: {
                  var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  Object var15;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           } catch (Exception var6) {
                              var10000 = var6;
                              var10001 = false;
                              break label93;
                           }
                        }

                        try {
                           ResultKt.throwOnFailure(var1);
                           break label78;
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label93;
                        }
                     }

                     try {
                        ResultKt.throwOnFailure(var1);
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label93;
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);

                     try {
                        Map var12 = MapsKt.mapOf(new Pair[]{TuplesKt.to("detectionLog", this.$log), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId()), TuplesKt.to("customData", this.$map.toString())});
                        DetectionService var5 = this.$service;
                        var3 = (Continuation)this;
                        this.label = 1;
                        var15 = var5.detection(var12, var3);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label93;
                     }

                     var1 = var15;
                     if (var15 == var4) {
                        return var4;
                     }
                  }

                  try {
                     BaseModel var13 = (BaseModel)var1;
                     var3 = (Continuation)this;
                     this.label = 2;
                     var15 = BaseModelKt.executeResponse$default(var13, (Function3)null, (Function2)null, var3, 3, (Object)null);
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label93;
                  }

                  var1 = var15;
                  if (var15 == var4) {
                     return var4;
                  }
               }

               try {
                  Result var17 = (Result)var1;
                  if (!(var17 instanceof Result.Success)) {
                     return Unit.INSTANCE;
                  }

                  CoroutineContext var16 = (CoroutineContext)Dispatchers.getMain();
                  Function2 var18 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var17, (Continuation)null) {
                     final Result<Object> $result;
                     int label;

                     {
                        this.$result = var1;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$result, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           Unit var2;
                           if (((Result.Success)this.$result).getData() != null) {
                              var2 = Unit.INSTANCE;
                           } else {
                              var2 = null;
                           }

                           return var2;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  };
                  var18 = (Function2)var18;
                  var3 = (Continuation)this;
                  this.label = 3;
                  var1 = BuildersKt.withContext(var16, var18, var3);
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label93;
               }

               if (var1 == var4) {
                  return var4;
               }

               return Unit.INSTANCE;
            }

            Exception var14 = var10000;
            var14.printStackTrace();
            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }
}
