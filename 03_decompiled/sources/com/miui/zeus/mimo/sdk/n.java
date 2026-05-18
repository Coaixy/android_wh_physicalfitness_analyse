package com.miui.zeus.mimo.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface n {
    void onCancelDownload(String str);

    void onDownloadFailed(String str, int i);

    void onDownloadFinished(String str);

    void onDownloadPaused(String str);

    void onDownloadProgressUpdated(String str, int i);

    void onDownloadStarted(String str);

    void onExistDownload(String str);

    void onInstallFailed(String str, int i);

    void onInstallStart(String str);

    void onInstallSuccess(String str);
}
