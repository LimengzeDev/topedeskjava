package com.tpln.verification.widget;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.verification.R;
import com.tpln.verification.model.CaptchaCheckIt;
import com.tpln.verification.model.CaptchaCheckOt;
import com.tpln.verification.model.CaptchaGetOt;
import com.tpln.verification.model.Input;
import com.tpln.verification.model.WordCaptchaGetIt;
import com.tpln.verification.network.Configuration;
import com.tpln.verification.network.ConstantsKt;
import com.tpln.verification.utils.AESUtil;
import com.tpln.verification.utils.ImageUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import retrofit2.Response;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001$B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u0006\u0010\u0017\u001a\u00020\u0015J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0006\u0010\u001c\u001a\u00020\u0015J\u0016\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\tR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"},
   d2 = {"Lcom/tpln/verification/widget/WordCaptchaDialog;", "Landroid/app/Dialog;", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "themeResId", "", "(Landroid/content/Context;I)V", "baseImageBase64", "", "handler", "Landroid/os/Handler;", "key", "mOnResultsListener", "Lcom/tpln/verification/widget/WordCaptchaDialog$OnResultsListener;", "getMOnResultsListener", "()Lcom/tpln/verification/widget/WordCaptchaDialog$OnResultsListener;", "setMOnResultsListener", "(Lcom/tpln/verification/widget/WordCaptchaDialog$OnResultsListener;)V", "mTitle", "checkCaptcha", "", "pointListStr", "initEvent", "loadCaptcha", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "refresh", "runUIDelayed", "run", "Ljava/lang/Runnable;", "de", "setOnResultsListener", "setTitle", "title", "OnResultsListener", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class WordCaptchaDialog extends Dialog {
   private String baseImageBase64;
   private Handler handler;
   private String key;
   private OnResultsListener mOnResultsListener;
   private String mTitle;

   // $FF: synthetic method
   public static void $r8$lambda$8xbk7EY20OosKPGjRqngyat1GW0(WordCaptchaDialog var0, View var1) {
      onCreate$lambda-1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ShyQ9kwnV124YvnsvPzKKHMP8VU(WordCaptchaDialog var0, View var1) {
      onCreate$lambda-2(var0, var1);
   }

   public WordCaptchaDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      this(var1, 0);
   }

   public WordCaptchaDialog(Context var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      super(var1, R.style.dialog);
      this.baseImageBase64 = "";
      this.key = "";
      Configuration.INSTANCE.setServer(Configuration.INSTANCE.getServer(var1, ConstantsKt.getUrlDefault()));
      Window var3 = this.getWindow();
      Intrinsics.checkNotNull(var3);
      var3.setGravity(17);
      var3 = this.getWindow();
      Intrinsics.checkNotNull(var3);
      var3.setLayout(-1, -2);
      Display var4 = ((Activity)var1).getWindowManager().getDefaultDisplay();
      var3 = this.getWindow();
      Intrinsics.checkNotNull(var3);
      WindowManager.LayoutParams var6 = var3.getAttributes();
      var6.width = var4.getWidth() * 9 / 10;
      Window var5 = this.getWindow();
      Intrinsics.checkNotNull(var5);
      var5.setAttributes(var6);
      this.setCanceledOnTouchOutside(false);
   }

   private final void checkCaptcha(String var1) {
      L.d(AESUtil.INSTANCE.encode(var1, this.key));
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this, (Continuation)null) {
         final String $pointListStr;
         int label;
         final WordCaptchaDialog this$0;

         // $FF: synthetic method
         public static void $r8$lambda$2gTBRvHmIny1L5FcuaR7fme3Egs(WordCaptchaDialog var0) {
            invokeSuspend$lambda-2(var0);
         }

         // $FF: synthetic method
         public static void $r8$lambda$TkhrACaz5P_KlNo3K5WkAJbubUY(WordCaptchaDialog var0) {
            invokeSuspend$lambda-1(var0);
         }

         // $FF: synthetic method
         public static void $r8$lambda$a98AmZL0Ngsk9QsF9ENednvrUTw(WordCaptchaDialog var0) {
            invokeSuspend$lambda-0(var0);
         }

         {
            this.$pointListStr = var1;
            this.this$0 = var2;
         }

         private static final void invokeSuspend$lambda_0/* $FF was: invokeSuspend$lambda-0*/(WordCaptchaDialog var0) {
            var0.dismiss();
            var0.loadCaptcha();
         }

         private static final void invokeSuspend$lambda_1/* $FF was: invokeSuspend$lambda-1*/(WordCaptchaDialog var0) {
            var0.loadCaptcha();
         }

         private static final void invokeSuspend$lambda_2/* $FF was: invokeSuspend$lambda-2*/(WordCaptchaDialog var0) {
            var0.loadCaptcha();
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$pointListStr, this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3;
            Exception var10000;
            Application var25;
            TextView var26;
            Resources var27;
            String var28;
            WordCaptchaDialog var31;
            label141: {
               Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               var3 = null;
               boolean var10001;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     ResultKt.throwOnFailure(var1);
                  } catch (Exception var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label141;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);

                  Object var24;
                  try {
                     CaptchaCheckOt var19 = new CaptchaCheckOt("clickWord", AESUtil.INSTANCE.encode(this.$pointListStr, this.this$0.key), Configuration.INSTANCE.getToken());
                     Deferred var4 = Configuration.INSTANCE.getServer().checkAsync(var19);
                     Continuation var20 = (Continuation)this;
                     this.label = 1;
                     var24 = var4.await(var20);
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label141;
                  }

                  var1 = var24;
                  if (var24 == var5) {
                     return var5;
                  }
               }

               Input var21;
               try {
                  var21 = (Input)((Response)var1).body();
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label141;
               }

               Boolean var23;
               label123: {
                  if (var21 != null) {
                     CaptchaCheckIt var22;
                     try {
                        var22 = (CaptchaCheckIt)var21.getData();
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label141;
                     }

                     if (var22 != null) {
                        try {
                           var23 = Boxing.boxBoolean(var22.getResult());
                           break label123;
                        } catch (Exception var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label141;
                        }
                     }
                  }

                  var23 = null;
               }

               label144: {
                  try {
                     if (!Intrinsics.areEqual(var23, Boxing.boxBoolean(true))) {
                        break label144;
                     }

                     var26 = (TextView)this.this$0.findViewById(R.id.bottomTitle);
                     var25 = AppManagerKt.getApplication();
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label141;
                  }

                  label93: {
                     if (var25 != null) {
                        try {
                           var27 = var25.getResources();
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label141;
                        }

                        if (var27 != null) {
                           try {
                              var28 = var27.getString(R.string.verification_success);
                              break label93;
                           } catch (Exception var7) {
                              var10000 = var7;
                              var10001 = false;
                              break label141;
                           }
                        }
                     }

                     var28 = null;
                  }

                  try {
                     var26.setText((CharSequence)var28);
                     ((TextView)this.this$0.findViewById(R.id.bottomTitle)).setTextColor(-16711936);
                     ((WordImageView)this.this$0.findViewById(R.id.wordView)).ok();
                     var31 = this.this$0;
                     WordCaptchaDialog$checkCaptcha$1$$ExternalSyntheticLambda2 var29 = new WordCaptchaDialog$checkCaptcha$1$$ExternalSyntheticLambda2(var31);
                     var31.runUIDelayed(var29, 1000);
                     StringBuilder var32 = new StringBuilder();
                     var32.append(Configuration.INSTANCE.getToken());
                     var32.append("---");
                     var32.append(this.$pointListStr);
                     String var30 = var32.toString();
                     OnResultsListener var34 = this.this$0.getMOnResultsListener();
                     Intrinsics.checkNotNull(var34);
                     var34.onResultsClick(AESUtil.INSTANCE.encode(var30, this.this$0.key));
                     return Unit.INSTANCE;
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label141;
                  }
               }

               try {
                  if (!Intrinsics.areEqual(var23, Boxing.boxBoolean(false))) {
                     return Unit.INSTANCE;
                  }

                  var26 = (TextView)this.this$0.findViewById(R.id.bottomTitle);
                  var25 = AppManagerKt.getApplication();
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label141;
               }

               label104: {
                  if (var25 != null) {
                     try {
                        var27 = var25.getResources();
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label141;
                     }

                     if (var27 != null) {
                        try {
                           var28 = var27.getString(R.string.verification_fail);
                           break label104;
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label141;
                        }
                     }
                  }

                  var28 = null;
               }

               try {
                  var26.setText((CharSequence)var28);
                  ((TextView)this.this$0.findViewById(R.id.bottomTitle)).setTextColor(-65536);
                  ((WordImageView)this.this$0.findViewById(R.id.wordView)).fail();
                  var31 = this.this$0;
                  WordCaptchaDialog$checkCaptcha$1$$ExternalSyntheticLambda1 var33 = new WordCaptchaDialog$checkCaptcha$1$$ExternalSyntheticLambda1(var31);
                  var31.runUIDelayed(var33, 1500);
                  return Unit.INSTANCE;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            }

            Exception var35 = var10000;
            var35.printStackTrace();
            var26 = (TextView)this.this$0.findViewById(R.id.bottomTitle);
            var25 = AppManagerKt.getApplication();
            if (var25 == null) {
               var28 = (String)var3;
            } else {
               var27 = var25.getResources();
               if (var27 == null) {
                  var28 = (String)var3;
               } else {
                  var28 = var27.getString(R.string.verification_fail);
               }
            }

            var26.setText((CharSequence)var28);
            ((TextView)this.this$0.findViewById(R.id.bottomTitle)).setTextColor(-65536);
            ((WordImageView)this.this$0.findViewById(R.id.wordView)).fail();
            var31 = this.this$0;
            var31.runUIDelayed(new WordCaptchaDialog$checkCaptcha$1$$ExternalSyntheticLambda0(var31), 1500);
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private final void loadCaptcha() {
      Configuration.INSTANCE.setToken("");
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final WordCaptchaDialog this$0;

         // $FF: synthetic method
         public static void $r8$lambda$YzG7Bay1Bv8IHmrJrb9f2Ttim7s(WordCaptchaDialog var0) {
            invokeSuspend$lambda-1(var0);
         }

         {
            this.this$0 = var1;
         }

         private static final void invokeSuspend$lambda_1/* $FF was: invokeSuspend$lambda-1*/(WordCaptchaDialog var0) {
            TextView var2 = (TextView)var0.findViewById(R.id.bottomTitle);
            Application var3 = AppManagerKt.getApplication();
            String var1 = null;
            if (var3 != null) {
               Resources var4 = var3.getResources();
               if (var4 != null) {
                  var1 = var4.getString(R.string.loading_fail_refresh);
               }
            }

            var2.setText((CharSequence)var1);
            ((TextView)var0.findViewById(R.id.bottomTitle)).setTextColor(-65536);
            ((WordImageView)var0.findViewById(R.id.wordView)).setSize(-1);
            ((WordImageView)var0.findViewById(R.id.wordView)).setVisibility(0);
            ((ProgressBar)var0.findViewById(R.id.rl_pb_word)).setVisibility(8);
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label197: {
               Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               WordCaptchaDialog var5 = null;
               String var4 = null;
               boolean var10001;
               Application var30;
               Resources var31;
               String var32;
               Object var39;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     ResultKt.throwOnFailure(var1);
                  } catch (Exception var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label197;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);

                  TextView var6;
                  try {
                     var6 = (TextView)this.this$0.findViewById(R.id.bottomTitle);
                     var30 = AppManagerKt.getApplication();
                  } catch (Exception var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label197;
                  }

                  label181: {
                     if (var30 != null) {
                        try {
                           var31 = var30.getResources();
                        } catch (Exception var27) {
                           var10000 = var27;
                           var10001 = false;
                           break label197;
                        }

                        if (var31 != null) {
                           try {
                              var32 = var31.getString(R.string.data_loading);
                              break label181;
                           } catch (Exception var26) {
                              var10000 = var26;
                              var10001 = false;
                              break label197;
                           }
                        }
                     }

                     var32 = null;
                  }

                  try {
                     var6.setText((CharSequence)var32);
                     ((TextView)this.this$0.findViewById(R.id.bottomTitle)).setTextColor(-16777216);
                     ((WordImageView)this.this$0.findViewById(R.id.wordView)).setVisibility(4);
                     ((ProgressBar)this.this$0.findViewById(R.id.rl_pb_word)).setVisibility(0);
                     CaptchaGetOt var33 = new CaptchaGetOt("clickWord");
                     Deferred var38 = Configuration.INSTANCE.getServer().getWordCaptchaAsync(var33);
                     Continuation var34 = (Continuation)this;
                     this.label = 1;
                     var39 = var38.await(var34);
                  } catch (Exception var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label197;
                  }

                  var1 = var39;
                  if (var39 == var7) {
                     return var7;
                  }
               }

               Input var41;
               try {
                  var41 = (Input)((Response)var1).body();
               } catch (Exception var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label197;
               }

               if (var41 == null) {
                  var32 = null;
               } else {
                  try {
                     var32 = var41.getCode();
                  } catch (Exception var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label197;
                  }
               }

               label193: {
                  Object var37;
                  label194: {
                     try {
                        if (Intrinsics.areEqual(var32, "0")) {
                           var5 = this.this$0;
                           var1 = var41.getData();
                           Intrinsics.checkNotNull(var1);
                           var5.baseImageBase64 = ((WordCaptchaGetIt)var1).getOriginalImageBase64();
                           Configuration var44 = Configuration.INSTANCE;
                           var37 = var41.getData();
                           Intrinsics.checkNotNull(var37);
                           var44.setToken(((WordCaptchaGetIt)var37).getToken());
                           var5 = this.this$0;
                           var1 = var41.getData();
                           Intrinsics.checkNotNull(var1);
                           var5.key = ((WordCaptchaGetIt)var1).getSecretKey();
                           break label194;
                        }
                     } catch (Exception var22) {
                        var10000 = var22;
                        var10001 = false;
                        break label197;
                     }

                     TextView var35;
                     try {
                        var35 = (TextView)this.this$0.findViewById(R.id.bottomTitle);
                        var30 = AppManagerKt.getApplication();
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label197;
                     }

                     if (var30 == null) {
                        var32 = var5;
                     } else {
                        try {
                           var31 = var30.getResources();
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label197;
                        }

                        if (var31 == null) {
                           var32 = var5;
                        } else {
                           try {
                              var32 = var31.getString(R.string.loading_fail_refresh);
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label197;
                           }
                        }
                     }

                     try {
                        var35.setText((CharSequence)var32);
                        ((TextView)this.this$0.findViewById(R.id.bottomTitle)).setTextColor(-65536);
                        ((WordImageView)this.this$0.findViewById(R.id.wordView)).setSize(-1);
                        break label193;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label197;
                     }
                  }

                  var32 = "";

                  Iterator var43;
                  try {
                     var37 = var41.getData();
                     Intrinsics.checkNotNull(var37);
                     List var40 = ((WordCaptchaGetIt)var37).getWordList();
                     Intrinsics.checkNotNull(var40);
                     var43 = ((Iterable)var40).iterator();
                  } catch (Exception var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label197;
                  }

                  var2 = 0;

                  label146:
                  while(true) {
                     int var3;
                     while(true) {
                        String var42;
                        try {
                           if (!var43.hasNext()) {
                              break label146;
                           }

                           var42 = (String)var43.next();
                        } catch (Exception var20) {
                           var10000 = var20;
                           var10001 = false;
                           break label197;
                        }

                        var3 = var2 + 1;

                        List var8;
                        try {
                           var42 = Intrinsics.stringPlus(var32, var42);
                           var1 = var41.getData();
                           Intrinsics.checkNotNull(var1);
                           var8 = ((WordCaptchaGetIt)var1).getWordList();
                           Intrinsics.checkNotNull(var8);
                        } catch (Exception var18) {
                           var10000 = var18;
                           var10001 = false;
                           break label197;
                        }

                        var32 = var42;
                        var2 = var3;

                        try {
                           if (var3 < var8.size()) {
                              var32 = Intrinsics.stringPlus(var42, ",");
                              break;
                           }
                        } catch (Exception var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label197;
                        }
                     }

                     var2 = var3;
                  }

                  Application var47;
                  TextView var48;
                  StringBuilder var49;
                  try {
                     WordImageView var45 = (WordImageView)this.this$0.findViewById(R.id.wordView);
                     var39 = var41.getData();
                     Intrinsics.checkNotNull(var39);
                     List var46 = ((WordCaptchaGetIt)var39).getWordList();
                     Intrinsics.checkNotNull(var46);
                     var45.setSize(var46.size());
                     var48 = (TextView)this.this$0.findViewById(R.id.bottomTitle);
                     var49 = new StringBuilder();
                     var47 = AppManagerKt.getApplication();
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label197;
                  }

                  if (var47 != null) {
                     Resources var50;
                     try {
                        var50 = var47.getResources();
                     } catch (Exception var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label197;
                     }

                     if (var50 != null) {
                        try {
                           var4 = var50.getString(R.string.word_click);
                        } catch (Exception var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label197;
                        }
                     }
                  }

                  try {
                     var49.append(var4);
                     var49.append('【');
                     var49.append(var32);
                     var49.append('】');
                     var48.setText((CharSequence)var49.toString());
                     ((TextView)this.this$0.findViewById(R.id.bottomTitle)).setTextColor(-16777216);
                     WordImageView var36 = (WordImageView)this.this$0.findViewById(R.id.wordView);
                     Bitmap var51 = ImageUtil.INSTANCE.base64ToBitmap(this.this$0.baseImageBase64);
                     Intrinsics.checkNotNull(var51);
                     var36.setUp(var51);
                     this.this$0.initEvent();
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label197;
                  }
               }

               try {
                  ((WordImageView)this.this$0.findViewById(R.id.wordView)).setVisibility(0);
                  ((ProgressBar)this.this$0.findViewById(R.id.rl_pb_word)).setVisibility(8);
                  return Unit.INSTANCE;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            }

            Exception var52 = var10000;
            var52.printStackTrace();
            L.e(var52.toString());
            WordCaptchaDialog var53 = this.this$0;
            var53.runUIDelayed(new WordCaptchaDialog$loadCaptcha$1$$ExternalSyntheticLambda0(var53), 1000);
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private static final void onCreate$lambda_1/* $FF was: onCreate$lambda-1*/(WordCaptchaDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void onCreate$lambda_2/* $FF was: onCreate$lambda-2*/(WordCaptchaDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ((WordImageView)var0.findViewById(R.id.wordView)).reset();
      var0.loadCaptcha();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final OnResultsListener getMOnResultsListener() {
      return this.mOnResultsListener;
   }

   public final void initEvent() {
      ((WordImageView)this.findViewById(R.id.wordView)).setWordListenner((WordImageView.WordListenner)(new WordImageView.WordListenner(this) {
         final WordCaptchaDialog this$0;

         {
            this.this$0 = var1;
         }

         public void onWordClick(String var1) {
            Intrinsics.checkNotNullParameter(var1, "cryptedStr");
            this.this$0.checkCaptcha(var1);
         }
      }));
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setContentView(R.layout.dialog_word_captcha);
      String var3 = this.mTitle;
      if (var3 != null) {
         ((TextView)this.findViewById(R.id.tv_title)).setText((CharSequence)var3);
      }

      ((TextView)this.findViewById(R.id.tv_delete)).setOnClickListener(new WordCaptchaDialog$$ExternalSyntheticLambda0(this));
      ((ImageView)this.findViewById(R.id.tv_refresh)).setOnClickListener(new WordCaptchaDialog$$ExternalSyntheticLambda1(this));
      ImageUtil var4 = ImageUtil.INSTANCE;
      Context var2 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var2, "context");
      Bitmap var6 = var4.getBitmap(var2, R.drawable.bg_default);
      WordImageView var5 = (WordImageView)this.findViewById(R.id.wordView);
      var6 = ImageUtil.INSTANCE.base64ToBitmap(ImageUtil.INSTANCE.bitmapToBase64(var6));
      Intrinsics.checkNotNull(var6);
      var5.setUp(var6);
      this.loadCaptcha();
   }

   public final void refresh() {
      ((WordImageView)this.findViewById(R.id.wordView)).reset();
      this.loadCaptcha();
   }

   public final void runUIDelayed(Runnable var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "run");
      if (this.handler == null) {
         this.handler = new Handler(Looper.getMainLooper());
      }

      Handler var3 = this.handler;
      Intrinsics.checkNotNull(var3);
      var3.postDelayed(var1, (long)var2);
   }

   public final void setMOnResultsListener(OnResultsListener var1) {
      this.mOnResultsListener = var1;
   }

   public final void setOnResultsListener(OnResultsListener var1) {
      Intrinsics.checkNotNullParameter(var1, "mOnResultsListener");
      this.mOnResultsListener = var1;
   }

   public final void setTitle(String var1) {
      Intrinsics.checkNotNullParameter(var1, "title");
      this.mTitle = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"},
      d2 = {"Lcom/tpln/verification/widget/WordCaptchaDialog$OnResultsListener;", "", "onResultsClick", "", "result", "", "verification_release"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   public interface OnResultsListener {
      void onResultsClick(String var1);
   }
}
