package com.hihonor.adsdk.base.widget.a;

import android.content.Context;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.widget.a.c.a;
import com.hihonor.adsdk.base.widget.base.AdFlagCloseView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class c<VH extends a> {
    protected final BaseAd hnadsa;
    private final com.hihonor.adsdk.base.widget.a.a hnadsb = new com.hihonor.adsdk.base.widget.a.a();

    public static abstract class a {
        protected final View hnadsa;
        protected AdFlagCloseView hnadsb;
        protected View.OnClickListener hnadsc;

        public a(View view) {
            this.hnadsa = view;
        }

        public AdFlagCloseView hnadsa() {
            return this.hnadsb;
        }

        public View hnadsb() {
            return this.hnadsa;
        }

        public void hnadsc() {
        }

        public void hnadsd() {
        }

        @Nullable
        public <T extends View> T hnadsa(@IdRes int i) {
            View view = this.hnadsa;
            if (view == null) {
                return null;
            }
            return (T) view.findViewById(i);
        }

        public void hnadsa(View.OnClickListener onClickListener) {
            this.hnadsc = onClickListener;
        }

        public void hnadsa(View view) {
            View.OnClickListener onClickListener = this.hnadsc;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public c(@NonNull BaseAd baseAd) {
        this.hnadsa = baseAd;
    }

    public abstract VH hnadsa(@NonNull Context context);

    public void hnadsa() {
        this.hnadsb.hnadsa();
    }

    public abstract void hnadsa(@NonNull VH vh);

    public void hnadsb(b bVar) {
        if (this.hnadsb.hnadsa(bVar)) {
            this.hnadsb.unregisterObserver(bVar);
        }
    }

    public void hnadsa(b bVar) {
        if (this.hnadsb.hnadsa(bVar)) {
            return;
        }
        this.hnadsb.registerObserver(bVar);
    }
}
