package com.byazt.tmb;

import android.util.SparseArray;
import android.view.View;
import com.byazt.rv.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 167, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public View ax;
    public int c;
    public boolean ek;
    public String jf;
    public String q;
    public View t;
    public String x;
    public float st = -1.0f;
    public float ix = -1.0f;
    public float l = -1.0f;
    public float k = -1.0f;
    public long eb = -1;
    public long re = -1;
    public int mi = -1;
    public int dm = -1;
    public int lg = -1024;
    public boolean m = true;
    public int v = 0;
    public int sl = 0;
    public byte e = 0;
    public byte iy = -1;
    public boolean f = false;
    public int g = -1;
    public SparseArray<k.st> i = new SparseArray<>();
    public List<Integer> p = new ArrayList();
    public boolean dw = false;

    public List<Integer> ax() {
        return this.p;
    }

    public boolean dm() {
        return this.m;
    }

    public long e() {
        return this.re;
    }

    public int eb() {
        return this.mi;
    }

    public long ek() {
        return this.eb;
    }

    public float f() {
        return this.ix;
    }

    public float g() {
        return this.k;
    }

    public int i() {
        return this.g;
    }

    public byte ix() {
        return this.e;
    }

    public float iy() {
        return this.st;
    }

    public String jf() {
        return this.q;
    }

    public boolean k() {
        return this.c == 2;
    }

    public byte l() {
        return this.iy;
    }

    public View lg() {
        return this.t;
    }

    public View m() {
        return this.ax;
    }

    public int mi() {
        return this.lg;
    }

    public String p() {
        return this.jf;
    }

    public float q() {
        return this.l;
    }

    public int re() {
        return this.dm;
    }

    public int sl() {
        return this.sl;
    }

    public void st(boolean z) {
        this.dw = z;
    }

    public SparseArray<k.st> t() {
        return this.i;
    }

    public int v() {
        return this.v;
    }

    public String x() {
        return this.x;
    }

    public void eb(int i) {
        this.v = i;
    }

    public void ix(byte b) {
        this.iy = b;
    }

    public void k(int i) {
        this.lg = i;
    }

    public void l(int i) {
        this.dm = i;
    }

    public void mi(int i) {
        this.g = i;
    }

    public void re(int i) {
        this.sl = i;
    }

    public boolean st() {
        return this.dw;
    }

    public void ix(int i) {
        this.mi = i;
    }

    public void k(float f) {
        this.k = f;
    }

    public void l(float f) {
        this.l = f;
    }

    public void st(byte b) {
        this.e = b;
    }

    public void ix(boolean z) {
        this.m = z;
    }

    public void k(boolean z) {
        this.f = z;
    }

    public void l(boolean z) {
        this.ek = z;
    }

    public void st(int i) {
        this.c = i;
    }

    public void ix(View view) {
        this.ax = (View) new WeakReference(view).get();
    }

    public void l(String str) {
        this.x = str;
    }

    public void st(View view) {
        this.t = (View) new WeakReference(view).get();
    }

    public void ix(long j) {
        this.re = j;
    }

    public void st(SparseArray<k.st> sparseArray) {
        this.i = sparseArray;
    }

    public void ix(float f) {
        this.ix = f;
    }

    public void st(long j) {
        this.eb = j;
    }

    public void ix(String str) {
        this.jf = str;
    }

    public void st(float f) {
        this.st = f;
    }

    public void st(String str) {
        this.q = str;
    }
}
