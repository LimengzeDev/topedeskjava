package com.github.gzuliyujiang.wheelpicker.contract;

import java.util.List;

public interface LinkageProvider {
   int INDEX_NO_FOUND = -1;

   int findFirstIndex(Object var1);

   int findSecondIndex(int var1, Object var2);

   int findThirdIndex(int var1, int var2, Object var3);

   boolean firstLevelVisible();

   List<?> linkageSecondData(int var1);

   List<?> linkageThirdData(int var1, int var2);

   List<?> provideFirstData();

   boolean thirdLevelVisible();
}
