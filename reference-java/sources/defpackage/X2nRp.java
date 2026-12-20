package defpackage;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* loaded from: classes.dex */
public final class X2nRp {
    public final int ezDzCv6;
    public final List f6rOkeW;
    public int l844Z;
    public final int ul9uLJUM;
    public final JFQRMx whjgU;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public X2nRp(List list, JFQRMx jFQRMx) {
        int i;
        MotionEvent motionEvent;
        MotionEvent motionEvent2;
        this.f6rOkeW = list;
        this.whjgU = jFQRMx;
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 29) {
            MotionEvent motionEvent3 = jFQRMx != null ? (MotionEvent) ((WorkMgr_kKz4q) jFQRMx.ETXmI).QVd7WzeM : null;
            if (motionEvent3 != null) {
                i = motionEvent3.getClassification();
                this.ezDzCv6 = i;
                MotionEvent motionEvent4 = jFQRMx == null ? (MotionEvent) ((WorkMgr_kKz4q) jFQRMx.ETXmI).QVd7WzeM : null;
                this.ul9uLJUM = motionEvent4 == null ? motionEvent4.getButtonState() : 0;
                motionEvent = jFQRMx == null ? (MotionEvent) ((WorkMgr_kKz4q) jFQRMx.ETXmI).QVd7WzeM : null;
                if (motionEvent != null) {
                    motionEvent.getMetaState();
                }
                motionEvent2 = jFQRMx != null ? (MotionEvent) ((WorkMgr_kKz4q) jFQRMx.ETXmI).QVd7WzeM : null;
                if (motionEvent2 == null) {
                    int actionMasked = motionEvent2.getActionMasked();
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                switch (actionMasked) {
                                    case 8:
                                        i2 = 6;
                                        break;
                                    case 9:
                                        i2 = 4;
                                        break;
                                    case 10:
                                        i2 = 5;
                                        break;
                                }
                            }
                            i2 = 3;
                        }
                        i2 = 2;
                    }
                    i2 = 1;
                } else {
                    int size = list.size();
                    while (i2 < size) {
                        NwW454 nwW454 = (NwW454) list.get(i2);
                        if (EffectDef_AzTh91e.wZgCypW(nwW454)) {
                            i2 = 2;
                        } else if (EffectDef_AzTh91e.yzolvGg(nwW454)) {
                            i2 = 1;
                        } else {
                            i2++;
                        }
                    }
                    i2 = 3;
                }
                this.l844Z = i2;
            }
        }
        i = 0;
        this.ezDzCv6 = i;
        if (jFQRMx == null) {
        }
        this.ul9uLJUM = motionEvent4 == null ? motionEvent4.getButtonState() : 0;
        if (jFQRMx == null) {
        }
        if (motionEvent != null) {
        }
        if (jFQRMx != null) {
        }
        if (motionEvent2 == null) {
        }
        this.l844Z = i2;
    }
}
