package defpackage;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class LjrgW {
    public long f6rOkeW;
    public final SparseLongArray whjgU = new SparseLongArray();
    public final SparseBooleanArray ezDzCv6 = new SparseBooleanArray();
    public final ArrayList ul9uLJUM = new ArrayList();
    public int l844Z = -1;
    public int UgSSdblux = -1;

    /* JADX WARN: Removed duplicated region for block: B:50:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WorkMgr_kKz4q f6rOkeW(MotionEvent motionEvent, Graphics_x1Yof7A x1yof7a) {
        long j;
        int i;
        int i2;
        boolean Ads_z;
        boolean z2;
        long j2;
        float f;
        long j3;
        long rj2oTU;
        float rawX;
        float rawY;
        long JDp16;
        int toolType;
        int i3;
        int historySize;
        int i4;
        int i5;
        Graphics_x1Yof7A x1yof7a2 = x1yof7a;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.whjgU;
        SparseBooleanArray sparseBooleanArray = this.ezDzCv6;
        int i6 = 3;
        if (actionMasked != 3) {
            int i7 = 4;
            if (actionMasked != 4) {
                if (motionEvent.getPointerCount() == 1) {
                    int toolType2 = motionEvent.getToolType(0);
                    int source = motionEvent.getSource();
                    if (toolType2 != this.l844Z || source != this.UgSSdblux) {
                        this.l844Z = toolType2;
                        this.UgSSdblux = source;
                        sparseBooleanArray.clear();
                        sparseLongArray.clear();
                    }
                }
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    j = 1;
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    if (sparseLongArray.indexOfKey(pointerId) < 0) {
                        long j4 = this.f6rOkeW;
                        this.f6rOkeW = j4 + 1;
                        sparseLongArray.put(pointerId, j4);
                        if (motionEvent.getToolType(actionIndex) == 3) {
                            sparseBooleanArray.put(pointerId, true);
                        }
                    }
                } else {
                    if (actionMasked2 == 9) {
                        int pointerId2 = motionEvent.getPointerId(0);
                        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                            long j5 = this.f6rOkeW;
                            j = 1;
                            this.f6rOkeW = j5 + 1;
                            sparseLongArray.put(pointerId2, j5);
                        }
                    }
                    j = 1;
                }
                boolean z3 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
                boolean Ads_z4 = actionMasked == 8;
                if (z3) {
                    i = 1;
                    sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
                } else {
                    i = 1;
                }
                int actionIndex2 = actionMasked != i ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
                ArrayList arrayList = this.ul9uLJUM;
                arrayList.clear();
                int pointerCount = motionEvent.getPointerCount();
                int Ads_i8 = 0;
                while (Ads_i8 < pointerCount) {
                    boolean z5 = (z3 || Ads_i8 == actionIndex2 || (Ads_z4 && motionEvent.getButtonState() == 0)) ? false : true;
                    int pointerId3 = motionEvent.getPointerId(Ads_i8);
                    int indexOfKey = sparseLongArray.indexOfKey(pointerId3);
                    if (indexOfKey >= 0) {
                        z2 = z3;
                        Ads_z = Ads_z4;
                        j2 = sparseLongArray.valueAt(indexOfKey);
                    } else {
                        Ads_z = Ads_z4;
                        long j6 = this.f6rOkeW;
                        z2 = z3;
                        this.f6rOkeW = j6 + j;
                        sparseLongArray.put(pointerId3, j6);
                        j2 = j6;
                    }
                    float pressure = motionEvent.getPressure(Ads_i8);
                    char c = ' ';
                    long floatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getY(Ads_i8)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getX(Ads_i8)) << 32);
                    long whjgU = GXIrryl0.whjgU(TimelineKeyframeEngine.ezDzCv6, floatToRawIntBits, i6);
                    if (Ads_i8 == 0) {
                        f = 0.0f;
                        rj2oTU = (Float.floatToRawIntBits(motionEvent.getRawY()) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getRawX()) << 32);
                        JDp16 = x1yof7a2.JDp16(rj2oTU);
                    } else {
                        f = 0.0f;
                        if (Build.VERSION.SDK_INT >= 29) {
                            rawX = motionEvent.getRawX(Ads_i8);
                            rawY = motionEvent.getRawY(Ads_i8);
                            rj2oTU = (Float.floatToRawIntBits(rawY) & 4294967295L) | (Float.floatToRawIntBits(rawX) << 32);
                            JDp16 = x1yof7a2.JDp16(rj2oTU);
                        } else {
                            j3 = floatToRawIntBits;
                            rj2oTU = x1yof7a2.rj2oTU(floatToRawIntBits);
                            toolType = motionEvent.getToolType(Ads_i8);
                            if (toolType != 0) {
                                if (toolType == 1) {
                                    i3 = 1;
                                } else if (toolType == 2) {
                                    i3 = i6;
                                } else if (toolType == i6) {
                                    i3 = 2;
                                } else if (toolType == i7) {
                                    i3 = i7;
                                }
                                ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                                historySize = motionEvent.getHistorySize();
                                i4 = 0;
                                while (i4 < historySize) {
                                    float historicalX = motionEvent.getHistoricalX(Ads_i8, i4);
                                    float historicalY = motionEvent.getHistoricalY(Ads_i8, i4);
                                    char c2 = c;
                                    if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) >= 2139095040) {
                                        i5 = actionIndex2;
                                    } else {
                                        i5 = actionIndex2;
                                        long floatToRawIntBits2 = (Float.floatToRawIntBits(historicalX) << c2) | (Float.floatToRawIntBits(historicalY) & 4294967295L);
                                        arrayList2.add(new TecYJ(motionEvent.getHistoricalEventTime(i4), floatToRawIntBits2, floatToRawIntBits2));
                                    }
                                    i4++;
                                    actionIndex2 = i5;
                                    c = c2;
                                }
                                char c3 = c;
                                int UI_i9 = actionIndex2;
                                arrayList.add(new xF2UsvG(j2, motionEvent.getEventTime(), rj2oTU, j3, z5, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(Ads_i8), false), arrayList2, motionEvent.getActionMasked() == 8 ? (Float.floatToRawIntBits(motionEvent.getAxisValue(10)) << c3) | (Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + f) & 4294967295L) : 0L, whjgU));
                                Ads_i8++;
                                x1yof7a2 = x1yof7a;
                                actionIndex2 = UI_i9;
                                Ads_z4 = Ads_z;
                                z3 = z2;
                                i6 = 3;
                                i7 = 4;
                            }
                            i3 = 0;
                            ArrayList arrayList22 = new ArrayList(motionEvent.getHistorySize());
                            historySize = motionEvent.getHistorySize();
                            i4 = 0;
                            while (i4 < historySize) {
                            }
                            char c32 = c;
                            int i92 = actionIndex2;
                            arrayList.add(new xF2UsvG(j2, motionEvent.getEventTime(), rj2oTU, j3, z5, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(Ads_i8), false), arrayList22, motionEvent.getActionMasked() == 8 ? (Float.floatToRawIntBits(motionEvent.getAxisValue(10)) << c32) | (Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + f) & 4294967295L) : 0L, whjgU));
                            Ads_i8++;
                            x1yof7a2 = x1yof7a;
                            actionIndex2 = i92;
                            Ads_z4 = Ads_z;
                            z3 = z2;
                            i6 = 3;
                            i7 = 4;
                        }
                    }
                    j3 = JDp16;
                    toolType = motionEvent.getToolType(Ads_i8);
                    if (toolType != 0) {
                    }
                    i3 = 0;
                    ArrayList arrayList222 = new ArrayList(motionEvent.getHistorySize());
                    historySize = motionEvent.getHistorySize();
                    i4 = 0;
                    while (i4 < historySize) {
                    }
                    char c322 = c;
                    int i922 = actionIndex2;
                    arrayList.add(new xF2UsvG(j2, motionEvent.getEventTime(), rj2oTU, j3, z5, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(Ads_i8), false), arrayList222, motionEvent.getActionMasked() == 8 ? (Float.floatToRawIntBits(motionEvent.getAxisValue(10)) << c322) | (Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + f) & 4294967295L) : 0L, whjgU));
                    Ads_i8++;
                    x1yof7a2 = x1yof7a;
                    actionIndex2 = i922;
                    Ads_z4 = Ads_z;
                    z3 = z2;
                    i6 = 3;
                    i7 = 4;
                }
                int actionMasked3 = motionEvent.getActionMasked();
                if (actionMasked3 == 1 || actionMasked3 == 6) {
                    int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    i2 = 0;
                    if (!sparseBooleanArray.get(pointerId4, false)) {
                        sparseLongArray.delete(pointerId4);
                        sparseBooleanArray.delete(pointerId4);
                    }
                } else {
                    i2 = 0;
                }
                if (sparseLongArray.size() > motionEvent.getPointerCount()) {
                    for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                        int keyAt = sparseLongArray.keyAt(size);
                        int pointerCount2 = motionEvent.getPointerCount();
                        int i10 = i2;
                        while (true) {
                            if (i10 >= pointerCount2) {
                                sparseLongArray.removeAt(size);
                                sparseBooleanArray.delete(keyAt);
                                break;
                            }
                            if (motionEvent.getPointerId(i10) == keyAt) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
                motionEvent.getEventTime();
                return new WorkMgr_kKz4q(arrayList, 9, motionEvent);
            }
        }
        sparseLongArray.clear();
        sparseBooleanArray.clear();
        return null;
    }
}
