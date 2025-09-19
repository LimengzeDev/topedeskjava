package com.tpln.network.entity;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"},
   d2 = {"Lcom/tpln/network/entity/HostType;", "", "(Ljava/lang/String;I)V", "BASE", "QIM", "ETP", "IPaiBiJi", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum HostType {
   private static final HostType[] $VALUES = $values();
   BASE,
   ETP,
   IPaiBiJi,
   QIM;

   // $FF: synthetic method
   private static final HostType[] $values() {
      return new HostType[]{BASE, QIM, ETP, IPaiBiJi};
   }
}
