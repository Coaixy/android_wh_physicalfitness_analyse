package com.kwad.components.ad.reward.l;

import androidx.annotation.Nullable;
import com.kwad.sdk.utils.ac;
import java.util.Observable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b extends Observable implements c, com.kwad.sdk.core.b {
    private boolean BU = false;
    protected String BV;
    protected String BW;

    private boolean kX() {
        return this.BU;
    }

    private void kY() {
        setChanged();
        notifyObservers(Boolean.valueOf(this.BU));
    }

    public boolean isCompleted() {
        return kX();
    }

    public final void kT() {
        if (this.BU) {
            return;
        }
        this.BU = true;
        kY();
    }

    public final void kU() {
        if (this.BU) {
            this.BU = false;
            kY();
        }
    }

    @Override // com.kwad.components.ad.reward.l.c
    public final String kV() {
        return this.BV;
    }

    @Override // com.kwad.components.ad.reward.l.c
    public final String kW() {
        return this.BW;
    }

    public void parseJson(@Nullable JSONObject jSONObject) {
        try {
            this.BU = jSONObject.optBoolean("selfCompleted");
        } catch (Throwable unused) {
        }
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, "selfCompleted", this.BU);
        return jSONObject;
    }
}
