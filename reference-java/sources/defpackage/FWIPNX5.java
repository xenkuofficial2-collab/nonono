package defpackage;

/* loaded from: classes.dex */
public class FWIPNX5 extends VXViUb9b7 {
    public final HZG6iE9 ETXmI;

    public FWIPNX5(HZG6iE9 hZG6iE9, URTwCe9Pt uRTwCe9Pt, int i, cLucnww clucnww) {
        super(uRTwCe9Pt, i, clucnww);
        this.ETXmI = hZG6iE9;
    }

    @Override // defpackage.VXViUb9b7
    public Object ezDzCv6(j02jqM j02jqm, Skjdi skjdi) {
        Object invoke = this.ETXmI.invoke(j02jqm, skjdi);
        return invoke == cHVQD.ADIKda ? invoke : RHta768t.f6rOkeW;
    }

    @Override // defpackage.VXViUb9b7
    public final String toString() {
        return "block[" + this.ETXmI + "] -> " + super.toString();
    }

    @Override // defpackage.VXViUb9b7
    public VXViUb9b7 ul9uLJUM(URTwCe9Pt uRTwCe9Pt, int i, cLucnww clucnww) {
        return new FWIPNX5(this.ETXmI, uRTwCe9Pt, i, clucnww);
    }
}
