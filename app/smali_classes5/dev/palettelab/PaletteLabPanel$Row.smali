.class Ldev/palettelab/PaletteLabPanel$Row;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/palettelab/PaletteLabPanel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Row"
.end annotation


# instance fields
.field final cols:[Ljava/lang/String;

.field final name:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;[Ljava/lang/String;)V
    .registers 3

    .prologue
    .line 1034
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$Row;->name:Ljava/lang/String;

    iput-object p2, p0, Ldev/palettelab/PaletteLabPanel$Row;->cols:[Ljava/lang/String;

    return-void
.end method
