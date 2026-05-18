package ms.bz.bd.c.Pgl;

import com.byazt.hd.ax;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.google.common.base.Ascii;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class t1 extends pblx {
    private SDKMonitor st;

    public class pgla implements SDKMonitor.IGetExtendParams {
        final /* synthetic */ String ix;
        final /* synthetic */ JSONObject st;

        public pgla(JSONObject jSONObject, String str) {
            this.st = jSONObject;
            this.ix = str;
        }
    }

    @Override // ms.bz.bd.c.Pgl.pblx
    public final void ix(long j, long j2, String str, String str2, int i) {
        SDKMonitor sDKMonitor = this.st;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorApiError(j, j2, str, (String) null, str2, i, (JSONObject) null);
    }

    @Override // ms.bz.bd.c.Pgl.pblx
    public final void st(long j, long j2, String str, String str2, int i) {
        SDKMonitor sDKMonitor = this.st;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorSLA(j, j2, str, (String) null, str2, i, (JSONObject) null);
    }

    @Override // ms.bz.bd.c.Pgl.pblx
    public final void st(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "666dd2", new byte[]{Ascii.DC4, 56, 68, 2, 95, 36, 39, 50, 113, 49, 41, 32, 105, Ascii.US, 92, 8, 52, Ascii.EM, 102, 51, 34, 38, 5, 3, 94, 55, 35, Ascii.RS, 100, 49, 41, 53, 72, Ascii.NAK, Ascii.ESC, 104, 120, 90, 39});
        if (this.st == null) {
            return;
        }
        try {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6fc593", new byte[]{52, 97, 2, 87, 15, 39, 48, 73, 51, 104, 34}), str);
            jSONObject4.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f76843", new byte[]{116, 52, 81, 73, 12, 43, 119, 15}), jSONObject);
            jSONObject4.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "5b8f2e", new byte[]{41, 101, 95, 0, 4, 113}), jSONObject2);
            jSONObject4.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e12643", new byte[]{120, 60, 70, 103, 19, 48, 116}), jSONObject3);
            ax.k((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "177c0d", new byte[]{13, 16, 112, 54, 60, 86, 17}), jSONObject4.toString());
        } catch (JSONException e) {
            ax.st(e);
        }
        if (jSONObject.length() > 0 || jSONObject2.length() > 0) {
            this.st.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ms.bz.bd.c.Pgl.pblx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean st(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.t1.st(java.lang.String):boolean");
    }
}
