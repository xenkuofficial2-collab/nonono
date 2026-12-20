.class public final LYPJBuGG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LEDfeZl;

.field public final synthetic ADIKda:LHZG6iE9;

.field public final synthetic ETXmI:LHZG6iE9;

.field public final synthetic QVd7WzeM:Z

.field public final synthetic yzolvGg:LPoseTrack_I5TUgJER;


# direct methods
.method public constructor <init>(LHZG6iE9;LEDfeZl;ZLHZG6iE9;LPoseTrack_I5TUgJER;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYPJBuGG;->ADIKda:LHZG6iE9;

    iput-object p2, p0, LYPJBuGG;->AAWjF6fH:LEDfeZl;

    iput-boolean p3, p0, LYPJBuGG;->QVd7WzeM:Z

    iput-object p4, p0, LYPJBuGG;->ETXmI:LHZG6iE9;

    iput-object p5, p0, LYPJBuGG;->yzolvGg:LPoseTrack_I5TUgJER;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x2

    if-eq v0, v3, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    and-int/2addr p2, v2

    invoke-virtual {p1, p2, v0}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result p2

    if-eqz p2, :cond_6

    const/16 p2, 0x38

    iget-boolean v0, p0, LYPJBuGG;->QVd7WzeM:Z

    iget-object v2, p0, LYPJBuGG;->AAWjF6fH:LEDfeZl;

    iget-object v4, p0, LYPJBuGG;->ADIKda:LHZG6iE9;

    if-eqz v4, :cond_2

    const v5, -0x3388f364    # -6.476248E7f

    invoke-virtual {p1, v5}, LPoseTrack_A9wpCYS;->rinpGNjq6(I)V

    sget-object v5, LUcrd6dHCp;->f6rOkeW:LjtMa5;

    if-eqz v0, :cond_1

    iget-wide v6, v2, LEDfeZl;->whjgU:J

    goto :goto_1

    :cond_1
    iget-wide v6, v2, LEDfeZl;->l844Z:J

    :goto_1
    invoke-static {v6, v7, v5}, Lv9PYFr2V;->UgSSdblux(JLjtMa5;)LUI_l8wZe;

    move-result-object v5

    new-instance v6, LPoseTrack_r6LxheEYc;

    invoke-direct {v6, v3, v4}, LPoseTrack_r6LxheEYc;-><init>(ILHZG6iE9;)V

    const v7, 0x4a0413d4    # 2163957.0f

    invoke-static {v7, v6, p1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v6

    invoke-static {v5, v6, p1, p2}, LEffectDef_gFtJR2g0;->ezDzCv6(LUI_l8wZe;LHZG6iE9;LPoseTrack_A9wpCYS;I)V

    invoke-virtual {p1, v1}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_2

    :cond_2
    const v5, -0x33841157    # -6.6042532E7f

    invoke-virtual {p1, v5}, LPoseTrack_A9wpCYS;->rinpGNjq6(I)V

    invoke-virtual {p1, v1}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    :goto_2
    sget-object v5, LUcrd6dHCp;->f6rOkeW:LjtMa5;

    if-eqz v0, :cond_3

    iget-wide v6, v2, LEDfeZl;->f6rOkeW:J

    goto :goto_3

    :cond_3
    iget-wide v6, v2, LEDfeZl;->ul9uLJUM:J

    :goto_3
    invoke-static {v6, v7, v5}, Lv9PYFr2V;->UgSSdblux(JLjtMa5;)LUI_l8wZe;

    move-result-object v6

    new-instance v7, LPoseTrack_TiOs8H;

    iget-object v8, p0, LYPJBuGG;->yzolvGg:LPoseTrack_I5TUgJER;

    iget-object p0, p0, LYPJBuGG;->ETXmI:LHZG6iE9;

    invoke-direct {v7, v4, p0, v8, v3}, LPoseTrack_TiOs8H;-><init>(Ljava/lang/Object;Ljava/lang/Object;LPoseTrack_I5TUgJER;I)V

    const v3, -0x3542ef07    # -6195324.5f

    invoke-static {v3, v7, p1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v3

    invoke-static {v6, v3, p1, p2}, LEffectDef_gFtJR2g0;->ezDzCv6(LUI_l8wZe;LHZG6iE9;LPoseTrack_A9wpCYS;I)V

    if-eqz p0, :cond_5

    const v3, -0x33765c87    # -7.216225E7f

    invoke-virtual {p1, v3}, LPoseTrack_A9wpCYS;->rinpGNjq6(I)V

    if-eqz v0, :cond_4

    iget-wide v2, v2, LEDfeZl;->ezDzCv6:J

    goto :goto_4

    :cond_4
    iget-wide v2, v2, LEDfeZl;->UgSSdblux:J

    :goto_4
    invoke-static {v2, v3, v5}, Lv9PYFr2V;->UgSSdblux(JLjtMa5;)LUI_l8wZe;

    move-result-object v0

    new-instance v2, LPoseTrack_r6LxheEYc;

    const/4 v3, 0x3

    invoke-direct {v2, v3, p0}, LPoseTrack_r6LxheEYc;-><init>(ILHZG6iE9;)V

    const p0, -0x2ea31a35

    invoke-static {p0, v2, p1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object p0

    invoke-static {v0, p0, p1, p2}, LEffectDef_gFtJR2g0;->ezDzCv6(LUI_l8wZe;LHZG6iE9;LPoseTrack_A9wpCYS;I)V

    invoke-virtual {p1, v1}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_5

    :cond_5
    const p0, -0x33716f37    # -7.4745416E7f

    invoke-virtual {p1, p0}, LPoseTrack_A9wpCYS;->rinpGNjq6(I)V

    invoke-virtual {p1, v1}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_5

    :cond_6
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_5
    sget-object p0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object p0
.end method
