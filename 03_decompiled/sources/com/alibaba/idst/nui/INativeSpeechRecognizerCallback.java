package com.alibaba.idst.nui;

import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.NuiSpeechRecognizer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface INativeSpeechRecognizerCallback {
    void onNuiAudioRMSChanged(float f);

    void onNuiAudioStateChanged(Constants.AudioState audioState);

    int onNuiNeedAudioData(byte[] bArr, int i);

    void onSpeechRecognizerEventCallback(NuiSpeechRecognizer.SpeechRecognizerEvent speechRecognizerEvent, String str, int i);

    void onSpeechRecognizerEventTrackerCallback(String str);
}
