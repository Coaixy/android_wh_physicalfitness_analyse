package com.kwad.components.offline.api.core.adInnerEc.longconnection;

import androidx.annotation.Keep;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.LongConnectStatusListener;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ILiveLongConnection {
    void attached();

    void detached();

    void disconnect();

    void init();

    void registerLongConnectStatusListener(LongConnectStatusListener longConnectStatusListener);

    void registerSCMessageListener(SCMessageListener sCMessageListener);

    void release();

    void resume();

    void unregisterLongConnectStatusListener(LongConnectStatusListener longConnectStatusListener);

    void unregisterSCMessageListener(SCMessageListener sCMessageListener);

    boolean updateSocketData(String str);

    boolean updateStartPlayData(String str);
}
