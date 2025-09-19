package com.lzy.okgo.request.base;

import com.lzy.okgo.model.HttpParams;
import java.io.File;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;

public interface HasBody<R> {
   R addFileParams(String var1, List<File> var2);

   R addFileWrapperParams(String var1, List<HttpParams.FileWrapper> var2);

   R isMultipart(boolean var1);

   R isSpliceUrl(boolean var1);

   R params(String var1, File var2);

   R params(String var1, File var2, String var3);

   R params(String var1, File var2, String var3, MediaType var4);

   R upBytes(byte[] var1);

   R upBytes(byte[] var1, MediaType var2);

   R upFile(File var1);

   R upFile(File var1, MediaType var2);

   R upJson(String var1);

   R upJson(JSONArray var1);

   R upJson(JSONObject var1);

   R upRequestBody(RequestBody var1);

   R upString(String var1);

   R upString(String var1, MediaType var2);
}
