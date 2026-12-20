package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_RsVRw5V implements UvOOzwCME {
    private static final f84bunf descriptor;
    public static final Analytics_RsVRw5V f6rOkeW;

    static {
        Analytics_RsVRw5V rsVRw5V = new Analytics_RsVRw5V();
        f6rOkeW = rsVRw5V;
        r60PqXU r60pqxu = new r60PqXU("com.google.firebase.sessions.ProcessData", rsVRw5V, 2);
        r60pqxu.ETXmI("pid", false);
        r60pqxu.ETXmI("uuid", false);
        descriptor = r60pqxu;
    }

    @Override // defpackage.UvOOzwCME
    public final mcuUQ[] ezDzCv6() {
        return new mcuUQ[]{egP6H44QP.f6rOkeW, oAYBzcx.f6rOkeW};
    }

    @Override // defpackage.mcuUQ
    public final Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        yAHK1u.getClass();
        f84bunf f84bunfVar = descriptor;
        Graphics_YAHK1u ul9uLJUM = yAHK1u.ul9uLJUM(f84bunfVar);
        String str = null;
        boolean Ads_z = true;
        int i = 0;
        int i2 = 0;
        while (Ads_z) {
            int UgSSdblux = ul9uLJUM.UgSSdblux(f84bunfVar);
            if (UgSSdblux == -1) {
                Ads_z = false;
            } else if (UgSSdblux == 0) {
                i2 = ul9uLJUM.pCMOplmOO(f84bunfVar, 0);
                i |= 1;
            } else {
                if (UgSSdblux != 1) {
                    throw new pzDIf(UgSSdblux);
                }
                str = ul9uLJUM.K9OlLG(f84bunfVar, 1);
                i |= 2;
            }
        }
        ul9uLJUM.qLct9R1Ik(f84bunfVar);
        return new b0tV8Cvv(i, i2, str);
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return descriptor;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        b0tV8Cvv b0tv8cvv = (b0tV8Cvv) obj;
        b0tv8cvv.getClass();
        f84bunf f84bunfVar = descriptor;
        BpNwn ezDzCv6 = bpNwn.ezDzCv6(f84bunfVar);
        int i = b0tv8cvv.f6rOkeW;
        ezDzCv6.l844Z(f84bunfVar, 0);
        ezDzCv6.UgSSdblux(i);
        String str = b0tv8cvv.whjgU;
        str.getClass();
        ezDzCv6.l844Z(f84bunfVar, 1);
        ezDzCv6.yzolvGg(str);
        ezDzCv6.LyrUgTu(f84bunfVar);
    }
}
