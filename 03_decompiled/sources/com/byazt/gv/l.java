package com.byazt.gv;

import android.content.SharedPreferences;
import com.byazt.id.m;
import com.byazt.ze.lg;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 729, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements com.byazt.yk.l {
    public static int ix = 3;
    public static ThreadPoolExecutor st;
    public final boolean ax;
    public volatile boolean dm;
    public final File k;
    public final File l;
    public long lg;
    public final com.byazt.xs.ix sl;
    public long v;
    public final Object eb = new Object();
    public final Map<String, Object> re = new ConcurrentHashMap();
    public Map<String, Object> mi = new HashMap();
    public final List<Runnable> m = new ArrayList();
    public AtomicBoolean t = new AtomicBoolean(false);

    @com.byazt.od.st(st = {0, 1, 729, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public final class st implements SharedPreferences.Editor {
        public st() {
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            l.this.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            try {
                l.l(l.this);
                l.this.mi.clear();
            } catch (Exception unused) {
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            l.this.st(str, (String) Boolean.valueOf(z));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            l.this.st(str, (String) Float.valueOf(f));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            l.this.st(str, (String) Integer.valueOf(i));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            l.this.st(str, (String) Long.valueOf(j));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            l.this.st(str, str2);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            l.this.st(str, (String) set);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            l.this.remove(str);
            return this;
        }
    }

    public l(File file, com.byazt.xs.st stVar, com.byazt.xs.ix ixVar, boolean z) {
        this.dm = false;
        this.ax = z;
        File file2 = new File(file.getParent(), file.getName() + ".prop");
        if (file2.exists() && file2.length() > 0) {
            stVar = new com.byazt.gv.st(null);
            file = file2;
        }
        this.l = file;
        this.k = new File(file.getPath() + ".bak");
        this.dm = false;
        stVar = stVar == null ? new com.byazt.gv.st(null) : stVar;
        if (ixVar == null) {
            this.sl = new com.byazt.gv.st(null);
        } else {
            this.sl = ixVar;
        }
        st(stVar);
    }

    public static /* synthetic */ long l(l lVar) {
        long j = lVar.lg;
        lVar.lg = 1 + j;
        return j;
    }

    @Override // com.byazt.yk.l
    public void apply() {
        if (!this.dm) {
            if (this.t.compareAndSet(false, true)) {
                st(new Runnable() { // from class: com.byazt.gv.l.3
                    @Override // java.lang.Runnable
                    public void run() {
                        l.this.t.set(false);
                        l.this.apply();
                    }
                });
            }
        } else if (this.v != this.lg && this.t.compareAndSet(false, true)) {
            l().execute(new Runnable() { // from class: com.byazt.gv.l.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Map<String, Object> eb = l.this.eb();
                        if (eb != null) {
                            l.this.sl.st(eb, l.this.l);
                        }
                        l.this.t.set(false);
                    } catch (Exception e) {
                        l.this.st("apply write error", (Throwable) e);
                    }
                }
            });
        }
    }

    @Override // com.byazt.yk.l
    public void applySync() {
        if (!this.dm) {
            if (this.t.compareAndSet(false, true)) {
                st(new Runnable() { // from class: com.byazt.gv.l.5
                    @Override // java.lang.Runnable
                    public void run() {
                        l.this.t.set(false);
                        l.this.applySync();
                    }
                });
            }
        } else if (this.t.compareAndSet(false, true)) {
            try {
                Map<String, Object> eb = eb();
                if (eb != null) {
                    this.sl.st(eb, this.l);
                }
                this.t.set(false);
            } catch (Exception e) {
                st("applySync write error", (Throwable) e);
            }
        }
    }

    @Override // com.byazt.yk.l
    public void clear() {
        if (!this.dm) {
            st(new Runnable() { // from class: com.byazt.gv.l.2
                @Override // java.lang.Runnable
                public void run() {
                    l.this.re.clear();
                    synchronized ("SharedPreferencesImpl") {
                        l.this.mi.clear();
                        l.l(l.this);
                    }
                }
            });
            return;
        }
        this.re.clear();
        synchronized ("SharedPreferencesImpl") {
            this.mi.clear();
            this.lg++;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public boolean contains(String str) {
        boolean containsKey;
        if (str == null) {
            str = "";
        }
        synchronized (this.eb) {
            ix();
            containsKey = this.re.containsKey(str);
        }
        return containsKey;
    }

    @Override // com.byazt.yk.l
    public int get(String str, int i) {
        return getInt(str, i);
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        Map<String, ?> k;
        if (!this.ax) {
            return k();
        }
        synchronized (this.eb) {
            ix();
            k = k();
        }
        return k;
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        boolean st2;
        if (str == null) {
            str = "";
        }
        if (!this.ax) {
            return st(str, z);
        }
        synchronized (this.eb) {
            ix();
            st2 = st(str, z);
        }
        return st2;
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        float st2;
        if (str == null) {
            str = "";
        }
        if (!this.ax) {
            return st(str, f);
        }
        synchronized (this.eb) {
            ix();
            st2 = st(str, f);
        }
        return st2;
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public int getInt(String str, int i) {
        int st2;
        if (str == null) {
            str = "";
        }
        if (!this.ax) {
            return st(str, i);
        }
        synchronized (this.eb) {
            ix();
            st2 = st(str, i);
        }
        return st2;
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public long getLong(String str, long j) {
        long st2;
        if (str == null) {
            str = "";
        }
        if (!this.ax) {
            return st(str, j);
        }
        synchronized (this.eb) {
            ix();
            st2 = st(str, j);
        }
        return st2;
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public String getString(String str, String str2) {
        String st2;
        if (str == null) {
            str = "";
        }
        if (!this.ax) {
            return st(str, str2);
        }
        synchronized (this.eb) {
            ix();
            st2 = st(str, str2);
        }
        return st2;
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> st2;
        if (str == null) {
            str = "";
        }
        if (!this.ax) {
            return st(str, set);
        }
        synchronized (this.eb) {
            ix();
            st2 = st(str, set);
        }
        return st2;
    }

    @Override // com.byazt.yk.l
    public void put(String str, int i) {
        st(str, (String) Integer.valueOf(i));
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.byazt.yk.l
    public void remove(String str) {
        synchronized ("SharedPreferencesImpl") {
            this.mi.put(str, null);
            this.lg++;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> eb() {
        HashMap hashMap;
        synchronized ("SharedPreferencesImpl") {
            hashMap = new HashMap(this.mi);
            this.mi = new HashMap();
        }
        HashMap hashMap2 = new HashMap(this.re);
        if (hashMap.isEmpty() && hashMap2.isEmpty()) {
            return hashMap2;
        }
        int i = 0;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = hashMap2.get(str);
            if (value == null) {
                if (obj != null) {
                    hashMap2.remove(str);
                    i++;
                }
            } else if (!value.equals(obj)) {
                hashMap2.put(str, value);
                i++;
            }
        }
        if (i > 0) {
            return hashMap2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(com.byazt.xs.st stVar) {
        Map<String, Object> map;
        synchronized (this.eb) {
            try {
                if (this.dm) {
                    return;
                }
                if (this.k.exists()) {
                    this.l.delete();
                    this.k.renameTo(this.l);
                }
                try {
                    map = stVar.st(this.l);
                } catch (Throwable th) {
                    st("loadFromDisk error", th);
                    map = null;
                }
                synchronized (this.eb) {
                    try {
                        this.dm = true;
                        if (map != null) {
                            for (Map.Entry<String, Object> entry : map.entrySet()) {
                                Object value = entry.getValue();
                                if (value != null) {
                                    String key = entry.getKey();
                                    if (key == null) {
                                        key = "";
                                    }
                                    this.re.put(key, value);
                                }
                            }
                        }
                        this.eb.notifyAll();
                    } catch (Throwable th2) {
                        this.eb.notifyAll();
                        throw th2;
                    } finally {
                    }
                }
                synchronized (this.m) {
                    try {
                        Iterator<Runnable> it = this.m.iterator();
                        while (it.hasNext()) {
                            it.next().run();
                        }
                        this.m.clear();
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    private Map<String, ?> k() {
        HashMap hashMap = new HashMap(this.re);
        hashMap.putAll(this.mi);
        return hashMap;
    }

    private static ThreadPoolExecutor l() {
        ThreadPoolExecutor threadPoolExecutor = st;
        if (threadPoolExecutor != null) {
            return threadPoolExecutor;
        }
        synchronized (l.class) {
            try {
                ThreadPoolExecutor threadPoolExecutor2 = st;
                if (threadPoolExecutor2 != null) {
                    return threadPoolExecutor2;
                }
                int i = ix;
                com.byazt.yo.k kVar = new com.byazt.yo.k(i, i, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new m("SharedPreferencesImpl"));
                st = kVar;
                return kVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.yk.l
    public long get(String str, long j) {
        return getLong(str, j);
    }

    @Override // com.byazt.yk.l
    public void put(String str, long j) {
        st(str, (String) Long.valueOf(j));
    }

    @Override // com.byazt.yk.l
    public float get(String str, float f) {
        return getFloat(str, f);
    }

    @Override // com.byazt.yk.l
    public void put(String str, float f) {
        st(str, (String) Float.valueOf(f));
    }

    @Override // com.byazt.yk.l
    public boolean get(String str, boolean z) {
        return getBoolean(str, z);
    }

    @Override // com.byazt.yk.l
    public void put(String str, boolean z) {
        st(str, (String) Boolean.valueOf(z));
    }

    private void st(final com.byazt.xs.st stVar) {
        synchronized (this.eb) {
            this.dm = false;
        }
        l().execute(new Runnable() { // from class: com.byazt.gv.l.1
            @Override // java.lang.Runnable
            public void run() {
                l.this.ix(stVar);
            }
        });
    }

    @Override // com.byazt.yk.l
    public String get(String str, String str2) {
        return getString(str, str2);
    }

    @Override // com.byazt.yk.l
    public void put(String str, String str2) {
        st(str, str2);
    }

    @Override // com.byazt.yk.l
    public Set<String> get(String str, Set<String> set) {
        return getStringSet(str, set);
    }

    @Override // com.byazt.yk.l
    public void put(String str, Set<String> set) {
        st(str, (String) set);
    }

    private String st(String str, String str2) {
        try {
            Object obj = this.mi.get(str);
            if (obj == null) {
                obj = this.re.get(str);
            }
            return obj != null ? String.valueOf(obj) : str2;
        } catch (Exception e) {
            st("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return str2;
        }
    }

    private Set<String> st(String str, Set<String> set) {
        try {
            Set<String> set2 = (Set) this.mi.get(str);
            if (set2 == null) {
                set2 = (Set) this.re.get(str);
            }
            return set2 != null ? set2 : set;
        } catch (Exception e) {
            st("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return set;
        }
    }

    private int st(String str, int i) {
        try {
            Object obj = this.mi.get(str);
            if (obj == null) {
                obj = this.re.get(str);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            if (obj instanceof Float) {
                return ((Float) obj).intValue();
            }
            return obj != null ? ((Integer) obj).intValue() : i;
        } catch (Exception e) {
            st("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return i;
        }
    }

    private long st(String str, long j) {
        try {
            Long l = (Long) this.mi.get(str);
            if (l == null) {
                l = (Long) this.re.get(str);
            }
            return l != null ? l.longValue() : j;
        } catch (Exception e) {
            st("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return j;
        }
    }

    private void ix() {
        while (!this.dm) {
            try {
                this.eb.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    private float st(String str, float f) {
        try {
            Object obj = this.mi.get(str);
            if (obj == null) {
                obj = this.re.get(str);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).floatValue();
            }
            if (obj instanceof Float) {
                return ((Float) obj).floatValue();
            }
            return obj != null ? ((Float) obj).floatValue() : f;
        } catch (Exception e) {
            st("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return f;
        }
    }

    private boolean st(String str, boolean z) {
        try {
            Boolean bool = (Boolean) this.mi.get(str);
            if (bool == null) {
                bool = (Boolean) this.re.get(str);
            }
            return bool != null ? bool.booleanValue() : z;
        } catch (Exception e) {
            st("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return z;
        }
    }

    @Override // com.byazt.yk.l, android.content.SharedPreferences
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public st edit() {
        synchronized (this.eb) {
            ix();
        }
        return new st();
    }

    private void st(Runnable runnable) {
        synchronized (this.m) {
            try {
                if (this.dm) {
                    runnable.run();
                } else {
                    this.m.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> void st(String str, T t) {
        if (str == null) {
            str = "";
        }
        synchronized ("SharedPreferencesImpl") {
            this.mi.put(str, t);
            this.lg++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, Throwable th) {
        lg lgVar = (lg) com.byazt.zx.l.st("event");
        if (lgVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("file", this.l.getAbsolutePath());
                jSONObject.put("msg", str);
                jSONObject.put("class", "SharedPreferencesImpl");
            } catch (JSONException unused) {
            }
            lgVar.onExceptionEvent("kv", jSONObject, th);
        }
    }
}
