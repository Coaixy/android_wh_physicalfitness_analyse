package com.yfanads.android.utils.log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class LogLevelInterceptImpl implements LogLevelInterceptInterface {
    private final int level;

    public LogLevelInterceptImpl(int i) {
        this.level = i;
    }

    @Override // com.yfanads.android.utils.log.LogLevelInterceptInterface
    public int logLevelIntercept() {
        return this.level;
    }
}
