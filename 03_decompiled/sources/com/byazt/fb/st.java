package com.byazt.fb;

import com.byazt.dw.dm;
import com.byazt.dw.eb;
import com.byazt.dw.ix;
import com.byazt.dw.k;
import com.byazt.dw.l;
import com.byazt.dw.lg;
import com.byazt.dw.m;
import com.byazt.dw.mi;
import com.byazt.dw.re;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1680, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static final com.byazt.jo.st st;
    public String eb;
    public final com.byazt.jo.st ix;
    public Deque<com.byazt.zle.st> k = new LinkedList();
    public com.byazt.zle.st l;

    static {
        int i = 8;
        re[] reVarArr = {new m(), new k(), new lg(), new ix(), new eb(), new com.byazt.dw.st(), new mi(), new l(), new dm()};
        final com.byazt.jo.st stVar = new com.byazt.jo.st() { // from class: com.byazt.fb.st.1
            @Override // com.byazt.jo.st
            public int st(String str, int i2, Deque<com.byazt.zle.st> deque) {
                return i2;
            }
        };
        while (i >= 0) {
            final re reVar = reVarArr[i];
            i--;
            stVar = new com.byazt.jo.st() { // from class: com.byazt.fb.st.2
                @Override // com.byazt.jo.st
                public int st(String str, int i2, Deque<com.byazt.zle.st> deque) {
                    return re.this.st(str, i2, deque, stVar);
                }
            };
        }
        st = stVar;
    }

    private st(String str, com.byazt.jo.st stVar) {
        this.ix = stVar;
        this.eb = str;
        try {
            st();
        } catch (Exception e) {
            throw new com.byazt.dbu.ix(str, e);
        }
    }

    public static st st(String str) {
        return new st(str, st);
    }

    private void st() {
        int length = this.eb.length();
        int i = 0;
        while (i < length) {
            int st2 = this.ix.st(this.eb, i, this.k);
            if (st2 == i) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.eb.substring(0, i));
            }
            i = st2;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.byazt.zle.st pollFirst = this.k.pollFirst();
            if (pollFirst == null) {
                this.l = com.byazt.lu.ix.st(arrayList, this.eb, i);
                this.k = null;
                return;
            }
            arrayList.add(0, pollFirst);
        }
    }

    public <T> T st(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("default_key", jSONObject);
        return (T) st(hashMap);
    }

    public <T> T st(Map<String, JSONObject> map) {
        return (T) this.l.st(map);
    }
}
