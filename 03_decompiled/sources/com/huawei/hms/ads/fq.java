package com.huawei.hms.ads;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class fq {
    private static final String Code = "fq";

    public static fp Code(int i, lt ltVar) {
        fh.V(Code, "create ad mediator: %s", Integer.valueOf(i));
        return (i == 2 || i == 3) ? new fs(ltVar) : new fr(ltVar);
    }
}
