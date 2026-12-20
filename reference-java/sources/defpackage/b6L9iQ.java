package defpackage;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes.dex */
public final class b6L9iQ extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ boolean ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Context QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public b6L9iQ(clnTCv2M clntcv2m, Context context, Uri uri, dLG4I dlg4i, boolean Ads_z, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = clntcv2m;
        this.QVd7WzeM = context;
        this.LyrUgTu = uri;
        this.wZgCypW = dlg4i;
        this.ETXmI = Ads_z;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.wZgCypW;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        switch (i) {
            case 0:
                Context context = this.QVd7WzeM;
                return new b6L9iQ(this.ETXmI, (PoseTrack_j1bxAAM) obj4, (bcOBOeMNL) obj3, (PoseTrack_gUo9vfan) obj2, context, skjdi);
            default:
                boolean Ads_z = this.ETXmI;
                return new b6L9iQ((clnTCv2M) obj4, this.QVd7WzeM, (Uri) obj3, (dLG4I) obj2, Ads_z, skjdi);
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
        return ((b6L9iQ) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Skjdi skjdi = null;
        int i = 1;
        switch (this.ADIKda) {
            case 0:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                cHVQD chvqd = cHVQD.ADIKda;
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (this.ETXmI && ((LwZVNYDJ8) ((bcOBOeMNL) this.LyrUgTu).getValue()) == null) {
                        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                        Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc(this.wZgCypW, (Object) this.QVd7WzeM, (Skjdi) null, 2, false);
                        this.AAWjF6fH = 1;
                        obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, ryQn1YFc, this);
                        if (obj == chvqd) {
                            return chvqd;
                        }
                    }
                    return rHta768t;
                }
                if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                LwZVNYDJ8 lwZVNYDJ8 = (LwZVNYDJ8) obj;
                if (lwZVNYDJ8 != null) {
                    EffectDef_a21.AAWjF6fH = new DataModel_yluye((PoseTrack_j1bxAAM) this.yzolvGg, lwZVNYDJ8);
                    ((bcOBOeMNL) this.LyrUgTu).setValue(lwZVNYDJ8);
                }
                return rHta768t;
            default:
                Context context = this.QVd7WzeM;
                clnTCv2M clntcv2m = (clnTCv2M) this.yzolvGg;
                cHVQD chvqd2 = cHVQD.ADIKda;
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    VHWC9g vHWC9g = new VHWC9g(context, (Uri) this.LyrUgTu, skjdi, i);
                    this.AAWjF6fH = 1;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, vHWC9g, this);
                    if (obj == chvqd2) {
                        return chvqd2;
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                fdESU fdesu = (fdESU) obj;
                if (fdesu instanceof VTEAoCF) {
                    EffectDef_ts0.O6GpiiET(this.QVd7WzeM, (clnTCv2M) this.yzolvGg, (dLG4I) this.wZgCypW, this.ETXmI, new String(((VTEAoCF) fdesu).f6rOkeW, ePEtAg9.f6rOkeW), clntcv2m.btOOX());
                } else if (fdesu instanceof BJV1k) {
                    UI_exqX7Ra.whjgU(context, clntcv2m.tn9In(), false);
                } else {
                    UI_exqX7Ra.whjgU(context, clntcv2m.btOOX(), false);
                }
                return RHta768t.f6rOkeW;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public b6L9iQ(boolean Ads_z, PoseTrack_j1bxAAM j1bxaam, bcOBOeMNL bcoboemnl, PoseTrack_gUo9vfan guo9vfan, Context context, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = Ads_z;
        this.yzolvGg = j1bxaam;
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = guo9vfan;
        this.QVd7WzeM = context;
    }
}
