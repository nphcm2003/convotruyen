package com.wdullaer.materialdatetimepicker.time;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.timepicker.TimeModel;
import com.wdullaer.materialdatetimepicker.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class RadialPickerLayout extends FrameLayout implements View.OnTouchListener {
    private static final int AM = 0;
    private static final int HOUR_INDEX = 0;
    private static final int HOUR_VALUE_TO_DEGREES_STEP_SIZE = 30;
    private static final int MINUTE_INDEX = 1;
    private static final int MINUTE_VALUE_TO_DEGREES_STEP_SIZE = 6;
    private static final int PM = 1;
    private static final int SECOND_INDEX = 2;
    private static final int SECOND_VALUE_TO_DEGREES_STEP_SIZE = 6;
    private static final String TAG = "RadialPickerLayout";
    private static final int VISIBLE_DEGREES_STEP_SIZE = 30;
    private final int TAP_TIMEOUT;
    private final int TOUCH_SLOP;
    private AccessibilityManager mAccessibilityManager;
    private AmPmCirclesView mAmPmCirclesView;
    private CircleView mCircleView;
    private TimePickerController mController;
    private int mCurrentItemShowing;
    private Timepoint mCurrentTime;
    private boolean mDoingMove;
    private boolean mDoingTouch;
    private int mDownDegrees;
    private float mDownX;
    private float mDownY;
    private View mGrayBox;
    private Handler mHandler;
    private RadialSelectorView mHourRadialSelectorView;
    private RadialTextsView mHourRadialTextsView;
    private boolean mInputEnabled;
    private boolean mIs24HourMode;
    private int mIsTouchingAmOrPm;
    private Timepoint mLastValueSelected;
    private OnValueSelectedListener mListener;
    private RadialSelectorView mMinuteRadialSelectorView;
    private RadialTextsView mMinuteRadialTextsView;
    private RadialSelectorView mSecondRadialSelectorView;
    private RadialTextsView mSecondRadialTextsView;
    private int[] mSnapPrefer30sMap;
    private boolean mTimeInitialized;
    private AnimatorSet mTransition;

    public interface OnValueSelectedListener {
        void advancePicker(int i);

        void enablePicker();

        void onValueSelected(Timepoint timepoint);
    }

    public RadialPickerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsTouchingAmOrPm = -1;
        this.mHandler = new Handler();
        setOnTouchListener(this);
        this.TOUCH_SLOP = ViewConfiguration.get(context).getScaledTouchSlop();
        this.TAP_TIMEOUT = ViewConfiguration.getTapTimeout();
        this.mDoingMove = false;
        CircleView circleView = new CircleView(context);
        this.mCircleView = circleView;
        addView(circleView);
        AmPmCirclesView amPmCirclesView = new AmPmCirclesView(context);
        this.mAmPmCirclesView = amPmCirclesView;
        addView(amPmCirclesView);
        RadialSelectorView radialSelectorView = new RadialSelectorView(context);
        this.mHourRadialSelectorView = radialSelectorView;
        addView(radialSelectorView);
        RadialSelectorView radialSelectorView2 = new RadialSelectorView(context);
        this.mMinuteRadialSelectorView = radialSelectorView2;
        addView(radialSelectorView2);
        RadialSelectorView radialSelectorView3 = new RadialSelectorView(context);
        this.mSecondRadialSelectorView = radialSelectorView3;
        addView(radialSelectorView3);
        RadialTextsView radialTextsView = new RadialTextsView(context);
        this.mHourRadialTextsView = radialTextsView;
        addView(radialTextsView);
        RadialTextsView radialTextsView2 = new RadialTextsView(context);
        this.mMinuteRadialTextsView = radialTextsView2;
        addView(radialTextsView2);
        RadialTextsView radialTextsView3 = new RadialTextsView(context);
        this.mSecondRadialTextsView = radialTextsView3;
        addView(radialTextsView3);
        preparePrefer30sMap();
        this.mLastValueSelected = null;
        this.mInputEnabled = true;
        View view = new View(context);
        this.mGrayBox = view;
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mGrayBox.setBackgroundColor(ContextCompat.getColor(context, R.color.mdtp_transparent_black));
        this.mGrayBox.setVisibility(4);
        addView(this.mGrayBox);
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        this.mTimeInitialized = false;
    }

    public void setOnValueSelectedListener(OnValueSelectedListener onValueSelectedListener) {
        this.mListener = onValueSelectedListener;
    }

    public void initialize(Context context, Locale locale, TimePickerController timePickerController, Timepoint timepoint, boolean z) {
        int i;
        char c;
        String str;
        if (this.mTimeInitialized) {
            Log.e(TAG, "Time has already been initialized.");
            return;
        }
        this.mController = timePickerController;
        this.mIs24HourMode = this.mAccessibilityManager.isTouchExplorationEnabled() || z;
        this.mCircleView.initialize(context, this.mController);
        this.mCircleView.invalidate();
        if (!this.mIs24HourMode && this.mController.getVersion() == TimePickerDialog.Version.VERSION_1) {
            this.mAmPmCirclesView.initialize(context, locale, this.mController, !timepoint.isAM() ? 1 : 0);
            this.mAmPmCirclesView.invalidate();
        }
        RadialTextsView.SelectionValidator selectionValidator = new RadialTextsView.SelectionValidator() { // from class: com.wdullaer.materialdatetimepicker.time.RadialPickerLayout$$ExternalSyntheticLambda2
            @Override // com.wdullaer.materialdatetimepicker.time.RadialTextsView.SelectionValidator
            public final boolean isValidSelection(int i2) {
                return this.f$0.m494x7729bd2a(i2);
            }
        };
        RadialTextsView.SelectionValidator selectionValidator2 = new RadialTextsView.SelectionValidator() { // from class: com.wdullaer.materialdatetimepicker.time.RadialPickerLayout$$ExternalSyntheticLambda3
            @Override // com.wdullaer.materialdatetimepicker.time.RadialTextsView.SelectionValidator
            public final boolean isValidSelection(int i2) {
                return this.f$0.m495x319f5dab(i2);
            }
        };
        RadialTextsView.SelectionValidator selectionValidator3 = new RadialTextsView.SelectionValidator() { // from class: com.wdullaer.materialdatetimepicker.time.RadialPickerLayout$$ExternalSyntheticLambda4
            @Override // com.wdullaer.materialdatetimepicker.time.RadialTextsView.SelectionValidator
            public final boolean isValidSelection(int i2) {
                return this.f$0.m496xec14fe2c(i2);
            }
        };
        int[] iArr = {12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        int[] iArr2 = {0, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23};
        int[] iArr3 = {0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55};
        int[] iArr4 = {0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55};
        String[] strArr = new String[12];
        String[] strArr2 = new String[12];
        String[] strArr3 = new String[12];
        String[] strArr4 = new String[12];
        int i2 = 0;
        for (int i3 = 12; i2 < i3; i3 = 12) {
            if (!z) {
                i = 1;
                c = 0;
                str = String.format(locale, TimeModel.NUMBER_FORMAT, Integer.valueOf(iArr[i2]));
            } else {
                Integer numValueOf = Integer.valueOf(iArr2[i2]);
                i = 1;
                c = 0;
                str = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, numValueOf);
            }
            strArr[i2] = str;
            Object[] objArr = new Object[i];
            objArr[c] = Integer.valueOf(iArr[i2]);
            strArr2[i2] = String.format(locale, TimeModel.NUMBER_FORMAT, objArr);
            Object[] objArr2 = new Object[i];
            objArr2[c] = Integer.valueOf(iArr3[i2]);
            strArr3[i2] = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, objArr2);
            Object[] objArr3 = new Object[i];
            objArr3[c] = Integer.valueOf(iArr4[i2]);
            strArr4[i2] = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, objArr3);
            i2++;
            selectionValidator2 = selectionValidator2;
            iArr2 = iArr2;
            selectionValidator = selectionValidator;
        }
        RadialTextsView.SelectionValidator selectionValidator4 = selectionValidator;
        RadialTextsView.SelectionValidator selectionValidator5 = selectionValidator2;
        if (this.mController.getVersion() != TimePickerDialog.Version.VERSION_2) {
            strArr2 = strArr;
            strArr = strArr2;
        }
        this.mHourRadialTextsView.initialize(context, strArr2, z ? strArr : null, this.mController, selectionValidator3, true);
        RadialTextsView radialTextsView = this.mHourRadialTextsView;
        int hour = timepoint.getHour();
        if (!z) {
            hour = iArr[hour % 12];
        }
        radialTextsView.setSelection(hour);
        this.mHourRadialTextsView.invalidate();
        this.mMinuteRadialTextsView.initialize(context, strArr3, null, this.mController, selectionValidator5, false);
        this.mMinuteRadialTextsView.setSelection(timepoint.getMinute());
        this.mMinuteRadialTextsView.invalidate();
        this.mSecondRadialTextsView.initialize(context, strArr4, null, this.mController, selectionValidator4, false);
        this.mSecondRadialTextsView.setSelection(timepoint.getSecond());
        this.mSecondRadialTextsView.invalidate();
        this.mCurrentTime = timepoint;
        this.mHourRadialSelectorView.initialize(context, this.mController, z, true, (timepoint.getHour() % 12) * 30, isHourInnerCircle(timepoint.getHour()));
        this.mMinuteRadialSelectorView.initialize(context, this.mController, false, false, timepoint.getMinute() * 6, false);
        this.mSecondRadialSelectorView.initialize(context, this.mController, false, false, timepoint.getSecond() * 6, false);
        this.mTimeInitialized = true;
    }

    /* JADX INFO: renamed from: lambda$initialize$0$com-wdullaer-materialdatetimepicker-time-RadialPickerLayout, reason: not valid java name */
    /* synthetic */ boolean m494x7729bd2a(int i) {
        return !this.mController.isOutOfRange(new Timepoint(this.mCurrentTime.getHour(), this.mCurrentTime.getMinute(), i), 2);
    }

    /* JADX INFO: renamed from: lambda$initialize$1$com-wdullaer-materialdatetimepicker-time-RadialPickerLayout, reason: not valid java name */
    /* synthetic */ boolean m495x319f5dab(int i) {
        return !this.mController.isOutOfRange(new Timepoint(this.mCurrentTime.getHour(), i, this.mCurrentTime.getSecond()), 1);
    }

    /* JADX INFO: renamed from: lambda$initialize$2$com-wdullaer-materialdatetimepicker-time-RadialPickerLayout, reason: not valid java name */
    /* synthetic */ boolean m496xec14fe2c(int i) {
        Timepoint timepoint = new Timepoint(i, this.mCurrentTime.getMinute(), this.mCurrentTime.getSecond());
        if (!this.mIs24HourMode && getIsCurrentlyAmOrPm() == 1) {
            timepoint.setPM();
        }
        if (!this.mIs24HourMode && getIsCurrentlyAmOrPm() == 0) {
            timepoint.setAM();
        }
        return !this.mController.isOutOfRange(timepoint, 0);
    }

    public void setTime(Timepoint timepoint) {
        setItem(0, timepoint);
    }

    private void setItem(int i, Timepoint timepoint) {
        Timepoint timepointRoundToValidTime = roundToValidTime(timepoint, i);
        this.mCurrentTime = timepointRoundToValidTime;
        reselectSelector(timepointRoundToValidTime, false, i);
    }

    private boolean isHourInnerCircle(int i) {
        boolean z = i <= 12 && i != 0;
        if (this.mController.getVersion() != TimePickerDialog.Version.VERSION_1) {
            z = !z;
        }
        return this.mIs24HourMode && z;
    }

    public int getHours() {
        return this.mCurrentTime.getHour();
    }

    public int getMinutes() {
        return this.mCurrentTime.getMinute();
    }

    public int getSeconds() {
        return this.mCurrentTime.getSecond();
    }

    public Timepoint getTime() {
        return this.mCurrentTime;
    }

    private int getCurrentlyShowingValue() {
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            return this.mCurrentTime.getHour();
        }
        if (currentItemShowing == 1) {
            return this.mCurrentTime.getMinute();
        }
        if (currentItemShowing != 2) {
            return -1;
        }
        return this.mCurrentTime.getSecond();
    }

    public int getIsCurrentlyAmOrPm() {
        if (this.mCurrentTime.isAM()) {
            return 0;
        }
        return this.mCurrentTime.isPM() ? 1 : -1;
    }

    public void setAmOrPm(int i) {
        this.mAmPmCirclesView.setAmOrPm(i);
        this.mAmPmCirclesView.invalidate();
        Timepoint timepoint = new Timepoint(this.mCurrentTime);
        if (i == 0) {
            timepoint.setAM();
        } else if (i == 1) {
            timepoint.setPM();
        }
        Timepoint timepointRoundToValidTime = roundToValidTime(timepoint, 0);
        reselectSelector(timepointRoundToValidTime, false, 0);
        this.mCurrentTime = timepointRoundToValidTime;
        this.mListener.onValueSelected(timepointRoundToValidTime);
    }

    private void preparePrefer30sMap() {
        this.mSnapPrefer30sMap = new int[361];
        int i = 1;
        int i2 = 8;
        int i3 = 0;
        for (int i4 = 0; i4 < 361; i4++) {
            this.mSnapPrefer30sMap[i4] = i3;
            if (i == i2) {
                i3 += 6;
                if (i3 == 360) {
                    i2 = 7;
                } else {
                    i2 = i3 % 30 == 0 ? 14 : 4;
                }
                i = 1;
            } else {
                i++;
            }
        }
    }

    private int snapPrefer30s(int i) {
        int[] iArr = this.mSnapPrefer30sMap;
        if (iArr == null) {
            return -1;
        }
        return iArr[i];
    }

    private static int snapOnly30s(int i, int i2) {
        int i3 = (i / 30) * 30;
        int i4 = i3 + 30;
        if (i2 != 1) {
            if (i2 == -1) {
                return i == i3 ? i3 - 30 : i3;
            }
            if (i - i3 < i4 - i) {
                return i3;
            }
        }
        return i4;
    }

    private Timepoint roundToValidTime(Timepoint timepoint, int i) {
        if (i == 0) {
            return this.mController.roundToNearest(timepoint, null);
        }
        if (i == 1) {
            return this.mController.roundToNearest(timepoint, Timepoint.TYPE.HOUR);
        }
        return this.mController.roundToNearest(timepoint, Timepoint.TYPE.MINUTE);
    }

    private void reselectSelector(Timepoint timepoint, boolean z, int i) {
        if (i == 0) {
            int hour = timepoint.getHour();
            boolean zIsHourInnerCircle = isHourInnerCircle(hour);
            int i2 = hour % 12;
            int i3 = (i2 * 360) / 12;
            boolean z2 = this.mIs24HourMode;
            if (!z2) {
                hour = i2;
            }
            if (!z2 && hour == 0) {
                hour += 12;
            }
            this.mHourRadialSelectorView.setSelection(i3, zIsHourInnerCircle, z);
            this.mHourRadialTextsView.setSelection(hour);
            if (timepoint.getMinute() != this.mCurrentTime.getMinute()) {
                this.mMinuteRadialSelectorView.setSelection(timepoint.getMinute() * 6, zIsHourInnerCircle, z);
                this.mMinuteRadialTextsView.setSelection(timepoint.getMinute());
            }
            if (timepoint.getSecond() != this.mCurrentTime.getSecond()) {
                this.mSecondRadialSelectorView.setSelection(timepoint.getSecond() * 6, zIsHourInnerCircle, z);
                this.mSecondRadialTextsView.setSelection(timepoint.getSecond());
            }
        } else if (i == 1) {
            this.mMinuteRadialSelectorView.setSelection(timepoint.getMinute() * 6, false, z);
            this.mMinuteRadialTextsView.setSelection(timepoint.getMinute());
            if (timepoint.getSecond() != this.mCurrentTime.getSecond()) {
                this.mSecondRadialSelectorView.setSelection(timepoint.getSecond() * 6, false, z);
                this.mSecondRadialTextsView.setSelection(timepoint.getSecond());
            }
        } else if (i == 2) {
            this.mSecondRadialSelectorView.setSelection(timepoint.getSecond() * 6, false, z);
            this.mSecondRadialTextsView.setSelection(timepoint.getSecond());
        }
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            this.mHourRadialSelectorView.invalidate();
            this.mHourRadialTextsView.invalidate();
        } else if (currentItemShowing == 1) {
            this.mMinuteRadialSelectorView.invalidate();
            this.mMinuteRadialTextsView.invalidate();
        } else {
            if (currentItemShowing != 2) {
                return;
            }
            this.mSecondRadialSelectorView.invalidate();
            this.mSecondRadialTextsView.invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0035  */
    /* JADX WARN: Code duplicated, block: B:30:0x003d  */
    private Timepoint getTimeFromDegrees(int i, boolean z, boolean z2) {
        int iSnapOnly30s;
        if (i == -1) {
            return null;
        }
        int currentItemShowing = getCurrentItemShowing();
        if (!z2 && (currentItemShowing == 1 || currentItemShowing == 2)) {
            iSnapOnly30s = snapPrefer30s(i);
        } else {
            iSnapOnly30s = snapOnly30s(i, 0);
        }
        int i2 = currentItemShowing != 0 ? 6 : 30;
        if (currentItemShowing == 0) {
            if (this.mIs24HourMode) {
                if (iSnapOnly30s == 0 && z) {
                    iSnapOnly30s = 360;
                } else if (iSnapOnly30s == 360 && !z) {
                    iSnapOnly30s = 0;
                }
            } else if (iSnapOnly30s == 0) {
                iSnapOnly30s = 360;
            }
        } else if (iSnapOnly30s == 360 && (currentItemShowing == 1 || currentItemShowing == 2)) {
            iSnapOnly30s = 0;
        }
        int i3 = iSnapOnly30s / i2;
        if (currentItemShowing == 0 && this.mIs24HourMode && !z && iSnapOnly30s != 0) {
            i3 += 12;
        }
        if (currentItemShowing == 0 && this.mController.getVersion() != TimePickerDialog.Version.VERSION_1 && this.mIs24HourMode) {
            i3 = (i3 + 12) % 24;
        }
        if (currentItemShowing != 0) {
            if (currentItemShowing == 1) {
                return new Timepoint(this.mCurrentTime.getHour(), i3, this.mCurrentTime.getSecond());
            }
            if (currentItemShowing == 2) {
                return new Timepoint(this.mCurrentTime.getHour(), this.mCurrentTime.getMinute(), i3);
            }
            return this.mCurrentTime;
        }
        if (!this.mIs24HourMode && getIsCurrentlyAmOrPm() == 1 && iSnapOnly30s != 360) {
            i3 += 12;
        }
        return new Timepoint((!this.mIs24HourMode && getIsCurrentlyAmOrPm() == 0 && iSnapOnly30s == 360) ? 0 : i3, this.mCurrentTime.getMinute(), this.mCurrentTime.getSecond());
    }

    private int getDegreesFromCoords(float f, float f2, boolean z, Boolean[] boolArr) {
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            return this.mHourRadialSelectorView.getDegreesFromCoords(f, f2, z, boolArr);
        }
        if (currentItemShowing == 1) {
            return this.mMinuteRadialSelectorView.getDegreesFromCoords(f, f2, z, boolArr);
        }
        if (currentItemShowing != 2) {
            return -1;
        }
        return this.mSecondRadialSelectorView.getDegreesFromCoords(f, f2, z, boolArr);
    }

    public int getCurrentItemShowing() {
        int i = this.mCurrentItemShowing;
        if (i == 0 || i == 1 || i == 2) {
            return i;
        }
        Log.e(TAG, "Current item showing was unfortunately set to " + this.mCurrentItemShowing);
        return -1;
    }

    public void setCurrentItemShowing(int i, boolean z) {
        if (i != 0 && i != 1 && i != 2) {
            Log.e(TAG, "TimePicker does not support view at index " + i);
            return;
        }
        int currentItemShowing = getCurrentItemShowing();
        this.mCurrentItemShowing = i;
        reselectSelector(getTime(), true, i);
        if (z && i != currentItemShowing) {
            ObjectAnimator[] objectAnimatorArr = new ObjectAnimator[4];
            if (i == 1 && currentItemShowing == 0) {
                objectAnimatorArr[0] = this.mHourRadialTextsView.getDisappearAnimator();
                objectAnimatorArr[1] = this.mHourRadialSelectorView.getDisappearAnimator();
                objectAnimatorArr[2] = this.mMinuteRadialTextsView.getReappearAnimator();
                objectAnimatorArr[3] = this.mMinuteRadialSelectorView.getReappearAnimator();
            } else if (i == 0 && currentItemShowing == 1) {
                objectAnimatorArr[0] = this.mHourRadialTextsView.getReappearAnimator();
                objectAnimatorArr[1] = this.mHourRadialSelectorView.getReappearAnimator();
                objectAnimatorArr[2] = this.mMinuteRadialTextsView.getDisappearAnimator();
                objectAnimatorArr[3] = this.mMinuteRadialSelectorView.getDisappearAnimator();
            } else if (i == 1 && currentItemShowing == 2) {
                objectAnimatorArr[0] = this.mSecondRadialTextsView.getDisappearAnimator();
                objectAnimatorArr[1] = this.mSecondRadialSelectorView.getDisappearAnimator();
                objectAnimatorArr[2] = this.mMinuteRadialTextsView.getReappearAnimator();
                objectAnimatorArr[3] = this.mMinuteRadialSelectorView.getReappearAnimator();
            } else if (i == 0 && currentItemShowing == 2) {
                objectAnimatorArr[0] = this.mSecondRadialTextsView.getDisappearAnimator();
                objectAnimatorArr[1] = this.mSecondRadialSelectorView.getDisappearAnimator();
                objectAnimatorArr[2] = this.mHourRadialTextsView.getReappearAnimator();
                objectAnimatorArr[3] = this.mHourRadialSelectorView.getReappearAnimator();
            } else if (i == 2 && currentItemShowing == 1) {
                objectAnimatorArr[0] = this.mSecondRadialTextsView.getReappearAnimator();
                objectAnimatorArr[1] = this.mSecondRadialSelectorView.getReappearAnimator();
                objectAnimatorArr[2] = this.mMinuteRadialTextsView.getDisappearAnimator();
                objectAnimatorArr[3] = this.mMinuteRadialSelectorView.getDisappearAnimator();
            } else if (i == 2 && currentItemShowing == 0) {
                objectAnimatorArr[0] = this.mSecondRadialTextsView.getReappearAnimator();
                objectAnimatorArr[1] = this.mSecondRadialSelectorView.getReappearAnimator();
                objectAnimatorArr[2] = this.mHourRadialTextsView.getDisappearAnimator();
                objectAnimatorArr[3] = this.mHourRadialSelectorView.getDisappearAnimator();
            }
            if (objectAnimatorArr[0] != null && objectAnimatorArr[1] != null && objectAnimatorArr[2] != null && objectAnimatorArr[3] != null) {
                AnimatorSet animatorSet = this.mTransition;
                if (animatorSet != null && animatorSet.isRunning()) {
                    this.mTransition.end();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.mTransition = animatorSet2;
                animatorSet2.playTogether(objectAnimatorArr);
                this.mTransition.start();
                return;
            }
            transitionWithoutAnimation(i);
            return;
        }
        transitionWithoutAnimation(i);
    }

    private void transitionWithoutAnimation(int i) {
        int i2 = i == 0 ? 1 : 0;
        int i3 = i == 1 ? 1 : 0;
        int i4 = i == 2 ? 1 : 0;
        float f = i2;
        this.mHourRadialTextsView.setAlpha(f);
        this.mHourRadialSelectorView.setAlpha(f);
        float f2 = i3;
        this.mMinuteRadialTextsView.setAlpha(f2);
        this.mMinuteRadialSelectorView.setAlpha(f2);
        float f3 = i4;
        this.mSecondRadialTextsView.setAlpha(f3);
        this.mSecondRadialSelectorView.setAlpha(f3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int degreesFromCoords;
        int i;
        Timepoint timepoint;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        final Boolean[] boolArr = {false};
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!this.mInputEnabled) {
                return true;
            }
            this.mDownX = x;
            this.mDownY = y;
            this.mLastValueSelected = null;
            this.mDoingMove = false;
            this.mDoingTouch = true;
            if (!this.mIs24HourMode && this.mController.getVersion() == TimePickerDialog.Version.VERSION_1) {
                this.mIsTouchingAmOrPm = this.mAmPmCirclesView.getIsTouchingAmOrPm(x, y);
            } else {
                this.mIsTouchingAmOrPm = -1;
            }
            int i2 = this.mIsTouchingAmOrPm;
            if (i2 == 0 || i2 == 1) {
                this.mController.tryVibrate();
                this.mDownDegrees = -1;
                this.mHandler.postDelayed(new Runnable() { // from class: com.wdullaer.materialdatetimepicker.time.RadialPickerLayout$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m497x64fcdc63();
                    }
                }, this.TAP_TIMEOUT);
            } else {
                int degreesFromCoords2 = getDegreesFromCoords(x, y, this.mAccessibilityManager.isTouchExplorationEnabled(), boolArr);
                this.mDownDegrees = degreesFromCoords2;
                if (this.mController.isOutOfRange(getTimeFromDegrees(degreesFromCoords2, boolArr[0].booleanValue(), false), getCurrentItemShowing())) {
                    this.mDownDegrees = -1;
                }
                if (this.mDownDegrees != -1) {
                    this.mController.tryVibrate();
                    this.mHandler.postDelayed(new Runnable() { // from class: com.wdullaer.materialdatetimepicker.time.RadialPickerLayout$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m498x1f727ce4(boolArr);
                        }
                    }, this.TAP_TIMEOUT);
                }
            }
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                if (!this.mInputEnabled) {
                    Log.e(TAG, "Input was disabled, but received ACTION_MOVE.");
                    return true;
                }
                float fAbs = Math.abs(y - this.mDownY);
                float fAbs2 = Math.abs(x - this.mDownX);
                if (this.mDoingMove) {
                    i = this.mIsTouchingAmOrPm;
                    if (i != 0) {
                        this.mHandler.removeCallbacksAndMessages(null);
                        if (this.mAmPmCirclesView.getIsTouchingAmOrPm(x, y) != this.mIsTouchingAmOrPm) {
                            this.mAmPmCirclesView.setAmOrPmPressed(-1);
                            this.mAmPmCirclesView.invalidate();
                            this.mIsTouchingAmOrPm = -1;
                        }
                    } else {
                        this.mHandler.removeCallbacksAndMessages(null);
                        if (this.mAmPmCirclesView.getIsTouchingAmOrPm(x, y) != this.mIsTouchingAmOrPm) {
                            this.mAmPmCirclesView.setAmOrPmPressed(-1);
                            this.mAmPmCirclesView.invalidate();
                            this.mIsTouchingAmOrPm = -1;
                        }
                    }
                } else {
                    int i3 = this.TOUCH_SLOP;
                    if (fAbs2 > i3 || fAbs > i3) {
                        i = this.mIsTouchingAmOrPm;
                        if (i != 0 || i == 1) {
                            this.mHandler.removeCallbacksAndMessages(null);
                            if (this.mAmPmCirclesView.getIsTouchingAmOrPm(x, y) != this.mIsTouchingAmOrPm) {
                                this.mAmPmCirclesView.setAmOrPmPressed(-1);
                                this.mAmPmCirclesView.invalidate();
                                this.mIsTouchingAmOrPm = -1;
                            }
                        } else if (this.mDownDegrees != -1) {
                            this.mDoingMove = true;
                            this.mHandler.removeCallbacksAndMessages(null);
                            int degreesFromCoords3 = getDegreesFromCoords(x, y, true, boolArr);
                            if (degreesFromCoords3 != -1) {
                                Timepoint timepointRoundToValidTime = roundToValidTime(getTimeFromDegrees(degreesFromCoords3, boolArr[0].booleanValue(), false), getCurrentItemShowing());
                                reselectSelector(timepointRoundToValidTime, true, getCurrentItemShowing());
                                if (timepointRoundToValidTime != null && ((timepoint = this.mLastValueSelected) == null || !timepoint.equals(timepointRoundToValidTime))) {
                                    this.mController.tryVibrate();
                                    this.mLastValueSelected = timepointRoundToValidTime;
                                    this.mListener.onValueSelected(timepointRoundToValidTime);
                                }
                            }
                            return true;
                        }
                    }
                }
            }
        } else {
            if (!this.mInputEnabled) {
                Log.d(TAG, "Input was disabled, but received ACTION_UP.");
                this.mListener.enablePicker();
                return true;
            }
            this.mHandler.removeCallbacksAndMessages(null);
            this.mDoingTouch = false;
            int i4 = this.mIsTouchingAmOrPm;
            if (i4 == 0 || i4 == 1) {
                int isTouchingAmOrPm = this.mAmPmCirclesView.getIsTouchingAmOrPm(x, y);
                this.mAmPmCirclesView.setAmOrPmPressed(-1);
                this.mAmPmCirclesView.invalidate();
                if (isTouchingAmOrPm == this.mIsTouchingAmOrPm) {
                    this.mAmPmCirclesView.setAmOrPm(isTouchingAmOrPm);
                    if (getIsCurrentlyAmOrPm() != isTouchingAmOrPm) {
                        Timepoint timepoint2 = new Timepoint(this.mCurrentTime);
                        int i5 = this.mIsTouchingAmOrPm;
                        if (i5 == 0) {
                            timepoint2.setAM();
                        } else if (i5 == 1) {
                            timepoint2.setPM();
                        }
                        Timepoint timepointRoundToValidTime2 = roundToValidTime(timepoint2, 0);
                        reselectSelector(timepointRoundToValidTime2, false, 0);
                        this.mCurrentTime = timepointRoundToValidTime2;
                        this.mListener.onValueSelected(timepointRoundToValidTime2);
                    }
                }
                this.mIsTouchingAmOrPm = -1;
            } else {
                if (this.mDownDegrees != -1 && (degreesFromCoords = getDegreesFromCoords(x, y, this.mDoingMove, boolArr)) != -1) {
                    Timepoint timepointRoundToValidTime3 = roundToValidTime(getTimeFromDegrees(degreesFromCoords, boolArr[0].booleanValue(), !this.mDoingMove), getCurrentItemShowing());
                    reselectSelector(timepointRoundToValidTime3, false, getCurrentItemShowing());
                    this.mCurrentTime = timepointRoundToValidTime3;
                    this.mListener.onValueSelected(timepointRoundToValidTime3);
                    this.mListener.advancePicker(getCurrentItemShowing());
                }
                this.mDoingMove = false;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$onTouch$3$com-wdullaer-materialdatetimepicker-time-RadialPickerLayout, reason: not valid java name */
    /* synthetic */ void m497x64fcdc63() {
        this.mAmPmCirclesView.setAmOrPmPressed(this.mIsTouchingAmOrPm);
        this.mAmPmCirclesView.invalidate();
    }

    /* JADX INFO: renamed from: lambda$onTouch$4$com-wdullaer-materialdatetimepicker-time-RadialPickerLayout, reason: not valid java name */
    /* synthetic */ void m498x1f727ce4(Boolean[] boolArr) {
        this.mDoingMove = true;
        Timepoint timeFromDegrees = getTimeFromDegrees(this.mDownDegrees, boolArr[0].booleanValue(), false);
        this.mLastValueSelected = timeFromDegrees;
        Timepoint timepointRoundToValidTime = roundToValidTime(timeFromDegrees, getCurrentItemShowing());
        this.mLastValueSelected = timepointRoundToValidTime;
        reselectSelector(timepointRoundToValidTime, true, getCurrentItemShowing());
        this.mListener.onValueSelected(this.mLastValueSelected);
    }

    public boolean trySettingInputEnabled(boolean z) {
        if (this.mDoingTouch && !z) {
            return false;
        }
        this.mInputEnabled = z;
        this.mGrayBox.setVisibility(z ? 4 : 0);
        return true;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.getText().clear();
            Calendar calendar = Calendar.getInstance();
            calendar.set(10, getHours());
            calendar.set(12, getMinutes());
            calendar.set(13, getSeconds());
            accessibilityEvent.getText().add(DateUtils.formatDateTime(getContext(), calendar.getTimeInMillis(), this.mIs24HourMode ? 129 : 1));
            return true;
        }
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        int i2;
        int i3;
        int i4;
        Timepoint timepoint;
        Timepoint timepoint2;
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        int i5 = 0;
        if (i == 4096) {
            i2 = 1;
        } else {
            i2 = i == 8192 ? -1 : 0;
        }
        if (i2 == 0) {
            return false;
        }
        int currentlyShowingValue = getCurrentlyShowingValue();
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            currentlyShowingValue %= 12;
            i3 = 30;
        } else {
            i3 = 6;
            if (currentItemShowing != 1 && currentItemShowing != 2) {
                i3 = 0;
            }
        }
        int iSnapOnly30s = snapOnly30s(currentlyShowingValue * i3, i2) / i3;
        if (currentItemShowing != 0) {
            i4 = 55;
        } else if (this.mIs24HourMode) {
            i4 = 23;
        } else {
            i4 = 12;
            i5 = 1;
        }
        if (iSnapOnly30s > i4) {
            iSnapOnly30s = i5;
        } else if (iSnapOnly30s < i5) {
            iSnapOnly30s = i4;
        }
        if (currentItemShowing == 0) {
            timepoint = new Timepoint(iSnapOnly30s, this.mCurrentTime.getMinute(), this.mCurrentTime.getSecond());
        } else if (currentItemShowing == 1) {
            timepoint = new Timepoint(this.mCurrentTime.getHour(), iSnapOnly30s, this.mCurrentTime.getSecond());
        } else {
            if (currentItemShowing == 2) {
                timepoint = new Timepoint(this.mCurrentTime.getHour(), this.mCurrentTime.getMinute(), iSnapOnly30s);
            } else {
                timepoint2 = this.mCurrentTime;
            }
            setItem(currentItemShowing, timepoint2);
            this.mListener.onValueSelected(timepoint2);
            return true;
        }
        timepoint2 = timepoint;
        setItem(currentItemShowing, timepoint2);
        this.mListener.onValueSelected(timepoint2);
        return true;
    }
}
