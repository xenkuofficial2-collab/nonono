package defpackage;

import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class df implements gx1 {
    public boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public long ETXmI;
    public long QVd7WzeM;
    public Object yzolvGg;

    public df(EffectDef_b7 b7Var) {
        if (b7Var != null) {
            this.yzolvGg = b7Var;
        } else {
            Analytics_hLre3N.HFMOOd6dn("ticker");
            throw null;
        }
    }

    public void ezDzCv6() {
        if (this.AAWjF6fH) {
            Analytics_xd5R7wH.UgSSdblux("This stopwatch Net_is already running.");
        } else {
            this.AAWjF6fH = true;
            this.ETXmI = ((EffectDef_b7) this.yzolvGg).rDKpR1();
        }
    }

    public void f6rOkeW(long j) {
        this.QVd7WzeM = j;
        if (this.AAWjF6fH) {
            this.ETXmI = SystemClock.elapsedRealtime();
        }
    }

    @Override // defpackage.gx1
    public long l844Z() {
        long j = this.QVd7WzeM;
        if (!this.AAWjF6fH) {
            return j;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.ETXmI;
        return (((b1) this.yzolvGg).f6rOkeW == 1.0f ? to0.O6GpiiET(elapsedRealtime) : elapsedRealtime * UI_r6.ezDzCv6) + j;
    }

    @Override // defpackage.gx1
    public b1 pCMOplmOO() {
        return (b1) this.yzolvGg;
    }

    public String toString() {
        String str;
        switch (this.ADIKda) {
            case 0:
                long rDKpR1 = this.AAWjF6fH ? (((EffectDef_b7) this.yzolvGg).rDKpR1() - this.ETXmI) + this.QVd7WzeM : this.QVd7WzeM;
                TimeUnit timeUnit = rDKpR1 / 86400000000000L > 0 ? TimeUnit.DAYS : rDKpR1 / 3600000000000L > 0 ? TimeUnit.HOURS : rDKpR1 / 60000000000L > 0 ? TimeUnit.MINUTES : rDKpR1 / 1000000000 > 0 ? TimeUnit.SECONDS : rDKpR1 / 1000000 > 0 ? TimeUnit.MILLISECONDS : rDKpR1 / 1000 > 0 ? TimeUnit.MICROSECONDS : TimeUnit.NANOSECONDS;
                String format = String.format(Locale.ROOT, "%.4g", Double.valueOf(rDKpR1 / r2.convert(1L, timeUnit)));
                switch (ke.f6rOkeW[timeUnit.ordinal()]) {
                    case 1:
                        str = "ns";
                        break;
                    case 2:
                        str = "μs";
                        break;
                    case 3:
                        str = "ms";
                        break;
                    case 4:
                        str = "s";
                        break;
                    case 5:
                        str = "min";
                        break;
                    case 6:
                        str = "h";
                        break;
                    case 7:
                        str = "d";
                        break;
                    default:
                        throw new AssertionError();
                }
                return v9PYFr2V.ETXmI(format, " ", str);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.gx1
    public void whjgU(b1 b1Var) {
        if (this.AAWjF6fH) {
            f6rOkeW(l844Z());
        }
        this.yzolvGg = b1Var;
    }

    public /* synthetic */ df() {
    }
}
