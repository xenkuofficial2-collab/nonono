package defpackage;

/* loaded from: classes.dex */
public final class T7dpkPVmm extends XKP1i implements HZG6iE9 {
    public int AAWjF6fH;
    public int ETXmI;
    public /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ NlXqXfEj4 wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public T7dpkPVmm(NlXqXfEj4 nlXqXfEj4, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = nlXqXfEj4;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        T7dpkPVmm t7dpkPVmm = new T7dpkPVmm(this.wZgCypW, skjdi);
        t7dpkPVmm.LyrUgTu = obj;
        return t7dpkPVmm;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((T7dpkPVmm) create((ju7kUcQ) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        ju7kUcQ ju7kucq;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        String str2;
        NlXqXfEj4 nlXqXfEj4 = this.wZgCypW;
        V4v3QFHZ v4v3QFHZ = nlXqXfEj4.ADIKda;
        qBgseOMd qbgseomd = nlXqXfEj4.QVd7WzeM;
        int i6 = this.yzolvGg;
        if (i6 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            ju7kucq = (ju7kUcQ) this.LyrUgTu;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (i6 != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.ETXmI;
            i2 = this.QVd7WzeM;
            i3 = this.AAWjF6fH;
            ju7kucq = (ju7kUcQ) this.LyrUgTu;
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        if (i3 >= Math.min(nlXqXfEj4.ETXmI, qbgseomd.whjgU)) {
            return RHta768t.f6rOkeW;
        }
        int i7 = i3 + 1;
        int ezDzCv6 = qbgseomd.ezDzCv6(i3);
        switch (ezDzCv6) {
            case 0:
                str = "Ads_up";
                break;
            case 1:
                Object l844Z = v4v3QFHZ.l844Z(i2);
                i2++;
                str = "down " + l844Z;
                break;
            case 2:
                str = "remove " + qbgseomd.ezDzCv6(i7) + ' ' + qbgseomd.ezDzCv6(i3 + 2);
                i7 = i3 + 3;
                break;
            case 3:
                str = "move " + qbgseomd.ezDzCv6(i7) + ' ' + qbgseomd.ezDzCv6(i3 + 2) + ' ' + qbgseomd.ezDzCv6(i3 + 3);
                i7 = i3 + 4;
                break;
            case 4:
                str = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                int ezDzCv62 = qbgseomd.ezDzCv6(i7);
                i5 = i2 + 1;
                str2 = "insertBottomUp " + ezDzCv62 + ' ' + v4v3QFHZ.l844Z(i2);
                int Ads_i8 = i4;
                str = str2;
                i7 = Ads_i8;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                int ezDzCv63 = qbgseomd.ezDzCv6(i7);
                i5 = i2 + 1;
                str2 = "insertTopDown " + ezDzCv63 + ' ' + v4v3QFHZ.l844Z(i2);
                int i82 = i4;
                str = str2;
                i7 = i82;
                i2 = i5;
                break;
            case 7:
                int UI_i9 = i2 + 1;
                Object l844Z2 = v4v3QFHZ.l844Z(i2);
                l844Z2.getClass();
                GLRender_Nah0nt.QVd7WzeM(2, l844Z2);
                i2 += 2;
                str = "apply " + ((HZG6iE9) l844Z2) + ' ' + v4v3QFHZ.l844Z(UI_i9);
                break;
            case 8:
                str = "reuse " + nlXqXfEj4.AAWjF6fH.l844Z(i);
                i++;
                break;
            default:
                str = lwH0w.pCMOplmOO(ezDzCv6, "unknown UI_op: ");
                break;
        }
        String LyrUgTu = H6OWkXZ5h.LyrUgTu(i3, ": ", str);
        this.LyrUgTu = ju7kucq;
        this.AAWjF6fH = i7;
        this.QVd7WzeM = i2;
        this.ETXmI = i;
        this.yzolvGg = 1;
        ju7kucq.whjgU(this, LyrUgTu);
        return cHVQD.ADIKda;
    }
}
