package com.zjwh.android_wh_physicalfitness.view.swapeback;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class DecelerateAnimator extends ValueAnimator {
    private final float DECELERATION_RATE;
    private final float INFLEXION;
    private final boolean isBouncing;
    private boolean isOutside;
    private final float mBounceCoeff;
    private float mBounceDistance;
    private long mBounceDuration;
    private final DecelerateEvaluator mDecelerateEvaluator;
    private float mDistance;
    private long mDuration;
    private float mFinalValue;
    private float mFlingFriction;
    private float mFlingFrictionRatio;
    private float mFrictionCoeff;
    private float mInitialValue;
    private float mOriginalDistance;
    private long mOriginalDuration;
    private final float mPhysicalCoeff;

    public class DecelerateEvaluator implements TypeEvaluator<Float> {
        private float getDistance(float fraction, long duration, float distance, float frictionCoeff) {
            return distance - (DecelerateAnimator.this.getDistanceByDuration((long) ((1.0f - fraction) * duration), frictionCoeff) * Math.signum(distance));
        }

        private DecelerateEvaluator() {
        }

        @Override // android.animation.TypeEvaluator
        public Float evaluate(float fraction, Float startValue, Float endValue) {
            if (!DecelerateAnimator.this.isBouncing) {
                float distance = getDistance(fraction, DecelerateAnimator.this.getDuration(), DecelerateAnimator.this.mDistance, DecelerateAnimator.this.mFrictionCoeff);
                if (!DecelerateAnimator.this.isOutside || ((distance - endValue.floatValue()) + startValue.floatValue()) * DecelerateAnimator.this.mDistance <= 0.0f) {
                    return Float.valueOf(startValue.floatValue() + distance);
                }
                if (fraction > 0.0f && fraction < 1.0f) {
                    DecelerateAnimator.this.end();
                }
                return endValue;
            }
            if (!DecelerateAnimator.this.isOutside) {
                return Float.valueOf(startValue.floatValue() + getDistance(fraction, DecelerateAnimator.this.getDuration(), DecelerateAnimator.this.mDistance, DecelerateAnimator.this.mFrictionCoeff));
            }
            float duration = (DecelerateAnimator.this.mBounceDuration * 1.0f) / DecelerateAnimator.this.getDuration();
            if (fraction <= 1.0f - duration) {
                return Float.valueOf(startValue.floatValue() + getDistance((fraction * DecelerateAnimator.this.getDuration()) / DecelerateAnimator.this.mOriginalDuration, DecelerateAnimator.this.mOriginalDuration, DecelerateAnimator.this.mOriginalDistance, 1.0f));
            }
            if (fraction <= 1.0f - (duration / 2.0f)) {
                return Float.valueOf(endValue.floatValue() + getDistance((((fraction + duration) - 1.0f) * 2.0f) / duration, DecelerateAnimator.this.mBounceDuration / 2, DecelerateAnimator.this.mBounceDistance, DecelerateAnimator.this.mFrictionCoeff));
            }
            return Float.valueOf(endValue.floatValue() + getDistance(((1.0f - fraction) * 2.0f) / duration, DecelerateAnimator.this.mBounceDuration / 2, DecelerateAnimator.this.mBounceDistance, DecelerateAnimator.this.mFrictionCoeff));
        }
    }

    public DecelerateAnimator(Context context) {
        this(context, 10.0f, true);
    }

    private void reset() {
        this.isOutside = false;
        this.mFrictionCoeff = 1.0f;
        this.mBounceDuration = 0L;
        this.mBounceDistance = 0.0f;
        this.mOriginalDuration = 0L;
        this.mOriginalDistance = 0.0f;
        this.mFlingFriction = ViewConfiguration.getScrollFriction() * this.mFlingFrictionRatio;
    }

    private void resetFlingFriction(float distance, long duration) {
        this.mFlingFriction = (float) Math.abs(distance / (Math.pow(duration / 1000.0f, 2.358201742172241d) * this.mPhysicalCoeff));
    }

    public float getDistanceByDuration(long duration) {
        return getDistanceByDuration(duration, 1.0f);
    }

    public float getDistanceByVelocity(float velocity) {
        return getDistanceByVelocity(velocity, 1.0f);
    }

    public long getDurationByDistance(float distance) {
        return getDurationByDistance(distance, 1.0f);
    }

    public long getDurationByVelocity(float velocity) {
        return getDurationByVelocity(velocity, 1.0f);
    }

    public float getVelocityByDistance(float distance) {
        return getVelocityByDistance(distance, 1.0f);
    }

    public float reviseDistance(float distance, float startValue, float modulus) {
        if (modulus == 0.0f) {
            return distance;
        }
        float f = (startValue + distance) - (((int) (r4 / modulus)) * modulus);
        if (f == 0.0f) {
            return distance;
        }
        float f2 = 2.0f * f;
        return f2 < (-modulus) ? (distance - f) - modulus : f2 < modulus ? distance - f : (distance - f) + modulus;
    }

    public void setFlingFrictionRatio(float ratio) {
        if (ratio > 0.0f) {
            this.mFlingFrictionRatio = ratio;
        }
    }

    public void startAnimator(float startValue, float finalValue, long maxDuration) {
        reset();
        this.mInitialValue = startValue;
        float f = finalValue - startValue;
        this.mDistance = f;
        if (f == 0.0f) {
            return;
        }
        this.mFinalValue = finalValue;
        long durationByDistance = getDurationByDistance(f);
        this.mDuration = durationByDistance;
        if (durationByDistance > maxDuration) {
            resetFlingFriction(this.mDistance, maxDuration);
            this.mDuration = maxDuration;
        }
        startAnimator();
    }

    public void startAnimator_Distance(float startValue, float distance, float modulus) {
        startAnimator_Distance(startValue, 0.0f, 0.0f, distance, modulus);
    }

    public void startAnimator_Velocity(float startValue, float velocity, float modulus) {
        startAnimator_Velocity(startValue, 0.0f, 0.0f, velocity, modulus);
    }

    public DecelerateAnimator(Context context, float bounceCoeff) {
        this(context, bounceCoeff, true);
    }

    public float getDistanceByDuration(long duration, float frictionCoeff) {
        if (duration > 0) {
            return (float) (Math.pow(duration / 1000.0f, 2.358201742172241d) * this.mFlingFriction * frictionCoeff * this.mPhysicalCoeff);
        }
        return 0.0f;
    }

    public float getDistanceByVelocity(float velocity, float frictionCoeff) {
        if (velocity != 0.0f) {
            return (float) (Math.pow((Math.abs(velocity / 4.0f) * 0.35f) / ((this.mFlingFriction * frictionCoeff) * this.mPhysicalCoeff), 1.7362676463664735d) * this.mFlingFriction * frictionCoeff * this.mPhysicalCoeff * Math.signum(velocity));
        }
        return 0.0f;
    }

    public long getDurationByDistance(float distance, float frictionCoeff) {
        if (distance != 0.0f) {
            return (long) (Math.pow(Math.abs(distance) / ((this.mFlingFriction * frictionCoeff) * this.mPhysicalCoeff), 0.4240519404411316d) * 1000.0d);
        }
        return 0L;
    }

    public long getDurationByVelocity(float velocity, float frictionCoeff) {
        if (velocity != 0.0f) {
            return (long) (Math.pow((Math.abs(velocity / 4.0f) * 0.35f) / ((this.mFlingFriction * frictionCoeff) * this.mPhysicalCoeff), 0.7362676463664736d) * 1000.0d);
        }
        return 0L;
    }

    public float getVelocityByDistance(float distance, float frictionCoeff) {
        if (distance != 0.0f) {
            return (float) (((((Math.pow(Math.abs(distance) / ((this.mFlingFriction * frictionCoeff) * this.mPhysicalCoeff), 0.5759480700413456d) * this.mFlingFriction) * frictionCoeff) * this.mPhysicalCoeff) / 0.3499999940395355d) * 4.0d * Math.signum(distance));
        }
        return 0.0f;
    }

    public void startAnimator_Distance(float startValue, float minValue, float maxValue, float distance, float modulus) {
        reset();
        this.mInitialValue = startValue;
        float reviseDistance = reviseDistance(distance, startValue, modulus);
        this.mDistance = reviseDistance;
        if (reviseDistance == 0.0f) {
            return;
        }
        float f = startValue + reviseDistance;
        this.mFinalValue = f;
        if (maxValue <= minValue || (f >= minValue && f <= maxValue)) {
            this.mDuration = getDurationByDistance(reviseDistance);
            startAnimator();
        }
    }

    public void startAnimator_Velocity(float startValue, float minValue, float maxValue, float velocity, float modulus) {
        reset();
        this.mInitialValue = startValue;
        float reviseDistance = reviseDistance(getDistanceByVelocity(velocity), startValue, modulus);
        float f = startValue + reviseDistance;
        if (maxValue <= minValue || (f >= minValue && f <= maxValue)) {
            this.mFinalValue = f;
            this.mDistance = reviseDistance;
            this.mDuration = getDurationByDistance(reviseDistance);
        } else {
            float f2 = f < minValue ? minValue : maxValue;
            this.mFinalValue = f2;
            if ((startValue < minValue && f < minValue) || (startValue > maxValue && f > maxValue)) {
                float f3 = this.mBounceCoeff;
                this.mFrictionCoeff = f3;
                float f4 = f2 - startValue;
                this.mDistance = f4;
                this.mDuration = getDurationByDistance(f4, f3);
            } else if (this.isBouncing) {
                this.isOutside = true;
                this.mOriginalDistance = reviseDistance;
                this.mOriginalDuration = getDurationByDistance(reviseDistance);
                float velocityByDistance = getVelocityByDistance(f - this.mFinalValue);
                float f5 = this.mBounceCoeff;
                this.mFrictionCoeff = f5;
                long durationByVelocity = getDurationByVelocity(velocityByDistance, f5);
                this.mBounceDuration = durationByVelocity;
                this.mBounceDistance = getDistanceByDuration(durationByVelocity / 2, this.mFrictionCoeff) * Math.signum(velocityByDistance);
                this.mDuration = (this.mOriginalDuration - getDurationByDistance(f - this.mFinalValue)) + this.mBounceDuration;
            } else {
                this.isOutside = true;
                this.mDistance = reviseDistance;
                this.mDuration = getDurationByDistance(reviseDistance);
            }
        }
        startAnimator();
    }

    public DecelerateAnimator(Context context, boolean bouncing) {
        this(context, 10.0f, bouncing);
    }

    public DecelerateAnimator(Context context, float bounceCoeff, boolean bouncing) {
        this.DECELERATION_RATE = 2.3582017f;
        this.INFLEXION = 0.35f;
        this.mFlingFrictionRatio = 1.0f;
        this.mBounceCoeff = bounceCoeff;
        this.isBouncing = bouncing;
        this.mDecelerateEvaluator = new DecelerateEvaluator();
        this.mPhysicalCoeff = context.getResources().getDisplayMetrics().density * 9.80665f * 5291.328f;
        setInterpolator(new LinearInterpolator());
    }

    public void startAnimator(float startValue, float minFinalValue, float maxFinalValue, float velocity) {
        if (minFinalValue < maxFinalValue) {
            reset();
            this.mInitialValue = startValue;
            float distanceByVelocity = getDistanceByVelocity(velocity);
            float f = startValue + distanceByVelocity;
            if (f >= minFinalValue && f <= maxFinalValue) {
                if (f * 2.0f >= minFinalValue + maxFinalValue) {
                    minFinalValue = maxFinalValue;
                }
                this.mFinalValue = minFinalValue;
                float f2 = minFinalValue - startValue;
                this.mDistance = f2;
                this.mDuration = getDurationByDistance(f2);
            } else {
                float f3 = f < minFinalValue ? minFinalValue : maxFinalValue;
                this.mFinalValue = f3;
                if ((startValue < minFinalValue && f < minFinalValue) || (startValue > maxFinalValue && f > maxFinalValue)) {
                    float f4 = this.mBounceCoeff;
                    this.mFrictionCoeff = f4;
                    float f5 = f3 - startValue;
                    this.mDistance = f5;
                    this.mDuration = getDurationByDistance(f5, f4);
                } else if (this.isBouncing) {
                    this.isOutside = true;
                    this.mOriginalDistance = distanceByVelocity;
                    this.mOriginalDuration = getDurationByDistance(distanceByVelocity);
                    float velocityByDistance = getVelocityByDistance(f - this.mFinalValue);
                    float f6 = this.mBounceCoeff;
                    this.mFrictionCoeff = f6;
                    long durationByVelocity = getDurationByVelocity(velocityByDistance, f6);
                    this.mBounceDuration = durationByVelocity;
                    this.mBounceDistance = getDistanceByDuration(durationByVelocity / 2, this.mFrictionCoeff) * Math.signum(velocityByDistance);
                    this.mDuration = (this.mOriginalDuration - getDurationByDistance(f - this.mFinalValue)) + this.mBounceDuration;
                } else {
                    this.isOutside = true;
                    this.mDistance = distanceByVelocity;
                    this.mDuration = getDurationByDistance(distanceByVelocity);
                }
            }
            startAnimator();
            return;
        }
        throw new ArithmeticException("maxFinalValue must be larger than minFinalValue!");
    }

    private void startAnimator() {
        setFloatValues(this.mInitialValue, this.mFinalValue);
        setEvaluator(this.mDecelerateEvaluator);
        setDuration(this.mDuration);
        start();
    }
}
