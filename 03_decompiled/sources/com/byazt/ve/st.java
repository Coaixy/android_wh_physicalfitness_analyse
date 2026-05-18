package com.byazt.ve;

import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.hv.mi;
import com.byazt.hv.q;
import com.byazt.hv.wy;
import com.byazt.kl.lg;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.uj.ax;
import com.byazt.wg.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st<T, V> {
    public static LruCache<String, Integer> ix = new LruCache<>(20);
    public static LruCache<String, Integer> l = new LruCache<>(20);
    public com.byazt.sz.k st = new com.byazt.sz.k(st());

    public static LruCache<String, Integer> ix() {
        return ix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.yl.st k() {
        return (com.byazt.yl.st) com.byazt.wg.k.st(0);
    }

    public static LruCache<String, Integer> l() {
        return l;
    }

    public abstract String ix(V v);

    public abstract int st();

    public abstract List<String> st(V v);

    public abstract void st(T t, int i, String str);

    public abstract void st(T t, V v);

    private void l(String str) {
        com.byazt.yl.st stVar = (com.byazt.yl.st) com.byazt.wg.k.st(0);
        stVar.l(str);
        stVar.st(str, new com.byazt.fe.st());
    }

    public void ix(String str) {
        k().st(str, com.byazt.sh.st.REQ);
    }

    public String ix(List<ax> list) {
        Map<String, Object> dm;
        if (list == null || list.isEmpty() || (dm = list.get(0).dm()) == null || dm.get("request_id") == null) {
            return null;
        }
        return (String) dm.get("request_id");
    }

    public rt st(boolean z, boolean z2, long j, int i, com.byazt.cy.ix ixVar, com.byazt.dnq.eb ebVar) {
        rt rtVar = new rt();
        rtVar.dm = j;
        if (z) {
            rtVar.st = 2;
        }
        if (z2) {
            rtVar.re = 2;
        }
        if (ebVar != null && ebVar.eb()) {
            rtVar.e = ebVar.l();
            rtVar.iy = ebVar.k();
            rtVar.f = true;
        }
        if (ixVar != null) {
            rtVar.st(i, ixVar.k(), ixVar.sl());
        } else {
            rtVar.st(i, "", 1);
        }
        return rtVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r17, final com.byazt.cy.ix r18, final T r19) {
        /*
            r16 = this;
            r9 = r16
            r10 = r17
            r11 = r19
            r12 = 0
            if (r18 == 0) goto L20
            java.lang.String r0 = r18.jf()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L20
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            r9.l(r0)
            r13 = r0
            goto L21
        L20:
            r13 = r12
        L21:
            r9.st(r13)
            boolean r0 = com.byazt.kl.lg.st()
            r14 = 0
            if (r0 != 0) goto L3b
            com.byazt.th.l r0 = new com.byazt.th.l
            r1 = 1000(0x3e8, float:1.401E-42)
            java.lang.String r2 = "广告请求开关已关闭,请联系穿山甲管理员"
            r0.<init>(r1, r2)
            r9.st(r13, r12, r14, r0)
            r9.st(r11, r1, r2)
            return
        L3b:
            long r5 = java.lang.System.currentTimeMillis()
            r0 = 1
            java.lang.String r1 = "loadNativeAd"
            if (r10 != r0) goto L46
        L44:
            r8 = r1
            goto L5a
        L46:
            r0 = 5
            if (r10 != r0) goto L4d
            java.lang.String r0 = "loadFeedAd"
        L4b:
            r8 = r0
            goto L5a
        L4d:
            r0 = 9
            if (r10 != r0) goto L54
            java.lang.String r0 = "loadDrawFeedAd"
            goto L4b
        L54:
            r0 = 6
            if (r10 != r0) goto L44
            java.lang.String r0 = "loadStream"
            goto L4b
        L5a:
            com.byazt.ve.st$1 r15 = new com.byazt.ve.st$1
            r0 = r15
            r1 = r16
            r2 = r8
            r3 = r18
            r4 = r19
            r7 = r13
            r0.<init>(r2)
            boolean r0 = com.byazt.hv.q.st
            if (r0 != 0) goto L81
            java.lang.String r0 = "BaseLoadManager"
            java.lang.String r1 = "please exec TTAdSdk.init and TTAdSdk.start before load ad"
            com.byazt.hd.ax.k(r0, r1)
            com.byazt.th.l r0 = new com.byazt.th.l
            r2 = 10000(0x2710, float:1.4013E-41)
            r0.<init>(r2, r1)
            r9.st(r13, r12, r14, r0)
            r9.st(r11, r2, r1)
            return
        L81:
            com.byazt.hv.wy.st(r15, r10)
            com.byazt.uz.st r0 = com.byazt.uz.st.l()
            java.lang.String r1 = r18.k()
            r0.st(r10, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ve.st.st(int, com.byazt.cy.ix, java.lang.Object):void");
    }

    public void st(com.byazt.cy.ix ixVar, com.byazt.dnq.eb ebVar, T t) {
        st(ixVar, (com.byazt.cy.ix) t, System.currentTimeMillis(), ebVar, (String) null);
        com.byazt.dnq.k.st(ebVar.st(), true, ebVar.l(), 0);
    }

    public void st(final com.byazt.cy.ix ixVar, final T t, long j, final com.byazt.dnq.eb ebVar, final String str) {
        ix(str);
        final rt st = st(false, false, j, st(), ixVar, ebVar);
        ixVar.k();
        com.byazt.sz.k kVar = this.st;
        if (kVar != null) {
            kVar.st(ixVar, st, new com.byazt.sz.eb<V>() { // from class: com.byazt.ve.st.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.byazt.sz.eb
                public void st(V v, boolean z, zw zwVar) {
                    com.byazt.cy.ix ixVar2;
                    String str2 = str;
                    if (TextUtils.isEmpty(str2) && (ixVar2 = ixVar) != null && !TextUtils.isEmpty(ixVar2.jf())) {
                        str2 = st.this.k().ix(st.this.ix((st) v));
                    }
                    st.this.st(str2, true);
                    st.st(v, z ? 3 : 2);
                    ixVar.k();
                    st stVar = st.this;
                    stVar.st(str2, stVar.st((st) v), true, (com.byazt.th.l) null);
                    com.byazt.dnq.eb ebVar2 = ebVar;
                    if (ebVar2 != null && ebVar2.eb()) {
                        ebVar.ix(zwVar);
                    }
                    st.this.st((st) t, (Object) v);
                }

                @Override // com.byazt.sz.eb
                public void st(V v) {
                    ixVar.k();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.byazt.sz.eb
                public void st(int i, String str2) {
                    st.this.st(str, false);
                    st.st((Object) null, 1);
                    ixVar.k();
                    st.this.st(str, (List<String>) null, false, new com.byazt.th.l(i, str2));
                    st.this.st((st) t, i, str2);
                }
            });
        }
    }

    public void st(int i, final com.byazt.cy.ix ixVar, final com.byazt.ym.re reVar) {
        String str;
        String str2;
        if (ixVar == null || !TextUtils.isEmpty(ixVar.jf())) {
            str = null;
        } else {
            String uuid = UUID.randomUUID().toString();
            l(uuid);
            str = uuid;
        }
        st(str);
        if (!lg.st()) {
            st(str, (List<String>) null, false, new com.byazt.th.l(1000, "广告请求开关已关闭,请联系穿山甲管理员"));
            reVar.st(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            return;
        }
        if (i == 1) {
            str2 = "loadBannerExpressAd";
        } else if (i == 5) {
            str2 = "loadNativeExpressAd";
        } else if (i == 9) {
            str2 = "loadExpressDrawFeedAd";
        } else {
            str2 = "loadExpressAd";
        }
        final String str3 = str2;
        final long currentTimeMillis = System.currentTimeMillis();
        final String str4 = str;
        com.byazt.id.lg lgVar = new com.byazt.id.lg(str3) { // from class: com.byazt.ve.st.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (wy.st(ixVar, false)) {
                        st.this.st(ixVar, reVar, currentTimeMillis, str4);
                    } else {
                        st.this.st(str4, (List<String>) null, false, new com.byazt.th.l(110, mi.st(110)));
                        reVar.st(110, mi.st(110));
                    }
                } catch (Throwable th) {
                    st.this.st(str4, (List<String>) null, false, new com.byazt.th.l(4000, " msg = " + th.getMessage()));
                    reVar.st(4000, " msg = " + th.getMessage());
                    com.byazt.hd.ax.l("BaseLoadManager", str3 + " error, pls check", th);
                }
            }
        };
        if (!q.st) {
            com.byazt.hd.ax.k("BaseLoadManager", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
            st(str, (List<String>) null, false, new com.byazt.th.l(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad"));
            reVar.st(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
        } else {
            wy.st(lgVar, i);
            com.byazt.uz.st.l().st(i, ixVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final com.byazt.cy.ix ixVar, final com.byazt.ym.re reVar, long j, final String str) {
        final rt st = st(false, true, j, st(), ixVar, null);
        ixVar.k();
        com.byazt.sz.k kVar = this.st;
        if (kVar != null) {
            kVar.st(ixVar, st, new com.byazt.sz.eb<List<ax>>() { // from class: com.byazt.ve.st.4
                @Override // com.byazt.sz.eb
                public void st(List<ax> list, boolean z, zw zwVar) {
                    com.byazt.cy.ix ixVar2;
                    String str2 = str;
                    if (TextUtils.isEmpty(str2) && (ixVar2 = ixVar) != null && !TextUtils.isEmpty(ixVar2.jf())) {
                        str2 = st.this.k().ix(st.this.ix(list));
                    }
                    st.this.st(str2, true);
                    st.st(list, z ? 3 : 2);
                    ixVar.k();
                    st stVar = st.this;
                    stVar.st(str2, stVar.st(list), true, (com.byazt.th.l) null);
                    com.byazt.ym.re reVar2 = reVar;
                    if (reVar2 != null) {
                        reVar2.st(list);
                    }
                }

                @Override // com.byazt.sz.eb
                public void st(List<ax> list) {
                    ixVar.k();
                }

                @Override // com.byazt.sz.eb
                public void st(int i, String str2) {
                    st.this.st(str, false);
                    st.st((Object) null, 1);
                    ixVar.k();
                    st.this.st(str, (List<String>) null, false, new com.byazt.th.l(i, str2));
                    com.byazt.ym.re reVar2 = reVar;
                    if (reVar2 != null) {
                        reVar2.st(i, str2);
                    }
                }
            });
        }
    }

    public static st st(int i) {
        if (i == 1) {
            return com.byazt.ll.st.k();
        }
        if (i == 9) {
            return com.byazt.sf.st.k();
        }
        if (i == 5) {
            return com.byazt.ce.st.k();
        }
        if (i != 6) {
            return null;
        }
        return com.byazt.jd.st.k();
    }

    public void st(zw zwVar) {
        com.byazt.sz.k kVar = this.st;
        if (kVar != null) {
            kVar.ix().st(zwVar);
        }
    }

    public static void st(int i, zw zwVar) {
        st st = st(i);
        if (st != null) {
            st.st(zwVar);
        }
    }

    public void st(String str) {
        k().st(str, com.byazt.sh.st.START);
    }

    public void st(String str, final boolean z) {
        k().st(str, new l.st() { // from class: com.byazt.ve.st.5
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar) {
                if (stVar instanceof com.byazt.lq.st) {
                    ((com.byazt.lq.st) stVar).ix = z;
                }
            }
        });
        k().st(str, com.byazt.sh.st.RECEIVE);
    }

    public void st(final String str, final List<String> list, final boolean z, final com.byazt.th.l lVar) {
        k().st(str, new l.st() { // from class: com.byazt.ve.st.6
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar) {
                if (stVar instanceof com.byazt.lq.st) {
                    com.byazt.lq.st stVar2 = (com.byazt.lq.st) stVar;
                    stVar2.l = z;
                    stVar2.k = lVar;
                    List list2 = list;
                    if (list2 != null) {
                        stVar2.eb.addAll(list2);
                    }
                }
            }
        });
        com.byazt.yl.ix ixVar = (com.byazt.yl.ix) com.byazt.wg.k.st(1);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                ixVar.st(it.next(), new l.st() { // from class: com.byazt.ve.st.7
                    @Override // com.byazt.wg.l.st
                    public void st(com.byazt.wg.st stVar) {
                        if (stVar instanceof com.byazt.lq.ix) {
                            ((com.byazt.lq.ix) stVar).st = str;
                        }
                    }
                });
            }
        }
        k().st(str, com.byazt.sh.st.LOADED);
    }

    public List<String> st(List<ax> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ax> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m());
        }
        return arrayList;
    }
}
