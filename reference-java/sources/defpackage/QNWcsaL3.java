package defpackage;

/* loaded from: classes.dex */
public final class QNWcsaL3 extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ QNWcsaL3(int i, Skjdi skjdi, int i2) {
        super(i, skjdi);
        this.ADIKda = i2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                QNWcsaL3 qNWcsaL3 = new QNWcsaL3(2, skjdi, 0);
                qNWcsaL3.AAWjF6fH = obj;
                return qNWcsaL3;
            case 1:
                QNWcsaL3 qNWcsaL32 = new QNWcsaL3(2, skjdi, 1);
                qNWcsaL32.AAWjF6fH = obj;
                return qNWcsaL32;
            case 2:
                QNWcsaL3 qNWcsaL33 = new QNWcsaL3(2, skjdi, 2);
                qNWcsaL33.AAWjF6fH = obj;
                return qNWcsaL33;
            default:
                QNWcsaL3 qNWcsaL34 = new QNWcsaL3(2, skjdi, 3);
                qNWcsaL34.AAWjF6fH = obj;
                return qNWcsaL34;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((QNWcsaL3) create((D7zN8) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((QNWcsaL3) create((a8tcdL) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 2:
                ((QNWcsaL3) create((String) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return rHta768t;
            default:
                return ((QNWcsaL3) create((Is3lbj) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        switch (this.ADIKda) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return Boolean.valueOf(!(((D7zN8) this.AAWjF6fH) instanceof Ykf7z));
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return Boolean.valueOf(((a8tcdL) this.AAWjF6fH) == a8tcdL.ADIKda);
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return RHta768t.f6rOkeW;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return Boolean.valueOf(((Is3lbj) this.AAWjF6fH) != Is3lbj.ADIKda);
        }
    }
}
