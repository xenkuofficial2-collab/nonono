package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class r6tv99dhV implements hykPaUvU {
    public final t5tKsKVF0 AAWjF6fH;
    public final BiWD0 ADIKda;
    public final LeA3oG QVd7WzeM;

    public r6tv99dhV(BiWD0 biWD0, t5tKsKVF0 t5tkskvf0, LeA3oG leA3oG) {
        this.ADIKda = biWD0;
        this.AAWjF6fH = t5tkskvf0;
        this.QVd7WzeM = leA3oG;
    }

    @Override // defpackage.hykPaUvU
    public final Float HFMOOd6dn(String str, PiPCnBQ piPCnBQ) {
        str.getClass();
        piPCnBQ.getClass();
        return (Float) this.AAWjF6fH.ul9uLJUM(piPCnBQ).get(str);
    }

    @Override // defpackage.hykPaUvU
    public final List QVd7WzeM(String str) {
        str.getClass();
        LeA3oG leA3oG = this.QVd7WzeM;
        List ul9uLJUM = leA3oG != null ? leA3oG.ul9uLJUM(str) : null;
        return ul9uLJUM == null ? iSrlW8ZYG.ADIKda : ul9uLJUM;
    }

    @Override // defpackage.hykPaUvU
    public final List UgSSdblux(String str, String str2) {
        str.getClass();
        str2.getClass();
        return this.ADIKda.ADIKda(str, str2);
    }

    @Override // defpackage.hykPaUvU
    public final Float f6rOkeW(String str, String str2, String str3) {
        HyAptSK UgSSdblux;
        str.getClass();
        str2.getClass();
        str3.getClass();
        LeA3oG leA3oG = this.QVd7WzeM;
        if (leA3oG == null || (UgSSdblux = leA3oG.UgSSdblux(str, str2)) == null) {
            return null;
        }
        return UgSSdblux.f6rOkeW(str3);
    }

    @Override // defpackage.hykPaUvU
    public final List l844Z(String str, hdYbi hdybi) {
        str.getClass();
        hdybi.getClass();
        return this.ADIKda.pCMOplmOO(str, hdybi);
    }
}
