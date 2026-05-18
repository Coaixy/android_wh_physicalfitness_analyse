package com.yfanads.android.adx.thirdpart.filedownload.event;

import com.yfanads.android.adx.thirdpart.filedownload.util.FileDownloadLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class IDownloadEvent {
    public Runnable callback = null;
    protected final String id;

    public IDownloadEvent(String str) {
        this.id = str;
    }

    public final String getId() {
        return this.id;
    }

    public IDownloadEvent(String str, boolean z) {
        this.id = str;
        if (z) {
            FileDownloadLog.w(this, "do not handle ORDER any more, %s", str);
        }
    }
}
