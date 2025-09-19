package com.alibaba.android.arouter.facade.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.template.IProvider;

public interface PretreatmentService extends IProvider {
   boolean onPretreatment(Context var1, Postcard var2);
}
