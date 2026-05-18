package com.kwad.components.core.page.d;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.widget.FeedVideoView;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends Presenter {
    private int adk;
    private FeedVideoView adl;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        final com.kwad.components.core.page.recycle.e eVar = (com.kwad.components.core.page.recycle.e) Sr();
        KsAdVideoPlayConfig build = new KsAdVideoPlayConfig.Builder().videoSoundEnable(eVar.adTemplate.mIsAudioEnable).build();
        FeedVideoView feedVideoView = (FeedVideoView) getRootView();
        this.adl = feedVideoView;
        feedVideoView.d(com.kwad.sdk.core.response.b.c.ex(eVar.adTemplate));
        this.adl.a(build, eVar.Qd);
        this.adl.setVisibility(0);
        final AdInfo eM = com.kwad.sdk.core.response.b.e.eM(eVar.adTemplate);
        this.adl.setOnEndBtnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.d.b.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    if (com.kwad.sdk.core.response.b.a.aJ(eM)) {
                        if (eVar.Qd != null) {
                            com.kwad.components.core.e.d.a.a(new a.C0705a(b.this.getActivity()).as(false).at(false).ax(true).aF(eVar.adTemplate).av(false));
                            com.kwad.sdk.core.adlog.c.a(eVar.adTemplate, 50, b.this.adl.getTouchCoords());
                            return;
                        }
                        return;
                    }
                    RecyclerView recyclerView = eVar.aeO;
                    if (recyclerView == null || recyclerView.getAdapter() == null || eVar.aeO.getAdapter().getItemCount() <= 1) {
                        return;
                    }
                    eVar.aeO.scrollToPosition(1);
                    com.kwad.sdk.core.adlog.c.a(eVar.adTemplate, 50, b.this.adl.getTouchCoords());
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        if (com.kwad.sdk.core.response.b.a.au(eM)) {
            this.adl.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.d.b.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    try {
                        if (com.kwad.sdk.core.response.b.a.aJ(eM)) {
                            if (eVar.Qd != null) {
                                com.kwad.components.core.e.d.a.a(new a.C0705a(b.this.getActivity()).as(false).at(false).ax(true).aF(eVar.adTemplate).av(false));
                                com.kwad.sdk.core.adlog.c.a(eVar.adTemplate, 171, b.this.adl.getTouchCoords());
                                return;
                            }
                            return;
                        }
                        RecyclerView recyclerView = eVar.aeO;
                        if (recyclerView == null || recyclerView.getAdapter() == null || eVar.aeO.getAdapter().getItemCount() <= 1) {
                            return;
                        }
                        eVar.aeO.scrollToPosition(1);
                        com.kwad.sdk.core.adlog.c.a(eVar.adTemplate, 171, b.this.adl.getTouchCoords());
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }
            });
        }
        this.adl.setWindowFullScreenListener(new FeedVideoView.a() { // from class: com.kwad.components.core.page.d.b.3
            @Override // com.kwad.components.core.widget.FeedVideoView.a
            public final void ug() {
                RecyclerView recyclerView = eVar.aeO;
                if (recyclerView != null) {
                    b.this.adk = recyclerView.computeVerticalScrollOffset();
                }
            }

            @Override // com.kwad.components.core.widget.FeedVideoView.a
            public final void uh() {
                RecyclerView recyclerView = eVar.aeO;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(b.this.adk);
                }
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.adl.release();
    }
}
