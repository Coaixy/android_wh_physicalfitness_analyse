package com.byazt.gg;

import com.byazt.mr.e;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1014, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k<T> implements e {
    public boolean dm;
    public int eb;
    public String ix;
    public T k;
    public T l;
    public boolean lg;
    public com.byazt.mr.dm m;
    public Map<String, String> mi;
    public int re;
    public String st;
    public int v;

    @Override // com.byazt.mr.e
    public String getCacheKey() {
        return this.st;
    }

    @Override // com.byazt.mr.e
    public int getFileSize() {
        return this.v;
    }

    @Override // com.byazt.mr.e
    public Map<String, String> getHeaders() {
        return this.mi;
    }

    @Override // com.byazt.mr.e
    public int getHeight() {
        return this.re;
    }

    @Override // com.byazt.mr.e
    public com.byazt.mr.dm getHttpTime() {
        return this.m;
    }

    @Override // com.byazt.mr.e
    public T getOriginResult() {
        return this.k;
    }

    @Override // com.byazt.mr.e
    public T getResult() {
        return this.l;
    }

    @Override // com.byazt.mr.e
    public String getUrl() {
        return this.ix;
    }

    @Override // com.byazt.mr.e
    public int getWidth() {
        return this.eb;
    }

    @Override // com.byazt.mr.e
    public boolean isGif() {
        return this.dm;
    }

    @Override // com.byazt.mr.e
    public boolean isLocal() {
        return this.lg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.mr.e
    public void setResult(Object obj) {
        this.k = this.l;
        this.l = obj;
    }

    public k st(l lVar, T t) {
        this.l = t;
        this.st = lVar.getMemoryCacheKey();
        this.ix = lVar.getUrl();
        this.eb = lVar.getWidth();
        this.re = lVar.getHeight();
        this.lg = lVar.dm();
        this.m = lVar.lg();
        this.v = lVar.m();
        return this;
    }

    public k st(l lVar, T t, Map<String, String> map, boolean z) {
        this.mi = map;
        this.dm = z;
        return st(lVar, t);
    }
}
