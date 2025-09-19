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
import com.google.gson.Gson;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.verification.R;
import com.tpln.verification.model.CaptchaCheckIt;
import com.tpln.verification.model.CaptchaCheckOt;
import com.tpln.verification.model.CaptchaGetIt;
import com.tpln.verification.model.CaptchaGetOt;
import com.tpln.verification.model.Input;
import com.tpln.verification.model.Point;
import com.tpln.verification.network.Configuration;
import com.tpln.verification.network.ConstantsKt;
import com.tpln.verification.utils.AESUtil;
import com.tpln.verification.utils.ImageUtil;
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
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001&B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\u0012\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0006\u0010\u001e\u001a\u00020\u0016J\u0016\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006J\u000e\u0010#\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\tR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"},
   d2 = {"Lcom/tpln/verification/widget/BlockPuzzleDialog;", "Landroid/app/Dialog;", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "themeResId", "", "(Landroid/content/Context;I)V", "baseImageBase64", "", "handler", "Landroid/os/Handler;", "key", "mOnResultsListener", "Lcom/tpln/verification/widget/BlockPuzzleDialog$OnResultsListener;", "getMOnResultsListener", "()Lcom/tpln/verification/widget/BlockPuzzleDialog$OnResultsListener;", "setMOnResultsListener", "(Lcom/tpln/verification/widget/BlockPuzzleDialog$OnResultsListener;)V", "mTitle", "slideImageBase64", "checkCaptcha", "", "sliderXMoved", "", "initEvent", "loadCaptcha", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "refresh", "runUIDelayed", "run", "Ljava/lang/Runnable;", "de", "setOnResultsListener", "setTitle", "title", "OnResultsListener", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class BlockPuzzleDialog extends Dialog {
   private String baseImageBase64;
   private Handler handler;
   private String key;
   private OnResultsListener mOnResultsListener;
   private String mTitle;
   private String slideImageBase64;

   // $FF: synthetic method
   public static void $r8$lambda$LCmLSIo8ab9SQDKRWgGMDJTkOxA(BlockPuzzleDialog var0, View var1) {
      onCreate$lambda-2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$diXuNjJ9U72KdOwuQod7B4rKOb0(BlockPuzzleDialog var0, View var1) {
      onCreate$lambda-1(var0, var1);
   }

   public BlockPuzzleDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      this(var1, 0);
   }

   public BlockPuzzleDialog(Context var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      super(var1, R.style.dialog);
      this.baseImageBase64 = "";
      this.slideImageBase64 = "";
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

   private final void checkCaptcha(double var1) {
      Point var3 = new Point(var1, 5.0);
      String var4 = (new Gson()).toJson(var3).toString();
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, this, (Continuation)null) {
         final String $pointStr;
         int label;
         final BlockPuzzleDialog this$0;

         // $FF: synthetic method
         public static void $r8$lambda$dHn3iLxB8R7qFesl5xCkedUykeU(BlockPuzzleDialog var0) {
            invokeSuspend$lambda-0(var0);
         }

         {
            this.$pointStr = var1;
            this.this$0 = var2;
         }

         private static final void invokeSuspend$lambda_0/* $FF was: invokeSuspend$lambda-0*/(BlockPuzzleDialog var0) {
            ((DragImageView)var0.findViewById(R.id.dragView)).reset();
            var0.dismiss();
            var0.loadCaptcha();
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$pointStr, this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            DragImageView var19;
            label99: {
               Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               boolean var10001;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     ResultKt.throwOnFailure(var1);
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label99;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);

                  Object var17;
                  try {
                     CaptchaCheckOt var14 = new CaptchaCheckOt("blockPuzzle", AESUtil.INSTANCE.encode(this.$pointStr, this.this$0.key), Configuration.INSTANCE.getToken());
                     Deferred var15 = Configuration.INSTANCE.getServer().checkAsync(var14);
                     Continuation var3 = (Continuation)this;
                     this.label = 1;
                     var17 = var15.await(var3);
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label99;
                  }

                  var1 = var17;
                  if (var17 == var4) {
                     return var4;
                  }
               }

               Input var18;
               try {
                  var18 = (Input)((Response)var1).body();
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label99;
               }

               Boolean var16 = null;
               if (var18 != null) {
                  CaptchaCheckIt var21;
                  try {
                     var21 = (CaptchaCheckIt)var18.getData();
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label99;
                  }

                  if (var21 != null) {
                     try {
                        var16 = Boxing.boxBoolean(var21.getResult());
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label99;
                     }
                  }
               }

               try {
                  if (Intrinsics.areEqual(var16, Boxing.boxBoolean(true))) {
                     ((DragImageView)this.this$0.findViewById(R.id.dragView)).ok();
                     BlockPuzzleDialog var23 = this.this$0;
                     BlockPuzzleDialog$checkCaptcha$1$$ExternalSyntheticLambda0 var22 = new BlockPuzzleDialog$checkCaptcha$1$$ExternalSyntheticLambda0(var23);
                     var23.runUIDelayed(var22, 1000);
                     StringBuilder var25 = new StringBuilder();
                     var25.append(Configuration.INSTANCE.getToken());
                     var25.append("---");
                     var25.append(this.$pointStr);
                     String var26 = var25.toString();
                     OnResultsListener var24 = this.this$0.getMOnResultsListener();
                     Intrinsics.checkNotNull(var24);
                     var24.onResultsClick(AESUtil.INSTANCE.encode(var26, this.this$0.key));
                     return Unit.INSTANCE;
                  }
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label99;
               }

               try {
                  if (!Intrinsics.areEqual(var16, Boxing.boxBoolean(false))) {
                     return Unit.INSTANCE;
                  }

                  var19 = (DragImageView)this.this$0.findViewById(R.id.dragView);
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label99;
               }

               if (var19 != null) {
                  try {
                     var19.fail();
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label99;
                  }
               }

               try {
                  this.this$0.loadCaptcha();
                  return Unit.INSTANCE;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }

            Exception var20 = var10000;
            var20.printStackTrace();
            var19 = (DragImageView)this.this$0.findViewById(R.id.dragView);
            if (var19 != null) {
               var19.fail();
            }

            this.this$0.loadCaptcha();
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private final void loadCaptcha() {
      Configuration.INSTANCE.setToken("");
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final BlockPuzzleDialog this$0;

         // $FF: synthetic method
         public static void $r8$lambda$uF693gWzxuG2eVgbnA9TxldfutY(BlockPuzzleDialog var0) {
            invokeSuspend$lambda-3(var0);
         }

         {
            this.this$0 = var1;
         }

         private static final void invokeSuspend$lambda_3/* $FF was: invokeSuspend$lambda-3*/(BlockPuzzleDialog var0) {
            ((DragImageView)var0.findViewById(R.id.dragView)).setSBUnMove(false);
            ((DragImageView)var0.findViewById(R.id.dragView)).setVisibility(0);
            ((ProgressBar)var0.findViewById(R.id.rl_pb)).setVisibility(8);
            Application var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               Resources var2 = var1.getResources();
               if (var2 != null) {
                  String var3 = var2.getString(R.string.loading_fail_refresh);
                  if (var3 != null) {
                     ((DragImageView)var0.findViewById(R.id.dragView)).setTips(var3);
                  }
               }
            }

         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            BlockPuzzleDialog var28;
            label135: {
               Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               boolean var10001;
               Object var23;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     ResultKt.throwOnFailure(var1);
                  } catch (Exception var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label135;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);

                  try {
                     ((DragImageView)this.this$0.findViewById(R.id.dragView)).setVisibility(4);
                     ((ProgressBar)this.this$0.findViewById(R.id.rl_pb)).setVisibility(0);
                     CaptchaGetOt var20 = new CaptchaGetOt("blockPuzzle");
                     Deferred var21 = Configuration.INSTANCE.getServer().getAsync(var20);
                     Continuation var3 = (Continuation)this;
                     this.label = 1;
                     var23 = var21.await(var3);
                  } catch (Exception var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label135;
                  }

                  var1 = var23;
                  if (var23 == var4) {
                     return var4;
                  }
               }

               Input var24;
               try {
                  var24 = (Input)((Response)var1).body();
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label135;
               }

               String var22;
               if (var24 == null) {
                  var22 = null;
               } else {
                  try {
                     var22 = var24.getCode();
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label135;
                  }
               }

               label138: {
                  Application var25;
                  Resources var26;
                  label139: {
                     try {
                        if (Intrinsics.areEqual(var22, "0")) {
                           var28 = this.this$0;
                           var4 = var24.getData();
                           Intrinsics.checkNotNull(var4);
                           var28.baseImageBase64 = ((CaptchaGetIt)var4).getOriginalImageBase64();
                           var28 = this.this$0;
                           var4 = var24.getData();
                           Intrinsics.checkNotNull(var4);
                           var28.slideImageBase64 = ((CaptchaGetIt)var4).getJigsawImageBase64();
                           Configuration var29 = Configuration.INSTANCE;
                           var4 = var24.getData();
                           Intrinsics.checkNotNull(var4);
                           var29.setToken(((CaptchaGetIt)var4).getToken());
                           var28 = this.this$0;
                           var23 = var24.getData();
                           Intrinsics.checkNotNull(var23);
                           var28.key = ((CaptchaGetIt)var23).getSecretKey();
                           DragImageView var31 = (DragImageView)this.this$0.findViewById(R.id.dragView);
                           Bitmap var27 = ImageUtil.INSTANCE.base64ToBitmap(this.this$0.baseImageBase64);
                           Intrinsics.checkNotNull(var27);
                           Bitmap var30 = ImageUtil.INSTANCE.base64ToBitmap(this.this$0.slideImageBase64);
                           Intrinsics.checkNotNull(var30);
                           var31.setUp(var27, var30);
                           var25 = AppManagerKt.getApplication();
                           break label139;
                        }
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label135;
                     }

                     try {
                        var25 = AppManagerKt.getApplication();
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label135;
                     }

                     if (var25 != null) {
                        try {
                           var26 = var25.getResources();
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label135;
                        }

                        if (var26 != null) {
                           try {
                              var22 = var26.getString(R.string.loading_fail_refresh);
                           } catch (Exception var8) {
                              var10000 = var8;
                              var10001 = false;
                              break label135;
                           }

                           if (var22 != null) {
                              try {
                                 ((DragImageView)this.this$0.findViewById(R.id.dragView)).setTips(var22);
                              } catch (Exception var7) {
                                 var10000 = var7;
                                 var10001 = false;
                                 break label135;
                              }
                           }
                        }
                     }

                     try {
                        ((DragImageView)this.this$0.findViewById(R.id.dragView)).setSBUnMove(false);
                        break label138;
                     } catch (Exception var6) {
                        var10000 = var6;
                        var10001 = false;
                        break label135;
                     }
                  }

                  if (var25 != null) {
                     try {
                        var26 = var25.getResources();
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label135;
                     }

                     if (var26 != null) {
                        try {
                           var22 = var26.getString(R.string.image_drag_right);
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label135;
                        }

                        if (var22 != null) {
                           try {
                              ((DragImageView)this.this$0.findViewById(R.id.dragView)).setTips(var22);
                           } catch (Exception var12) {
                              var10000 = var12;
                              var10001 = false;
                              break label135;
                           }
                        }
                     }
                  }

                  try {
                     ((DragImageView)this.this$0.findViewById(R.id.dragView)).setSBUnMove(true);
                     this.this$0.initEvent();
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label135;
                  }
               }

               try {
                  ((DragImageView)this.this$0.findViewById(R.id.dragView)).setVisibility(0);
                  ((ProgressBar)this.this$0.findViewById(R.id.rl_pb)).setVisibility(8);
                  return Unit.INSTANCE;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }

            Exception var32 = var10000;
            var32.printStackTrace();
            var28 = this.this$0;
            var28.runUIDelayed(new BlockPuzzleDialog$loadCaptcha$1$$ExternalSyntheticLambda0(var28), 1000);
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private static final void onCreate$lambda_1/* $FF was: onCreate$lambda-1*/(BlockPuzzleDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void onCreate$lambda_2/* $FF was: onCreate$lambda-2*/(BlockPuzzleDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.loadCaptcha();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final OnResultsListener getMOnResultsListener() {
      return this.mOnResultsListener;
   }

   public final void initEvent() {
      ((DragImageView)this.findViewById(R.id.dragView)).setDragListenner((DragImageView.DragListenner)(new DragImageView.DragListenner(this) {
         final BlockPuzzleDialog this$0;

         {
            this.this$0 = var1;
         }

         public void onDrag(double var1) {
            this.this$0.checkCaptcha(var1);
         }
      }));
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setContentView(R.layout.dialog_block_puzzle);
      String var3 = this.mTitle;
      if (var3 != null) {
         ((TextView)this.findViewById(R.id.tv_title)).setText((CharSequence)var3);
      }

      ((TextView)this.findViewById(R.id.tv_delete)).setOnClickListener(new BlockPuzzleDialog$$ExternalSyntheticLambda1(this));
      ((ImageView)this.findViewById(R.id.tv_refresh)).setOnClickListener(new BlockPuzzleDialog$$ExternalSyntheticLambda0(this));
      ImageUtil var2 = ImageUtil.INSTANCE;
      Context var4 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var4, "context");
      Bitmap var5 = var2.getBitmap(var4, R.drawable.bg_default);
      ((DragImageView)this.findViewById(R.id.dragView)).setUp(var5, var5);
      ((DragImageView)this.findViewById(R.id.dragView)).setSBUnMove(false);
      this.loadCaptcha();
   }

   public final void refresh() {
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
      d2 = {"Lcom/tpln/verification/widget/BlockPuzzleDialog$OnResultsListener;", "", "onResultsClick", "", "result", "", "verification_release"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   public interface OnResultsListener {
      void onResultsClick(String var1);
   }
}
