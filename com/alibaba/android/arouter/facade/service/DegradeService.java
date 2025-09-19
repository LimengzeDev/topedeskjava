package com.alibaba.android.arouter.facade.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.template.IProvider;

public interface DegradeService extends IProvider {
   void onLost(Context var1, Postcard var2);
}
