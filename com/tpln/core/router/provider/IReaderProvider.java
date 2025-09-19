package com.tpln.core.router.provider;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0006H&¨\u0006\u000e"},
   d2 = {"Lcom/tpln/core/router/provider/IReaderProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "exitIReader", "", "jumpToReadBook", "bookId", "", "ebookSource", "", "saveReaderSdkDataToFile", "", "dir", "setCurrentUid", "uid", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface IReaderProvider extends IProvider {
   void exitIReader();

   void jumpToReadBook(String var1, int var2);

   boolean saveReaderSdkDataToFile(String var1);

   void setCurrentUid(String var1);
}
