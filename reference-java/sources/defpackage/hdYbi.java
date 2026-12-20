package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class hdYbi {
    public static final List ETXmI;
    public static final hdYbi K9OlLG;
    public static final hdYbi LjzdkTaiR;
    public static final List LyrUgTu;
    public static final hdYbi O6GpiiET;
    public static final Model3D_ts1 QVd7WzeM;
    public static final hdYbi VqSO4Lt;
    public static final /* synthetic */ hdYbi[] efpUr;
    public static final hdYbi kYyJL6z;
    public static final hdYbi nccOKIk2y;
    public static final hdYbi qLct9R1Ik;
    public static final hdYbi rGxYDgGQl;
    public static final hdYbi rj2oTU;
    public static final hdYbi u7AVZt5;
    public static final hdYbi v1apS;
    public static final /* synthetic */ OymPr wG8XtF;
    public static final hdYbi wZgCypW;
    public static final List yzolvGg;
    public final String AAWjF6fH;
    public final String ADIKda;

    static {
        hdYbi hdybi = new hdYbi("POS_X", "kfPosX", 0, "Position X");
        wZgCypW = hdybi;
        hdYbi hdybi2 = new hdYbi("POS_Y", "kfPosY", 1, "Position Y");
        K9OlLG = hdybi2;
        hdYbi hdybi3 = new hdYbi("POS_Z", "kfPosZ", 2, "Position Z");
        VqSO4Lt = hdybi3;
        hdYbi hdybi4 = new hdYbi("SCALE", "kfScale", 3, "Scale X");
        qLct9R1Ik = hdybi4;
        hdYbi hdybi5 = new hdYbi("SCALE_Y", "kfScaleY", 4, "Scale Y");
        rj2oTU = hdybi5;
        hdYbi hdybi6 = new hdYbi("ROTATION", "kfRotate", 5, "Rotation");
        rGxYDgGQl = hdybi6;
        hdYbi hdybi7 = new hdYbi("ROTATION_X", "kfRotateX", 6, "Rotation X");
        O6GpiiET = hdybi7;
        hdYbi hdybi8 = new hdYbi("ROTATION_Y", "kfRotateY", 7, "Rotation Y");
        v1apS = hdybi8;
        hdYbi hdybi9 = new hdYbi("OPACITY", "kfOpacity", 8, "Opacity");
        LjzdkTaiR = hdybi9;
        hdYbi hdybi10 = new hdYbi("ANCHOR_X", "kfAnchorX", 9, "Anchor X");
        kYyJL6z = hdybi10;
        hdYbi hdybi11 = new hdYbi("ANCHOR_Y", "kfAnchorY", 10, "Anchor Y");
        u7AVZt5 = hdybi11;
        hdYbi hdybi12 = new hdYbi("STRENGTH", "kfStrength", 11, "Anim Strength");
        nccOKIk2y = hdybi12;
        hdYbi[] hdybiArr = {hdybi, hdybi2, hdybi3, hdybi4, hdybi5, hdybi6, hdybi7, hdybi8, hdybi9, hdybi10, hdybi11, hdybi12};
        efpUr = hdybiArr;
        wG8XtF = new OymPr(hdybiArr);
        QVd7WzeM = new Model3D_ts1(26);
        ETXmI = oq9Xze3p.w1oFEcp8(hdybi, hdybi2, hdybi3, hdybi4, hdybi5, hdybi6, hdybi7, hdybi8, hdybi9, hdybi10, hdybi11);
        yzolvGg = oq9Xze3p.w1oFEcp8(hdybi, hdybi2, hdybi3);
        LyrUgTu = oq9Xze3p.w1oFEcp8(hdybi7, hdybi8, hdybi6);
    }

    public hdYbi(String str, String str2, int i, String str3) {
        this.ADIKda = str2;
        this.AAWjF6fH = str3;
    }

    public static hdYbi valueOf(String str) {
        return (hdYbi) Enum.valueOf(hdYbi.class, str);
    }

    public static hdYbi[] values() {
        return (hdYbi[]) efpUr.clone();
    }
}
