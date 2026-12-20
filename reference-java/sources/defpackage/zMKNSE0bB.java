package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class zMKNSE0bB {
    public Object AAWjF6fH;
    public Object ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;
    public Object f6rOkeW = new CV2yo2cE();
    public Object whjgU = new CV2yo2cE();
    public Object ezDzCv6 = new CV2yo2cE();
    public Object ul9uLJUM = new CV2yo2cE();
    public Object l844Z = new teM5N(TimelineKeyframeEngine.ezDzCv6);
    public Object UgSSdblux = new teM5N(TimelineKeyframeEngine.ezDzCv6);
    public Object HFMOOd6dn = new teM5N(TimelineKeyframeEngine.ezDzCv6);
    public Object pCMOplmOO = new teM5N(TimelineKeyframeEngine.ezDzCv6);

    public zMKNSE0bB() {
        int i = 0;
        this.ADIKda = new Graphics_yhKfRoIU(i);
        this.AAWjF6fH = new Graphics_yhKfRoIU(i);
        this.QVd7WzeM = new Graphics_yhKfRoIU(i);
        this.ETXmI = new Graphics_yhKfRoIU(i);
    }

    public static aenmv2 ezDzCv6(TypedArray typedArray, int i, aenmv2 aenmv2Var) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue != null) {
            int i2 = peekValue.type;
            if (i2 == 5) {
                return new teM5N(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new s7BVW(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return aenmv2Var;
    }

    public static zMKNSE0bB whjgU(Context context, AttributeSet attributeSet, int i, int i2) {
        teM5N tem5n = new teM5N(TimelineKeyframeEngine.ezDzCv6);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XrnpDMR1C.ul9uLJUM, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        if (resourceId2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, resourceId2);
        }
        TypedArray obtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(XrnpDMR1C.UgSSdblux);
        try {
            int i3 = obtainStyledAttributes2.getInt(0, 0);
            int i4 = obtainStyledAttributes2.getInt(3, i3);
            int i5 = obtainStyledAttributes2.getInt(4, i3);
            int i6 = obtainStyledAttributes2.getInt(2, i3);
            int i7 = obtainStyledAttributes2.getInt(1, i3);
            aenmv2 ezDzCv6 = ezDzCv6(obtainStyledAttributes2, 5, tem5n);
            aenmv2 ezDzCv62 = ezDzCv6(obtainStyledAttributes2, 8, ezDzCv6);
            aenmv2 ezDzCv63 = ezDzCv6(obtainStyledAttributes2, 9, ezDzCv6);
            aenmv2 ezDzCv64 = ezDzCv6(obtainStyledAttributes2, 7, ezDzCv6);
            aenmv2 ezDzCv65 = ezDzCv6(obtainStyledAttributes2, 6, ezDzCv6);
            zMKNSE0bB zmknse0bb = new zMKNSE0bB();
            zmknse0bb.f6rOkeW = EffectDef_mkhcLAB.wDcZsq(i4);
            zmknse0bb.l844Z = ezDzCv62;
            zmknse0bb.whjgU = EffectDef_mkhcLAB.wDcZsq(i5);
            zmknse0bb.UgSSdblux = ezDzCv63;
            zmknse0bb.ezDzCv6 = EffectDef_mkhcLAB.wDcZsq(i6);
            zmknse0bb.HFMOOd6dn = ezDzCv64;
            zmknse0bb.ul9uLJUM = EffectDef_mkhcLAB.wDcZsq(i7);
            zmknse0bb.pCMOplmOO = ezDzCv65;
            return zmknse0bb;
        } finally {
            obtainStyledAttributes2.recycle();
        }
    }

    public vo0 UgSSdblux() {
        Bundle bundle = new Bundle();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue()) {
            Bundle bundle2 = ((mn0) this.QVd7WzeM).rGxYDgGQl;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean("ls", false);
        }
        vo0 l844Z = l844Z(bundle);
        yo0 yo0Var = (yo0) this.f6rOkeW;
        h2YQEP[] h2yqepArr = {l844Z, (h2YQEP) ((jr1) this.HFMOOd6dn).ul9uLJUM()};
        yo0Var.getClass();
        List asList = Arrays.asList(h2yqepArr);
        UI_Vf3bI vf3bI = new UI_Vf3bI(7, this, l844Z, bundle);
        GLRender_NOXDWhz NypfFTf = PoseTrack_fr1.NypfFTf(asList);
        return new t1(yo0Var, (Object) wo0.REQUEST_PARCEL, (String) null, (h2YQEP) NypfFTf.rj2oTU(kc.UgSSdblux, kq.pCMOplmOO), asList, (h2YQEP) NypfFTf.rj2oTU(vf3bI, yo0Var.f6rOkeW)).rGxYDgGQl();
    }

    public zMKNSE0bB f6rOkeW() {
        zMKNSE0bB zmknse0bb = new zMKNSE0bB();
        zmknse0bb.f6rOkeW = (EffectDef_mkhcLAB) this.f6rOkeW;
        zmknse0bb.whjgU = (EffectDef_mkhcLAB) this.whjgU;
        zmknse0bb.ezDzCv6 = (EffectDef_mkhcLAB) this.ezDzCv6;
        zmknse0bb.ul9uLJUM = (EffectDef_mkhcLAB) this.ul9uLJUM;
        zmknse0bb.l844Z = (aenmv2) this.l844Z;
        zmknse0bb.UgSSdblux = (aenmv2) this.UgSSdblux;
        zmknse0bb.HFMOOd6dn = (aenmv2) this.HFMOOd6dn;
        zmknse0bb.pCMOplmOO = (aenmv2) this.pCMOplmOO;
        zmknse0bb.ADIKda = (Graphics_yhKfRoIU) this.ADIKda;
        zmknse0bb.AAWjF6fH = (Graphics_yhKfRoIU) this.AAWjF6fH;
        zmknse0bb.QVd7WzeM = (Graphics_yhKfRoIU) this.QVd7WzeM;
        zmknse0bb.ETXmI = (Graphics_yhKfRoIU) this.ETXmI;
        return zmknse0bb;
    }

    public vo0 l844Z(Bundle bundle) {
        ((f30) this.ETXmI).wZgCypW();
        yo0 yo0Var = (yo0) this.f6rOkeW;
        Objects.requireNonNull(yo0Var);
        s71 LyrUgTu = ((PoseTrack_BwRocq) this.ADIKda).LyrUgTu(new Bundle(), bundle);
        return new t1(yo0Var, (Object) wo0.SIGNALS, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, (h2YQEP) LyrUgTu).rGxYDgGQl();
    }

    public boolean ul9uLJUM(RectF rectF) {
        boolean Ads_z = ((Graphics_yhKfRoIU) this.ETXmI).getClass().equals(Graphics_yhKfRoIU.class) && ((Graphics_yhKfRoIU) this.AAWjF6fH).getClass().equals(Graphics_yhKfRoIU.class) && ((Graphics_yhKfRoIU) this.ADIKda).getClass().equals(Graphics_yhKfRoIU.class) && ((Graphics_yhKfRoIU) this.QVd7WzeM).getClass().equals(Graphics_yhKfRoIU.class);
        float f6rOkeW = ((aenmv2) this.l844Z).f6rOkeW(rectF);
        return Ads_z && ((((aenmv2) this.UgSSdblux).f6rOkeW(rectF) > f6rOkeW ? 1 : (((aenmv2) this.UgSSdblux).f6rOkeW(rectF) == f6rOkeW ? 0 : -1)) == 0 && (((aenmv2) this.pCMOplmOO).f6rOkeW(rectF) > f6rOkeW ? 1 : (((aenmv2) this.pCMOplmOO).f6rOkeW(rectF) == f6rOkeW ? 0 : -1)) == 0 && (((aenmv2) this.HFMOOd6dn).f6rOkeW(rectF) > f6rOkeW ? 1 : (((aenmv2) this.HFMOOd6dn).f6rOkeW(rectF) == f6rOkeW ? 0 : -1)) == 0) && ((((EffectDef_mkhcLAB) this.whjgU) instanceof CV2yo2cE) && (((EffectDef_mkhcLAB) this.f6rOkeW) instanceof CV2yo2cE) && (((EffectDef_mkhcLAB) this.ezDzCv6) instanceof CV2yo2cE) && (((EffectDef_mkhcLAB) this.ul9uLJUM) instanceof CV2yo2cE));
    }
}
