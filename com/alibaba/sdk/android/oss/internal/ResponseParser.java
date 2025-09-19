package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.model.OSSResult;
import java.io.IOException;

public interface ResponseParser<T extends OSSResult> {
   T parse(ResponseMessage var1) throws IOException;
}
