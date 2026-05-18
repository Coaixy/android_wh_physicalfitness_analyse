package com.byazt.mn;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends ix {
    public k(String str, com.byazt.ag.ix ixVar) {
        super(str, ixVar);
    }

    public void ix(List<Function<SparseArray<Object>, Object>> list) {
        if (list == null) {
            st(new com.byazt.iz.st(49010, "list is null"));
            return;
        }
        if (ix()) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter 加载成功或者失败回调只能调用一次");
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Function<SparseArray<Object>, Object>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new com.byazt.odn.eb(this, it.next()));
        }
        st(arrayList);
    }

    public boolean k() {
        com.byazt.exi.l lVar = ((ix) this).ix;
        return lVar != null && lVar.ix() == 2;
    }

    public boolean l() {
        com.byazt.exi.l lVar = ((ix) this).ix;
        return lVar != null && lVar.ix() == 1;
    }

    public void st(com.byazt.iz.st stVar) {
        if (st()) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter 加载成功或者失败回调只能调用一次");
        } else {
            st(new com.byazt.rc.st(49010, com.byazt.rc.st.st(49010), stVar == null ? -1 : stVar.st(), stVar == null ? "" : stVar.ix()));
        }
    }

    @Override // com.byazt.mn.ix
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8222) {
            boolean l = l();
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed loader : isExpressRender: " + l);
            return (T) Boolean.valueOf(l);
        }
        if (i == 8223) {
            boolean k = k();
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed loader : isNativeAd: " + k);
            return (T) Boolean.valueOf(k);
        }
        if (i != 8123) {
            if (i != 8107) {
                return null;
            }
            List<Function<SparseArray<Object>, Object>> list = (List) pluginValueSet.objectValue(8303, List.class);
            StringBuilder sb = new StringBuilder("Adn custom feed loader : callLoadSucceed  list size:");
            sb.append(list != null ? list.size() : 0);
            com.byazt.orw.ix.ix("TTMediationSDK", sb.toString());
            ix(list);
            return null;
        }
        int intValue = pluginValueSet.intValue(8014);
        String stringValue = pluginValueSet.stringValue(8015);
        com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed loader : callLoaderFail  code:" + intValue + " msg:" + stringValue);
        st(intValue, stringValue);
        return null;
    }
}
