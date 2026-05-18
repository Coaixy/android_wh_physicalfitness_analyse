package com.bytedance.sdk.openadsdk.mediation.bridge.valueset;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.mz.ix;
import com.byazt.n.l;
import com.byazt.od.st;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

@st(st = {0, 86, 87, 88, 89, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 1501, 2030})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationLoaderConfig {
    private ValueSet st;

    private MediationLoaderConfig(ValueSet valueSet) {
        if (valueSet != null) {
            SparseArray sparseArray = (SparseArray) valueSet.objectValue(8424, SparseArray.class);
            ValueSet ix = (sparseArray == null || sparseArray.size() <= 0) ? null : l.st((SparseArray<Object>) sparseArray).ix();
            if (ix != null) {
                this.st = ix;
            } else {
                this.st = valueSet;
            }
        }
    }

    public static MediationLoaderConfig create(ValueSet valueSet) {
        return new MediationLoaderConfig(valueSet);
    }

    private boolean st() {
        ValueSet valueSet = this.st;
        return (valueSet == null || valueSet.isEmpty()) ? false : true;
    }

    public String getADNName() {
        return st() ? this.st.stringValue(8003) : "";
    }

    public ValueSet getAdSlotValueSet() {
        if (st()) {
            return l.st((SparseArray<Object>) this.st.objectValue(8548, SparseArray.class)).ix();
        }
        return null;
    }

    public int getAdType() {
        if (st()) {
            return this.st.intValue(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes);
        }
        return 0;
    }

    public String getClassName() {
        return st() ? this.st.stringValue(AVMDLDataLoader.KeyIsLiveMobileUploadAllow) : "";
    }

    public Context getContext() {
        if (st()) {
            return (Context) this.st.objectValue(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, Context.class);
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> getGMCustomAdLoader() {
        if (st()) {
            return ix.st(this.st.objectValue(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, Object.class));
        }
        return null;
    }

    public int getManagerLoaderType() {
        if (st()) {
            return this.st.intValue(8561);
        }
        return 0;
    }

    public ValueSet getMediationCustomServiceConfigValue() {
        if (st()) {
            return l.st((SparseArray<Object>) this.st.objectValue(8546, SparseArray.class)).ix();
        }
        return null;
    }
}
