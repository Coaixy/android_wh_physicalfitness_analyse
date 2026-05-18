package com.byazt.nt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.nt.dm;
import com.byazt.nt.lg;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.huawei.hms.ads.dynamicloader.b;
import java.io.File;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1028, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static final String ix;

    @SuppressLint({"StaticFieldLeak"})
    public static volatile l l;
    public static final String st;
    public final Function<SparseArray<Object>, Object> eb = new lg.l();
    public final Context k;
    public volatile boolean mi;
    public dm.st re;

    static {
        StringBuilder sb = new StringBuilder();
        String str = File.separator;
        sb.append(str);
        sb.append("next");
        st = sb.toString();
        ix = str + "tmp";
    }

    private l(Context context) {
        this.k = context;
    }

    private File ix() {
        return new File(st(), ix);
    }

    private File l() {
        return new File(st(), st);
    }

    public static l st(Context context) {
        if (l == null) {
            synchronized (l.class) {
                try {
                    if (l == null) {
                        l = new l(context);
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public void st(List<dm.st> list) {
        if (list == null || list.isEmpty()) {
            eb.st("plugin_download", "plugin is empty");
            return;
        }
        dm.st stVar = list.get(0);
        this.re = stVar;
        if (TextUtils.isEmpty(stVar.l)) {
            return;
        }
        String str = this.re.st + "-" + this.re.ix + "-" + this.re.re + "-" + this.re.mi + b.b;
        File l2 = l();
        File file = new File(l2, str);
        if (file.exists()) {
            eb.st("plugin_download", "plugin file already exists");
            com.byazt.ip.re.ix("FileDownloadTask", "Plugin file already exists.");
            this.re.lg = file.getAbsolutePath();
            dm.st stVar2 = this.re;
            stVar2.m = stVar2.ix < 7421;
            st(true, stVar2.st, stVar2.toString());
            return;
        }
        File ix2 = ix();
        if (!l2.exists()) {
            l2.mkdirs();
        }
        if (!ix2.exists()) {
            ix2.mkdirs();
        }
        st(this.re.l, l2.getAbsolutePath(), ix2.getAbsolutePath(), str);
    }

    private void st(String str, String str2, String str3, String str4) {
        if (this.mi) {
            com.byazt.ip.re.ix("FileDownloadTask", "Downloading...");
            return;
        }
        this.mi = true;
        try {
            File file = new File(str2 + "/" + str4);
            if (file.exists()) {
                file.delete();
            }
            com.byazt.tq.l.st().st(str, str2, str4, new EventListener() { // from class: com.byazt.nt.l.1
                @Override // com.bykv.vk.openvk.api.proto.EventListener
                public ValueSet onEvent(int i, Result result) {
                    l.this.mi = false;
                    if (i != 0) {
                        String message = result.message();
                        eb.st("plugin_download", "download failed: ".concat(String.valueOf(message)));
                        com.byazt.ip.re.eb("FileDownloadTask", "Download failed. ".concat(String.valueOf(message)));
                        l lVar = l.this;
                        lVar.st(false, lVar.re.st, l.this.re.toString());
                        return null;
                    }
                    eb.st("plugin_download", "download success");
                    l.this.re.lg = result.message();
                    com.byazt.ip.re.ix("FileDownloadTask", "Download end." + l.this.re.lg);
                    l.this.re.m = l.this.re.ix < 7421;
                    l lVar2 = l.this;
                    lVar2.st(true, lVar2.re.st, l.this.re.toString());
                    return null;
                }
            });
            eb.st("plugin_download", "start download");
            com.byazt.ip.re.ix("FileDownloadTask", "Download start.");
        } catch (Throwable th) {
            eb.st("plugin_download", "download error: ".concat(String.valueOf(th)));
            com.byazt.ip.re.eb("FileDownloadTask", "Download file error: ".concat(String.valueOf(th)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(boolean z, String str, String str2) {
        ValueSet ix2 = com.byazt.n.l.st().st(-999900, z ? 0 : 1004).st(-999903, z).st(-999902, com.byazt.n.l.st().st(2, str2).st(3, str).ix().sparseArray()).ix();
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 1);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(-99999979, ix2.sparseArray());
        this.eb.apply(sparseArray);
    }

    private File st() {
        return ix.st(this.k, "tt_pangle_bykv_file", 0);
    }
}
