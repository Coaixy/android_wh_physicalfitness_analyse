package com.byazt.nwc;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 1670, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static volatile k st;
    public long ix = 0;
    public ConcurrentHashMap<String, eb> l = new ConcurrentHashMap<>();
    public HashMap<String, Integer> k = new HashMap<>();
    public List<String> eb = new CopyOnWriteArrayList();

    public static k st() {
        if (st == null) {
            synchronized (k.class) {
                try {
                    if (st == null) {
                        st = new k();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public long ix() {
        return this.ix;
    }

    public void l() {
        this.ix = System.currentTimeMillis();
    }

    public int ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (this.k == null) {
            this.k = new HashMap<>();
        }
        if (this.k.containsKey(str)) {
            return this.k.get(str).intValue();
        }
        return 0;
    }

    public void st(String str, eb ebVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.l.put(str, ebVar);
    }

    public void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.l.remove(str);
    }

    @WorkerThread
    public static void st(com.byazt.js.ix ixVar) {
        DownloadInfo downloadInfo;
        if (ixVar == null || ixVar.ix() <= 0 || (downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(ixVar.q())) == null) {
            return;
        }
        st(downloadInfo);
    }

    @WorkerThread
    public static void st(DownloadInfo downloadInfo) {
        if (downloadInfo == null || com.byazt.ytr.st.st(downloadInfo.getId()).st("delete_file_after_install", 0) == 0) {
            return;
        }
        try {
            String str = downloadInfo.getSavePath() + File.separator + downloadInfo.getName();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = new File(str);
            if (file.isFile() && file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
