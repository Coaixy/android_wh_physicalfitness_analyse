package com.huawei.openalliance.ad.download;

import android.content.Context;
import com.huawei.hms.ads.fh;
import com.huawei.openalliance.ad.download.DownloadTask;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b<T extends DownloadTask> {
    private static final String Z = "DownloadManager";
    protected Context Code;
    protected c<T> I;
    protected DownloadListener<T> V;

    public b(Context context) {
        this.Code = context.getApplicationContext();
    }

    public T Code(String str) {
        return this.I.Code(str);
    }

    public boolean I(T t) {
        if (t == null) {
            return false;
        }
        boolean V = this.I.V(t);
        fh.V(Z, "removeTask, succ:" + V);
        if (!V) {
            return true;
        }
        Z(t);
        return true;
    }

    public void V() {
        fh.V(Z, "cancelAllDownload");
        Iterator<T> it = this.I.Code().iterator();
        while (it.hasNext()) {
            Z(it.next());
        }
        this.I.V();
    }

    public void Z(T t) {
        if (t == null) {
            return;
        }
        if (fh.Code()) {
            fh.Code(Z, "onDownloadDeleted, taskId:%s", t.F());
        }
        DownloadListener<T> downloadListener = this.V;
        if (downloadListener != null) {
            downloadListener.onDownloadDeleted(t);
        }
    }

    public void Code() {
        if (this.I == null) {
            this.I = new c<>();
        }
    }

    public void V(T t) {
        if (t == null) {
            return;
        }
        fh.V(Z, "deleteTask, succ:%s, taskId:%s", Boolean.valueOf(this.I.V(t)), t.F());
    }

    public void Code(DownloadListener<T> downloadListener) {
        this.V = downloadListener;
    }

    public void Code(T t) {
        this.I.Code((c<T>) t);
        if (fh.Code()) {
            fh.Code(Z, "addTask, task:%s, priority:%s", t.F(), Integer.valueOf(t.C()));
        }
    }
}
