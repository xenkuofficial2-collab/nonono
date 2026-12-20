.class public final La51;
.super LAds_oc;
.source "SourceFile"


# instance fields
.field public final AAWjF6fH:LAds_hi;

.field public final ADIKda:LTimeline_lw0;


# direct methods
.method public constructor <init>(LTimeline_lw0;LAds_hi;)V
    .locals 0

    invoke-direct {p0}, LAds_oc;-><init>()V

    iput-object p1, p0, La51;->ADIKda:LTimeline_lw0;

    iput-object p2, p0, La51;->AAWjF6fH:LAds_hi;

    return-void
.end method


# virtual methods
.method public final oJkJtN(LAds_q90;)V
    .locals 0

    iget-object p0, p0, La51;->ADIKda:LTimeline_lw0;

    if-eqz p0, :cond_0

    invoke-virtual {p1}, LAds_q90;->whjgU()LO2U4fKawy;

    move-result-object p1

    invoke-virtual {p0, p1}, LTimeline_lw0;->VIhQS3(LO2U4fKawy;)V

    :cond_0
    return-void
.end method

.method public final wZgCypW()V
    .locals 1

    iget-object v0, p0, La51;->ADIKda:LTimeline_lw0;

    if-eqz v0, :cond_0

    iget-object p0, p0, La51;->AAWjF6fH:LAds_hi;

    if-eqz p0, :cond_0

    invoke-virtual {v0, p0}, LTimeline_lw0;->Je7HgT(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
