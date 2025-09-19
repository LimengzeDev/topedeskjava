package com.airbnb.lottie.model;

import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public interface KeyPathElement {
   <T> void addValueCallback(T var1, LottieValueCallback<T> var2);

   void resolveKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4);
}
