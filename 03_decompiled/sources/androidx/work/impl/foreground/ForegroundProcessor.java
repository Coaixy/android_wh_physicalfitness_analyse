package androidx.work.impl.foreground;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.ForegroundInfo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public interface ForegroundProcessor {
    boolean isEnqueuedInForeground(@NonNull String workSpecId);

    void startForeground(@NonNull String workSpecId, @NonNull ForegroundInfo foregroundInfo);

    void stopForeground(@NonNull String workSpecId);
}
