package com.alibaba.android.arouter.facade.service;

import android.net.Uri;
import com.alibaba.android.arouter.facade.template.IProvider;

public interface PathReplaceService extends IProvider {
   String forString(String var1);

   Uri forUri(Uri var1);
}
