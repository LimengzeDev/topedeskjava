package com.alibaba.android.arouter.core;

import android.content.Context;
import android.util.LruCache;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import java.util.ArrayList;
import java.util.List;

public class AutowiredServiceImpl implements AutowiredService {
   private List<String> blackList;
   private LruCache<String, ISyringe> classCache;

   public void autowire(Object var1) {
      String var4 = var1.getClass().getName();

      label36: {
         boolean var10001;
         ISyringe var3;
         try {
            if (this.blackList.contains(var4)) {
               return;
            }

            var3 = (ISyringe)this.classCache.get(var4);
         } catch (Exception var7) {
            var10001 = false;
            break label36;
         }

         ISyringe var2 = var3;
         if (var3 == null) {
            try {
               StringBuilder var8 = new StringBuilder();
               var8.append(var1.getClass().getName());
               var8.append("$$ARouter$$Autowired");
               var2 = (ISyringe)Class.forName(var8.toString()).getConstructor().newInstance();
            } catch (Exception var6) {
               var10001 = false;
               break label36;
            }
         }

         try {
            var2.inject(var1);
            this.classCache.put(var4, var2);
            return;
         } catch (Exception var5) {
            var10001 = false;
         }
      }

      this.blackList.add(var4);
   }

   public void init(Context var1) {
      this.classCache = new LruCache(66);
      this.blackList = new ArrayList();
   }
}
