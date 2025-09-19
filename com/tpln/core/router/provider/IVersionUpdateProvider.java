package com.tpln.core.router.provider;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"},
   d2 = {"Lcom/tpln/core/router/provider/IVersionUpdateProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "versionUpdate", "", "context", "Landroid/content/Context;", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface IVersionUpdateProvider extends IProvider {
   void versionUpdate(Context var1);
}
