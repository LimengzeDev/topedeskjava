package com.tpln.core.router.provider;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"},
   d2 = {"Lcom/tpln/core/router/provider/LexiconProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "saveLexiconData", "", "serverName", "", "isWord", "", "content", "bookId", "sentenceIndex", "uploadLexiconData", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface LexiconProvider extends IProvider {
   void saveLexiconData(String var1, int var2, String var3, String var4, String var5);

   void uploadLexiconData();
}
