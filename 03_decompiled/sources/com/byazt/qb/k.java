package com.byazt.qb;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hd.e;
import com.byazt.hd.re;
import com.byazt.hv.jf;
import com.byazt.nf.m;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.byazt.us.ek;
import com.byazt.xo.dm;
import com.byazt.xo.mi;

@com.byazt.od.st(st = {0, 1, 964, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements com.byazt.rg.st {
    public mi st = new mi();

    private void ix(com.byazt.xo.ix ixVar, com.byazt.zk.l<dm, mi> lVar) {
        if (ixVar == null || lVar == null) {
            return;
        }
        this.st.ix(ixVar.t());
        this.st.st(ixVar.ix());
        int dm = ixVar.dm();
        com.byazt.o.k mi = ixVar.mi();
        this.st.st(true);
        if (mi == null) {
            this.st.ix(2);
            this.st.st("no video info");
            lVar.st(this.st);
            return;
        }
        String video_url = mi.getVideo_url();
        if (TextUtils.isEmpty(video_url)) {
            this.st.ix(2);
            this.st.st("no video url");
            lVar.st(this.st);
            return;
        }
        String fileHash = mi.getFileHash();
        if (TextUtils.isEmpty(fileHash)) {
            fileHash = re.ix(video_url);
        }
        if (TextUtils.isEmpty(fileHash)) {
            this.st.ix(2);
            this.st.st("no video cahce filename");
            lVar.st(this.st);
            return;
        }
        com.byazt.uk.st.st("Splash_FullLink", "加载视频素材");
        zw ix = ixVar.ix();
        if (ix == null) {
            return;
        }
        boolean lg = ixVar.lg();
        mi.setRewardVideoCachedType(1);
        if (mi.getVideoPreloadSize() == 0) {
            mi.setVideoPreloadSize(307200);
        }
        com.byazt.o.re st = lg ? ez.st(2, ix) : ez.st(3, ix);
        st.putExtra("material_meta", ix);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m.st(ix.xe()).isVideoCached(st)) {
            dm dmVar = new dm(ixVar.ix(), ixVar.t());
            dmVar.st(true);
            dmVar.l(true);
            dmVar.st(ixVar.st());
            dmVar.eb(ixVar.l());
            lVar.ix(dmVar);
            st.setSourceType(1);
            com.byazt.hi.l.st(st, ix, SystemClock.elapsedRealtime() - elapsedRealtime);
            return;
        }
        if (jf.ix().mi(String.valueOf(dm)) && !e.k(jf.getContext())) {
            this.st.ix(2);
            this.st.st("network error");
            lVar.st(this.st);
        } else {
            if (ixVar.ix() == null || ixVar.ix().wg() != 3) {
                com.byazt.x.st.st();
                st(st, ixVar, ixVar.ix(), lVar);
                return;
            }
            dm dmVar2 = new dm(ixVar.ix(), ixVar.t());
            dmVar2.st(true);
            dmVar2.l(false);
            dmVar2.st(ixVar.st());
            dmVar2.eb(ixVar.l());
            dmVar2.st(ez.st(ixVar.ix()));
            lVar.ix(dmVar2);
        }
    }

    @Override // com.byazt.rg.st
    public void st(com.byazt.xo.ix ixVar, com.byazt.zk.l<dm, mi> lVar) {
        ix(ixVar, lVar);
    }

    private void st(com.byazt.o.re reVar, final com.byazt.xo.ix ixVar, zw zwVar, final com.byazt.zk.l<dm, mi> lVar) {
        if (zwVar == null || lVar == null || ixVar == null || reVar == null || ez.ek(zwVar) == null) {
            return;
        }
        com.byazt.hi.l.st(reVar, new com.byazt.rz.st() { // from class: com.byazt.qb.k.1
            @Override // com.byazt.us.sl.st
            public void onVideoPreloadFail(ek ekVar, int i, String str) {
                if (lVar != null) {
                    k.this.st.ix(2);
                    k.this.st.st("preload video fail");
                    lVar.st(k.this.st);
                }
            }

            @Override // com.byazt.us.sl.st
            public void onVideoPreloadSuccess(ek ekVar, int i) {
                if (lVar != null) {
                    dm dmVar = new dm(ixVar.ix(), ixVar.t());
                    dmVar.st(true);
                    dmVar.l(false);
                    dmVar.st((com.byazt.kf.ix) null);
                    dmVar.st(ixVar.st());
                    dmVar.eb(ixVar.l());
                    lVar.ix(dmVar);
                }
            }
        });
    }
}
