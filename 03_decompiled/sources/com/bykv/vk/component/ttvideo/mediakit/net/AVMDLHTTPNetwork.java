package com.bykv.vk.component.ttvideo.mediakit.net;

import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.ek;
import com.byazt.lx.ix;
import com.byazt.lx.iy;
import com.byazt.lx.l;
import com.byazt.lx.m;
import com.byazt.lx.sl;
import com.bykv.vk.component.ttvideo.mediakit.net.AVMDLNetClient;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AVMDLHTTPNetwork extends AVMDLNetClient {
    private static final int HTTP_TIME_OUT = 10;
    public static final m JSON = m.st("application/json");
    private static sl mClient;
    private ix mCall;

    @Override // com.bykv.vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void cancel() {
        ix ixVar = this.mCall;
        if (ixVar == null || ixVar.k()) {
            return;
        }
        this.mCall.l();
    }

    @Override // com.bykv.vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            try {
                if (mClient == null) {
                    sl.st ix = new sl().ix();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    mClient = ix.st(10L, timeUnit).l(10L, timeUnit).ix(10L, timeUnit).st();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ax.st st = new ax.st().st(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                st.st(str2, map.get(str2));
            }
        }
        ix st2 = mClient.st(st.ix());
        this.mCall = st2;
        st2.st(new l() { // from class: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLHTTPNetwork.1
            @Override // com.byazt.lx.l
            public void onFailure(ix ixVar, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // com.byazt.lx.l
            public void onResponse(ix ixVar, e eVar) {
                iy iyVar;
                Throwable th2;
                JSONObject jSONObject;
                try {
                    iyVar = eVar.re();
                    try {
                        try {
                            jSONObject = new JSONObject(iyVar.ix());
                            e = null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (iyVar != null) {
                                try {
                                    iyVar.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th2;
                        }
                    } catch (Exception e) {
                        e = e;
                        com.byazt.hd.ax.st(e);
                        jSONObject = null;
                    }
                    if (e == null && !eVar.k()) {
                        e = new Exception("http fail");
                        eVar.l();
                    }
                    if (iyVar != null) {
                        try {
                            iyVar.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (e == null) {
                        completionListener.onCompletion(jSONObject, null);
                    } else {
                        completionListener.onCompletion(jSONObject, new Error(0, null, null, e.toString()));
                    }
                } catch (Throwable th4) {
                    iyVar = null;
                    th2 = th4;
                }
            }
        });
    }

    @Override // com.bykv.vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            try {
                if (mClient == null) {
                    sl.st ix = new sl().ix();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    mClient = ix.st(10L, timeUnit).l(10L, timeUnit).ix(10L, timeUnit).st();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ax.st st = new ax.st().st(str);
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                st.ix(str2, map.get(str2));
            }
        }
        if (i == 1) {
            st.st(ek.st(JSON, String.valueOf(jSONObject)));
        }
        ix st2 = mClient.st(st.ix());
        this.mCall = st2;
        st2.st(new l() { // from class: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLHTTPNetwork.2
            @Override // com.byazt.lx.l
            public void onFailure(ix ixVar, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // com.byazt.lx.l
            public void onResponse(ix ixVar, e eVar) throws IOException {
                iy iyVar;
                Throwable th2;
                String obj;
                JSONObject jSONObject2;
                try {
                    iyVar = eVar.re();
                    try {
                        try {
                            jSONObject2 = new JSONObject(iyVar.ix());
                            obj = null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (iyVar != null) {
                                try {
                                    iyVar.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th2;
                        }
                    } catch (Exception e) {
                        obj = e.toString();
                        com.byazt.hd.ax.st(e);
                        jSONObject2 = null;
                    }
                    if (!eVar.k()) {
                        obj = eVar.eb();
                        eVar.l();
                    }
                    if (iyVar != null) {
                        try {
                            iyVar.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (obj == null) {
                        completionListener.onCompletion(jSONObject2, null);
                    } else {
                        completionListener.onCompletion(jSONObject2, new Error(0, null, null, obj));
                    }
                } catch (Throwable th4) {
                    iyVar = null;
                    th2 = th4;
                }
            }
        });
    }
}
