package com.byazt.uz;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.iv.gu;
import com.byazt.iv.st;
import com.byazt.iv.uh;
import com.byazt.nt.PluginConstants;
import com.byazt.rf.k;
import com.byazt.xn.eb;
import java.io.IOException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 121, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements st.ix {
    public static HashMap<String, Long> eb = null;
    public static final String k = "com.byazt.uz.st";
    public static final HashSet re;
    public static volatile st st;
    public CopyOnWriteArrayList<JSONObject> ix = new CopyOnWriteArrayList<>();
    public com.byazt.iv.st l;

    static {
        String name = st.class.getName();
        eb = new HashMap<>();
        re = new HashSet(Arrays.asList("dalvik.system.VMStack.getThreadStackTrace", "java.lang.Thread.getStackTrace", name));
    }

    private st() {
        com.byazt.iv.st k2 = dm.iy().k();
        this.l = k2;
        if (k2 != null) {
            k2.l(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        CopyOnWriteArrayList<JSONObject> copyOnWriteArrayList = this.ix;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<JSONObject> it = this.ix.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stats_list", jSONArray);
        } catch (JSONException e) {
            ax.st(e);
        }
        this.ix.clear();
        String v = uh.v("/api/ad/union/sdk/callstack/batch/");
        gu guVar = new gu(eb.st().ix().re());
        guVar.st(v);
        guVar.l(jSONObject, "callstack");
        guVar.st(new com.byazt.ng.st() { // from class: com.byazt.uz.st.2
            @Override // com.byazt.ng.st
            public void st(k kVar, com.byazt.kf.ix ixVar) {
                if (ixVar != null) {
                    ax.st("CallChainStatistic", Boolean.valueOf(ixVar.lg()), ixVar.eb());
                } else {
                    ax.st("CallChainStatistic", "NetResponse is null");
                }
            }

            @Override // com.byazt.ng.st
            public void st(k kVar, IOException iOException) {
                ax.st("CallChainStatistic", iOException.getMessage());
            }
        });
    }

    public static st l() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.iv.st.ix
    public void st() {
    }

    @Override // com.byazt.iv.st.ix
    public void ix() {
        if (dm.iy().wy()) {
            return;
        }
        k();
    }

    public void st(int i, com.byazt.cy.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        st(i, ixVar.k());
    }

    private boolean st(Long l) {
        return !st(new Date(), new Date(l.longValue()));
    }

    private boolean st(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    private boolean st(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Long l = eb.get(str);
            if (l != null && l.longValue() != 0) {
                if (!st(l)) {
                    return false;
                }
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis > 0) {
                    eb.put(str, Long.valueOf(currentTimeMillis));
                }
            }
            return true;
        } catch (Throwable th) {
            ax.l("callstack error:" + th.getMessage());
            return true;
        }
    }

    public void st(final int i, final String str) {
        if (ix.st() && st(str)) {
            final StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            mi.st(new lg("callChainStatistic") { // from class: com.byazt.uz.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.ix.add(st.this.st(i, str, stackTrace));
                    if (st.this.ix.size() < 3) {
                        return;
                    }
                    try {
                        st.this.k();
                    } catch (OutOfMemoryError e) {
                        ax.st(e);
                    }
                }
            }, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject st(int i, String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rit", str);
            jSONObject.put("appid", dm.iy().i());
            jSONObject.put("app_version", uh.sl());
            jSONObject.put("ad_sdk_version", z.eb);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            jSONObject.put("adtype", i);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("callstack", st(obj));
            jSONObject.put("type", "callstack");
            jSONObject.put("device_info", com.byazt.eb.st.st(jf.getContext(), i));
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject;
    }

    private JSONArray st(Object obj) {
        JSONArray jSONArray = new JSONArray();
        if (obj == null) {
            return jSONArray;
        }
        for (StackTraceElement stackTraceElement : (StackTraceElement[]) obj) {
            if (stackTraceElement != null) {
                if (!re.contains(stackTraceElement.getClassName() + FileUtil.FILE_EXTENSION_SEPARATOR + stackTraceElement.getMethodName())) {
                    String className = stackTraceElement.getClassName();
                    if (className != null && className.startsWith("android.app")) {
                        break;
                    }
                    jSONArray.put(stackTraceElement.toString());
                } else {
                    continue;
                }
            }
        }
        return jSONArray;
    }
}
