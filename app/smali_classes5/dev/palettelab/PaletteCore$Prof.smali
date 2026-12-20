.class final Ldev/palettelab/PaletteCore$Prof;
.super Ljava/lang/Object;
.source "PaletteCore.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/palettelab/PaletteCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Prof"
.end annotation


# instance fields
.field final c:D

.field final fix:[D

.field final h:D

.field final l0:D

.field final l1:D

.field final m:Ljava/lang/String;

.field final n:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;DDDD[D)V
    .registers 13

    .prologue
    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    iput-object p1, p0, Ldev/palettelab/PaletteCore$Prof;->n:Ljava/lang/String;

    iput-object p2, p0, Ldev/palettelab/PaletteCore$Prof;->m:Ljava/lang/String;

    iput-wide p3, p0, Ldev/palettelab/PaletteCore$Prof;->l0:D

    iput-wide p5, p0, Ldev/palettelab/PaletteCore$Prof;->l1:D

    iput-wide p7, p0, Ldev/palettelab/PaletteCore$Prof;->c:D

    iput-wide p9, p0, Ldev/palettelab/PaletteCore$Prof;->h:D

    iput-object p11, p0, Ldev/palettelab/PaletteCore$Prof;->fix:[D

    .line 41
    return-void
.end method
