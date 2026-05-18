package com.kwad.components.offline.api.core.adInnerEc.fullAdLive;

import android.view.ViewGroup;
import androidx.annotation.Keep;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.info.HostLiveInfo;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.listener.IHostLivePlayerCompleteListener;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.listener.IHostLivePlayerErrorListener;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.listener.IHostLivePlayerStateChangeListener;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.listener.IHostLiveUrlSwitchListener;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IHostLivePlayer {
    void addLivePlayerErrorListener(IHostLivePlayerErrorListener iHostLivePlayerErrorListener);

    void addLiveUrlSwitchListener(IHostLiveUrlSwitchListener iHostLiveUrlSwitchListener);

    void addOnCompletionListener(IHostLivePlayerCompleteListener iHostLivePlayerCompleteListener);

    void addStateChangeListener(IHostLivePlayerStateChangeListener iHostLivePlayerStateChangeListener);

    void destroy();

    long getPlayDurationMs();

    void intLivePlayer(ViewGroup viewGroup, HostLiveInfo hostLiveInfo);

    boolean isBuffering();

    boolean isPlaying();

    void removeLivePlayerErrorListener(IHostLivePlayerErrorListener iHostLivePlayerErrorListener);

    void removeLiveUrlSwitchListener(IHostLiveUrlSwitchListener iHostLiveUrlSwitchListener);

    void removeOnCompletionListener(IHostLivePlayerCompleteListener iHostLivePlayerCompleteListener);

    void removeStateChangeListener(IHostLivePlayerStateChangeListener iHostLivePlayerStateChangeListener);

    void restartPlay(int i);

    void setMuted(boolean z);

    void setPlayerReleaseReason(int i);

    void setVolume(float f, float f2);

    void startPlay();

    void stopPlay();
}
