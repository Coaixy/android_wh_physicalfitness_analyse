package com.byazt.kf;

import com.byazt.lx.v;
import java.io.File;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 692, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public Throwable dm;
    public final long eb;
    public final String ix;
    public final String k;
    public final Map<String, String> l;
    public final boolean m;
    public v mi;
    public final long re;
    public final int st;
    public File lg = null;
    public byte[] v = null;

    public ix(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2) {
        this.m = z;
        this.st = i;
        this.ix = str;
        this.l = map;
        this.k = str2;
        this.eb = j;
        this.re = j2;
    }

    public File dm() {
        return this.lg;
    }

    public String eb() {
        return this.k;
    }

    public int ix() {
        return this.st;
    }

    public Map<String, String> k() {
        return this.l;
    }

    public String l() {
        return this.ix;
    }

    public boolean lg() {
        return this.m;
    }

    public long m() {
        return this.eb - this.re;
    }

    public long mi() {
        return this.re;
    }

    public long re() {
        return this.eb;
    }

    public v sl() {
        return this.mi;
    }

    public Throwable st() {
        return this.dm;
    }

    public byte[] v() {
        return this.v;
    }

    public void st(File file) {
        this.lg = file;
    }

    public void st(byte[] bArr) {
        this.v = bArr;
    }

    public void st(v vVar) {
        this.mi = vVar;
    }

    public ix(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2, Throwable th) {
        this.m = z;
        this.st = i;
        this.ix = str;
        this.l = map;
        this.k = str2;
        this.eb = j;
        this.re = j2;
        this.dm = th;
    }
}
