package com.tpln.core.router.provider;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"},
   d2 = {"Lcom/tpln/core/router/provider/ISpeechProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "cancelAudioRecognize", "", "disableRepeatStart", "initEngine", "speechEngineCallback", "Lcom/tpln/core/router/provider/SpeechEngineCallback;", "isRecording", "", "releaseResource", "startAudioRecognize", "stopAudioRecognize", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface ISpeechProvider extends IProvider {
   void cancelAudioRecognize();

   void disableRepeatStart();

   void initEngine(SpeechEngineCallback var1);

   boolean isRecording();

   void releaseResource();

   void startAudioRecognize();

   void stopAudioRecognize();
}
