package com.miui.zeus.mimo.sdk;

import android.graphics.Bitmap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface r3 {
    String getCachedResource(String str, boolean z);

    int getDialogThemeId();

    Bitmap getVideoBitmap();

    boolean isMuted();

    void onClickCloseView();

    void onClicked();

    void onDownloadCancel();

    void onDownloadFailed(int i);

    void onDownloadFinished();

    void onDownloadPaused();

    void onDownloadProgressUpdated(int i);

    void onDownloadStarted();

    void onGetReward();

    void onInstallFailed(int i);

    void onInstallStart();

    void onInstallSuccess();

    boolean onJumpWebView(String str);

    void onPicAdEnd();

    void onVideoComplete();

    void onVideoPause();

    void onVideoResume();

    void onVideoSkip();

    void onVideoStart();

    boolean openAdInfoWebView(long j);
}
