.class public final LPoseTrack_mLnolHr;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public UgSSdblux:I

.field public ezDzCv6:LdFMsijD;

.field public final f6rOkeW:LdLG4I;

.field public l844Z:I

.field public ul9uLJUM:I

.field public final whjgU:LUI_un0;


# direct methods
.method public constructor <init>(LdLG4I;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LUI_un0;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, LUI_un0;-><init>(I)V

    iput-object v0, p0, LPoseTrack_mLnolHr;->whjgU:LUI_un0;

    const/4 v0, -0x1

    iput v0, p0, LPoseTrack_mLnolHr;->ul9uLJUM:I

    iput v0, p0, LPoseTrack_mLnolHr;->l844Z:I

    iput-object p1, p0, LPoseTrack_mLnolHr;->f6rOkeW:LdLG4I;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(IJZLdLG4I;)LWF91rOL2;
    .locals 4

    iget-object v0, p0, LPoseTrack_mLnolHr;->ezDzCv6:LdFMsijD;

    if-eqz v0, :cond_3

    new-instance v1, LPoseTrack_AOioOsi;

    iget-object v2, v0, LdFMsijD;->ETXmI:Ljava/lang/Object;

    check-cast v2, LqUliFDI;

    instance-of v3, v2, LPoseTrack_MwZD1f;

    iget-object p0, p0, LPoseTrack_mLnolHr;->whjgU:LUI_un0;

    invoke-direct {v1, v0, p1, p0, p5}, LPoseTrack_AOioOsi;-><init>(LdFMsijD;ILUI_un0;LdLG4I;)V

    new-instance p0, Luj7tU9;

    invoke-direct {p0, p2, p3}, Luj7tU9;-><init>(J)V

    iput-object p0, v1, LPoseTrack_AOioOsi;->ul9uLJUM:Luj7tU9;

    if-eqz v3, :cond_1

    const/4 p0, 0x1

    if-eqz p4, :cond_0

    check-cast v2, LPoseTrack_MwZD1f;

    iget-object p2, v2, LPoseTrack_MwZD1f;->AAWjF6fH:Ljava/util/PriorityQueue;

    new-instance p3, Lo73CqbAF;

    invoke-direct {p3, p0, v1}, Lo73CqbAF;-><init>(ILPoseTrack_AOioOsi;)V

    invoke-virtual {p2, p3}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    iget-boolean p2, v2, LPoseTrack_MwZD1f;->QVd7WzeM:Z

    if-nez p2, :cond_2

    iput-boolean p0, v2, LPoseTrack_MwZD1f;->QVd7WzeM:Z

    iget-object p0, v2, LPoseTrack_MwZD1f;->ADIKda:Landroid/view/View;

    invoke-virtual {p0, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    check-cast v2, LPoseTrack_MwZD1f;

    iget-object p2, v2, LPoseTrack_MwZD1f;->AAWjF6fH:Ljava/util/PriorityQueue;

    new-instance p3, Lo73CqbAF;

    const/4 p4, 0x0

    invoke-direct {p3, p4, v1}, Lo73CqbAF;-><init>(ILPoseTrack_AOioOsi;)V

    invoke-virtual {p2, p3}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    iget-boolean p2, v2, LPoseTrack_MwZD1f;->QVd7WzeM:Z

    if-nez p2, :cond_2

    iput-boolean p0, v2, LPoseTrack_MwZD1f;->QVd7WzeM:Z

    iget-object p0, v2, LPoseTrack_MwZD1f;->ADIKda:Landroid/view/View;

    invoke-virtual {p0, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_1
    invoke-interface {v2, v1}, LqUliFDI;->f6rOkeW(LPoseTrack_AOioOsi;)V

    :cond_2
    :goto_0
    const-string p0, "compose:lazy:schedule_prefetch:index"

    int-to-long p1, p1

    invoke-static {p1, p2, p0}, LEffectDef_lr;->UhKhm3qDn(JLjava/lang/String;)V

    return-object v1

    :cond_3
    sget-object p0, Le7Y2ua2;->f6rOkeW:Le7Y2ua2;

    return-object p0
.end method
