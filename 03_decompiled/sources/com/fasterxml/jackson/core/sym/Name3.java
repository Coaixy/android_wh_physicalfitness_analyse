package com.fasterxml.jackson.core.sym;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class Name3 extends Name {
    private final int q1;
    private final int q2;
    private final int q3;

    public Name3(String str, int i, int i2, int i3, int i4) {
        super(str, i);
        this.q1 = i2;
        this.q2 = i3;
        this.q3 = i4;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i, int i2) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i, int i2, int i3) {
        return this.q1 == i && this.q2 == i2 && this.q3 == i3;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i) {
        return i == 3 && iArr[0] == this.q1 && iArr[1] == this.q2 && iArr[2] == this.q3;
    }
}
