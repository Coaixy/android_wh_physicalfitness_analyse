package com.kwad.components.core.n;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.sdk.mvp.a {
    public List<com.kwad.components.core.n.a.a> aaL = new ArrayList();

    @NonNull
    private final b<?> aaM;

    @NonNull
    public final Context mContext;

    @NonNull
    public final View mRootView;

    public a(b<?> bVar) {
        this.aaM = bVar;
        this.mContext = bVar.mContext;
        this.mRootView = bVar.mRootView;
    }

    @Deprecated
    public final Activity getActivity() {
        return this.aaM.getActivity();
    }

    public final void iH() {
        this.aaM.finish();
    }

    @Override // com.kwad.sdk.mvp.a
    public void release() {
        this.aaL.clear();
    }
}
