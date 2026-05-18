package com.byazt.ag;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1682, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class k extends com.byazt.esl.l {
    public Function<SparseArray<Object>, Object> dm;
    public com.byazt.rq.st lg;

    public k(com.byazt.rq.st stVar) {
        this.lg = stVar;
    }

    public static Integer st(Function<SparseArray<Object>, Object> function) {
        Integer st;
        if (function == null || (st = com.byazt.lf.st.st(function.apply(com.byazt.kz.k.st().st(8121).st(20068, 1).st(Object.class).ix()))) == null) {
            return 1;
        }
        return st;
    }

    @Override // com.byazt.esl.l, com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8128) {
            this.dm = (Function) pluginValueSet.objectValue(8035, Function.class);
        } else if (i == 8208) {
            String stringValue = pluginValueSet.stringValue(8058);
            if (!TextUtils.isEmpty(stringValue)) {
                ax(stringValue);
            }
        } else if (i == 8209) {
            v(pluginValueSet.intValue(8060));
        } else if (i == 8140) {
            sl(pluginValueSet.intValue(8059));
        }
        return (T) st(i, pluginValueSet, cls);
    }

    @Override // com.byazt.esl.l
    public void e() {
        super.e();
        if (this.dm != null) {
            this.dm.apply(com.byazt.kz.k.st().st(8149).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public boolean eb() {
        if (this.dm == null) {
            return false;
        }
        this.dm.apply(com.byazt.kz.k.st().st(8120).st(Boolean.class).ix());
        return false;
    }

    @Override // com.byazt.esl.l
    public long er() {
        if (this.dm == null) {
            return super.er();
        }
        Object apply = this.dm.apply(com.byazt.kz.k.st().st(8245).st(Long.class).ix());
        if (apply instanceof Long) {
            return ((Long) apply).longValue();
        }
        return 0L;
    }

    @Override // com.byazt.esl.l
    public void f() {
        super.f();
        if (this.dm != null) {
            this.dm.apply(com.byazt.kz.k.st().st(8109).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public void ix(Map<String, Object> map) {
        if (wd() && this.dm != null) {
            this.dm.apply(com.byazt.kz.k.st().st(8142).st(Void.class).st(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).ix());
        }
    }

    @Override // com.byazt.esl.l
    public void iy() {
        super.iy();
        if (this.dm != null) {
            this.dm.apply(com.byazt.kz.k.st().st(8148).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public long ow() {
        if (this.dm == null) {
            return super.ow();
        }
        Object apply = this.dm.apply(com.byazt.kz.k.st().st(8246).st(Long.class).ix());
        if (apply instanceof Long) {
            return ((Long) apply).longValue();
        }
        return 0L;
    }

    public abstract <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls);

    public boolean yj() {
        com.byazt.rq.st stVar = this.lg;
        if (stVar != null) {
            return stVar.st();
        }
        return false;
    }

    @Override // com.byazt.esl.l
    public Map<String, Object> z() {
        if (this.dm != null) {
            Object apply = this.dm.apply(com.byazt.kz.k.st().st(8239).st(Map.class).ix());
            l(apply instanceof Map ? (Map) apply : null);
        }
        return super.z();
    }

    @Override // com.byazt.esl.l
    public void st(Map<String, Object> map) {
        if (wd() && this.dm != null) {
            this.dm.apply(com.byazt.kz.k.st().st(8144).st(Void.class).st(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).ix());
        }
    }
}
