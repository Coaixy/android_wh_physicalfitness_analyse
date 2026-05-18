package com.byazt.se;

import android.text.TextUtils;
import com.byazt.se.i;
import com.byazt.se.jf;
import com.byazt.se.k;
import com.byazt.se.q;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

@com.byazt.od.st(st = {0, 1, 512, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements i.st {
    public final boolean dm;
    public final g ix;
    public final boolean lg;
    public final com.byazt.se.st m;
    public final t mi;
    public final dm st;
    public final Map<String, ix> l = new HashMap();
    public final Map<String, k.ix> k = new HashMap();
    public final List<e> eb = new ArrayList();
    public final Set<k> re = new HashSet();

    @com.byazt.od.st(st = {0, 1, 512, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static final class st {
        public String ix;
        public boolean st;

        private st(boolean z, String str) {
            this.st = z;
            this.ix = str;
        }
    }

    public mi(m mVar, com.byazt.se.st stVar, jf jfVar) {
        this.m = stVar;
        this.st = mVar.k;
        g gVar = new g(jfVar, mVar.sl, mVar.t);
        this.ix = gVar;
        gVar.st(this);
        gVar.st(mVar.e);
        this.mi = mVar.lg;
        this.dm = mVar.dm;
        this.lg = mVar.ek;
    }

    private p ix(String str, ix ixVar) {
        return this.lg ? p.PRIVATE : this.ix.st(this.dm, str, ixVar);
    }

    public st st(e eVar, re reVar) throws Exception {
        ix ixVar = this.l.get(eVar.k);
        if (ixVar != null) {
            try {
                p ix = ix(reVar.ix, ixVar);
                reVar.k = ix;
                if (ix == null) {
                    lg.st("Permission denied, call: ".concat(String.valueOf(eVar)));
                    throw new f(-1);
                }
                if (ixVar instanceof eb) {
                    return st(eVar, (eb) ixVar, reVar);
                }
                if (ixVar instanceof l) {
                    return st(eVar, (l) ixVar, ix);
                }
            } catch (jf.st e) {
                lg.st("No remote permission config fetched, call pending: ".concat(String.valueOf(eVar)), e);
                this.eb.add(eVar);
                return new st(false, x.st());
            }
        }
        k.ix ixVar2 = this.k.get(eVar.k);
        if (ixVar2 == null) {
            lg.ix("Received call: " + eVar + ", but not registered.");
            return null;
        }
        k st2 = ixVar2.st();
        st2.st(eVar.k);
        p ix2 = ix(reVar.ix, st2);
        reVar.k = ix2;
        if (ix2 != null) {
            return st(eVar, st2, reVar);
        }
        lg.st("Permission denied, call: ".concat(String.valueOf(eVar)));
        st2.eb();
        throw new f(-1);
    }

    public void st(String str, eb<?, ?> ebVar) {
        ebVar.st(str);
        this.l.put(str, ebVar);
    }

    public void st(String str, k.ix ixVar) {
        this.k.put(str, ixVar);
    }

    public boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.l.containsKey(str)) {
            return true;
        }
        return this.k.containsKey(str);
    }

    public void st() {
        Iterator<k> it = this.re.iterator();
        while (it.hasNext()) {
            it.next().re();
        }
        this.re.clear();
        this.l.clear();
        this.k.clear();
        this.ix.ix(this);
    }

    private st st(e eVar, eb ebVar, re reVar) throws Exception {
        return new st(true, x.st(this.st.st((dm) ebVar.st(st(eVar.eb, (ix) ebVar), reVar))));
    }

    private st st(final e eVar, final k kVar, re reVar) throws Exception {
        this.re.add(kVar);
        kVar.st(st(eVar.eb, kVar), reVar, new k.st() { // from class: com.byazt.se.mi.1
            @Override // com.byazt.se.k.st
            public void st(Object obj) {
                if (mi.this.m == null) {
                    return;
                }
                mi.this.m.ix(x.st(mi.this.st.st((dm) obj)), eVar);
                mi.this.re.remove(kVar);
            }

            @Override // com.byazt.se.k.st
            public void st(Throwable th) {
                if (mi.this.m == null) {
                    return;
                }
                mi.this.m.ix(x.st(th), eVar);
                mi.this.re.remove(kVar);
            }
        });
        return new st(false, x.st());
    }

    private st st(final e eVar, l lVar, p pVar) throws Exception {
        new q(eVar.k, pVar, new q.st() { // from class: com.byazt.se.mi.2
        });
        return new st(false, x.st());
    }

    private Object st(String str, ix ixVar) throws JSONException {
        return this.st.st(str, st(ixVar)[0]);
    }

    private static Type[] st(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }
}
