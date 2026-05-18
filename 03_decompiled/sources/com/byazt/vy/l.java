package com.byazt.vy;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.lkz.DownloadShortInfo;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadModel;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.LongSupplier;

@com.byazt.od.st(st = {0, 1, 778, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l extends com.byazt.ls.k implements DownloadStatusChangeListener, LongSupplier {
    public int mCurrentPercent;

    private void setCurrentPercent(int i) {
        this.mCurrentPercent = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00f2, code lost:
    
        return null;
     */
    @Override // com.byazt.ls.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T applyFunction(int r7, com.bykv.vk.openvk.api.proto.PluginValueSet r8, java.lang.Class<T> r9) {
        /*
            r6 = this;
            r9 = 0
            if (r8 != 0) goto L4
            return r9
        L4:
            int r0 = com.byazt.hv.z.k
            boolean r0 = com.byazt.th.k.st(r0)
            java.lang.Class<android.util.SparseArray> r1 = android.util.SparseArray.class
            if (r0 != 0) goto L1f
            r0 = -99999979(0xfffffffffa0a1f15, float:-1.7929185E35)
            java.lang.Object r8 = r8.objectValue(r0, r1)
            android.util.SparseArray r8 = (android.util.SparseArray) r8
            com.byazt.n.st r8 = com.byazt.n.st.st(r8)
            com.bykv.vk.openvk.api.proto.PluginValueSet r8 = r8.ix()
        L1f:
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            r2 = 223608(0x36978, float:3.13342E-40)
            r3 = 223607(0x36977, float:3.1334E-40)
            r4 = -999902(0xfffffffffff0be22, float:NaN)
            java.lang.Class<java.util.function.Function> r5 = java.util.function.Function.class
            switch(r7) {
                case 223600: goto Lef;
                case 223601: goto Lc9;
                case 223602: goto La5;
                case 223603: goto L81;
                case 223604: goto L67;
                case 223605: goto L4c;
                case 223606: goto L31;
                default: goto L2f;
            }
        L2f:
            goto Lf2
        L31:
            if (r8 == 0) goto Lf2
            java.lang.Object r7 = r8.objectValue(r4, r1)
            android.util.SparseArray r7 = (android.util.SparseArray) r7
            com.byazt.n.st r7 = com.byazt.n.st.st(r7)
            com.bykv.vk.openvk.api.proto.PluginValueSet r7 = r7.ix()
            java.lang.Object r7 = r7.objectValue(r3, r5)
            java.util.function.Function r7 = (java.util.function.Function) r7
            r6.onDownloadFinished(r7)
            goto Lf2
        L4c:
            if (r8 == 0) goto Lf2
            java.lang.Object r7 = r8.objectValue(r4, r1)
            android.util.SparseArray r7 = (android.util.SparseArray) r7
            com.byazt.n.st r7 = com.byazt.n.st.st(r7)
            com.bykv.vk.openvk.api.proto.PluginValueSet r7 = r7.ix()
            java.lang.Object r7 = r7.objectValue(r3, r5)
            java.util.function.Function r7 = (java.util.function.Function) r7
            r6.onInstalled(r7)
            goto Lf2
        L67:
            if (r8 == 0) goto Lf2
            java.lang.Object r7 = r8.objectValue(r4, r1)
            android.util.SparseArray r7 = (android.util.SparseArray) r7
            com.byazt.n.st r7 = com.byazt.n.st.st(r7)
            com.bykv.vk.openvk.api.proto.PluginValueSet r7 = r7.ix()
            java.lang.Object r7 = r7.objectValue(r3, r5)
            java.util.function.Function r7 = (java.util.function.Function) r7
            r6.onDownloadFailed(r7)
            goto Lf2
        L81:
            if (r8 == 0) goto Lf2
            java.lang.Object r7 = r8.objectValue(r4, r1)
            android.util.SparseArray r7 = (android.util.SparseArray) r7
            com.byazt.n.st r7 = com.byazt.n.st.st(r7)
            com.bykv.vk.openvk.api.proto.PluginValueSet r7 = r7.ix()
            java.lang.Object r8 = r7.objectValue(r3, r5)
            java.util.function.Function r8 = (java.util.function.Function) r8
            java.lang.Object r7 = r7.objectValue(r2, r0)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r6.onDownloadPaused(r8, r7)
            goto Lf2
        La5:
            if (r8 == 0) goto Lf2
            java.lang.Object r7 = r8.objectValue(r4, r1)
            android.util.SparseArray r7 = (android.util.SparseArray) r7
            com.byazt.n.st r7 = com.byazt.n.st.st(r7)
            com.bykv.vk.openvk.api.proto.PluginValueSet r7 = r7.ix()
            java.lang.Object r8 = r7.objectValue(r3, r5)
            java.util.function.Function r8 = (java.util.function.Function) r8
            java.lang.Object r7 = r7.objectValue(r2, r0)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r6.onDownloadActive(r8, r7)
            goto Lf2
        Lc9:
            if (r8 == 0) goto Lf2
            java.lang.Object r7 = r8.objectValue(r4, r1)
            android.util.SparseArray r7 = (android.util.SparseArray) r7
            com.byazt.n.st r7 = com.byazt.n.st.st(r7)
            com.bykv.vk.openvk.api.proto.PluginValueSet r7 = r7.ix()
            r8 = 223201(0x367e1, float:3.12771E-40)
            java.lang.Object r8 = r7.objectValue(r8, r5)
            java.util.function.Function r8 = (java.util.function.Function) r8
            r0 = 223203(0x367e3, float:3.12774E-40)
            java.lang.Object r7 = r7.objectValue(r0, r5)
            java.util.function.Function r7 = (java.util.function.Function) r7
            r6.onDownloadStart(r8, r7)
            goto Lf2
        Lef:
            r6.onIdle()
        Lf2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.vy.l.applyFunction(int, com.bykv.vk.openvk.api.proto.PluginValueSet, java.lang.Class):java.lang.Object");
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public int getCurrentPercent() {
        return this.mCurrentPercent;
    }

    public abstract void onDownloadActive(long j, long j2, String str);

    @Override // com.byazt.qjk.DownloadStatusChangeListener
    public void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        if (downloadShortInfo == null) {
            return;
        }
        setCurrentPercent(i);
        onDownloadActive(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, downloadShortInfo.fileName);
    }

    public abstract void onDownloadFailed(long j, long j2, String str);

    @Override // com.byazt.qjk.DownloadStatusChangeListener
    public void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return;
        }
        onDownloadFailed(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, downloadShortInfo.fileName);
    }

    public abstract void onDownloadFinished(long j, long j2, String str);

    @Override // com.byazt.qjk.DownloadStatusChangeListener
    public void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return;
        }
        onDownloadFinished(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, downloadShortInfo.fileName);
    }

    public abstract void onDownloadPaused(long j, long j2, String str);

    @Override // com.byazt.qjk.DownloadStatusChangeListener
    public void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        if (downloadShortInfo == null) {
            return;
        }
        setCurrentPercent(i);
        onDownloadPaused(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, downloadShortInfo.fileName);
    }

    public abstract void onDownloadStart();

    @Override // com.byazt.qjk.DownloadStatusChangeListener
    public void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        if (downloadModel == null) {
            return;
        }
        setCurrentPercent(0);
        onDownloadStart();
    }

    public abstract void onInstalled(long j, long j2, String str);

    @Override // com.byazt.qjk.DownloadStatusChangeListener
    public void onInstalled(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return;
        }
        setCurrentPercent(100);
        String str = downloadShortInfo.fileName;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        onInstalled(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, str);
    }

    private void onDownloadFailed(Function<SparseArray<Object>, Object> function) {
        PluginValueSet ix;
        if (function == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return;
        }
        onDownloadFailed(ix.longValue(223704), ix.longValue(223705), ix.stringValue(223706));
    }

    private void onDownloadFinished(Function<SparseArray<Object>, Object> function) {
        PluginValueSet ix;
        if (function == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return;
        }
        onDownloadFinished(ix.longValue(223704), ix.longValue(223705), ix.stringValue(223706));
    }

    private void onDownloadActive(Function<SparseArray<Object>, Object> function, int i) {
        PluginValueSet ix;
        if (function == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return;
        }
        onDownloadActive(ix.longValue(223704), ix.longValue(223705), ix.stringValue(223706));
    }

    private void onDownloadPaused(Function<SparseArray<Object>, Object> function, int i) {
        PluginValueSet ix;
        if (function == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return;
        }
        onDownloadPaused(ix.longValue(223704), ix.longValue(223705), ix.stringValue(223706));
    }

    private void onDownloadStart(Function<SparseArray<Object>, Object> function, Function<SparseArray<Object>, Object> function2) {
        if (function == null || com.byazt.kz.l.ix(function) == null) {
            return;
        }
        onDownloadStart();
    }

    private void onInstalled(Function<SparseArray<Object>, Object> function) {
        PluginValueSet ix;
        if (function == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return;
        }
        long longValue = ix.longValue(223704);
        long longValue2 = ix.longValue(223705);
        String stringValue = ix.stringValue(223706);
        if (stringValue == null) {
            stringValue = "";
        }
        onInstalled(longValue, longValue2, stringValue);
    }
}
