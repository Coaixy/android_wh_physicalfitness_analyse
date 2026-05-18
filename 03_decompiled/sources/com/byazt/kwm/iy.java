package com.byazt.kwm;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.idst.nui.FileUtil;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, 1858, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy {
    public int dm;
    public final List<t> eb;
    public final String ix;
    public final boolean k;
    public final String l;
    public String lg;
    public final AtomicLong m;
    public boolean mi;
    public int re;
    public final String st;

    public iy(String str, boolean z) {
        this.eb = new ArrayList();
        this.m = new AtomicLong();
        this.st = str;
        this.k = z;
        this.ix = null;
        this.l = null;
    }

    private String eb() {
        if (this.lg == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.st);
            sb.append(BundleUtil.UNDERLINE_TAG);
            String str = this.ix;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append(BundleUtil.UNDERLINE_TAG);
            sb.append(this.k);
            this.lg = sb.toString();
        }
        return this.lg;
    }

    private String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            int lastIndexOf = str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR);
            if (lastIndexOf <= 0 || lastIndexOf >= str.length()) {
                return null;
            }
            return str.substring(0, lastIndexOf);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iy) {
            return eb().equals(((iy) obj).eb());
        }
        return false;
    }

    public int hashCode() {
        if (this.dm == 0) {
            this.dm = eb().hashCode();
        }
        return this.dm;
    }

    public synchronized void ix(t tVar) {
        try {
            this.eb.remove(tVar);
        } catch (Throwable unused) {
        }
    }

    public synchronized boolean k() {
        return this.mi;
    }

    public synchronized void l() {
        this.mi = false;
    }

    public String toString() {
        return "UrlRecord{url='" + this.st + "', ip='" + this.ix + "', ipFamily='" + this.l + "', isMainUrl=" + this.k + ", failedTimes=" + this.re + ", isCurrentFailed=" + this.mi + '}';
    }

    public synchronized void ix() {
        this.re++;
        this.mi = true;
    }

    public synchronized void st(t tVar) {
        this.eb.add(tVar);
    }

    public iy(String str, String str2) {
        this.eb = new ArrayList();
        this.m = new AtomicLong();
        this.st = str;
        this.k = false;
        this.ix = str2;
        this.l = st(str2);
    }

    public synchronized int st() {
        return this.eb.size();
    }

    public void st(long j) {
        this.m.addAndGet(j);
    }
}
