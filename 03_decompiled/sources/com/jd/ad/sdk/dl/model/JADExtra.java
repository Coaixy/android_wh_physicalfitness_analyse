package com.jd.ad.sdk.dl.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class JADExtra implements IJADExtra {
    private double price = 0.0d;

    @Override // com.jd.ad.sdk.dl.model.IJADExtra
    public int getPrice() {
        return (int) Math.round(this.price);
    }

    public void setPrice(double d) {
        this.price = d;
    }
}
