package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import java.Ads_io.IOException;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Graphics_dm extends UI_wm1 {
    public final /* synthetic */ int AAWjF6fH = 0;
    public final Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_dm(eq eqVar) {
        super(7);
        Objects.requireNonNull(eqVar);
        this.QVd7WzeM = eqVar;
    }

    @Override // defpackage.UI_wm1
    public final void pyd8GKq() {
        BitmapDrawable bitmapDrawable;
        boolean Ads_z = false;
        switch (this.AAWjF6fH) {
            case 0:
                try {
                    Ads_z = Ads_Pa5mfgl5.whjgU((Context) this.QVd7WzeM);
                } catch (IklB8t | IOException | IllegalStateException unused) {
                    int i = s90.whjgU;
                    s90.l844Z();
                }
                synchronized (Net_jv1.whjgU) {
                    Net_jv1.ezDzCv6 = true;
                    Net_jv1.ul9uLJUM = Ads_z;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(Ads_z).length() + 38);
                sb.append("Update ad debug logging enablement as ");
                sb.append(Ads_z);
                String sb2 = sb.toString();
                int i2 = s90.whjgU;
                s90.HFMOOd6dn(sb2);
                return;
            case 1:
                eq eqVar = (eq) this.QVd7WzeM;
                Graphics_hp hpVar = new Graphics_hp(eqVar.l844Z, eqVar.UgSSdblux.ADIKda);
                synchronized (eqVar.f6rOkeW) {
                    try {
                        Graphics_eUIIUBuip euiiubuip = h32.YjE2wtb2.yzolvGg;
                        Graphics_eUIIUBuip.YjE2wtb2(eqVar.pCMOplmOO, hpVar);
                    } catch (IllegalArgumentException unused2) {
                        int i3 = s90.whjgU;
                        s90.AAWjF6fH(5);
                    }
                }
                return;
            default:
                UI_qPOQV9uC qpoqv9uc = (UI_qPOQV9uC) this.QVd7WzeM;
                KJ0eGKOw kJ0eGKOw = h32.YjE2wtb2.LjzdkTaiR;
                Bitmap bitmap = (Bitmap) kJ0eGKOw.f6rOkeW.get(Integer.valueOf(qpoqv9uc.QVd7WzeM.LjzdkTaiR.LyrUgTu));
                if (bitmap != null) {
                    ov1 ov1Var = qpoqv9uc.QVd7WzeM.LjzdkTaiR;
                    boolean z2 = ov1Var.ETXmI;
                    float f = ov1Var.yzolvGg;
                    Activity activity = qpoqv9uc.AAWjF6fH;
                    if (!z2 || f <= TimelineKeyframeEngine.ezDzCv6 || f > 25.0f) {
                        bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                    } else {
                        try {
                            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
                            Bitmap createBitmap = Bitmap.createBitmap(createScaledBitmap);
                            RenderScript create = RenderScript.create(activity);
                            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
                            Allocation createFromBitmap = Allocation.createFromBitmap(create, createScaledBitmap);
                            Allocation createFromBitmap2 = Allocation.createFromBitmap(create, createBitmap);
                            create2.setRadius(f);
                            create2.setInput(createFromBitmap);
                            create2.forEach(createFromBitmap2);
                            createFromBitmap2.copyTo(createBitmap);
                            bitmapDrawable = new BitmapDrawable(activity.getResources(), createBitmap);
                        } catch (RuntimeException unused3) {
                            bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                        }
                    }
                    UI_d22.ETXmI.post(new c51(this, 2, bitmapDrawable));
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Graphics_dm(UI_qPOQV9uC qpoqv9uc) {
        super(7);
        this.QVd7WzeM = qpoqv9uc;
    }

    public Graphics_dm(Context context) {
        super(7);
        this.QVd7WzeM = context;
    }
}
