package com.byazt.qw;

import com.byazt.pvb.i;
import com.byazt.ty.t;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 650, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends t {
    public boolean eb;
    public i ix;
    public float k;
    public float l;
    public int re;
    public JSONObject st;

    @com.byazt.od.st(st = {0, 1, 650, 29})
    public static class st extends t.st {
        public boolean eb;
        public i ix;
        public float k;
        public float l;
        public int re;
        public JSONObject st;

        public st v(int i) {
            this.re = i;
            return this;
        }

        public st eb(JSONObject jSONObject) {
            this.st = jSONObject;
            return this;
        }

        public st ix(float f) {
            this.k = f;
            return this;
        }

        public st eb(boolean z) {
            this.eb = z;
            return this;
        }

        @Override // com.byazt.ty.t.st
        /* renamed from: ix, reason: merged with bridge method [inline-methods] */
        public ix st() {
            return new ix(this);
        }

        public st st(i iVar) {
            this.ix = iVar;
            return this;
        }

        public st st(float f) {
            this.l = f;
            return this;
        }
    }

    public ix(st stVar) {
        super(stVar);
        this.re = 3;
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re;
    }

    public int by() {
        return this.re;
    }

    public float mp() {
        return this.k;
    }

    public boolean ut() {
        return this.eb;
    }

    public i vr() {
        return this.ix;
    }

    public float wy() {
        return this.l;
    }

    public JSONObject y() {
        return this.st;
    }
}
