package com.byazt.bgu;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.cvx.t;
import com.byazt.gf.AdDownloadModel;
import com.byazt.hd.ax;
import com.byazt.pw.BaseConstants;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public final ConcurrentHashMap<Long, com.byazt.js.ix> eb;
    public final ConcurrentHashMap<Long, DownloadModel> ix;
    public final ConcurrentHashMap<Long, DownloadController> k;
    public final ConcurrentHashMap<Long, DownloadEventConfig> l;
    public volatile boolean st;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st {
        public static re st = new re();
    }

    @NonNull
    public eb eb(long j) {
        eb ebVar = new eb();
        ebVar.st = j;
        ebVar.ix = st(j);
        DownloadEventConfig ix = ix(j);
        ebVar.l = ix;
        if (ix == null) {
            ebVar.l = new com.byazt.qjk.l();
        }
        DownloadController l = l(j);
        ebVar.k = l;
        if (l == null) {
            ebVar.k = new com.byazt.qjk.ix();
        }
        return ebVar;
    }

    public com.byazt.js.ix k(long j) {
        return this.eb.get(Long.valueOf(j));
    }

    public DownloadController l(long j) {
        return this.k.get(Long.valueOf(j));
    }

    public void re(long j) {
        this.ix.remove(Long.valueOf(j));
        this.l.remove(Long.valueOf(j));
        this.k.remove(Long.valueOf(j));
    }

    private re() {
        this.st = false;
        this.ix = new ConcurrentHashMap<>();
        this.l = new ConcurrentHashMap<>();
        this.k = new ConcurrentHashMap<>();
        this.eb = new ConcurrentHashMap<>();
    }

    public void ix() {
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.bgu.re.1
            @Override // java.lang.Runnable
            public void run() {
                if (re.this.st) {
                    return;
                }
                synchronized (re.class) {
                    try {
                        if (!re.this.st) {
                            re.this.eb.putAll(lg.st().ix());
                            re.this.st = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, true);
    }

    public ConcurrentHashMap<Long, com.byazt.js.ix> l() {
        return this.eb;
    }

    public static re st() {
        return st.st;
    }

    public DownloadEventConfig ix(long j) {
        return this.l.get(Long.valueOf(j));
    }

    public com.byazt.js.ix ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (com.byazt.js.ix ixVar : this.eb.values()) {
            if (ixVar != null && str.equals(ixVar.st())) {
                return ixVar;
            }
        }
        return null;
    }

    public void st(DownloadModel downloadModel) {
        if (downloadModel != null) {
            this.ix.put(Long.valueOf(downloadModel.getId()), downloadModel);
            if (downloadModel.getDeepLink() != null) {
                downloadModel.getDeepLink().setId(downloadModel.getId());
                downloadModel.getDeepLink().setPackageName(downloadModel.getPackageName());
            }
        }
    }

    public void ix(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        for (DownloadModel downloadModel : this.ix.values()) {
            if ((downloadModel instanceof AdDownloadModel) && TextUtils.equals(downloadModel.getDownloadUrl(), str)) {
                ((AdDownloadModel) downloadModel).setPackageName(str2);
            }
        }
    }

    public void st(long j, DownloadEventConfig downloadEventConfig) {
        if (downloadEventConfig != null) {
            this.l.put(Long.valueOf(j), downloadEventConfig);
        }
    }

    public void st(long j, DownloadController downloadController) {
        if (downloadController != null) {
            this.k.put(Long.valueOf(j), downloadController);
        }
    }

    public synchronized void st(com.byazt.js.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        this.eb.put(Long.valueOf(ixVar.ix()), ixVar);
        lg.st().st(ixVar);
    }

    public DownloadModel st(long j) {
        return this.ix.get(Long.valueOf(j));
    }

    public com.byazt.js.ix st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (com.byazt.js.ix ixVar : this.eb.values()) {
            if (ixVar != null && str.equals(ixVar.eb())) {
                return ixVar;
            }
        }
        return null;
    }

    public com.byazt.js.ix st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        for (com.byazt.js.ix ixVar : this.eb.values()) {
            if (ixVar != null && ixVar.q() == downloadInfo.getId()) {
                return ixVar;
            }
        }
        if (!TextUtils.isEmpty(downloadInfo.getExtra())) {
            try {
                long st2 = t.st(new JSONObject(downloadInfo.getExtra()), BaseConstants.EVENT_LABEL_EXTRA);
                if (st2 != 0) {
                    for (com.byazt.js.ix ixVar2 : this.eb.values()) {
                        if (ixVar2 != null && ixVar2.ix() == st2) {
                            return ixVar2;
                        }
                    }
                    com.byazt.uzz.l.st().st("getNativeModelByInfo");
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
        for (com.byazt.js.ix ixVar3 : this.eb.values()) {
            if (ixVar3 != null && TextUtils.equals(ixVar3.st(), downloadInfo.getUrl())) {
                return ixVar3;
            }
        }
        return null;
    }

    public com.byazt.js.ix st(int i) {
        for (com.byazt.js.ix ixVar : this.eb.values()) {
            if (ixVar != null && ixVar.q() == i) {
                return ixVar;
            }
        }
        return null;
    }

    @NonNull
    public Map<Long, com.byazt.js.ix> st(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (com.byazt.js.ix ixVar : this.eb.values()) {
                if (ixVar != null && TextUtils.equals(ixVar.st(), str)) {
                    ixVar.ix(str2);
                    hashMap.put(Long.valueOf(ixVar.ix()), ixVar);
                }
            }
        }
        return hashMap;
    }

    public synchronized void st(List<Long> list) {
        try {
            ArrayList arrayList = new ArrayList();
            for (Long l : list) {
                arrayList.add(String.valueOf(l.longValue()));
                this.eb.remove(l);
            }
            lg.st().st((List<String>) arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }
}
