.class public final LPoseTrack_ky;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq10;


# instance fields
.field public final AAWjF6fH:Lda0;

.field public final ADIKda:LUI_zs;

.field public final QVd7WzeM:Lzm0;


# direct methods
.method public constructor <init>(LUI_zs;Lda0;Lzm0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPoseTrack_ky;->ADIKda:LUI_zs;

    iput-object p2, p0, LPoseTrack_ky;->AAWjF6fH:Lda0;

    iput-object p3, p0, LPoseTrack_ky;->QVd7WzeM:Lzm0;

    return-void
.end method


# virtual methods
.method public final mGCpGuKJ()V
    .locals 4

    sget-object v0, LPoseTrack_tc;->r9phQ:Lqc;

    sget-object v1, Lg5;->l844Z:Lg5;

    iget-object v1, v1, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v1, v0}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LPoseTrack_ky;->ADIKda:LUI_zs;

    if-eqz v0, :cond_2

    invoke-interface {v0}, LUI_zs;->EdgpIq()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "androidx.compose.ui"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v0, "1"

    goto :goto_1

    :cond_0
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_1
    const-string v0, "0"

    :goto_1
    iget-object v1, p0, LPoseTrack_ky;->AAWjF6fH:Lda0;

    invoke-virtual {v1}, Lda0;->f6rOkeW()LAnalytics_xm;

    move-result-object v1

    const-string v2, "action"

    const-string v3, "hcp"

    invoke-virtual {v1, v2, v3}, LAnalytics_xm;->kYyJL6z(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v3, v0}, LAnalytics_xm;->kYyJL6z(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p0, p0, LPoseTrack_ky;->QVd7WzeM:Lzm0;

    invoke-virtual {v1, p0}, LAnalytics_xm;->rj2oTU(Lzm0;)V

    invoke-virtual {v1}, LAnalytics_xm;->nccOKIk2y()V

    :cond_2
    return-void
.end method
