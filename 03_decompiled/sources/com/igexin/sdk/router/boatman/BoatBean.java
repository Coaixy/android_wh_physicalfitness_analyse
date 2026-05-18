package com.igexin.sdk.router.boatman;

import com.igexin.sdk.router.boatman.receive.IBoatResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class BoatBean {
    private Object bag;
    private IBoatResult listener;

    public BoatBean() {
    }

    public Object getBag() {
        return this.bag;
    }

    public IBoatResult getListener() {
        return this.listener;
    }

    public void setBag(Object obj) {
        this.bag = obj;
    }

    public void setListener(IBoatResult iBoatResult) {
        this.listener = iBoatResult;
    }

    public BoatBean(Object obj, IBoatResult iBoatResult) {
        this.bag = obj;
        this.listener = iBoatResult;
    }
}
