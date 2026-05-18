package com.xbeaconLibrary;

import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface XBeaconConnectListener {
    void onWriteDone();

    void onxBeaconCharacteristicChanged(UUID uuid);

    void onxBeaconConnect(UUID uuid, int i, int i2, int i3, int i4, int i5, int i6);

    void onxBeaconDisConnect(int i);
}
