package com.kwad.components.offline.api.core.downloader;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ResourceDownloader {
    int download(List<String> list, String str, String str2, DownloadListener downloadListener, boolean z, boolean z2);

    void startImmediately(int i);
}
