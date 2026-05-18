package com.byazt.se;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.se.v;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 512, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class jf {
    public final LruCache<String, l> ix;
    public final String k;
    public final v.st l;
    public final Map<String, List<ix>> st = new ConcurrentHashMap();
    public volatile boolean eb = false;

    @com.byazt.od.st(st = {0, 1, 512, 1684})
    public static final class ix {
        public p ix;
        public List<String> k;
        public List<String> l;
        public Pattern st;

        private ix() {
        }
    }

    @com.byazt.od.st(st = {0, 1, 512, 2150})
    public static final class l {
        public p st = p.PUBLIC;
        public Set<String> ix = new HashSet();
        public Set<String> l = new HashSet();
    }

    @com.byazt.od.st(st = {0, 1, 512, 221})
    public static class st extends IllegalStateException {
        public st(String str) {
            super(str);
        }
    }

    @WorkerThread
    public jf(String str, int i, v.st stVar, final Executor executor, JSONObject jSONObject) {
        this.k = str;
        if (i <= 0) {
            this.ix = new LruCache<>(16);
        } else {
            this.ix = new LruCache<>(i);
        }
        this.l = stVar;
        if (jSONObject != null) {
            update(jSONObject);
        } else {
            k(str);
            new Object() { // from class: com.byazt.se.jf.1
            };
        }
    }

    private static String ix(String str) {
        String[] split;
        int length;
        if (str == null || (length = (split = str.split("[.]")).length) < 2) {
            return null;
        }
        if (length == 2) {
            return str;
        }
        return split[length - 2] + FileUtil.FILE_EXTENSION_SEPARATOR + split[length - 1];
    }

    private static String k(String str) {
        return "com.bytedance.ies.web.jsbridge2.PermissionConfig.".concat(String.valueOf(str));
    }

    private List<ix> l(String str) throws st {
        if (this.eb) {
            return this.st.get(str);
        }
        throw new st("Permission config is outdated!");
    }

    public l st(String str, Set<String> set) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String authority = parse.getAuthority();
        String builder = new Uri.Builder().scheme(scheme).authority(authority).path(parse.getPath()).toString();
        l lVar = new l();
        if (authority == null || authority.isEmpty()) {
            lVar.st = p.PUBLIC;
            return lVar;
        }
        for (String str2 : set) {
            if (authority.equals(str2) || authority.endsWith(FileUtil.FILE_EXTENSION_SEPARATOR.concat(String.valueOf(str2)))) {
                lVar.st = p.PRIVATE;
                return lVar;
            }
        }
        l lVar2 = this.ix.get(builder);
        return lVar2 != null ? lVar2 : st(builder);
    }

    public void update(JSONObject jSONObject) {
        st(jSONObject);
        k(this.k);
    }

    @WorkerThread
    private static ix ix(JSONObject jSONObject) throws JSONException {
        ix ixVar = new ix();
        ixVar.st = Pattern.compile(jSONObject.getString("pattern"));
        ixVar.ix = p.st(jSONObject.getString("group"));
        ixVar.l = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("included_methods");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                ixVar.l.add(optJSONArray.getString(i));
            }
        }
        ixVar.k = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("excluded_methods");
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                ixVar.k.add(optJSONArray2.getString(i2));
            }
        }
        return ixVar;
    }

    @WorkerThread
    private void st(JSONObject jSONObject) {
        this.st.clear();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                LinkedList linkedList = new LinkedList();
                this.st.put(next, linkedList);
                for (int i = 0; i < jSONArray.length(); i++) {
                    linkedList.add(ix(jSONArray.getJSONObject(i)));
                }
            }
        } catch (JSONException e) {
            lg.ix("Parse configurations failed, response: " + jSONObject.toString(), e);
        }
        this.eb = true;
    }

    private l st(String str) throws st {
        l lVar = new l();
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String authority = parse.getAuthority();
        String ix2 = ix(authority);
        if (!TextUtils.isEmpty(scheme) && !TextUtils.isEmpty(authority) && ix2 != null) {
            List<ix> l2 = l(ix2);
            if (l2 == null) {
                return lVar;
            }
            for (ix ixVar : l2) {
                if (ixVar.st.matcher(str).find()) {
                    if (ixVar.ix.compareTo(lVar.st) >= 0) {
                        lVar.st = ixVar.ix;
                    }
                    lVar.ix.addAll(ixVar.l);
                    lVar.l.addAll(ixVar.k);
                }
            }
            this.ix.put(str, lVar);
            return lVar;
        }
        lVar.st = p.PUBLIC;
        return lVar;
    }
}
