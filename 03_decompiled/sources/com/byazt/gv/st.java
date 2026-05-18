package com.byazt.gv;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 729, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements com.byazt.xs.ix, com.byazt.xs.st {
    public final boolean ix = false;
    public final com.byazt.yk.st st;

    public st(com.byazt.yk.st stVar) {
        this.st = stVar;
    }

    @Override // com.byazt.xs.st
    public Map<String, Object> st(File file) {
        if (file.getName().endsWith(".prop")) {
            return new ix(this.st, this.ix).st(file);
        }
        File file2 = new File(file.getParent(), file.getName() + ".prop");
        return (!file2.exists() || file2.length() <= 0) ? file.getName().endsWith("xml") ? eb.st() ? new eb(this.st, this.ix).st(file) : new re(this.st, this.ix).st(file) : new ConcurrentHashMap() : new ix(this.st, this.ix).st(file2);
    }

    @Override // com.byazt.xs.ix
    public void st(Map<String, Object> map, File file) throws IOException {
        if (!file.getName().endsWith(".prop")) {
            file = new File(file.getParent(), file.getName() + ".prop");
        }
        file.setReadable(true, false);
        new ix(this.st, this.ix).st(map, file);
    }
}
