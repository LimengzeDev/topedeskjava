package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

public interface ForegroundUpdater {
   ListenableFuture<Void> setForegroundAsync(Context var1, UUID var2, ForegroundInfo var3);
}
