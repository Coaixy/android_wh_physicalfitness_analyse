package com.alibaba.idst.nui;

import com.alibaba.idst.nui.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface INativeNuiCallback {
    void onNuiAudioRMSChanged(float f);

    void onNuiAudioStateChanged(Constants.AudioState audioState);

    void onNuiEventCallback(Constants.NuiEvent nuiEvent, int i, int i2, KwsResult kwsResult, AsrResult asrResult);

    int onNuiNeedAudioData(byte[] bArr, int i);

    void onNuiVprEventCallback(Constants.NuiVprEvent nuiVprEvent);
}
