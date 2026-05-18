package com.byazt.rd;

import android.text.TextUtils;
import com.byazt.ds.eb;
import com.byazt.ds.k;
import com.byazt.ds.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1975, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements k {
    public com.byazt.rd.st eb;
    public JSONObject ix;
    public l k;
    public Map<String, Object> l;
    public int re;
    public String st;

    @com.byazt.od.st(st = {0, 1, 1975, 29})
    public static class st {
        public Map<String, Object> eb;
        public String ix;
        public JSONObject k;
        public StringBuilder l;
        public JSONObject mi;
        public l re;
        public int st = 1;

        public st(String str) {
            this.ix = str;
        }

        public st ix(JSONObject jSONObject) {
            this.mi = jSONObject;
            return this;
        }

        public st st(JSONObject jSONObject) {
            this.k = jSONObject;
            return this;
        }

        public st st(Map<String, Object> map) {
            this.eb = map;
            return this;
        }

        public st(StringBuilder sb) {
            this.l = sb;
        }

        public st st(l lVar) {
            this.re = lVar;
            return this;
        }

        public ix st() {
            return new ix(this);
        }
    }

    @Override // com.byazt.ds.k
    public eb ix() {
        return new eb() { // from class: com.byazt.rd.ix.1
            @Override // com.byazt.ds.eb
            public void ix(com.byazt.rd.st stVar, Map<String, Object> map) {
                Iterator<com.byazt.we.st> it = com.byazt.we.ix.INSTANCE.st(ix.this.st).ix(stVar.mi(), stVar.l(), map).iterator();
                while (it.hasNext()) {
                    ix.this.st(it.next(), map);
                }
            }

            @Override // com.byazt.ds.eb
            public void st(com.byazt.rd.st stVar, Map<String, Object> map) {
                Iterator<com.byazt.we.st> it = com.byazt.we.ix.INSTANCE.st(ix.this.st).st(stVar.mi(), stVar.l(), map).iterator();
                while (it.hasNext()) {
                    ix.this.st(it.next(), map);
                }
            }
        };
    }

    private ix(st stVar) {
        this.re = 1;
        this.re = stVar.st;
        if (stVar.st == 2) {
            this.eb = new com.byazt.rd.st(stVar.l, stVar.k, (Map<String, Object>) stVar.eb);
            this.re = 2;
        } else {
            this.st = stVar.ix;
            if (stVar.mi != null) {
                com.byazt.we.ix.INSTANCE.st(stVar.mi);
            }
        }
        this.ix = stVar.k;
        this.l = stVar.eb;
        this.k = stVar.re;
    }

    public void st() {
        com.byazt.we.l st2;
        if (this.re == 2) {
            l lVar = this.k;
            if (lVar != null) {
                lVar.st(this.eb);
            }
            this.eb.re();
            return;
        }
        if (TextUtils.isEmpty(this.st) || (st2 = com.byazt.we.ix.INSTANCE.st(this.st)) == null) {
            return;
        }
        st(st2.st(), this.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.we.st stVar, Map<String, Object> map) {
        if (stVar == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        com.byazt.rd.st stVar2 = new com.byazt.rd.st(stVar, this.ix, map);
        stVar2.st(this.st);
        stVar2.st(this);
        l lVar = this.k;
        if (lVar != null) {
            lVar.st(stVar2);
        }
        stVar2.re();
        for (com.byazt.we.st stVar3 : com.byazt.we.ix.INSTANCE.st(this.st).l(stVar, stVar2.l(), map)) {
            if (stVar3 != null) {
                st(stVar3, map);
            }
        }
    }
}
