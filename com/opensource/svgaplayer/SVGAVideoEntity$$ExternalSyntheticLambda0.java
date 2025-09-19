package com.opensource.svgaplayer;

import android.media.SoundPool;
import com.opensource.svgaplayer.proto.MovieEntity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

// $FF: synthetic class
public final class SVGAVideoEntity$$ExternalSyntheticLambda0 implements SoundPool.OnLoadCompleteListener {
   public final Ref.IntRef f$0;
   public final MovieEntity f$1;
   public final Function0 f$2;

   // $FF: synthetic method
   public SVGAVideoEntity$$ExternalSyntheticLambda0(Ref.IntRef var1, MovieEntity var2, Function0 var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final void onLoadComplete(SoundPool var1, int var2, int var3) {
      SVGAVideoEntity.$r8$lambda$4E2qgg3kKM0kcnC09mrFVS8mcKI(this.f$0, this.f$1, this.f$2, var1, var2, var3);
   }
}
