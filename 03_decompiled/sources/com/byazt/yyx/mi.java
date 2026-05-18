package com.byazt.yyx;

import android.content.Context;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.suh.IDownloadButtonClickListener;
import com.byazt.suh.OnItemClickListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface mi {
    void dm();

    mi ix(int i, DownloadStatusChangeListener downloadStatusChangeListener);

    mi ix(Context context);

    mi ix(DownloadController downloadController);

    mi ix(DownloadEventConfig downloadEventConfig);

    mi ix(DownloadModel downloadModel);

    void ix(int i);

    boolean ix();

    long k();

    mi st(long j);

    mi st(IDownloadButtonClickListener iDownloadButtonClickListener);

    mi st(OnItemClickListener onItemClickListener);

    mi st(String str);

    void st();

    void st(boolean z);

    boolean st(int i);
}
