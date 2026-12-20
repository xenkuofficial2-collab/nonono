.class public final LH0hgFJ9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final HFMOOd6dn:LHZG6iE9;

.field public final UgSSdblux:Z

.field public final ezDzCv6:LN1fObMQ;

.field public final f6rOkeW:LwrznDVW;

.field public final l844Z:LTimeline_DK9QFO;

.field public final ul9uLJUM:J

.field public final whjgU:LBiWD0;


# direct methods
.method public constructor <init>(LwrznDVW;LBiWD0;LN1fObMQ;JLTimeline_DK9QFO;ZLHZG6iE9;)V
    .locals 0

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH0hgFJ9;->f6rOkeW:LwrznDVW;

    iput-object p2, p0, LH0hgFJ9;->whjgU:LBiWD0;

    iput-object p3, p0, LH0hgFJ9;->ezDzCv6:LN1fObMQ;

    iput-wide p4, p0, LH0hgFJ9;->ul9uLJUM:J

    iput-object p6, p0, LH0hgFJ9;->l844Z:LTimeline_DK9QFO;

    iput-boolean p7, p0, LH0hgFJ9;->UgSSdblux:Z

    iput-object p8, p0, LH0hgFJ9;->HFMOOd6dn:LHZG6iE9;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(LAQxJ86p36;LdLG4I;)V
    .locals 10

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LH0hgFJ9;->whjgU:LBiWD0;

    iget-object v1, p0, LH0hgFJ9;->ezDzCv6:LN1fObMQ;

    iget-object v2, p0, LH0hgFJ9;->f6rOkeW:LwrznDVW;

    invoke-static {v2, v0, v1}, LModelVideoImportPipeline;->WfEYtijf(LwrznDVW;LBiWD0;LN1fObMQ;)LTimeline_CIEeezFy;

    move-result-object v3

    iget-object v4, v2, LwrznDVW;->f6rOkeW:Ljava/lang/String;

    iget-boolean v8, p0, LH0hgFJ9;->UgSSdblux:Z

    iget-object v9, p0, LH0hgFJ9;->l844Z:LTimeline_DK9QFO;

    iget-wide v6, p0, LH0hgFJ9;->ul9uLJUM:J

    move-object v5, p1

    invoke-static/range {v3 .. v9}, LTimeline_t78RT;->pCMOplmOO(LTimeline_CIEeezFy;Ljava/lang/String;LAQxJ86p36;JZLTimeline_DK9QFO;)LYgQpSj;

    move-result-object p1

    invoke-interface {p2, p1}, LdLG4I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LYgQpSj;

    invoke-virtual {p1}, LYgQpSj;->ezDzCv6()LPoseTrack_Wceabcfl;

    move-result-object p1

    invoke-virtual {p1}, LPoseTrack_Wceabcfl;->f6rOkeW()Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p2, p1, LPoseTrack_Wceabcfl;->f6rOkeW:LTimeline_CIEeezFy;

    iget-object p1, p1, LPoseTrack_Wceabcfl;->whjgU:LTimeline_CIEeezFy;

    iget-object p0, p0, LH0hgFJ9;->HFMOOd6dn:LHZG6iE9;

    invoke-interface {p0, p2, p1}, LHZG6iE9;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
