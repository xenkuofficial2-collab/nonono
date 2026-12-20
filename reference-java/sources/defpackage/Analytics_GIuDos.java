package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_GIuDos implements UvOOzwCME {
    private static final f84bunf descriptor;
    public static final Analytics_GIuDos f6rOkeW;

    static {
        Analytics_GIuDos gIuDos = new Analytics_GIuDos();
        f6rOkeW = gIuDos;
        r60PqXU r60pqxu = new r60PqXU("com.google.firebase.sessions.SessionData", gIuDos, 3);
        r60pqxu.ETXmI("sessionDetails", false);
        r60pqxu.ETXmI("backgroundTime", true);
        r60pqxu.ETXmI("processDataMap", true);
        descriptor = r60pqxu;
    }

    @Override // defpackage.UvOOzwCME
    public final mcuUQ[] ezDzCv6() {
        return new mcuUQ[]{Analytics_HltVGihH.f6rOkeW, EffectDef_ahYTF0COw.Nz1TwXGk(Analytics_DvFjO.f6rOkeW), EffectDef_ahYTF0COw.Nz1TwXGk((mcuUQ) ZRybOs.ul9uLJUM[2].getValue())};
    }

    @Override // defpackage.mcuUQ
    public final Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        yAHK1u.getClass();
        f84bunf f84bunfVar = descriptor;
        Graphics_YAHK1u ul9uLJUM = yAHK1u.ul9uLJUM(f84bunfVar);
        DAfRLw[] dAfRLwArr = ZRybOs.ul9uLJUM;
        NmB4VKq nmB4VKq = null;
        boolean Ads_z = true;
        int i = 0;
        C31iUC8 c31iUC8 = null;
        Map map = null;
        while (Ads_z) {
            int UgSSdblux = ul9uLJUM.UgSSdblux(f84bunfVar);
            if (UgSSdblux == -1) {
                Ads_z = false;
            } else if (UgSSdblux == 0) {
                nmB4VKq = (NmB4VKq) ul9uLJUM.yzolvGg(f84bunfVar, 0, Analytics_HltVGihH.f6rOkeW, nmB4VKq);
                i |= 1;
            } else if (UgSSdblux == 1) {
                c31iUC8 = (C31iUC8) ul9uLJUM.ETXmI(f84bunfVar, 1, Analytics_DvFjO.f6rOkeW, c31iUC8);
                i |= 2;
            } else {
                if (UgSSdblux != 2) {
                    throw new pzDIf(UgSSdblux);
                }
                map = (Map) ul9uLJUM.ETXmI(f84bunfVar, 2, (mcuUQ) dAfRLwArr[2].getValue(), map);
                i |= 4;
            }
        }
        ul9uLJUM.qLct9R1Ik(f84bunfVar);
        return new ZRybOs(i, nmB4VKq, c31iUC8, map);
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return descriptor;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        ZRybOs zRybOs = (ZRybOs) obj;
        zRybOs.getClass();
        f84bunf f84bunfVar = descriptor;
        BpNwn ezDzCv6 = bpNwn.ezDzCv6(f84bunfVar);
        DAfRLw[] dAfRLwArr = ZRybOs.ul9uLJUM;
        Analytics_HltVGihH hltVGihH = Analytics_HltVGihH.f6rOkeW;
        NmB4VKq nmB4VKq = zRybOs.f6rOkeW;
        Map map = zRybOs.ezDzCv6;
        C31iUC8 c31iUC8 = zRybOs.whjgU;
        ezDzCv6.QVd7WzeM(f84bunfVar, 0, hltVGihH, nmB4VKq);
        if (ezDzCv6.wZgCypW(f84bunfVar) || c31iUC8 != null) {
            ezDzCv6.AAWjF6fH(f84bunfVar, 1, Analytics_DvFjO.f6rOkeW, c31iUC8);
        }
        if (ezDzCv6.wZgCypW(f84bunfVar) || map != null) {
            ezDzCv6.AAWjF6fH(f84bunfVar, 2, (mcuUQ) dAfRLwArr[2].getValue(), map);
        }
        ezDzCv6.LyrUgTu(f84bunfVar);
    }
}
