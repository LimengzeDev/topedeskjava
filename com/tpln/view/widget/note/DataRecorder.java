package com.tpln.view.widget.note;

import android.media.AudioRecord;
import com.tpln.core.exts.UtilExtsKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010$\u001a\u00020%H\u0002J\u0006\u0010&\u001a\u00020%J\b\u0010'\u001a\u00020%H\u0016J\b\u0010(\u001a\u00020%H\u0016J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020%H\u0016J\b\u0010+\u001a\u00020%H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\u001bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006,"},
   d2 = {"Lcom/tpln/view/widget/note/DataRecorder;", "Lcom/tpln/view/widget/note/Recorder;", "Lkotlinx/coroutines/CoroutineScope;", "file", "Ljava/io/File;", "pullTransport", "Lcom/tpln/view/widget/note/PullTransport;", "(Ljava/io/File;Lcom/tpln/view/widget/note/PullTransport;)V", "audioRecord", "Landroid/media/AudioRecord;", "config", "Lcom/tpln/view/widget/note/AudioRecordConfig;", "getConfig", "()Lcom/tpln/view/widget/note/AudioRecordConfig;", "setConfig", "(Lcom/tpln/view/widget/note/AudioRecordConfig;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getFile", "()Ljava/io/File;", "setFile", "(Ljava/io/File;)V", "outputStream", "Ljava/io/OutputStream;", "pullSizeInBytes", "", "getPullSizeInBytes", "()I", "setPullSizeInBytes", "(I)V", "getPullTransport", "()Lcom/tpln/view/widget/note/PullTransport;", "setPullTransport", "(Lcom/tpln/view/widget/note/PullTransport;)V", "destroyAudioRecord", "", "onDestroy", "pauseRecording", "resumeRecording", "startRecord", "startRecording", "stopRecording", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DataRecorder implements Recorder, CoroutineScope {
   private final CoroutineScope $$delegate_0;
   private AudioRecord audioRecord;
   private AudioRecordConfig config;
   private File file;
   private OutputStream outputStream;
   private int pullSizeInBytes;
   private PullTransport pullTransport;

   public DataRecorder(File var1, PullTransport var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      super();
      this.$$delegate_0 = CoroutineScopeKt.MainScope();
      this.file = var1;
      AudioRecordConfig var3 = (AudioRecordConfig)(new AudioRecordConfig.Default());
      this.config = var3;
      this.pullTransport = var2;
      this.pullSizeInBytes = AudioRecord.getMinBufferSize(var3.frequency(), this.config.channelPositionMask(), this.config.audioEncoding());
   }

   private final void destroyAudioRecord() {
      AudioRecord var1 = this.audioRecord;
      if (var1 != null) {
         var1.stop();
         var1.release();
         this.audioRecord = null;
      }

      OutputStream var2 = this.outputStream;
      if (var2 != null) {
         var2.flush();
         var2.close();
         this.outputStream = null;
      }

   }

   private final void startRecord() {
      IOException var10000;
      label76: {
         AudioRecord var2;
         OutputStream var13;
         boolean var10001;
         try {
            var2 = this.audioRecord;
            Function0 var3 = new Function0<Unit>(this) {
               final DataRecorder this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke() {
                  this.this$0.audioRecord = new AudioRecord(this.this$0.getConfig().audioSource(), this.this$0.getConfig().frequency(), this.this$0.getConfig().channelPositionMask(), this.this$0.getConfig().audioEncoding(), this.this$0.getPullSizeInBytes());
               }
            };
            UtilExtsKt.nullTo(var2, (Function0)var3);
            var13 = this.outputStream;
            Function0 var12 = new Function0<Unit>(this) {
               final DataRecorder this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke() {
                  this.this$0.outputStream = (OutputStream)(new FileOutputStream(this.this$0.getFile()));
               }
            };
            UtilExtsKt.nullTo(var13, (Function0)var12);
            var2 = this.audioRecord;
         } catch (IOException var10) {
            var10000 = var10;
            var10001 = false;
            break label76;
         }

         if (var2 == null) {
            return;
         }

         boolean var1;
         label68: {
            label67: {
               if (var2 != null) {
                  try {
                     if (this.pullTransport != null && this.outputStream != null) {
                        break label67;
                     }
                  } catch (IOException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label76;
                  }
               }

               var1 = false;
               break label68;
            }

            var1 = true;
         }

         if (!var1) {
            var2 = null;
         }

         if (var2 == null) {
            return;
         }

         PullTransport var15;
         try {
            if (var2.getState() != 1) {
               return;
            }

            var2.startRecording();
            var15 = this.pullTransport;
         } catch (IOException var8) {
            var10000 = var8;
            var10001 = false;
            break label76;
         }

         if (var15 != null) {
            try {
               var15.isEnableToBePulled(true);
            } catch (IOException var7) {
               var10000 = var7;
               var10001 = false;
               break label76;
            }
         }

         PullTransport var4;
         try {
            var4 = this.pullTransport;
         } catch (IOException var6) {
            var10000 = var6;
            var10001 = false;
            break label76;
         }

         if (var4 == null) {
            return;
         }

         try {
            int var11 = this.pullSizeInBytes;
            var13 = this.outputStream;
            Intrinsics.checkNotNull(var13);
            var4.startPoolingAndWriting(var2, var11, var13, this.file);
            return;
         } catch (IOException var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      IOException var14 = var10000;
      var14.printStackTrace();
   }

   protected final AudioRecordConfig getConfig() {
      return this.config;
   }

   public CoroutineContext getCoroutineContext() {
      return this.$$delegate_0.getCoroutineContext();
   }

   protected final File getFile() {
      return this.file;
   }

   protected final int getPullSizeInBytes() {
      return this.pullSizeInBytes;
   }

   protected final PullTransport getPullTransport() {
      return this.pullTransport;
   }

   public final void onDestroy() {
      PullTransport var1 = this.pullTransport;
      if (var1 != null) {
         var1.isEnableToBePulled(false);
         var1.stopRecroding(this.file, false);
         this.pullTransport = null;
      }

      try {
         this.destroyAudioRecord();
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      CoroutineScopeKt.cancel$default((CoroutineScope)this, (CancellationException)null, 1, (Object)null);
   }

   public void pauseRecording() {
      PullTransport var1 = this.pullTransport;
      if (var1 != null) {
         var1.isEnableToBePulled(false);
      }

   }

   public void resumeRecording() {
      this.startRecording();
   }

   protected final void setConfig(AudioRecordConfig var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.config = var1;
   }

   protected final void setFile(File var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.file = var1;
   }

   protected final void setPullSizeInBytes(int var1) {
      this.pullSizeInBytes = var1;
   }

   protected final void setPullTransport(PullTransport var1) {
      this.pullTransport = var1;
   }

   public void startRecording() {
      BuildersKt.launch$default((CoroutineScope)this, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final DataRecorder this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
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
               CoroutineContext var6 = (CoroutineContext)Dispatchers.getIO();
               Function2 var4 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                  int label;
                  final DataRecorder this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.this$0, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        this.this$0.startRecord();
                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               Continuation var5 = (Continuation)this;
               this.label = 1;
               if (BuildersKt.withContext(var6, var4, var5) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   public void stopRecording() {
      this.pauseRecording();

      try {
         this.destroyAudioRecord();
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      PullTransport var1 = this.pullTransport;
      if (var1 != null) {
         var1.stopRecroding(this.file, true);
      }

   }
}
