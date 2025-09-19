package com.google.common.hash;

import java.io.Serializable;

public interface Funnel<T> extends Serializable {
   void funnel(T var1, PrimitiveSink var2);
}
