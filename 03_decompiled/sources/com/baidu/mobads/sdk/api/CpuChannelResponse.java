package com.baidu.mobads.sdk.api;

import com.baidu.mobads.sdk.internal.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class CpuChannelResponse {
    private n mCpuChannelInfo;

    public CpuChannelResponse(n nVar) {
        this.mCpuChannelInfo = nVar;
    }

    public int getChannelId() {
        n nVar = this.mCpuChannelInfo;
        if (nVar != null) {
            return nVar.a();
        }
        return -1;
    }

    public String getChannelName() {
        n nVar = this.mCpuChannelInfo;
        return nVar != null ? nVar.b() : "";
    }
}
