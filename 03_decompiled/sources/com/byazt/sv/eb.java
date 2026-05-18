package com.byazt.sv;

import com.byazt.sv.ix;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 1048, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements st {
    public final ConcurrentHashMap<Integer, st> st = new ConcurrentHashMap<>();

    public void ix() {
        if (this.st.isEmpty()) {
            return;
        }
        this.st.clear();
    }

    @Override // com.byazt.sv.st
    public void l(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, st>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, st> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new ix.st().st(next.getValue()).st("onDownloadFailed").st(j).ix(j2).ix(str).l(str2).st();
            }
        }
    }

    public void st(st stVar) {
        if (stVar != null) {
            this.st.put(Integer.valueOf(stVar.hashCode()), stVar);
        }
    }

    @Override // com.byazt.sv.st
    public void st() {
        Iterator<Map.Entry<Integer, st>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, st> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new ix.st().st(next.getValue()).st("onIdle").st();
            }
        }
    }

    @Override // com.byazt.sv.st
    public void ix(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, st>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, st> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new ix.st().st(next.getValue()).st("onDownloadPaused").st(j).ix(j2).ix(str).l(str2).st();
            }
        }
    }

    @Override // com.byazt.sv.st
    public void st(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, st>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, st> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new ix.st().st(next.getValue()).st("onDownloadActive").st(j).ix(j2).ix(str).l(str2).st();
            }
        }
    }

    @Override // com.byazt.sv.st
    public void st(String str, String str2) {
        Iterator<Map.Entry<Integer, st>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, st> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                next.getValue().st(str, str2);
                new ix.st().st(next.getValue()).st("onInstalled").ix(str).l(str2).st();
            }
        }
    }

    @Override // com.byazt.sv.st
    public void st(long j, String str, String str2) {
        Iterator<Map.Entry<Integer, st>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, st> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new ix.st().st(next.getValue()).st("onDownloadFinished").st(j).ix(str).l(str2).st();
            }
        }
    }
}
