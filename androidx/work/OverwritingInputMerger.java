package androidx.work;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class OverwritingInputMerger extends InputMerger {
   public Data merge(List<Data> var1) {
      Data.Builder var3 = new Data.Builder();
      HashMap var2 = new HashMap();
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         var2.putAll(((Data)var4.next()).getKeyValueMap());
      }

      var3.putAll((Map)var2);
      return var3.build();
   }
}
