package defpackage;

import android.content.Context;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public final class zz implements pr1 {
    public final b10 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final tr1 ul9uLJUM;
    public final tr1 whjgU;

    public zz(b10 b10Var, or1 or1Var, nu nuVar) {
        this.f6rOkeW = 3;
        this.ezDzCv6 = b10Var;
        this.whjgU = or1Var;
        this.ul9uLJUM = nuVar;
    }

    public xh0 f6rOkeW() {
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new xh0(jqVar, (d90) this.whjgU.ul9uLJUM(), this.ezDzCv6.f6rOkeW(), (String) this.ul9uLJUM.ul9uLJUM(), 3);
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        String bigInteger;
        switch (this.f6rOkeW) {
            case 0:
                W5H5um5N w5H5um5N = (W5H5um5N) this.whjgU.ul9uLJUM();
                gq ul9uLJUM = ((xu) this.ul9uLJUM).ul9uLJUM();
                String str = this.ezDzCv6.f6rOkeW().HFMOOd6dn;
                MediaCodec_khwFzL khwfzl = ul9uLJUM.QVd7WzeM;
                synchronized (khwfzl) {
                    bigInteger = ((BigInteger) khwfzl.AAWjF6fH).toString();
                    khwfzl.AAWjF6fH = ((BigInteger) khwfzl.AAWjF6fH).add(BigInteger.ONE);
                    khwfzl.QVd7WzeM = bigInteger;
                }
                return new bq(w5H5um5N, ul9uLJUM, bigInteger, str);
            case 1:
                return new zh0((W5H5um5N) this.whjgU.ul9uLJUM(), this.ezDzCv6.f6rOkeW(), ((Long) this.ul9uLJUM.ul9uLJUM()).longValue());
            case 2:
                return f6rOkeW();
            case 3:
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new xh0((Object) jqVar, this.ezDzCv6.f6rOkeW(), this.whjgU.ul9uLJUM(), (Object) ((nu) this.ul9uLJUM).ul9uLJUM(), 5);
            default:
                return whjgU();
        }
    }

    public xh0 whjgU() {
        Context f6rOkeW = ((pu) this.whjgU).f6rOkeW();
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new xh0(f6rOkeW, jqVar, this.ezDzCv6.f6rOkeW(), ((wu) this.ul9uLJUM).f6rOkeW());
    }

    public zz(or1 or1Var, xu xuVar, b10 b10Var) {
        this.f6rOkeW = 0;
        this.whjgU = or1Var;
        this.ul9uLJUM = xuVar;
        this.ezDzCv6 = b10Var;
    }

    public /* synthetic */ zz(tr1 tr1Var, b10 b10Var, tr1 tr1Var2, int i) {
        this.f6rOkeW = i;
        this.whjgU = tr1Var;
        this.ezDzCv6 = b10Var;
        this.ul9uLJUM = tr1Var2;
    }
}
