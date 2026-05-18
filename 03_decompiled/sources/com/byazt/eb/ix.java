package com.byazt.eb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static volatile ix st;
    public volatile SharedPreferences ix = com.byazt.nt.ix.ix(jf.getContext(), "sp_dynamic_tmpl_config", 0);
    public volatile SharedPreferences l = com.byazt.nt.ix.ix(jf.getContext(), "sp_dynamic_tmpl_config_v3", 0);

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void delete(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String ix = ix(str, null, z);
            if (TextUtils.isEmpty(ix)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(ix);
            if (jSONArray.length() > 0) {
                int i = 0;
                while (true) {
                    if (i >= jSONArray.length()) {
                        i = -1;
                        break;
                    }
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null && str2.equals(optJSONObject.getString("id"))) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i != -1) {
                    jSONArray.remove(i);
                    st(str, jSONArray.toString(), z);
                }
            }
        } catch (Exception unused) {
        }
    }

    public JSONArray ix(final String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!l.st().st(i)) {
            return st(str);
        }
        try {
            final String ix = ix(str, null, true);
            mi.ix(new lg("tmpl_updatetime") { // from class: com.byazt.eb.ix.2
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    try {
                        Set<com.byazt.bo.st> st2 = com.byazt.bo.ix.st().st(str);
                        JSONArray jSONArray = new JSONArray();
                        if (st2 == null || st2.size() <= 0) {
                            z = false;
                        } else {
                            for (com.byazt.bo.st stVar : st2) {
                                if (stVar != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    String[] split = stVar.st().split(BundleUtil.UNDERLINE_TAG);
                                    if (split.length == 2) {
                                        jSONObject.put("id", split[1]);
                                        jSONObject.put("md5", stVar.ix());
                                        jSONArray.put(jSONObject);
                                    }
                                }
                            }
                            z = true;
                        }
                        if (!(ix == null && z) && jSONArray.toString().equals(ix)) {
                            return;
                        }
                        ix.this.st(str, jSONArray.toString(), true);
                    } catch (Exception unused) {
                    }
                }
            });
            if (TextUtils.isEmpty(ix)) {
                return null;
            }
            return new JSONArray(ix);
        } catch (Exception unused) {
            return null;
        }
    }

    public void update(String str, com.byazt.oq.l lVar, boolean z) {
        if (lVar == null || lVar.ix() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String ix = ix(str, null, z);
            JSONArray jSONArray = ix == null ? new JSONArray() : new JSONArray(ix);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", lVar.ix());
            jSONObject.put("md5", lVar.l());
            jSONArray.put(jSONObject);
            st(str, jSONArray.toString(), z);
        } catch (Exception unused) {
        }
    }

    public void st(String str, String str2) {
        delete(str, str2, false);
    }

    public String ix(String str, String str2, boolean z) {
        SharedPreferences sharedPreferences;
        String str3;
        try {
            if (z) {
                sharedPreferences = this.l;
                str3 = "sp_dynamic_tmpl_config_v3";
            } else {
                sharedPreferences = this.ix;
                str3 = "sp_dynamic_tmpl_config";
            }
            if (l.st().ix()) {
                return com.byazt.xz.ix.ix(str3, str, str2);
            }
            return sharedPreferences.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void st(String str, com.byazt.oq.l lVar) {
        update(str, lVar, false);
    }

    public JSONArray st(final String str, int i) {
        try {
            final String ix = ix(str, null, false);
            mi.ix(new lg("tmpl_updatetime") { // from class: com.byazt.eb.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    try {
                        Set<com.byazt.oq.ix> st2 = com.byazt.to.ix.st(str, false);
                        JSONArray jSONArray = new JSONArray();
                        if (st2 == null || st2.size() <= 0) {
                            z = false;
                        } else {
                            for (com.byazt.oq.ix ixVar : st2) {
                                if (ixVar != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("id", ixVar.ix());
                                    jSONObject.put("md5", ixVar.l());
                                    jSONArray.put(jSONObject);
                                }
                            }
                            z = true;
                        }
                        if (!(ix == null && z) && jSONArray.toString().equals(ix)) {
                            return;
                        }
                        ix.this.st(str, jSONArray.toString(), false);
                    } catch (Exception unused) {
                    }
                }
            });
            if (TextUtils.isEmpty(ix)) {
                return null;
            }
            return new JSONArray(ix);
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONArray st(String str) {
        try {
            Set<com.byazt.bo.st> st2 = com.byazt.bo.ix.st().st(str);
            if (st2 != null && st2.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.byazt.bo.st stVar : st2) {
                    if (stVar != null) {
                        JSONObject jSONObject = new JSONObject();
                        String[] split = stVar.st().split(BundleUtil.UNDERLINE_TAG);
                        if (split.length == 2) {
                            jSONObject.put("id", split[1]);
                            jSONObject.put("md5", stVar.ix());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            ax.l("BidOptTmplManager", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    public void st(String str, String str2, boolean z) {
        SharedPreferences sharedPreferences;
        String str3;
        try {
            if (z) {
                sharedPreferences = this.l;
                str3 = "sp_dynamic_tmpl_config_v3";
            } else {
                sharedPreferences = this.ix;
                str3 = "sp_dynamic_tmpl_config";
            }
            if (l.st().ix()) {
                com.byazt.xz.ix.st(str3, str, str2);
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(str, str2);
            edit.apply();
        } catch (Throwable unused) {
        }
    }
}
