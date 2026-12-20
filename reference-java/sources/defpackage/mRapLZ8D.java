package defpackage;

/* loaded from: classes.dex */
public final class mRapLZ8D extends ml5g8EE implements GDlMcAC {
    public /* synthetic */ YwNa7r AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ XnPHA ETXmI;
    public /* synthetic */ int QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public mRapLZ8D(XnPHA xnPHA, Skjdi skjdi) {
        super(3, skjdi);
        this.ETXmI = xnPHA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x007b, code lost:
    
        if (r0.ul9uLJUM(defpackage.Is3lbj.QVd7WzeM, r8) == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(Long.MAX_VALUE, r8) == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r0.ul9uLJUM(defpackage.Is3lbj.AAWjF6fH, r8) == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0044, code lost:
    
        if (r0.ul9uLJUM(defpackage.Is3lbj.ADIKda, r8) == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(0, r8) == r7) goto L32;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        YwNa7r ywNa7r;
        int i = this.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            ywNa7r = this.AAWjF6fH;
            if (this.QVd7WzeM > 0) {
                this.ADIKda = 1;
            } else {
                this.AAWjF6fH = ywNa7r;
                this.ADIKda = 2;
            }
            return chvqd;
        }
        if (i != 1) {
            if (i == 2) {
                ywNa7r = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                this.AAWjF6fH = ywNa7r;
                this.ADIKda = 3;
            } else if (i == 3) {
                ywNa7r = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                this.AAWjF6fH = ywNa7r;
                this.ADIKda = 4;
            } else if (i == 4) {
                ywNa7r = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                this.AAWjF6fH = null;
                this.ADIKda = 5;
            } else if (i != 5) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        UI_s6jImW7A.rGxYDgGQl(obj);
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        mRapLZ8D mraplz8d = new mRapLZ8D(this.ETXmI, (Skjdi) obj3);
        mraplz8d.AAWjF6fH = (YwNa7r) obj;
        mraplz8d.QVd7WzeM = intValue;
        return mraplz8d.invokeSuspend(RHta768t.f6rOkeW);
    }
}
