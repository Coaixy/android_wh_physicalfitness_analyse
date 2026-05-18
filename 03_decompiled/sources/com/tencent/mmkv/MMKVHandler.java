package com.tencent.mmkv;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface MMKVHandler {
    void mmkvLog(MMKVLogLevel level, String file, int line, String function, String message);

    MMKVRecoverStrategic onMMKVCRCCheckFail(String mmapID);

    MMKVRecoverStrategic onMMKVFileLengthError(String mmapID);

    boolean wantLogRedirecting();
}
