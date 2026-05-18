package com.kwad.components.core.request;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.response.model.AdResultData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface l<T extends AdResultData> {
    @WorkerThread
    void b(@NonNull T t);

    @WorkerThread
    void onError(int i, String str);
}
