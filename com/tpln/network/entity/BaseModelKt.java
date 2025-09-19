package com.tpln.network.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(
   d1 = {"\u0000>\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a`\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\b\b\u0000\u0010\u0005*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\u00050\u000423\b\u0002\u0010\u0007\u001a-\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b¢\u0006\u0002\b\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u001a`\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\b\b\u0000\u0010\u0005*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\u00050\u000423\b\u0002\u0010\u0010\u001a-\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u0001H\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b¢\u0006\u0002\b\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u001a\u008d\u0001\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0012\"\b\b\u0000\u0010\u0005*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\u00050\u000423\b\u0002\u0010\u0010\u001a-\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u0001H\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b¢\u0006\u0002\b\r2+\b\u0002\u0010\u0007\u001a%\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0013¢\u0006\u0002\b\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001aÆ\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0012\"\b\b\u0000\u0010\u0005*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\u00050\u000423\b\u0002\u0010\u0010\u001a-\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u0001H\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b¢\u0006\u0002\b\r2+\b\u0002\u0010\u0007\u001a%\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0013¢\u0006\u0002\b\r27\b\u0002\u0010\u0016\u001a1\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b¢\u0006\u0002\b\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"},
   d2 = {"JSON_PARSE_ERROR", "", "NET_ERROR", "doError", "Lcom/tpln/network/entity/BaseModel;", "T", "", "errorBlock", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/tpln/network/entity/BaseModel;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doSuccess", "successBlock", "executeResponse", "Lcom/tpln/network/entity/Result;", "Lkotlin/Function2;", "(Lcom/tpln/network/entity/BaseModel;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeResponseSpecial", "otherResult", "(Lcom/tpln/network/entity/BaseModel;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class BaseModelKt {
   public static final long JSON_PARSE_ERROR = -1000L;
   public static final long NET_ERROR = -1001L;

   public static final <T> Object doError(BaseModel<T> var0, Function3<? super CoroutineScope, ? super String, ? super Continuation<? super Unit>, ? extends Object> var1, Continuation<? super BaseModel<T>> var2) {
      return CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super BaseModel<T>>, Object>(var1, var0, (Continuation)null) {
         final Function3<CoroutineScope, String, Continuation<? super Unit>, Object> $errorBlock;
         final BaseModel<T> $this_doError;
         private Object L$0;
         int label;

         {
            this.$errorBlock = var1;
            this.$this_doError = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$errorBlock, this.$this_doError, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super BaseModel<T>> var2) {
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
               CoroutineScope var5 = (CoroutineScope)this.L$0;
               Function3 var6 = this.$errorBlock;
               if (var6 != null) {
                  String var4 = this.$this_doError.getMessage();
                  this.label = 1;
                  if (var6.invoke(var5, var4, this) == var3) {
                     return var3;
                  }
               }
            }

            return this.$this_doError;
         }
      }), var2);
   }

   // $FF: synthetic method
   public static Object doError$default(BaseModel var0, Function3 var1, Continuation var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      return doError(var0, var1, var2);
   }

   public static final <T> Object doSuccess(BaseModel<T> var0, Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1, Continuation<? super BaseModel<T>> var2) {
      return CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super BaseModel<T>>, Object>(var1, var0, (Continuation)null) {
         final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $successBlock;
         final BaseModel<T> $this_doSuccess;
         private Object L$0;
         int label;

         {
            this.$successBlock = var1;
            this.$this_doSuccess = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$successBlock, this.$this_doSuccess, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super BaseModel<T>> var2) {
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
               CoroutineScope var5 = (CoroutineScope)this.L$0;
               Function3 var6 = this.$successBlock;
               if (var6 != null) {
                  Object var4 = this.$this_doSuccess.getData();
                  this.label = 1;
                  if (var6.invoke(var5, var4, this) == var3) {
                     return var3;
                  }
               }
            }

            return this.$this_doSuccess;
         }
      }), var2);
   }

   // $FF: synthetic method
   public static Object doSuccess$default(BaseModel var0, Function3 var1, Continuation var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      return doSuccess(var0, var1, var2);
   }

   public static final <T> Object executeResponse(BaseModel<T> var0, Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> var2, Continuation<? super Result<? extends T>> var3) {
      return CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object>(var0, var1, var2, (Continuation)null) {
         final Function2<CoroutineScope, Continuation<? super Unit>, Object> $errorBlock;
         final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $successBlock;
         final BaseModel<T> $this_executeResponse;
         private Object L$0;
         int label;

         {
            this.$this_executeResponse = var1;
            this.$successBlock = var2;
            this.$errorBlock = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_executeResponse, this.$successBlock, this.$errorBlock, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Result<? extends T>> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Result var9;
            label97: {
               label98: {
                  label99: {
                     label100: {
                        Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        if (var2 != 0) {
                           if (var2 == 1) {
                              ResultKt.throwOnFailure(var1);
                              break label98;
                           }

                           if (var2 == 2) {
                              ResultKt.throwOnFailure(var1);
                              break label100;
                           }

                           if (var2 != 3) {
                              if (var2 == 4) {
                                 ResultKt.throwOnFailure(var1);
                                 break label97;
                              }

                              if (var2 != 5) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              ResultKt.throwOnFailure(var1);
                              break label99;
                           }

                           ResultKt.throwOnFailure(var1);
                        } else {
                           ResultKt.throwOnFailure(var1);
                           CoroutineScope var8 = (CoroutineScope)this.L$0;
                           if (this.$this_executeResponse.getCode() != 0L) {
                              Function2 var12 = this.$errorBlock;
                              if (var12 != null) {
                                 this.label = 5;
                                 if (var12.invoke(var8, this) == var5) {
                                    return var5;
                                 }
                              }
                              break label99;
                           }

                           Function3 var11;
                           Object var13;
                           if (this.$this_executeResponse.getData() == null) {
                              var11 = this.$successBlock;
                              if (var11 != null) {
                                 var13 = this.$this_executeResponse.getData();
                                 this.label = 1;
                                 if (var11.invoke(var8, var13, this) == var5) {
                                    return var5;
                                 }
                              }
                              break label98;
                           }

                           if (!(this.$this_executeResponse.getData() instanceof List)) {
                              var11 = this.$successBlock;
                              if (var11 != null) {
                                 var13 = this.$this_executeResponse.getData();
                                 this.label = 4;
                                 if (var11.invoke(var8, var13, this) == var5) {
                                    return var5;
                                 }
                              }
                              break label97;
                           }

                           Object var6;
                           Function3 var7;
                           if (((List)this.$this_executeResponse.getData()).isEmpty()) {
                              var7 = this.$successBlock;
                              if (var7 != null) {
                                 var6 = this.$this_executeResponse.getData();
                                 this.label = 2;
                                 if (var7.invoke(var8, var6, this) == var5) {
                                    return var5;
                                 }
                              }
                              break label100;
                           }

                           var7 = this.$successBlock;
                           if (var7 != null) {
                              var6 = this.$this_executeResponse.getData();
                              this.label = 3;
                              if (var7.invoke(var8, var6, this) == var5) {
                                 return var5;
                              }
                           }
                        }

                        var9 = (Result)(new Result.Success(this.$this_executeResponse.getData(), (String)null, 2, (DefaultConstructorMarker)null));
                        return var9;
                     }

                     var9 = (Result)(new Result.NoData((Integer)null, (Integer)null, this.$this_executeResponse.getMessage(), 3, (DefaultConstructorMarker)null));
                     return var9;
                  }

                  String var10 = this.$this_executeResponse.getMessage();
                  long var3 = this.$this_executeResponse.getCode();
                  var9 = (Result)(new Result.Error((Throwable)null, var10, this.$this_executeResponse.getData(), var3, 1, (DefaultConstructorMarker)null));
                  return var9;
               }

               var9 = (Result)(new Result.Success((Object)null, this.$this_executeResponse.getMessage(), 1, (DefaultConstructorMarker)null));
               return var9;
            }

            var9 = (Result)(new Result.Success(this.$this_executeResponse.getData(), this.$this_executeResponse.getMessage()));
            return var9;
         }
      }), var3);
   }

   // $FF: synthetic method
   public static Object executeResponse$default(BaseModel var0, Function3 var1, Function2 var2, Continuation var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      return executeResponse(var0, var1, var2, var3);
   }

   public static final <T> Object executeResponseSpecial(BaseModel<T> var0, Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> var2, Function3<? super CoroutineScope, ? super BaseModel<Object>, ? super Continuation<? super Unit>, ? extends Object> var3, Continuation<? super Result<? extends T>> var4) {
      return CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object>(var0, var1, var3, var2, (Continuation)null) {
         final Function2<CoroutineScope, Continuation<? super Unit>, Object> $errorBlock;
         final Function3<CoroutineScope, BaseModel<Object>, Continuation<? super Unit>, Object> $otherResult;
         final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $successBlock;
         final BaseModel<T> $this_executeResponseSpecial;
         private Object L$0;
         int label;

         {
            this.$this_executeResponseSpecial = var1;
            this.$successBlock = var2;
            this.$otherResult = var3;
            this.$errorBlock = var4;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_executeResponseSpecial, this.$successBlock, this.$otherResult, this.$errorBlock, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Result<? extends T>> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Result var10;
            label149: {
               label150: {
                  label151: {
                     label152: {
                        label133: {
                           CoroutineScope var4;
                           Object var5;
                           Function3 var11;
                           BaseModel var14;
                           label134: {
                              label135: {
                                 BaseModel var9;
                                 Function3 var13;
                                 label111: {
                                    label110: {
                                       var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       switch (this.label) {
                                          case 0:
                                             ResultKt.throwOnFailure(var1);
                                             CoroutineScope var8 = (CoroutineScope)this.L$0;
                                             if (this.$this_executeResponseSpecial.getCode() != 0L) {
                                                Function2 var16 = this.$errorBlock;
                                                var4 = var8;
                                                if (var16 != null) {
                                                   this.L$0 = var8;
                                                   this.label = 9;
                                                   var4 = var8;
                                                   if (var16.invoke(var8, this) == var5) {
                                                      return var5;
                                                   }
                                                }
                                                break label110;
                                             }

                                             Object var15;
                                             if (this.$this_executeResponseSpecial.getData() == null) {
                                                var13 = this.$successBlock;
                                                var4 = var8;
                                                if (var13 != null) {
                                                   var15 = this.$this_executeResponseSpecial.getData();
                                                   this.L$0 = var8;
                                                   this.label = 1;
                                                   var4 = var8;
                                                   if (var13.invoke(var8, var15, this) == var5) {
                                                      return var5;
                                                   }
                                                }
                                                break label111;
                                             }

                                             Object var6;
                                             Function3 var7;
                                             if (this.$this_executeResponseSpecial.getData() instanceof List) {
                                                if (!((List)this.$this_executeResponseSpecial.getData()).isEmpty()) {
                                                   var13 = this.$successBlock;
                                                   var4 = var8;
                                                   if (var13 != null) {
                                                      var15 = this.$this_executeResponseSpecial.getData();
                                                      this.L$0 = var8;
                                                      this.label = 5;
                                                      var4 = var8;
                                                      if (var13.invoke(var8, var15, this) == var5) {
                                                         return var5;
                                                      }
                                                   }
                                                   break label134;
                                                }

                                                var7 = this.$successBlock;
                                                var4 = var8;
                                                if (var7 != null) {
                                                   var6 = this.$this_executeResponseSpecial.getData();
                                                   this.L$0 = var8;
                                                   this.label = 3;
                                                   var4 = var8;
                                                   if (var7.invoke(var8, var6, this) == var5) {
                                                      return var5;
                                                   }
                                                }
                                                break label135;
                                             }

                                             var7 = this.$successBlock;
                                             var4 = var8;
                                             if (var7 != null) {
                                                var6 = this.$this_executeResponseSpecial.getData();
                                                this.L$0 = var8;
                                                this.label = 7;
                                                var4 = var8;
                                                if (var7.invoke(var8, var6, this) == var5) {
                                                   return var5;
                                                }
                                             }
                                             break;
                                          case 1:
                                             var4 = (CoroutineScope)this.L$0;
                                             ResultKt.throwOnFailure(var1);
                                             break label111;
                                          case 2:
                                             ResultKt.throwOnFailure(var1);
                                             break label150;
                                          case 3:
                                             var4 = (CoroutineScope)this.L$0;
                                             ResultKt.throwOnFailure(var1);
                                             break label135;
                                          case 4:
                                             ResultKt.throwOnFailure(var1);
                                             break label133;
                                          case 5:
                                             var4 = (CoroutineScope)this.L$0;
                                             ResultKt.throwOnFailure(var1);
                                             break label134;
                                          case 6:
                                             ResultKt.throwOnFailure(var1);
                                             break label151;
                                          case 7:
                                             var4 = (CoroutineScope)this.L$0;
                                             ResultKt.throwOnFailure(var1);
                                             break;
                                          case 8:
                                             ResultKt.throwOnFailure(var1);
                                             break label152;
                                          case 9:
                                             var4 = (CoroutineScope)this.L$0;
                                             ResultKt.throwOnFailure(var1);
                                             break label110;
                                          case 10:
                                             ResultKt.throwOnFailure(var1);
                                             break label149;
                                          default:
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }

                                       var13 = this.$otherResult;
                                       if (var13 != null) {
                                          var9 = new BaseModel(0L, (String)null, this.$this_executeResponseSpecial.getTotalRows(), this.$this_executeResponseSpecial.getTablestore(), (Object)null, this.$this_executeResponseSpecial.getTimestampStr(), this.$this_executeResponseSpecial.getPath(), this.$this_executeResponseSpecial.getTimestamp(), this.$this_executeResponseSpecial.getHttpStatus(), this.$this_executeResponseSpecial.getSuccess(), this.$this_executeResponseSpecial.getExecuteTime(), this.$this_executeResponseSpecial.getCurrentTime(), 19, (DefaultConstructorMarker)null);
                                          this.L$0 = null;
                                          this.label = 8;
                                          if (var13.invoke(var4, var9, this) == var5) {
                                             return var5;
                                          }
                                       }
                                       break label152;
                                    }

                                    var11 = this.$otherResult;
                                    if (var11 != null) {
                                       var14 = new BaseModel(0L, (String)null, this.$this_executeResponseSpecial.getTotalRows(), this.$this_executeResponseSpecial.getTablestore(), (Object)null, this.$this_executeResponseSpecial.getTimestampStr(), this.$this_executeResponseSpecial.getPath(), this.$this_executeResponseSpecial.getTimestamp(), this.$this_executeResponseSpecial.getHttpStatus(), this.$this_executeResponseSpecial.getSuccess(), this.$this_executeResponseSpecial.getExecuteTime(), this.$this_executeResponseSpecial.getCurrentTime(), 19, (DefaultConstructorMarker)null);
                                       this.L$0 = null;
                                       this.label = 10;
                                       if (var11.invoke(var4, var14, this) == var5) {
                                          return var5;
                                       }
                                    }
                                    break label149;
                                 }

                                 var13 = this.$otherResult;
                                 if (var13 != null) {
                                    var9 = new BaseModel(0L, (String)null, this.$this_executeResponseSpecial.getTotalRows(), this.$this_executeResponseSpecial.getTablestore(), (Object)null, this.$this_executeResponseSpecial.getTimestampStr(), this.$this_executeResponseSpecial.getPath(), this.$this_executeResponseSpecial.getTimestamp(), this.$this_executeResponseSpecial.getHttpStatus(), this.$this_executeResponseSpecial.getSuccess(), this.$this_executeResponseSpecial.getExecuteTime(), this.$this_executeResponseSpecial.getCurrentTime(), 19, (DefaultConstructorMarker)null);
                                    this.L$0 = null;
                                    this.label = 2;
                                    if (var13.invoke(var4, var9, this) == var5) {
                                       return var5;
                                    }
                                 }
                                 break label150;
                              }

                              var11 = this.$otherResult;
                              if (var11 != null) {
                                 var14 = new BaseModel(0L, (String)null, this.$this_executeResponseSpecial.getTotalRows(), this.$this_executeResponseSpecial.getTablestore(), (Object)null, this.$this_executeResponseSpecial.getTimestampStr(), this.$this_executeResponseSpecial.getPath(), this.$this_executeResponseSpecial.getTimestamp(), this.$this_executeResponseSpecial.getHttpStatus(), this.$this_executeResponseSpecial.getSuccess(), this.$this_executeResponseSpecial.getExecuteTime(), this.$this_executeResponseSpecial.getCurrentTime(), 19, (DefaultConstructorMarker)null);
                                 this.L$0 = null;
                                 this.label = 4;
                                 if (var11.invoke(var4, var14, this) == var5) {
                                    return var5;
                                 }
                              }
                              break label133;
                           }

                           var11 = this.$otherResult;
                           if (var11 != null) {
                              var14 = new BaseModel(0L, (String)null, this.$this_executeResponseSpecial.getTotalRows(), this.$this_executeResponseSpecial.getTablestore(), (Object)null, this.$this_executeResponseSpecial.getTimestampStr(), this.$this_executeResponseSpecial.getPath(), this.$this_executeResponseSpecial.getTimestamp(), this.$this_executeResponseSpecial.getHttpStatus(), this.$this_executeResponseSpecial.getSuccess(), this.$this_executeResponseSpecial.getExecuteTime(), this.$this_executeResponseSpecial.getCurrentTime(), 19, (DefaultConstructorMarker)null);
                              this.L$0 = null;
                              this.label = 6;
                              if (var11.invoke(var4, var14, this) == var5) {
                                 return var5;
                              }
                           }
                           break label151;
                        }

                        var10 = (Result)(new Result.NoData((Integer)null, (Integer)null, this.$this_executeResponseSpecial.getMessage(), 3, (DefaultConstructorMarker)null));
                        return var10;
                     }

                     var10 = (Result)(new Result.Success(this.$this_executeResponseSpecial.getData(), this.$this_executeResponseSpecial.getMessage()));
                     return var10;
                  }

                  var10 = (Result)(new Result.Success(this.$this_executeResponseSpecial.getData(), (String)null, 2, (DefaultConstructorMarker)null));
                  return var10;
               }

               var10 = (Result)(new Result.Success((Object)null, this.$this_executeResponseSpecial.getMessage(), 1, (DefaultConstructorMarker)null));
               return var10;
            }

            String var12 = this.$this_executeResponseSpecial.getMessage();
            long var2 = this.$this_executeResponseSpecial.getCode();
            var10 = (Result)(new Result.Error((Throwable)null, var12, this.$this_executeResponseSpecial.getData(), var2, 1, (DefaultConstructorMarker)null));
            return var10;
         }
      }), var4);
   }

   // $FF: synthetic method
   public static Object executeResponseSpecial$default(BaseModel var0, Function3 var1, Function2 var2, Function3 var3, Continuation var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      return executeResponseSpecial(var0, var1, var2, var3, var4);
   }
}
