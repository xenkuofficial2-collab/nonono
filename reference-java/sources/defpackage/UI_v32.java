package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class UI_v32 extends FrameLayout implements View.OnClickListener {
    public final UI_qPOQV9uC AAWjF6fH;
    public final ImageButton ADIKda;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public UI_v32(Context context, K78uV k78uV, UI_qPOQV9uC qpoqv9uc) {
        super(context);
        Drawable drawable;
        this.AAWjF6fH = qpoqv9uc;
        setOnClickListener(this);
        ImageButton imageButton = new ImageButton(context);
        this.ADIKda = imageButton;
        String str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fZaKR2H);
        if (TextUtils.isEmpty(str) || "default".equals(str)) {
            imageButton.setImageResource(R.drawable.btn_dialog);
        } else {
            Resources ezDzCv6 = h32.YjE2wtb2.pCMOplmOO.ezDzCv6();
            if (ezDzCv6 != null) {
                try {
                } catch (Resources.NotFoundException unused) {
                    int i = s90.whjgU;
                    s90.ezDzCv6("Close button resource not found, falling back to default.");
                    drawable = null;
                }
                if ("white".equals(str)) {
                    drawable = ezDzCv6.getDrawable(com.eureka.keytools.R.drawable.admob_close_button_white_circle_black_cross);
                } else {
                    if ("black".equals(str)) {
                        drawable = ezDzCv6.getDrawable(com.eureka.keytools.R.drawable.admob_close_button_black_circle_white_cross);
                    }
                    drawable = null;
                }
                if (drawable == null) {
                    imageButton.setImageResource(R.drawable.btn_dialog);
                } else {
                    imageButton.setImageDrawable(drawable);
                    imageButton.setScaleType(ImageView.ScaleType.CENTER);
                }
            } else {
                imageButton.setImageResource(R.drawable.btn_dialog);
            }
        }
        this.ADIKda.setBackgroundColor(0);
        this.ADIKda.setOnClickListener(this);
        ImageButton imageButton2 = this.ADIKda;
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        imageButton2.setPadding(pj0.whjgU(context, k78uV.f6rOkeW), pj0.K9OlLG(context.getResources().getDisplayMetrics(), 0), pj0.K9OlLG(context.getResources().getDisplayMetrics(), k78uV.whjgU), pj0.K9OlLG(context.getResources().getDisplayMetrics(), k78uV.ezDzCv6));
        this.ADIKda.setContentDescription("Interstitial close button");
        addView(this.ADIKda, new FrameLayout.LayoutParams(pj0.K9OlLG(context.getResources().getDisplayMetrics(), k78uV.ul9uLJUM + k78uV.f6rOkeW + k78uV.whjgU), pj0.K9OlLG(context.getResources().getDisplayMetrics(), k78uV.ul9uLJUM + k78uV.ezDzCv6), 17));
        qc qcVar = PoseTrack_tc.czBZ9f;
        g5 g5Var = g5.l844Z;
        long longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(qcVar)).longValue();
        if (longValue <= 0) {
            return;
        }
        c22 c22Var = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.YaynioL8)).booleanValue() ? new c22(this) : null;
        this.ADIKda.setAlpha(TimelineKeyframeEngine.ezDzCv6);
        this.ADIKda.animate().alpha(1.0f).setDuration(longValue).setListener(c22Var);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        UI_qPOQV9uC qpoqv9uc = this.AAWjF6fH;
        if (qpoqv9uc != null) {
            qpoqv9uc.rDKpR1 = 2;
            qpoqv9uc.AAWjF6fH.finish();
        }
    }
}
