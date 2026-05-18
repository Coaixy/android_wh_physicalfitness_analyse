package com.kwad.components.offline.api.core.adInnerEc;

import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IHostUploadListener {
    void onFailed(int i, String str);

    void onProgress(float f);

    void onSuccess(String str);
}
