package com.tpln.core.router.provider;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H&J\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012"},
   d2 = {"Lcom/tpln/core/router/provider/IAVNodeDownloadProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "downloadResAndCallback", "", "audioVisualEpisodeId", "", "jsonArrayStr", "", "getDownloadResourceList", "getJsonArrayByNodeNames", "nodeNameJsonStr", "getResExistsByAbsPath", "", "fileAbsPath", "getResPathByName", "jsonStr", "preloadResInvalid", "stopAvPartDownloadService", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface IAVNodeDownloadProvider extends IProvider {
   void downloadResAndCallback(long var1, String var3);

   String getDownloadResourceList(long var1, String var3);

   String getJsonArrayByNodeNames(String var1);

   boolean getResExistsByAbsPath(String var1);

   String getResPathByName(long var1, String var3);

   void preloadResInvalid(long var1, String var3);

   void stopAvPartDownloadService();
}
