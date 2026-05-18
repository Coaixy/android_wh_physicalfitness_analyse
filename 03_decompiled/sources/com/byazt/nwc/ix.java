package com.byazt.nwc;

import com.byazt.bgu.lg;
import com.byazt.bgu.re;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1670, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Runnable {
    public DownloadInfo st;

    public ix(DownloadInfo downloadInfo) {
        this.st = downloadInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        final com.byazt.js.ix st;
        if (this.st == null || (st = re.st().st(this.st)) == null) {
            return;
        }
        com.byazt.lt.st.st().st("cleanspace_task", st);
        long longValue = Double.valueOf((com.byazt.cvx.eb.st(this.st.getId()) + 1.0d) * this.st.getTotalBytes()).longValue() - this.st.getCurBytes();
        long ix = t.ix(0L);
        if (sl.t() != null) {
            sl.t();
        }
        l.st();
        l.ix();
        if (com.byazt.cvx.eb.mi(st.q())) {
            l.st(sl.getContext());
        }
        long ix2 = t.ix(0L);
        if (ix2 >= longValue) {
            st.sl("1");
            lg.st().st(st);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("quite_clean_size", Long.valueOf(ix2 - ix));
            } catch (JSONException e) {
                ax.st(e);
            }
            com.byazt.lt.st.st().st("cleanspace_download_after_quite_clean", jSONObject, st);
            Downloader.getInstance(sl.getContext()).restart(this.st.getId());
            return;
        }
        if (sl.t() != null) {
            st.k(false);
            k.st().st(st.st(), new eb() { // from class: com.byazt.nwc.ix.1
            });
            if (sl.t().st(this.st.getId(), this.st.getUrl(), true, longValue)) {
                st.eb(true);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("show_dialog_result", 3);
        } catch (JSONException e2) {
            ax.st(e2);
        }
        com.byazt.lt.st.st().st("cleanspace_window_show", jSONObject2, st);
    }
}
