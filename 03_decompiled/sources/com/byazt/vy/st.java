package com.byazt.vy;

import com.byazt.tn.l;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTDownloadAdapter;

@com.byazt.od.st(st = {0, 1, 778, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ITTDownloadAdapter.OnEventLogHandler {
    public l.st mPluginLogHandler;

    public st(l.st stVar) {
        this.mPluginLogHandler = stVar;
    }

    public boolean onEventLog(int i, String str, String str2, String str3, Object obj) {
        l.st stVar = this.mPluginLogHandler;
        if (stVar != null) {
            return stVar.st(i, str, str2, str3, obj);
        }
        return false;
    }
}
