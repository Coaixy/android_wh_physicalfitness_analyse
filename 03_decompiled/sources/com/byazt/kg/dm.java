package com.byazt.kg;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.byazt.hd.ax;
import com.byazt.pw.BaseConstants;
import com.hihonor.adsdk.base.g.j.e.a;
import com.hjq.permissions.Permission;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.x;
import com.tencent.smtt.sdk.TbsListener;
import com.yfanads.android.libs.net.UrlHttpUtil;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 152, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {

    /* renamed from: a, reason: collision with root package name */
    public int f3796a;
    public long aa;
    public long ab;
    public int an;
    public int au;
    public Runnable ax;
    public int b;
    public long by;
    public boolean c;
    public String ca;
    public boolean ce;
    public String co;
    public int d;
    public final Handler dm;
    public int ds;
    public float dv;
    public String dw;
    public boolean e;
    public final String eb;
    public int eg;
    public ix ek;
    public String el;
    public boolean er;
    public String eu;
    public int ez;
    public boolean f;
    public int fi;
    public boolean fq;
    public String g;
    public com.byazt.kg.st gh;
    public long gi;
    public String gu;
    public boolean gv;
    public int h;
    public String hb;
    public List<JSONObject> hp;
    public String hu;
    public boolean i;
    public int id;
    public final String ix;
    public boolean iy;
    public long j;
    public int ja;
    public String jf;
    public l jn;
    public boolean jr;
    public boolean jz;
    public final String k;
    public final String l;
    public Runnable lg;
    public int lk;
    public Runnable m;
    public final String mi;
    public int mj;
    public long mp;
    public JSONObject n;
    public JSONObject nb;
    public int nh;
    public String nx;
    public long o;
    public String oc;
    public float od;
    public int oj;
    public int or;
    public boolean ow;
    public int oy;
    public boolean p;
    public String pr;
    public int px;
    public Set<String> q;
    public long qj;
    public float qk;
    public st qm;
    public final String re;
    public String rh;
    public int rt;
    public String s;
    public String sj;
    public final Handler sl;
    public boolean sp;
    public final String st;
    public Runnable t;
    public int tf;
    public ViewTreeObserver.OnGlobalLayoutListener tk;
    public String tp;
    public int u;
    public String uh;
    public re uj;
    public long ut;
    public Runnable v;
    public long vr;
    public WeakReference<View> vu;
    public Context vz;
    public JSONObject w;
    public String wd;
    public com.byazt.pn.l wg;
    public int ws;
    public long wy;
    public boolean x;
    public boolean xb;
    public long y;
    public Map<String, String> yi;
    public long yq;
    public int yx;
    public int z;
    public JSONObject zh;
    public int zr;
    public String zw;

    public enum st {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private dm(Context context, com.byazt.pn.l lVar, l lVar2, com.byazt.kg.st stVar, st stVar2, boolean z) {
        this.re = "playable_stuck_check_ping";
        this.mi = "playable_apply_media_permission_callback";
        this.dm = new Handler(Looper.getMainLooper());
        this.sl = new Handler(Looper.getMainLooper());
        this.e = true;
        this.iy = true;
        this.f = true;
        this.st = "PL_sdk_playable_global_viewable";
        this.ix = "PL_sdk_page_screen_blank";
        this.l = "PL_sdk_playable_destroy_analyze_summary";
        this.k = "PL_sdk_playable_hardware_dialog_cancel";
        this.eb = "PL_sdk_playable_hardware_dialog_setting";
        this.q = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.g = null;
        this.jf = "embeded_ad";
        this.i = true;
        this.p = true;
        this.x = true;
        this.c = false;
        this.dw = "";
        this.gi = 10L;
        this.qj = 10L;
        this.z = 700;
        this.ab = 0L;
        this.wy = 0L;
        this.mp = -1L;
        this.y = -1L;
        this.vr = -1L;
        this.ut = -1L;
        this.by = -1L;
        this.j = -1L;
        this.yq = -1L;
        this.uh = "";
        this.tp = "";
        this.zw = "";
        this.gu = "";
        this.rt = 0;
        this.oj = 0;
        this.jz = false;
        this.b = 0;
        this.f3796a = -1;
        this.ja = 0;
        this.an = 0;
        this.nh = 0;
        this.s = null;
        this.sp = false;
        this.px = 0;
        this.au = 0;
        this.ds = 0;
        this.d = 0;
        this.o = 0L;
        this.aa = 0L;
        this.tf = -2;
        this.oy = 0;
        this.ez = 0;
        this.id = 0;
        this.w = new JSONObject();
        this.yi = new HashMap();
        this.zh = new JSONObject();
        this.hu = "";
        this.dv = 0.0f;
        this.od = 0.0f;
        this.er = false;
        this.ce = false;
        this.jr = false;
        this.hp = new ArrayList();
        this.tk = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.kg.dm.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) dm.this.vu.get();
                    if (view == null) {
                        return;
                    }
                    dm.this.ix(view);
                } catch (Throwable th) {
                    mi.st("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.tf = 0;
        this.qm = stVar2;
        this.wg = lVar;
        lg.st(lVar);
        if (!z) {
            st(lVar.getView());
        }
        st(context, lVar2, stVar);
    }

    private void by() {
        String str;
        if (this.zh == null || (str = this.co) == null || str.contains("/cid_")) {
            return;
        }
        String optString = this.zh.optString(ba.D);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        String host = Uri.parse(this.co).getHost();
        if (TextUtils.isEmpty(host)) {
            this.co += "/cid_" + optString;
            return;
        }
        this.co = this.co.replace(host, host + "/cid_" + optString);
    }

    private void j() {
        Runnable runnable;
        Runnable runnable2;
        this.ek.st(System.currentTimeMillis());
        Handler handler = this.sl;
        if (handler != null) {
            int i = this.tf;
            if (i == 0 && (runnable2 = this.t) != null) {
                handler.post(runnable2);
            } else if ((i == 1 || i == 2) && (runnable = this.ax) != null) {
                handler.post(runnable);
            }
            this.ek.st(500);
        }
    }

    public static /* synthetic */ int sl(dm dmVar) {
        int i = dmVar.rt;
        dmVar.rt = i + 1;
        return i;
    }

    public static /* synthetic */ int t(dm dmVar) {
        int i = dmVar.oj;
        dmVar.oj = i + 1;
        return i;
    }

    private void ut() {
        this.ek = new ix(this, this.z);
        this.lg = new Runnable() { // from class: com.byazt.kg.dm.3
            @Override // java.lang.Runnable
            public void run() {
                if (dm.this.p) {
                    dm.this.p = false;
                    dm.this.dm.removeCallbacks(dm.this.m);
                    dm.this.st(2, "容器加载超时");
                }
            }
        };
        this.m = new Runnable() { // from class: com.byazt.kg.dm.4
            @Override // java.lang.Runnable
            public void run() {
                if (dm.this.p) {
                    dm.this.p = false;
                    dm.this.dm.removeCallbacks(dm.this.lg);
                    dm.this.st(3, "JSSDK加载超时");
                }
            }
        };
        this.t = new Runnable() { // from class: com.byazt.kg.dm.5
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (dm.this.wg != null) {
                    dm.this.wg.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.byazt.kg.dm.5.1
                        @Override // android.webkit.ValueCallback
                        /* renamed from: st, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            if (dm.this.ek != null) {
                                dm.this.ek.st(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (dm.this.sl != null) {
                    dm.this.sl.postDelayed(this, 500L);
                }
            }
        };
        this.ax = new Runnable() { // from class: com.byazt.kg.dm.6
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                dm.this.st("playable_stuck_check_ping", new JSONObject());
                if (dm.this.sl != null) {
                    dm.this.sl.postDelayed(this, 500L);
                }
            }
        };
        this.v = new Runnable() { // from class: com.byazt.kg.dm.7
            @Override // java.lang.Runnable
            public void run() {
                if (dm.this.aa <= 0) {
                    dm.this.ix(1, "点击热区卡死");
                } else {
                    if (dm.this.aa - dm.this.o > dm.this.z) {
                        dm.this.ix(1, "点击热区卡死");
                        return;
                    }
                    dm.this.ab();
                    dm.this.o = 0L;
                    dm.this.aa = 0L;
                }
            }
        };
    }

    public void ab() {
        if (this.x) {
            this.j = System.currentTimeMillis();
            if (this.qm == st.FEED_AWEME) {
                if (this.gv && this.oy == 3) {
                    ix ixVar = this.ek;
                    if (ixVar != null && ixVar.ix()) {
                        j();
                        return;
                    } else {
                        if (this.ek == null) {
                            this.ek = new ix(this, this.z);
                            j();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.gv && this.oy == 2) {
                ix ixVar2 = this.ek;
                if (ixVar2 != null && ixVar2.ix()) {
                    j();
                } else if (this.ek == null) {
                    this.ek = new ix(this, this.z);
                    j();
                }
            }
        }
    }

    public JSONObject ax() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.qm.ordinal());
            jSONObject.put("safe_area_top_height", this.dv);
            jSONObject.put("safe_area_bottom_height", this.od);
            jSONObject.put("playable_enter_from", this.an);
            jSONObject.put("playable_retry_count", this.ja);
            jSONObject.put("playable_card_session", this.uh);
            jSONObject.put("playable_video_session", this.tp);
            jSONObject.put("playable_network_type", e());
            jSONObject.put("aweme_id", this.gu);
            return jSONObject;
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    public void c() {
        if (this.gh != null) {
            st stVar = st.FEED_AWEME;
        }
    }

    public void dw() {
        if (this.gh != null) {
            st stVar = st.FEED_AWEME;
        }
    }

    public String e() {
        com.byazt.kg.st stVar;
        if (TextUtils.isEmpty(this.zw) && (stVar = this.gh) != null) {
            this.zw = stVar.k().toString();
        }
        return this.zw;
    }

    public Intent ek() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File st2 = eb.st();
        if (st2 == null) {
            return null;
        }
        intent.putExtra("output", FileProvider.getUriForFile(this.vz, this.vz.getPackageName() + ".playable.fileProvider", st2));
        return intent;
    }

    public JSONObject f() {
        if (this.w.isNull("width")) {
            View view = this.vu.get();
            if (view == null) {
                return this.w;
            }
            ix(view);
        }
        return this.w;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.qk);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.eg);
            jSONObject2.put("height", this.ws);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.lk);
            jSONObject3.put("y", this.mj);
            jSONObject3.put("width", this.or);
            jSONObject3.put("height", this.zr);
            jSONObject.put("webview", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.yx);
            jSONObject4.put("y", this.u);
            jSONObject4.put("width", this.h);
            jSONObject4.put("height", this.fi);
            jSONObject.put("visible", jSONObject4);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "getViewport error", th);
        }
        return jSONObject;
    }

    public Context getContext() {
        return this.vz;
    }

    public void gi() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.by > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.by);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.vr > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.vr);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            l("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void i() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.by > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.by);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.vr > 0) {
                long currentTimeMillis = System.currentTimeMillis() - this.vr;
                this.yq = currentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", currentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            l("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public com.byazt.kg.st iy() {
        return this.gh;
    }

    public void jf() {
        com.byazt.kg.st stVar = this.gh;
        if (stVar != null) {
            stVar.st();
        }
    }

    public void mp() {
        this.ez = 0;
        this.id = 0;
        this.qk = 0.0f;
        this.eg = 0;
        this.ws = 0;
        this.mj = 0;
        this.lk = 0;
        this.or = 0;
        this.zr = 0;
        this.u = 0;
        this.yx = 0;
        this.h = 0;
        this.fi = 0;
    }

    public void p() {
        this.f3796a = 2;
    }

    public JSONObject q() {
        return this.zh;
    }

    public void qj() {
        ix ixVar;
        this.aa = System.currentTimeMillis();
        int i = this.tf;
        if ((i == 1 || i == 2) && (ixVar = this.ek) != null) {
            ixVar.st(System.currentTimeMillis());
        }
    }

    public String vr() {
        return "function playable_callJS(){return \"Android调用了JS的callJS方法\";}";
    }

    public void wy() {
        try {
            ix ixVar = this.ek;
            if (ixVar != null) {
                ixVar.st();
            }
            Handler handler = this.sl;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused) {
        }
    }

    public void x() {
        this.sp = true;
    }

    public void y() {
        if (this.jr) {
            return;
        }
        this.jr = true;
        this.wy = 0L;
        this.iy = true;
        mp();
        try {
            View view = this.vu.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.tk);
            }
        } catch (Throwable unused) {
        }
        try {
            this.uj.ix();
        } catch (Throwable unused2) {
        }
        try {
            ix ixVar = this.ek;
            if (ixVar != null) {
                ixVar.st();
                this.ek = null;
            }
            Handler handler = this.sl;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (!TextUtils.isEmpty(this.co)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.rt);
                jSONObject.put("playable_hit_times", this.oj);
                int i = this.rt;
                if (i > 0) {
                    jSONObject.put("playable_hit_ratio", this.oj / (i * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                l("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (!TextUtils.isEmpty(this.co)) {
                if (this.mp != -1) {
                    this.ab += System.currentTimeMillis() - this.mp;
                    this.mp = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.ab);
                l("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused5) {
        }
        this.dm.removeCallbacks(this.lg);
        this.dm.removeCallbacks(this.m);
        this.dm.removeCallbacksAndMessages(null);
    }

    public void z() {
        this.dm.removeCallbacks(this.lg);
        this.dm.removeCallbacks(this.m);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.vr > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.vr);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            l("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    private boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    public boolean dm() {
        return this.gv;
    }

    public String eb() {
        return this.rh;
    }

    public String k() {
        return this.el;
    }

    public String l() {
        return this.ca;
    }

    public JSONObject lg() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.ow);
            return jSONObject;
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    public boolean mi() {
        return this.xb;
    }

    public String re() {
        return this.pr;
    }

    public JSONObject sl() {
        try {
            boolean st2 = eb.st(this.vz, Permission.CAMERA);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", st2);
            return jSONObject;
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public JSONObject t() {
        boolean st2;
        boolean st3;
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 33) {
                st2 = eb.st(this.vz, Permission.READ_MEDIA_IMAGES);
                st3 = true;
            } else {
                st2 = eb.st(this.vz, "android.permission.READ_EXTERNAL_STORAGE");
                st3 = eb.st(this.vz, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", st2);
            jSONObject.put("isHasWrite", st3);
            if (!st2 || !st3) {
                z = false;
            }
            jSONObject.put("result", z);
            return jSONObject;
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public JSONObject v() {
        try {
            boolean st2 = eb.st(this.vz, Permission.RECORD_AUDIO);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", st2);
            return jSONObject;
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.ez == view.getWidth() && this.id == view.getHeight()) {
                return;
            }
            this.ez = view.getWidth();
            this.id = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.ez);
            jSONObject.put("height", this.id);
            st("resize", jSONObject);
            this.w = jSONObject;
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    public void dm(JSONObject jSONObject) {
        ix(2, jSONObject != null ? jSONObject.optString(a.hnadst, "素材直接调用端上异常兜底蒙层") : "素材直接调用端上异常兜底蒙层");
    }

    public dm eb(JSONObject jSONObject) {
        this.zh = jSONObject;
        return this;
    }

    public dm k(String str) {
        this.pr = str;
        return this;
    }

    public dm l(String str) {
        this.rh = str;
        return this;
    }

    public Set<String> m() {
        Set<String> st2 = this.uj.st();
        Set<String> set = this.q;
        if (set == null || set.size() <= 0) {
            return st2;
        }
        HashSet hashSet = new HashSet();
        for (String str : st2) {
            if (!this.q.contains(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public void mi(JSONObject jSONObject) {
        this.n = jSONObject;
        this.nh++;
        wy();
        this.dm.removeCallbacks(this.v);
        if (this.x) {
            this.j = System.currentTimeMillis();
            this.o = System.currentTimeMillis();
            this.aa = 0L;
            int i = this.tf;
            if (i == 0) {
                com.byazt.pn.l lVar = this.wg;
                if (lVar != null) {
                    lVar.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.byazt.kg.dm.8
                        @Override // android.webkit.ValueCallback
                        /* renamed from: st, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            dm.this.aa = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i == 1 || i == 2) {
                st("playable_stuck_check_ping", new JSONObject());
            }
            this.dm.postDelayed(this.v, this.z);
        }
    }

    public void re(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.s = jSONObject.optString("section");
        }
    }

    public dm eb(String str) {
        Uri parse;
        String scheme;
        int indexOf;
        String decode;
        this.hu = str;
        try {
            parse = Uri.parse(str);
            scheme = parse.getScheme();
        } catch (Throwable unused) {
        }
        if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
            String host = parse.getHost();
            if (!"webview".equalsIgnoreCase(host) && (host == null || !host.contains("webview"))) {
                if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                    if (this.tf == -1) {
                        ix(2);
                    } else {
                        ix(1);
                    }
                }
                this.co = str;
                return this;
            }
            ix(0);
            String queryParameter = parse.getQueryParameter("url");
            if (!TextUtils.isEmpty(queryParameter) && (decode = Uri.decode(queryParameter)) != null) {
                int indexOf2 = decode.indexOf("?");
                str = indexOf2 != -1 ? decode.substring(0, indexOf2) : decode;
            }
            this.co = str;
            return this;
        }
        ix(0);
        if (str != null && (indexOf = str.indexOf("?")) != -1) {
            str = str.substring(0, indexOf);
        }
        this.co = str;
        return this;
    }

    public void k(JSONObject jSONObject) {
        if (this.gh != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    public dm l(boolean z) {
        this.ow = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.ow);
            st("change_playable_click", jSONObject);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "setPlayableClick error", th);
        }
        return this;
    }

    public void re(String str) {
        int i;
        int i2;
        this.oy = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.vr = currentTimeMillis;
            long j = this.y;
            jSONObject.put("playable_page_show_duration", j != -1 ? currentTimeMillis - j : 0L);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        l("PL_sdk_html_load_start", jSONObject);
        if (this.i && ((i = this.tf) == 0 || i == 1 || i == 2)) {
            this.dm.postDelayed(this.lg, this.gi * 1000);
            if (m(this.co) || (i2 = this.tf) == 1 || i2 == 2) {
                this.dm.postDelayed(this.m, this.qj * 1000);
            }
            this.i = false;
        }
        if (this.iy) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (eb.st(this.vz, eb.sl)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (eb.ix(this.vz, Permission.RECORD_AUDIO)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eb.st(this.vz, eb.v)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eb.st(this.vz, eb.m)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eb.st(this.vz, eb.lg)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eb.st(this.vz, eb.dm)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (eb.ix(this.vz, Permission.CAMERA)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eb.st(this.vz, eb.mi)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (eb.st(this.vz)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                l("PL_sdk_hardware_detect", jSONObject2);
                this.iy = false;
            } catch (Throwable th2) {
                mi.st("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    private void st(Context context, l lVar, com.byazt.kg.st stVar) {
        this.g = UUID.randomUUID().toString();
        this.vz = context;
        this.gh = stVar;
        this.jn = lVar;
        m.st(stVar);
        this.uj = new re(this);
        ut();
    }

    public void dm(String str) {
        this.dm.post(new Runnable() { // from class: com.byazt.kg.dm.10
            @Override // java.lang.Runnable
            public void run() {
                dm.sl(dm.this);
            }
        });
    }

    public JSONObject lg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt == 1) {
            return v();
        }
        if (optInt != 2) {
            return optInt != 3 ? jSONObject2 : t();
        }
        return sl();
    }

    public dm k(boolean z) {
        this.x = z;
        return this;
    }

    public void v(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean optBoolean = jSONObject.optBoolean("success", true);
            if (optBoolean) {
                this.oy = 3;
                ab();
            } else {
                this.oy = -2;
            }
            if (optBoolean || !this.p) {
                return;
            }
            this.p = false;
            this.dm.removeCallbacks(this.lg);
            this.dm.removeCallbacks(this.m);
            st(4, "素材渲染失败");
        }
    }

    private String k(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.wd) && !TextUtils.isEmpty(this.hu)) {
            Uri parse = Uri.parse(this.hu);
            String host = parse.getHost();
            if (!"lynxview".equalsIgnoreCase(host) && (host == null || !host.contains("lynxview"))) {
                queryParameter = "";
                queryParameter2 = "";
            } else {
                queryParameter = parse.getQueryParameter("surl");
                queryParameter2 = parse.getQueryParameter("playable_hash");
            }
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme(parse.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                appendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.wd = appendQueryParameter.toString();
        }
        return this.wd;
    }

    public void l(JSONObject jSONObject) {
        com.byazt.kg.st stVar = this.gh;
        if (stVar == null || stVar.st(jSONObject) || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        int optInt = jSONObject.optInt("resource_type", -1);
        String optString2 = jSONObject.optString("resource_name", "playable_media");
        if (optInt == 1) {
            ix(optString2, optString);
        } else if (optInt == 2) {
            l(optString2, optString);
        }
    }

    public JSONObject m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt == 1) {
            jSONObject2.put("result", eb.ix(this.vz, Permission.RECORD_AUDIO));
        } else {
            if (optInt != 2) {
                if (optInt == 3) {
                    jSONObject2.put("result", eb.st(this.vz));
                }
                return jSONObject2;
            }
            jSONObject2.put("result", eb.ix(this.vz, Permission.CAMERA));
        }
        return jSONObject2;
    }

    public dm ix(String str) {
        this.ca = str;
        return this;
    }

    public void lg(String str) {
        this.dm.post(new Runnable() { // from class: com.byazt.kg.dm.2
            @Override // java.lang.Runnable
            public void run() {
                dm.t(dm.this);
            }
        });
    }

    public void st(View view) {
        if (view == null) {
            return;
        }
        try {
            this.vu = new WeakReference<>(view);
            ix(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.tk);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    public JSONObject ix() {
        return this.nb;
    }

    public dm ix(long j) {
        if (j <= 0) {
            this.qj = 10L;
        } else {
            this.qj = j;
        }
        return this;
    }

    public dm ix(boolean z) {
        if (this.gv == z) {
            return this;
        }
        this.gv = z;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.gv) {
                jSONObject.put("playable_background_show_type", this.au);
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        l(this.gv ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.y == -1 && this.gv) {
            this.y = System.currentTimeMillis();
            l("PL_sdk_page_show", (JSONObject) null);
        }
        if (this.y != -1 && !this.gv && !this.er) {
            this.er = true;
        }
        if (this.gv) {
            this.mp = System.currentTimeMillis();
        } else if (this.mp != -1) {
            this.ab += System.currentTimeMillis() - this.mp;
            this.mp = -1L;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("viewStatus", this.gv);
            st("viewableChange", jSONObject2);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "setViewable error", th);
        }
        if (this.gv) {
            ab();
        } else {
            wy();
        }
        return this;
    }

    public void mi(String str) {
        com.byazt.pn.l lVar;
        this.oy = 2;
        this.eu = str;
        JSONObject jSONObject = new JSONObject();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.ut = currentTimeMillis;
            long j = this.vr;
            jSONObject.put("playable_html_load_start_duration", j != -1 ? currentTimeMillis - j : 0L);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "reportUrlLoadFinish error", th);
        }
        l("PL_sdk_html_load_finish", jSONObject);
        this.dm.removeCallbacks(this.lg);
        try {
            if (this.tf == 0) {
                if (this.e && (lVar = this.wg) != null) {
                    this.e = false;
                    lVar.evaluateJavascript(vr(), new ValueCallback<String>() { // from class: com.byazt.kg.dm.9
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                ab();
            }
        } catch (Throwable th2) {
            mi.st("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public dm st(String str, String str2) {
        this.yi.put(str, str2);
        return this;
    }

    public void l(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            Toast.makeText(this.vz, "视频保存失败", 0).show();
            return;
        }
        File st2 = eb.st(str, str2);
        if (st2 != null && st2.exists()) {
            Uri fromFile = Uri.fromFile(st2);
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(fromFile);
            this.vz.sendBroadcast(intent);
            Toast.makeText(this.vz, "视频已保存到相册", 0).show();
            return;
        }
        Toast.makeText(this.vz, "视频保存失败", 0).show();
    }

    public Map<String, String> st() {
        return this.yi;
    }

    public dm st(String str) {
        this.el = str;
        return this;
    }

    public dm st(boolean z) {
        this.xb = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.xb);
            st("volumeChange", jSONObject);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "setIsMute error", th);
        }
        return this;
    }

    public JSONObject k(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        JSONObject st2 = this.uj.st(str, jSONObject);
        if (mi.st()) {
            System.currentTimeMillis();
        }
        return st2;
    }

    private String eb(String str, String str2) {
        String format = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.co = format;
        return format;
    }

    public dm st(long j) {
        if (j <= 0) {
            this.gi = 10L;
        } else {
            this.gi = j;
        }
        return this;
    }

    private void eb(String str, JSONObject jSONObject) {
        try {
            int i = this.tf;
            if (i == 0) {
                if (this.qm != st.LAND_PAGE && !m(this.co)) {
                    by();
                }
                jSONObject.put("playable_url", this.co);
            } else {
                if (i != 3 && i != 4) {
                    if (i == 1 || i == 2) {
                        jSONObject.put("playable_url", k(this.hb, this.nx));
                    }
                }
                jSONObject.put("playable_url", eb(this.oc, this.sj));
            }
            jSONObject.put("playable_render_type", this.tf);
            if (this.gh != null && this.tf == 0 && this.qm == st.LAND_PAGE) {
                m(this.co);
            }
        } catch (JSONException unused) {
        }
    }

    public void st(JSONObject jSONObject) {
        if (this.gh != null) {
            ek();
        }
    }

    private void l(int i, String str) {
        com.byazt.kg.st stVar = this.gh;
        if (stVar != null) {
            stVar.st(i, str);
        }
    }

    public Intent st(int i) {
        Intent intent = new Intent("android.intent.action.PICK");
        if (i == 0) {
            intent.setType("*/*");
        } else if (i == 1) {
            intent.setType(UrlHttpUtil.FILE_TYPE_IMAGE);
        } else if (i == 2) {
            intent.setType("video/mp4");
        } else {
            intent.setType("*/*");
        }
        return intent;
    }

    public void l(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.jz && this.oj > 0) {
                this.jz = true;
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.gv);
            jSONObject.put("playable_session_id", this.g);
            int i = this.tf;
            if (i == 0) {
                if (this.qm != st.LAND_PAGE && !m(this.co)) {
                    by();
                }
                jSONObject.put("playable_url", this.co);
            } else {
                if (i != 3 && i != 4) {
                    if (i == 1 || i == 2) {
                        jSONObject.put("playable_url", k(this.hb, this.nx));
                    }
                }
                jSONObject.put("playable_url", eb(this.oc, this.sj));
            }
            jSONObject.put("playable_full_url", this.hu);
            jSONObject.put("playable_replay_count", this.b);
            jSONObject.put("playable_is_prerender", this.fq);
            jSONObject.put("playable_is_preload", this.jz);
            jSONObject.put("playable_render_type", this.tf);
            jSONObject.put("playable_scenes_type", this.qm.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.hb) ? "" : this.hb);
            if (!TextUtils.isEmpty(this.nx)) {
                str2 = this.nx;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.5.1");
            jSONObject.put("playable_minigamelite_id", this.oc);
            jSONObject.put("playable_minigamelite_schema", this.sj);
            jSONObject.put("playable_is_debug", this.ce);
            jSONObject.put("playable_retry_count", this.ja);
            jSONObject.put("playable_enter_from", this.an);
            jSONObject.put("playable_sequence", this.nh);
            jSONObject.put("playable_current_section", this.s);
            jSONObject.put("is_playable_finish", this.sp);
            jSONObject.put("playable_card_session", this.uh);
            jSONObject.put("playable_video_session", this.tp);
            jSONObject.put("playable_network_type", e());
            jSONObject.put("playable_lynx_version", this.dw);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
            jSONObject2.put("tag", this.jf);
            jSONObject2.put("nt", 4);
            jSONObject2.put(x.cy, BaseConstants.CATEGORY_UMENG);
            jSONObject2.put(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
            jSONObject2.put("refer", "playable");
            jSONObject2.put("value", this.zh.opt(ba.D));
            jSONObject2.put("log_extra", this.zh.opt("log_extra"));
            int i2 = this.tf;
            if (i2 != -1 && i2 != -2) {
                if (this.gh != null) {
                    List<JSONObject> list = this.hp;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.hp.iterator();
                        while (it.hasNext()) {
                            JSONObject optJSONObject = it.next().optJSONObject(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                            if (optJSONObject != null) {
                                optJSONObject.put("playable_render_type", this.tf);
                                optJSONObject.put("playable_url", this.co);
                            }
                        }
                        this.hp.clear();
                    }
                    if (this.tf == 0 && this.qm == st.LAND_PAGE) {
                        m(this.co);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.hp == null) {
                this.hp = new ArrayList();
            }
            this.hp.add(jSONObject2);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "reportEvent error", th);
        }
    }

    public void st(String str, JSONObject jSONObject) {
        l lVar = this.jn;
        if (lVar != null) {
            lVar.st(str, jSONObject);
        }
    }

    public void st(int i, String str) {
        wy();
        l(i, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "reportRenderFatal error", th);
        }
        l("PL_sdk_global_faild", jSONObject);
    }

    public void ix(JSONObject jSONObject) {
        int i = 0;
        if (jSONObject != null) {
            i = jSONObject.optInt("resource_type", 0);
            eb.l = jSONObject.optInt("video_min_duration", 1);
            eb.k = jSONObject.optInt("video_max_duration", 20);
            eb.eb = Math.min(jSONObject.optLong("video_max_size", 15360L), 15360L);
        }
        if (this.gh != null) {
            st(i);
        }
    }

    public void st(int i, String str, String str2) {
        this.oy = -1;
        this.eu = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
        } catch (Throwable th) {
            mi.st("PlayablePlugin", "onWebReceivedError error", th);
        }
        l("PL_sdk_html_load_error", jSONObject);
        if (this.p) {
            this.p = false;
            this.dm.removeCallbacks(this.lg);
            this.dm.removeCallbacks(this.m);
            st(1, "容器加载失败");
        }
    }

    public void ix(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            Toast.makeText(this.vz, "照片保存失败", 0).show();
            return;
        }
        Bitmap ix = eb.ix(str2);
        if (ix != null) {
            MediaStore.Images.Media.insertImage(this.vz.getContentResolver(), ix, str, "");
            Toast.makeText(this.vz, "照片已保存到相册", 0).show();
        } else {
            Toast.makeText(this.vz, "照片保存失败", 0).show();
        }
    }

    public dm ix(int i) {
        this.tf = i;
        return this;
    }

    public void ix(int i, String str) {
        this.f3796a = i;
        if (this.n == null) {
            this.n = new JSONObject();
        }
        try {
            this.n.put("playable_stuck_type", i);
            this.n.put("playable_stuck_reason", str);
            if (this.j > 0) {
                this.n.put("playable_stuck_duration", System.currentTimeMillis() - this.j);
            } else {
                this.n.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        l("PL_sdk_page_stuck", this.n);
        wy();
        if (this.gh == null || i != 2) {
            return;
        }
        this.n = new JSONObject();
    }

    public void st(boolean z, String str, int i) {
        if (z) {
            this.oy = -1;
            this.eu = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
            } catch (Throwable th) {
                mi.st("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            l("PL_sdk_html_load_error", jSONObject);
            if (this.p) {
                this.p = false;
                this.dm.removeCallbacks(this.lg);
                this.dm.removeCallbacks(this.m);
                st(1, "容器加载失败");
            }
        }
    }

    public void ix(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        eb(str, jSONObject);
    }

    public static dm st(Context context, com.byazt.pn.l lVar, l lVar2, com.byazt.kg.st stVar, Set<String> set, st stVar2, boolean z) {
        if (lVar == null || lVar2 == null || stVar == null) {
            return null;
        }
        return new dm(context, lVar, lVar2, stVar, set, stVar2, z);
    }

    private dm(Context context, com.byazt.pn.l lVar, l lVar2, com.byazt.kg.st stVar, Set<String> set, st stVar2, boolean z) {
        this(context, lVar, lVar2, stVar, stVar2, z);
        this.q = set;
    }
}
