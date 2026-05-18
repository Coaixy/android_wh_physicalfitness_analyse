package com.byazt.acd;

import androidx.annotation.NonNull;
import com.byazt.bgu.re;
import com.byazt.gxl.m;
import com.byazt.gxl.v;
import com.byazt.ht.lg;
import com.byazt.yon.DownloadInfo;
import com.ss.android.downloadlib.activity.TTDelegateActivity;

@com.byazt.od.st(st = {0, 1, 1214, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements v {
    /* JADX INFO: Access modifiers changed from: private */
    public void ix(DownloadInfo downloadInfo, @NonNull final com.byazt.up.st stVar) {
        com.byazt.js.ix st = re.st().st(downloadInfo);
        boolean st2 = com.byazt.ht.re.st(st);
        boolean ix = com.byazt.ht.re.ix(st);
        if (st2 && ix) {
            com.byazt.ht.l.st(st, new com.byazt.up.st() { // from class: com.byazt.acd.st.3
                @Override // com.byazt.up.st
                public void st() {
                    stVar.st();
                }
            });
        } else {
            stVar.st();
        }
    }

    @Override // com.byazt.gxl.v
    public void st(DownloadInfo downloadInfo, final m mVar) {
        st(downloadInfo, new com.byazt.up.st() { // from class: com.byazt.acd.st.1
            @Override // com.byazt.up.st
            public void st() {
                mVar.st();
            }
        });
    }

    public void st(final DownloadInfo downloadInfo, @NonNull final com.byazt.up.st stVar) {
        com.byazt.js.ix st = re.st().st(downloadInfo);
        if (st != null && lg.st(st)) {
            TTDelegateActivity.st(st, new com.byazt.up.st() { // from class: com.byazt.acd.st.2
                @Override // com.byazt.up.st
                public void st() {
                    st.this.ix(downloadInfo, stVar);
                }
            });
        } else {
            ix(downloadInfo, stVar);
        }
    }
}
