package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class PoseTrack_U4mDyNAu4 implements PointerInputEventHandler {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ Object ADIKda;
    public final /* synthetic */ bcOBOeMNL HFMOOd6dn;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 1;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ Object pCMOplmOO;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ float whjgU;

    public PoseTrack_U4mDyNAu4(float f, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, bcOBOeMNL bcoboemnl9) {
        this.whjgU = f;
        this.ezDzCv6 = bcoboemnl;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = bcoboemnl3;
        this.UgSSdblux = bcoboemnl4;
        this.HFMOOd6dn = bcoboemnl5;
        this.pCMOplmOO = bcoboemnl6;
        this.ADIKda = bcoboemnl7;
        this.AAWjF6fH = bcoboemnl8;
        this.QVd7WzeM = bcoboemnl9;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj = this.QVd7WzeM;
        Object obj2 = this.AAWjF6fH;
        Object obj3 = this.ADIKda;
        Object obj4 = this.pCMOplmOO;
        switch (i) {
            case 0:
                final MnRVUi mnRVUi = (MnRVUi) obj4;
                final DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj3;
                final String str = (String) obj2;
                final RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) obj;
                final bcOBOeMNL bcoboemnl = this.ezDzCv6;
                final float f = this.whjgU;
                final bcOBOeMNL bcoboemnl2 = this.ul9uLJUM;
                final bcOBOeMNL bcoboemnl3 = this.l844Z;
                final bcOBOeMNL bcoboemnl4 = this.UgSSdblux;
                final bcOBOeMNL bcoboemnl5 = this.HFMOOd6dn;
                Object ul9uLJUM = PvRAL9.ul9uLJUM(xNqlM46, null, null, null, new dLG4I() { // from class: urgkMuXX
                    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
                    
                        if (defpackage.TimelineKeyframeEngine.LjzdkTaiR(r8, r3, r9, r10, r11.f6rOkeW, ((java.lang.Number) r4.getValue()).intValue(), r8) != false) goto L24;
                     */
                    @Override // defpackage.dLG4I
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj5) {
                        float f2;
                        Object obj6;
                        GXIrryl0 gXIrryl0 = (GXIrryl0) obj5;
                        Iterator it = ((Iterable) bcOBOeMNL.this.getValue()).iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            f2 = f;
                            if (!hasNext) {
                                obj6 = null;
                                break;
                            }
                            obj6 = it.next();
                            if (Math.abs(TimelineKeyframeEngine.wZgCypW(((Number) obj6).longValue(), f2) - Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32))) <= ((PoseTrack_QktTpJUK) xNqlM46).f6rOkeW() * 14.0f) {
                                break;
                            }
                        }
                        Long l = (Long) obj6;
                        float f3 = TimelineKeyframeEngine.ezDzCv6;
                        if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                            f3 = 1000.0f * (Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)) / f2);
                        }
                        float f4 = f3;
                        MnRVUi mnRVUi2 = mnRVUi;
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        if (l == null) {
                        }
                        DataModel_ku1nCC8J ku1ncc8j2 = ku1ncc8j;
                        if (l == null) {
                            ku1ncc8j2.clear();
                            float f5 = TimelineKeyframeEngine.f6rOkeW;
                            ((dLG4I) bcoboemnl5.getValue()).invoke(null);
                            return rHta768t2;
                        }
                        DataModel_ghIqyIBc ghiqyibc = new DataModel_ghIqyIBc(mnRVUi2.f6rOkeW, str, l);
                        if (!ku1ncc8j2.remove(ghiqyibc)) {
                            ku1ncc8j2.add(ghiqyibc);
                        }
                        return rHta768t2;
                    }
                }, skjdi, 7);
                return ul9uLJUM == chvqd ? ul9uLJUM : rHta768t;
            default:
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new UgTIUoBrl(this.whjgU, this.ezDzCv6, this.ul9uLJUM, this.l844Z, this.UgSSdblux, this.HFMOOd6dn, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) obj, null), skjdi);
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
        }
    }

    public PoseTrack_U4mDyNAu4(bcOBOeMNL bcoboemnl, float f, MnRVUi mnRVUi, bcOBOeMNL bcoboemnl2, DataModel_ku1nCC8J ku1ncc8j, String str, bcOBOeMNL bcoboemnl3, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5) {
        this.ezDzCv6 = bcoboemnl;
        this.whjgU = f;
        this.pCMOplmOO = mnRVUi;
        this.ul9uLJUM = bcoboemnl2;
        this.ADIKda = ku1ncc8j;
        this.AAWjF6fH = str;
        this.l844Z = bcoboemnl3;
        this.QVd7WzeM = rIs4oPKOG;
        this.UgSSdblux = bcoboemnl4;
        this.HFMOOd6dn = bcoboemnl5;
    }
}
