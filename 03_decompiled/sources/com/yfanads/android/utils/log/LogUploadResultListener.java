package com.yfanads.android.utils.log;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface LogUploadResultListener {
    void onUploadFailure(File file);

    void onUploadSuccess(File file);
}
