package defpackage;

/* loaded from: classes2.dex */
public final class NoxK2 extends ml5g8EE implements GDlMcAC {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public /* synthetic */ Object ETXmI;
    public /* synthetic */ YwNa7r QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ NoxK2(Object obj, Skjdi skjdi, int i) {
        super(3, skjdi);
        this.ADIKda = i;
        this.yzolvGg = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        if (r9 == r4) goto L25;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        YwNa7r ywNa7r;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ywNa7r = this.QVd7WzeM;
                    Object obj3 = this.ETXmI;
                    this.QVd7WzeM = ywNa7r;
                    this.AAWjF6fH = 1;
                    obj = ((HZG6iE9) obj2).invoke(obj3, this);
                    break;
                } else if (i2 == 1) {
                    ywNa7r = this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } else if (i2 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                this.QVd7WzeM = null;
                this.AAWjF6fH = 2;
                if (ywNa7r.ul9uLJUM(obj, this) != chvqd) {
                }
                break;
            default:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    YwNa7r ywNa7r2 = this.QVd7WzeM;
                    Throwable th = (Throwable) this.ETXmI;
                    ZRybOs zRybOs = new ZRybOs(((FffiRVf) obj2).whjgU.f6rOkeW(null), null, null);
                    th.getMessage();
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = 1;
                    if (ywNa7r2.ul9uLJUM(zRybOs, this) == chvqd) {
                        break;
                    }
                } else if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
        }
        return chvqd;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.yzolvGg;
        YwNa7r ywNa7r = (YwNa7r) obj;
        switch (i) {
            case 0:
                NoxK2 noxK2 = new NoxK2((HZG6iE9) obj4, (Skjdi) obj3, 0);
                noxK2.QVd7WzeM = ywNa7r;
                noxK2.ETXmI = obj2;
                return noxK2.invokeSuspend(rHta768t);
            default:
                NoxK2 noxK22 = new NoxK2((FffiRVf) obj4, (Skjdi) obj3, 1);
                noxK22.QVd7WzeM = ywNa7r;
                noxK22.ETXmI = (Throwable) obj2;
                return noxK22.invokeSuspend(rHta768t);
        }
    }
}
