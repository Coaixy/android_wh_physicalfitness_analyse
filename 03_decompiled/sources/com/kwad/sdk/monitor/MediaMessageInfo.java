package com.kwad.sdk.monitor;

import com.ksad.json.annotation.KsJson;
import java.io.Serializable;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MediaMessageInfo extends com.kwad.sdk.commercial.c.a {
    public String MJ;
    public String bie;
    public String bif;
    public int big;

    @KsJson
    public static class MediaPermissionInfo extends com.kwad.sdk.core.response.a.a implements Serializable {
        private static final long serialVersionUID = 2237785211846936343L;
        public int canReadICCID;
        public int canReadInstalledPackages;
        public int canReadLocation;
        public int canReadMacAddress;
        public int canReadNearbyWifiList;
        public int canUseMacAddress;
        public int canUseNetworkState;
        public int canUseOaid;
        public int canUsePhoneState;
        public int canUseStoragePermission;
        public int getAndroidId;
        public int getImei;
        public int getImeis;
        public int getInstalledPackages;
        public int getKsLocation;
        public int getLocation;
        public int getMacAddress;
        public int getOaid;
    }

    public static MediaMessageInfo Sm() {
        return new MediaMessageInfo();
    }

    public final MediaMessageInfo eY(int i) {
        this.big = 2;
        return this;
    }

    public final MediaMessageInfo hf(String str) {
        this.MJ = str;
        return this;
    }

    public final MediaMessageInfo hg(String str) {
        this.bie = str;
        return this;
    }

    public final MediaMessageInfo hh(String str) {
        this.bif = str;
        return this;
    }
}
