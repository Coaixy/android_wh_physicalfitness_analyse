package com.miui.zeus.mimo.sdk.track.info;

import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum AdEvent {
    VIEW(s.d(new byte[]{78, 8, 1, 65}, "8ad63b")),
    CLICK(s.d(new byte[]{80, 92, 93, 87, 91}, "30440a")),
    CLOSE,
    SKIP,
    POPUP_WINDOW_VIEW,
    POPUP_WINDOW_QUIT,
    POPUP_WINDOW_CONTINUE,
    END_PAGE_VIEW,
    WIN,
    LOSS,
    TYPE_DOWNLOAD_SOURCE_MIMO_SDK_NATIVE,
    MIMO_SDK_DOWNLOAD_CANCEL,
    MIMO_SDK_DOWNLOAD_PAUSE,
    MIMO_SDK_DOWNLOAD_CONTINUE,
    VIDEO_START,
    VIDEO_Q1,
    VIDEO_Q2,
    VIDEO_Q3,
    VIDEO_PAUSE,
    VIDEO_RESUME,
    VIDEO_FINISH,
    PIC_START,
    PIC_FINISH,
    APP_LAUNCH_START_PACKAGENAME,
    APP_LAUNCH_SUCCESS_PACKAGENAME,
    APP_LAUNCH_FAIL_PACKAGENAME,
    APP_LAUNCH_START_DEEPLINK,
    APP_LAUNCH_SUCCESS_DEEPLINK,
    APP_LAUNCH_FAIL_DEEPLINK,
    APP_H5_LAUNCH_START,
    APP_H5_LAUNCH_SUCCESS,
    APP_H5_LAUNCH_FAIL,
    REWARD_SUCCESS,
    CONFIRM_POPUP_WINDOW_VIEW,
    CONFIRM_POPUP_WINDOW_QUIT,
    CUSTOM_POPUP_WINDOW_VIEW,
    CUSTOM_POPUP_WINDOW_CANCEL;

    private String customName;

    public String getName() {
        String str = this.customName;
        return str != null ? str : name();
    }

    AdEvent(String str) {
        this.customName = str;
    }
}
