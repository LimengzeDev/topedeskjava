package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;

public interface TransitionFactory<R> {
   Transition<R> build(DataSource var1, boolean var2);
}
