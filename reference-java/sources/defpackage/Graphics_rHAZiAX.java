package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class Graphics_rHAZiAX extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ ObpsH ETXmI;
    public /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Context yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Graphics_rHAZiAX(ObpsH obpsH, Context context, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obpsH;
        this.yzolvGg = context;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                Graphics_rHAZiAX rhaziax = new Graphics_rHAZiAX(this.ETXmI, this.yzolvGg, skjdi, 0);
                rhaziax.QVd7WzeM = obj;
                return rhaziax;
            case 1:
                Graphics_rHAZiAX rhaziax2 = new Graphics_rHAZiAX(this.ETXmI, this.yzolvGg, skjdi, 1);
                rhaziax2.QVd7WzeM = obj;
                return rhaziax2;
            default:
                Graphics_rHAZiAX rhaziax3 = new Graphics_rHAZiAX(this.ETXmI, this.yzolvGg, skjdi, 2);
                rhaziax3.QVd7WzeM = obj;
                return rhaziax3;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        zmkw5BaB zmkw5bab = (zmkw5BaB) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((Graphics_rHAZiAX) create(zmkw5bab, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        rNQUL1DZ rnqul1dz;
        OeH2scV0n wDcZsq;
        int i = this.ADIKda;
        int i2 = 25;
        Context context = this.yzolvGg;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ObpsH obpsH = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                zmkw5BaB zmkw5bab = (zmkw5BaB) this.QVd7WzeM;
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (obpsH != null) {
                        wJmQWKH wjmqwkh = obpsH.QVd7WzeM;
                        if (obpsH.ul9uLJUM() && wjmqwkh != null) {
                            Map map = GLRender_lIOc7qPJY.f6rOkeW;
                            Handler handler = MevgZs4ba.f6rOkeW;
                            Graphics_yhNhGH yhnhgh = new Graphics_yhNhGH(zmkw5bab, 1);
                            OeH2scV0n oeH2scV0n = GLRender_lIOc7qPJY.VqSO4Lt;
                            context.getClass();
                            handler.getClass();
                            if (obpsH.qLct9R1Ik == rNQUL1DZ.CONTROL || GLRender_lIOc7qPJY.kYyJL6z(obpsH)) {
                                yhnhgh.invoke(null);
                            } else {
                                List LjzdkTaiR = GLRender_lIOc7qPJY.LjzdkTaiR("anim:" + obpsH.f6rOkeW);
                                if (LjzdkTaiR != null) {
                                    yhnhgh.invoke(LjzdkTaiR);
                                } else {
                                    oeH2scV0n = GLRender_lIOc7qPJY.wG8XtF(context, obpsH, 2, new Graphics_EP5YqZ(handler, 24, yhnhgh));
                                }
                            }
                            TdWgjhvIa tdWgjhvIa = new TdWgjhvIa(17, oeH2scV0n);
                            this.QVd7WzeM = null;
                            this.AAWjF6fH = 1;
                            zmkw5bab.ezDzCv6(tdWgjhvIa, this);
                            break;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Analytics_xd5R7wH.AAWjF6fH();
                    }
                    break;
                }
                break;
            case 1:
                zmkw5BaB zmkw5bab2 = (zmkw5BaB) this.QVd7WzeM;
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (obpsH != null) {
                        rNQUL1DZ rnqul1dz2 = obpsH.qLct9R1Ik;
                        if (obpsH.ul9uLJUM() && rnqul1dz2 != (rnqul1dz = rNQUL1DZ.CONTROL) && rnqul1dz2 != rNQUL1DZ.REPEATER && rnqul1dz2 != rNQUL1DZ.REPEATER_MODIFIER) {
                            Map map2 = GLRender_lIOc7qPJY.f6rOkeW;
                            Handler handler2 = MevgZs4ba.f6rOkeW;
                            Graphics_yhNhGH yhnhgh2 = new Graphics_yhNhGH(zmkw5bab2, 2);
                            OeH2scV0n oeH2scV0n2 = GLRender_lIOc7qPJY.VqSO4Lt;
                            context.getClass();
                            handler2.getClass();
                            if (rnqul1dz2 == rnqul1dz || GLRender_lIOc7qPJY.kYyJL6z(obpsH)) {
                                yhnhgh2.invoke(null);
                            } else {
                                List LjzdkTaiR2 = GLRender_lIOc7qPJY.LjzdkTaiR("fx:" + obpsH.f6rOkeW);
                                if (LjzdkTaiR2 != null) {
                                    yhnhgh2.invoke(BVWVeKmIb.Jtx7w0m(LjzdkTaiR2));
                                } else {
                                    oeH2scV0n2 = GLRender_lIOc7qPJY.YjE2wtb2(context, obpsH, 2, new Graphics_EP5YqZ(handler2, i2, yhnhgh2));
                                }
                            }
                            TdWgjhvIa tdWgjhvIa2 = new TdWgjhvIa(18, oeH2scV0n2);
                            this.QVd7WzeM = null;
                            this.AAWjF6fH = 1;
                            zmkw5bab2.ezDzCv6(tdWgjhvIa2, this);
                            break;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Analytics_xd5R7wH.AAWjF6fH();
                    }
                    break;
                }
                break;
            default:
                zmkw5BaB zmkw5bab3 = (zmkw5BaB) this.QVd7WzeM;
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (obpsH != null) {
                        Map map3 = GLRender_lIOc7qPJY.f6rOkeW;
                        Handler handler3 = MevgZs4ba.f6rOkeW;
                        Graphics_yhNhGH yhnhgh3 = new Graphics_yhNhGH(zmkw5bab3, 4);
                        context.getClass();
                        handler3.getClass();
                        Bitmap bitmap = (Bitmap) GLRender_lIOc7qPJY.v1apS.get("sample:".concat(GLRender_lIOc7qPJY.JDp16(obpsH)));
                        if (bitmap != null) {
                            yhnhgh3.invoke(bitmap);
                            wDcZsq = GLRender_lIOc7qPJY.VqSO4Lt;
                        } else {
                            wDcZsq = GLRender_lIOc7qPJY.wDcZsq(context, obpsH, new Graphics_EP5YqZ(handler3, i2, yhnhgh3));
                        }
                        TdWgjhvIa tdWgjhvIa3 = new TdWgjhvIa(19, wDcZsq);
                        this.QVd7WzeM = null;
                        this.AAWjF6fH = 1;
                        zmkw5bab3.ezDzCv6(tdWgjhvIa3, this);
                        break;
                    }
                } else {
                    if (i5 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Analytics_xd5R7wH.AAWjF6fH();
                    }
                    break;
                }
                break;
        }
        return chvqd;
    }
}
