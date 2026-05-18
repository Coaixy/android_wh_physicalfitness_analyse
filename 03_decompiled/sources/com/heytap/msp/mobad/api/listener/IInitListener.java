package com.heytap.msp.mobad.api.listener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IInitListener {
    public static final IInitListener NONE = new IInitListener() { // from class: com.heytap.msp.mobad.api.listener.IInitListener.1
        @Override // com.heytap.msp.mobad.api.listener.IInitListener
        public void onFailed(String str) {
        }

        @Override // com.heytap.msp.mobad.api.listener.IInitListener
        public void onSuccess() {
        }
    };

    void onFailed(String str);

    void onSuccess();
}
