package com.byazt.cn;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ek extends IOException {
    public final ix st;

    public ek(ix ixVar) {
        super("stream was reset: ".concat(String.valueOf(ixVar)));
        this.st = ixVar;
    }
}
