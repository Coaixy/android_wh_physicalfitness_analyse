package com.mob.mcl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class BusinessMessageCallback implements BusinessMessageListener {
    public static final int STATUS_NO_RECEIVED = 0;
    public static final int STATUS_RECEIVED = 1;

    public abstract void messageReceived(int i, int i2, String str, String str2);

    @Override // com.mob.mcl.BusinessMessageListener
    public void messageReceived(int i, String str, String str2) {
    }
}
