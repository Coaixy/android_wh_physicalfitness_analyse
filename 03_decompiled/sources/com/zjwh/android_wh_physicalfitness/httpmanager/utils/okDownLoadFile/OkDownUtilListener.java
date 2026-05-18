package com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface OkDownUtilListener {
    void downComplete();

    void fail();

    void fileSizeListener(int i);

    void progress(int i);
}
