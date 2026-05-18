package com.zjwh.android_wh_physicalfitness.entity.config;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MockConfigBean {
    public static final String SP_KEY_MOCK_DATA = "sp_key_mock_data";
    public static final int TIP_TYPE_CANCLE = 2;
    public static final int TIP_TYPE_FORCE = 3;
    public static final int TIP_TYPE_NONE = 1;
    private int hookType;
    private List<String> mockList;
    private int mockType;
    private int virtualType;

    public int getHookType() {
        return this.hookType;
    }

    public List<String> getMockList() {
        return this.mockList;
    }

    public int getMockType() {
        return this.mockType;
    }

    public int getVirtualType() {
        return this.virtualType;
    }

    public void setHookType(int hookType) {
        this.hookType = hookType;
    }

    public void setMockList(List<String> mockList) {
        this.mockList = mockList;
    }

    public void setMockType(int mockType) {
        this.mockType = mockType;
    }

    public void setVirtualType(int virtualType) {
        this.virtualType = virtualType;
    }
}
