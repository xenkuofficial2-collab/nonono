package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class m1sdIict extends ml5g8EE implements HZG6iE9 {
    public byte[] AAWjF6fH;
    public A9rhusi3U ADIKda;
    public int ETXmI;
    public final /* synthetic */ UI_XLz1l K9OlLG;
    public /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ GFJAX3 VqSO4Lt;
    public final /* synthetic */ YwNa7r qLct9R1Ik;
    public final /* synthetic */ nioH8zx[] wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public m1sdIict(nioH8zx[] nioh8zxArr, UI_XLz1l xLz1l, GFJAX3 gfjax3, YwNa7r ywNa7r, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = nioh8zxArr;
        this.K9OlLG = xLz1l;
        this.VqSO4Lt = gfjax3;
        this.qLct9R1Ik = ywNa7r;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        m1sdIict m1sdiict = new m1sdIict(this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, skjdi);
        m1sdiict.LyrUgTu = obj;
        return m1sdiict;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((m1sdIict) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x008a, code lost:
    
        if (r11 == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00db, code lost:
    
        if (r18.VqSO4Lt.whjgU(r18.qLct9R1Ik, r11, r18) == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        if (r5 != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00dd, code lost:
    
        return r7;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00db -> B:11:0x0078). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object[] objArr;
        int i;
        A9rhusi3U a9rhusi3U;
        byte[] bArr;
        int i2;
        Object obj2;
        ba1 ba1Var = EffectDef_kpF3wsvz.VqSO4Lt;
        int i3 = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i3 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            umLoksz umloksz = (umLoksz) this.LyrUgTu;
            int length = this.wZgCypW.length;
            if (length != 0) {
                objArr = new Object[length];
                vgE25n5N.WfEYtijf(0, length, ba1Var, objArr);
                aUIWPV whjgU = EffectDef_kpF3wsvz.whjgU(length, 6, null);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                for (int i4 = 0; i4 < length; i4++) {
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new YVRktTv(this.wZgCypW, i4, atomicInteger, whjgU, (Skjdi) null, 0), 3);
                }
                i = length;
                a9rhusi3U = whjgU;
                bArr = new byte[length];
                i2 = 0;
            }
            return RHta768t.f6rOkeW;
        }
        if (i3 == 1) {
            i2 = this.ETXmI;
            i = this.QVd7WzeM;
            bArr = this.AAWjF6fH;
            a9rhusi3U = this.ADIKda;
            objArr = (Object[]) this.LyrUgTu;
            UI_s6jImW7A.rGxYDgGQl(obj);
            obj2 = ((HE9oo0) obj).f6rOkeW;
            K0nzAmpx k0nzAmpx = (K0nzAmpx) HE9oo0.f6rOkeW(obj2);
            if (k0nzAmpx != null) {
                while (true) {
                    int i5 = k0nzAmpx.f6rOkeW;
                    Object obj3 = objArr[i5];
                    objArr[i5] = k0nzAmpx.whjgU;
                    if (obj3 == ba1Var) {
                        i--;
                    }
                    if (bArr[i5] != i2) {
                        bArr[i5] = (byte) i2;
                        k0nzAmpx = (K0nzAmpx) HE9oo0.f6rOkeW(a9rhusi3U.l844Z());
                        if (k0nzAmpx != null) {
                        }
                    }
                    if (i == 0) {
                        BRJ3OYtB[] bRJ3OYtBArr = new BRJ3OYtB[((nioH8zx[]) this.K9OlLG.QVd7WzeM).length];
                        vgE25n5N.nRQYckxJL(0, 0, 14, objArr, bRJ3OYtBArr);
                        this.LyrUgTu = objArr;
                        this.ADIKda = a9rhusi3U;
                        this.AAWjF6fH = bArr;
                        this.QVd7WzeM = i;
                        this.ETXmI = i2;
                        this.yzolvGg = 3;
                    }
                }
            }
            return RHta768t.f6rOkeW;
        }
        if (i3 != 2 && i3 != 3) {
            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = this.ETXmI;
        i = this.QVd7WzeM;
        bArr = this.AAWjF6fH;
        a9rhusi3U = this.ADIKda;
        objArr = (Object[]) this.LyrUgTu;
        UI_s6jImW7A.rGxYDgGQl(obj);
        i2 = (byte) (i2 + 1);
        this.LyrUgTu = objArr;
        this.ADIKda = a9rhusi3U;
        this.AAWjF6fH = bArr;
        this.QVd7WzeM = i;
        this.ETXmI = i2;
        this.yzolvGg = 1;
        obj2 = a9rhusi3U.rj2oTU(this);
    }
}
