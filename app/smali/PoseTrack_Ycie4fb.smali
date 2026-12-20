.class public abstract LPoseTrack_Ycie4fb;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LjtMa5;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LGLRender_PvFTkx0;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LGLRender_PvFTkx0;-><init>(I)V

    new-instance v1, LjtMa5;

    invoke-direct {v1, v0}, LjtMa5;-><init>(LOeH2scV0n;)V

    sput-object v1, LPoseTrack_Ycie4fb;->f6rOkeW:LjtMa5;

    return-void
.end method

.method public static f6rOkeW(LPoseTrack_A9wpCYS;)LXrrhSesa;
    .locals 3

    sget-object v0, LPoseTrack_Ycie4fb;->f6rOkeW:LjtMa5;

    invoke-virtual {p0, v0}, LPoseTrack_A9wpCYS;->QVd7WzeM(LGYt7G;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXrrhSesa;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const v0, 0x4b1d16e8    # 1.0295016E7f

    invoke-virtual {p0, v0}, LPoseTrack_A9wpCYS;->rinpGNjq6(I)V

    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->UgSSdblux:LjKCVpB2J;

    invoke-virtual {p0, v0}, LPoseTrack_A9wpCYS;->QVd7WzeM(LGYt7G;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-static {v0}, LEffectDef_s4NUsDJA4;->AAWjF6fH(Landroid/view/View;)LXrrhSesa;

    move-result-object v0

    :goto_0
    invoke-virtual {p0, v1}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    return-object v0

    :cond_0
    const v2, 0x4b1d128c    # 1.02939E7f

    invoke-virtual {p0, v2}, LPoseTrack_A9wpCYS;->rinpGNjq6(I)V

    goto :goto_0
.end method
