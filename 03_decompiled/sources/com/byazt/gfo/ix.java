package com.byazt.gfo;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hd.re;
import com.byazt.hv.jf;
import com.byazt.nf.m;
import com.byazt.rf.k;
import com.byazt.xn.eb;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 189, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public ReentrantLock ix;
    public Set<String> l;
    public Map<String, com.byazt.gfo.st> st;

    @com.byazt.od.st(st = {0, 1, 189, 29})
    public static final class st {
        public static final ix st = new ix();
    }

    private void delete(Map<String, com.byazt.gfo.st> map) {
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            map.get(it.next()).ix(m.st());
        }
    }

    private Map<String, com.byazt.gfo.st> eb() {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, com.byazt.gfo.st>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, com.byazt.gfo.st> next = it.next();
            if (next.getValue().k()) {
                hashMap.put(next.getKey(), next.getValue());
                it.remove();
            } else {
                arrayList.add(next.getValue());
            }
        }
        int size = this.st.size() - jf.ix().bn();
        if (size > 0) {
            Collections.sort(arrayList, new Comparator<com.byazt.gfo.st>() { // from class: com.byazt.gfo.ix.3
                @Override // java.util.Comparator
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public int compare(com.byazt.gfo.st stVar, com.byazt.gfo.st stVar2) {
                    long l = stVar2.l() - stVar.l();
                    if (l == 0) {
                        String st2 = m.st();
                        l = stVar.st(st2) - stVar2.st(st2);
                    }
                    return (int) l;
                }
            });
            for (int i = 0; i < size; i++) {
                com.byazt.gfo.st stVar = (com.byazt.gfo.st) arrayList.get(i);
                this.st.remove(stVar.ix());
                hashMap.put(stVar.ix(), stVar);
            }
        }
        return hashMap;
    }

    private com.byazt.kf.st ix() {
        return eb.st().ix();
    }

    private void k() {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.st.keySet().iterator();
        while (it.hasNext()) {
            com.byazt.gfo.st stVar = this.st.get(it.next());
            if (stVar != null) {
                jSONArray.put(stVar.eb());
            }
        }
        com.byazt.hv.ix.st().put("sdk_brand_video_cahce", jSONArray.toString());
    }

    private JSONArray l(JSONObject jSONObject) {
        JSONArray optJSONArray;
        JSONArray optJSONArray2 = jSONObject.optJSONArray("creatives");
        JSONArray jSONArray = new JSONArray();
        if (optJSONArray2 == null) {
            return jSONArray;
        }
        for (int i = 0; i < optJSONArray2.length(); i++) {
            JSONObject optJSONObject = optJSONArray2.optJSONObject(i);
            if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("precache_brand_video")) != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    jSONArray.put(optJSONArray.opt(i2));
                }
            }
        }
        return jSONArray;
    }

    private ix() {
        this.st = new HashMap();
        this.ix = new ReentrantLock();
        this.l = new HashSet();
        String str = com.byazt.hv.ix.st().get("sdk_brand_video_cahce", "");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                ix(jSONArray.optJSONObject(i));
            }
        } catch (Throwable unused) {
        }
    }

    private void ix(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.byazt.gfo.st stVar = new com.byazt.gfo.st(jSONObject);
            this.st.put(stVar.ix(), stVar);
        }
    }

    public static ix st() {
        return st.st;
    }

    public void st(JSONObject jSONObject) {
        final JSONArray l = l(jSONObject);
        if (l == null || l.length() == 0) {
            return;
        }
        lg.st().postDelayed(new Runnable() { // from class: com.byazt.gfo.ix.1
            @Override // java.lang.Runnable
            public void run() {
                l.length();
                ix.this.st(l);
            }
        }, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(JSONArray jSONArray) {
        try {
            this.ix.lock();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                ix(jSONArray.optJSONObject(i));
            }
            Map<String, com.byazt.gfo.st> eb = eb();
            int l = l();
            k();
            delete(eb);
            this.ix.unlock();
            st(l);
        } catch (Throwable th) {
            this.ix.unlock();
            throw th;
        }
    }

    private int l() {
        Iterator<String> it = this.st.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            com.byazt.gfo.st stVar = this.st.get(it.next());
            if (stVar != null) {
                String st2 = m.st();
                String ix = stVar.ix();
                if (TextUtils.isEmpty(ix)) {
                    ix = re.ix(stVar.st());
                }
                String st3 = stVar.st();
                File file = new File(st2, ix);
                if (!file.exists() || file.length() <= 0) {
                    i++;
                    if (this.l.contains(ix)) {
                        ax.st("BrandVideoCacheManager", " task :" + ix + " is running!");
                    } else {
                        this.l.add(ix);
                        st(st3, st2, ix);
                    }
                }
            }
        }
        return i;
    }

    private void st(int i) {
        File[] listFiles = new File(m.st()).listFiles();
        int bn = jf.ix().bn();
        if (listFiles == null || listFiles.length <= bn - i) {
            return;
        }
        for (int i2 = 0; i2 < listFiles.length; i2++) {
            String st2 = st(listFiles[i2]);
            if (!this.st.containsKey(st2) && listFiles[i2].exists()) {
                listFiles[i2].delete();
                ax.ix("BrandVideoCacheManager", "delete not need:".concat(String.valueOf(st2)));
            }
        }
    }

    private String st(File file) {
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR);
        return lastIndexOf != -1 ? name.substring(0, lastIndexOf) : name;
    }

    private void st(final String str, String str2, final String str3) {
        com.byazt.rf.ix k = ix().k();
        k.st(str);
        k.st(str2, str3);
        k.st(new com.byazt.ng.st() { // from class: com.byazt.gfo.ix.2
            @Override // com.byazt.ng.st
            public void st(k kVar, com.byazt.kf.ix ixVar) {
                ix.this.st(str3);
            }

            @Override // com.byazt.ng.st
            public void st(k kVar, IOException iOException) {
                ax.ix("BrandVideoCacheManager", "download " + str + " failed: " + iOException);
                ix.this.st(str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str) {
        try {
            this.ix.lock();
            this.l.remove(str);
        } finally {
            this.ix.unlock();
        }
    }
}
