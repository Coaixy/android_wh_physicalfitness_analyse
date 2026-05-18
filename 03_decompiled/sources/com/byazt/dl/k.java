package com.byazt.dl;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 244, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class k {

    public interface st<T> {
        T st();

        boolean st(T t);
    }

    @com.byazt.od.st(st = {0, 1, 244, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix<T> implements st<T> {
        public int ix;
        public final Object[] st;

        public ix(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.st = new Object[i];
        }

        private boolean ix(T t) {
            for (int i = 0; i < this.ix; i++) {
                if (this.st[i] == t) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.byazt.dl.k.st
        public T st() {
            int i = this.ix;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.st;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.ix = i - 1;
            return t;
        }

        @Override // com.byazt.dl.k.st
        public boolean st(T t) {
            if (!ix(t)) {
                int i = this.ix;
                Object[] objArr = this.st;
                if (i >= objArr.length) {
                    return false;
                }
                objArr[i] = t;
                this.ix = i + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }
    }
}
