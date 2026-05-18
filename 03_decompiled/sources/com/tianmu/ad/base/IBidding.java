package com.tianmu.ad.base;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IBidding {
    int getBidFloor();

    int getBidPrice();

    void sendLossNotice(int i, int i2);

    void sendWin();

    void sendWinNotice(int i);
}
