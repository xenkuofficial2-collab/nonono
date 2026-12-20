package com.alluka.keyflawx.playback;

import defpackage.OeH2scV0n;
import defpackage.Yh9SB1;
import defpackage.YsU7tp;
import defpackage.qcMlACWN;
import defpackage.tw5kSC8X;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class PreRenderCacheManager {
    public static volatile WeakReference VjuiSz15;

    public static void GNJJJSAf() {
        qcMlACWN VjuiSz152 = VjuiSz15();
        if (VjuiSz152 == null) {
            return;
        }
        try {
            Yh9SB1 yh9SB1 = VjuiSz152.wZgCypW;
            if (yh9SB1 != null) {
                yh9SB1.K9OlLG++;
                tw5kSC8X tw5ksc8x = yh9SB1.ezDzCv6;
                if (tw5ksc8x != null) {
                    tw5ksc8x.ul9uLJUM();
                }
            }
        } catch (Throwable unused) {
        }
        try {
            VjuiSz152.NypfFTf();
        } catch (Throwable unused2) {
        }
        try {
            OeH2scV0n oeH2scV0n = VjuiSz152.whjgU;
            if (oeH2scV0n != null) {
                oeH2scV0n.f6rOkeW();
            }
        } catch (Throwable unused3) {
        }
    }

    public static final qcMlACWN VjuiSz15() {
        try {
            qcMlACWN qcmlacwn = YsU7tp.f6rOkeW;
            if (qcmlacwn != null) {
                return qcmlacwn;
            }
        } catch (Throwable unused) {
        }
        try {
            WeakReference weakReference = VjuiSz15;
            if (weakReference != null) {
                return (qcMlACWN) weakReference.get();
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static final void registerEditorRenderer(qcMlACWN qcmlacwn) {
        if (qcmlacwn != null) {
            VjuiSz15 = new WeakReference(qcmlacwn);
        }
    }
}
