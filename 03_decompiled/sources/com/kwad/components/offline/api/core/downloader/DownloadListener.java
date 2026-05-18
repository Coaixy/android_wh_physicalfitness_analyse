package com.kwad.components.offline.api.core.downloader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface DownloadListener {
    void onCanceled(int i);

    void onCompleted(int i, String str, String str2, String str3);

    void onError(int i, Throwable th);

    void onProgress(int i, long j, long j2);

    void onStart(int i);
}
