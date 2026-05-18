package com.kwad.components.core.innerEc.live.b.a;

import com.kwad.components.core.innerEc.live.a.e;
import com.kwad.components.core.innerEc.live.a.p;
import com.kwad.components.core.innerEc.live.config.net.g;
import com.kwad.components.core.innerEc.live.widget.h;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILiveBindOwner;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ILiveLongConnection;
import com.kwad.sdk.api.core.fragment.KsFragment;
import com.kwad.sdk.core.response.model.AdResultData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.sdk.mvp.a {
    public String Ta;
    public com.kwad.components.core.innerEc.live.base.a Uc;
    public KsFragment Ue;
    public ILiveBindOwner Uf;
    public com.kwad.components.core.widget.a.b Ug;
    public com.kwad.components.core.innerEc.live.config.b Uh;
    public com.kwad.components.core.innerEc.live.end.a Ui;
    public ILiveLongConnection Uj;
    public com.kwad.components.core.innerEc.live.video.a.b Uk;
    public com.kwad.components.core.innerEc.live.c.a Ul;
    public com.kwad.components.core.innerEc.live.end.a Um;
    public h Un;
    public com.kwad.sdk.g.b<Object, Object> Up;
    public com.kwad.sdk.g.b<Object, Object> Ur;
    public com.kwad.components.core.innerEc.live.d.b Us;
    public p Ut;
    public e Uu;
    public AdResultData mAdResultData;
    public List<com.kwad.components.core.k.a> Ud = new ArrayList();
    public g Uo = new g();
    public List<com.kwad.sdk.g.b<Object, Object>> Uq = new ArrayList();
    public String SZ = "0";
    public boolean Uv = true;

    @Override // com.kwad.sdk.mvp.a
    public final void release() {
        this.Ul.destroy();
        this.Uf.release();
    }
}
