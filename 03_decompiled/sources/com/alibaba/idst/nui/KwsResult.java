package com.alibaba.idst.nui;

import com.alibaba.idst.nui.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class KwsResult {
    public String kws;
    public Constants.WuwType type;

    public KwsResult(int i, String str) {
        this.type = Constants.WuwType.TYPE_UNKNOWN;
        this.type = Constants.WuwType.fromInt(i);
        this.kws = str;
    }
}
