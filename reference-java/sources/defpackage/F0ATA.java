package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class F0ATA {
    public static final List f6rOkeW;

    static {
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("chroma_key");
        uPO8W upo8w = new uPO8W("keyR", "Key R", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Screen", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w2 = new uPO8W("keyG", "Key G", 0.69f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Screen", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w3 = new uPO8W("keyB", "Key B", 0.25f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Screen", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w4 = new uPO8W("tolerance", "Tolerance", 0.25f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Screen", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w5 = new uPO8W("softness", "Softness", 0.1f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Screen", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w6 = new uPO8W("preBlur", "Pre-blur", 2.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, null, "Screen", null, 0, false, null, false, null, null, 32608);
        uPO8W upo8w7 = new uPO8W("clipBlack", "Clip Black", 0.05f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Matte", null, 0, false, null, false, null, null, 32576);
        uPO8W upo8w8 = new uPO8W("clipWhite", "Clip White", 0.95f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Matte", null, 0, false, null, false, null, null, 32576);
        wecL2D87 wecl2d87 = wecL2D87.BOOL;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(upo8w, upo8w2, upo8w3, upo8w4, upo8w5, upo8w6, upo8w7, upo8w8, new uPO8W("invert", "Invert", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Matte", null, 0, false, null, false, null, null, 32544), new uPO8W("choke", "Choke", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 20.0f, TimelineKeyframeEngine.ezDzCv6, null, "Matte", null, 0, false, null, false, null, null, 32608), new uPO8W("feather", "Feather", 1.0f, TimelineKeyframeEngine.ezDzCv6, 20.0f, TimelineKeyframeEngine.ezDzCv6, null, "Matte", null, 0, false, null, false, null, null, 32608), new uPO8W("showMatte", "Show Matte", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Matte", null, 0, false, null, false, null, null, 32544), new uPO8W("spill", "Spill Suppression", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Spill", null, 0, false, null, false, null, null, 32576), new uPO8W("spillBias", "Spill Bias", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Spill", null, 0, false, null, false, null, null, 32576));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Key Color", "keyR", "keyG", "keyB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        f6rOkeW = oq9Xze3p.w1oFEcp8(new ObpsH("chroma_key", "Chroma Key", "Keying", w1oFEcp8, oq9Xze3p.w1oFEcp8(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, null, null, TimelineKeyframeEngine.ezDzCv6, null, LjzdkTaiR, null, null, null, null, null, null, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("green_screen", "Green Screen", P70L5.VIhQS3(new DataModel_yluye("keyR", valueOf), new DataModel_yluye("keyG", Float.valueOf(0.69f)), new DataModel_yluye("keyB", Float.valueOf(0.25f)))), new uhcXuDzt0("blue_screen", "Blue Screen", P70L5.VIhQS3(new DataModel_yluye("keyR", valueOf), new DataModel_yluye("keyG", Float.valueOf(0.28f)), new DataModel_yluye("keyB", Float.valueOf(0.73f))))), null, null, 0, f6rOkeW2, null, null, 125564896), KYG72hLh.f6rOkeW);
    }

    public static List f6rOkeW() {
        return f6rOkeW;
    }
}
