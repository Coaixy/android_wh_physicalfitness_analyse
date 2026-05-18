package com.byazt.ve;

import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.iv.uh;
import com.byazt.nf.v;
import com.byazt.sz.mi;
import com.byazt.tmb.dm;
import com.byazt.tmb.ez;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.us.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix<V> extends com.byazt.uv.st<V> {
    public com.byazt.sz.ix st;

    public interface st<V> {
        void st(V v);
    }

    public ix(com.byazt.sz.ix ixVar) {
        this.st = ixVar;
    }

    public abstract void st(com.byazt.cy.ix ixVar, List<zw> list, st<V> stVar);

    public abstract void st(com.byazt.cy.ix ixVar, List<zw> list, V v);

    @Override // com.byazt.uv.st
    public boolean st(com.byazt.cy.ix ixVar, List<zw> list) {
        return true;
    }

    @Override // com.byazt.uv.st
    public void st(com.byazt.cy.ix ixVar, int i, String str, com.byazt.tmb.ix ixVar2) {
        ixVar2.st(i);
        com.byazt.tmb.ix.st(ixVar2);
    }

    @Override // com.byazt.uv.st
    public void st(int i, com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar, rt rtVar, com.byazt.cy.ix ixVar2, com.byazt.sz.eb<V> ebVar, mi miVar) {
        if (stVar.ix() == null || stVar.ix().isEmpty()) {
            if (miVar != null) {
                miVar.st(-3);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (stVar.ix().size() > 1) {
            if (dm.st(i).st("mix_ad", new dm.ix.st().st(ixVar2).st(stVar.ix().get(0)).st())) {
                com.byazt.hv.st.st(stVar.ix());
                arrayList.add(stVar.ix().get(0));
            } else {
                arrayList.addAll(stVar.ix());
            }
        } else {
            arrayList.addAll(stVar.ix());
        }
        for (zw zwVar : arrayList) {
            if (zwVar.zc()) {
                if (zwVar.sn() <= 0) {
                    zwVar.eb((System.currentTimeMillis() + 10500000) / 1000);
                }
                st(i, ixVar2, zwVar);
            }
        }
        if (arrayList.isEmpty()) {
            if (miVar != null) {
                miVar.st(-4);
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong(f.p, rtVar.dm);
            bundle.putBoolean("is_second_page_ad", rtVar.e > 0);
            st(i, arrayList, ixVar2, ebVar, bundle, miVar);
        }
    }

    @Override // com.byazt.uv.st
    public void st(final int i, final List<zw> list, final com.byazt.cy.ix ixVar, final com.byazt.sz.eb<V> ebVar, final Bundle bundle, final mi miVar) {
        boolean z = bundle.getBoolean("is_cache", false);
        for (zw zwVar : list) {
            zwVar.dm(z);
            zwVar.zw(z ? 101 : 102);
        }
        st(ixVar, list, (st) new st<V>() { // from class: com.byazt.ve.ix.1
            @Override // com.byazt.ve.ix.st
            public void st(V v) {
                com.byazt.sz.l st2 = ix.this.st(i, ixVar, (com.byazt.cy.ix) v, (List<zw>) list, bundle, (com.byazt.sz.eb<com.byazt.cy.ix>) ebVar);
                mi miVar2 = miVar;
                if (miVar2 != null) {
                    miVar2.st(st2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.sz.l st(final int i, final com.byazt.cy.ix ixVar, final V v, final List<zw> list, Bundle bundle, final com.byazt.sz.eb<V> ebVar) {
        final long j = bundle.getLong(f.p);
        final boolean z = bundle.getBoolean("is_cache");
        final boolean z2 = bundle.getBoolean("is_second_page_ad", false);
        Iterator<zw> it = list.iterator();
        while (it.hasNext()) {
            it.next().bg().ix();
        }
        final zw zwVar = list.get(0);
        return new com.byazt.sz.l() { // from class: com.byazt.ve.ix.2
            public final AtomicBoolean v = new AtomicBoolean(false);

            @Override // com.byazt.sz.l
            public void ix() {
            }

            @Override // com.byazt.sz.l
            public void l() {
                if (this.v.compareAndSet(false, true)) {
                    ix.this.st(z, ixVar, list);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.byazt.sz.l
            public void st() {
                if (!z2) {
                    ix.this.st(ixVar, (List<zw>) list, (List) v);
                }
                com.byazt.zc.k.ix(zwVar, uh.ix(i), j);
                com.byazt.sz.eb ebVar2 = ebVar;
                if (ebVar2 != null) {
                    ebVar2.st(v, z, zwVar);
                }
            }
        };
    }

    public void st(boolean z, com.byazt.cy.ix ixVar, List<zw> list) {
        if (z) {
            com.byazt.sz.ix ixVar2 = this.st;
            if (ixVar2 != null) {
                ixVar2.ix().ix(ixVar, list);
                return;
            }
            return;
        }
        com.byazt.sz.ix ixVar3 = this.st;
        if (ixVar3 != null) {
            ixVar3.ix().st(ixVar, list);
        }
    }

    @Override // com.byazt.uv.st
    public void st(final int i, com.byazt.cy.ix ixVar, final zw zwVar) {
        com.byazt.nf.mi.st(new lg("preloadResOnMetaCreated") { // from class: com.byazt.ve.ix.3
            @Override // java.lang.Runnable
            public void run() {
                if ((!zw.st(zwVar) || v.st(zwVar)) && !TextUtils.isEmpty(ez.st(zwVar))) {
                    if (jf.ix().k(String.valueOf(uh.sl(zwVar))) && jf.ix().su()) {
                        if (ez.ek(zwVar) != null) {
                            ez.ek(zwVar).setRewardVideoCachedType(1);
                        }
                        if (ez.e(zwVar) != null) {
                            ez.e(zwVar).setRewardVideoCachedType(1);
                        }
                        com.byazt.o.re st2 = ez.st(4, zwVar);
                        st2.putExtra("material_meta", zwVar);
                        st2.putExtra("ad_slot", Integer.valueOf(i));
                        com.byazt.hi.l.st(st2, (sl.st) null);
                    }
                }
            }
        });
    }
}
