package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* loaded from: classes2.dex */
public final class hb0 extends vu0 {
    public boolean AAWjF6fH;
    public sb0 ADIKda;
    public boolean HFMOOd6dn;
    public int UgSSdblux;
    public final SensorManager f6rOkeW;
    public long l844Z;
    public boolean pCMOplmOO;
    public final Sensor whjgU;
    public float ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
    public Float ul9uLJUM = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);

    public hb0(Context context) {
        h32.YjE2wtb2.QVd7WzeM.getClass();
        this.l844Z = System.currentTimeMillis();
        this.UgSSdblux = 0;
        this.HFMOOd6dn = false;
        this.pCMOplmOO = false;
        this.ADIKda = null;
        this.AAWjF6fH = false;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f6rOkeW = sensorManager;
        if (sensorManager != null) {
            this.whjgU = sensorManager.getDefaultSensor(4);
        } else {
            this.whjgU = null;
        }
    }

    @Override // defpackage.vu0
    public final void f6rOkeW(SensorEvent sensorEvent) {
        qc qcVar = PoseTrack_tc.wcazPKFoT;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (this.l844Z + ((Integer) scVar2.f6rOkeW(PoseTrack_tc.nldcZ)).intValue() < currentTimeMillis) {
                this.UgSSdblux = 0;
                this.l844Z = currentTimeMillis;
                this.HFMOOd6dn = false;
                this.pCMOplmOO = false;
                this.ezDzCv6 = this.ul9uLJUM.floatValue();
            }
            float floatValue = this.ul9uLJUM.floatValue() + (sensorEvent.values[1] * 4.0f);
            this.ul9uLJUM = Float.valueOf(floatValue);
            float f = this.ezDzCv6;
            qc qcVar2 = PoseTrack_tc.fj6lJKQ;
            float floatValue2 = ((Float) scVar2.f6rOkeW(qcVar2)).floatValue() + f;
            Float f2 = this.ul9uLJUM;
            if (floatValue > floatValue2) {
                this.ezDzCv6 = f2.floatValue();
                this.pCMOplmOO = true;
            } else if (f2.floatValue() < this.ezDzCv6 - ((Float) scVar2.f6rOkeW(qcVar2)).floatValue()) {
                this.ezDzCv6 = this.ul9uLJUM.floatValue();
                this.HFMOOd6dn = true;
            }
            if (this.ul9uLJUM.isInfinite()) {
                this.ul9uLJUM = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
                this.ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
            }
            if (this.HFMOOd6dn && this.pCMOplmOO) {
                s90.f6rOkeW("Flick detected.");
                this.l844Z = currentTimeMillis;
                int i = this.UgSSdblux + 1;
                this.UgSSdblux = i;
                this.HFMOOd6dn = false;
                this.pCMOplmOO = false;
                sb0 sb0Var = this.ADIKda;
                if (sb0Var == null || i != ((Integer) scVar2.f6rOkeW(PoseTrack_tc.SEijLnmp)).intValue()) {
                    return;
                }
                sb0Var.l844Z(new ob0(1), rb0.QVd7WzeM);
            }
        }
    }

    public final void whjgU() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wcazPKFoT)).booleanValue()) {
                    if (!this.AAWjF6fH && (sensorManager = this.f6rOkeW) != null && (sensor = this.whjgU) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        this.AAWjF6fH = true;
                        s90.f6rOkeW("Listening for flick gestures.");
                    }
                    if (this.f6rOkeW == null || this.whjgU == null) {
                        int i = s90.whjgU;
                        s90.HFMOOd6dn("Flick detection failed to initialize. Failed to obtain gyroscope.");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
