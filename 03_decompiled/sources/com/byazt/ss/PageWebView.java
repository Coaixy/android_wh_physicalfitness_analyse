package com.byazt.ss;

import android.content.Context;
import android.util.SparseArray;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.hv.mp;
import com.byazt.hv.z;
import com.byazt.ii.eb;
import com.byazt.iv.j;
import com.byazt.iv.p;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.pq.dm;
import com.byazt.pvb.ax;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.zw;
import com.byazt.uq.ix;
import com.byazt.uq.k;
import com.byazt.uq.l;
import com.byazt.zc.re;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1210, 1807})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PageWebView extends FrameLayout implements eb {
    public static final SparseArray<WeakReference<DownloadListener>> st = new SparseArray<>();
    public mp eb;
    public SSWebView ix;
    public zw k;
    public Context l;
    public ax re;

    public PageWebView(@NonNull Context context) {
        super(context);
        this.l = context;
        SSWebView sSWebView = new SSWebView(context);
        this.ix = sSWebView;
        sSWebView.setMaterialMeta(j.st(this.k));
        addView(this.ix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(JSONObject jSONObject) {
        WeakReference<DownloadListener> weakReference;
        ix.st(this.l).st(false).ix(false).st(this.ix);
        SSWebView sSWebView = this.ix;
        if (sSWebView != null) {
            p.st(sSWebView, z.k, zw.k(this.k));
        }
        this.ix.setMixedContentMode(0);
        if (jSONObject == null || (weakReference = st.get(jSONObject.hashCode())) == null || weakReference.get() == null) {
            return;
        }
        this.ix.setDownloadListener(weakReference.get());
    }

    public void ix(final JSONObject jSONObject) {
        mi.st(new Runnable() { // from class: com.byazt.ss.PageWebView.1
            @Override // java.lang.Runnable
            public void run() {
                PageWebView.this.l(jSONObject);
            }
        });
    }

    public void setMeta(zw zwVar) {
        this.k = zwVar;
        SSWebView sSWebView = this.ix;
        if (sSWebView != null) {
            sSWebView.setMaterialMeta(j.st(zwVar));
        }
    }

    public void setUGenContext(ax axVar) {
        this.re = axVar;
    }

    @Override // com.byazt.ii.eb
    public void st(boolean z, JSONArray jSONArray) {
    }

    public static void st(JSONObject jSONObject, DownloadListener downloadListener) {
        if (downloadListener == null || jSONObject == null) {
            return;
        }
        st.put(jSONObject.hashCode(), new WeakReference<>(downloadListener));
    }

    public static void st(JSONObject jSONObject) {
        if (jSONObject != null) {
            st.remove(jSONObject.hashCode());
        }
    }

    public void st() {
        Map<String, Object> ix;
        if (this.ix == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.k);
        this.eb = new mp(this.l);
        ax axVar = this.re;
        if (axVar != null && (ix = axVar.ix()) != null && ix.containsKey("key_reward_page")) {
            Object obj = ix.get("key_reward_page");
            if (obj instanceof Map) {
                this.eb.st((Map<String, Object>) obj);
            }
        }
        this.eb.ix(this.ix).st(this.k).l(arrayList).ix(this.k.yj()).k(this.k.oe()).l(7).st(uh.ix(this.k)).eb(uh.q(this.k)).st(this.ix).st(true).ix(dm.st(this.k)).st((eb) this);
        this.ix.setWebViewClient(new k(this.l, this.eb, this.k.yj(), new re(this.k, this.ix), null));
        this.ix.setWebChromeClient(new l(this.eb));
    }

    public void st(String str) {
        SSWebView sSWebView = this.ix;
        if (sSWebView != null) {
            sSWebView.loadUrl(str);
        }
    }
}
