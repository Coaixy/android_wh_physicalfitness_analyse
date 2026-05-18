package com.byazt.hf;

import android.os.HandlerThread;

@com.byazt.od.st(st = {0, 1, 794, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k extends HandlerThread {
    public eb st;

    public k() {
        super("csj_openlog");
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        eb ebVar = this.st;
        if (ebVar != null) {
            ebVar.l();
        }
    }

    public void st(eb ebVar) {
        this.st = ebVar;
    }
}
