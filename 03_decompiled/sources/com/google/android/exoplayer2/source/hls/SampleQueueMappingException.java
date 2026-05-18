package com.google.android.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import com.alibaba.idst.nui.FileUtil;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(@Nullable String str) {
        super("Unable to bind a sample queue to TrackGroup with mime type " + str + FileUtil.FILE_EXTENSION_SEPARATOR);
    }
}
