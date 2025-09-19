package com.github.gzuliyujiang.wheelpicker.contract;

import com.github.gzuliyujiang.wheelpicker.entity.ProvinceEntity;
import java.util.List;

public interface AddressReceiver {
   void onAddressReceived(List<ProvinceEntity> var1);
}
