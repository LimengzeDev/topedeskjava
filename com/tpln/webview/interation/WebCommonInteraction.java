package com.tpln.webview.interation;

import android.content.Context;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0007J\"\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0007J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0007J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010\u001d\u001a\u00020\u0014H\u0007J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0007J\b\u0010!\u001a\u00020\u0014H\u0007J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0007H\u0007J\u001a\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010%\u001a\u00020\u0007H\u0007J\b\u0010&\u001a\u00020\u0014H\u0016J\u0006\u0010'\u001a\u00020\u0014J\u0012\u0010(\u001a\u00020\u00142\b\u0010)\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010*\u001a\u00020\u0014H\u0007J\b\u0010+\u001a\u00020\u0014H\u0007J\b\u0010,\u001a\u00020\u0014H\u0007R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006-"},
   d2 = {"Lcom/tpln/webview/interation/WebCommonInteraction;", "Lcom/tpln/webview/interation/CommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "lastId", "lastName", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "getMediaPlayerUtil", "()Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "setMediaPlayerUtil", "(Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;)V", "back", "", "decryptToZip", "zipPath", "password", "unDecryptFilePath", "decryptZipStream", "inputByteArrayBase64", "getLocalFileJson", "path", "inback", "initMediaPlayer", "isCanClose", "", "logout", "playOrgAudio", "id", "playRecordAudio", "fileName", "release", "resetMedia", "startweb", "url", "toDubbingBook", "toDubbingRead", "toDubbingVideo", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class WebCommonInteraction extends CommonInteraction {
   private String lastId;
   private String lastName;
   private MediaPlayerUtil mediaPlayerUtil;

   public WebCommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.lastId = "";
      this.lastName = "";
   }

   // $FF: synthetic method
   public WebCommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private final void initMediaPlayer() {
      this.mediaPlayerUtil = new MediaPlayerUtil(true, (Function0)null.INSTANCE, (Function2)null, (Function2)null, (Function0)(new Function0<Unit>(this) {
         final WebCommonInteraction this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            this.this$0.resetMedia();
         }
      }), (Function3)(new Function3<MediaPlayer, Integer, Integer, Unit>(this) {
         final WebCommonInteraction this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(MediaPlayer var1, int var2, int var3) {
            this.this$0.resetMedia();
         }
      }), 12, (DefaultConstructorMarker)null);
   }

   @JavascriptInterface
   public final void back() {
      this.toClose();
   }

   @JavascriptInterface
   public final String decryptToZip(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "zipPath");
      Intrinsics.checkNotNullParameter(var2, "password");
      Intrinsics.checkNotNullParameter(var3, "unDecryptFilePath");
      return FileUtilKt.decryptZip(var1, var2, var3);
   }

   @JavascriptInterface
   public final void decryptZipStream(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "inputByteArrayBase64");
      Intrinsics.checkNotNullParameter(var2, "password");
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, var2, (Continuation)null) {
         final String $inputByteArrayBase64;
         final String $password;
         int label;
         final WebCommonInteraction this$0;

         {
            this.this$0 = var1;
            this.$inputByteArrayBase64 = var2;
            this.$password = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$inputByteArrayBase64, this.$password, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               Deferred var5 = BuildersKt.async$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super String>, Object>(this.$inputByteArrayBase64, this.$password, (Continuation)null) {
                  final String $inputByteArrayBase64;
                  final String $password;
                  int label;

                  {
                     this.$inputByteArrayBase64 = var1;
                     this.$password = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$inputByteArrayBase64, this.$password, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super String> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        byte[] var2 = Base64.decode(this.$inputByteArrayBase64, 2);
                        Intrinsics.checkNotNullExpressionValue(var2, "inputByteArray");
                        return Base64.encodeToString(FileUtilKt.decryptZipStream(var2, this.$password), 2);
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               }), 3, (Object)null);
               Continuation var3 = (Continuation)this;
               this.label = 1;
               Object var7 = var5.await(var3);
               var1 = var7;
               if (var7 == var4) {
                  return var4;
               }
            }

            String var8 = (String)var1;
            WebViewListener var6 = this.this$0.getMWebViewListener();
            if (var6 != null) {
               StringBuilder var9 = new StringBuilder();
               var9.append('"');
               var9.append(var8);
               var9.append('"');
               var6.callJSMethod("decryptResult", var9.toString());
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   @JavascriptInterface
   public final String getLocalFileJson(String var1) {
      if (var1 != null) {
         var1 = FileUtilKt.getFilePathToJson(var1);
      } else {
         var1 = null;
      }

      return var1;
   }

   public final MediaPlayerUtil getMediaPlayerUtil() {
      return this.mediaPlayerUtil;
   }

   @JavascriptInterface
   public final void inback() {
      this.toClose();
   }

   @JavascriptInterface
   public final void isCanClose(boolean var1) {
      WebViewListener var2 = this.getMWebViewListener();
      if (var2 != null) {
         var2.isCanClose(var1);
      }

   }

   @JavascriptInterface
   public final void logout() {
      MyUtilsKt.clearToLogin((Long)null, (String)null);
   }

   @JavascriptInterface
   public final void playOrgAudio(String var1) {
      Intrinsics.checkNotNullParameter(var1, "id");

      Exception var10000;
      label98: {
         boolean var3;
         boolean var10001;
         try {
            var3 = TextUtils.isEmpty((CharSequence)var1);
         } catch (Exception var17) {
            var10000 = var17;
            var10001 = false;
            break label98;
         }

         if (var3) {
            try {
               LDBus.INSTANCE.sendSpecial("SYN_ACTION_MP3_PLAY_END_4111", "");
               return;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         } else {
            label103: {
               try {
                  this.lastName = "";
                  if (this.mediaPlayerUtil == null) {
                     this.initMediaPlayer();
                  }
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label103;
               }

               try {
                  var3 = Intrinsics.areEqual((Object)this.lastId, (Object)var1);
               } catch (Exception var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label103;
               }

               if (!var3) {
                  MediaPlayerUtil var5;
                  try {
                     var5 = this.mediaPlayerUtil;
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label103;
                  }

                  if (var5 != null) {
                     try {
                        StringBuilder var4 = new StringBuilder();
                        var4.append(CommonInteraction.getDataFromGson$default((CommonInteraction)this, "rootPath", (String)null, 2, (Object)null));
                        var4.append("/material/");
                        var4.append(var1);
                        var5.playUrl(var4.toString());
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label103;
                     }
                  }
               } else {
                  MediaPlayerUtil var19;
                  try {
                     var19 = this.mediaPlayerUtil;
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label103;
                  }

                  boolean var2;
                  label84: {
                     var2 = true;
                     if (var19 != null) {
                        try {
                           if (var19.isPlaying()) {
                              break label84;
                           }
                        } catch (Exception var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label103;
                        }
                     }

                     var2 = false;
                  }

                  if (var2) {
                     try {
                        this.resetMedia();
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label103;
                     }
                  } else {
                     try {
                        var19 = this.mediaPlayerUtil;
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label103;
                     }

                     if (var19 != null) {
                        try {
                           StringBuilder var20 = new StringBuilder();
                           var20.append(CommonInteraction.getDataFromGson$default((CommonInteraction)this, "rootPath", (String)null, 2, (Object)null));
                           var20.append("/material/");
                           var20.append(var1);
                           var19.playUrl(var20.toString());
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label103;
                        }
                     }
                  }
               }

               try {
                  this.lastId = var1;
                  return;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }
         }
      }

      Exception var18 = var10000;
      var18.printStackTrace();
   }

   @JavascriptInterface
   public final void playRecordAudio(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "fileName");

      Exception var10000;
      label114: {
         boolean var4;
         boolean var10001;
         try {
            var4 = TextUtils.isEmpty((CharSequence)var2);
         } catch (Exception var18) {
            var10000 = var18;
            var10001 = false;
            break label114;
         }

         label105: {
            if (!var4) {
               try {
                  if (!Intrinsics.areEqual((Object)"undefined", (Object)var2)) {
                     break label105;
                  }
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label114;
               }
            }

            try {
               L.e("Error:html名称是空的");
               LDBus.INSTANCE.sendSpecial("SYN_ACTION_MP3_PLAY_END_4111", "");
               return;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label114;
            }
         }

         try {
            this.lastId = "";
            if (this.mediaPlayerUtil == null) {
               this.initMediaPlayer();
            }
         } catch (Exception var16) {
            var10000 = var16;
            var10001 = false;
            break label114;
         }

         try {
            var4 = Intrinsics.areEqual((Object)this.lastName, (Object)var2);
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label114;
         }

         MediaPlayerUtil var5;
         StringBuilder var19;
         if (!var4) {
            try {
               var5 = this.mediaPlayerUtil;
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label114;
            }

            if (var5 != null) {
               try {
                  var19 = new StringBuilder();
                  var19.append(ConstantsKt.getPATH_ITS_MP3());
                  var19.append(var2);
                  var19.append(".mp3");
                  var5.playUrl(var19.toString());
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label114;
               }
            }
         } else {
            MediaPlayerUtil var20;
            try {
               var20 = this.mediaPlayerUtil;
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label114;
            }

            boolean var3;
            label88: {
               var3 = true;
               if (var20 != null) {
                  try {
                     if (var20.isPlaying()) {
                        break label88;
                     }
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label114;
                  }
               }

               var3 = false;
            }

            if (var3) {
               try {
                  this.resetMedia();
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label114;
               }
            } else {
               try {
                  var5 = this.mediaPlayerUtil;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label114;
               }

               if (var5 != null) {
                  try {
                     var19 = new StringBuilder();
                     var19.append(ConstantsKt.getPATH_ITS_MP3());
                     var19.append(var2);
                     var19.append(".mp3");
                     var5.playUrl(var19.toString());
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label114;
                  }
               }
            }
         }

         try {
            this.lastName = var2;
            return;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      Exception var21 = var10000;
      var21.printStackTrace();
   }

   public void release() {
      this.lastId = "";
      this.lastName = "";
      this.resetMedia();
      MediaPlayerUtil var1 = this.mediaPlayerUtil;
      if (var1 != null) {
         var1.destroy();
      }

      this.mediaPlayerUtil = null;
   }

   public final void resetMedia() {
      // $FF: Couldn't be decompiled
   }

   public final void setMediaPlayerUtil(MediaPlayerUtil var1) {
      this.mediaPlayerUtil = var1;
   }

   @JavascriptInterface
   public final void startweb(String var1) {
      this.reload();
   }

   @JavascriptInterface
   public final void toDubbingBook() {
   }

   @JavascriptInterface
   public final void toDubbingRead() {
   }

   @JavascriptInterface
   public final void toDubbingVideo() {
   }
}
