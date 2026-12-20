package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class Graphics_SYh6MeMC extends ml5g8EE implements HZG6iE9 {
    public bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ String ETXmI;
    public int QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_SYh6MeMC(bcOBOeMNL bcoboemnl, String str, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = bcoboemnl;
        this.ETXmI = str;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        bcOBOeMNL bcoboemnl = this.yzolvGg;
        String str = this.ETXmI;
        switch (i) {
            case 0:
                return new Graphics_SYh6MeMC(bcoboemnl, str, skjdi);
            default:
                return new Graphics_SYh6MeMC(str, bcoboemnl, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((Graphics_SYh6MeMC) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r12 == r5) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(400, r11) == r5) goto L16;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.ETXmI;
        bcOBOeMNL bcoboemnl = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                int i2 = this.QVd7WzeM;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    Graphics_CmFSidgo cmFSidgo = new Graphics_CmFSidgo(str, skjdi, 0);
                    this.AAWjF6fH = bcoboemnl;
                    this.QVd7WzeM = 1;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, cmFSidgo, this);
                    if (obj == chvqd) {
                        break;
                    }
                } else if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    bcoboemnl = this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                bcoboemnl.setValue(obj);
                break;
            default:
                int i3 = this.QVd7WzeM;
                int i4 = 2;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.QVd7WzeM = 1;
                    break;
                } else if (i3 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } else if (i3 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    bcoboemnl = this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcoboemnl.setValue((Bitmap) obj);
                    break;
                }
                ZiYF2Xle ziYF2Xle = Graphics_jYbosTTwe.f6rOkeW;
                this.AAWjF6fH = bcoboemnl;
                this.QVd7WzeM = 2;
                obj = EffectDef_kpF3wsvz.K54fJgGL(Graphics_jYbosTTwe.whjgU, new Graphics_CmFSidgo(str, skjdi, i4), this);
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_SYh6MeMC(String str, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = str;
        this.yzolvGg = bcoboemnl;
    }
}
