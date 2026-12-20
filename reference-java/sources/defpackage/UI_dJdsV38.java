package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public class UI_dJdsV38 extends EffectDef_sTjtLM2WD {
    public final /* synthetic */ int ezDzCv6;
    public final Object l844Z;
    public final Window ul9uLJUM;

    public UI_dJdsV38(Window window, UI_ld9AgrP2i ld9agrp2i, int i) {
        WindowInsetsController insetsController;
        this.ezDzCv6 = i;
        switch (i) {
            case 1:
                insetsController = window.getInsetsController();
                this.l844Z = insetsController;
                this.ul9uLJUM = window;
                break;
            default:
                this.ul9uLJUM = window;
                this.l844Z = ld9agrp2i;
                break;
        }
    }

    @Override // defpackage.EffectDef_sTjtLM2WD
    public final void JDp16() {
        int i = this.ezDzCv6;
        Object obj = this.l844Z;
        switch (i) {
            case 0:
                for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                    if ((7 & i2) != 0) {
                        if (i2 == 1) {
                            nRQYckxJL(4);
                            this.ul9uLJUM.clearFlags(1024);
                        } else if (i2 == 2) {
                            nRQYckxJL(2);
                        } else if (i2 == 8) {
                            ((UI_UCRH6ME) ((UI_ld9AgrP2i) obj).AAWjF6fH).efpUr();
                        }
                    }
                }
                break;
            default:
                ((WindowInsetsController) obj).show(7);
                break;
        }
    }

    public final void Je7HgT(int i) {
        int i2 = this.ezDzCv6;
        Window window = this.ul9uLJUM;
        switch (i2) {
            case 0:
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
                break;
            default:
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(i | decorView2.getSystemUiVisibility());
                break;
        }
    }

    @Override // defpackage.EffectDef_sTjtLM2WD
    public final void YjE2wtb2(boolean Ads_z) {
        int i = this.ezDzCv6;
        Window window = this.ul9uLJUM;
        switch (i) {
            case 0:
                if (!Ads_z) {
                    nRQYckxJL(8192);
                    break;
                } else {
                    window.clearFlags(67108864);
                    window.addFlags(Integer.MIN_VALUE);
                    Je7HgT(8192);
                    break;
                }
            default:
                Object obj = this.l844Z;
                if (!Ads_z) {
                    if (window != null) {
                        nRQYckxJL(8192);
                    }
                    ((WindowInsetsController) obj).setSystemBarsAppearance(0, 8);
                    break;
                } else {
                    if (window != null) {
                        Je7HgT(8192);
                    }
                    ((WindowInsetsController) obj).setSystemBarsAppearance(8, 8);
                    break;
                }
        }
    }

    public final void nRQYckxJL(int i) {
        int i2 = this.ezDzCv6;
        Window window = this.ul9uLJUM;
        switch (i2) {
            case 0:
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
                break;
            default:
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility((~i) & decorView2.getSystemUiVisibility());
                break;
        }
    }

    @Override // defpackage.EffectDef_sTjtLM2WD
    public final void v1apS() {
        int i = this.ezDzCv6;
        Object obj = this.l844Z;
        switch (i) {
            case 0:
                for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                    if ((7 & i2) != 0) {
                        if (i2 == 1) {
                            Je7HgT(4);
                        } else if (i2 == 2) {
                            Je7HgT(2);
                        } else if (i2 == 8) {
                            ((UI_UCRH6ME) ((UI_ld9AgrP2i) obj).AAWjF6fH).LyrUgTu();
                        }
                    }
                }
                break;
            default:
                ((WindowInsetsController) obj).hide(7);
                break;
        }
    }

    @Override // defpackage.EffectDef_sTjtLM2WD
    public void wDcZsq() {
        int i = this.ezDzCv6;
        Window window = this.ul9uLJUM;
        switch (i) {
            case 0:
                window.getDecorView().setTag(356039078, 2);
                nRQYckxJL(2048);
                Je7HgT(4096);
                break;
            default:
                if (window == null) {
                    ((WindowInsetsController) this.l844Z).setSystemBarsBehavior(2);
                    break;
                } else {
                    window.getDecorView().setTag(356039078, 2);
                    nRQYckxJL(2048);
                    Je7HgT(4096);
                    break;
                }
        }
    }

    @Override // defpackage.EffectDef_sTjtLM2WD
    public final void wG8XtF(boolean Ads_z) {
        int i = this.ezDzCv6;
        Window window = this.ul9uLJUM;
        switch (i) {
            case 0:
                if (!Ads_z) {
                    nRQYckxJL(16);
                    break;
                } else {
                    window.clearFlags(134217728);
                    window.addFlags(Integer.MIN_VALUE);
                    Je7HgT(16);
                    break;
                }
            default:
                Object obj = this.l844Z;
                if (!Ads_z) {
                    if (window != null) {
                        nRQYckxJL(16);
                    }
                    ((WindowInsetsController) obj).setSystemBarsAppearance(0, 16);
                    break;
                } else {
                    if (window != null) {
                        Je7HgT(16);
                    }
                    ((WindowInsetsController) obj).setSystemBarsAppearance(16, 16);
                    break;
                }
        }
    }
}
