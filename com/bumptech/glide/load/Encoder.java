package com.bumptech.glide.load;

import java.io.File;

public interface Encoder<T> {
   boolean encode(T var1, File var2, Options var3);
}
