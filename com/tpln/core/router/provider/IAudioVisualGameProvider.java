package com.tpln.core.router.provider;

import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.template.IProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H&JA\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00070\rH&JA\u0010\u0012\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00070\rH&JA\u0010\u0013\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00070\rH&JA\u0010\u0014\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00070\rH&J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H&J,\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH&¨\u0006\u001d"},
   d2 = {"Lcom/tpln/core/router/provider/IAudioVisualGameProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "getChildEntranceClass", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "getEntranceClass", "getNextEpisodeCallBackForJS", "", "map", "", "", "", "dataProcessingSucceeded", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "paramSuccess", "getNextProcessCallBackForJS", "reStartCurrentGameCallBackForJS", "reStartEpisodeGameCallBackForJS", "setNextHighlightEpisode", "currEpisode", "", "updateGuideResource", "zipUrl", "success", "Lkotlin/Function0;", "error", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface IAudioVisualGameProvider extends IProvider {
   Class<? extends Fragment> getChildEntranceClass();

   Class<? extends Fragment> getEntranceClass();

   void getNextEpisodeCallBackForJS(Map<String, ? extends Object> var1, Function1<? super Boolean, Unit> var2);

   void getNextProcessCallBackForJS(Map<String, ? extends Object> var1, Function1<? super Boolean, Unit> var2);

   void reStartCurrentGameCallBackForJS(Map<String, ? extends Object> var1, Function1<? super Boolean, Unit> var2);

   void reStartEpisodeGameCallBackForJS(Map<String, ? extends Object> var1, Function1<? super Boolean, Unit> var2);

   void setNextHighlightEpisode(int var1);

   void updateGuideResource(String var1, Function0<Unit> var2, Function0<Unit> var3);
}
