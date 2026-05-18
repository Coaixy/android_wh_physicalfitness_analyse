package com.byazt.bx;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.baidu.mobads.sdk.internal.cn;
import com.byazt.de.eb;
import com.byazt.de.l;
import com.byazt.exi.ix;
import com.byazt.ls.k;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 888, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends k {
    public static final String l = "TTMediationSDK_" + st.class.getSimpleName();
    public ix k;
    public Function<SparseArray<Object>, Object> mi;
    public final AtomicBoolean eb = new AtomicBoolean(false);
    public long st = 0;
    public int ix = 0;
    public final Function<SparseArray<Object>, Object> re = l.st(com.byazt.cm.st.v().y()).st();

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8216) {
            this.mi = (Function) pluginValueSet.objectValue(8402, Function.class);
        } else if (i == 8219) {
            st();
        } else {
            if (i == 8220) {
                return (T) Boolean.valueOf(ix());
            }
            if (i == 8270) {
                long longValue = pluginValueSet.longValue(8073);
                this.ix = pluginValueSet.intValue(8557);
                this.st = longValue;
            }
        }
        return (T) com.byazt.fuv.st.st(cls);
    }

    public long eb() {
        return this.st;
    }

    public final boolean ix() {
        return this.eb.get();
    }

    public String k() {
        return cn.d;
    }

    public String l() {
        if (this.mi == null) {
            return null;
        }
        Object apply = this.mi.apply(com.byazt.kz.k.st().st(AVMDLDataLoader.KeyIsLoaderFactoryP2PStragetyLevel).st(String.class).ix());
        return apply instanceof String ? (String) apply : "";
    }

    public void mi() {
        this.ix = 0;
        this.st = 0L;
    }

    public int re() {
        return this.ix;
    }

    public final void st() {
        this.eb.set(true);
    }

    public void ix(Context context, ix ixVar, Map<String, Object> map) {
        if (ixVar != null) {
            com.byazt.kz.k st = com.byazt.kz.k.st().st(8100).st(Void.class).st(8089, com.byazt.cm.st.v().y().sparseArray()).st(8545, com.byazt.th.k.st(ixVar.st())).st(8400, map).st(8401, this).st(8098, Boolean.TRUE);
            eb.st(st);
            this.re.apply(st.ix());
        }
    }

    public final void st(Context context, ix ixVar, Map<String, Object> map) {
        this.eb.set(false);
        this.k = ixVar;
        ix(context, ixVar, map);
    }

    @Nullable
    public String st(Context context, Map<String, Object> map) {
        if (this.mi == null) {
            return null;
        }
        Object apply = this.mi.apply(com.byazt.kz.k.st().st(8139).st(String.class).st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).st(8075, map).ix());
        return apply instanceof String ? (String) apply : "";
    }

    @Nullable
    public String ix(Context context, Map<String, Object> map) {
        if (this.mi == null) {
            return null;
        }
        Object apply = this.mi.apply(com.byazt.kz.k.st().st(AVMDLDataLoader.KeyIsLoaderFactoryXYLibValue).st(String.class).st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).st(8075, map).ix());
        return apply instanceof String ? (String) apply : "";
    }
}
