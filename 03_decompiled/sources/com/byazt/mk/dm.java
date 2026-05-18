package com.byazt.mk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.gf.AdDownloadModel;
import com.byazt.leu.BaseException;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.suh.IDownloadButtonClickListener;
import com.byazt.suh.OnItemClickListener;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 58, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static volatile dm st;
    public long re;
    public final List<com.byazt.yyx.mi> l = new CopyOnWriteArrayList();
    public final Map<String, com.byazt.yyx.mi> k = new ConcurrentHashMap();
    public final CopyOnWriteArrayList<Object> eb = new CopyOnWriteArrayList<>();
    public final Handler ix = new Handler(Looper.getMainLooper());

    private dm() {
    }

    private synchronized void ix(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        if (this.l.size() <= 0) {
            l(context, i, downloadStatusChangeListener, downloadModel);
            return;
        }
        com.byazt.yyx.mi remove = this.l.remove(0);
        remove.ix(context).ix(i, downloadStatusChangeListener).ix(downloadModel).st();
        this.k.put(downloadModel.getDownloadUrl(), remove);
    }

    private void k() {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (com.byazt.yyx.mi miVar : this.l) {
            if (!miVar.ix() && currentTimeMillis - miVar.k() > 300000) {
                miVar.dm();
                arrayList.add(miVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.l.removeAll(arrayList);
    }

    private void l(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        if (downloadModel == null) {
            return;
        }
        com.byazt.yyx.eb ebVar = new com.byazt.yyx.eb();
        ebVar.ix(context).ix(i, downloadStatusChangeListener).ix(downloadModel).st();
        this.k.put(downloadModel.getDownloadUrl(), ebVar);
    }

    public static dm st() {
        if (st == null) {
            synchronized (dm.class) {
                try {
                    if (st == null) {
                        st = new dm();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    private void l() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.re < 300000) {
            return;
        }
        this.re = currentTimeMillis;
        if (this.l.isEmpty()) {
            return;
        }
        k();
    }

    public void st(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        com.byazt.yyx.mi miVar;
        if (downloadModel == null || TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            return;
        }
        boolean z = sl.lg().optInt("filter_download_url_key", 0) == 1;
        String st2 = com.byazt.yyx.re.st().st(downloadModel.getDownloadUrl());
        if (z && !TextUtils.isEmpty(st2)) {
            miVar = this.k.get(st2);
            if (downloadModel instanceof AdDownloadModel) {
                AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
                if (TextUtils.isEmpty(adDownloadModel.getTaskKey())) {
                    adDownloadModel.setTaskKey(st2);
                }
            }
        } else {
            miVar = this.k.get(downloadModel.getDownloadUrl());
        }
        if (miVar != null) {
            miVar.ix(context).ix(i, downloadStatusChangeListener).ix(downloadModel).st();
            return;
        }
        if (this.l.isEmpty()) {
            if (z) {
                if (!TextUtils.isEmpty(st2)) {
                    ix(context, i, downloadStatusChangeListener, downloadModel, st2);
                    return;
                }
                String st3 = com.byazt.yyx.re.st().st(downloadModel);
                if (!TextUtils.isEmpty(st3)) {
                    ix(context, i, downloadStatusChangeListener, downloadModel, st3);
                    if (downloadModel instanceof AdDownloadModel) {
                        AdDownloadModel adDownloadModel2 = (AdDownloadModel) downloadModel;
                        if (TextUtils.isEmpty(adDownloadModel2.getTaskKey())) {
                            adDownloadModel2.setTaskKey(st3);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            l(context, i, downloadStatusChangeListener, downloadModel);
            return;
        }
        if (z) {
            if (!TextUtils.isEmpty(st2)) {
                st(context, i, downloadStatusChangeListener, downloadModel, st2);
                return;
            }
            String st4 = com.byazt.yyx.re.st().st(downloadModel);
            if (TextUtils.isEmpty(st4)) {
                ix(context, i, downloadStatusChangeListener, downloadModel);
                return;
            }
            st(context, i, downloadStatusChangeListener, downloadModel, st4);
            if (downloadModel instanceof AdDownloadModel) {
                AdDownloadModel adDownloadModel3 = (AdDownloadModel) downloadModel;
                if (TextUtils.isEmpty(adDownloadModel3.getTaskKey())) {
                    adDownloadModel3.setTaskKey(st4);
                    return;
                }
                return;
            }
            return;
        }
        ix(context, i, downloadStatusChangeListener, downloadModel);
    }

    private void ix(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel, String str) {
        if (downloadModel == null) {
            return;
        }
        com.byazt.yyx.eb ebVar = new com.byazt.yyx.eb();
        ebVar.ix(context).ix(i, downloadStatusChangeListener).ix(downloadModel).st(str).st();
        this.k.put(str, ebVar);
        com.byazt.yyx.re.st().st(str, downloadModel.getDownloadUrl());
    }

    public void ix(final DownloadInfo downloadInfo, final String str) {
        this.ix.post(new Runnable() { // from class: com.byazt.mk.dm.4
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = dm.this.eb.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof com.byazt.ajn.st) {
                        ((com.byazt.ajn.st) next).st(downloadInfo, str);
                    } else if (next instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) next;
                        if (softReference.get() instanceof com.byazt.ajn.st) {
                            ((com.byazt.ajn.st) softReference.get()).st(downloadInfo, str);
                        }
                    }
                }
            }
        });
    }

    public Handler ix() {
        return this.ix;
    }

    public com.byazt.yyx.eb st(String str) {
        com.byazt.yyx.mi miVar;
        Map<String, com.byazt.yyx.mi> map = this.k;
        if (map != null && map.size() != 0 && !TextUtils.isEmpty(str)) {
            if (sl.lg().optInt("filter_download_url_key", 0) == 1) {
                miVar = this.k.get(com.byazt.yyx.re.st().st(str));
            } else {
                miVar = this.k.get(str);
            }
            if (miVar instanceof com.byazt.yyx.eb) {
                return (com.byazt.yyx.eb) miVar;
            }
        }
        return null;
    }

    private synchronized void st(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel, String str) {
        if (this.l.size() <= 0) {
            ix(context, i, downloadStatusChangeListener, downloadModel, str);
            return;
        }
        com.byazt.yyx.mi remove = this.l.remove(0);
        remove.ix(context).ix(i, downloadStatusChangeListener).ix(downloadModel).st(str).st();
        this.k.put(str, remove);
        com.byazt.yyx.re.st().st(str, downloadModel.getDownloadUrl());
    }

    public void st(String str, int i) {
        com.byazt.yyx.mi miVar;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z = sl.lg().optInt("filter_download_url_key", 0) == 1;
        String st2 = com.byazt.yyx.re.st().st(str);
        if (z && !TextUtils.isEmpty(st2)) {
            miVar = this.k.get(st2);
        } else {
            miVar = this.k.get(str);
        }
        if (miVar != null) {
            if (miVar.st(i)) {
                this.l.add(miVar);
                if (z && !TextUtils.isEmpty(st2)) {
                    this.k.remove(st2);
                    com.byazt.yyx.re.st().ix(st2);
                } else {
                    this.k.remove(str);
                }
            }
            l();
        }
    }

    public void st(String str, boolean z) {
        com.byazt.yyx.mi miVar;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z2 = sl.lg().optInt("filter_download_url_key", 0) == 1;
        String st2 = com.byazt.yyx.re.st().st(str);
        if (z2 && !TextUtils.isEmpty(st2)) {
            miVar = this.k.get(st2);
        } else {
            miVar = this.k.get(str);
        }
        if (miVar != null) {
            miVar.st(z);
        }
    }

    public void st(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        st(str, j, i, downloadEventConfig, downloadController, null, null);
    }

    public void st(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        st(str, j, i, downloadEventConfig, downloadController, null, iDownloadButtonClickListener);
    }

    public void st(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, OnItemClickListener onItemClickListener, IDownloadButtonClickListener iDownloadButtonClickListener) {
        com.byazt.yyx.mi miVar;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z = sl.lg().optInt("filter_download_url_key", 0) == 1;
        String st2 = com.byazt.yyx.re.st().st(str);
        if (z && !TextUtils.isEmpty(st2)) {
            miVar = this.k.get(st2);
        } else {
            miVar = this.k.get(str);
        }
        if (miVar != null) {
            miVar.st(j).ix(downloadEventConfig).ix(downloadController).st(onItemClickListener).st(iDownloadButtonClickListener).ix(i);
        }
    }

    public void st(com.byazt.ajn.st stVar) {
        if (stVar != null) {
            if (com.byazt.ytr.st.l().ix("fix_listener_oom", false)) {
                this.eb.add(new SoftReference(stVar));
            } else {
                this.eb.add(stVar);
            }
        }
    }

    public void st(final DownloadModel downloadModel, @Nullable final DownloadController downloadController, @Nullable final DownloadEventConfig downloadEventConfig) {
        this.ix.post(new Runnable() { // from class: com.byazt.mk.dm.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = dm.this.eb.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!(next instanceof com.byazt.ajn.st) && (next instanceof SoftReference)) {
                        SoftReference softReference = (SoftReference) next;
                        if (softReference.get() instanceof com.byazt.ajn.st) {
                            softReference.get();
                        }
                    }
                }
            }
        });
    }

    public void st(final DownloadInfo downloadInfo, final BaseException baseException, final String str) {
        this.ix.post(new Runnable() { // from class: com.byazt.mk.dm.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = dm.this.eb.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!(next instanceof com.byazt.ajn.st) && (next instanceof SoftReference)) {
                        SoftReference softReference = (SoftReference) next;
                        if (softReference.get() instanceof com.byazt.ajn.st) {
                            softReference.get();
                        }
                    }
                }
            }
        });
    }

    public void st(final DownloadInfo downloadInfo, final String str) {
        this.ix.post(new Runnable() { // from class: com.byazt.mk.dm.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = dm.this.eb.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!(next instanceof com.byazt.ajn.st) && (next instanceof SoftReference)) {
                        SoftReference softReference = (SoftReference) next;
                        if (softReference.get() instanceof com.byazt.ajn.st) {
                            softReference.get();
                        }
                    }
                }
            }
        });
    }

    public void st(final DownloadInfo downloadInfo) {
        this.ix.post(new Runnable() { // from class: com.byazt.mk.dm.5
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = dm.this.eb.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!(next instanceof com.byazt.ajn.st) && (next instanceof SoftReference)) {
                        SoftReference softReference = (SoftReference) next;
                        if (softReference.get() instanceof com.byazt.ajn.st) {
                            softReference.get();
                        }
                    }
                }
            }
        });
    }
}
